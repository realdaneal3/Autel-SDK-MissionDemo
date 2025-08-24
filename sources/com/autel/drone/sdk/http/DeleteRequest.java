package com.autel.drone.sdk.http;

import okhttp3.Request;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/DeleteRequest.class */
public class DeleteRequest extends BaseRequest {
    private static final String TAG = "PutRequest";
    private Request.Builder mBuilder;

    public DeleteRequest(String str, Headers headers) {
        this.mBuilder = null;
        Request.Builder builderGenerateRequestBuilder = generateRequestBuilder(str, headers);
        this.mBuilder = builderGenerateRequestBuilder;
        builderGenerateRequestBuilder.delete();
    }

    public DeleteRequest(String str, Headers headers, FormParams formParams) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.delete(RequestFactory.generateRequestBody(null, formParams));
    }

    public DeleteRequest(String str, Headers headers, String str2, String str3) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.delete(RequestFactory.generateRequestBody(str2, str3));
    }

    public DeleteRequest(String str, Headers headers, String str2, byte[] bArr) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.delete(RequestFactory.generateRequestBody(str2, bArr));
    }

    @Override // com.autel.drone.sdk.http.BaseRequest
    public Request getRequest() {
        return this.mBuilder.build();
    }
}
