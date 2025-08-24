package com.autel.drone.sdk.vmodelx.rtk.qianxun;

import android.util.Log;
import com.autel.drone.sdk.http.FormParams;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.http.OkHttpManager;
import com.autel.drone.sdk.http.ResponseCallBack;
import de.tavendo.autobahn.WebSocket;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/QianXunDSKSetting.class */
public class QianXunDSKSetting {
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String, java.lang.Throwable] */
    public static void setQianXunDSK(String str, String str2) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        String str3 = "/rest/nosr.dsk.setSatelliteSignals/dsk/" + str;
        HashMap map = new HashMap();
        map.put("dsk", str);
        map.put("satelliteSignalsValue", "4");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        ?? r0 = "http://openapi.qxwz.com" + str3 + "?_sign=" + doHmacSHA2(str3, map, str2, strValueOf);
        try {
            doHttpPost(r0, map, strValueOf);
        } catch (Exception unused) {
            r0.printStackTrace();
        }
    }

    public static void doHttpPost(String str, Map<String, String> map, String str2) {
        Headers headers = new Headers();
        headers.put("wz-acs-timestamp", str2);
        FormParams formParams = new FormParams();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                formParams.addForm(entry.getKey(), entry.getValue());
            }
        }
        OkHttpManager.get().post(str, headers, formParams, new ResponseCallBack<Integer>() { // from class: com.autel.drone.sdk.vmodelx.rtk.qianxun.QianXunDSKSetting.1
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(Integer num) {
                if (num.intValue() == 0) {
                    Log.i("QSDSK", "setting qianxun dsk success : " + num);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                Log.i("QSDSK", "set qian xun dsk error : ", th);
            }
        });
    }

    public static String encodeHexStr(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i;
            int i3 = i2 * 2;
            cArr[i3] = charArray[(bArr[i2] & 240) >> 4];
            cArr[i3 + 1] = charArray[bArr[i] & 15];
        }
        return new String(cArr);
    }

    public static <T> String doHmacSHA2(String str, Map<String, T> map, String str2, String str3) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        ArrayList arrayList = new ArrayList(map.entrySet());
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "HmacSHA256");
        Charset charsetForName = Charset.forName(WebSocket.UTF8_ENCODING);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            if (str != null && str.length() > 0) {
                mac.update(str.getBytes(charsetForName));
            }
            Collections.sort(arrayList, new MapEntryComparator());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                byte[] bytes = ((String) entry.getKey()).getBytes(charsetForName);
                Object value = entry.getValue();
                if (value instanceof Collection) {
                    for (Object obj : (Collection) value) {
                        mac.update(bytes);
                        if (obj != null) {
                            mac.update(obj.toString().getBytes(charsetForName));
                        }
                    }
                } else {
                    mac.update(bytes);
                    if (value != null) {
                        mac.update(value.toString().getBytes(charsetForName));
                    }
                }
            }
            if (str3 != null && str3.length() > 0) {
                mac.update(str3.getBytes(charsetForName));
            }
            return encodeHexStr(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalStateException(e.getMessage(), e);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        }
    }
}
