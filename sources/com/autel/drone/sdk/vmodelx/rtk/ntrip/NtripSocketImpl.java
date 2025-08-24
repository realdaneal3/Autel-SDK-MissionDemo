package com.autel.drone.sdk.vmodelx.rtk.ntrip;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.pbprotocol.HeartbeatProcessor;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/ntrip/NtripSocketImpl.class */
public class NtripSocketImpl {
    private static final String TAG = "NtrRTKManager";
    public static final int STATUS_DISCONNECTED = 0;
    public static final int STATUS_CONNECTING = 1;
    public static final int STATUS_CONNECTED = 2;
    private static final int REQUEST_CONNECT = 2001;
    private static final int REQUEST_DISCONNECT = 2002;
    private static final int REQUEST_RECONNECT = 2003;
    private static final int RECONNECT_TIME_OUT = 5000;
    private static final int TIME_OUT = 6000;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private Thread mTaskThread;
    private String address;
    private int port;
    private NtripDataListener listener;
    private boolean isRecvData;
    private final AtomicInteger mConnectionStatus = new AtomicInteger(0);
    private final AtomicBoolean reConnectStatus = new AtomicBoolean(false);
    private boolean isDisConnect = false;
    private Socket socket = null;
    private final Runnable mConnectingTask = new Runnable() { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl.2
        @Override // java.lang.Runnable
        public void run() throws SocketException, SecurityException, IllegalArgumentException {
            Process.setThreadPriority(Process.myTid(), -16);
            try {
                NtripSocketImpl ntripSocketImpl = NtripSocketImpl.this;
                NtripSocketImpl ntripSocketImpl2 = NtripSocketImpl.this;
                ntripSocketImpl.socket = new Socket(ntripSocketImpl2.address, ntripSocketImpl2.port);
                NtripSocketImpl.this.socket.setSoTimeout(NtripSocketImpl.TIME_OUT);
                NtripSocketImpl.this.socket.setKeepAlive(true);
                NtripSocketImpl.this.reConnectStatus.set(false);
                NtripSocketImpl.this.mConnectionStatus.set(2);
                Log.d(NtripSocketImpl.TAG, "Ntrip Socket connect Suc");
                if (NtripSocketImpl.this.socket.isConnected()) {
                    NtripDataListener ntripDataListener = NtripSocketImpl.this.listener;
                    if (ntripDataListener != null) {
                        ntripDataListener.connect();
                    }
                } else {
                    NtripDataListener ntripDataListener2 = NtripSocketImpl.this.listener;
                    if (ntripDataListener2 != null) {
                        ntripDataListener2.fail();
                    }
                }
                while (NtripSocketImpl.this.mConnectionStatus.get() != 0) {
                    NtripSocketImpl ntripSocketImpl3 = NtripSocketImpl.this;
                    NtripDataListener ntripDataListener3 = ntripSocketImpl3.listener;
                    if (ntripDataListener3 != null) {
                        ntripDataListener3.onData(ntripSocketImpl3.read());
                    }
                    SystemClock.sleep(1000L);
                }
            } catch (Exception e) {
                e.printStackTrace();
                Log.d(NtripSocketImpl.TAG, "Ntrip Socket connect failed " + e.getMessage());
                NtripSocketImpl.this.mHandler.sendEmptyMessageDelayed(NtripSocketImpl.REQUEST_RECONNECT, HeartbeatProcessor.TIMEOUT_DRONE);
                NtripDataListener ntripDataListener4 = NtripSocketImpl.this.listener;
                if (ntripDataListener4 != null) {
                    ntripDataListener4.fail();
                }
            }
        }
    };

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/ntrip/NtripSocketImpl$NtripDataListener.class */
    public interface NtripDataListener {
        void onData(byte[] bArr);

        void connect();

        void fail();
    }

