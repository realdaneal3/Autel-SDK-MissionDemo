package com.autel.netty;

import android.content.Context;
import com.autel.base.proguard.h0;

/* loaded from: expose-release.aar:classes.jar:com/autel/netty/AutelApplicationManager.class */
public class AutelApplicationManager {
    public static Context a;

    public static void setAppContext(Context context) {
        a = context;
        context.getSharedPreferences(h0.a, 0);
    }

    public static Context getAppContext() {
        return a;
    }
}
