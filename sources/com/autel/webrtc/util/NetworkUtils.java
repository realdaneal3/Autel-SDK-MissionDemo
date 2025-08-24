package com.autel.webrtc.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/util/NetworkUtils.class */
public class NetworkUtils {
    private static final String baiduIp = " 202.108.22.5";

    private NetworkUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.net.ConnectivityManager] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.net.NetworkInfo] */
    public static boolean checkNetWork(Context context, String str) throws InterruptedException {
        ?? activeNetworkInfo = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            int iWaitFor = Runtime.getRuntime().exec("/system/bin/ping -c 1" + str).waitFor();
            activeNetworkInfo = activeNetworkInfo.getActiveNetworkInfo();
            return activeNetworkInfo != 0 && iWaitFor == 0;
        } catch (Exception unused) {
            activeNetworkInfo.printStackTrace();
            return false;
        }
    }

    public static boolean isConnectNetwork(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
