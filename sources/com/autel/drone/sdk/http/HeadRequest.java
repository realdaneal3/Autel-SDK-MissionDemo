package com.autel.drone.sdk.http;

import okhttp3.Request;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/HeadRequest.class */
public class HeadRequest extends BaseRequest {
    private static final String TAG = "GetRequest";
    private Request.Builder mBuilder;

    public HeadRequest(String str, Headers headers) {
        this.mBuilder = null;
        Request.Builder builderGenerateRequestBuilder = generateRequestBuilder(str, headers);
        this.mBuilder = builderGenerateRequestBuilder;
        builderGenerateRequestBuilder.head();
    }

    public HeadRequest(String str, Headers headers, FormParams formParams) {
        this.mBuilder = null;
        Request.Builder builderGenerateRequestBuilder = generateRequestBuilder(getUrlWithQueryString(str, formParams), headers);
        this.mBuilder = builderGenerateRequestBuilder;
        builderGenerateRequestBuilder.head();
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
