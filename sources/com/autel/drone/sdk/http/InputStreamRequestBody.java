package com.autel.drone.sdk.http;

import java.io.Closeable;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/InputStreamRequestBody.class */
public class InputStreamRequestBody {
    public static RequestBody create(final MediaType mediaType, final InputStream inputStream) {
        if (inputStream != null) {
            return new RequestBody() { // from class: com.autel.drone.sdk.http.InputStreamRequestBody.1
                public MediaType contentType() {
                    return mediaType;
                }

                /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
                    jadx.core.utils.exceptions.JadxRuntimeException: PHI empty after try-catch fix!
                    	at jadx.core.dex.visitors.ssa.SSATransform.fixPhiInTryCatch(SSATransform.java:222)
                    	at jadx.core.dex.visitors.ssa.SSATransform.fixLastAssignInTry(SSATransform.java:202)
                    	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:58)
                    	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
                    */
                public long contentLength() {
                    /*
                        r3 = this;
                        r0 = r3
                        java.io.InputStream r0 = r7     // Catch: java.io.IOException -> L9
                        int r0 = r0.available()     // Catch: java.io.IOException -> L9
                        long r0 = (long) r0     // Catch: java.io.IOException -> L9
                        return r0
                    L9:
                        r0.printStackTrace()
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.http.InputStreamRequestBody.AnonymousClass1.contentLength():long");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.http.InputStreamRequestBody$1] */
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable, okio.Source] */
                public void writeTo(BufferedSink bufferedSink) {
                    ?? Source = this;
                    try {
                        Source = Okio.source(inputStream);
                        bufferedSink.writeAll((Source) Source);
                        Util.closeQuietly((Closeable) Source);
                    } catch (Throwable th) {
                        Util.closeQuietly(th);
                        throw Source;
                    }
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
