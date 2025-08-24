package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/CapturerObserver.class */
public interface CapturerObserver {
    void onCapturerStarted(boolean z);

    void onCapturerStopped();

    void onFrameCaptured(VideoFrame videoFrame);
}
