package com.autel.base.proguard;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n0.class */
public final /* synthetic */ class n0 {
    public static Object a(String str, String str2, String str3, Class cls) {
        Intrinsics.checkNotNullParameter(str, str2);
        return new Gson().fromJson(str3, cls);
    }
}
