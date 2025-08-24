package com.autel.drone.sdk.vmodelx.utils;

import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener;
import java.io.File;
import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/S3DownloadInterceptor.class */
public class S3DownloadInterceptor implements Interceptor {
    private static final String RANGE_HEADER = "Range";
    private static final String ACCEPT_RANGES_HEADER = "Accept-Ranges";
    private static final String BYTES_UNIT = "bytes";
    private static final int DEFAULT_BUFFER_SIZE = 65536;
    private final String filePath;
    private FileTransmitListener<File> mListener;
    private Boolean hasCancel = Boolean.FALSE;
    private final int timeInterval = 1000;
    private long lastTime = 0;
    private long lastBytesRead = 0;

    public S3DownloadInterceptor(String str, FileTransmitListener<File> fileTransmitListener) {
        this.filePath = str;
        this.mListener = fileTransmitListener;
    }

    private boolean isRangeSupported(Response response) {
        return BYTES_UNIT.equals(response.header("Accept-Ranges"));
    }

    private long getContentLength(Response response) {
        String strHeader = response.header(Headers.HEAD_KEY_CONTENT_LENGTH);
        if (strHeader == null) {
            return -1L;
        }
        return Long.parseLong(strHeader);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f3, code lost:
    
        r0 = r14;
        r0.close();
        r1.flush();
        r1.close();
        r0.hasCancel = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v13, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.autel.drone.sdk.vmodelx.utils.S3DownloadInterceptor] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.autel.drone.sdk.vmodelx.utils.S3DownloadInterceptor] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.utils.S3DownloadInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Throwable] */
    public void cancel() {
        synchronized (this.hasCancel) {
            this.hasCancel = Boolean.TRUE;
            SDKLog.d("SystemUpgrade", "cancel called");
        }
    }
}
