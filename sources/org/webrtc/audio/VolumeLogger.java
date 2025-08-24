package org.webrtc.audio;

import android.media.AudioManager;
import com.autel.base.proguard.p0;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.Nullable;
import org.webrtc.Logging;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/audio/VolumeLogger.class */
class VolumeLogger {
    private static final String TAG = "VolumeLogger";
    private static final String THREAD_NAME = "WebRtcVolumeLevelLoggerThread";
    private static final int TIMER_PERIOD_IN_SECONDS = 30;
    private final AudioManager audioManager;

    @Nullable
    private Timer timer;

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/audio/VolumeLogger$LogVolumeTask.class */
    public class LogVolumeTask extends TimerTask {
        private final int maxRingVolume;
        private final int maxVoiceCallVolume;

        public LogVolumeTask(int i, int i2) {
            this.maxRingVolume = i;
            this.maxVoiceCallVolume = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int mode = VolumeLogger.this.audioManager.getMode();
            if (mode == 1) {
                Logging.d(VolumeLogger.TAG, p0.a("STREAM_RING stream volume: ").append(VolumeLogger.this.audioManager.getStreamVolume(2)).append(" (max=").append(this.maxRingVolume).append(")").toString());
            } else if (mode == 3) {
                Logging.d(VolumeLogger.TAG, p0.a("VOICE_CALL stream volume: ").append(VolumeLogger.this.audioManager.getStreamVolume(0)).append(" (max=").append(this.maxVoiceCallVolume).append(")").toString());
            }
        }
    }

    public VolumeLogger(AudioManager audioManager) {
        this.audioManager = audioManager;
    }

    public void start() {
        Logging.d(TAG, p0.a("start").append(WebRtcAudioUtils.getThreadInfo()).toString());
        if (this.timer != null) {
            return;
        }
        Logging.d(TAG, p0.a("audio mode is: ").append(WebRtcAudioUtils.modeToString(this.audioManager.getMode())).toString());
        Timer timer = new Timer(THREAD_NAME);
        this.timer = timer;
        timer.schedule(new LogVolumeTask(this.audioManager.getStreamMaxVolume(2), this.audioManager.getStreamMaxVolume(0)), 0L, 30000L);
    }

    public void stop() {
        Logging.d(TAG, p0.a("stop").append(WebRtcAudioUtils.getThreadInfo()).toString());
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
    }
}
