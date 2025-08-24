package de.tavendo.autobahn;

import java.net.URI;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocket.class */
public interface WebSocket {
    public static final String UTF8_ENCODING = "UTF-8";

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocket$WebSocketConnectionObserver.class */
    public interface WebSocketConnectionObserver {

        /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocket$WebSocketConnectionObserver$WebSocketCloseNotification.class */
        public enum WebSocketCloseNotification {
            NORMAL,
            CANNOT_CONNECT,
            CONNECTION_LOST,
            PROTOCOL_ERROR,
            INTERNAL_ERROR,
            SERVER_ERROR,
            RECONNECT;

            /* renamed from: values, reason: to resolve conflict with enum method */
            public static WebSocketCloseNotification[] valuesCustom() {
                WebSocketCloseNotification[] webSocketCloseNotificationArrValuesCustom = values();
                int length = webSocketCloseNotificationArrValuesCustom.length;
                WebSocketCloseNotification[] webSocketCloseNotificationArr = new WebSocketCloseNotification[length];
                System.arraycopy(webSocketCloseNotificationArrValuesCustom, 0, webSocketCloseNotificationArr, 0, length);
                return webSocketCloseNotificationArr;
            }
        }

        void onOpen();

        void onClose(WebSocketCloseNotification webSocketCloseNotification, String str);

        void onTextMessage(String str);

        void onRawTextMessage(byte[] bArr);

        void onBinaryMessage(byte[] bArr);
    }

    void connect(URI uri, WebSocketConnectionObserver webSocketConnectionObserver);

    void connect(URI uri, WebSocketConnectionObserver webSocketConnectionObserver, WebSocketOptions webSocketOptions);

    void disconnect();

    boolean isConnected();

    void sendBinaryMessage(byte[] bArr);

    void sendRawTextMessage(byte[] bArr);

    void sendTextMessage(String str);
}
