package com.autel.base.proguard;

import android.content.Context;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/d1.class */
public abstract class d1 implements Runnable {
    private static final String TMP_CONNECT_ATG = "ConnectDebug";
    private boolean uiThread;
    private Context mContext;

    public d1(Context context) {
        this.uiThread = true;
        this.mContext = context;
    }

    public d1(boolean z) {
        this.uiThread = z;
    }

    public boolean isRunOnUiThread() {
        return this.uiThread;
    }

    @Override // java.lang.Runnable
    public void run() {
        task();
    }

    public abstract void task();
}
