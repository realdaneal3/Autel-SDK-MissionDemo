package com.autel.webrtc.janus;

import java.math.BigInteger;
import org.json.JSONObject;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusRTCEvents.class */
public interface JanusRTCEvents {
    void onPublisherJoined(BigInteger bigInteger);

    void onPublisherRemoteJsep(BigInteger bigInteger, JSONObject jSONObject);

    void subscriberHandleRemoteJsep(BigInteger bigInteger, JSONObject jSONObject);

    void onLeaving(BigInteger bigInteger);

    void onChannelClose();

    void onChannelError(String str);
}
