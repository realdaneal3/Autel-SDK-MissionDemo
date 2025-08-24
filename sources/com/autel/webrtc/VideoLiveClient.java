package com.autel.webrtc;

import android.os.Handler;
import android.os.HandlerThread;
import com.autel.base.proguard.e;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.q0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.webrtc.WebSocketChannelClient;
import com.autel.webrtc.janus.JanusCommon;
import com.autel.webrtc.janus.JanusHandle;
import com.autel.webrtc.janus.JanusRTCEvents2;
import com.autel.webrtc.janus.JanusTransaction2;
import com.autel.webrtc.janus.JanusUtils;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.SessionDescription;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/VideoLiveClient.class */
public class VideoLiveClient implements WebSocketChannelClient.WebSocketChannelEvents {
    private static final String TAG = "VideoRoomClient";
    private final Handler handler;
    private WebSocketChannelClient wsClient;
    private JanusRTCEvents2 events;
    private JanusCommon.JanusServerState state;
    private JanusCommon.JanusConnectionParameters connectionParameters;
    private BigInteger sessionId;
    private BigInteger privateId;
    private final HandlerThread handlerThread;
    private ConcurrentHashMap<String, JanusTransaction2> transactionMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<BigInteger, JanusHandle> handleMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<BigInteger, BigInteger> feedMap = new ConcurrentHashMap<>();
    private Runnable fireKeepAlive = new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.8
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            VideoLiveClient.this.keepAlive();
            VideoLiveClient videoLiveClient = VideoLiveClient.this;
            videoLiveClient.handler.postDelayed(videoLiveClient.fireKeepAlive, 25000L);
        }
    };

    public VideoLiveClient(JanusRTCEvents2 janusRTCEvents2) {
        this.events = janusRTCEvents2;
        BigInteger bigInteger = BigInteger.ZERO;
        this.sessionId = bigInteger;
        this.privateId = bigInteger;
        this.state = JanusCommon.JanusServerState.NEW;
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.handlerThread = handlerThread;
        SDKLog.d(TAG, "handlerThread:" + handlerThread + ",id:" + handlerThread.hashCode());
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
    }

    private void init() {
        SDKLog.w(TAG, "VideoLiveClient init ...");
        WebSocketChannelClient webSocketChannelClient = new WebSocketChannelClient(this.handler, this);
        this.wsClient = webSocketChannelClient;
        JanusCommon.JanusConnectionParameters janusConnectionParameters = this.connectionParameters;
        webSocketChannelClient.connect(janusConnectionParameters.wsServerUrl, janusConnectionParameters.subProtocols);
    }

    private void create() throws JSONException {
        checkIfCalledOnValidThread();
        JanusCommon.JanusServerState janusServerState = this.state;
        if (janusServerState != JanusCommon.JanusServerState.NEW && janusServerState != JanusCommon.JanusServerState.CLOSED) {
            SDKLog.w(TAG, p0.a("create() in a error state -- ").append(this.state).toString());
            return;
        }
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.7
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger) throws JSONException {
                VideoLiveClient videoLiveClient = VideoLiveClient.this;
                videoLiveClient.sessionId = bigInteger;
                videoLiveClient.setState(JanusCommon.JanusServerState.CONNECTED);
                VideoLiveClient videoLiveClient2 = VideoLiveClient.this;
                videoLiveClient2.handler.post(videoLiveClient2.fireKeepAlive);
                VideoLiveClient videoLiveClient3 = VideoLiveClient.this;
                videoLiveClient3.attach(BigInteger.ZERO, videoLiveClient3.connectionParameters.userDisplay);
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str, String str2) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str2 + " " + str);
                VideoLiveClient.this.reportError(str);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "create");
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
    }

    private void keepAlive() throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("keepalive() in a error state -- ").append(this.state).toString());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "keepalive");
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "transaction", JanusUtils.randomString(12));
        this.wsClient.send(jSONObject.toString());
    }

    private void attach(final BigInteger bigInteger, final String str) throws JSONException {
        checkIfCalledOnValidThread();
        SDKLog.d(TAG, "attach() feedId -- " + bigInteger);
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("attach() in a error state -- ").append(this.state).toString());
            return;
        }
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.9
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger2) throws JSONException {
                JanusHandle janusHandle = new JanusHandle();
                janusHandle.handleId = bigInteger2;
                BigInteger bigInteger3 = bigInteger;
                if (bigInteger3 == BigInteger.ZERO) {
                    janusHandle.feedId = bigInteger2;
                } else {
                    janusHandle.feedId = bigInteger3;
                }
                janusHandle.display = str;
                VideoLiveClient.this.handleMap.put(bigInteger2, janusHandle);
                VideoLiveClient.this.feedMap.put(janusHandle.feedId, janusHandle.handleId);
                VideoLiveClient.this.join(janusHandle.handleId, bigInteger);
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str2, String str3) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str3 + " " + str2);
                VideoLiveClient.this.reportError(str2);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "attach");
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "plugin", "janus.plugin.videoroom");
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
    }

    private void join(final BigInteger bigInteger, BigInteger bigInteger2) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("join() in a error state -- ").append(this.state).toString());
            return;
        }
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.10
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger3) {
                SDKLog.e(VideoLiveClient.TAG, "onWebSocketMessage: success handle " + bigInteger3);
                if (VideoLiveClient.this.handleMap.get(bigInteger3) == null) {
                    SDKLog.e(VideoLiveClient.TAG, "onWebSocketMessage: missing handle " + bigInteger3);
                } else {
                    VideoLiveClient.this.events.onPublisherJoined(bigInteger3);
                }
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger3, JSONObject jSONObject) {
                if (VideoLiveClient.this.handleMap.get(bigInteger3) == null) {
                    SDKLog.e(VideoLiveClient.TAG, "onWebSocketMessage: missing handle " + bigInteger3);
                } else {
                    VideoLiveClient.this.events.onRemoteJsep(bigInteger, jSONObject);
                }
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str, String str2) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str2 + " " + str);
                VideoLiveClient.this.reportError(str);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        SDKLog.e(TAG, p0.a("join() roomID  ").append(this.connectionParameters.roomId).toString());
        JanusUtils.jsonPut(jSONObject2, "request", "join");
        JanusUtils.jsonPut(jSONObject2, "room", 0);
        JanusUtils.jsonPut(jSONObject2, "pin", "");
        q0.a aVar = q0.a.a;
        q0.a.b.getClass();
        JanusUtils.jsonPut(jSONObject2, "display", null);
        if (bigInteger2.equals(BigInteger.ZERO)) {
            JanusUtils.jsonPut(jSONObject2, "ptype", "publisher");
        } else {
            SDKLog.e(TAG, "join() feedId -- " + bigInteger2);
            JanusUtils.jsonPut(jSONObject2, "ptype", "subscriber");
            JanusUtils.jsonPut(jSONObject2, "feed", bigInteger2);
            JanusUtils.jsonPut(jSONObject2, "private_id", this.privateId);
        }
        JanusUtils.jsonPut(jSONObject, "janus", "message");
        JanusUtils.jsonPut(jSONObject, "body", jSONObject2);
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
    }

    private void createOffer(BigInteger bigInteger, SessionDescription sessionDescription) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("join() in a error state -- ").append(this.state).toString());
            return;
        }
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.11
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger2, JSONObject jSONObject) {
                if (VideoLiveClient.this.handleMap.get(bigInteger2) == null) {
                    SDKLog.e(VideoLiveClient.TAG, "offerConfigured: missing handle " + bigInteger2);
                } else {
                    VideoLiveClient.this.events.onRemoteJsep(bigInteger2, jSONObject);
                }
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str, String str2) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str2 + " " + str);
                VideoLiveClient.this.reportError(str);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JanusUtils.jsonPut(jSONObject2, "request", "configure");
        JanusUtils.jsonPut(jSONObject2, MediaStreamTrack.AUDIO_TRACK_KIND, Boolean.FALSE);
        JanusUtils.jsonPut(jSONObject2, "video", Boolean.TRUE);
        JanusUtils.jsonPut(jSONObject, "janus", "message");
        JanusUtils.jsonPut(jSONObject, "body", jSONObject2);
        JanusUtils.jsonPut(jSONObject, "jsep", JanusUtils.convertSdpToJson(sessionDescription));
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
    }

    private void createAnswer(BigInteger bigInteger, SessionDescription sessionDescription) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("join() in a error state -- ").append(this.state).toString());
            return;
        }
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.12
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger2) {
                VideoLiveClient.this.reportNotification("Server receive the answer message in handle " + bigInteger2);
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str, String str2) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str2 + " " + str);
                VideoLiveClient.this.reportError(str);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JanusUtils.jsonPut(jSONObject2, "request", "start");
        JanusUtils.jsonPut(jSONObject2, "room", 0);
        JanusUtils.jsonPut(jSONObject2, "pin", "");
        q0.a aVar = q0.a.a;
        q0.a.b.getClass();
        JanusUtils.jsonPut(jSONObject2, "display", null);
        JanusUtils.jsonPut(jSONObject, "janus", "message");
        JanusUtils.jsonPut(jSONObject, "body", jSONObject2);
        JanusUtils.jsonPut(jSONObject, "jsep", JanusUtils.convertSdpToJson(sessionDescription));
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
    }

    private void trickle(BigInteger bigInteger, IceCandidate iceCandidate) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("keepalive() in a error state -- ").append(this.state).toString());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "trickle");
        JanusUtils.jsonPut(jSONObject, "candidate", JanusUtils.convertJsonToCandidate(iceCandidate));
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", JanusUtils.randomString(12));
        this.wsClient.send(jSONObject.toString());
    }

    private void trickleComplete(BigInteger bigInteger) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("keepalive() in a error state -- ").append(this.state).toString());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JanusUtils.jsonPut(jSONObject2, "completed", Boolean.TRUE);
        JanusUtils.jsonPut(jSONObject, "janus", "trickle");
        JanusUtils.jsonPut(jSONObject, "candidate", jSONObject2);
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", JanusUtils.randomString(12));
        this.wsClient.send(jSONObject.toString());
    }

    private void detach(final BigInteger bigInteger) throws JSONException {
        checkIfCalledOnValidThread();
        if (this.state != JanusCommon.JanusServerState.CONNECTED) {
            SDKLog.w(TAG, p0.a("detach() in a error state -- ").append(this.state).toString());
            return;
        }
        this.events.onLeft(bigInteger);
        JanusTransaction2 janusTransaction2 = new JanusTransaction2();
        janusTransaction2.transactionId = JanusUtils.randomString(12);
        janusTransaction2.events = new JanusTransaction2.TransactionEvents() { // from class: com.autel.webrtc.VideoLiveClient.13
            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void success(BigInteger bigInteger2) {
                SDKLog.d(VideoLiveClient.TAG, p0.a("detach a handle by remote stream ").append(bigInteger).toString());
            }

            @Override // com.autel.webrtc.janus.JanusTransaction2.TransactionEvents
            public void error(String str, String str2) {
                SDKLog.e(VideoLiveClient.TAG, "Transaction error: " + str2 + " " + str);
            }
        };
        this.transactionMap.put(janusTransaction2.transactionId, janusTransaction2);
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "detach");
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "handle_id", bigInteger);
        JanusUtils.jsonPut(jSONObject, "transaction", janusTransaction2.transactionId);
        this.wsClient.send(jSONObject.toString());
        JanusHandle janusHandle = this.handleMap.get(bigInteger);
        if (janusHandle == null) {
            return;
        }
        this.feedMap.remove(janusHandle.feedId);
        this.handleMap.remove(janusHandle.handleId);
    }

    private void destroy() throws JSONException {
        checkIfCalledOnValidThread();
        BigInteger bigInteger = this.sessionId;
        BigInteger bigInteger2 = BigInteger.ZERO;
        if (bigInteger == bigInteger2) {
            SDKLog.w(TAG, "destroy() for sessionid 0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JanusUtils.jsonPut(jSONObject, "janus", "destroy");
        JanusUtils.jsonPut(jSONObject, "session_id", this.sessionId);
        JanusUtils.jsonPut(jSONObject, "transaction", JanusUtils.randomString(12));
        this.wsClient.send(jSONObject.toString());
        setState(JanusCommon.JanusServerState.CLOSED);
        this.sessionId = bigInteger2;
    }

    private void disconnect() throws JSONException {
        destroy();
        this.transactionMap.clear();
        this.handleMap.clear();
        this.feedMap.clear();
        WebSocketChannelClient webSocketChannelClient = this.wsClient;
        if (webSocketChannelClient != null) {
            webSocketChannelClient.disconnect(true);
            this.wsClient = null;
        }
    }

    private void checkIfCalledOnValidThread() {
        if (Thread.currentThread() != this.handler.getLooper().getThread()) {
            throw new IllegalStateException("WebSocket method is not called on valid thread");
        }
    }

    private void setState(JanusCommon.JanusServerState janusServerState) {
        if (janusServerState != JanusCommon.JanusServerState.ERROR) {
            this.state = janusServerState;
        }
    }

    private String checkError(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return str2;
        }
        String strOptString = jSONObject.optString(str);
        if (!strOptString.equals("")) {
            str2 = strOptString;
        }
        return str2;
    }

    private void reportError(final String str) {
        SDKLog.e(TAG, str);
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.14
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient videoLiveClient = VideoLiveClient.this;
                JanusCommon.JanusServerState janusServerState = videoLiveClient.state;
                JanusCommon.JanusServerState janusServerState2 = JanusCommon.JanusServerState.ERROR;
                if (janusServerState != janusServerState2) {
                    videoLiveClient.destroy();
                    VideoLiveClient.this.setState(janusServerState2);
                    VideoLiveClient.this.events.onChannelError(str);
                }
            }
        });
    }

    private void reportNotification(String str) {
    }

    public void connectToServer(JanusCommon.JanusConnectionParameters janusConnectionParameters) {
        this.connectionParameters = janusConnectionParameters;
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.1
            @Override // java.lang.Runnable
            public void run() {
                VideoLiveClient.this.init();
            }
        });
    }

    public void disconnectFromServer() {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.2
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient.this.disconnect();
                VideoLiveClient.this.handler.getLooper().quit();
            }
        });
        this.handlerThread.quitSafely();
    }

    public void publisherCreateOffer(final BigInteger bigInteger, final SessionDescription sessionDescription) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.3
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient.this.createOffer(bigInteger, sessionDescription);
            }
        });
    }

    public void subscriberCreateAnswer(final BigInteger bigInteger, final SessionDescription sessionDescription) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.4
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient.this.createAnswer(bigInteger, sessionDescription);
            }
        });
    }

    public void trickleCandidate(final BigInteger bigInteger, final IceCandidate iceCandidate) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.5
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient.this.trickle(bigInteger, iceCandidate);
            }
        });
    }

    public void trickleCandidateComplete(final BigInteger bigInteger) {
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.VideoLiveClient.6
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                VideoLiveClient.this.trickleComplete(bigInteger);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0513 A[Catch: all -> 0x0555, JSONException -> 0x0559, TryCatch #1 {JSONException -> 0x0559, blocks: (B:7:0x0036, B:9:0x003d, B:10:0x0047, B:12:0x0050, B:13:0x0059, B:14:0x0065, B:16:0x006e, B:18:0x0074, B:20:0x0082, B:22:0x0092, B:25:0x009e, B:28:0x00a9, B:30:0x00b3, B:31:0x00bb, B:33:0x00d5, B:35:0x00df, B:37:0x00e8, B:39:0x00f1, B:41:0x00fa, B:43:0x0101, B:44:0x010a, B:45:0x0118, B:47:0x0123, B:48:0x0139, B:50:0x0144, B:52:0x014e, B:56:0x015c, B:58:0x0164, B:60:0x016f, B:61:0x0185, B:62:0x0190, B:63:0x01b5, B:67:0x01d1, B:69:0x01db, B:73:0x01e9, B:75:0x01f1, B:77:0x01fc, B:78:0x020a, B:79:0x0215, B:80:0x023a, B:84:0x0256, B:86:0x025f, B:88:0x0268, B:91:0x0275, B:94:0x028c, B:98:0x029b, B:100:0x02a4, B:102:0x02ad, B:105:0x02c4, B:109:0x02d3, B:111:0x02de, B:112:0x02f6, B:113:0x02fc, B:117:0x030c, B:120:0x0316, B:122:0x032b, B:123:0x0331, B:126:0x0342, B:128:0x034c, B:129:0x0367, B:131:0x0371, B:132:0x03ae, B:134:0x03b8, B:135:0x03e2, B:138:0x03ef, B:140:0x03f9, B:142:0x0407, B:146:0x0413, B:147:0x041e, B:148:0x0425, B:153:0x0443, B:155:0x044d, B:157:0x0470, B:161:0x047f, B:163:0x0487, B:166:0x0494, B:167:0x049e, B:168:0x04b1, B:169:0x04c1, B:171:0x04cb, B:176:0x04e2, B:177:0x04ed, B:179:0x04f8, B:183:0x0506, B:184:0x0513, B:185:0x053a), top: B:198:0x0036, outer: #0 }] */
    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onWebSocketMessage(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.webrtc.VideoLiveClient.onWebSocketMessage(java.lang.String):void");
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketOpen() throws JSONException {
        SDKLog.d(TAG, "onWebSocketOpen succ,start create..");
        create();
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketClose() {
        this.events.onChannelClose();
    }

    @Override // com.autel.webrtc.WebSocketChannelClient.WebSocketChannelEvents
    public void onWebSocketError(String str) {
        reportError(e.a("WebSocket error: ", str));
    }

    public void sendMessageToWebRtc(String str) {
        WebSocketChannelClient webSocketChannelClient = this.wsClient;
        if (webSocketChannelClient != null) {
            webSocketChannelClient.send(str);
        }
    }
}
