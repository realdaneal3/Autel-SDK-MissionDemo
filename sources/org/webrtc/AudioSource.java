package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/AudioSource.class */
public class AudioSource extends MediaSource {
    public AudioSource(long j) {
        super(j);
    }

    public long getNativeAudioSource() {
        return getNativeMediaSource();
    }
}
