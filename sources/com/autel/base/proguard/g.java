package com.autel.base.proguard;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/g.class */
public final class g extends HandlerThread {
    public final /* synthetic */ h a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super("AudioRecord");
        this.a = hVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        this.a.d = new Handler(getLooper(), this.a);
        this.a.d.obtainMessage(65297).sendToTarget();
    }
}
