package com.autel.network;

import com.autel.drone.sdk.log.SDKLog;

/* loaded from: expose-release.aar:classes.jar:com/autel/network/ChannelProxyJni.class */
public class ChannelProxyJni {
    private static native void ProxyStart();

    public static void a() {
        SDKLog.i("connectDebug", "startProxy");
        ProxyStart();
    }

    static {
        System.loadLibrary("ChannelProxy");
    }
}
