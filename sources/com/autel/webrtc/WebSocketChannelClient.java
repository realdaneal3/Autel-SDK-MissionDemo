package com.autel.webrtc;

import android.os.Handler;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import de.tavendo.autobahn.WebSocket;
import de.tavendo.autobahn.WebSocketConnection;
import de.tavendo.autobahn.WebSocketException;
import de.tavendo.autobahn.WebSocketOptions;
import java.net.URI;
import java.net.URISyntaxException;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebSocketChannelClient.class */
public class WebSocketChannelClient {
    private static final String TAG = "WebSocketChannelClient";
    private static final int CLOSE_TIMEOUT = 1000;
    private final WebSocketChannelEvents events;
    private final Handler handler;
    private WebSocketConnection ws;
    private String[] subProtocols;
    private WebSocketObserver wsObserver;
    private boolean closeEvent;
    private final Object closeEventLock = new Object();
    private WebSocketConnectionState state = WebSocketConnectionState.NEW;
    private String wsServerUrl = "";

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebSocketChannelClient$WebSocketChannelEvents.class */
    public interface WebSocketChannelEvents {
        void onWebSocketMessage(String str);

        void onWebSocketOpen();

        void onWebSocketClose();

        void onWebSocketError(String str);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebSocketChannelClient$WebSocketConnectionState.class */
    public enum WebSocketConnectionState {
        NEW,
        CONNECTED,
        CLOSED,
        ERROR
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebSocketChannelClient$WebSocketObserver.class */
    public class WebSocketObserver implements WebSocket.WebSocketConnectionObserver {
        private WebSocketObserver() {
        }

