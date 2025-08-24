package com.autel.video;

/* loaded from: expose-release.aar:classes.jar:com/autel/video/NetWorkProxyJni.class */
public class NetWorkProxyJni {
    private static native int WriteProxyData(byte[] bArr, int i);

    private static native int ReadProxyData(byte[] bArr, int i, int i2);

    public static void b(byte[] bArr, int i) {
        WriteProxyData(bArr, i);
    }

    static {
        System.loadLibrary("NetWorkProxy");
    }

    public static int a(byte[] bArr, int i) {
        return ReadProxyData(bArr, i, 500);
    }
}
