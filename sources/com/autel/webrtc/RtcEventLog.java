package com.autel.webrtc;

import android.os.ParcelFileDescriptor;
import com.autel.drone.sdk.log.SDKLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.webrtc.PeerConnection;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/RtcEventLog.class */
public class RtcEventLog {
    private static final String TAG = "RtcEventLog";
    private static final int OUTPUT_FILE_MAX_BYTES = 10000000;
    private final PeerConnection peerConnection;
    private RtcEventLogState state = RtcEventLogState.INACTIVE;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/RtcEventLog$RtcEventLogState.class */
    public enum RtcEventLogState {
        INACTIVE,
        STARTED,
        STOPPED
    }

    public RtcEventLog(PeerConnection peerConnection) {
        if (peerConnection == null) {
            throw new NullPointerException("The peer connection is null.");
        }
        this.peerConnection = peerConnection;
    }

    public void start(File file) throws FileNotFoundException {
        RtcEventLogState rtcEventLogState = this.state;
        RtcEventLogState rtcEventLogState2 = RtcEventLogState.STARTED;
        if (rtcEventLogState == rtcEventLogState2) {
            SDKLog.e(TAG, "RtcEventLog has already started.");
            return;
        }
        try {
            if (!this.peerConnection.startRtcEventLog(ParcelFileDescriptor.open(file, 1006632960).detachFd(), OUTPUT_FILE_MAX_BYTES)) {
                SDKLog.e(TAG, "Failed to start RTC event SDKLog.");
            } else {
                this.state = rtcEventLogState2;
                SDKLog.d(TAG, "RtcEventLog started.");
            }
        } catch (IOException e) {
            SDKLog.e(TAG, "Failed to create a new file", e);
        }
    }

    public void stop() {
        if (this.state != RtcEventLogState.STARTED) {
            SDKLog.e(TAG, "RtcEventLog was not started.");
            return;
        }
        this.peerConnection.stopRtcEventLog();
        this.state = RtcEventLogState.STOPPED;
        SDKLog.d(TAG, "RtcEventLog stopped.");
    }
}
