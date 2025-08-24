package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/StatsObserver.class */
public interface StatsObserver {
    @CalledByNative
    void onComplete(StatsReport[] statsReportArr);
}
