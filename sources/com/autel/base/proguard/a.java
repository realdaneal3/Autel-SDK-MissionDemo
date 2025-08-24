package com.autel.base.proguard;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/a.class */
public final /* synthetic */ class a {
    public static AutelKeyInfo a(AutelKeyInfo autelKeyInfo, boolean z, boolean z2, String str) {
        AutelKeyInfo autelKeyInfoCanGet = autelKeyInfo.canSet(z).canGet(z2);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanGet, str);
        return autelKeyInfoCanGet;
    }
}
