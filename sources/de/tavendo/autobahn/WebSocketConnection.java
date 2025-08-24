package de.tavendo.autobahn;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import de.tavendo.autobahn.WebSocket;
import de.tavendo.autobahn.WebSocketMessage;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.URI;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketConnection.class */
public class WebSocketConnection implements WebSocket {
    private static final String TAG = "de.tavendo.autobahn.WebSocketConnection";
    private static final String WS_URI_SCHEME = "ws";
    private static final String WSS_URI_SCHEME = "wss";
    private static final String WS_WRITER = "WebSocketWriter";
    private static final String WS_READER = "WebSocketReader";
    private final Handler mHandler;
    private WebSocketReader mWebSocketReader;
    private WebSocketWriter mWebSocketWriter;
    private Socket mSocket;
    private SocketThread mSocketThread;
    private URI mWebSocketURI;
    private String[] mWebSocketSubprotocols;
    private WeakReference<WebSocket.WebSocketConnectionObserver> mWebSocketConnectionObserver;
    private WebSocketOptions mWebSocketOptions;
    private boolean mPreviousConnection = false;

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketConnection$SocketThread.class */
    public static class SocketThread extends Thread {
        private static final String WS_CONNECTOR = "WebSocketConnector";
        private final URI mWebSocketURI;
        private Socket mSocket = null;
        private String mFailureMessage = null;
        private Handler mHandler;

