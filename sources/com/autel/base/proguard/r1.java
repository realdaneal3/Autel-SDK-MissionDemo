package com.autel.base.proguard;

import com.autel.drone.sdk.log.SDKLog;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/r1.class */
public abstract class r1 implements Runnable {

    @NotNull
    public static final a h = new a();
    public static final String i = r1.class.getSimpleName();

    @NotNull
    public static final Thread.State[] j = {Thread.State.RUNNABLE, Thread.State.BLOCKED, Thread.State.WAITING, Thread.State.TIMED_WAITING, Thread.State.RUNNABLE};

    @NotNull
    public final String a;
    public final int b;

    @Nullable
    public final v c;

    @NotNull
    public final i0 d;
    public final long e;
    public boolean f;
    public int g;

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/r1$a.class */
    public static final class a {
    }

    public r1(@NotNull String str, int i2, @Nullable v vVar, @NotNull i0 i0Var, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "mTag");
        Intrinsics.checkNotNullParameter(i0Var, "mDevice");
        this.a = str;
        this.b = i2;
        this.c = vVar;
        this.d = i0Var;
        this.e = j2;
        this.f = z;
    }

    public /* synthetic */ r1(String str, int i2, v vVar, i0 i0Var) {
        this(str, i2, vVar, i0Var, 0L, true);
    }

    @NotNull
    public final String a() {
        return this.a + "[" + Thread.currentThread().getId() + "]";
    }

    public abstract boolean a(@NotNull String str, @NotNull byte[] bArr);

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        String strA = a();
        String str = i;
        String str2 = str;
        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
        SDKLog.i(str, strA + " begin to run");
        byte[] bArr = new byte[this.b];
        while (true) {
            if (!this.f) {
                break;
            }
            try {
                if (a(strA, bArr)) {
                    long j2 = this.e;
                    if (j2 > 0) {
                        try {
                            Thread.sleep(j2);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (this.g > 0) {
                    String str3 = i;
                    str2 = str3;
                    Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                    SDKLog.i(str3, "recovery from io exception,retry time " + this.g);
                    this.g = 0;
                }
            } catch (Exception e) {
                if (a(e)) {
                    this.f = false;
                    break;
                }
                String str4 = i;
                str2 = "TAG";
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                SDKLog.w(str4, "read exception " + e);
            }
        }
        String str5 = i;
        Intrinsics.checkNotNullExpressionValue(str5, "TAG");
        SDKLog.i(str5, strA + " finish to end");
    }

    public final boolean a(Exception exc) {
        String message = exc.getMessage();
        boolean z = message != null && StringsKt.contains$default(message, "ENODEV", false, 2, (Object) null);
        int i2 = this.g + 1;
        this.g = i2;
        if (!z || i2 < 0) {
            return false;
        }
        String str = i;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        SDKLog.w(str, "will be close by usb io exception,retry times " + this.g);
        v vVar = this.c;
        if (vVar == null) {
            return true;
        }
        vVar.a(this.d);
        return true;
    }
}
