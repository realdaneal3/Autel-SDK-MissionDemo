package de.tavendo.autobahn;

import java.net.URI;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage.class */
public class WebSocketMessage {

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$BinaryMessage.class */
    public static class BinaryMessage extends Message {
        public byte[] mPayload;

        public BinaryMessage(byte[] bArr) {
            this.mPayload = bArr;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$ClientHandshake.class */
    public static class ClientHandshake extends Message {
        private final URI mURI;
        private final URI mOrigin;
        private final String[] mSubprotocols;

        public ClientHandshake(URI uri) {
            this.mURI = uri;
            this.mOrigin = null;
            this.mSubprotocols = null;
        }

        public ClientHandshake(URI uri, URI uri2, String[] strArr) {
            this.mURI = uri;
            this.mOrigin = uri2;
            this.mSubprotocols = strArr;
        }

        public URI getURI() {
            return this.mURI;
        }

        public URI getOrigin() {
            return this.mOrigin;
        }

        public String[] getSubprotocols() {
            return this.mSubprotocols;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Close.class */
    public static class Close extends Message {
        private int mCode;
        private String mReason;

        public Close() {
            this.mCode = 1011;
            this.mReason = null;
        }

        public Close(int i) {
            this.mCode = i;
            this.mReason = null;
        }

        public Close(int i, String str) {
            this.mCode = i;
            this.mReason = str;
        }

        public int getCode() {
            return this.mCode;
        }

        public String getReason() {
            return this.mReason;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$ConnectionLost.class */
    public static class ConnectionLost extends Message {
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Error.class */
    public static class Error extends Message {
        public Exception mException;

        public Error(Exception exc) {
            this.mException = exc;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Message.class */
    public static class Message {
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Ping.class */
    public static class Ping extends Message {
        public byte[] mPayload;

        public Ping() {
            this.mPayload = null;
        }

        public Ping(byte[] bArr) {
            this.mPayload = bArr;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Pong.class */
    public static class Pong extends Message {
        public byte[] mPayload;

        public Pong() {
            this.mPayload = null;
        }

        public Pong(byte[] bArr) {
            this.mPayload = bArr;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$ProtocolViolation.class */
    public static class ProtocolViolation extends Message {
        public WebSocketException mException;

        public ProtocolViolation(WebSocketException webSocketException) {
            this.mException = webSocketException;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$Quit.class */
    public static class Quit extends Message {
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$RawTextMessage.class */
    public static class RawTextMessage extends Message {
        public byte[] mPayload;

        public RawTextMessage(byte[] bArr) {
            this.mPayload = bArr;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$ServerError.class */
    public static class ServerError extends Message {
        public int mStatusCode;
        public String mStatusMessage;

        public ServerError(int i, String str) {
            this.mStatusCode = i;
            this.mStatusMessage = str;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$ServerHandshake.class */
    public static class ServerHandshake extends Message {
        public boolean mSuccess;

        public ServerHandshake(boolean z) {
            this.mSuccess = z;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$TextMessage.class */
    public static class TextMessage extends Message {
        public String mPayload;

        public TextMessage(String str) {
            this.mPayload = str;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketMessage$WebSocketCloseCode.class */
    public static class WebSocketCloseCode {
        public static final int NORMAL = 1000;
        public static final int ENDPOINT_GOING_AWAY = 1001;
        public static final int ENDPOINT_PROTOCOL_ERROR = 1002;
        public static final int ENDPOINT_UNSUPPORTED_DATA_TYPE = 1003;
        public static final int RESERVED = 1004;
        public static final int RESERVED_NO_STATUS = 1005;
        public static final int RESERVED_NO_CLOSING_HANDSHAKE = 1006;
        public static final int ENDPOINT_BAD_DATA = 1007;
        public static final int POLICY_VIOLATION = 1008;
        public static final int MESSAGE_TOO_BIG = 1009;
        public static final int ENDPOINT_NEEDS_EXTENSION = 1010;
        public static final int UNEXPECTED_CONDITION = 1011;
        public static final int RESERVED_TLS_REQUIRED = 1015;
    }
}
