package com.autel.drone.sdk.http;

import android.os.Build;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/http/httpUtil;", "", "()V", "getHttpUserAgent", "", "getOsSystemModel", "getOsSystemVersion", "getVersion", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/httpUtil.class */
public final class httpUtil {

    @NotNull
    public static final httpUtil INSTANCE = new httpUtil();

    private httpUtil() {
    }

    @NotNull
    public final String getHttpUserAgent() {
        return "AutelSky/" + getVersion() + " (" + getOsSystemModel() + "; Android " + getOsSystemVersion() + "; Scale/2.00)";
    }

    @Nullable
    public final String getOsSystemVersion() {
        return Build.VERSION.RELEASE;
    }

    @Nullable
    public final String getOsSystemModel() {
        return Build.MODEL;
    }

    @Nullable
    public final String getVersion() {
        return "";
    }
}
