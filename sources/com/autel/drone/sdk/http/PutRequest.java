package com.autel.drone.sdk.http;

import java.io.File;
import okhttp3.Request;
import okhttp3.RequestBody;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/PutRequest.class */
public class PutRequest extends BaseRequest {
    private static final String TAG = "PutRequest";
    private Request.Builder mBuilder;

    public PutRequest(String str, Headers headers, FormParams formParams) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.put(RequestFactory.generateRequestBody(null, formParams));
    }

    public PutRequest(String str, Headers headers, String str2, String str3) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.put(RequestFactory.generateRequestBody(str2, str3));
    }

    public PutRequest(String str, Headers headers, String str2, File file, boolean z) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        RequestBody requestBodyGenerateRequestBody = RequestFactory.generateRequestBody(str2, file);
        this.mBuilder.put(z ? new UploadRequestBody(requestBodyGenerateRequestBody, this) : requestBodyGenerateRequestBody);
    }

    public PutRequest(String str, Headers headers, String str2, byte[] bArr) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        this.mBuilder.put(RequestFactory.generateRequestBody(str2, bArr));
    }

    public PutRequest(String str, Headers headers, Mutlipart mutlipart, boolean z) {
        this.mBuilder = null;
        this.mBuilder = generateRequestBuilder(str, headers);
        if (mutlipart != null) {
            UploadRequestBody uploadRequestBodyGenerateBody = mutlipart.generateBody();
            this.mBuilder.put(z ? new UploadRequestBody(uploadRequestBodyGenerateBody, this) : uploadRequestBodyGenerateBody);
        }
    }

    @Override // com.autel.drone.sdk.http.BaseRequest
    public Request getRequest() {
        return this.mBuilder.build();
    }
}
