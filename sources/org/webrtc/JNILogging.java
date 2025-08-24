package org.webrtc;

import org.webrtc.Logging;
import org.webrtc.utils.Loggable;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/JNILogging.class */
class JNILogging {
    private final Loggable loggable;

    public JNILogging(Loggable loggable) {
        this.loggable = loggable;
    }

    @CalledByNative
    public void logToInjectable(String str, Integer num, String str2) {
        this.loggable.onLogMessage(str, Logging.Severity.values()[num.intValue()], str2);
    }
}
