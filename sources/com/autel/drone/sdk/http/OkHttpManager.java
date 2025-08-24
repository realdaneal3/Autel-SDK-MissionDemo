package com.autel.drone.sdk.http;

import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.http.http_interface.IHttpClientInterface;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.HeartbeatProcessor;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/OkHttpManager.class */
public class OkHttpManager implements HttpInterface, IHttpClientInterface {
    private static volatile OkHttpManager okHttpManager;
    public static final String NEED_CHECK_TOKEN_KEY = "need_check_token_key";
    public static final String NEED_CHECK_TOKEN = "need_check_token";
    public static String CONTENT_TYPE = "application/x-www-form-urlencoded; charset=UTF-8";
    public static String JSON_TYPE = "application/json";
    private static final int MAX_CACHESIZE = 10485760;
    private static final int MAX_QEQUEST = 2;
    private OkHttpClient okHttpClient;
    private Headers headers;
    private int mRetryCount = 3;
    private SparseArray<Response> responseList = new SparseArray<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {, blocks: (B:7:0x000d, B:9:0x0015, B:11:0x001b, B:15:0x0033, B:17:0x0039, B:19:0x003f, B:21:0x0046, B:23:0x0050, B:24:0x0058, B:26:0x0064, B:28:0x0069, B:30:0x0070, B:32:0x0078, B:33:0x007d, B:34:0x008b, B:14:0x0030), top: B:42:0x000d }] */
    /* JADX WARN: Type inference failed for: r0v15, types: [javax.net.ssl.SSLContext] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.autel.drone.sdk.http.OkHttpManager get() {
        /*
            com.autel.drone.sdk.http.OkHttpManager r0 = com.autel.drone.sdk.http.OkHttpManager.okHttpManager
            if (r0 != 0) goto L92
            java.lang.Class<com.autel.drone.sdk.http.OkHttpManager> r0 = com.autel.drone.sdk.http.OkHttpManager.class
            r1 = r0
            r9 = r1
            monitor-enter(r0)
            r0 = 0
            r10 = r0
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            r1 = r0
            r10 = r1
            r1 = 0
            r2 = 1
            javax.net.ssl.TrustManager[] r2 = new javax.net.ssl.TrustManager[r2]     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            r3 = r2
            r4 = 0
            com.autel.drone.sdk.http.MyTrustManager r5 = new com.autel.drone.sdk.http.MyTrustManager     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            r6 = r5
            r6.<init>()     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            r3[r4] = r5     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            r3 = 0
            r0.init(r1, r2, r3)     // Catch: java.lang.Throwable -> L2a java.security.KeyManagementException -> L2d java.security.NoSuchAlgorithmException -> L30
            goto L33
        L2a:
            goto L8f
        L2d:
            goto L30
        L30:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L2a
        L33:
            r0 = r10
            okhttp3.OkHttpClient$Builder r1 = new okhttp3.OkHttpClient$Builder     // Catch: java.lang.Throwable -> L2a
            r2 = r1
            r11 = r2
            r1.<init>()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L58
            r0 = r10
            javax.net.ssl.SSLSocketFactory r0 = r0.getSocketFactory()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L58
            r0 = r11
            r1 = r10
            javax.net.ssl.SSLSocketFactory r1 = r1.getSocketFactory()     // Catch: java.lang.Throwable -> L2a
            com.autel.drone.sdk.http.MyTrustManager r2 = new com.autel.drone.sdk.http.MyTrustManager     // Catch: java.lang.Throwable -> L2a
            r3 = r2
            r10 = r3
            r2.<init>()     // Catch: java.lang.Throwable -> L2a
            r2 = r10
            okhttp3.OkHttpClient$Builder r0 = r0.sslSocketFactory(r1, r2)     // Catch: java.lang.Throwable -> L2a
        L58:
            r0 = r9
            r1 = r11
            r2 = r1
            r3 = r1; r4 = r2;      // Catch: java.lang.Throwable -> L2a
            r5 = 1
            okhttp3.OkHttpClient$Builder r4 = r4.retryOnConnectionFailure(r5)     // Catch: java.lang.Throwable -> L2a
            r4 = 10000(0x2710, double:4.9407E-320)
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L2a
            r6 = r5
            r10 = r6
            okhttp3.OkHttpClient$Builder r3 = r3.connectTimeout(r4, r5)     // Catch: java.lang.Throwable -> L2a
            r3 = 20000(0x4e20, double:9.8813E-320)
            r4 = r10
            okhttp3.OkHttpClient$Builder r2 = r2.readTimeout(r3, r4)     // Catch: java.lang.Throwable -> L2a
            r2 = 20000(0x4e20, double:9.8813E-320)
            r3 = r10
            okhttp3.OkHttpClient$Builder r1 = r1.writeTimeout(r2, r3)     // Catch: java.lang.Throwable -> L2a
            com.autel.drone.sdk.http.OkHttpManager r1 = new com.autel.drone.sdk.http.OkHttpManager     // Catch: java.lang.Throwable -> L2a
            r2 = r1
            r3 = r11
            okhttp3.OkHttpClient r3 = r3.build()     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2a
            com.autel.drone.sdk.http.OkHttpManager.okHttpManager = r1     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            goto L92
        L8f:
            r1 = r9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r0     // Catch: java.lang.Throwable -> L2a
        L92:
            com.autel.drone.sdk.http.OkHttpManager r0 = com.autel.drone.sdk.http.OkHttpManager.okHttpManager
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.http.OkHttpManager.get():com.autel.drone.sdk.http.OkHttpManager");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class<com.autel.drone.sdk.http.OkHttpManager>, java.lang.Throwable] */
    public static OkHttpManager getForLongTimeOut() {
        if (okHttpManager == null) {
            synchronized (OkHttpManager.class) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.retryOnConnectionFailure(true);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                builder.connectTimeout(10000L, timeUnit);
                builder.readTimeout(20000L, timeUnit);
                builder.writeTimeout(20000L, timeUnit);
                okHttpManager = new OkHttpManager(builder.build());
            }
        }
        return okHttpManager;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class<com.autel.drone.sdk.http.OkHttpManager>, java.lang.Throwable] */
    public static OkHttpManager getForOptimise(Context context, String str) {
        synchronized (OkHttpManager.class) {
            Cache cache = new Cache(new File(context.getCacheDir(), "http-cache"), 104857600L);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.retryOnConnectionFailure(true);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.connectTimeout(10000L, timeUnit);
            builder.readTimeout(20000L, timeUnit);
            builder.writeTimeout(20000L, timeUnit);
            builder.cache(cache);
            Protocol[] protocolArr = new Protocol[2];
            protocolArr[0] = Protocol.HTTP_1_1;
            protocolArr[1] = Protocol.HTTP_2;
            builder.protocols(Arrays.asList(protocolArr));
            builder.connectionPool(new ConnectionPool(20, 10L, TimeUnit.SECONDS));
            okHttpManager = new OkHttpManager(builder.build());
        }
        return okHttpManager;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class<com.autel.drone.sdk.http.OkHttpManager>, java.lang.Throwable] */
    public static OkHttpManager getForOtaTimeOut() {
        if (okHttpManager == null) {
            synchronized (OkHttpManager.class) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.retryOnConnectionFailure(true);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                builder.connectTimeout(10000L, timeUnit);
                builder.readTimeout(200000L, timeUnit);
                builder.writeTimeout(200000L, timeUnit);
                okHttpManager = new OkHttpManager(builder.build());
            }
        }
        return okHttpManager;
    }

    private OkHttpManager(OkHttpClient okHttpClient) {
        this.okHttpClient = null;
        this.okHttpClient = okHttpClient;
        Headers headers = new Headers();
        this.headers = headers;
        headers.put(Headers.HEAD_KEY_USER_AGENT, httpUtil.INSTANCE.getHttpUserAgent());
    }

    private String getUrlWithQueryString(String str, FormParams formParams) {
        if (formParams != null) {
            str = str + "?" + formParams.getParamString();
        }
        return str;
    }

    public static void postFileWithParams(Context context, String str, Map<String, String> map, File file) {
        OkHttpClient okHttpClient = new OkHttpClient();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (file != null) {
            type.addFormDataPart("file", file.getName(), RequestBody.create(MediaType.parse(FileConstants.MULTI_PART_FORM_DATA), file));
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                type.addFormDataPart(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        }
        okHttpClient.newBuilder().readTimeout(HeartbeatProcessor.TIMEOUT_DRONE, TimeUnit.MILLISECONDS).build().newCall(new Request.Builder().url(str).post(type.build()).tag(context).build()).enqueue(new Callback() { // from class: com.autel.drone.sdk.http.OkHttpManager.1
            public void onFailure(Call call, IOException iOException) {
                Log.i("lfq", p0.a("onFailure").append(iOException.toString()).toString());
            }

            public void onResponse(Call call, Response response) {
                if (!response.isSuccessful()) {
                    Log.i("lfq", response.message() + " error : body " + response.body().string());
                } else {
                    Log.i("lfq", response.message() + " , body " + response.body().string());
                }
            }
        });
    }

    public OkHttpClient getOkHttpClient() {
        return this.okHttpClient;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void head(String str, Headers headers, ResponseCallBack<T> responseCallBack) {
        HeadRequest headRequest = new HeadRequest(str, headers);
        headRequest.setRetryCount(this.mRetryCount);
        headRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void get(String str, Headers headers, ResponseCallBack<T> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, headers, true);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> BaseRequest get(String str, Headers headers, String str2, ProgressCallBack<T> progressCallBack) {
        GetRequest getRequest = new GetRequest(str, headers);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.execute(this.okHttpClient, str2, progressCallBack);
        return getRequest;
    }

    public <T> BaseRequest getBigFile(String str, Headers headers, String str2, ProgressCallBack<T> progressCallBack) {
        GetRequest getRequest = new GetRequest(str, headers, true);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.setCancelable(true);
        getRequest.execute(this.okHttpClient, str2, progressCallBack);
        return getRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void get(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, headers, formParams);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void post(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, formParams);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void post(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, str3);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void post(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, file, responseCallBack instanceof ProgressCallBack);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void post(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, bArr);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void post(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, mutlipart, responseCallBack instanceof ProgressCallBack);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void put(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack) {
        PutRequest putRequest = new PutRequest(str, headers, formParams);
        putRequest.setRetryCount(this.mRetryCount);
        putRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void put(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack) {
        PutRequest putRequest = new PutRequest(str, headers, str2, str3);
        putRequest.setRetryCount(this.mRetryCount);
        putRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void put(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack) {
        PutRequest putRequest = new PutRequest(str, headers, str2, file, responseCallBack instanceof ProgressCallBack);
        putRequest.setRetryCount(this.mRetryCount);
        putRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void put(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack) {
        PutRequest putRequest = new PutRequest(str, headers, str2, bArr);
        putRequest.setRetryCount(this.mRetryCount);
        putRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void put(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack) {
        PutRequest putRequest = new PutRequest(str, headers, mutlipart, responseCallBack instanceof ProgressCallBack);
        putRequest.setRetryCount(this.mRetryCount);
        putRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void delete(String str, Headers headers, ResponseCallBack<T> responseCallBack) {
        DeleteRequest deleteRequest = new DeleteRequest(str, headers);
        deleteRequest.setRetryCount(this.mRetryCount);
        deleteRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void delete(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack) {
        DeleteRequest deleteRequest = new DeleteRequest(str, headers, formParams);
        deleteRequest.setRetryCount(this.mRetryCount);
        deleteRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void delete(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack) {
        DeleteRequest deleteRequest = new DeleteRequest(str, headers, str2, str3);
        deleteRequest.setRetryCount(this.mRetryCount);
        deleteRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> void delete(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack) {
        DeleteRequest deleteRequest = new DeleteRequest(str, headers, str2, bArr);
        deleteRequest.setRetryCount(this.mRetryCount);
        deleteRequest.execute(this.okHttpClient, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public void download(String str, String str2, ResponseCallBack<File> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, null);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.download(this.okHttpClient, str2, true, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public void download(String str, String str2, FormParams formParams, ResponseCallBack<File> responseCallBack) {
        download(str, str2, formParams, true, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public void download(String str, String str2, boolean z, ResponseCallBack<File> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, null);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.download(this.okHttpClient, str2, z, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public void download(String str, String str2, FormParams formParams, boolean z, ResponseCallBack<File> responseCallBack) {
        download(getUrlWithQueryString(str, formParams), str2, z, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public Object postNotCallback(String str, Headers headers, FormParams formParams) {
        PostRequest postRequest = new PostRequest(str, headers, formParams);
        postRequest.setRetryCount(this.mRetryCount);
        return postRequest.executeByNotCallBack(this.okHttpClient);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public Object postNotCallback(String str, Headers headers, Mutlipart mutlipart) {
        PostRequest postRequest = new PostRequest(str, headers, mutlipart, false);
        postRequest.setRetryCount(this.mRetryCount);
        return postRequest.executeByNotCallBack(this.okHttpClient);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public void downloadFile(String str, Headers headers, FormParams formParams, File file) {
        PostRequest postRequest = new PostRequest(str, headers, formParams);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.downloadFile(this.okHttpClient, file);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public OKCancelable downloadCancelable(String str, String str2, ResponseCallBack<File> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, null);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.setCancelable(true);
        getRequest.download(this.okHttpClient, str2, true, responseCallBack);
        return getRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public OKCancelable downloadCancelable(String str, String str2, FormParams formParams, ResponseCallBack<File> responseCallBack) {
        return downloadCancelable(str, str2, formParams, true, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public OKCancelable downloadCancelable(String str, String str2, boolean z, ResponseCallBack<File> responseCallBack) {
        GetRequest getRequest = new GetRequest(str, null);
        getRequest.setRetryCount(this.mRetryCount);
        getRequest.setCancelable(true);
        getRequest.download(this.okHttpClient, str2, z, responseCallBack);
        return getRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public OKCancelable downloadCancelable(String str, String str2, FormParams formParams, boolean z, ResponseCallBack<File> responseCallBack) {
        return downloadCancelable(getUrlWithQueryString(str, formParams), str2, z, responseCallBack);
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> OKCancelable uploadCancelable(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, formParams);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.setCancelable(true);
        postRequest.execute(this.okHttpClient, responseCallBack);
        return postRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, str3);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.setCancelable(true);
        postRequest.execute(this.okHttpClient, responseCallBack);
        return postRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, file, responseCallBack instanceof ProgressCallBack);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.setCancelable(true);
        postRequest.execute(this.okHttpClient, responseCallBack);
        return postRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, str2, bArr);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.setCancelable(true);
        postRequest.execute(this.okHttpClient, responseCallBack);
        return postRequest;
    }

    @Override // com.autel.drone.sdk.http.HttpInterface
    public <T> OKCancelable uploadCancelable(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack) {
        PostRequest postRequest = new PostRequest(str, headers, mutlipart, responseCallBack instanceof ProgressCallBack);
        postRequest.setRetryCount(this.mRetryCount);
        postRequest.setCancelable(true);
        postRequest.execute(this.okHttpClient, responseCallBack);
        return postRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public void download(int i, String str, long j, boolean z) throws HttpDownloadError {
        Request.Builder builderUrl = new Request.Builder().url(str);
        if (j > 0 && z) {
            builderUrl.addHeader("RANGE", "bytes=" + j + "-");
            SDKLog.d("OkHttpClientManager", "resume range:" + j);
        }
        Response responseExecute = this.okHttpClient.newCall(builderUrl.build()).execute();
        if (!responseExecute.isSuccessful()) {
            responseExecute.close();
            throw new HttpDownloadError(responseExecute.code());
        }
        synchronized (this) {
            this.responseList.remove(i);
            this.responseList.put(i, responseExecute);
        }
    }

    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public int code(int i) {
        return this.responseList.get(i).code();
    }

    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public synchronized boolean isSuccessful(int i) {
        return this.responseList.get(i).isSuccessful();
    }

    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public String header(int i, String str) {
        Log.d("Ivanwu", this.responseList.get(i).headers().toString());
        return this.responseList.get(i).header(str);
    }

    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public long contentLength(int i) {
        return this.responseList.get(i).body().contentLength();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003f A[Catch: IOException -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0074, blocks: (B:4:0x0033, B:7:0x003f, B:8:0x0060, B:10:0x0065), top: B:15:0x0033 }] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStream, java.lang.Throwable] */
    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.InputStream byteStream(int r6) {
        /*
            r5 = this;
            r0 = r5
            android.util.SparseArray<okhttp3.Response> r0 = r0.responseList
            r1 = r6
            java.lang.Object r0 = r0.get(r1)
            okhttp3.Response r0 = (okhttp3.Response) r0
            r1 = r0
            r5 = r1
            okhttp3.ResponseBody r0 = r0.body()
            java.io.InputStream r0 = r0.byteStream()
            r1 = r0
            r6 = r1
            java.lang.String r1 = "11111length:"
            java.lang.StringBuilder r1 = com.autel.base.proguard.p0.a(r1)
            r2 = r5
            okhttp3.ResponseBody r2 = r2.body()
            long r2 = r2.contentLength()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Ivanwu"
            r3 = r1; r1 = r2; r2 = r3; 
            int r1 = android.util.Log.d(r1, r2)
            if (r0 == 0) goto L3f
            r0 = r5
            okhttp3.ResponseBody r0 = r0.body()     // Catch: java.io.IOException -> L74
            long r0 = r0.contentLength()     // Catch: java.io.IOException -> L74
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L77
        L3f:
            java.lang.String r0 = "Ivanwu"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L74
            r2 = r1
            r2.<init>()     // Catch: java.io.IOException -> L74
            java.lang.String r2 = "length:"
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.io.IOException -> L74
            r2 = r5
            okhttp3.ResponseBody r2 = r2.body()     // Catch: java.io.IOException -> L74
            long r2 = r2.contentLength()     // Catch: java.io.IOException -> L74
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.io.IOException -> L74
            java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> L74
            int r0 = android.util.Log.d(r0, r1)     // Catch: java.io.IOException -> L74
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> L74
            r1 = r0
            r7 = r1
            r1 = r5
            okhttp3.ResponseBody r1 = r1.body()     // Catch: java.io.IOException -> L74
            byte[] r1 = r1.bytes()     // Catch: java.io.IOException -> L74
            r0.<init>(r1)     // Catch: java.io.IOException -> L74
            r0 = r7
            r6 = r0
            goto L77
        L74:
            r0.printStackTrace()
        L77:
            r0 = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.http.OkHttpManager.byteStream(int):java.io.InputStream");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.autel.drone.sdk.http.http_interface.IHttpClientInterface
    public void close(int i) {
        if (this.responseList.get(i) != null) {
            this.responseList.get(i).close();
        }
        synchronized (this) {
            this.responseList.remove(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.drone.sdk.http.OkHttpManager] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.autel.drone.sdk.http.Headers] */
    public Headers getRefreshTokenHeaders() {
        ?? r0 = this;
        Headers headers = null;
        try {
            r0 = (Headers) r0.headers.clone();
            headers = r0;
            r0.put(NEED_CHECK_TOKEN_KEY, NEED_CHECK_TOKEN);
        } catch (CloneNotSupportedException unused) {
            r0.printStackTrace();
        }
        return headers;
    }
}
