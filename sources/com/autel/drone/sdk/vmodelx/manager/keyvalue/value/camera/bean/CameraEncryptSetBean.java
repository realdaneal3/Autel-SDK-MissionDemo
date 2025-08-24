package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraEncryptEnum;
import io.netty.handler.ssl.SslContext;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptSetBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;", SslContext.ALIAS, "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;", "setMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraEncryptEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptSetBean.class */
public final class CameraEncryptSetBean {

    @NotNull
    private CameraEncryptEnum mode;

    @NotNull
    private String key;

    public CameraEncryptSetBean(@NotNull CameraEncryptEnum cameraEncryptEnum, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cameraEncryptEnum, "mode");
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        this.mode = cameraEncryptEnum;
        this.key = str;
    }

    public /* synthetic */ CameraEncryptSetBean(CameraEncryptEnum cameraEncryptEnum, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CameraEncryptEnum.CLOSE : cameraEncryptEnum, (i & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ CameraEncryptSetBean copy$default(CameraEncryptSetBean cameraEncryptSetBean, CameraEncryptEnum cameraEncryptEnum, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            cameraEncryptEnum = cameraEncryptSetBean.mode;
        }
        if ((i & 2) != 0) {
            str = cameraEncryptSetBean.key;
        }
        return cameraEncryptSetBean.copy(cameraEncryptEnum, str);
    }

    public CameraEncryptSetBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final CameraEncryptEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull CameraEncryptEnum cameraEncryptEnum) {
        Intrinsics.checkNotNullParameter(cameraEncryptEnum, "<set-?>");
        this.mode = cameraEncryptEnum;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final void setKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    @NotNull
    public final CameraEncryptEnum component1() {
        return this.mode;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final CameraEncryptSetBean copy(@NotNull CameraEncryptEnum cameraEncryptEnum, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cameraEncryptEnum, "mode");
        Intrinsics.checkNotNullParameter(str, SslContext.ALIAS);
        return new CameraEncryptSetBean(cameraEncryptEnum, str);
    }

    @NotNull
    public String toString() {
        return "CameraEncryptSetBean(mode=" + this.mode + ", key=" + this.key + ")";
    }

    public int hashCode() {
        return this.key.hashCode() + (this.mode.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraEncryptSetBean)) {
            return false;
        }
        CameraEncryptSetBean cameraEncryptSetBean = (CameraEncryptSetBean) obj;
        return this.mode == cameraEncryptSetBean.mode && Intrinsics.areEqual(this.key, cameraEncryptSetBean.key);
    }
}
