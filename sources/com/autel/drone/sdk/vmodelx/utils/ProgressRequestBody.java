package com.autel.drone.sdk.vmodelx.utils;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/ProgressRequestBody.class */
public class ProgressRequestBody extends RequestBody {
    private static final int DEFAULT_BUFFER_SIZE = 65536;
    private final File file;
    private final ProgressListener listener;
    private final String contentType;
    private final long startByte;
    public long lastUpdateTime = 0;
    public long lastBytesWritten = 0;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/ProgressRequestBody$ProgressListener.class */
    public interface ProgressListener {
        void onProgress(long j, long j2, long j3);

        void onFailed(String str);
    }

    public ProgressRequestBody(File file, String str, ProgressListener progressListener, long j) {
        this.file = file;
        this.contentType = str;
        this.listener = progressListener;
        this.startByte = j;
    }

    public MediaType contentType() {
        return MediaType.parse(this.contentType);
    }

    public long contentLength() {
        return this.file.length() - this.startByte;
    }

    public void writeTo(BufferedSink bufferedSink) throws IOException {
        long length = this.file.length();
        byte[] bArr = new byte[65536];
        FileInputStream fileInputStream = new FileInputStream(this.file);
        long j = this.startByte;
        Log.i("SystemUpgrade", p0.a("writeTo $startByte").append(this.startByte).toString());
        try {
            fileInputStream.skip(this.startByte);
            Handler handler = new Handler(Looper.getMainLooper());
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    return;
                }
                j += i;
                bufferedSink.write(bArr, 0, i);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastUpdateTime > 500) {
                    long j2 = ((j - this.lastBytesWritten) * 1000) / (jCurrentTimeMillis - i);
                    this.lastUpdateTime = jCurrentTimeMillis;
                    this.lastBytesWritten = j;
                    handler.post(() -> {
                        this.listener.onProgress(j, length, j2);
                    });
                }
            }
        } catch (Exception e) {
            SDKLog.i("SystemUpgrade", "ProgressRequestBody fatal  exception " + e.getMessage());
        } finally {
            fileInputStream.close();
        }
    }
}
