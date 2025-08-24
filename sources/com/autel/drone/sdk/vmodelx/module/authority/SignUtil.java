package com.autel.drone.sdk.vmodelx.module.authority;

import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.util.jni.Utils;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/SignUtil.class */
public class SignUtil {
    public static final String pKey = "b7022c97a7d8c9fc47b2c14b8b375a9e";

    public static String getSign(Map<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() != null && !entry.getValue().equals("")) {
                arrayList.add(entry.getKey() + "=" + entry.getValue() + FileConstants.JOINT_MARK);
            }
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return change(strArr);
    }

    private static String change(String[] strArr) {
        return Utils.stringFromSign(strArr);
    }
}
