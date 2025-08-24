package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.autel.drone.sdk.http.FormParams;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.http.OkHttpManager;
import com.autel.drone.sdk.http.RequestFactory;
import com.autel.drone.sdk.http.ResponseCallBack;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTypeEnum;
import com.autel.drone.sdk.vmodelx.module.log.LogCancelRequestBean;
import com.autel.drone.sdk.vmodelx.module.log.LogConfirmRequestBean;
import com.autel.drone.sdk.vmodelx.module.log.LogPrepareRequestBean;
import com.autel.drone.sdk.vmodelx.module.log.LogPrepareResponseBean;
import com.autel.drone.sdk.vmodelx.module.log.LogResultBaseBean;
import com.autel.drone.sdk.vmodelx.module.log.LogResultBean;
import com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody;
import com.google.gson.Gson;
import de.tavendo.autobahn.WebSocket;
import io.netty.handler.ssl.SslContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u001c\u0010&\u001a\u00020\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170(2\u0006\u0010)\u001a\u00020\u0007J\u0006\u0010*\u001a\u00020\u0004J\u001a\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004H\u0002J(\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\b\u0010/\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0007H\u0002J\b\u00101\u001a\u0004\u0018\u000102J\u001a\u00103\u001a\u0004\u0018\u00010\u00042\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0002J\u0006\u00106\u001a\u00020\"J\u0006\u00107\u001a\u00020$J\u0010\u00108\u001a\u00020$2\b\u00109\u001a\u0004\u0018\u000102J\u000e\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u000202J \u0010<\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J$\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020?2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020@0(2\u0006\u0010)\u001a\u00020\u0007J\u001e\u0010=\u001a\u00020\"2\b\u0010A\u001a\u0004\u0018\u00010\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020@0(J$\u0010B\u001a\u00020\"2\u0006\u0010>\u001a\u00020C2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020@0(2\u0006\u0010)\u001a\u00020\u0007J(\u0010B\u001a\u00020\"2\b\u0010D\u001a\u0004\u0018\u00010\u00042\b\u0010E\u001a\u0004\u0018\u00010\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020@0(J$\u0010F\u001a\u00020\"2\u0006\u0010>\u001a\u00020G2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010)\u001a\u00020\u0007J>\u0010F\u001a\u00020\"2\b\u0010D\u001a\u0004\u0018\u00010\u00042\u0006\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010)\u001a\u00020\u0007J.\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020P2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010RJH\u0010S\u001a\u00020\"2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00042\u0006\u0010O\u001a\u00020P2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010R2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010)\u001a\u00020\u0007H\u0002J@\u0010X\u001a\u00020\"2\u0006\u0010L\u001a\u00020M2\u0006\u0010O\u001a\u00020P2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010R2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u0007H\u0002J\u001a\u0010Z\u001a\u00020M*\u00020M2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\\R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n��R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n��R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000e¨\u0006^"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/LogNetApiUtil;", "", "()V", "CLASS_NAME", "", "HMAC_MD5A_LGORITHM", "RETRY_MAX_COUNTS", "", "SALT_LENGTH", "TAG", "appId", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "baseURL", "getBaseURL", "setBaseURL", "mLogCall", "Lokhttp3/Call;", "mLogPrepareResponseBean", "Lcom/autel/drone/sdk/vmodelx/module/log/LogPrepareResponseBean;", "mLogResult", "Lcom/autel/drone/sdk/vmodelx/module/log/LogResultBean;", "sKey", "getSKey", "setSKey", "salt", "getSalt", "setSalt", "timestamp", "getTimestamp", "setTimestamp", "cancelLogUpload", "", "checkIfValidUrl", "", "url", "genSeqno", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "retryCount", "generateQueryString", "generateSignString", "message", "appKey", "notice", "getLanguage", "n", "getSystemLocal", "Ljava/util/Locale;", "hMacWithJava", "data", SslContext.ALIAS, "init", "isBuildTypeRelease", "isChina", "currentCountry", "isLanguageChinese", "locale", "joinParamString", "logCancel", "bean", "Lcom/autel/drone/sdk/vmodelx/module/log/LogCancelRequestBean;", "Lcom/autel/drone/sdk/vmodelx/module/log/LogResultBaseBean;", "logId", "logConfirm", "Lcom/autel/drone/sdk/vmodelx/module/log/LogConfirmRequestBean;", "log_id", "etags", "logPrepare", "Lcom/autel/drone/sdk/vmodelx/module/log/LogPrepareRequestBean;", "fileSize", "chunk_size", "expire_ts", "putLogFile", "file", "Ljava/io/File;", "desPath", "fileType", "Lcom/autel/drone/sdk/vmodelx/module/fileservice/FileTypeEnum;", "listener", "Lcom/autel/drone/sdk/vmodelx/module/fileservice/FileTransmitListener;", "queryPostProgressWithRetry", "client", "Lokhttp3/OkHttpClient;", "headers", "Lcom/autel/drone/sdk/http/Headers;", "uploadWithProgress", "progress", "slice", "start", "", "end", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/LogNetApiUtil.class */
public final class LogNetApiUtil {

    @Nullable
    private String baseURL;

    @Nullable
    private LogResultBean mLogResult;

    @Nullable
    private LogPrepareResponseBean mLogPrepareResponseBean;

    @Nullable
    private Call mLogCall;

    @NotNull
    private final String TAG = "SystemUpgrade";

    @NotNull
    private final String CLASS_NAME = "OtaNetApiUtil";

    @NotNull
    private final String HMAC_MD5A_LGORITHM = "HmacMD5";
    private final int SALT_LENGTH = 6;

    @NotNull
    private String appId = "10003";

    @NotNull
    private String salt = "QAZ123CSA";

    @NotNull
    private String timestamp = "";

    @NotNull
    private String sKey = "YXV0ZWxhdXRvbm9teW1vZGVseA";
    private final int RETRY_MAX_COUNTS = 5;

    private final String joinParamString(String str, String str2, String str3) {
        String string = new StringBuffer(str).append(str2).append(str3).toString();
        Intrinsics.checkNotNullExpressionValue(string, "appIdBuffer.append(notic…end(timestamp).toString()");
        SDKLog.d(this.TAG, "message is " + string);
        return string;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String, java.lang.Throwable] */
    private final String generateSignString(String str, String str2) {
        ?? HMacWithJava;
        try {
            HMacWithJava = hMacWithJava(str, str2);
            return HMacWithJava;
        } catch (InvalidKeyException unused) {
            HMacWithJava.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            HMacWithJava.printStackTrace();
            return null;
        }
    }

    private final String hMacWithJava(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, this.HMAC_MD5A_LGORITHM);
        Mac mac = Mac.getInstance(this.HMAC_MD5A_LGORITHM);
        mac.init(secretKeySpec);
        byte[] bytes2 = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        return Base64.encodeToString(mac.doFinal(bytes2), 2);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder, java.lang.Throwable] */
    private final String getSalt(int i) throws UnsupportedEncodingException {
        int i2;
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        ?? sb = new StringBuilder();
        int i3 = 0;
        if (i > 0) {
            do {
                i2 = i3 + 1;
                i3 = i2;
                sb.append(charArray[new Random().nextInt(charArray.length)]);
            } while (i2 < i);
        }
        String string = sb.toString();
        String str = string;
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        try {
            String strEncode = URLEncoder.encode(sb.toString(), WebSocket.UTF8_ENCODING);
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(sb.toString(), \"UTF-8\")");
            str = strEncode;
        } catch (UnsupportedEncodingException unused) {
            sb.printStackTrace();
        }
        return str;
    }

    private final synchronized void queryPostProgressWithRetry(File file, String str, FileTypeEnum fileTypeEnum, FileTransmitListener<String> fileTransmitListener, OkHttpClient okHttpClient, Headers headers, int i) {
        uploadWithProgress(file, fileTypeEnum, fileTransmitListener, okHttpClient, headers, 0);
    }

    private final synchronized void uploadWithProgress(File file, final FileTypeEnum fileTypeEnum, final FileTransmitListener<String> fileTransmitListener, OkHttpClient okHttpClient, Headers headers, int i) {
        if (i > 0) {
            headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length() - i));
            if (i > 0) {
                long length = file.length() - 1;
                file.length();
                headers.put(Headers.HEAD_KEY_CONTENT_RANGE, "bytes " + i + "-" + length + "/" + headers);
            }
        }
        ProgressRequestBody progressRequestBody = new ProgressRequestBody(file, "application/octet-stream", new ProgressRequestBody.ProgressListener() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil$uploadWithProgress$requestBody$1
            @Override // com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody.ProgressListener
            public void onProgress(long j, long j2, long j3) {
                FileTransmitListener<String> fileTransmitListener2 = fileTransmitListener;
                if (fileTransmitListener2 == null) {
                    return;
                }
                fileTransmitListener2.onProgress(j, j2, Long.valueOf(j3));
            }

            @Override // com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody.ProgressListener
            public void onFailed(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "message");
                FileTransmitListener<String> fileTransmitListener2 = fileTransmitListener;
                if (fileTransmitListener2 == null) {
                    return;
                }
                fileTransmitListener2.onFailed(str);
            }
        }, i);
        Request.Builder builder = new Request.Builder();
        String str = FileConstants.FILE_UPLOAD_URL;
        Intrinsics.checkNotNullExpressionValue(str, "FILE_UPLOAD_URL");
        Request.Builder builderPost = builder.url(str).addHeader(Headers.HEAD_KEY_CONTENT_TYPE, FileConstants.MULTI_PART_FORM_DATA).post(progressRequestBody);
        okhttp3.Headers headersGenerateHeaders = RequestFactory.generateHeaders(headers);
        Intrinsics.checkNotNullExpressionValue(headersGenerateHeaders, "generateHeaders(headers)");
        try {
            Call callNewCall = okHttpClient.newCall(builderPost.headers(headersGenerateHeaders).build());
            this.mLogCall = callNewCall;
            if (callNewCall == null) {
                return;
            }
            callNewCall.enqueue(new Callback() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil.uploadWithProgress.1
                public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(iOException, "e");
                    FileTransmitListener<String> fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onFailed(iOException.getMessage());
                    }
                    iOException.printStackTrace();
                }

                public void onResponse(@NotNull Call call, @NotNull Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!response.isSuccessful()) {
                        SDKLog.i(this.TAG, this.CLASS_NAME + "[uploadFile][response]Unexpected code " + response);
                    }
                    SDKLog.i(this.TAG, this.CLASS_NAME + "[uploadFile][onSuccess][FileType]" + fileTypeEnum + "[data]" + response);
                    FileTransmitListener<String> fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 == null) {
                        return;
                    }
                    ResponseBody responseBodyBody = response.body();
                    fileTransmitListener2.onSuccess(responseBodyBody == null ? null : responseBodyBody.string());
                }
            });
        } catch (Exception e) {
            SDKLog.i(this.TAG, this.CLASS_NAME + "[uploadFile][Exception]  " + e.getMessage());
            if (fileTransmitListener != null) {
                fileTransmitListener.onFailed(e.getMessage());
            }
            e.printStackTrace();
        }
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    public final void setAppId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId = str;
    }

    @NotNull
    public final String getSalt() {
        return this.salt;
    }

    public final void setSalt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.salt = str;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timestamp = str;
    }

    @NotNull
    public final String getSKey() {
        return this.sKey;
    }

    public final void setSKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sKey = str;
    }

    @Nullable
    public final String getBaseURL() {
        return this.baseURL;
    }

    public final void setBaseURL(@Nullable String str) {
        this.baseURL = str;
    }

    public final void init() {
        if (this.baseURL == null) {
            Context sContext = SDKManager.Companion.get().getSContext();
            Intrinsics.checkNotNull(sContext);
            String language = sContext.getResources().getConfiguration().locale.getLanguage();
            SDKLog.i(this.TAG, "countryCode is " + language);
            if (!TextUtils.isEmpty(language)) {
                Intrinsics.checkNotNullExpressionValue(language, "countryCode");
                if (!StringsKt.contains$default(language, "cn", false, 2, (Object) null) && !StringsKt.contains$default(language, "CN", false, 2, (Object) null)) {
                    StringsKt.contains$default(language, "zh", false, 2, (Object) null);
                }
            }
            this.baseURL = FileConstants.LOG_TEST_CHINA_BASE_IP;
            Intrinsics.checkNotNullExpressionValue(language, "countryCode");
            if (language.length() == 0) {
                isChina(getSystemLocal());
                this.baseURL = FileConstants.LOG_TEST_CHINA_BASE_IP;
            }
            SDKLog.i(this.TAG, "baseURL is " + this.baseURL);
        }
    }

    public final boolean checkIfValidUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        return SetsKt.setOf(new String[]{"https://ota-management.autelrobotics.cn", "https://ota-management.autelrobotics.com", "https://ota-management.autelrobotics.cn/test", "https://ota-management.autelrobotics.com/test", "https://ota-management.autelrobotics.cn/dev"}).contains(str);
    }

    public final boolean isBuildTypeRelease() {
        return "release" == "release";
    }

    @Nullable
    public final Locale getSystemLocal() {
        LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(configuration)");
        return locales.get(0);
    }

    public final boolean isChina(@Nullable Locale locale) {
        Intrinsics.checkNotNull(locale);
        return Intrinsics.areEqual(locale.getCountry(), Locale.CHINA.getCountry()) || Intrinsics.areEqual(locale.getCountry(), Locale.CHINESE.getCountry());
    }

    public final boolean isLanguageChinese(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return StringsKt.equals(Intrinsics.areEqual("zh", Locale.CHINA.getLanguage()) ? Locale.CHINA.getLanguage() : "zh", locale.getLanguage(), true);
    }

    @Nullable
    public final String getLanguage() {
        Locale systemLocal = getSystemLocal();
        Intrinsics.checkNotNull(systemLocal);
        return systemLocal.getLanguage();
    }

    @NotNull
    public final synchronized String generateQueryString() throws UnsupportedEncodingException {
        String salt = getSalt(this.SALT_LENGTH);
        this.salt = salt;
        SDKLog.d(this.TAG, "salt is " + salt);
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        this.timestamp = strValueOf;
        String strGenerateSignString = generateSignString(this.appId, this.salt, strValueOf, this.sKey);
        SDKLog.d(this.TAG, "sign is " + strGenerateSignString);
        String str = "?appid=" + this.appId + "&noice=" + this.salt + "&timestamp=" + this.timestamp + "&sign=" + strGenerateSignString;
        SDKLog.d(this.TAG, "queryString is " + str);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    @Nullable
    public final String generateSignString(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "notice");
        Intrinsics.checkNotNullParameter(str3, "timestamp");
        Intrinsics.checkNotNullParameter(str4, "sKey");
        ?? GenerateSignString = generateSignString(joinParamString(str, str2, str3), str4);
        String str5 = GenerateSignString;
        try {
            GenerateSignString = URLEncoder.encode((String) GenerateSignString, WebSocket.UTF8_ENCODING);
            str5 = GenerateSignString;
        } catch (UnsupportedEncodingException unused) {
            GenerateSignString.printStackTrace();
        }
        return str5;
    }

    public final void genSeqno(@NotNull final CommonCallbacks.CompletionCallbackWithParam<LogResultBean> completionCallbackWithParam, final int i) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        Headers headers = new Headers();
        String str = this.baseURL + FileConstants.AUTEL_LOG_GEN_SEQNO + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.CONTENT_TYPE);
        SDKLog.i(this.TAG, this.CLASS_NAME + "[genSeqno][reqUrl] " + str);
        OkHttpManager.get().get(str, headers, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil.genSeqno.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, @NotNull Throwable th) {
                Intrinsics.checkNotNullParameter(th, "e");
                SDKLog.e(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[genSeqno][onFailure]" + i2 + "[errorMsg]" + th.getMessage() + "[retryCount]" + i);
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    LogNetApiUtil.this.genSeqno(completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam<LogResultBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(@NotNull String str2) {
                Intrinsics.checkNotNullParameter(str2, "response");
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[genSeqno][data]" + str2);
                Gson gson = new Gson();
                LogNetApiUtil.this.mLogResult = (LogResultBean) gson.fromJson(str2, LogResultBean.class);
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "onSuccess" + LogNetApiUtil.this.mLogResult);
                CommonCallbacks.CompletionCallbackWithParam<LogResultBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onSuccess(LogNetApiUtil.this.mLogResult);
            }
        });
    }

    public final void logPrepare(@Nullable String str, int i, int i2, int i3, @NotNull CommonCallbacks.CompletionCallbackWithParam<LogPrepareResponseBean> completionCallbackWithParam, int i4) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        LogResultBean logResultBean = this.mLogResult;
        Intrinsics.checkNotNull(logResultBean);
        if (TextUtils.isEmpty(logResultBean.getResult())) {
            SDKLog.i(this.TAG, this.CLASS_NAME + "mLogResult.getResult() is empty or null ");
            return;
        }
        LogResultBean logResultBean2 = this.mLogResult;
        Intrinsics.checkNotNull(logResultBean2);
        logPrepare(new LogPrepareRequestBean(logResultBean2.getResult(), str, i, i2, i3), completionCallbackWithParam, i4);
    }

    public final void logPrepare(@NotNull final LogPrepareRequestBean logPrepareRequestBean, @NotNull final CommonCallbacks.CompletionCallbackWithParam<LogPrepareResponseBean> completionCallbackWithParam, final int i) {
        Intrinsics.checkNotNullParameter(logPrepareRequestBean, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        Headers headers = new Headers();
        String str = this.baseURL + FileConstants.AUTEL_LOG_PREPARE + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.CONTENT_TYPE);
        SDKLog.i(this.TAG, this.CLASS_NAME + "[logPrepare][reqUrl] " + str);
        FormParams formParams = new FormParams();
        formParams.addForm("msg_id", logPrepareRequestBean.getMsg_id());
        formParams.addForm("log_id", logPrepareRequestBean.getLog_id());
        formParams.addForm("size", String.valueOf(logPrepareRequestBean.getSize()));
        formParams.addForm("chunk_size", String.valueOf(logPrepareRequestBean.getChunk_size()));
        formParams.addForm("expire_ts", String.valueOf(logPrepareRequestBean.getExpire_ts()));
        OkHttpManager.get().post(str, headers, formParams, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil.logPrepare.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, @NotNull Throwable th) {
                Intrinsics.checkNotNullParameter(th, "e");
                SDKLog.e(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logPrepare][code]" + i2 + "[errorMsg]" + th.getMessage() + "code is " + i2 + "[retryCount]" + i);
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    LogNetApiUtil.this.logPrepare(logPrepareRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam<LogPrepareResponseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(@NotNull String str2) {
                Intrinsics.checkNotNullParameter(str2, "response");
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logPrepare][data]" + str2);
                Gson gson = new Gson();
                LogNetApiUtil.this.mLogPrepareResponseBean = (LogPrepareResponseBean) gson.fromJson(str2, LogPrepareResponseBean.class);
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "onSuccess" + LogNetApiUtil.this.mLogPrepareResponseBean);
                CommonCallbacks.CompletionCallbackWithParam<LogPrepareResponseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onSuccess(LogNetApiUtil.this.mLogPrepareResponseBean);
            }
        });
    }

    public final void logConfirm(@Nullable String str, @Nullable String str2, @NotNull CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        LogResultBean logResultBean = this.mLogResult;
        Intrinsics.checkNotNull(logResultBean);
        String result = logResultBean.getResult();
        LogPrepareResponseBean logPrepareResponseBean = this.mLogPrepareResponseBean;
        Intrinsics.checkNotNull(logPrepareResponseBean);
        logConfirm(new LogConfirmRequestBean(result, str, logPrepareResponseBean.getResult().getUpload_id(), str2), completionCallbackWithParam, 5);
    }

    public final void logConfirm(@NotNull final LogConfirmRequestBean logConfirmRequestBean, @NotNull final CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam, final int i) {
        Intrinsics.checkNotNullParameter(logConfirmRequestBean, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        Headers headers = new Headers();
        String str = this.baseURL + FileConstants.AUTEL_LOG_CONFIRM + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.CONTENT_TYPE);
        SDKLog.i(this.TAG, this.CLASS_NAME + "[logConfirm][reqUrl] " + str);
        FormParams formParams = new FormParams();
        formParams.addForm("msg_id", logConfirmRequestBean.getMsg_id());
        formParams.addForm("log_id", logConfirmRequestBean.getLog_id());
        formParams.addForm("upload_id", logConfirmRequestBean.getUpload_id().toString());
        formParams.addForm("etags", logConfirmRequestBean.getEtags().toString());
        OkHttpManager.get().post(str, headers, formParams, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil.logConfirm.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, @NotNull Throwable th) {
                Intrinsics.checkNotNullParameter(th, "e");
                SDKLog.e(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logConfirm][code]" + i2 + "[errorMsg]" + th.getMessage() + "code is " + i2 + "[retryCount]" + i);
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    LogNetApiUtil.this.logConfirm(logConfirmRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(@NotNull String str2) {
                Intrinsics.checkNotNullParameter(str2, "response");
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logConfirm][data]" + str2);
                LogResultBaseBean logResultBaseBean = (LogResultBaseBean) new Gson().fromJson(str2, LogResultBaseBean.class);
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "onSuccess" + logResultBaseBean);
                CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onSuccess(logResultBaseBean);
            }
        });
    }

    public final void logCancel(@Nullable String str, @NotNull CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        LogResultBean logResultBean = this.mLogResult;
        Intrinsics.checkNotNull(logResultBean);
        String result = logResultBean.getResult();
        LogPrepareResponseBean logPrepareResponseBean = this.mLogPrepareResponseBean;
        Intrinsics.checkNotNull(logPrepareResponseBean);
        logCancel(new LogCancelRequestBean(result, str, logPrepareResponseBean.getResult().getUpload_id()), completionCallbackWithParam, 5);
    }

    public final void logCancel(@NotNull final LogCancelRequestBean logCancelRequestBean, @NotNull final CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam, final int i) {
        Intrinsics.checkNotNullParameter(logCancelRequestBean, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        Headers headers = new Headers();
        String str = this.baseURL + FileConstants.AUTEL_LOG_CANCEL + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.CONTENT_TYPE);
        SDKLog.i(this.TAG, this.CLASS_NAME + "[logCancel][reqUrl] " + str);
        FormParams formParams = new FormParams();
        formParams.addForm("msg_id", logCancelRequestBean.getMsg_id());
        formParams.addForm("log_id", logCancelRequestBean.getLog_id());
        formParams.addForm("upload_id", logCancelRequestBean.getUpload_id().toString());
        OkHttpManager.get().post(str, headers, formParams, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.LogNetApiUtil.logCancel.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, @NotNull Throwable th) {
                Intrinsics.checkNotNullParameter(th, "e");
                SDKLog.e(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logCancel][code]" + i2 + "[errorMsg]" + th.getMessage() + "code is " + i2 + "[retryCount]" + i);
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    LogNetApiUtil.this.logCancel(logCancelRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(@NotNull String str2) {
                Intrinsics.checkNotNullParameter(str2, "response");
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "[logCancel][data]" + str2);
                LogResultBaseBean logResultBaseBean = (LogResultBaseBean) new Gson().fromJson(str2, LogResultBaseBean.class);
                SDKLog.i(LogNetApiUtil.this.TAG, LogNetApiUtil.this.CLASS_NAME + "onSuccess" + logResultBaseBean);
                CommonCallbacks.CompletionCallbackWithParam<LogResultBaseBean> completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 == null) {
                    return;
                }
                completionCallbackWithParam2.onSuccess(logResultBaseBean);
            }
        });
    }

    public final void putLogFile(@NotNull File file, @NotNull String str, @NotNull FileTypeEnum fileTypeEnum, @Nullable FileTransmitListener<String> fileTransmitListener) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(str, "desPath");
        Intrinsics.checkNotNullParameter(fileTypeEnum, "fileType");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient okHttpClientBuild = builder.connectionPool(new ConnectionPool(10, 20L, timeUnit)).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).connectTimeout(30000L, timeUnit).retryOnConnectionFailure(true).build();
        String str2 = str + file.getName();
        Headers headers = new Headers();
        headers.put(Headers.HEAD_KEY_CONNECTION, Headers.HEAD_VALUE_CONNECTION_CLOSE);
        headers.put(Headers.HEAD_KEY_CONTENT_TYPE, "application/octet-stream");
        headers.put(FileConstants.AUTEL_ABSOLUTE_FTP_PATH, str2);
        String str3 = FileConstants.AUTEL_MAGIC_MSG;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format("FileName=%s&FileType=%s", Arrays.copyOf(new Object[]{str2, Integer.valueOf(fileTypeEnum.getValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
        headers.put(str3, str4);
        headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length()));
        queryPostProgressWithRetry(file, str, fileTypeEnum, fileTransmitListener, okHttpClientBuild, headers, 5);
    }

    public final void cancelLogUpload() {
        Call call = this.mLogCall;
        if (call == null || call == null) {
            return;
        }
        call.cancel();
    }

    @NotNull
    public final File slice(@NotNull File file, long j, long j2) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        byte[] bArr = new byte[(int) (j2 - j)];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            fileInputStream.skip(j);
            fileInputStream.read(bArr);
            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            File fileCreateTempFile = File.createTempFile(FilesKt.getNameWithoutExtension(file), FilesKt.getExtension(file));
            Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "outputFile");
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(bArr);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                return fileCreateTempFile;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