    public NtripSocketImpl() {
        this.mHandler = null;
        this.mHandlerThread = null;
        HandlerThread handlerThread = new HandlerThread("Ntrip Handler Thread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) throws IOException {
                switch (message.what) {
                    case NtripSocketImpl.REQUEST_CONNECT /* 2001 */:
                        NtripSocketImpl.this.doConnect();
                        break;
                    case NtripSocketImpl.REQUEST_DISCONNECT /* 2002 */:
                        NtripSocketImpl.this.doDisconnect();
                        break;
                    case NtripSocketImpl.REQUEST_RECONNECT /* 2003 */:
                        Log.d(NtripSocketImpl.TAG, p0.a("socket reconnect ").append(NtripSocketImpl.this.reConnectStatus.get()).append(" ").append(NtripSocketImpl.this.isDisConnect).toString());
                        if (NtripSocketImpl.this.reConnectStatus.compareAndSet(false, true)) {
                            NtripSocketImpl ntripSocketImpl = NtripSocketImpl.this;
                            if (!ntripSocketImpl.isDisConnect) {
                                ntripSocketImpl.doDisconnect();
                                NtripSocketImpl.this.doConnect();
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
            Log.e(TAG, "doConnect 2:");
            Thread thread = new Thread(this.mConnectingTask, "Ntrip udp-receive Thread");
            this.mTaskThread = thread;
            thread.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.net.Socket] */
    private void doDisconnect() throws IOException {
        ?? IsClosed;
        Log.e(TAG, "doDisconnect ---------");
        if (this.mConnectionStatus.get() == 0 || this.mTaskThread == null) {
            return;
        }
        this.mConnectionStatus.set(0);
        Thread thread = this.mTaskThread;
        if (thread != null && thread.isAlive() && !this.mTaskThread.isInterrupted()) {
            this.mTaskThread.interrupt();
        }
        Socket socket = this.socket;
        if (socket == null || (IsClosed = socket.isClosed()) != 0) {
            return;
        }
        try {
            IsClosed = this.socket;
            IsClosed.close();
        } catch (IOException unused) {
            IsClosed.printStackTrace();
        }
    }

    public void connect(String str, int i) {
        this.address = str;
        this.port = i;
        this.isDisConnect = false;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendEmptyMessage(REQUEST_CONNECT);
        }
    }

    public void disconnect() {
        this.reConnectStatus.set(false);
        Log.e(TAG, "disconnect ---------");
        this.isDisConnect = true;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler.sendEmptyMessage(REQUEST_DISCONNECT);
        }
    }

    public byte[] read() throws IOException {
        int i = 0;
        if (!isConnected()) {
            Log.d(TAG, "socket == null || !socket.isConnected()");
            return new byte[0];
        }
        byte[] bArr = new byte[12800];
        try {
            i = this.socket.getInputStream().read(bArr);
        } catch (IOException e) {
            e.printStackTrace();
            Log.d(TAG, "read exception " + e.getMessage());
        }
        if (i <= 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        Log.d(TAG, "Nrtip read:" + Arrays.toString(bArr2));
        return bArr2;
    }

    public boolean write(byte[] bArr) throws IOException {
        if (!isConnected()) {
            Log.d(TAG, "socket == null || !socket.isConnected()");
            return false;
        }
        try {
            this.socket.getOutputStream().write(bArr);
            Log.d(TAG, "socket write data:" + Arrays.toString(bArr));
            return true;
        } catch (IOException e) {
            Log.d(TAG, p0.a("socket write IOException:%s").append(e.getMessage()).toString());
            e.printStackTrace();
            this.reConnectStatus.set(false);
            this.mHandler.sendEmptyMessageDelayed(REQUEST_RECONNECT, HeartbeatProcessor.TIMEOUT_DRONE);
            return false;
        }
    }

    public boolean isConnected() {
        Socket socket = this.socket;
        if (socket == null) {
            return false;
        }
        return socket.isConnected();
    }

    public void setNtripDataListener(NtripDataListener ntripDataListener) {
        this.listener = ntripDataListener;
    }

    public void setReceiveData(boolean z) {
        this.isRecvData = z;
    }
}
