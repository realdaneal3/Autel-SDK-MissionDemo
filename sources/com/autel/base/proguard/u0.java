package com.autel.base.proguard;

import android.os.Handler;
import android.os.Looper;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/u0.class */
public final class u0 {
    public static u0 c;
    public k a = new k();
    public Handler b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class<com.autel.base.proguard.u0>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static u0 a() {
        if (c == null) {
            ?? r0 = u0.class;
            synchronized (r0) {
                if (c == null) {
                    c = new u0();
                }
                r0 = r0;
            }
        }
        return c;
    }

    public u0() {
        new Handler(Looper.getMainLooper());
        this.b = this.a.a();
    }

    public final boolean a(d1 d1Var) {
        Handler handler = this.b;
        if (handler != null) {
            return handler.post(d1Var);
        }
        return false;
    }
}
