package com.autel.webrtc.janus;

import java.math.BigInteger;
import org.json.JSONObject;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction2.class */
public class JanusTransaction2 {
    public String transactionId;
    public TransactionEvents events;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction2$TransactionEvents.class */
    public interface TransactionEvents {
        default void success(BigInteger bigInteger) {
            success(bigInteger, null);
        }

        default void success(BigInteger bigInteger, JSONObject jSONObject) {
            success(bigInteger);
        }

        default void error(String str, String str2) {
        }
    }
}
