package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/RefCounted.class */
public interface RefCounted {
    void retain();

    @CalledByNative
    void release();
}
