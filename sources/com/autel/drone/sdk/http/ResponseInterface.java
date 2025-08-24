package com.autel.drone.sdk.http;

import java.io.InputStream;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/ResponseInterface.class */
public interface ResponseInterface {
    boolean isSuccess();

    int getCode();

    long getContentLength();

    String getHead(String str);

    String getString();

    InputStream getInputStream();

    byte[] getBytes();
}
