package com.autel.webrtc.janus;

import org.json.JSONObject;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction.class */
public class JanusTransaction {
    public String transactionId;
    public TransactionCallbackSuccess success;
    public TransactionCallbackEvent event;
    public TransactionCallbackError error;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction$TransactionCallbackError.class */
    public interface TransactionCallbackError {
        void error(JSONObject jSONObject);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction$TransactionCallbackEvent.class */
    public interface TransactionCallbackEvent {
        void event(JSONObject jSONObject);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusTransaction$TransactionCallbackSuccess.class */
    public interface TransactionCallbackSuccess {
        void success(JSONObject jSONObject);
    }
}
