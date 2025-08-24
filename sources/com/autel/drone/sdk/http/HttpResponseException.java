package com.autel.drone.sdk.http;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/HttpResponseException.class */
public class HttpResponseException extends Exception {
    public String msg;

    public HttpResponseException(String str) {
        this.msg = str;
    }
}
