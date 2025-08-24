package com.autel.base.proguard;

import android.text.TextUtils;
import com.autel.drone.sdk.log.SDKLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/q.class */
public final class q {
    public FileOutputStream a;
    public FileOutputStream b;
    public FileOutputStream c;
    public String d = null;
    public String e = null;
    public boolean f = true;
    public long g = 0;
    public long h = 0;
    public long i = 0;

    public final boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return true;
        }
        try {
            SDKLog.d("APLAYER", "openPreRecordCacheFile !!!");
            this.c = new FileOutputStream(file, true);
            return true;
        } catch (IOException e) {
            SDKLog.e("APLAYER_ERROR", p0.a("create pre record file exception happened!!! error:").append(e.getMessage()).toString());
            return false;
        }
    }
}
