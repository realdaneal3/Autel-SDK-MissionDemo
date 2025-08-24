package org.webrtc.utils;

import android.content.Context;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/utils/ContextUtils.class */
public class ContextUtils {
    private static final String TAG = "ContextUtils";
    private static Context applicationContext;

    public static void initialize(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
        }
        applicationContext = context;
    }

    @Deprecated
    public static Context getApplicationContext() {
        return applicationContext;
    }
}
