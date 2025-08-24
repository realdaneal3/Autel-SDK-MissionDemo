package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/CandidatePairChangeEvent.class */
public final class CandidatePairChangeEvent {
    public final IceCandidate local;
    public final IceCandidate remote;
    public final int lastDataReceivedMs;
    public final String reason;

    @CalledByNative
    public CandidatePairChangeEvent(IceCandidate iceCandidate, IceCandidate iceCandidate2, int i, String str) {
        this.local = iceCandidate;
        this.remote = iceCandidate2;
        this.lastDataReceivedMs = i;
        this.reason = str;
    }
}
