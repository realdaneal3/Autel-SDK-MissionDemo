package com.autel.rtmp.publisher;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/RtmpJni.class */
public class RtmpJni {
    static {
        System.loadLibrary("autel_media_center");
    }

    public native int open(String str, int i, int i2, int i3);

    public native int writeVideo(byte[] bArr, int i, int i2, long j);

    public native int writeAudio(byte[] bArr, int i, int i2, long j);

    public native int close();

    public native boolean isConnected();
}
