package org.webrtc;

import androidx.annotation.Nullable;
import org.webrtc.VideoEncoder;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoderWrapper.class */
class VideoEncoderWrapper {
    @CalledByNative
    public static boolean getScalingSettingsOn(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.on;
    }

    @Nullable
    @CalledByNative
    public static Integer getScalingSettingsLow(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.low;
    }

    @Nullable
    @CalledByNative
    public static Integer getScalingSettingsHigh(VideoEncoder.ScalingSettings scalingSettings) {
        return scalingSettings.high;
    }

    @CalledByNative
    public static VideoEncoder.Callback createEncoderCallback(long j) {
        return (encodedImage, codecSpecificInfo) -> {
            nativeOnEncodedFrame(j, encodedImage);
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnEncodedFrame(long j, EncodedImage encodedImage);
}
