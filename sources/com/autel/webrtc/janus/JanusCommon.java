package com.autel.webrtc.janus;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusCommon.class */
public class JanusCommon {
    public static final int delayMillis = 25000;
    private static final String[] subProtocols = {"janus-protocol"};

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusCommon$JanusConnectionParameters.class */
    public static class JanusConnectionParameters {
        public final String wsServerUrl;
        public final String[] subProtocols = JanusCommon.subProtocols;
        public final long roomId;
        public final String userDisplay;
        public final String pwd;
        public final int maxUserForRoom;

        public JanusConnectionParameters(String str, String str2, long j, String str3, int i) {
            this.wsServerUrl = "wss://" + str + ":8989/";
            this.pwd = str2;
            this.roomId = j;
            this.userDisplay = str3;
            this.maxUserForRoom = i;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/janus/JanusCommon$JanusServerState.class */
    public enum JanusServerState {
        NEW,
        CONNECTED,
        CLOSED,
        ERROR
    }
}
