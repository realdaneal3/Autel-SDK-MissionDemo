package com.autel.webrtc;

import android.os.Handler;
import android.os.HandlerThread;
import com.autel.base.proguard.e;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.webrtc.WebSocketChannelClient;
import com.autel.webrtc.janus.JanusHandle;
import com.autel.webrtc.janus.JanusRTCEvents;
import com.autel.webrtc.janus.JanusTransaction;
import com.autel.webrtc.util.AppRTCUtils;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.SessionDescription;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/EchoTestClient.class */
public class EchoTestClient implements WebSocketChannelClient.WebSocketChannelEvents {
    private static final String TAG = "WSRTCClient";
    private static final String ROOM_JOIN = "join";
    private static final String ROOM_MESSAGE = "message";
    private static final String ROOM_LEAVE = "leave";
    private final Handler handler;
    private JanusRTCEvents rtcEvents;
    private WebSocketChannelClient wsClient;
    private BigInteger sessionId;
    private ConcurrentHashMap<String, JanusTransaction> transactions = new ConcurrentHashMap<>();
    private ConcurrentHashMap<BigInteger, JanusHandle> handles = new ConcurrentHashMap<>();
    private ConcurrentHashMap<BigInteger, JanusHandle> feeds = new ConcurrentHashMap<>();
    private Runnable fireKeepAlive = new Runnable() { // from class: com.autel.webrtc.EchoTestClient.3
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            EchoTestClient.this.keepAlive();
            EchoTestClient echoTestClient = EchoTestClient.this;
            echoTestClient.handler.postDelayed(echoTestClient.fireKeepAlive, 25000L);
        }
    };
    private ConnectionState roomState = ConnectionState.NEW;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/EchoTestClient$ConnectionState.class */
    public enum ConnectionState {
        NEW,
        CONNECTED,
        CLOSED,
        ERROR
    }

    public EchoTestClient(JanusRTCEvents janusRTCEvents) {
        this.rtcEvents = janusRTCEvents;
        HandlerThread handlerThread = new HandlerThread(TAG);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
    }

    private void connectToRoomInternal(String str) throws JSONException {
        this.roomState = ConnectionState.NEW;
        WebSocketChannelClient webSocketChannelClient = new WebSocketChannelClient(this.handler, this);
        this.wsClient = webSocketChannelClient;
        webSocketChannelClient.connect(str, new String[]{"janus-protocol"});
        createSession();
    }

    private void disconnectFromRoomInternal() throws JSONException {
        SDKLog.d(TAG, p0.a("Disconnect. Room state: ").append(this.roomState).toString());
        if (this.roomState == ConnectionState.CONNECTED) {
            SDKLog.d(TAG, "Closing room.");
            destroySession();
        }
        this.roomState = ConnectionState.CLOSED;
    }

    private void keepAlive() throws JSONException {
        if (this.roomState != ConnectionState.CONNECTED) {
            SDKLog.e(TAG, "Sending Create Janus in non connected state.");
            return;
        }
        String strRandomString = AppRTCUtils.randomString(12);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("janus", "keepalive");
            jSONObject.putOpt("session_id", this.sessionId);
            jSONObject.putOpt("transaction", strRandomString);
        } catch (JSONException e) {
            SDKLog.e(TAG, p0.a("WebSocket message JSON parsing error: ").append(e.toString()).toString());
        }
        this.wsClient.send(jSONObject.toString());
    }

    private void reportError(final String str) {
        SDKLog.e(TAG, str);
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.12
            @Override // java.lang.Runnable
            public void run() {
                EchoTestClient echoTestClient = EchoTestClient.this;
                ConnectionState connectionState = echoTestClient.roomState;
                ConnectionState connectionState2 = ConnectionState.ERROR;
                if (connectionState != connectionState2) {
                    echoTestClient.roomState = connectionState2;
                    echoTestClient.rtcEvents.onChannelError(str);
                }
            }
        });
    }

    private static void jsonPut(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private JSONObject toJsonCandidate(IceCandidate iceCandidate) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jsonPut(jSONObject, "label", Integer.valueOf(iceCandidate.sdpMLineIndex));
        jsonPut(jSONObject, "id", iceCandidate.sdpMid);
        jsonPut(jSONObject, "candidate", iceCandidate.sdp);
        return jSONObject;
    }

    private void checkIfCalledOnValidThread() {
        if (Thread.currentThread() != this.handler.getLooper().getThread()) {
            throw new IllegalStateException("WebSocket method is not called on valid thread");
        }
    }

    public void connectToRoom(final String str) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.1
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                EchoTestClient.this.connectToRoomInternal(str);
            }
        });
    }

    public void disconnectFromRoom() {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.2
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                EchoTestClient.this.disconnectFromRoomInternal();
                EchoTestClient.this.handler.getLooper().quit();
            }
        });
    }

    public void createSession() throws JSONException {
        checkIfCalledOnValidThread();
        if (this.roomState != ConnectionState.CONNECTED) {
            SDKLog.e(TAG, "Sending Create Janus in non connected state.");
            return;
        }
        String strRandomString = AppRTCUtils.randomString(12);
        SDKLog.d(TAG, "sending create msg to Janus . transactionID: " + strRandomString);
        JanusTransaction janusTransaction = new JanusTransaction();
        janusTransaction.transactionId = strRandomString;
        janusTransaction.success = new JanusTransaction.TransactionCallbackSuccess() { // from class: com.autel.webrtc.EchoTestClient.4
            @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackSuccess
            public void success(JSONObject jSONObject) throws JSONException {
                EchoTestClient.this.sessionId = new BigInteger(jSONObject.optJSONObject("data").optString("id"));
                EchoTestClient echoTestClient = EchoTestClient.this;
                echoTestClient.handler.post(echoTestClient.fireKeepAlive);
                EchoTestClient.this.publisherCreateHandle();
            }
        };
        janusTransaction.error = new JanusTransaction.TransactionCallbackError() { // from class: com.autel.webrtc.EchoTestClient.5
            @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackError
            public void error(JSONObject jSONObject) {
                SDKLog.e(EchoTestClient.TAG, "Ooops: " + jSONObject.optJSONObject("error").optString("code") + " " + jSONObject.optJSONObject("error").optString("reason"));
            }
        };
        this.transactions.put(strRandomString, janusTransaction);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("janus", "create");
            jSONObject.putOpt("transaction", strRandomString);
        } catch (JSONException e) {
            SDKLog.e(TAG, p0.a("WebSocket message JSON parsing error: ").append(e.toString()).toString());
        }
        this.wsClient.send(jSONObject.toString());
    }

    public void destroySession() throws JSONException {
        checkIfCalledOnValidThread();
        String strRandomString = AppRTCUtils.randomString(12);
        SDKLog.d(TAG, "sending create msg to Janus . transactionID: " + strRandomString);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("janus", "destroy");
            jSONObject.putOpt("transaction", strRandomString);
            jSONObject.putOpt("session_id", this.sessionId);
        } catch (JSONException e) {
            SDKLog.e(TAG, p0.a("WebSocket message JSON parsing error: ").append(e.toString()).toString());
        }
        this.wsClient.send(jSONObject.toString());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable, org.json.JSONObject] */
    public void publisherCreateHandle() throws JSONException {
        checkIfCalledOnValidThread();
        String strRandomString = AppRTCUtils.randomString(12);
        SDKLog.d(TAG, "publisherCreateHandle transactionID: " + strRandomString);
        JanusTransaction janusTransaction = new JanusTransaction();
        janusTransaction.transactionId = strRandomString;
        janusTransaction.success = new JanusTransaction.TransactionCallbackSuccess() { // from class: com.autel.webrtc.EchoTestClient.6
            @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackSuccess
            public void success(JSONObject jSONObject) throws JSONException {
                JanusHandle janusHandle = new JanusHandle();
                janusHandle.handleId = new BigInteger(jSONObject.optJSONObject("data").optString("id"));
                janusHandle.onJoined = new JanusHandle.OnJoined() { // from class: com.autel.webrtc.EchoTestClient.6.1
                    @Override // com.autel.webrtc.janus.JanusHandle.OnJoined
                    public void onJoined(JanusHandle janusHandle2) {
                    }
                };
                janusHandle.onRemoteJsep = new JanusHandle.OnRemoteJsep() { // from class: com.autel.webrtc.EchoTestClient.6.2
                    @Override // com.autel.webrtc.janus.JanusHandle.OnRemoteJsep
                    public void onRemoteJsep(JanusHandle janusHandle2, JSONObject jSONObject2) {
                        EchoTestClient.this.rtcEvents.onPublisherRemoteJsep(janusHandle2.handleId, jSONObject2);
                    }
                };
                EchoTestClient.this.handles.put(janusHandle.handleId, janusHandle);
                EchoTestClient.this.publisherNegotiate(janusHandle);
            }
        };
        janusTransaction.error = new JanusTransaction.TransactionCallbackError() { // from class: com.autel.webrtc.EchoTestClient.7
            @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackError
            public void error(JSONObject jSONObject) {
                SDKLog.d(EchoTestClient.TAG, p0.a("publisherCreateHandle return error:").append(jSONObject.toString()).toString());
            }
        };
        this.transactions.put(strRandomString, janusTransaction);
        ?? jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("janus", "attach");
            jSONObject.putOpt("plugin", "janus.plugin.echotest");
            jSONObject.putOpt("transaction", strRandomString);
            jSONObject.putOpt("session_id", this.sessionId);
        } catch (JSONException unused) {
            jSONObject.printStackTrace();
        }
        SDKLog.d(TAG, p0.a("C->WSS: ").append(jSONObject.toString()).toString());
        this.wsClient.send(jSONObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String] */
    public void publisherNegotiate(final JanusHandle janusHandle) throws JSONException {
        this.rtcEvents.onPublisherJoined(janusHandle.handleId);
        String strRandomString = AppRTCUtils.randomString(12);
        SDKLog.d(TAG, "publisherJoinRoom transactionID: " + strRandomString);
        JanusTransaction janusTransaction = new JanusTransaction();
        janusTransaction.transactionId = strRandomString;
        janusTransaction.event = new JanusTransaction.TransactionCallbackEvent() { // from class: com.autel.webrtc.EchoTestClient.8
            @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackEvent
            public void event(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jsep");
                if (jSONObjectOptJSONObject != null) {
                    EchoTestClient.this.rtcEvents.onPublisherRemoteJsep(janusHandle.handleId, jSONObjectOptJSONObject);
                }
            }
        };
        this.transactions.put(strRandomString, janusTransaction);
        ?? jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("janus", ROOM_MESSAGE);
            jSONObject.putOpt("session_id", this.sessionId);
            jSONObject.putOpt("handle_id", janusHandle.handleId);
            jSONObject.putOpt("transaction", strRandomString);
            Boolean bool = Boolean.TRUE;
            jSONObject2.putOpt(MediaStreamTrack.AUDIO_TRACK_KIND, bool);
            jSONObject2.putOpt("video", bool);
            jSONObject.putOpt("body", jSONObject2);
            jSONObject = TAG;
            SDKLog.d(TAG, "C->WSS: " + jSONObject.toString());
        } catch (JSONException unused) {
            jSONObject.printStackTrace();
        }
        SDKLog.d(TAG, p0.a("C->WSS: ").append(jSONObject.toString()).toString());
        this.wsClient.send(jSONObject.toString());
    }

    public void publisherCreateOffer(final BigInteger bigInteger, final SessionDescription sessionDescription) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.9
            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable, org.json.JSONObject] */
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String strRandomString = AppRTCUtils.randomString(12);
                SDKLog.d(EchoTestClient.TAG, "publisherCreateOffer transactionID: " + strRandomString);
                JanusTransaction janusTransaction = new JanusTransaction();
                janusTransaction.transactionId = strRandomString;
                janusTransaction.event = new JanusTransaction.TransactionCallbackEvent() { // from class: com.autel.webrtc.EchoTestClient.9.1
                    @Override // com.autel.webrtc.janus.JanusTransaction.TransactionCallbackEvent
                    public void event(JSONObject jSONObject) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jsep");
                        if (jSONObjectOptJSONObject != null) {
                            AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                            EchoTestClient.this.rtcEvents.onPublisherRemoteJsep(bigInteger, jSONObjectOptJSONObject);
                        }
                    }
                };
                EchoTestClient.this.transactions.put(strRandomString, janusTransaction);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                ?? jSONObject3 = new JSONObject();
                try {
                    jSONObject.putOpt("request", "configure");
                    Boolean bool = Boolean.TRUE;
                    jSONObject.putOpt(MediaStreamTrack.AUDIO_TRACK_KIND, bool);
                    jSONObject.putOpt("video", bool);
                    jSONObject2.putOpt("type", sessionDescription.type);
                    jSONObject2.putOpt("sdp", sessionDescription.description);
                    jSONObject3.putOpt("janus", EchoTestClient.ROOM_MESSAGE);
                    jSONObject3.putOpt("body", jSONObject);
                    jSONObject3.putOpt("jsep", jSONObject2);
                    jSONObject3.putOpt("transaction", strRandomString);
                    jSONObject3.putOpt("session_id", EchoTestClient.this.sessionId);
                    jSONObject3.putOpt("handle_id", bigInteger);
                } catch (JSONException unused) {
                    jSONObject3.printStackTrace();
                }
                SDKLog.d(EchoTestClient.TAG, p0.a("C->WSS: ").append(jSONObject3.toString()).toString());
                EchoTestClient.this.wsClient.send(jSONObject3.toString());
            }
        });
    }

    public void trickleCandidate(final BigInteger bigInteger, final IceCandidate iceCandidate) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.10
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable, org.json.JSONObject] */
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String strRandomString = AppRTCUtils.randomString(12);
                SDKLog.d(EchoTestClient.TAG, "trickleCandidate transactionID: " + strRandomString);
                JSONObject jSONObject = new JSONObject();
                ?? jSONObject2 = new JSONObject();
                try {
                    jSONObject.putOpt("candidate", iceCandidate.sdp);
                    jSONObject.putOpt("sdpMid", iceCandidate.sdpMid);
                    jSONObject.putOpt("sdpMLineIndex", Integer.valueOf(iceCandidate.sdpMLineIndex));
                    jSONObject2.putOpt("janus", "trickle");
                    jSONObject2.putOpt("candidate", jSONObject);
                    jSONObject2.putOpt("transaction", strRandomString);
                    jSONObject2.putOpt("session_id", EchoTestClient.this.sessionId);
                    jSONObject2.putOpt("handle_id", bigInteger);
                } catch (JSONException unused) {
                    jSONObject2.printStackTrace();
                }
                SDKLog.d(EchoTestClient.TAG, p0.a("C->WSS: ").append(jSONObject2.toString()).toString());
                EchoTestClient.this.wsClient.send(jSONObject2.toString());
            }
        });
    }

    public void trickleCandidateComplete(final BigInteger bigInteger) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.EchoTestClient.11
            /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable, org.json.JSONObject] */
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                String strRandomString = AppRTCUtils.randomString(12);
                SDKLog.d(EchoTestClient.TAG, "trickleCandidateComplete transactionID: " + strRandomString);
                JSONObject jSONObject = new JSONObject();
                ?? jSONObject2 = new JSONObject();
                try {
                    jSONObject.putOpt("completed", Boolean.TRUE);
                    jSONObject2.putOpt("janus", "trickle");
                    jSONObject2.putOpt("candidate", jSONObject);
                    jSONObject2.putOpt("transaction", strRandomString);
                    jSONObject2.putOpt("session_id", EchoTestClient.this.sessionId);
                    jSONObject2.putOpt("handle_id", bigInteger);
                } catch (JSONException unused) {
                    jSONObject2.printStackTrace();
                }
            }
        });
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketMessage(String str) {
        String strOptString;
        String str2;
        StringBuilder sbAppend;
        SDKLog.i(TAG, "Got wsmsg:" + str);
        if (this.wsClient.getState() != WebSocketChannelClient.WebSocketConnectionState.CONNECTED) {
            SDKLog.e(TAG, "Got WebSocket message in non connected state.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString("janus");
            if (strOptString2.equals("keepalive")) {
                SDKLog.i(TAG, "Got a keepalive on session " + this.sessionId);
                return;
            }
            if (strOptString2.equals("ack")) {
                SDKLog.i(TAG, "Got an ack on session " + this.sessionId);
                return;
            }
            if (!strOptString2.equals("success")) {
                if (strOptString2.equals("trickle")) {
                    return;
                }
                if (strOptString2.equals("webrtcup")) {
                    str2 = TAG;
                    sbAppend = new StringBuilder().append("Got a webrtcup event on session ").append(this.sessionId);
                } else if (strOptString2.equals("hangup")) {
                    str2 = TAG;
                    sbAppend = new StringBuilder().append("Got a hangup event on session ").append(this.sessionId);
                } else if (strOptString2.equals("detached")) {
                    str2 = TAG;
                    sbAppend = new StringBuilder().append("Got a detached event on session ").append(this.sessionId);
                } else if (strOptString2.equals("media")) {
                    str2 = TAG;
                    sbAppend = new StringBuilder().append("Got a media event on session ").append(this.sessionId);
                } else if (strOptString2.equals("slowlink")) {
                    str2 = TAG;
                    sbAppend = new StringBuilder().append("Got a slowlink event on session ").append(this.sessionId);
                } else {
                    if (!strOptString2.equals("error")) {
                        if (this.handles.get(new BigInteger(jSONObject.optString("sender"))) == null) {
                            SDKLog.e(TAG, "missing handle");
                            return;
                        }
                        if (strOptString2.equals("event")) {
                            SDKLog.d(TAG, "Got a plugin event on session " + this.sessionId);
                            String strOptString3 = jSONObject.optString("transaction");
                            if (strOptString3 == null || strOptString3.isEmpty()) {
                                return;
                            }
                            JanusTransaction janusTransaction = this.transactions.get(strOptString3);
                            if (janusTransaction != null) {
                                JanusTransaction.TransactionCallbackEvent transactionCallbackEvent = janusTransaction.event;
                                if (transactionCallbackEvent != null) {
                                    transactionCallbackEvent.event(jSONObject);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    strOptString = jSONObject.optString("transaction");
                    JanusTransaction.TransactionCallbackError transactionCallbackError = this.transactions.get(strOptString).error;
                    if (transactionCallbackError != null) {
                        transactionCallbackError.error(jSONObject);
                    }
                }
                SDKLog.d(str2, sbAppend.toString());
                return;
            }
            strOptString = jSONObject.optString("transaction");
            JanusTransaction.TransactionCallbackSuccess transactionCallbackSuccess = this.transactions.get(strOptString).success;
            if (transactionCallbackSuccess != null) {
                transactionCallbackSuccess.success(jSONObject);
            }
            this.transactions.remove(strOptString);
        } catch (JSONException e) {
            reportError(p0.a("WebSocket message JSON parsing error: ").append(e.toString()).toString());
        }
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketOpen() throws JSONException {
        SDKLog.i(TAG, "onWebsocketOpen..");
        this.roomState = ConnectionState.CONNECTED;
        createSession();
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketClose() {
        this.roomState = ConnectionState.CLOSED;
        this.rtcEvents.onChannelClose();
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketError(String str) {
        reportError(e.a("WebSocket error: ", str));
    }

    public IceCandidate toJavaCandidate(JSONObject jSONObject) {
        return new IceCandidate(jSONObject.getString("id"), jSONObject.getInt("label"), jSONObject.getString("candidate"));
    }
}
