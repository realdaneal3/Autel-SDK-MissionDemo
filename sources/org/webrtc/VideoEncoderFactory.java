package org.webrtc;

import androidx.annotation.Nullable;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoderFactory.class */
public interface VideoEncoderFactory {
    @Nullable
    @CalledByNative
    VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo);

    @CalledByNative
    VideoCodecInfo[] getSupportedCodecs();

    @CalledByNative
    default VideoCodecInfo[] getImplementations() {
        return getSupportedCodecs();
    }
}
