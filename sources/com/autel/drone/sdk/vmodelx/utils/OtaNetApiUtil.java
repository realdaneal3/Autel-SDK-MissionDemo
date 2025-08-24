package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.os.ConfigurationCompat;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.http.OkHttpManager;
import com.autel.drone.sdk.http.ResponseCallBack;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ResultBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckAppRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProResponsesBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProductRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckProsRequestBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckResponseBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.RegisterProductBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.ReportProdUpgStatusBean;
import com.google.gson.Gson;
import de.tavendo.autobahn.WebSocket;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/OtaNetApiUtil.class */
public class OtaNetApiUtil {
    private static final String TAG = "SystemUpgrade";
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";
    private static final String CLASS_NAME = "OtaNetApiUtil";
    private static final String HMAC_MD5A_LGORITHM = "HmacMD5";
    private static final int SALT_LENGTH = 6;
    private static OtaNetApiUtil mInstance;
    public static String baseURL;
    private static final Set<String> VALID_URLS;
    private Gson mGson = new Gson();
    public String appId = "200001";
    public String salt = "QAZ123CSA";
    public String timestamp = "";
    public String sKey = "vQmpysp0khYnoViF61FmKbUFB7wf6vDV";
    private int RETRY_MAX_COUNTS = 5;
    public static final /* synthetic */ boolean $assertionsDisabled = !OtaNetApiUtil.class.desiredAssertionStatus();
    private static String mHostValue = null;

    public static synchronized OtaNetApiUtil getInstance() {
        if (mInstance == null) {
            mInstance = new OtaNetApiUtil();
        }
        if (baseURL == null) {
            String language = SDKManager.Companion.get().getSContext().getResources().getConfiguration().locale.getLanguage();
            SDKLog.i("SystemUpgrade", "countryCode is " + language);
            if (TextUtils.isEmpty(language) || language.contains("cn") || language.contains("CN") || language.contains("zh")) {
                baseURL = FileConstants.OTA_PRO_CHINA_BASE_IP;
            } else {
                baseURL = FileConstants.OTA_AMERICAN_BASE_IP;
            }
            if (language.isEmpty()) {
                if (isChina(getSystemLocal())) {
                    baseURL = FileConstants.OTA_PRO_CHINA_BASE_IP;
                } else {
                    baseURL = FileConstants.OTA_AMERICAN_BASE_IP;
                }
            }
            SDKLog.i("SystemUpgrade", p0.a("baseURL is ").append(baseURL).toString());
        }
        mHostValue = System.getProperty("OTA_HOST_IP");
        SDKLog.d("SystemUpgrade", "mHostValue is $mHostValue");
        if (!TextUtils.isEmpty(mHostValue)) {
            baseURL = mHostValue;
        }
        SDKLog.d("SystemUpgrade", p0.a("baseURL is ").append(baseURL).toString());
        return mInstance;
    }

    private static boolean checkIfValidUrl(String str) {
        return VALID_URLS.contains(str);
    }

    public static boolean isBuildTypeRelease() {
        return true;
    }

    public static Locale getSystemLocal() {
        return ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
    }

    public static boolean isChina(Locale locale) {
        return locale.getCountry().equals(Locale.CHINA.getCountry()) || locale.getCountry().equals(Locale.CHINESE.getCountry());
    }

    public static String getLanguage() {
        return getSystemLocal().getLanguage();
    }

