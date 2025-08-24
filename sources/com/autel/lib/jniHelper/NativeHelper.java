package com.autel.lib.jniHelper;

import java.util.ArrayList;

/* loaded from: expose-release.aar:classes.jar:com/autel/lib/jniHelper/NativeHelper.class */
public class NativeHelper {
    public static native ArrayList<Object> readGeoFenceFile(String str);

    public static native CameraProjectionResult getCameraProjection(double[] dArr, float f, double[] dArr2, double d, double d2);

    static {
        System.loadLibrary("pathplaning-lib");
        System.loadLibrary("cameraprojection-lib");
    }
}
