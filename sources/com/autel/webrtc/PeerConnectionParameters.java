package com.autel.webrtc;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionParameters.class */
public class PeerConnectionParameters {
    public boolean videoCallEnabled;
    public boolean loopback;
    public boolean tracing;
    public int videoWidth;
    public int videoHeight;
    public int videoFps;
    public int videoStarBitrate;
    public int videoMaxBitrate;
    public int videoMinBitrate;
    public String videoCodec;
    public boolean videoCodecHwAcceleration;
    public boolean videoFlexfecEnabled;
    public int audioStartBitrate;
    public String audioCodec;
    public boolean noAudioProcessing;
    public boolean aecDump;
    public boolean saveInputAudioToFile;
    public boolean useOpenSLES;
    public boolean disableBuiltInAEC;
    public boolean disableBuiltInAGC;
    public boolean disableBuiltInNS;
    public boolean disableWebRtcAGCAndHPF;
    public boolean enableRtcEventLog;
    public boolean useLegacyAudioDevice;
    private DataChannelParameters dataChannelParameters;

    public void setPeerConnectionParameters(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, int i5, int i6, String str, boolean z4, boolean z5, int i7, String str2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, DataChannelParameters dataChannelParameters) {
        this.videoCallEnabled = z;
        this.loopback = z2;
        this.tracing = z3;
        this.videoWidth = i;
        this.videoHeight = i2;
        this.videoFps = i3;
        this.videoStarBitrate = i4;
        this.videoMaxBitrate = i5;
        this.videoMinBitrate = i6;
        this.videoCodec = str;
        this.videoFlexfecEnabled = z5;
        this.videoCodecHwAcceleration = z4;
        this.audioStartBitrate = i7;
        this.audioCodec = str2;
        this.noAudioProcessing = z6;
        this.aecDump = z7;
        this.saveInputAudioToFile = z8;
        this.useOpenSLES = z9;
        this.disableBuiltInAEC = z10;
        this.disableBuiltInAGC = z11;
        this.disableBuiltInNS = z12;
        this.disableWebRtcAGCAndHPF = z13;
        this.enableRtcEventLog = z14;
        this.useLegacyAudioDevice = z15;
        this.dataChannelParameters = dataChannelParameters;
    }
}
