package com.autel.drone.sdk.http;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import okhttp3.Response;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/OkHttpResponse.class */
public class OkHttpResponse implements ResponseInterface {
    private Response response;
    private String responseStr = null;
    private byte[] responseByte = null;
    private InputStream responseStream = null;
    private long responseLength;

    public OkHttpResponse(Response response) {
        this.responseLength = 0L;
        this.response = response;
        this.responseLength = response.body().contentLength();
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public boolean isSuccess() {
        Response response = this.response;
        if (response != null) {
            return response.isSuccessful();
        }
        return false;
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public int getCode() {
        Response response = this.response;
        if (response != null) {
            return response.code();
        }
        return 0;
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public long getContentLength() {
        return this.responseLength;
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public String getHead(String str) {
        Response response = this.response;
        return response != null ? response.header(str) : "";
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public String getString() {
        if (this.responseStr == null) {
            this.responseStr = new String(getBytes());
        }
        return this.responseStr;
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public InputStream getInputStream() {
        if (this.responseStream == null) {
            this.responseStream = this.response.body().byteStream();
            if (this.response.body().contentLength() <= 0) {
                this.responseStream = new ByteArrayInputStream(getBytes());
                this.responseLength = r2.available();
            }
        }
        return this.responseStream;
    }

    @Override // com.autel.drone.sdk.http.ResponseInterface
    public byte[] getBytes() {
        if (this.responseByte == null) {
            this.responseByte = this.response.body().bytes();
        }
        return this.responseByte;
    }
}