        public SocketThread(URI uri, WebSocketOptions webSocketOptions) {
            setName(WS_CONNECTOR);
            this.mWebSocketURI = uri;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.mHandler = new Handler();
            synchronized (this) {
                notifyAll();
            }
            Looper.loop();
            Log.d(WebSocketConnection.TAG, "SocketThread exited.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void startConnection() {
            try {
                String host = this.mWebSocketURI.getHost();
                int port = this.mWebSocketURI.getPort();
                int i = port;
                if (port == -1) {
                    i = this.mWebSocketURI.getScheme().equals(WebSocketConnection.WSS_URI_SCHEME) ? 443 : 80;
                }
                this.mSocket = (this.mWebSocketURI.getScheme().equalsIgnoreCase(WebSocketConnection.WSS_URI_SCHEME) ? SSLSocketFactory.getDefault() : SocketFactory.getDefault()).createSocket(host, i);
            } catch (IOException unused) {
                this.mFailureMessage = getLocalizedMessage();
            }
            synchronized (this) {
                notifyAll();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void stopConnection() throws IOException {
            try {
                this.mSocket.close();
                this.mSocket = null;
            } catch (IOException unused) {
                this.mFailureMessage = getLocalizedMessage();
            }
        }

        public Handler getHandler() {
            return this.mHandler;
        }

        public Socket getSocket() {
            return this.mSocket;
        }

        public String getFailureMessage() {
            return this.mFailureMessage;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketConnection$ThreadHandler.class */
    public static class ThreadHandler extends Handler {
        private final WeakReference<WebSocketConnection> mWebSocketConnection;

        public ThreadHandler(WebSocketConnection webSocketConnection) {
            this.mWebSocketConnection = new WeakReference<>(webSocketConnection);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws InterruptedException {
            WebSocketConnection webSocketConnection = this.mWebSocketConnection.get();
            if (webSocketConnection != null) {
                webSocketConnection.handleMessage(message);
            }
        }
    }

    public WebSocketConnection() {
        Log.d(TAG, "WebSocket connection created.");
        this.mHandler = new ThreadHandler(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [de.tavendo.autobahn.WebSocketConnection] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v21, types: [de.tavendo.autobahn.WebSocketWriter, java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r0v22, types: [de.tavendo.autobahn.WebSocketConnection] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [de.tavendo.autobahn.WebSocketReader, java.lang.Thread] */
    private void failConnection(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification webSocketCloseNotification, String str) throws InterruptedException {
        String str2 = TAG;
        Log.d(str2, "fail connection [code = " + webSocketCloseNotification + ", reason = " + str);
        WebSocketReader webSocketReader = this.mWebSocketReader;
        if (webSocketReader != null) {
            ?? r0 = this;
            webSocketReader.quit();
            try {
                r0 = r0.mWebSocketReader;
                r0.join();
            } catch (InterruptedException unused) {
                r0.printStackTrace();
            }
        } else {
            Log.d(str2, "mReader already NULL");
        }
        WebSocketWriter webSocketWriter = this.mWebSocketWriter;
        if (webSocketWriter != null) {
            ?? r02 = this;
            webSocketWriter.forward(new WebSocketMessage.Quit());
            try {
                r02 = r02.mWebSocketWriter;
                r02.join();
            } catch (InterruptedException unused2) {
                r02.printStackTrace();
            }
        } else {
            Log.d(TAG, "mWriter already NULL");
        }
        if (this.mSocket != null) {
            this.mSocketThread.getHandler().post(new Runnable() { // from class: de.tavendo.autobahn.WebSocketConnection.1
                @Override // java.lang.Runnable
                public void run() throws IOException {
                    WebSocketConnection.this.mSocketThread.stopConnection();
                }
            });
        } else {
            Log.d(TAG, "mTransportChannel already NULL");
        }
        this.mSocketThread.getHandler().post(new Runnable() { // from class: de.tavendo.autobahn.WebSocketConnection.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.myLooper().quit();
            }
        });
        onClose(webSocketCloseNotification, str);
        Log.d(TAG, "worker threads stopped");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [de.tavendo.autobahn.WebSocketConnection] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [de.tavendo.autobahn.WebSocketConnection, java.lang.Throwable] */
    private void connect() {
        ?? r0 = this;
        SocketThread socketThread = new SocketThread(this.mWebSocketURI, this.mWebSocketOptions);
        this.mSocketThread = socketThread;
        socketThread.start();
        synchronized (r0.mSocketThread) {
            try {
                r0.mSocketThread.wait();
            } catch (InterruptedException unused) {
            }
            r0 = this;
        }
        r0.mSocketThread.getHandler().post(new Runnable() { // from class: de.tavendo.autobahn.WebSocketConnection.3
            @Override // java.lang.Runnable
            public void run() {
                WebSocketConnection.this.mSocketThread.startConnection();
            }
        });
        synchronized (r0.mSocketThread) {
            try {
                r0.mSocketThread.wait();
            } catch (InterruptedException unused2) {
            }
        }
        Socket socket = this.mSocketThread.getSocket();
        this.mSocket = socket;
        if (socket == null) {
            onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.CANNOT_CONNECT, this.mSocketThread.getFailureMessage());
            return;
        }
        if (!socket.isConnected()) {
            onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.CANNOT_CONNECT, "could not connect to WebSockets server");
            return;
        }
        try {
            createReader();
            createWriter();
            this.mWebSocketWriter.forward(new WebSocketMessage.ClientHandshake(this.mWebSocketURI, null, this.mWebSocketSubprotocols));
        } catch (Exception e) {
            onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.INTERNAL_ERROR, e.getLocalizedMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v9 */
    private void onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification webSocketCloseNotification, String str) {
        boolean zScheduleReconnect = false;
        if (webSocketCloseNotification == WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.CANNOT_CONNECT || webSocketCloseNotification == WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.CONNECTION_LOST) {
            zScheduleReconnect = scheduleReconnect();
        }
        WebSocket.WebSocketConnectionObserver webSocketConnectionObserver = this.mWebSocketConnectionObserver.get();
        if (webSocketConnectionObserver == null) {
            Log.d(TAG, "WebSocketObserver null");
            return;
        }
        ?? r0 = zScheduleReconnect;
        try {
            if (r0 != 0) {
                WebSocket.WebSocketConnectionObserver webSocketConnectionObserver2 = webSocketConnectionObserver;
                webSocketConnectionObserver2.onClose(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.RECONNECT, str);
                r0 = webSocketConnectionObserver2;
            } else {
                WebSocket.WebSocketConnectionObserver webSocketConnectionObserver3 = webSocketConnectionObserver;
                webSocketConnectionObserver3.onClose(webSocketCloseNotification, str);
                r0 = webSocketConnectionObserver3;
            }
        } catch (Exception unused) {
            r0.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) throws InterruptedException {
        WebSocket.WebSocketConnectionObserver webSocketConnectionObserver = this.mWebSocketConnectionObserver.get();
        Object obj = message.obj;
        if (obj instanceof WebSocketMessage.TextMessage) {
            WebSocketMessage.TextMessage textMessage = (WebSocketMessage.TextMessage) obj;
            if (webSocketConnectionObserver != null) {
                webSocketConnectionObserver.onTextMessage(textMessage.mPayload);
                return;
            } else {
                Log.d(TAG, "could not call onTextMessage() .. handler already NULL");
                return;
            }
        }
        if (obj instanceof WebSocketMessage.RawTextMessage) {
            WebSocketMessage.RawTextMessage rawTextMessage = (WebSocketMessage.RawTextMessage) obj;
            if (webSocketConnectionObserver != null) {
                webSocketConnectionObserver.onRawTextMessage(rawTextMessage.mPayload);
                return;
            } else {
                Log.d(TAG, "could not call onRawTextMessage() .. handler already NULL");
                return;
            }
        }
        if (obj instanceof WebSocketMessage.BinaryMessage) {
            WebSocketMessage.BinaryMessage binaryMessage = (WebSocketMessage.BinaryMessage) obj;
            if (webSocketConnectionObserver != null) {
                webSocketConnectionObserver.onBinaryMessage(binaryMessage.mPayload);
                return;
            } else {
                Log.d(TAG, "could not call onBinaryMessage() .. handler already NULL");
                return;
            }
        }
        if (obj instanceof WebSocketMessage.Ping) {
            Log.d(TAG, "WebSockets Ping received");
            WebSocketMessage.Pong pong = new WebSocketMessage.Pong();
            pong.mPayload = ((WebSocketMessage.Ping) obj).mPayload;
            this.mWebSocketWriter.forward(pong);
            return;
        }
        if (obj instanceof WebSocketMessage.Pong) {
            Log.d(TAG, "WebSockets Pong received" + ((WebSocketMessage.Pong) obj).mPayload);
            return;
        }
        if (obj instanceof WebSocketMessage.Close) {
            WebSocketMessage.Close close = (WebSocketMessage.Close) obj;
            Log.d(TAG, "WebSockets Close received (" + close.getCode() + " - " + close.getReason() + ")");
            this.mWebSocketWriter.forward(new WebSocketMessage.Close(1000));
            return;
        }
        if (obj instanceof WebSocketMessage.ServerHandshake) {
            String str = TAG;
            Log.d(str, "opening handshake received");
            if (((WebSocketMessage.ServerHandshake) obj).mSuccess) {
                if (webSocketConnectionObserver != null) {
                    webSocketConnectionObserver.onOpen();
                } else {
                    Log.d(str, "could not call onOpen() .. handler already NULL");
                }
                this.mPreviousConnection = true;
                return;
            }
            return;
        }
        if (obj instanceof WebSocketMessage.ConnectionLost) {
            failConnection(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.CONNECTION_LOST, "WebSockets connection lost");
            return;
        }
        if (obj instanceof WebSocketMessage.ProtocolViolation) {
            failConnection(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.PROTOCOL_ERROR, "WebSockets protocol violation");
            return;
        }
        if (obj instanceof WebSocketMessage.Error) {
            failConnection(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.INTERNAL_ERROR, "WebSockets internal error (" + ((WebSocketMessage.Error) obj).mException.toString() + ")");
        } else if (!(obj instanceof WebSocketMessage.ServerError)) {
            processAppMessage(obj);
        } else {
            WebSocketMessage.ServerError serverError = (WebSocketMessage.ServerError) obj;
            failConnection(WebSocket.WebSocketConnectionObserver.WebSocketCloseNotification.SERVER_ERROR, "Server error " + serverError.mStatusCode + " (" + serverError.mStatusMessage + ")");
        }
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void sendTextMessage(String str) {
        this.mWebSocketWriter.forward(new WebSocketMessage.TextMessage(str));
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void sendRawTextMessage(byte[] bArr) {
        this.mWebSocketWriter.forward(new WebSocketMessage.RawTextMessage(bArr));
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void sendBinaryMessage(byte[] bArr) {
        this.mWebSocketWriter.forward(new WebSocketMessage.BinaryMessage(bArr));
    }

    @Override // de.tavendo.autobahn.WebSocket
    public boolean isConnected() {
        Socket socket = this.mSocket;
        return (socket == null || !socket.isConnected() || this.mSocket.isClosed()) ? false : true;
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void connect(URI uri, WebSocket.WebSocketConnectionObserver webSocketConnectionObserver) throws WebSocketException {
        connect(uri, webSocketConnectionObserver, new WebSocketOptions());
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void connect(URI uri, WebSocket.WebSocketConnectionObserver webSocketConnectionObserver, WebSocketOptions webSocketOptions) throws WebSocketException {
        connect(uri, null, webSocketConnectionObserver, webSocketOptions);
    }

    public void connect(URI uri, String[] strArr, WebSocket.WebSocketConnectionObserver webSocketConnectionObserver, WebSocketOptions webSocketOptions) throws WebSocketException {
        if (isConnected()) {
            throw new WebSocketException("already connected");
        }
        if (uri == null) {
            throw new WebSocketException("WebSockets URI null.");
        }
        this.mWebSocketURI = uri;
        if (!uri.getScheme().equals(WS_URI_SCHEME) && !this.mWebSocketURI.getScheme().equals(WSS_URI_SCHEME)) {
            throw new WebSocketException("unsupported scheme for WebSockets URI");
        }
        this.mWebSocketSubprotocols = strArr;
        this.mWebSocketConnectionObserver = new WeakReference<>(webSocketConnectionObserver);
        this.mWebSocketOptions = new WebSocketOptions(webSocketOptions);
        connect();
    }

    @Override // de.tavendo.autobahn.WebSocket
    public void disconnect() {
        WebSocketWriter webSocketWriter = this.mWebSocketWriter;
        if (webSocketWriter == null || !webSocketWriter.isAlive()) {
            Log.d(TAG, "Could not send WebSocket Close .. writer already null");
        } else {
            this.mWebSocketWriter.forward(new WebSocketMessage.Close());
        }
        this.mPreviousConnection = false;
    }

    public boolean reconnect() {
        if (isConnected() || this.mWebSocketURI == null) {
            return false;
        }
        connect();
        return true;
    }

    public boolean scheduleReconnect() {
        int reconnectInterval = this.mWebSocketOptions.getReconnectInterval();
        Socket socket = this.mSocket;
        boolean z = socket != null && socket.isConnected() && this.mPreviousConnection && reconnectInterval > 0;
        if (z) {
            Log.d(TAG, "WebSocket reconnection scheduled");
            this.mHandler.postDelayed(new Runnable() { // from class: de.tavendo.autobahn.WebSocketConnection.4
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(WebSocketConnection.TAG, "WebSocket reconnecting...");
                    WebSocketConnection.this.reconnect();
                }
            }, reconnectInterval);
        }
        return z;
    }

    public void processAppMessage(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void createWriter() {
        WebSocketWriter webSocketWriter = new WebSocketWriter(this.mHandler, this.mSocket, this.mWebSocketOptions, WS_WRITER);
        this.mWebSocketWriter = webSocketWriter;
        webSocketWriter.start();
        synchronized (this.mWebSocketWriter) {
            try {
                this.mWebSocketWriter.wait();
            } catch (InterruptedException unused) {
            }
        }
        Log.d(TAG, "WebSocket writer created and started.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void createReader() {
        WebSocketReader webSocketReader = new WebSocketReader(this.mHandler, this.mSocket, this.mWebSocketOptions, WS_READER);
        this.mWebSocketReader = webSocketReader;
        webSocketReader.start();
        synchronized (this.mWebSocketReader) {
            try {
                this.mWebSocketReader.wait();
            } catch (InterruptedException unused) {
            }
        }
        Log.d(TAG, "WebSocket reader created and started.");
    }
}
