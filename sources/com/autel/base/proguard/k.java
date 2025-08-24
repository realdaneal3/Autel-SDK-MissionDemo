package com.autel.base.proguard;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/k.class */
public final class k {
    public HandlerThread a;
    public Handler b;

    public k() {
        HandlerThread handlerThread = new HandlerThread("background handler thread");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(this.a.getLooper());
    }

    public final Handler a() {
        return this.b;
    }
}
