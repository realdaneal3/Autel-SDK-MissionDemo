package com.autel.drone.sdk.http;

import android.util.Log;
import com.autel.base.proguard.p0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/UploadRequestBody.class */
public class UploadRequestBody extends RequestBody {
    public RequestBody delegate;
    private ProgressListener callBack;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/UploadRequestBody$ProgressListener.class */
    public interface ProgressListener {
        void Progress(long j, long j2);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/UploadRequestBody$UploadSink.class */
    public class UploadSink extends ForwardingSink {
        private static final String TAG = "UploadSink";
        private long sendLength;
        private long totalLength;

        public UploadSink(Sink sink, long j) {
            super(sink);
            this.sendLength = 0L;
            this.totalLength = j;
        }

        public void write(Buffer buffer, long j) {
            super.write(buffer, j);
            this.sendLength += j;
            Log.d(TAG, p0.a("uploading...,send:").append(this.sendLength).append(",totalLength:").append(this.totalLength).toString());
            ProgressListener progressListener = UploadRequestBody.this.callBack;
            if (progressListener != null) {
                progressListener.Progress(this.sendLength, this.totalLength);
            }
        }
    }

    public UploadRequestBody(RequestBody requestBody, ProgressListener progressListener) {
        this.delegate = requestBody;
        this.callBack = progressListener;
    }

    public long contentLength() {
        return this.delegate.contentLength();
    }

    public MediaType contentType() {
        return this.delegate.contentType();
    }

    public void writeTo(BufferedSink bufferedSink) {
        BufferedSink bufferedSinkBuffer = Okio.buffer(new UploadSink(bufferedSink, contentLength()));
        this.delegate.writeTo(bufferedSinkBuffer);
        bufferedSinkBuffer.flush();
    }
}
