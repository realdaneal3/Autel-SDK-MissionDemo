package com.autel.drone.sdk.vmodelx.utils;

import android.util.Base64;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.http.OkHttpManager;
import com.autel.drone.sdk.http.ProgressCallBack;
import com.autel.drone.sdk.http.ResponseCallBack;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTypeEnum;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.FinishNotifyReqBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.GenPreSignedUploadUrlReqBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.GenPreSignedUploadUrlResBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.UploadReqBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.UploadResBean;
import com.google.gson.Gson;
import de.tavendo.autobahn.WebSocket;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/InnerUploadApiUtil.class */
public class InnerUploadApiUtil {
    public static final String TAG = "InnerUploadApiUtil";
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";
    private static final String CLASS_NAME = "InnerUploadApiUtil";
    private static final String HMAC_MD5A_LGORITHM = "HmacMD5";
    private static final int SALT_LENGTH = 6;
    private static InnerUploadApiUtil mInstance;
    private Gson mGson = new Gson();
    public String appId = "200001";
    public String salt = "QAZ123CSA";
    public String timestamp = "";
    public String sKey = "vQmpysp0khYnoViF61FmKbUFB7wf6vDV";
    public String preSignedUploadUrl;
    public int id;

    public static synchronized InnerUploadApiUtil getInstance() {
        if (mInstance == null) {
            mInstance = new InnerUploadApiUtil();
        }
        return mInstance;
    }

    private String joinParamString(String str, String str2, String str3) {
        String string = new StringBuffer(str).append(str2).append(str3).toString();
        SDKLog.d("InnerUploadApiUtil", "message is " + string);
        return string;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String, java.lang.Throwable] */
    private String generateSignString(String str, String str2) {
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

    private String hMacWithJava(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), HMAC_MD5A_LGORITHM);
        Mac mac = Mac.getInstance(HMAC_MD5A_LGORITHM);
        mac.init(secretKeySpec);
        return Base64.encodeToString(mac.doFinal(str.getBytes()), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    private String getSalt(int i) throws UnsupportedEncodingException {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890".toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(charArray[new Random().nextInt(charArray.length)]);
        }
        ?? Encode = sb;
        String string = Encode.toString();
        try {
            Encode = URLEncoder.encode(Encode.toString(), WebSocket.UTF8_ENCODING);
            string = Encode;
        } catch (UnsupportedEncodingException unused) {
            Encode.printStackTrace();
        }
        return string;
    }

