package de.tavendo.autobahn;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.util.Log;
import de.tavendo.autobahn.WebSocketMessage;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Random;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketWriter.class */
public class WebSocketWriter extends Thread {
    private static final String TAG = WebSocketWriter.class.getCanonicalName();
    private static final int WEB_SOCKETS_VERSION = 13;
    private static final String CRLF = "\r\n";
    private final Random mRandom;
    private final Handler mWebSocketConnectionHandler;
    private final WebSocketOptions mWebSocketOptions;
    private final ByteBuffer mApplicationBuffer;
    private final Socket mSocket;
    private OutputStream mOutputStream;
    private Handler mHandler;

    /* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketWriter$ThreadHandler.class */
    public static class ThreadHandler extends Handler {
        private final WeakReference<WebSocketWriter> mWebSocketWriterReference;

        public ThreadHandler(WebSocketWriter webSocketWriter) {
            this.mWebSocketWriterReference = new WeakReference<>(webSocketWriter);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            WebSocketWriter webSocketWriter = this.mWebSocketWriterReference.get();
            if (webSocketWriter != null) {
                webSocketWriter.writeMessageToBuffer(message);
            }
        }
    }

    public WebSocketWriter(Handler handler, Socket socket, WebSocketOptions webSocketOptions, String str) {
        super(str);
        this.mRandom = new Random();
        this.mWebSocketConnectionHandler = handler;
        this.mWebSocketOptions = webSocketOptions;
        this.mSocket = socket;
        this.mApplicationBuffer = ByteBuffer.allocate(webSocketOptions.getMaxFramePayloadSize() + 14);
        Log.d(TAG, "WebSocket writer created.");
    }

    private void notify(Object obj) {
        Message messageObtainMessage = this.mWebSocketConnectionHandler.obtainMessage();
        messageObtainMessage.obj = obj;
        this.mWebSocketConnectionHandler.sendMessage(messageObtainMessage);
    }

    private String newHandshakeKey() {
        byte[] bArr = new byte[16];
        this.mRandom.nextBytes(bArr);
        return Base64.encodeToString(bArr, 2);
    }

    private byte[] newFrameMask() {
        byte[] bArr = new byte[4];
        this.mRandom.nextBytes(bArr);
        return bArr;
    }

    private void sendClientHandshake(WebSocketMessage.ClientHandshake clientHandshake) {
        String path = clientHandshake.getURI().getPath();
        String str = path;
        if (path == null || str.length() == 0) {
            str = "/";
        }
        String query = clientHandshake.getURI().getQuery();
        if (query != null && query.length() > 0) {
            str = str + "?" + query;
        }
        this.mApplicationBuffer.put(("GET " + str + " HTTP/1.1" + CRLF).getBytes());
        this.mApplicationBuffer.put(("Host: " + clientHandshake.getURI().getHost() + CRLF).getBytes());
        this.mApplicationBuffer.put("Upgrade: WebSocket\r\n".getBytes());
        this.mApplicationBuffer.put("Connection: Upgrade\r\n".getBytes());
        this.mApplicationBuffer.put(("Sec-WebSocket-Key: " + newHandshakeKey() + CRLF).getBytes());
        this.mApplicationBuffer.put("Origin: https://www.google.com\r\n".getBytes());
        if (clientHandshake.getSubprotocols() != null && clientHandshake.getSubprotocols().length > 0) {
            this.mApplicationBuffer.put("Sec-WebSocket-Protocol: ".getBytes());
            for (int i = 0; i < clientHandshake.getSubprotocols().length; i++) {
                this.mApplicationBuffer.put(clientHandshake.getSubprotocols()[i].getBytes());
                this.mApplicationBuffer.put(", ".getBytes());
            }
            this.mApplicationBuffer.put(CRLF.getBytes());
        }
        this.mApplicationBuffer.put("Sec-WebSocket-Version: 13\r\n".getBytes());
        this.mApplicationBuffer.put(CRLF.getBytes());
    }

    private void sendClose(WebSocketMessage.Close close) throws WebSocketException, UnsupportedEncodingException {
        byte[] bArr;
        if (close.getCode() <= 0) {
            sendFrame(8, true, null);
            return;
        }
        if (close.getReason() == null || close.getReason().length() > 0) {
            bArr = new byte[2];
        } else {
            byte[] bytes = close.getReason().getBytes(WebSocket.UTF8_ENCODING);
            bArr = new byte[bytes.length + 2];
            for (int i = 0; i < bytes.length; i++) {
                bArr[i + 2] = bytes[i];
            }
        }
        if (bArr.length > 125) {
            throw new WebSocketException("close payload exceeds 125 octets");
        }
        bArr[0] = (byte) ((close.getCode() >> 8) & 255);
        bArr[1] = (byte) (close.getCode() & 255);
        sendFrame(8, true, bArr);
    }

    private void sendPing(WebSocketMessage.Ping ping) throws WebSocketException {
        byte[] bArr = ping.mPayload;
        if (bArr != null && bArr.length > 125) {
            throw new WebSocketException("ping payload exceeds 125 octets");
        }
        sendFrame(9, true, bArr);
    }

    private void sendPong(WebSocketMessage.Pong pong) throws WebSocketException {
        byte[] bArr = pong.mPayload;
        if (bArr != null && bArr.length > 125) {
            throw new WebSocketException("pong payload exceeds 125 octets");
        }
        sendFrame(10, true, bArr);
    }

