package com.autel.webrtc.janus;

import java.math.BigInteger;
import org.json.JSONObject;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusRTCEvents2.class */
public interface JanusRTCEvents2 {
    void onPublisherJoined(BigInteger bigInteger);

    void onRemoteJsep(BigInteger bigInteger, JSONObject jSONObject);

    void onLeft(BigInteger bigInteger);

    void onNotification(String str);

    void onChannelClose();

    void onChannelError(String str);
}
