package com.autel.util.jni;

/* loaded from: expose-release.aar:classes.jar:com/autel/util/jni/Utils.class */
public class Utils {
    public static native boolean checkApp(String str);

    public static native String stringFromSign(String[] strArr);

    static {
        System.loadLibrary("AutelUtil");
    }
}
