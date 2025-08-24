package com.autel.base.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.network.ChannelProxyJni;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/o0.class */
public final class o0 implements v, Runnable {

    @NotNull
    public static final a f = new a();
    public static String g = o0.class.getSimpleName();

    @Nullable
    public static o0 h;

    @Nullable
    public Context a;

    @Nullable
    public y0 c;

    @NotNull
    public final Handler e;

    @NotNull
    public final ArrayList<j0> b = new ArrayList<>(5);

    @NotNull
    public HashMap<i0, j0> d = new HashMap<>();

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/o0$a.class */
    public static final class a {
    }

    public o0() {
        HandlerThread handlerThread = new HandlerThread("Linkage Scan Thread");
        handlerThread.start();
        this.e = new Handler(handlerThread.getLooper());
    }

    public static final void a(o0 o0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "this$0");
        ChannelProxyJni.a();
        Iterator<j0> it = o0Var.b.iterator();
        while (it.hasNext()) {
            j0 next = it.next();
            next.a();
            next.c();
            o0Var.e.postDelayed(o0Var, 2000L);
        }
    }

    public static final void a(o0 o0Var, i0 i0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "this$0");
        Intrinsics.checkNotNullParameter(i0Var, "$device");
        j0 j0Var = o0Var.d.get(i0Var);
        if (j0Var == null) {
            return;
        }
        j0Var.a(i0Var);
    }

    public final void a() {
        a(() -> {
            a(r1);
        });
    }

    public final void a(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.e.post(runnable);
    }

    @Override // com.autel.base.proguard.v
    public final void a(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "device");
        a(() -> {
            a(r1, r2);
        });
    }

    public final void a(@NotNull i0 i0Var, @NotNull j0 j0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "device");
        Intrinsics.checkNotNullParameter(j0Var, "detector");
        n1 n1Var = (n1) i0Var;
        if (n1Var.a()) {
            this.d.put(n1Var, j0Var);
        } else {
            this.d.remove(n1Var);
        }
        y0 y0Var = this.c;
        if (y0Var != null) {
            y0Var.onChanged(n1Var);
        }
        this.e.removeCallbacks(this);
        this.e.postDelayed(this, 2000L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.d.isEmpty()) {
            return;
        }
        String str = g;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        SDKLog.d(str, "Linkage Start Scan");
        Iterator<j0> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.e.postDelayed(this, 2000L);
    }
}
