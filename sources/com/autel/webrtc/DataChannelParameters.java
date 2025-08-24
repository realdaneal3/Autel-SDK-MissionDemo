package com.autel.webrtc;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/DataChannelParameters.class */
public class DataChannelParameters {
    public boolean ordered;
    public int maxRetransmitTimeMs;
    public int maxRetransmits;
    public String protocol;
    public boolean negotiated;
    public int id;

    public void setDataChannelParameters(boolean z, int i, int i2, String str, boolean z2, int i3) {
        this.ordered = z;
        this.maxRetransmitTimeMs = i;
        this.maxRetransmits = i2;
        this.protocol = str;
        this.negotiated = z2;
        this.id = i3;
    }
}
