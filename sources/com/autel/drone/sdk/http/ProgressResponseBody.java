package com.autel.drone.sdk.http;

import android.util.Log;
import com.autel.base.proguard.p0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import okio.Timeout;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ProgressResponseBody.class */
public class ProgressResponseBody extends ResponseBody {
    private final ResponseBody responseBody;
    private final ProgressListener progressListener = new ProgressListener() { // from class: com.autel.drone.sdk.http.ProgressResponseBody.1
        @Override // com.autel.drone.sdk.http.ProgressResponseBody.ProgressListener
        public void onProgress(long j, long j2, boolean z) {
            int i = (int) ((j * 100) / j2);
            if (i != ProgressResponseBody.this.progress) {
                Log.e("SystemUpgrade", p0.a("progress is ").append(ProgressResponseBody.this.progress).toString());
            }
            ProgressResponseBody.this.progress = i;
        }
    };
    private final long rangeStart;
    private int progress;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ProgressResponseBody$ProgressListener.class */
    public interface ProgressListener {
        void onProgress(long j, long j2, boolean z);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ProgressResponseBody$ProgressSource.class */
    public class ProgressSource implements Source {
        private final Source source;
        private final ProgressListener listener;
        private final long rangeStart;
        private long totalBytesRead;

        public ProgressSource(Source source, ProgressListener progressListener, long j) {
            this.source = source;
            this.listener = progressListener;
            this.rangeStart = j;
            this.totalBytesRead = j;
        }

        public long read(Buffer buffer, long j) {
            long j2 = this.source.read(buffer, j);
            if (j2 != -1) {
                long j3 = this.totalBytesRead + j2;
                this.totalBytesRead = j2;
                this.listener.onProgress(j3 - this.rangeStart, ProgressResponseBody.this.contentLength() - this.rangeStart, j2 == 0);
            }
            return j2;
        }

        public Timeout timeout() {
            return this.source.timeout();
        }

        public void close() {
            this.source.close();
        }
    }

    public ProgressResponseBody(ResponseBody responseBody, long j) {
        this.responseBody = responseBody;
        this.rangeStart = j;
    }

    public MediaType contentType() {
        return this.responseBody.contentType();
    }

    public long contentLength() {
        return this.responseBody.contentLength();
    }

    public BufferedSource source() {
        return Okio.buffer(new ProgressSource(this.responseBody.source(), this.progressListener, this.rangeStart));
    }
}
