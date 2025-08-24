package org.webrtc;

import androidx.annotation.Nullable;
import org.webrtc.VideoFrame;
import org.webrtc.VideoProcessor;
import org.webrtc.VideoSource;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/NativeAndroidVideoTrackSource.class */
class NativeAndroidVideoTrackSource {
    private final long nativeAndroidVideoTrackSource;

    public NativeAndroidVideoTrackSource(long j) {
        this.nativeAndroidVideoTrackSource = j;
    }

    @CalledByNative
    public static VideoProcessor.FrameAdaptationParameters createFrameAdaptationParameters(int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z) {
        return new VideoProcessor.FrameAdaptationParameters(i, i2, i3, i4, i5, i6, j, z);
    }

    private static native void nativeSetIsScreencast(long j, boolean z);

    private static native void nativeSetState(long j, boolean z);

    private static native void nativeAdaptOutputFormat(long j, int i, int i2, @Nullable Integer num, int i3, int i4, @Nullable Integer num2, @Nullable Integer num3);

    @Nullable
    private static native VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long j, int i, int i2, int i3, long j2);

    private static native void nativeOnFrameCaptured(long j, int i, long j2, VideoFrame.Buffer buffer);

    public void setState(boolean z) {
        nativeSetState(this.nativeAndroidVideoTrackSource, z);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CheckCode
        jadx.core.utils.exceptions.JadxRuntimeException: Incorrect negative register number in instruction: 0x0025: INVOKE (r-1 I:long), (r0 I:int), (r1 I:int), (r2 I:int), (r3 I:long) STATIC call: org.webrtc.NativeAndroidVideoTrackSource.nativeAdaptFrame(long, int, int, int, long):org.webrtc.VideoProcessor$FrameAdaptationParameters
        	at jadx.core.dex.visitors.CheckCode.checkInstructions(CheckCode.java:76)
        	at jadx.core.dex.visitors.CheckCode.visit(CheckCode.java:33)
        */
    @androidx.annotation.Nullable
    public org.webrtc.VideoProcessor.FrameAdaptationParameters adaptFrame(org.webrtc.VideoFrame r9) {
        /*
            r8 = this;
            r0 = r8
            long r0 = r0.nativeAndroidVideoTrackSource
            r1 = r9
            r2 = r1
            r3 = r2; r0 = r0; 
            org.webrtc.VideoFrame$Buffer r3 = r3.getBuffer()
            int r3 = r3.getWidth()
            r8 = r3
            org.webrtc.VideoFrame$Buffer r2 = r2.getBuffer()
            int r2 = r2.getHeight()
            r9 = r2
            int r1 = r1.getRotation()
            r10 = r1
            long r0 = r0.getTimestampNs()
            r11 = r0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            nativeAdaptFrame(r-1, r0, r1, r2, r3)
            return r-1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.NativeAndroidVideoTrackSource.adaptFrame(org.webrtc.VideoFrame):org.webrtc.VideoProcessor$FrameAdaptationParameters");
    }

    public void onFrameCaptured(VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.nativeAndroidVideoTrackSource, videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer());
    }

    public void adaptOutputFormat(VideoSource.AspectRatio aspectRatio, @Nullable Integer num, VideoSource.AspectRatio aspectRatio2, @Nullable Integer num2, @Nullable Integer num3) {
        nativeAdaptOutputFormat(this.nativeAndroidVideoTrackSource, aspectRatio.width, aspectRatio.height, num, aspectRatio2.width, aspectRatio2.height, num2, num3);
    }

    public void setIsScreencast(boolean z) {
        nativeSetIsScreencast(this.nativeAndroidVideoTrackSource, z);
    }
}
