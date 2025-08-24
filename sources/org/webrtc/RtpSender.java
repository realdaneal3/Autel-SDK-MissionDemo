package org.webrtc;

import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/RtpSender.class */
public class RtpSender {
    private long nativeRtpSender;

    @Nullable
    private MediaStreamTrack cachedTrack;
    private boolean ownsTrack = true;

    @Nullable
    private final DtmfSender dtmfSender;

    @CalledByNative
    public RtpSender(long j) {
        DtmfSender dtmfSender;
        this.nativeRtpSender = j;
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(j));
        long jNativeGetDtmfSender = nativeGetDtmfSender(j);
        if (jNativeGetDtmfSender != 0) {
            dtmfSender = dtmfSender;
            DtmfSender dtmfSender2 = new DtmfSender(jNativeGetDtmfSender);
        } else {
            dtmfSender = null;
        }
        this.dtmfSender = dtmfSender;
    }

    private void checkRtpSenderExists() {
        if (this.nativeRtpSender == 0) {
            throw new IllegalStateException("RtpSender has been disposed.");
        }
    }

    private static native boolean nativeSetTrack(long j, long j2);

    private static native long nativeGetTrack(long j);

    private static native void nativeSetStreams(long j, List<String> list);

    private static native List<String> nativeGetStreams(long j);

    private static native long nativeGetDtmfSender(long j);

    private static native boolean nativeSetParameters(long j, RtpParameters rtpParameters);

    private static native RtpParameters nativeGetParameters(long j);

    private static native String nativeGetId(long j);

    private static native void nativeSetFrameEncryptor(long j, long j2);

    public boolean setTrack(@Nullable MediaStreamTrack mediaStreamTrack, boolean z) {
        checkRtpSenderExists();
        if (!nativeSetTrack(this.nativeRtpSender, mediaStreamTrack == null ? 0L : mediaStreamTrack.getNativeMediaStreamTrack())) {
            return false;
        }
        MediaStreamTrack mediaStreamTrack2 = this.cachedTrack;
        if (mediaStreamTrack2 != null && this.ownsTrack) {
            mediaStreamTrack2.dispose();
        }
        this.cachedTrack = mediaStreamTrack;
        this.ownsTrack = z;
        return true;
    }

    @Nullable
    public MediaStreamTrack track() {
        return this.cachedTrack;
    }

    public void setStreams(List<String> list) {
        checkRtpSenderExists();
        nativeSetStreams(this.nativeRtpSender, list);
    }

    public List<String> getStreams() {
        checkRtpSenderExists();
        return nativeGetStreams(this.nativeRtpSender);
    }

    public boolean setParameters(RtpParameters rtpParameters) {
        checkRtpSenderExists();
        return nativeSetParameters(this.nativeRtpSender, rtpParameters);
    }

    public RtpParameters getParameters() {
        checkRtpSenderExists();
        return nativeGetParameters(this.nativeRtpSender);
    }

    public String id() {
        checkRtpSenderExists();
        return nativeGetId(this.nativeRtpSender);
    }

    @Nullable
    public DtmfSender dtmf() {
        return this.dtmfSender;
    }

    public void setFrameEncryptor(FrameEncryptor frameEncryptor) {
        checkRtpSenderExists();
        nativeSetFrameEncryptor(this.nativeRtpSender, frameEncryptor.getNativeFrameEncryptor());
    }

    public void dispose() {
        checkRtpSenderExists();
        DtmfSender dtmfSender = this.dtmfSender;
        if (dtmfSender != null) {
            dtmfSender.dispose();
        }
        MediaStreamTrack mediaStreamTrack = this.cachedTrack;
        if (mediaStreamTrack != null && this.ownsTrack) {
            mediaStreamTrack.dispose();
        }
        JniCommon.nativeReleaseRef(this.nativeRtpSender);
        this.nativeRtpSender = 0L;
    }

    public long getNativeRtpSender() {
        checkRtpSenderExists();
        return this.nativeRtpSender;
    }
}