    public String generateQueryString() throws UnsupportedEncodingException {
        this.salt = getSalt(6);
        SDKLog.d("InnerUploadApiUtil", p0.a("salt is ").append(this.salt).toString());
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        this.timestamp = strValueOf;
        String strGenerateSignString = generateSignString(this.appId, this.salt, strValueOf, this.sKey);
        SDKLog.d("InnerUploadApiUtil", "sign is " + strGenerateSignString);
        String str = "?appid=" + this.appId + "&noice=" + this.salt + "&timestamp=" + this.timestamp + "&sign=" + strGenerateSignString;
        SDKLog.d("InnerUploadApiUtil", "queryString is " + str);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    public String generateSignString(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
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

    public void genPreSignedUploadUrl(GenPreSignedUploadUrlReqBean genPreSignedUploadUrlReqBean, final CommonCallbacks.CompletionCallbackWithParam<GenPreSignedUploadUrlResBean> completionCallbackWithParam) {
        String json = this.mGson.toJson(genPreSignedUploadUrlReqBean);
        Headers headers = new Headers();
        String str = FileConstants.UPLOAD_DEV_CHINA_BASE_IP + FileConstants.AUTEL_GEN_PRE_SIGNED_UPLOAD_URL + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[genPreSignedUploadUrl][reqUrl] " + str);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.InnerUploadApiUtil.1
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("InnerUploadApiUtil[genPreSignedUploadUrl][code]", i, "[errorMsg]").append(th.getMessage()).append(Thread.currentThread()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[genPreSignedUploadUrl][data]" + str2);
                GenPreSignedUploadUrlResBean genPreSignedUploadUrlResBean = (GenPreSignedUploadUrlResBean) new Gson().fromJson(str2, GenPreSignedUploadUrlResBean.class);
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtilonSuccess" + genPreSignedUploadUrlResBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(genPreSignedUploadUrlResBean);
                }
            }
        });
    }

    public void updateStatus(UploadReqBean uploadReqBean, final CommonCallbacks.CompletionCallbackWithParam<UploadResBean> completionCallbackWithParam) {
        String json = this.mGson.toJson(uploadReqBean);
        Headers headers = new Headers();
        String str = FileConstants.UPLOAD_DEV_CHINA_BASE_IP + FileConstants.AUTEL_UPDATE_STATUS + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[updateStatus][reqUrl] " + str);
        SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[updateStatus][uploadBean] " + json.toString());
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.InnerUploadApiUtil.2
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("InnerUploadApiUtil[updateStatus][code]", i, "[errorMsg]").append(th.getMessage()).append(Thread.currentThread()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[updateStatus][data]" + str2);
                UploadResBean uploadResBean = (UploadResBean) new Gson().fromJson(str2, UploadResBean.class);
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtilonSuccess" + uploadResBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(uploadResBean);
                }
            }
        });
    }

    public void finishSuccessNotify(FinishNotifyReqBean finishNotifyReqBean, final CommonCallbacks.CompletionCallbackWithParam<UploadResBean> completionCallbackWithParam) {
        String json = this.mGson.toJson(finishNotifyReqBean);
        Headers headers = new Headers();
        String str = FileConstants.UPLOAD_DEV_CHINA_BASE_IP + FileConstants.AUTEL_FINISH_NOTIFY + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[refreshPreSignedUploadUrl][reqUrl] " + str);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.InnerUploadApiUtil.3
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("InnerUploadApiUtil[refreshPreSignedUploadUrl][code]", i, "[errorMsg]").append(th.getMessage()).append(Thread.currentThread()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[refreshPreSignedUploadUrl][data]" + str2);
                UploadResBean uploadResBean = (UploadResBean) new Gson().fromJson(str2, UploadResBean.class);
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtilonSuccess" + uploadResBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(uploadResBean);
                }
            }
        });
    }

    public void refreshPreSignedUploadUrl(FinishNotifyReqBean finishNotifyReqBean, final CommonCallbacks.CompletionCallbackWithParam<GenPreSignedUploadUrlResBean> completionCallbackWithParam) {
        String json = this.mGson.toJson(finishNotifyReqBean);
        Headers headers = new Headers();
        String str = FileConstants.UPLOAD_DEV_CHINA_BASE_IP + FileConstants.AUTEL_REFRESH_PRESIGNED_UPLOADURL + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[refreshPreSignedUploadUrl][reqUrl] " + str);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.InnerUploadApiUtil.4
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("InnerUploadApiUtil[refreshPreSignedUploadUrl][code]", i, "[errorMsg]").append(th.getMessage()).append(Thread.currentThread()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtil[refreshPreSignedUploadUrl][data]" + str2);
                GenPreSignedUploadUrlResBean genPreSignedUploadUrlResBean = (GenPreSignedUploadUrlResBean) new Gson().fromJson(str2, GenPreSignedUploadUrlResBean.class);
                SDKLog.i("InnerUploadApiUtil", "InnerUploadApiUtilonSuccess" + genPreSignedUploadUrlResBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(genPreSignedUploadUrlResBean);
                }
            }
        });
    }

    public void uploadFile(File file, String str, final FileTypeEnum fileTypeEnum, final FileTransmissionListener<String> fileTransmissionListener) {
        Headers headers = new Headers();
        headers.put(Headers.HEAD_KEY_CONNECTION, Headers.HEAD_VALUE_CONNECTION_CLOSE);
        headers.put(Headers.HEAD_KEY_CONTENT_TYPE, "application/x-zip-compressed");
        headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length()));
        OkHttpManager.getForOtaTimeOut().put(str, headers, FileConstants.MULTI_PART_FORM_DATA, file, new ProgressCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.InnerUploadApiUtil.5
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("InnerUploadApiUtil", p0.a("InnerUploadApiUtil[uploadFile][onFailure][FileType]").append(fileTypeEnum).append("[code]").append(i).toString(), th);
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(AutelStatusCode.FILE_UPLOAD_FAILED);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("InnerUploadApiUtil", p0.a("InnerUploadApiUtil[uploadFile][onSuccess][FileType]").append(fileTypeEnum).append("[data]").append(str2).toString());
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(str2);
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public String getPreSignedUploadUrl() {
        return this.preSignedUploadUrl;
    }

    public void setPreSignedUploadUrl(String str) {
        this.preSignedUploadUrl = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }
}
