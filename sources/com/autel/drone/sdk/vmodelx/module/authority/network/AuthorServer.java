package com.autel.drone.sdk.vmodelx.module.authority.network;

import com.autel.base.proguard.p0;
import com.autel.drone.sdk.libbase.callback.CallbackWithOneParam;
import com.autel.drone.sdk.libbase.error.AutelError;
import com.autel.drone.sdk.libbase.error.AutelErrorCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.module.authority.SignUtil;
import com.autel.drone.sdk.vmodelx.module.authority.bean.AuthorResult;
import com.autel.drone.sdk.vmodelx.module.authority.bean.AuthorityState;
import com.autel.drone.sdk.vmodelx.module.authority.bean.ValidateBean;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/network/AuthorServer.class */
public class AuthorServer {
    private static final String TAG = "AuthorServer";
    private static final String authorServerUrlOld = "https://app.autelrobotics.com/sdk/";
    private static final String authorServerUrlInternational = "https://developer.autelrobotics.com/api/develop/app/developerAuthAppKey";
    private static final String authorServerUrlChina = "https://developer.autelrobotics.cn/api/develop/app/developerAuthAppKey";
    private Request validateRequestOld;
    private Request validateRequestInternational;
    private Request validateRequestChina;
    private Call fetAuthorStateCallOld;
    private Call fetAuthorStateCallChina;
    private Call fetAuthorStateCallInternational;
    public Gson authorGson = new Gson();
    private OkHttpClient okHttpClient = new OkHttpClient.Builder().sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getX509TrustManager()).hostnameVerifier(SSLSocketClient.getHostnameVerifier()).build();

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/network/AuthorServer$AuthorServerBuild.class */
    public static class AuthorServerBuild {
        private String appId;
        private String appKey;
        private String appName;
        private String appVer;

        public AuthorServerBuild setAppId(String str) {
            this.appId = str;
            return this;
        }

        public AuthorServerBuild setAppKey(String str) {
            this.appKey = str;
            return this;
        }

        public AuthorServerBuild setAppName(String str) {
            this.appName = str;
            return this;
        }

        public AuthorServerBuild setAppVer(String str) {
            this.appVer = str;
            return this;
        }

        public AuthorServer build() {
            HashMap map = new HashMap();
            map.put("appId", this.appId);
            map.put("appKey", this.appKey);
            map.put("appVer", this.appVer);
            Request requestBuild = new Request.Builder().url(AuthorServer.authorServerUrlOld).post(new FormBody.Builder().add("a", "validateAppkey").add("appId", this.appId).add("appKey", this.appKey).add("appVer", this.appVer).add("_sign", SignUtil.getSign(map)).build()).build();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("packageName", this.appId);
            jsonObject.addProperty("appKey", this.appKey);
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jsonObject.toString());
            Request requestBuild2 = new Request.Builder().url(AuthorServer.authorServerUrlInternational).post(requestBodyCreate).build();
            Request requestBuild3 = new Request.Builder().url(AuthorServer.authorServerUrlChina).post(requestBodyCreate).build();
            SDKLog.i(AuthorServer.TAG, p0.a("getAuthorStateNew -> packageName=").append(this.appId).append(" appKey=").append(this.appKey).toString());
            return new AuthorServer(requestBuild, requestBuild2, requestBuild3);
        }
    }

    public AuthorServer(Request request, Request request2, Request request3) {
        this.validateRequestOld = request;
        this.validateRequestInternational = request2;
        this.validateRequestChina = request3;
    }

    private void getAuthorState(Call call, Request request, final CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        if (call != null) {
            call.cancel();
        }
        this.okHttpClient.newCall(request).enqueue(new Callback() { // from class: com.autel.drone.sdk.vmodelx.module.authority.network.AuthorServer.1
            public void onFailure(@NotNull Call call2, @NotNull IOException iOException) {
                SDKLog.i(AuthorServer.TAG, "getAuthorStateNew -> onFailure: " + iOException);
                CallbackWithOneParam callbackWithOneParam2 = callbackWithOneParam;
                if (callbackWithOneParam2 != null) {
                    callbackWithOneParam2.onFailure(new AutelError(AutelErrorCode.COMMAND_FAILED, iOException.getMessage()));
                }
            }

            public void onResponse(@NotNull Call call2, @NotNull Response response) {
                if (response.code() != 200) {
                    SDKLog.i(AuthorServer.TAG, p0.a("getAuthorState -> onResponse: code=").append(response.code()).toString());
                    return;
                }
                try {
                    String strString = response.body().string();
                    SDKLog.i(AuthorServer.TAG, "getAuthorStateNew -> onResponse: response bodyStr= " + strString);
                    AuthorResult authorResult = (AuthorResult) AuthorServer.this.authorGson.fromJson(strString, AuthorResult.class);
                    SDKLog.i(AuthorServer.TAG, "getAuthorStateNew -> onResponse: result.code= " + authorResult.code);
                    if (authorResult.code != 200) {
                        CallbackWithOneParam callbackWithOneParam2 = callbackWithOneParam;
                        if (callbackWithOneParam2 != null) {
                            callbackWithOneParam2.onFailure(new AutelError(AutelErrorCode.COMMAND_FAILED, strString));
                            return;
                        }
                        return;
                    }
                    SDKLog.i(AuthorServer.TAG, "getAuthorStateNew -> onResponse: callback= " + callbackWithOneParam);
                    SDKLog.i(AuthorServer.TAG, "getAuthorStateNew -> onResponse: result.data= " + authorResult.data);
                    CallbackWithOneParam callbackWithOneParam3 = callbackWithOneParam;
                    if (callbackWithOneParam3 != null) {
                        callbackWithOneParam3.onSuccess(authorResult.data ? AuthorityState.NORMAL : AuthorityState.DISABLE);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    SDKLog.i(AuthorServer.TAG, "getAuthorState -> onResponse: " + e);
                }
            }
        });
    }

    private void postCall(CallbackWithOneParam<AuthorityState> callbackWithOneParam, ValidateBean validateBean) {
        if (callbackWithOneParam == null) {
            return;
        }
        if (validateBean.code == 1) {
            callbackWithOneParam.onSuccess(AuthorityState.find(validateBean.data.capabilities));
        } else {
            callbackWithOneParam.onFailure(new AutelError(AutelErrorCode.COMMAND_FAILED, validateBean.code + validateBean.data.msg));
        }
    }

    public void getAuthorStateOld(CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        Call call = this.fetAuthorStateCallOld;
        if (call != null) {
            call.cancel();
        }
        Call call2 = this.fetAuthorStateCallChina;
        if (call2 != null) {
            call2.cancel();
        }
        Call call3 = this.fetAuthorStateCallInternational;
        if (call3 != null) {
            call3.cancel();
        }
        this.fetAuthorStateCallOld = this.okHttpClient.newCall(this.validateRequestOld);
        this.fetAuthorStateCallChina = this.okHttpClient.newCall(this.validateRequestChina);
        this.fetAuthorStateCallInternational = this.okHttpClient.newCall(this.validateRequestInternational);
        try {
            Call call4 = this.fetAuthorStateCallOld;
            if (call4 != null) {
                Response responseExecute = call4.execute();
                if (responseExecute.code() == 200) {
                    postCall(callbackWithOneParam, (ValidateBean) this.authorGson.fromJson(responseExecute.body().string(), ValidateBean.class));
                } else if (callbackWithOneParam != null) {
                    callbackWithOneParam.onFailure(new AutelError(AutelErrorCode.COMMAND_FAILED, "http server request bad for code : " + responseExecute.code()));
                }
            }
        } catch (IOException e) {
            if (callbackWithOneParam != null) {
                callbackWithOneParam.onFailure(new AutelError(AutelErrorCode.COMMAND_FAILED, e.getMessage()));
            }
        }
    }

    public void getAuthorStateChina(CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        getAuthorState(this.fetAuthorStateCallChina, this.validateRequestChina, callbackWithOneParam);
    }

    public void getAuthorStateCallInternational(CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        getAuthorState(this.fetAuthorStateCallInternational, this.validateRequestInternational, callbackWithOneParam);
    }

    public void cancelFetchAuthorState() {
        Call call = this.fetAuthorStateCallOld;
        if (call != null) {
            call.cancel();
        }
        Call call2 = this.fetAuthorStateCallInternational;
        if (call2 != null) {
            call2.cancel();
        }
        Call call3 = this.fetAuthorStateCallChina;
        if (call3 != null) {
            call3.cancel();
        }
    }
}
