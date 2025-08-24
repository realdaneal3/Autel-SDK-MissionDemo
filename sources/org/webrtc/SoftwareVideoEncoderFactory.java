package org.webrtc;

import androidx.annotation.Nullable;
import com.autel.webrtc.PeerConnectionClient2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/SoftwareVideoEncoderFactory.class */
public class SoftwareVideoEncoderFactory implements VideoEncoderFactory {
    public static VideoCodecInfo[] supportedCodecs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoCodecInfo(PeerConnectionClient2.VIDEO_CODEC_VP8, new HashMap()));
        if (LibvpxVp9Encoder.nativeIsSupported()) {
            arrayList.add(new VideoCodecInfo(PeerConnectionClient2.VIDEO_CODEC_VP9, new HashMap()));
        }
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
    }

    @Override // org.webrtc.VideoEncoderFactory
    @Nullable
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo) {
        if (videoCodecInfo.name.equalsIgnoreCase(PeerConnectionClient2.VIDEO_CODEC_VP8)) {
            return new LibvpxVp8Encoder();
        }
        if (videoCodecInfo.name.equalsIgnoreCase(PeerConnectionClient2.VIDEO_CODEC_VP9) && LibvpxVp9Encoder.nativeIsSupported()) {
            return new LibvpxVp9Encoder();
        }
        return null;
    }

    @Override // org.webrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        return supportedCodecs();
    }
}
