package com.autel.webrtc.janus;

import java.math.BigInteger;
import org.json.JSONObject;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusHandle.class */
public class JanusHandle {
    public BigInteger handleId;
    public BigInteger feedId;
    public String display;
    public OnJoined onJoined;
    public OnRemoteJsep onRemoteJsep;
    public OnJoined onLeaving;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusHandle$OnJoined.class */
    public interface OnJoined {
        void onJoined(JanusHandle janusHandle);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusHandle$OnRemoteJsep.class */
    public interface OnRemoteJsep {
        void onRemoteJsep(JanusHandle janusHandle, JSONObject jSONObject);
    }
}
