package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoDecoder.class */
public interface VideoDecoder {

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoDecoder$Callback.class */
    public interface Callback {
        void onDecodedFrame(VideoFrame videoFrame, Integer num, Integer num2);
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoDecoder$DecodeInfo.class */
    public static class DecodeInfo {
        public final boolean isMissingFrames;
        public final long renderTimeMs;

        public DecodeInfo(boolean z, long j) {
            this.isMissingFrames = z;
            this.renderTimeMs = j;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoDecoder$Settings.class */
    public static class Settings {
        public final int numberOfCores;
        public final int width;
        public final int height;

        @CalledByNative("Settings")
        public Settings(int i, int i2, int i3) {
            this.numberOfCores = i;
            this.width = i2;
            this.height = i3;
        }
    }

    @CalledByNative
    default long createNativeVideoDecoder() {
        return 0L;
    }

    @CalledByNative
    VideoCodecStatus initDecode(Settings settings, Callback callback);

    @CalledByNative
    VideoCodecStatus release();

    @CalledByNative
    VideoCodecStatus decode(EncodedImage encodedImage, DecodeInfo decodeInfo);

    @CalledByNative
    boolean getPrefersLateDecoding();

    @CalledByNative
    String getImplementationName();
}
