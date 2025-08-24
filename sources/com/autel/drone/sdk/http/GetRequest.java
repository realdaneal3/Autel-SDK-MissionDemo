package com.autel.drone.sdk.http;

import okhttp3.Request;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/GetRequest.class */
public class GetRequest extends BaseRequest {
    private static final String TAG = "GetRequest";
    private Request.Builder mBuilder;

    public GetRequest(String str, Headers headers) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
    }

    public GetRequest(String str, Headers headers, boolean z) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers, z);
    }

    public GetRequest(String str, Headers headers, FormParams formParams) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(getUrlWithQueryString(str, formParams), headers);
    }

    private String getUrlWithQueryString(String str, FormParams formParams) {
        if (formParams != null) {
            str = str + "?" + formParams.getParamString();
        }
        return str;
    }

    @Override // com.autel.drone.sdk.http.BaseRequest
    public Request getRequest() {
        return this.mBuilder.build();
    }
}
