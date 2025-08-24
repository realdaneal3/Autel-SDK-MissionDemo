package com.autel.drone.sdk.http;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.autel.base.proguard.m;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.http.UploadRequestBody;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.store.SDKStorage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/BaseRequest.class */
public abstract class BaseRequest implements UploadRequestBody.ProgressListener, OKCancelable {
    private static final String TAG = "BaseRequest";
    private static Context mContext;
    private static final int DEFAULT_BUFFER_SIZE = 16384;
    public Call httpCall;
    private ResponseCallBack callBack = null;
    private Request request = null;
    private int mRetryCount = 0;
    private int mRetryNum = 0;
    private Boolean hasCancel = Boolean.FALSE;
    private boolean cancelable = false;
    private boolean mBigFile = false;

    public static void init(Context context) {
        mContext = context.getApplicationContext();
    }

    private boolean retry(OkHttpClient okHttpClient, Callback callback) {
        int i = this.mRetryNum;
        if (i >= this.mRetryCount) {
            return false;
        }
        this.mRetryNum = i + 1;
        okHttpClient.newCall(this.request).enqueue(callback);
        return true;
    }

    private boolean executeDownload(String str, boolean z, ResponseInterface responseInterface, ProgressCallBack progressCallBack) {
        if (progressCallBack == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            SDKLog.d(TAG, p0.a("parent path:").append(parentFile.getAbsolutePath()).toString());
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!file.createNewFile()) {
                return false;
            }
        } else if (!z) {
            progressCallBack.Progress(responseInterface.getContentLength(), file.length());
            if (responseInterface.getContentLength() == file.length()) {
                SDKLog.d(TAG, "file is exist, and repeat is false, not download again!");
                progressCallBack.onSuccess(file);
                return true;
            }
        }
        return executeDownload(file, responseInterface, progressCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.io.FileOutputStream, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.autel.drone.sdk.http.BaseRequest, java.lang.Throwable] */
    private boolean executeDownload(File file, ResponseInterface responseInterface, ResponseCallBack responseCallBack) throws Throwable {
        Object obj = null;
        InputStream inputStream = responseInterface.getInputStream();
        SDKLog.d(TAG, "executeDownload");
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                int i = 0;
                try {
                    long contentLength = responseInterface.getContentLength();
                    byte[] bArr = new byte[2048];
                    if (this.mBigFile) {
                        bArr = new byte[DEFAULT_BUFFER_SIZE];
                    }
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        if (this.httpCall.isCanceled()) {
                            inputStream.close();
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            break;
                        }
                        int i3 = i + i2;
                        i = i3;
                        Progress(i3, contentLength);
                    }
                    if (i == contentLength) {
                        if (responseCallBack != null) {
                            responseCallBack.onSuccess(file);
                        }
                    } else if (responseCallBack != null) {
                        responseCallBack.onFailure(AutelStatusCode.FILE_DATA_LOST.getCode(), new Throwable("download fail."));
                    }
                    ?? r0 = fileOutputStream;
                    try {
                        r0.close();
                    } catch (IOException unused) {
                        r0.printStackTrace();
                    }
                    try {
                        r0 = inputStream;
                        r0.close();
                        return true;
                    } catch (IOException unused2) {
                        r0.printStackTrace();
                        return true;
                    }
                } catch (FileNotFoundException e) {
                    obj = e;
                    printStackTrace();
                    ?? r02 = obj;
                    if (r02 != 0) {
                        try {
                            r02 = obj;
                            r02.close();
                        } catch (IOException unused3) {
                            r02.printStackTrace();
                        }
                    }
                    ?? r03 = inputStream;
                    if (r03 != 0) {
                        try {
                            r03 = inputStream;
                            r03.close();
                        } catch (IOException unused4) {
                            r03.printStackTrace();
                        }
                    }
                    return false;
                } catch (IOException e2) {
                    obj = e2;
                    printStackTrace();
                    ?? r04 = obj;
                    if (r04 != 0) {
                        try {
                            r04 = obj;
                            r04.close();
                        } catch (IOException unused5) {
                            r04.printStackTrace();
                        }
                    }
                    ?? r05 = inputStream;
                    if (r05 != 0) {
                        try {
                            r05 = inputStream;
                            r05.close();
                        } catch (IOException unused6) {
                            r05.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    obj = fileOutputStream;
                    ?? r06 = obj;
                    if (r06 != 0) {
                        try {
                            r06 = obj;
                            r06.close();
                        } catch (IOException unused7) {
                            r06.printStackTrace();
                        }
                    }
                    ?? r07 = inputStream;
                    if (r07 != 0) {
                        try {
                            r07 = inputStream;
                            r07.close();
                        } catch (IOException unused8) {
                            r07.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused9) {
            } catch (IOException unused10) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private <T> void execute(final OkHttpClient okHttpClient, final String str, final boolean z, final ProgressCallBack<T> progressCallBack) {
        this.callBack = progressCallBack;
        Request request = getRequest();
        this.request = request;
        if (okHttpClient == null || request == null) {
            return;
        }
        progressCallBack.onStart();
        Call callNewCall = okHttpClient.newCall(this.request);
        this.httpCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: com.autel.drone.sdk.http.BaseRequest.1
            public void onFailure(Call call, IOException iOException) {
                SDKLog.d(BaseRequest.TAG, call.toString() + " -----onFailure: : " + Log.getStackTraceString(iOException), iOException);
                if (!BaseRequest.this.retry(okHttpClient, this)) {
                    progressCallBack.onFailure(AutelStatusCode.NET_WORK_EXCEPTION.getCode(), iOException);
                }
                iOException.printStackTrace();
            }

            public void onResponse(@NonNull Call call, @NonNull Response response) {
                ProgressCallBack progressCallBack2;
                int i;
                Throwable th;
                Throwable th2;
                TokenInvalidException tokenInvalidException;
                response.headers();
                SDKLog.d(BaseRequest.TAG, response.toString());
                try {
                    if (response.isSuccessful()) {
                        OkHttpResponse okHttpResponse = new OkHttpResponse(response);
                        if (!progressCallBack.onInterrupt(okHttpResponse)) {
                            String str2 = str;
                            if (str2 != null) {
                                try {
                                    if (!BaseRequest.this.executeDownload(str2, z, (ResponseInterface) okHttpResponse, progressCallBack)) {
                                        progressCallBack.onFailure(AutelStatusCode.DOWNLOAD_FILE_FAILED.getCode(), new Throwable("##download fail."));
                                    }
                                } catch (Exception e) {
                                    SDKLog.d(BaseRequest.TAG, "executeDownload error:" + Log.getStackTraceString(e));
                                    ProgressCallBack progressCallBack3 = progressCallBack;
                                    if (progressCallBack3 != null) {
                                        progressCallBack3.onFailure(AutelStatusCode.DOWNLOAD_FILE_FAILED.getCode(), e);
                                    }
                                }
                            } else {
                                try {
                                    T tConvert = progressCallBack.convert(okHttpResponse);
                                    ProgressCallBack progressCallBack4 = progressCallBack;
                                    if (progressCallBack4 != null) {
                                        progressCallBack4.onSuccess(tConvert);
                                    }
                                } catch (Exception e2) {
                                    SDKLog.d(BaseRequest.TAG, "executeDownload error2:" + Log.getStackTraceString(e2));
                                    if (!BaseRequest.this.retry(okHttpClient, this)) {
                                        ProgressCallBack progressCallBack5 = progressCallBack;
                                        if (progressCallBack5 != null) {
                                            progressCallBack5.onFailure(AutelStatusCode.DATA_TRANSFORM_EXCEPTION.getCode(), new Throwable(e2.getMessage()));
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        SDKLog.d(BaseRequest.TAG, "response fail" + response.code() + response.message());
                        if (!BaseRequest.this.retry(okHttpClient, this) && progressCallBack != null) {
                            int iCode = response.code();
                            if (iCode == 401) {
                                progressCallBack2 = progressCallBack;
                                i = iCode;
                                th2 = tokenInvalidException;
                                tokenInvalidException = new TokenInvalidException("token is invalid");
                            } else {
                                progressCallBack2 = progressCallBack;
                                i = iCode;
                                th2 = th;
                                th = new Throwable("request fail! statuscode:" + iCode + response.message());
                            }
                            progressCallBack2.onFailure(i, th2);
                        }
                    }
                } catch (Exception e3) {
                    SDKLog.d(BaseRequest.TAG, "executeDownload error3:" + Log.getStackTraceString(e3));
                } finally {
                    response.close();
                }
            }
        });
    }

    private <T> void execute(final OkHttpClient okHttpClient, final String str, final boolean z, final ResponseCallBack<T> responseCallBack) {
        this.callBack = responseCallBack;
        Request request = getRequest();
        this.request = request;
        if (okHttpClient == null || request == null) {
            return;
        }
        responseCallBack.onStart();
        Call callNewCall = okHttpClient.newCall(this.request);
        this.httpCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: com.autel.drone.sdk.http.BaseRequest.2
            public void onFailure(Call call, IOException iOException) {
                SDKLog.d(BaseRequest.TAG, call.toString() + " -----onFailure: : " + Log.getStackTraceString(iOException), iOException);
                if (!BaseRequest.this.retry(okHttpClient, this)) {
                    responseCallBack.onFailure(AutelStatusCode.NET_WORK_EXCEPTION.getCode(), iOException);
                }
                iOException.printStackTrace();
            }

            public void onResponse(Call call, Response response) {
                ResponseCallBack responseCallBack2;
                Throwable th;
                Throwable th2;
                TokenInvalidException tokenInvalidException;
                okhttp3.Headers headers = response.headers();
                SDKLog.d(BaseRequest.TAG, response.toString());
                if (BaseRequest.this.request.toString().substring(BaseRequest.this.request.toString().lastIndexOf("=")).equals("=login}") && BaseRequest.this.request.toString().substring(BaseRequest.this.request.toString().lastIndexOf("=")) != null) {
                    for (int i = 0; i < headers.size(); i++) {
                        SDKStorage.INSTANCE.setStringValue(m.a("login_Key_", i), headers.name(i).split("=")[0] + "=" + headers.value(i).split(";")[0]);
                    }
                    SDKStorage.INSTANCE.setStringValue("login_key", String.valueOf(headers));
                }
                try {
                    if (response.isSuccessful()) {
                        OkHttpResponse okHttpResponse = new OkHttpResponse(response);
                        if (!responseCallBack.onInterrupt(okHttpResponse)) {
                            String str2 = str;
                            if (str2 != null) {
                                try {
                                    if (!BaseRequest.this.executeDownload(str2, z, okHttpResponse, responseCallBack)) {
                                        responseCallBack.onFailure(AutelStatusCode.DOWNLOAD_FILE_FAILED.getCode(), new Throwable("##download fail."));
                                    }
                                } catch (Exception e) {
                                    SDKLog.d(BaseRequest.TAG, "executeDownload error:" + Log.getStackTraceString(e));
                                    ResponseCallBack responseCallBack3 = responseCallBack;
                                    if (responseCallBack3 != null) {
                                        responseCallBack3.onFailure(AutelStatusCode.DOWNLOAD_FILE_FAILED.getCode(), e);
                                    }
                                }
                            } else {
                                try {
                                    Object objConvert = responseCallBack.convert(okHttpResponse);
                                    ResponseCallBack responseCallBack4 = responseCallBack;
                                    if (responseCallBack4 != null) {
                                        responseCallBack4.onSuccess(objConvert);
                                    }
                                } catch (Exception e2) {
                                    SDKLog.d(BaseRequest.TAG, "executeDownload error2:" + Log.getStackTraceString(e2));
                                    if (!BaseRequest.this.retry(okHttpClient, this)) {
                                        ResponseCallBack responseCallBack5 = responseCallBack;
                                        if (responseCallBack5 != null) {
                                            responseCallBack5.onFailure(AutelStatusCode.DATA_TRANSFORM_EXCEPTION.getCode(), new Throwable(e2.getMessage()));
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        SDKLog.d(BaseRequest.TAG, "response fail" + response.code() + response.message());
                        if (!BaseRequest.this.retry(okHttpClient, this) && responseCallBack != null) {
                            int iCode = response.code();
                            if (iCode == 401) {
                                responseCallBack2 = responseCallBack;
                                th2 = tokenInvalidException;
                                tokenInvalidException = new TokenInvalidException("token is invalid");
                            } else {
                                responseCallBack2 = responseCallBack;
                                th2 = th;
                                th = new Throwable("request fail! " + response.message());
                            }
                            responseCallBack2.onFailure(iCode, th2);
                        }
                    }
                } catch (Exception e3) {
                    SDKLog.d(BaseRequest.TAG, "executeDownload error3:" + Log.getStackTraceString(e3));
                } finally {
                    response.close();
                }
            }
        });
    }

    public abstract Request getRequest();

    public Request.Builder generateRequestBuilder(String str, Headers headers) {
        Request.Builder builder = new Request.Builder();
        try {
            builder.url(str);
        } catch (Exception unused) {
            builder.printStackTrace();
        }
        if (headers != null) {
            builder.headers(RequestFactory.generateHeaders(headers));
        }
        this.mBigFile = false;
        return builder;
    }

    public Request.Builder generateRequestBuilder(String str, Headers headers, boolean z) {
        Request.Builder builder = new Request.Builder();
        try {
            builder.url(str);
        } catch (Exception unused) {
            builder.printStackTrace();
        }
        if (headers != null) {
            builder.headers(RequestFactory.generateHeaders(headers));
        }
        this.mBigFile = z;
        return builder;
    }

    public void setRetryCount(int i) {
        this.mRetryCount = i;
    }

    public <T> void download(OkHttpClient okHttpClient, String str, boolean z, ResponseCallBack<T> responseCallBack) {
        execute(okHttpClient, str, z, responseCallBack);
    }

    public <T> void execute(OkHttpClient okHttpClient, ResponseCallBack<T> responseCallBack) {
        execute(okHttpClient, (String) null, false, (ResponseCallBack) responseCallBack);
    }

    public <T> void execute(OkHttpClient okHttpClient, String str, ProgressCallBack<T> progressCallBack) {
        execute(okHttpClient, str, false, (ProgressCallBack) progressCallBack);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [com.autel.drone.sdk.http.OkHttpResponse, com.autel.drone.sdk.http.ResponseInterface, java.lang.Throwable] */
    public <T> String executeByNotCallBack(OkHttpClient okHttpClient) {
        Request request = getRequest();
        this.request = request;
        if (request == null || okHttpClient == null) {
            return null;
        }
        Response responseExecute = okHttpClient.newCall(request).execute();
        try {
            if (!responseExecute.isSuccessful()) {
                throw new HttpResponseException("response is not successful");
            }
            ?? okHttpResponse = new OkHttpResponse(responseExecute);
            try {
                String string = okHttpResponse.getString();
                responseExecute.close();
                return string;
            } catch (Exception e) {
                okHttpResponse.printStackTrace();
                throw new HttpResponseException("get response string error!" + e.getMessage());
            }
        } catch (Throwable th) {
            Response response = responseExecute;
            if (response != null) {
                try {
                    response = responseExecute;
                    response.close();
                } catch (Throwable th2) {
                    th2.addSuppressed(response);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [okio.Sink] */
    public void downloadFile(OkHttpClient okHttpClient, File file) {
        Request request = getRequest();
        this.request = request;
        if (okHttpClient == null || request == null) {
            return;
        }
        Response responseExecute = okHttpClient.newCall(request).execute();
        try {
            ?? IsSuccessful = responseExecute.isSuccessful();
            if (IsSuccessful == 0) {
                throw new HttpResponseException("response is not successful");
            }
            try {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    Source source = Okio.source(inputStreamByteStream);
                    BufferedSource bufferedSourceBuffer = Okio.buffer(source);
                    byte[] byteArray = bufferedSourceBuffer.readByteArray();
                    bufferedSourceBuffer.close();
                    source.close();
                    inputStreamByteStream.close();
                    IsSuccessful = Okio.sink(file);
                    BufferedSink bufferedSinkBuffer = Okio.buffer((Sink) IsSuccessful);
                    bufferedSinkBuffer.write(byteArray);
                    bufferedSinkBuffer.flush();
                    bufferedSinkBuffer.close();
                    IsSuccessful.close();
                }
                responseExecute.close();
            } catch (Exception unused) {
                IsSuccessful.printStackTrace();
                throw new HttpResponseException("save record file error!");
            }
        } catch (Throwable th) {
            Response response = responseExecute;
            if (response != null) {
                try {
                    response = responseExecute;
                    response.close();
                } catch (Throwable th2) {
                    th2.addSuppressed(response);
                }
            }
            throw th;
        }
    }

    @Override // com.autel.drone.sdk.http.UploadRequestBody.ProgressListener
    public void Progress(long j, long j2) {
        ResponseCallBack responseCallBack = this.callBack;
        if (responseCallBack == null || !(responseCallBack instanceof ProgressCallBack) || responseCallBack == null) {
            return;
        }
        ((ProgressCallBack) responseCallBack).Progress(j, j2);
    }

    public boolean isCancelable() {
        return this.cancelable;
    }

    public void setCancelable(boolean z) {
        this.cancelable = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.http.BaseRequest] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // com.autel.drone.sdk.http.OKCancelable
    public void cancel() {
        ?? r0 = this;
        Boolean bool = r0.hasCancel;
        synchronized (bool) {
            if (r0.cancelable) {
                this.hasCancel = Boolean.TRUE;
                Call call = this.httpCall;
                if (call != null) {
                    call.cancel();
                    SDKLog.d(TAG, "cancel called");
                }
            }
            r0 = bool;
        }
    }

    private boolean executeDownload(String str, boolean z, ResponseInterface responseInterface, ResponseCallBack responseCallBack) {
        if (responseCallBack == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            SDKLog.d(TAG, p0.a("parent path:").append(parentFile.getAbsolutePath()).toString());
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!file.createNewFile()) {
                return false;
            }
        } else if (!z && responseInterface.getContentLength() == file.length()) {
            SDKLog.d(TAG, "file is exist, and repeat is false, not download again!");
            responseCallBack.onSuccess(file);
            return true;
        }
        return executeDownload(file, responseInterface, responseCallBack);
    }
}
