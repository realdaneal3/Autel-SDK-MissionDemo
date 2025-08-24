package com.autel.base.proguard;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.autel.drone.sdk.log.SDKLog;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n.class */
public abstract class n extends com.autel.base.proguard.c {
    public Thread b;
    public volatile boolean i;
    public volatile long a = 0;
    public volatile boolean c = true;
    public final AtomicInteger d = new AtomicInteger(0);
    public c e = null;
    public HandlerThread f = null;
    public volatile boolean g = false;
    public final a h = new a();
    public final b j = new b();

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n$a.class */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws SecurityException, IllegalArgumentException {
            f1 f1Var;
            f1 f1Var2;
            SDKLog.d("BaseUdpConnection", p0.a("mConnectingTask start mConnectingTaskInited: ").append(n.this.g).toString());
            if (n.this.g) {
                return;
            }
            n.this.g = true;
            Process.setThreadPriority(Process.myTid(), -16);
            try {
                try {
                    n nVar = n.this;
                    if (nVar.e == null) {
                        nVar.b();
                    }
                    n nVar2 = n.this;
                    c cVar = nVar2.e;
                    if (cVar != null) {
                        cVar.postDelayed(nVar2.j, 500L);
                    }
                    n.this.a = System.currentTimeMillis();
                    n.this.d.set(2);
                    SDKLog.i("BaseUdpConnection", "建立UDP通信连接 数据接收线程开启 ");
                    t0 t0Var = new t0();
                    while (n.this.d.get() != 0 && n.this.i) {
                        try {
                            if (n.this.a(t0Var.a) > 0) {
                                n.this.a = System.currentTimeMillis();
                                s0 s0VarA = t0Var.a();
                                if (s0VarA.a == 0 && s0VarA.b == 86 && s0VarA.h == 66 && s0VarA.c == 1) {
                                    try {
                                        byte[] bArr = t0Var.a;
                                        if (bArr == null || bArr.length < 16) {
                                            f1Var = null;
                                        } else {
                                            byte[] bArrA = r.a(bArr, 16, s0VarA.e);
                                            f1Var = null;
                                            if (s0VarA.h == 66) {
                                                f1Var = f1Var2;
                                                f1Var2 = new f1(s0VarA, bArrA);
                                            }
                                        }
                                        if (f1Var != null) {
                                            f1Var.a();
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        SDKLog.d("BaseUdpConnection", "Exception--->> " + e.getMessage());
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            SDKLog.i("BaseUdpConnection", "udp readDataBlock Exception " + e2.getMessage());
                            SDKLog.i("BaseUdpConnection", p0.a("UDP通信连接断开 数据接收线程关闭 ").append(n.this.d.get()).append(" isEnable=").append(n.this.i).toString());
                            if (n.this.i) {
                                n.this.e.sendEmptyMessageDelayed(2003, 2000L);
                            }
                            n.this.g = false;
                            return;
                        }
                    }
                    SDKLog.i("BaseUdpConnection", p0.a("UDP通信连接断开 数据接收线程关闭 ").append(n.this.d.get()).append(" isEnable=").append(n.this.i).toString());
                } catch (Throwable th) {
                    SDKLog.i("BaseUdpConnection", p0.a("UDP通信连接断开 数据接收线程关闭 ").append(n.this.d.get()).append(" isEnable=").append(n.this.i).toString());
                    if (n.this.i) {
                        n.this.e.sendEmptyMessageDelayed(2003, 2000L);
                    }
                    n.this.g = false;
                    throw th;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                SDKLog.i("BaseUdpConnection", "openConnection exception ... " + e3.getMessage());
                SDKLog.i("BaseUdpConnection", p0.a("UDP通信连接断开 数据接收线程关闭 ").append(n.this.d.get()).append(" isEnable=").append(n.this.i).toString());
                if (n.this.i) {
                }
            }
            if (n.this.i) {
                n.this.e.sendEmptyMessageDelayed(2003, 2000L);
            }
            n.this.g = false;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n$b.class */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (n.this.c) {
                    if (n.this.a == 0 || System.currentTimeMillis() - n.this.a <= 3000) {
                        n.this.e.postDelayed(this, 1000L);
                    } else {
                        SDKLog.i("TMP_CONNECT_ATG", "udp checkOutTimeRunnable timeout");
                        SDKLog.e("BaseUdpConnection", "--------------Timeout ");
                    }
                }
            } catch (Exception e) {
                SDKLog.i("TMP_CONNECT_ATG", p0.a("udp checkOutTimeRunnable timeout Exception ").append(e.getMessage()).toString());
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n$c.class */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 2001:
                    n.a(n.this);
                    break;
                case 2002:
                    n.b(n.this);
                    break;
                case 2003:
                    n.this.getClass();
                    n.b(n.this);
                    n.a(n.this);
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n() {
        try {
            a();
        } catch (IOException unused) {
            printStackTrace();
        }
        b();
    }

    public static void a(n nVar) {
        nVar.getClass();
        SDKLog.i("BaseUdpConnection", "doConnect 1:");
        if (nVar.d.compareAndSet(0, 1)) {
            nVar.c = true;
            nVar.d.set(1);
            SDKLog.i("BaseUdpConnection", "doConnect 2:");
            Thread thread = new Thread(nVar.h, "SDK 2.0 udp-receive Thread");
            nVar.b = thread;
            thread.start();
        }
    }

    public static void b(n nVar) {
        nVar.getClass();
        SDKLog.e("BaseUdpConnection", "doDisconnect ---------");
        Thread thread = nVar.b;
        if (thread != null && thread.isAlive() && !nVar.b.isInterrupted()) {
            nVar.b.interrupt();
        }
        if (nVar.d.get() == 0) {
            return;
        }
        nVar.c = false;
        nVar.d.set(0);
        nVar.a = 0L;
    }

    public final void b() {
        HandlerThread handlerThread = new HandlerThread("HeartBeat Thread");
        this.f = handlerThread;
        handlerThread.start();
        this.e = new c(this.f.getLooper());
    }
}
