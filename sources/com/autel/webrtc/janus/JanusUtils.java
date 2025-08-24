package com.autel.webrtc.janus;

import com.autel.base.proguard.p0;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.IceCandidate;
import org.webrtc.SessionDescription;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusUtils.class */
public class JanusUtils {
    public static String randomString(int i) {
        String string = "";
        for (int i2 = 0; i2 < i; i2++) {
            int iFloor = (int) Math.floor(Math.random() * 62);
            string = p0.a(string).append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".substring(iFloor, iFloor + 1)).toString();
        }
        return string;
    }

    public static void jsonPut(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONObject convertSdpToJson(SessionDescription sessionDescription) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jsonPut(jSONObject, "type", sessionDescription.type);
        jsonPut(jSONObject, "sdp", sessionDescription.description);
        return jSONObject;
    }

    public static SessionDescription convertJsonToSdp(JSONObject jSONObject) {
        return new SessionDescription(SessionDescription.Type.fromCanonicalForm(jSONObject.optString("type")), jSONObject.optString("sdp"));
    }

    public static JSONObject convertJsonToCandidate(IceCandidate iceCandidate) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jsonPut(jSONObject, "candidate", iceCandidate.sdp);
        jsonPut(jSONObject, "sdpMid", iceCandidate.sdpMid);
        jsonPut(jSONObject, "sdpMLineIndex", Integer.valueOf(iceCandidate.sdpMLineIndex));
        return jSONObject;
    }

    public static IceCandidate convertCandidateToJson(JSONObject jSONObject) {
        return new IceCandidate(jSONObject.optString("sdpMid"), jSONObject.optInt("sdpMLineIndex"), jSONObject.optString("candidate"));
    }
}