        @Override // de.tavendo.autobahn.WebSocket.WebSocketConnectionObserver
        public void onOpen() {
            SDKLog.d(WebSocketChannelClient.TAG, p0.a("WebSocket connection opened to: ").append(WebSocketChannelClient.this.wsServerUrl).toString());
            WebSocketChannelClient.this.handler.post(new Runnable() { // from class: com.autel.webrtc.WebSocketChannelClient.WebSocketObserver.1
                @Override // java.lang.Runnable
                public void run() {
                    WebSocketChannelClient webSocketChannelClient = WebSocketChannelClient.this;
                    WebSocketConnectionState webSocketConnectionState = webSocketChannelClient.state;
                    WebSocketConnectionState webSocketConnectionState2 = WebSocketConnectionState.CONNECTED;
                    if (webSocketConnectionState != webSocketConnectionState2) {
                        webSocketChannelClient.state = webSocketConnectionState2;
                        webSocketChannelClient.events.onWebSocketOpen();
                    }
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // de.tavendo.autobahn.WebSocket.WebSocketConnectionObserver
        public void onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification webSocketCloseNotification, String str) {
            SDKLog.d(WebSocketChannelClient.TAG, "WebSocket connection closed. Code: " + webSocketCloseNotification + ". Reason: " + str + ". State: " + WebSocketChannelClient.this.state);
            synchronized (WebSocketChannelClient.this.closeEventLock) {
                WebSocketChannelClient webSocketChannelClient = WebSocketChannelClient.this;
                webSocketChannelClient.closeEvent = true;
                webSocketChannelClient.closeEventLock.notify();
            }
            WebSocketChannelClient.this.handler.post(new Runnable() { // from class: com.autel.webrtc.WebSocketChannelClient.WebSocketObserver.2
                @Override // java.lang.Runnable
                public void run() {
                    WebSocketChannelClient webSocketChannelClient2 = WebSocketChannelClient.this;
                    WebSocketConnectionState webSocketConnectionState = webSocketChannelClient2.state;
                    WebSocketConnectionState webSocketConnectionState2 = WebSocketConnectionState.CLOSED;
                    if (webSocketConnectionState != webSocketConnectionState2) {
                        webSocketChannelClient2.state = webSocketConnectionState2;
                        webSocketChannelClient2.events.onWebSocketClose();
                    }
                }
            });
        }

        @Override // de.tavendo.autobahn.WebSocket.WebSocketConnectionObserver
        public void onTextMessage(final String str) {
            SDKLog.d(WebSocketChannelClient.TAG, "WSS->C: " + str);
            WebSocketChannelClient.this.handler.post(new Runnable() { // from class: com.autel.webrtc.WebSocketChannelClient.WebSocketObserver.3
                @Override // java.lang.Runnable
                public void run() {
                    WebSocketChannelClient webSocketChannelClient = WebSocketChannelClient.this;
                    if (webSocketChannelClient.state == WebSocketConnectionState.CONNECTED) {
                        webSocketChannelClient.events.onWebSocketMessage(str);
                    }
                }
            });
        }

        @Override // de.tavendo.autobahn.WebSocket.WebSocketConnectionObserver
        public void onRawTextMessage(byte[] bArr) {
        }

        @Override // de.tavendo.autobahn.WebSocket.WebSocketConnectionObserver
        public void onBinaryMessage(byte[] bArr) {
        }
    }

    public WebSocketChannelClient(Handler handler, WebSocketChannelEvents webSocketChannelEvents) {
        this.handler = handler;
        this.events = webSocketChannelEvents;
    }

    private void reportError(final String str) {
        SDKLog.e(TAG, str);
        this.handler.post(new Runnable() { // from class: com.autel.webrtc.WebSocketChannelClient.1
            @Override // java.lang.Runnable
            public void run() {
                WebSocketChannelClient webSocketChannelClient = WebSocketChannelClient.this;
                WebSocketConnectionState webSocketConnectionState = webSocketChannelClient.state;
                WebSocketConnectionState webSocketConnectionState2 = WebSocketConnectionState.ERROR;
                if (webSocketConnectionState != webSocketConnectionState2) {
                    webSocketChannelClient.state = webSocketConnectionState2;
                    webSocketChannelClient.events.onWebSocketError(str);
                }
            }
        });
    }

    private void checkIfCalledOnValidThread() {
        if (Thread.currentThread() != this.handler.getLooper().getThread()) {
            throw new IllegalStateException("WebSocket method is not called on valid thread");
        }
    }

    public WebSocketConnectionState getState() {
        return this.state;
    }

    public void connect(String str, String[] strArr) {
        checkIfCalledOnValidThread();
        if (this.state != WebSocketConnectionState.NEW) {
            SDKLog.e(TAG, "WebSocket is already connected.");
            return;
        }
        this.wsServerUrl = str;
        this.subProtocols = strArr;
        this.closeEvent = false;
        SDKLog.d(TAG, "Connecting WebSocket to: " + str);
        this.ws = new WebSocketConnection();
        this.wsObserver = new WebSocketObserver();
        try {
            this.ws.connect(new URI(this.wsServerUrl), strArr, this.wsObserver, new WebSocketOptions());
        } catch (WebSocketException e) {
            reportError(p0.a("WebSocket connection error: ").append(e.getMessage()).toString());
        } catch (URISyntaxException e2) {
            reportError(p0.a("URI error: ").append(e2.getMessage()).toString());
        }
    }

    public void send(String str) {
        checkIfCalledOnValidThread();
        if (this.state != WebSocketConnectionState.CONNECTED) {
            SDKLog.w(TAG, p0.a("WebSocket send message in non-connection state. State: ").append(this.state).toString());
            return;
        }
        SDKLog.d(TAG, "C->WSS: " + str);
        if (this.ws.isConnected()) {
            this.ws.sendTextMessage(str);
        }
    }

    public void disconnect(boolean z) {
        checkIfCalledOnValidThread();
        SDKLog.d(TAG, p0.a("Disconnect WebSocket. State: ").append(this.state).toString());
        WebSocketConnectionState webSocketConnectionState = this.state;
        if (webSocketConnectionState == WebSocketConnectionState.CONNECTED || webSocketConnectionState == WebSocketConnectionState.ERROR) {
            this.ws.disconnect();
            this.state = WebSocketConnectionState.CLOSED;
            if (z) {
                synchronized (this.closeEventLock) {
                    while (!this.closeEvent) {
                        try {
                            this.closeEventLock.wait(1000L);
                            break;
                        } catch (InterruptedException e) {
                            SDKLog.e(TAG, "Wait error: " + e.toString());
                        }
                    }
                }
            }
        }
        SDKLog.d(TAG, "Disconnecting WebSocket done.");
    }
}
