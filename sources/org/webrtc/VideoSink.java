package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoSink.class */
public interface VideoSink {
    @CalledByNative
    void onFrame(VideoFrame videoFrame);
}