    private String joinParamString(String str, String str2, String str3) {
        String string = new StringBuffer(str).append(str2).append(str3).toString();
        SDKLog.d("SystemUpgrade", "message is " + string);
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

    static {
        HashSet hashSet = new HashSet();
        VALID_URLS = hashSet;
        hashSet.add("https://ota-management.autelrobotics.cn");
        hashSet.add("https://ota-management.autelrobotics.com");
        hashSet.add("https://ota-management.autelrobotics.cn/test");
        hashSet.add("https://ota-management.autelrobotics.com/test");
        hashSet.add("https://ota-management.autelrobotics.cn/dev");
    }

    public boolean isLanguageChinese(Locale locale) {
        return ("zh".equals(Locale.CHINA.getLanguage()) ? Locale.CHINA.getLanguage() : "zh").equalsIgnoreCase(locale.getLanguage());
    }

    public String getProductName(CheckResponseBean.Data data) {
        if (data == null || data.getProduct_pkg() == null) {
            return "";
        }
        String language = getLanguage();
        language.getClass();
        switch (language) {
            case "de":
                return data.getProduct_pkg().getName_de();
            case "en":
                return data.getProduct_pkg().getName_en();
            case "ru":
                return data.getProduct_pkg().getName_ru();
            case "uk":
                return data.getProduct_pkg().getName_uk();
            default:
                return data.getProduct_pkg().getName();
        }
    }

    public String getProductPkgDes(CheckResponseBean.Data data) {
        if (data == null || data.getProduct_pkg() == null) {
            return "";
        }
        String language = getLanguage();
        language.getClass();
        switch (language) {
            case "de":
                return data.getProduct_pkg().getDesc_de();
            case "en":
                return data.getProduct_pkg().getDesc_en();
            case "ru":
                return data.getProduct_pkg().getDesc_ru();
            case "uk":
                return data.getProduct_pkg().getDesc_uk();
            default:
                return data.getProduct_pkg().getDesc_zh();
        }
    }

    public String getProductRemind(CheckResponseBean.Data data) {
        String language = getLanguage();
        if (data == null || data.getProduct() == null) {
            return "";
        }
        language.getClass();
        switch (language) {
            case "de":
                return data.getProduct().getRemind_de();
            case "en":
                return data.getProduct().getRemind_en();
            case "ru":
                return data.getProduct().getRemind_ru();
            case "uk":
                return data.getProduct().getRemind_uk();
            default:
                return data.getProduct().getRemind_zh();
        }
    }

    public synchronized String generateQueryString() throws UnsupportedEncodingException {
        this.salt = getSalt(6);
        SDKLog.d("SystemUpgrade", p0.a("salt is ").append(this.salt).toString());
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        this.timestamp = strValueOf;
        String strGenerateSignString = generateSignString(this.appId, this.salt, strValueOf, this.sKey);
        SDKLog.d("SystemUpgrade", "sign is " + strGenerateSignString);
        String str = "?appid=" + this.appId + "&noice=" + this.salt + "&timestamp=" + this.timestamp + "&sign=" + strGenerateSignString;
        SDKLog.d("SystemUpgrade", "queryString is " + str);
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

    public void registerProduct(final RegisterProductBean registerProductBean, final CommonCallbacks.CompletionCallbackWithParam<ResultBean> completionCallbackWithParam, final int i) {
        String json = this.mGson.toJson(registerProductBean);
        Headers headers = new Headers();
        String str = baseURL + FileConstants.AUTEL_REGISTER_PRODUCT_PATH + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[registerProduct][reqUrl] " + str);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[registerProduct][registerProductString] " + json);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("SystemUpgrade", m0.a("OtaNetApiUtil[registerProduct][onFailure]", i2, "[errorMsg]").append(th.getMessage()).append("[retryCount]").append(i).toString());
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    OtaNetApiUtil.this.registerProduct(registerProductBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "OtaNetApiUtil[registerProduct][data]" + str2);
                ResultBean resultBean = (ResultBean) new Gson().fromJson(str2, ResultBean.class);
                SDKLog.i("SystemUpgrade", "OtaNetApiUtilonSuccess" + resultBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(resultBean);
                }
            }
        });
    }

    public void checkProduct(final CheckProductRequestBean checkProductRequestBean, final CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean> completionCallbackWithParam, final int i) {
        String json = this.mGson.toJson(checkProductRequestBean);
        Headers headers = new Headers();
        String str = baseURL + FileConstants.AUTEL_CHECK_PRODUCT_UPGRADE + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProduct][reqUrl] " + str);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProduct][registerProductString] " + json);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("SystemUpgrade", m0.a("OtaNetApiUtil[checkProduct][code]", i2, "[errorMsg]").append(th.getMessage()).append("code is ").append(i2).append("[retryCount]").append(i).toString());
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    OtaNetApiUtil.this.checkProduct(checkProductRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProduct][data]" + str2);
                CheckResponseBean checkResponseBean = (CheckResponseBean) new Gson().fromJson(str2, CheckResponseBean.class);
                SDKLog.i("SystemUpgrade", "OtaNetApiUtilonSuccess" + checkResponseBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(checkResponseBean);
                }
            }
        });
    }

    public void checkProducts(final CheckProsRequestBean checkProsRequestBean, final CommonCallbacks.CompletionCallbackWithParam<CheckProResponsesBean> completionCallbackWithParam, final int i) {
        String json = this.mGson.toJson(checkProsRequestBean);
        Headers headers = new Headers();
        String str = baseURL + FileConstants.AUTEL_CHECK_PRODUCTS_UPGRADE + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProducts][reqUrl] " + str);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProducts][registerProductString] " + json);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("SystemUpgrade", m0.a("OtaNetApiUtil[checkProducts][code]", i2, "[errorMsg]").append(th.getMessage()).append("code is ").append(i2).append("[retryCount]").append(i).toString());
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    OtaNetApiUtil.this.checkProducts(checkProsRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage() + "code is " + i2);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkProducts][data]" + str2);
                CheckProResponsesBean checkProResponsesBean = (CheckProResponsesBean) new Gson().fromJson(str2, CheckProResponsesBean.class);
                SDKLog.i("SystemUpgrade", "OtaNetApiUtilonSuccess" + checkProResponsesBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(checkProResponsesBean);
                }
            }
        });
    }

    public void checkApp(final CheckAppRequestBean checkAppRequestBean, final CommonCallbacks.CompletionCallbackWithParam<CheckResponseBean> completionCallbackWithParam, final int i) {
        String json = this.mGson.toJson(checkAppRequestBean);
        Headers headers = new Headers();
        String str = baseURL + FileConstants.AUTEL_CHECK_APP_UPGRADE + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkApp][reqUrl] " + str);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkApp][checkAppRequestString] " + json);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("OtaNetApiUtil[checkApp][code]", i2, "[errorMsg]").append(th.getMessage()).append("[retryCount]").append(i).toString());
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    OtaNetApiUtil.this.checkApp(checkAppRequestBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "OtaNetApiUtil[checkApp][data]" + str2);
                CheckResponseBean checkResponseBean = (CheckResponseBean) new Gson().fromJson(str2, CheckResponseBean.class);
                SDKLog.i("SystemUpgrade", "OtaNetApiUtilonSuccess" + checkResponseBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(checkResponseBean);
                }
            }
        });
    }

    public void reportProduct(final ReportProdUpgStatusBean reportProdUpgStatusBean, final CommonCallbacks.CompletionCallbackWithParam<ResultBean> completionCallbackWithParam, final int i) {
        String json = this.mGson.toJson(reportProdUpgStatusBean);
        Headers headers = new Headers();
        String str = baseURL + FileConstants.AUTEL_REPORT_PROD_UPG_STATUS + generateQueryString();
        headers.put("'Content-Type", OkHttpManager.JSON_TYPE);
        SDKLog.i("SystemUpgrade", "OtaNetApiUtil[registerProduct][reqUrl] " + str);
        OkHttpManager.get().post(str, headers, OkHttpManager.JSON_TYPE, json, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.5
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v5 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("OtaNetApiUtil[reportProduct][code]", i2, "[errorMsg]").append(th.getMessage()).append("[retryCount]").append(i).toString());
                ?? r0 = i;
                if (r0 > 0) {
                    try {
                        r0 = 500;
                        SystemClock.sleep(500L);
                    } catch (Exception unused) {
                        r0.printStackTrace();
                    }
                    OtaNetApiUtil.this.reportProduct(reportProdUpgStatusBean, completionCallbackWithParam, i - 1);
                    return;
                }
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(AutelStatusCode.Companion.find(i2), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "OtaNetApiUtil[registerProduct][data]" + str2);
                ResultBean resultBean = (ResultBean) new Gson().fromJson(str2, ResultBean.class);
                SDKLog.i("SystemUpgrade", "OtaNetApiUtilonSuccess" + resultBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(resultBean);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getIMEIDeviceId(android.content.Context r5) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = r0
            r4 = r1
            r1 = 29
            if (r0 < r1) goto L18
        La:
            r0 = r5
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "android_id"
            java.lang.String r0 = android.provider.Settings.Secure.getString(r0, r1)
            r4 = r0
            goto L65
        L18:
            r0 = r4
            r1 = r5
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            r6 = r1
            r1 = 23
            if (r0 < r1) goto L36
            r0 = r5
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            int r0 = r0.checkSelfPermission(r1)
            if (r0 == 0) goto L36
            java.lang.String r0 = ""
            return r0
        L36:
            boolean r0 = com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.$assertionsDisabled
            if (r0 != 0) goto L4b
            r0 = r6
            if (r0 == 0) goto L43
            goto L4b
        L43:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r1 = r0
            r1.<init>()
            throw r0
        L4b:
            r0 = r6
            java.lang.String r0 = r0.getDeviceId()
            if (r0 == 0) goto La
            r0 = r4
            r1 = 26
            if (r0 < r1) goto L60
            r0 = r6
            java.lang.String r0 = r0.getImei()
            r4 = r0
            goto L65
        L60:
            r0 = r6
            java.lang.String r0 = r0.getDeviceId()
            r4 = r0
        L65:
            r0 = r4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = r1
            r2.<init>()
            java.lang.String r2 = "OtaNetApiUtil[getIMEIDeviceId][deviceId]"
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = r4
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SystemUpgrade"
            r3 = r1; r1 = r2; r2 = r3; 
            com.autel.drone.sdk.log.SDKLog.i(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.utils.OtaNetApiUtil.getIMEIDeviceId(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    public String packageName(Context context) {
        ?? packageManager = context.getPackageManager();
        String str = null;
        try {
            packageManager = packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            str = packageManager;
        } catch (PackageManager.NameNotFoundException unused) {
            packageManager.printStackTrace();
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    public int packageCode(Context context) {
        ?? packageManager = context.getPackageManager();
        int i = 0;
        try {
            packageManager = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
            i = packageManager;
        } catch (PackageManager.NameNotFoundException unused) {
            packageManager.printStackTrace();
        }
        return i;
    }

    public boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (!$assertionsDisabled && connectivityManager == null) {
            throw new AssertionError();
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable();
        }
        return false;
    }
}