    private void sendBinaryMessage(WebSocketMessage.BinaryMessage binaryMessage) throws WebSocketException {
        if (binaryMessage.mPayload.length > this.mWebSocketOptions.getMaxMessagePayloadSize()) {
            throw new WebSocketException("message payload exceeds payload limit");
        }
        sendFrame(2, true, binaryMessage.mPayload);
    }

    private void sendTextMessage(WebSocketMessage.TextMessage textMessage) throws WebSocketException, UnsupportedEncodingException {
        byte[] bytes = textMessage.mPayload.getBytes(WebSocket.UTF8_ENCODING);
        if (bytes.length > this.mWebSocketOptions.getMaxMessagePayloadSize()) {
            throw new WebSocketException("message payload exceeds payload limit");
        }
        sendFrame(1, true, bytes);
    }

    private void sendRawTextMessage(WebSocketMessage.RawTextMessage rawTextMessage) throws WebSocketException {
        if (rawTextMessage.mPayload.length > this.mWebSocketOptions.getMaxMessagePayloadSize()) {
            throw new WebSocketException("message payload exceeds payload limit");
        }
        sendFrame(1, true, rawTextMessage.mPayload);
    }

    public void forward(Object obj) {
        Message messageObtainMessage = this.mHandler.obtainMessage();
        messageObtainMessage.obj = obj;
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void sendFrame(int i, boolean z, byte[] bArr) {
        if (bArr != null) {
            sendFrame(i, z, bArr, 0, bArr.length);
        } else {
            sendFrame(i, z, null, 0, 0);
        }
    }

    public void sendFrame(int i, boolean z, byte[] bArr, int i2, int i3) {
        this.mApplicationBuffer.put((byte) ((z ? (byte) (-128) : (byte) 0) | ((byte) i)));
        byte b = this.mWebSocketOptions.getMaskClientFrames() ? Byte.MIN_VALUE : (byte) 0;
        long j = i3;
        if (j <= 125) {
            this.mApplicationBuffer.put((byte) (b | ((byte) j)));
        } else if (j <= 65535) {
            this.mApplicationBuffer.put((byte) (b | 126));
            this.mApplicationBuffer.put(new byte[]{(byte) ((j >> 8) & 255), (byte) (j & 255)});
        } else {
            this.mApplicationBuffer.put((byte) (b | Byte.MAX_VALUE));
            this.mApplicationBuffer.put(new byte[]{(byte) ((j >> 56) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)});
        }
        byte[] bArrNewFrameMask = null;
        if (this.mWebSocketOptions.getMaskClientFrames()) {
            bArrNewFrameMask = newFrameMask();
            this.mApplicationBuffer.put(bArrNewFrameMask[0]);
            this.mApplicationBuffer.put(bArrNewFrameMask[1]);
            this.mApplicationBuffer.put(bArrNewFrameMask[2]);
            this.mApplicationBuffer.put(bArrNewFrameMask[3]);
        }
        if (j > 0) {
            if (this.mWebSocketOptions.getMaskClientFrames()) {
                for (int i4 = 0; i4 < j; i4++) {
                    int i5 = i4 + i2;
                    bArr[i5] = (byte) (bArr[i5] ^ bArrNewFrameMask[i4 % 4]);
                }
            }
            this.mApplicationBuffer.put(bArr, i2, i3);
        }
    }

    public void processMessage(Object obj) throws WebSocketException, UnsupportedEncodingException {
        if (obj instanceof WebSocketMessage.TextMessage) {
            sendTextMessage((WebSocketMessage.TextMessage) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.RawTextMessage) {
            sendRawTextMessage((WebSocketMessage.RawTextMessage) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.BinaryMessage) {
            sendBinaryMessage((WebSocketMessage.BinaryMessage) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.Ping) {
            sendPing((WebSocketMessage.Ping) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.Pong) {
            sendPong((WebSocketMessage.Pong) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.Close) {
            sendClose((WebSocketMessage.Close) obj);
            return;
        }
        if (obj instanceof WebSocketMessage.ClientHandshake) {
            sendClientHandshake((WebSocketMessage.ClientHandshake) obj);
        } else if (!(obj instanceof WebSocketMessage.Quit)) {
            processAppMessage(obj);
        } else {
            Looper.myLooper().quit();
            Log.d(TAG, "WebSocket writer ended.");
        }
    }

    public void writeMessageToBuffer(Message message) throws IOException {
        try {
            this.mApplicationBuffer.clear();
            processMessage(message.obj);
            this.mApplicationBuffer.flip();
            this.mOutputStream.write(this.mApplicationBuffer.array(), this.mApplicationBuffer.position(), this.mApplicationBuffer.limit());
        } catch (SocketException e) {
            Log.e(TAG, "run() : SocketException (" + e.toString() + ")");
            notify(new WebSocketMessage.ConnectionLost());
        } catch (IOException e2) {
            Log.e(TAG, "run() : IOException (" + e2.toString() + ")");
        } catch (Exception e3) {
            notify(new WebSocketMessage.Error(e3));
        }
    }

    public void processAppMessage(Object obj) throws WebSocketException {
        throw new WebSocketException("unknown message received by WebSocketWriter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        OutputStream outputStream = null;
        try {
            outputStream = this.mSocket.getOutputStream();
        } catch (IOException e) {
            Log.e(TAG, e.getLocalizedMessage());
        }
        this.mOutputStream = outputStream;
        Looper.prepare();
        this.mHandler = new ThreadHandler(this);
        synchronized (this) {
            Log.d(TAG, "WebSocker writer running.");
            notifyAll();
        }
        Looper.loop();
    }
}
