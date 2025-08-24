package com.autel.drone.sdk.vmodelx.utils;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/FileTransmitRetryInterceptor.class */
public class FileTransmitRetryInterceptor implements Interceptor {
    private static final int MAX_RETRIES = 5;
    private static final int RETRY_DELAY_MILLIS = 1000;

    private boolean isRetriableError(IOException iOException) {
        return (iOException instanceof SocketTimeoutException) || (iOException instanceof UnknownHostException) || (iOException instanceof ConnectException);
    }

    public Response intercept(Interceptor.Chain chain) throws InterruptedException, IOException {
        Request request = chain.request();
        IOException e = null;
        int i = 0;
        while (i < 5) {
            try {
                Response responseProceed = chain.proceed(request);
                if (responseProceed.isSuccessful()) {
                    return responseProceed;
                }
            } catch (IOException e2) {
                e = e2;
            }
            if (!isRetriableError(e)) {
                break;
            }
            i++;
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IOException("Interrupted while retrying request", e3);
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("Request failed after 5 attempts");
    }
}
