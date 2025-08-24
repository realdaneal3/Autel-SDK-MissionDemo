package com.autel.drone.sdk.http;

import java.io.File;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/Mutlipart.class */
public class Mutlipart {
    private MultipartBody.Builder mBuilder;

    public Mutlipart() {
        this.mBuilder = new MultipartBody.Builder();
    }

    public Mutlipart(String str) {
        this.mBuilder = new MultipartBody.Builder(str);
    }

    public Mutlipart setType(String str) {
        this.mBuilder.setType(MediaType.parse(str));
        return this;
    }

    public Mutlipart addPart(String str, String str2) {
        this.mBuilder.addFormDataPart(str, str2);
        return this;
    }

    public Mutlipart addPart(Headers headers, String str, String str2) {
        RequestBody requestBodyGenerateRequestBody = RequestFactory.generateRequestBody(str, str2);
        if (headers != null) {
            this.mBuilder.addPart(RequestFactory.generateHeaders(headers), requestBodyGenerateRequestBody);
        } else {
            this.mBuilder.addPart(requestBodyGenerateRequestBody);
        }
        return this;
    }

    public Mutlipart addPart(Headers headers, String str, byte[] bArr) {
        RequestBody requestBodyGenerateRequestBody = RequestFactory.generateRequestBody(str, bArr);
        if (headers != null) {
            this.mBuilder.addPart(RequestFactory.generateHeaders(headers), requestBodyGenerateRequestBody);
        } else {
            this.mBuilder.addPart(requestBodyGenerateRequestBody);
        }
        return this;
    }

    public Mutlipart addPart(String str, String str2, String str3, File file) {
        this.mBuilder.addFormDataPart(str, str2, RequestFactory.generateRequestBody(str3, file));
        return this;
    }

    public Mutlipart addPart(String str, String str2, String str3, InputStream inputStream) {
        this.mBuilder.addFormDataPart(str, str2, RequestFactory.generateRequestBody(str3, inputStream));
        return this;
    }

    public MultipartBody generateBody() {
        return this.mBuilder.build();
    }
}
