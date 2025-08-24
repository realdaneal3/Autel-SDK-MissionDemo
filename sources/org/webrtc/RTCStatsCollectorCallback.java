package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/RTCStatsCollectorCallback.class */
public interface RTCStatsCollectorCallback {
    @CalledByNative
    void onStatsDelivered(RTCStatsReport rTCStatsReport);
}
