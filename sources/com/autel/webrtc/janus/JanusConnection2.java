package com.autel.webrtc.janus;

import com.autel.webrtc.PeerConnectionClient2;
import java.math.BigInteger;
import org.webrtc.PeerConnection;
import org.webrtc.VideoTrack;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusConnection2.class */
public class JanusConnection2 {
    public BigInteger handleId;
    public PeerConnection peerConnection;
    public PeerConnectionClient2.SDPObserver sdpObserver;
    public VideoTrack videoTrack;
    public boolean type;
}
