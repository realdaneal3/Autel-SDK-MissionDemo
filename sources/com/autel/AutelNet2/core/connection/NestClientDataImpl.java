package com.autel.AutelNet2.core.connection;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.r;
import com.autel.drone.sdk.log.SDKLog;
import com.google.gson.Gson;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/core/connection/NestClientDataImpl.class */
public class NestClientDataImpl extends IBaseLiveDeck {
    private static final String TAG = "NestClientDataImpl";
    public static final int STATUS_DISCONNECTED = 0;
    public static final int STATUS_CONNECTING = 1;
    public static final int STATUS_CONNECTED = 2;
    private static final int REQUEST_CONNECT = 2001;
    private static final int REQUEST_DISCONNECT = 2002;
    private static final int REQUEST_RECONNECT = 2003;
    private static final int RECONNECT_TIME_OUT = 5000;
    private DatagramSocket socket;
    private Thread mTaskThread;
    private ILiveDeckParamsListener callback;
    private Handler mHandler = null;
    private HandlerThread mHandlerThread = null;
    private final AtomicInteger mConnectionStatus = new AtomicInteger(0);
    private final AtomicBoolean reConnectStatus = new AtomicBoolean(false);
    private boolean isDisConnect = false;
    public volatile boolean mConnectingTaskInited = false;
    private final Runnable mConnectingTask = new Runnable() { // from class: com.autel.AutelNet2.core.connection.NestClientDataImpl.2
        @Override // java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            SDKLog.d(NestClientDataImpl.TAG, p0.a("mConnectingTask start mConnectingTaskInited: ").append(NestClientDataImpl.this.mConnectingTaskInited).toString());
            if (NestClientDataImpl.this.mConnectingTaskInited) {
                return;
            }
            NestClientDataImpl.this.mConnectingTaskInited = true;
            Process.setThreadPriority(Process.myTid(), -16);
            try {
                try {
                    NestClientDataImpl nestClientDataImpl = NestClientDataImpl.this;
                    if (nestClientDataImpl.mHandler == null) {
                        nestClientDataImpl.initHandler();
                    }
                    NestClientDataImpl.this.mConnectionStatus.set(2);
                    byte[] bArr = new byte[8192];
                    while (NestClientDataImpl.this.mConnectionStatus.get() != 0) {
                        try {
                            int dataBlock = NestClientDataImpl.this.readDataBlock(bArr);
                            if (dataBlock > 0) {
                                NestClientDataImpl.this.processRecvMsg(new String(r.a(bArr, 0, dataBlock)));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            SDKLog.d(NestClientDataImpl.TAG, "udp readDataBlock Exception " + e.getMessage());
                            SDKLog.i(NestClientDataImpl.TAG, p0.a("UDP通信连接断开 数据接收线程关闭 ").append(NestClientDataImpl.this.mConnectionStatus.get()).append(" isEnable=").append(true).toString());
                            NestClientDataImpl.this.mHandler.sendEmptyMessageDelayed(NestClientDataImpl.REQUEST_RECONNECT, 2000L);
                            NestClientDataImpl.this.mConnectingTaskInited = false;
                            return;
                        }
                    }
                } finally {
                    SDKLog.i(NestClientDataImpl.TAG, p0.a("UDP通信连接断开 数据接收线程关闭 ").append(NestClientDataImpl.this.mConnectionStatus.get()).append(" isEnable=").append(true).toString());
                    NestClientDataImpl.this.mHandler.sendEmptyMessageDelayed(NestClientDataImpl.REQUEST_RECONNECT, 2000L);
                    NestClientDataImpl.this.mConnectingTaskInited = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                SDKLog.d(NestClientDataImpl.TAG, "udp connect failed " + e2.getMessage());
                SDKLog.i(NestClientDataImpl.TAG, p0.a("UDP通信连接断开 数据接收线程关闭 ").append(NestClientDataImpl.this.mConnectionStatus.get()).append(" isEnable=").append(true).toString());
                NestClientDataImpl.this.mHandler.sendEmptyMessageDelayed(NestClientDataImpl.REQUEST_RECONNECT, 2000L);
                NestClientDataImpl.this.mConnectingTaskInited = false;
            }
        }
    };

    /* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/core/connection/NestClientDataImpl$Holder.class */
    public static final class Holder {
        private static final NestClientDataImpl INSTANCE = new NestClientDataImpl();

        private Holder() {
        }
    }

    public static NestClientDataImpl getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NestClientDataImpl() {
        try {
            openConnection();
        } catch (Exception unused) {
            printStackTrace();
        }
        initHandler();
    }

    private void initHandler() {
        HandlerThread handlerThread = new HandlerThread("NestClientDataImpl Thread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.autel.AutelNet2.core.connection.NestClientDataImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case NestClientDataImpl.REQUEST_CONNECT /* 2001 */:
                        NestClientDataImpl.this.doConnect();
                        break;
                    case NestClientDataImpl.REQUEST_DISCONNECT /* 2002 */:
                        NestClientDataImpl.this.doDisconnect();
                        break;
                    case NestClientDataImpl.REQUEST_RECONNECT /* 2003 */:
                        SDKLog.d(NestClientDataImpl.TAG, p0.a("socket reconnect ").append(NestClientDataImpl.this.reConnectStatus.get()).append(" isDisConnect->").append(NestClientDataImpl.this.isDisConnect).toString());
                        if (NestClientDataImpl.this.reConnectStatus.compareAndSet(false, true)) {
                            NestClientDataImpl nestClientDataImpl = NestClientDataImpl.this;
                            if (!nestClientDataImpl.isDisConnect) {
                                nestClientDataImpl.doDisconnect();
                                NestClientDataImpl.this.doConnect();
                                break;
                            }
                        }
                        break;
                }
            }
        };
    }

    private void doConnect() {
        if (this.mConnectionStatus.compareAndSet(0, 1)) {
            SDKLog.d(TAG, "doConnect");
            this.mConnectionStatus.set(1);
            Thread thread = new Thread(this.mConnectingTask, "LiveDeck udp-receive Thread");
            this.mTaskThread = thread;
            thread.start();
        }
    }

    private void doDisconnect() {
        SDKLog.d(TAG, "doDisconnect ---------");
        if (this.mConnectionStatus.get() == 0 || this.mTaskThread == null) {
            return;
        }
        this.mConnectionStatus.set(0);
        Thread thread = this.mTaskThread;
        if (thread != null && thread.isAlive() && !this.mTaskThread.isInterrupted()) {
            this.mTaskThread.interrupt();
        }
        DatagramSocket datagramSocket = this.socket;
        if (datagramSocket == null || datagramSocket.isClosed()) {
            return;
        }
        this.socket.close();
    }

    private void openConnection() throws SocketException {
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.socket = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.socket.setBroadcast(true);
            this.socket.bind(new InetSocketAddress(18060));
        } catch (SocketException e) {
            e.printStackTrace();
            SDKLog.d(TAG, "openConnection exception-> " + e.getMessage());
        }
    }

    @Override // com.autel.AutelNet2.core.connection.IBaseLiveDeck
    public void connect() {
        this.isDisConnect = false;
        SDKLog.d(TAG, "connect :---------------");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendEmptyMessage(REQUEST_CONNECT);
        }
    }

    @Override // com.autel.AutelNet2.core.connection.IBaseLiveDeck
    public void disconnect() {
        this.isDisConnect = true;
        SDKLog.d(TAG, "disconnect :---------------");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler.sendEmptyMessage(REQUEST_DISCONNECT);
        }
        this.mConnectionStatus.set(0);
        this.mConnectingTaskInited = false;
    }

    @Override // com.autel.AutelNet2.core.connection.IBaseLiveDeck
    public boolean sendPacket(String str) throws IOException {
        byte[] bytes = str.getBytes();
        try {
            DatagramPacket datagramPacket = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 18051);
            DatagramSocket datagramSocket = this.socket;
            if (datagramSocket != null) {
                datagramSocket.send(datagramPacket);
                return true;
            }
            SDKLog.d(TAG, "udp sendMessage failed ..... ");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            SDKLog.d(TAG, "udp sendMessage err " + e.getMessage());
            return false;
        }
    }

    public final int readDataBlock(byte[] bArr) throws IOException {
        DatagramSocket datagramSocket = this.socket;
        if (datagramSocket == null || datagramSocket.isClosed()) {
            return 0;
        }
        DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
        this.socket.receive(datagramPacket);
        return datagramPacket.getLength();
    }

    @Override // com.autel.AutelNet2.core.connection.IBaseLiveDeck
    public void setDataCallback(ILiveDeckParamsListener iLiveDeckParamsListener) {
        this.callback = iLiveDeckParamsListener;
    }

    public void processRecvMsg(String str) {
        SDKLog.d(TAG, "processRecvMsg,message:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (str.contains("LiveDeckDataInfo")) {
                this.callback.onParamSet((LiveDeckDataInfo) new Gson().fromJson(str, LiveDeckDataInfo.class));
            } else {
                this.callback.onParamRecv(str);
            }
        } catch (Exception e) {
            SDKLog.d(TAG, p0.a("get message content err :").append(e.getMessage()).toString());
        }
    }
}
