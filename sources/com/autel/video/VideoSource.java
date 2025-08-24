package com.autel.video;

import androidx.annotation.Keep;

@Keep
/* loaded from: expose-release.aar:classes.jar:com/autel/video/VideoSource.class */
public class VideoSource {
    private static a dataListener;

    /* loaded from: expose-release.aar:classes.jar:com/autel/video/VideoSource$a.class */
    public interface a {
        void onDataRecv(byte[] bArr, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7);

        void onKeyFramRequest(int i);

        void onLogPrint(int i, int i2, String str);

        void onReportRecvFps(int i, int i2);
    }

    public static native int IsChannelExist(int i);

    public static native long InitChannel(int i, String str);

    public static native long StartChannel(int i);

    public static native int RequestKeyFrame(int i, long j);

    public static native int CloseChannel(int i);

    public static native int ReadStream(long j, byte[] bArr, int i, int i2);

    public static native int ReleaseAll();

    public static native int ParseSps(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    public static native int ParsePps(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    public static native int ParseVideoWH(byte[] bArr, int i, int i2, int i3);

    public static void setDataListener(a aVar) {
        dataListener = aVar;
    }

    public static void StreamDataRecv(int i, long j, int i2, int i3, int i4, int i5, int i6, int i7, byte[] bArr) {
        a aVar = dataListener;
        if (aVar != null) {
            aVar.onDataRecv(bArr, j, i7, i, i2, i3, i4, i5, i6);
        }
    }

    public static void KeyFrameRequest(int i) {
        a aVar = dataListener;
        if (aVar != null) {
            aVar.onKeyFramRequest(i);
        }
    }

    public static void LogPrint(int i, int i2, String str) {
        a aVar = dataListener;
        if (aVar != null) {
            aVar.onLogPrint(i, i2, str);
        }
    }

    public static void ReportRecvFps(int i, int i2) {
        a aVar = dataListener;
        if (aVar != null) {
            aVar.onReportRecvFps(i, i2);
        }
    }

    static {
        System.loadLibrary("autel_media_center");
    }

    public void onSetPort(int i) {
    }
}
