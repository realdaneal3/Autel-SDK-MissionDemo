package com.autel.base.proguard;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.autel.base.proguard.r1;
import com.autel.drone.sdk.log.SDKLog;
import java.lang.Thread;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/i1.class */
public final class i1 extends BroadcastReceiver implements j0 {

    @NotNull
    public static final String f;

    @NotNull
    public static final Handler g;

    @NotNull
    public final Context a;

    @NotNull
    public final o0 b;
    public PendingIntent c;

    @Nullable
    public n1 d;
    public boolean e;

    public i1(@NotNull Context context, @NotNull o0 o0Var) {
        Intrinsics.checkNotNullParameter(context, "mCtx");
        Intrinsics.checkNotNullParameter(o0Var, "mLinkageManager");
        this.a = context;
        this.b = o0Var;
    }

    public static final void a(UsbAccessory usbAccessory, i1 i1Var, UsbManager usbManager) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        Intrinsics.checkNotNullParameter(usbManager, "$it");
        SDKLog.i(f, "Usb Accessory " + Thread.currentThread().getName() + " " + usbAccessory.getManufacturer() + " request permission,block:" + i1Var.e);
        if (i1Var.e) {
            return;
        }
        i1Var.e = true;
        PendingIntent pendingIntent = i1Var.c;
        PendingIntent pendingIntent2 = pendingIntent;
        if (pendingIntent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("usbPermission");
            pendingIntent2 = null;
        }
        usbManager.requestPermission(usbAccessory, pendingIntent2);
    }

    public static final void a(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        i1Var.a((UsbAccessory) null);
    }

    public static final void b(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        i1Var.e();
    }

    public static final void a(i1 i1Var, UsbAccessory usbAccessory) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        i1Var.a(usbAccessory);
    }

    public static final void d(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        i1Var.e();
    }

    static {
        String simpleName = i1.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "UsbAccessoryDetector::class.java.simpleName");
        f = simpleName;
        g = new Handler(Looper.getMainLooper());
    }

    @Override // com.autel.base.proguard.j0
    public final void a() {
        PendingIntent broadcast = PendingIntent.getBroadcast(this.a, 0, new Intent("com.autel.usb.accessory.Permission"), 67108864);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(mCtx, 0, In…ingIntent.FLAG_IMMUTABLE)");
        this.c = broadcast;
        IntentFilter intentFilter = new IntentFilter("com.autel.usb.accessory.Permission");
        intentFilter.addAction("android.hardware.usb.action.USB_STATE");
        intentFilter.addAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
        this.a.registerReceiver(this, intentFilter);
    }

    @Override // com.autel.base.proguard.j0
    public final void c() {
        a((UsbAccessory) null);
    }

    @Override // com.autel.base.proguard.j0
    public final void b() {
        a((UsbAccessory) null);
    }

    @Override // com.autel.base.proguard.j0
    public final void a(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "device");
        f();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String str = f;
        SDKLog.d(str, "onReceive " + intent);
        String action = intent == null ? null : intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -494529457) {
                if (action.equals("android.hardware.usb.action.USB_STATE")) {
                    boolean booleanExtra = intent.getBooleanExtra("connected", false);
                    SDKLog.i(str, "onReceive usb state changed " + booleanExtra + " device:" + intent.getBooleanExtra("accessory", false));
                    if (booleanExtra) {
                        this.b.a(() -> {
                            c(r1);
                        });
                        return;
                    } else {
                        this.b.a(() -> {
                            d(r1);
                        });
                        return;
                    }
                }
                return;
            }
            if (iHashCode == 1099555123) {
                if (action.equals("android.hardware.usb.action.USB_ACCESSORY_ATTACHED")) {
                    this.b.a(() -> {
                        a(r1);
                    });
                    return;
                }
                return;
            }
            if (iHashCode != 1428504361) {
                if (iHashCode == 1605365505 && action.equals("android.hardware.usb.action.USB_ACCESSORY_DETACHED")) {
                    this.b.a(() -> {
                        b(r1);
                    });
                    return;
                }
                return;
            }
            if (action.equals("com.autel.usb.accessory.Permission")) {
                UsbAccessory usbAccessory = (UsbAccessory) intent.getParcelableExtra("accessory");
                boolean booleanExtra2 = intent.getBooleanExtra("permission", false);
                SDKLog.i(str, "onReceive usb permission " + booleanExtra2 + " device:" + usbAccessory + ",block:" + this.e);
                this.e = false;
                if (!booleanExtra2 || usbAccessory == null) {
                    return;
                }
                this.b.a(() -> {
                    a(r1, r2);
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.hardware.usb.UsbAccessory d() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.base.proguard.i1.d():android.hardware.usb.UsbAccessory");
    }

    public final void b(UsbAccessory usbAccessory) {
        try {
            Object systemService = this.a.getSystemService("usb");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.hardware.usb.UsbManager");
            }
            this.d = new n1(usbAccessory, (UsbManager) systemService, this.b);
            SDKLog.i(f, "startWork");
            n1 n1Var = this.d;
            if (n1Var != null) {
                n1Var.b();
            }
            o0 o0Var = this.b;
            n1 n1Var2 = this.d;
            Intrinsics.checkNotNull(n1Var2);
            o0Var.a(n1Var2, this);
        } catch (Exception e) {
            SDKLog.e(f, "startWork error,message:" + Log.getStackTraceString(e));
        }
    }

    public final void f() {
        n1 n1Var = this.d;
        if (n1Var != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            SDKLog.i("n1", "Usb Accessory stop work");
            int i = 0;
            int length = n1Var.h.length - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = i + 1;
                    r1 r1Var = n1Var.h[i];
                    if (r1Var != null) {
                        r1Var.f = false;
                    }
                    r1.a aVar = r1.h;
                    Thread.State[] stateArr = r1.j;
                    Thread thread = n1Var.i[i];
                    if (ArraysKt.contains(stateArr, thread == null ? null : thread.getState())) {
                        Thread thread2 = n1Var.i[i];
                        if (thread2 != null) {
                            thread2.interrupt();
                        }
                        n1Var.a(m1.a);
                    }
                    n1Var.i[i] = null;
                    if (i2 > length) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            n1Var.f = true;
            n1Var.a(new j1(n1Var));
            n1Var.a(new k1(n1Var));
            n1Var.a(new l1(n1Var));
            this.b.a(n1Var, this);
        }
        this.d = null;
    }

    public final void a(UsbAccessory usbAccessory) {
        String str = f;
        SDKLog.d(str, "startIfNeed " + usbAccessory);
        if (usbAccessory == null) {
            UsbAccessory usbAccessoryD = d();
            usbAccessory = usbAccessoryD;
            if (usbAccessoryD == null) {
                return;
            }
        }
        n1 n1Var = this.d;
        if (n1Var != null && n1Var.a(usbAccessory)) {
            return;
        }
        SDKLog.i(str, "found different device " + usbAccessory + "，old:" + this.d);
        f();
        b(usbAccessory);
    }

    public final void e() {
        UsbAccessory usbAccessoryD = d();
        n1 n1Var = this.d;
        if (n1Var != null && n1Var.a(usbAccessoryD)) {
            return;
        }
        f();
    }

    public static final void c(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        i1Var.a((UsbAccessory) null);
    }
}
