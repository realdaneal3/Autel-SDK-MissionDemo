package com.autel.base.proguard;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/d.class */
public final /* synthetic */ class d {
    public static AutelKeyInfo a(AutelKeyInfo autelKeyInfo, boolean z, boolean z2, String str) {
        AutelKeyInfo autelKeyInfoCanSet = autelKeyInfo.canGet(z).canSet(z2);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanSet, str);
        return autelKeyInfoCanSet;
    }
}
