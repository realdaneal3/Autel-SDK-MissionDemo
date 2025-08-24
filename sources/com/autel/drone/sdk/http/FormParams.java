package com.autel.drone.sdk.http;

import android.text.TextUtils;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import de.tavendo.autobahn.WebSocket;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/FormParams.class */
public class FormParams {
    private static String ENCODING = "UTF-8";
    private ConcurrentHashMap<String, String> ParamsMap = new ConcurrentHashMap<>();

    private String format(FormParams formParams, String str) throws UnsupportedEncodingException {
        if (formParams == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (formParams.Forms() != null) {
            for (String str2 : formParams.Forms().keySet()) {
                String strEncodeFormFields = encodeFormFields(str2, str);
                String strEncodeFormFields2 = encodeFormFields(formParams.Form(str2), str);
                if (sb.length() > 0) {
                    sb.append(FileConstants.JOINT_MARK);
                }
                sb.append(strEncodeFormFields);
                if (strEncodeFormFields2 != null) {
                    sb.append("=");
                    sb.append(strEncodeFormFields2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    private String encodeFormFields(String str, String str2) throws UnsupportedEncodingException {
        String str3;
        if (str == null) {
            str3 = null;
        } else {
            String str4 = str2;
            ?? Encode = str4;
            if (str4 == null) {
                String str5 = WebSocket.UTF8_ENCODING;
                str2 = WebSocket.UTF8_ENCODING;
                Encode = str5;
            }
            try {
                Encode = URLEncoder.encode(str, str2);
                str3 = Encode;
            } catch (UnsupportedEncodingException unused) {
                Encode.printStackTrace();
                return str;
            }
        }
        return str3;
    }

    public void addForm(String str, String str2) {
        if (this.ParamsMap == null) {
            this.ParamsMap = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.ParamsMap.put(str, str2);
    }

    public Map<String, String> Forms() {
        return this.ParamsMap;
    }

    public String Form(String str) {
        return this.ParamsMap.get(str);
    }

    public String getParamString() {
        return format(this, ENCODING);
    }
}
