package com.autel.drone.sdk.http;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/HttpDownloadError.class */
public class HttpDownloadError extends Exception {
    public final int code;

    public HttpDownloadError(int i) {
        this.code = i;
    }
}
