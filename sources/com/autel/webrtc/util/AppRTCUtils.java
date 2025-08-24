package com.autel.webrtc.util;

import android.os.Build;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import java.util.Random;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/util/AppRTCUtils.class */
public final class AppRTCUtils {
    private AppRTCUtils() {
    }

    public static void assertIsTrue(boolean z) {
        if (!z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public static String getThreadInfo() {
        return p0.a("@[name=").append(Thread.currentThread().getName()).append(", id=").append(Thread.currentThread().getId()).append("]").toString();
    }

    public static void logDeviceInfo(String str) {
        SDKLog.d(str, p0.a("Android SDK: ").append(Build.VERSION.SDK_INT).append(", Release: ").append(Build.VERSION.RELEASE).append(", Brand: ").append(Build.BRAND).append(", Device: ").append(Build.DEVICE).append(", Id: ").append(Build.ID).append(", Hardware: ").append(Build.HARDWARE).append(", Manufacturer: ").append(Build.MANUFACTURER).append(", Model: ").append(Build.MODEL).append(", Product: ").append(Build.PRODUCT).toString());
    }

    public static String randomString(int i) {
        String str = "";
        int i2 = 0;
        while (i2 < i) {
            int iFloor = (int) Math.floor(Math.random() * 62);
            String string = p0.a(str).append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".substring(iFloor, iFloor + 1)).toString();
            SDKLog.i("AppRTCUtils", "randomPoz:" + iFloor + " charSetLen:62");
            i2++;
            str = string;
        }
        return str;
    }

    private String randomString(Integer num) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(num.intValue());
        for (int i = 0; i < num.intValue(); i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(random.nextInt(62)));
        }
        return sb.toString();
    }
}
