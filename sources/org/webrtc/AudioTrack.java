package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/AudioTrack.class */
public class AudioTrack extends MediaStreamTrack {
    public AudioTrack(long j) {
        super(j);
    }

    private static native void nativeSetVolume(long j, double d);

    public void setVolume(double d) {
        nativeSetVolume(getNativeAudioTrack(), d);
    }

    public long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }
}
