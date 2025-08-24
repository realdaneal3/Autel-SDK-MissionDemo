package com.autel.webrtc;

import android.os.Environment;
import androidx.annotation.Nullable;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import org.webrtc.audio.JavaAudioDeviceModule;
import org.webrtc.voiceengine.WebRtcAudioRecord;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/RecordedAudioToFileController.class */
public class RecordedAudioToFileController implements JavaAudioDeviceModule.SamplesReadyCallback, WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback {
    private static final String TAG = "RecordedAudioToFile";
    private static final long MAX_FILE_SIZE_IN_BYTES = 58348800;
    private final ExecutorService executor;
    private boolean isRunning;
    private final Object lock = new Object();

    @Nullable
    private OutputStream rawAudioFileOutputStream = null;
    private long fileSizeInBytes = 0;

    public RecordedAudioToFileController(ExecutorService executorService) {
        SDKLog.d(TAG, "ctor");
        this.executor = executorService;
    }

    private boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private void openRawAudioOutputFile(int i, int i2) {
        String str = Environment.getExternalStorageDirectory().getPath() + File.separator + "recorded_audio_16bits_" + String.valueOf(i) + "Hz" + (i2 == 1 ? "_mono" : "_stereo") + ".pcm";
        try {
            this.rawAudioFileOutputStream = new FileOutputStream(new File(str));
        } catch (FileNotFoundException e) {
            SDKLog.e(TAG, p0.a("Failed to open audio output file: ").append(e.getMessage()).toString());
        }
        SDKLog.d(TAG, "Opened file for recording: " + str);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.Throwable] */
    public boolean start() {
        SDKLog.d(TAG, "start");
        if (!isExternalStorageWritable()) {
            SDKLog.e(TAG, "Writing to external media is not possible");
            return false;
        }
        synchronized (this.lock) {
            this.isRunning = true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.webrtc.RecordedAudioToFileController] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public void stop() {
        ?? r0 = this;
        SDKLog.d(TAG, "stop");
        Object obj = r0.lock;
        synchronized (obj) {
            r0.isRunning = false;
            r0 = r0.rawAudioFileOutputStream;
            if (r0 == 0) {
                r0 = obj;
                this.fileSizeInBytes = 0L;
                return;
            }
            try {
                r0 = r0;
                r0.close();
            } catch (IOException e) {
                SDKLog.e(TAG, "Failed to close file with saved input audio: " + e);
            }
            this.rawAudioFileOutputStream = null;
            r0 = obj;
            this.fileSizeInBytes = 0L;
            return;
        }
    }

    @Override // org.webrtc.voiceengine.WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback
    public void onWebRtcAudioRecordSamplesReady(WebRtcAudioRecord.AudioSamples audioSamples) {
        onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(audioSamples.getAudioFormat(), audioSamples.getChannelCount(), audioSamples.getSampleRate(), audioSamples.getData()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        if (audioSamples.getAudioFormat() != 2) {
            SDKLog.e(TAG, "Invalid audio format");
            return;
        }
        synchronized (this.lock) {
            if (this.isRunning) {
                if (this.rawAudioFileOutputStream == null) {
                    openRawAudioOutputFile(audioSamples.getSampleRate(), audioSamples.getChannelCount());
                    this.fileSizeInBytes = 0L;
                }
                this.executor.execute(() -> {
                    OutputStream outputStream = this.rawAudioFileOutputStream;
                    if (outputStream != null) {
                        try {
                            if (this.fileSizeInBytes < MAX_FILE_SIZE_IN_BYTES) {
                                outputStream.write(audioSamples.getData());
                                this.fileSizeInBytes += audioSamples.getData().length;
                            }
                        } catch (IOException e) {
                            SDKLog.e(TAG, p0.a("Failed to write audio to file: ").append(e.getMessage()).toString());
                        }
                    }
                });
            }
        }
    }
}
