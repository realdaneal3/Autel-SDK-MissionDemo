package com.autel.drone.sdk.http.http_interface;

import java.io.InputStream;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/http_interface/IHttpClientInterface.class */
public interface IHttpClientInterface {
    void download(int i, String str, long j, boolean z);

    int code(int i);

    boolean isSuccessful(int i);

    String header(int i, String str);

    long contentLength(int i);

    InputStream byteStream(int i);

    void close(int i);
}
