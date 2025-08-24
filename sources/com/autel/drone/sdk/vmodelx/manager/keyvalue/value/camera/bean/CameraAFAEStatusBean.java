package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraAfAeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;", "", "aeStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraAfAeEnum;", "afStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraAfAeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraAfAeEnum;)V", "getAeStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraAfAeEnum;", "setAeStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraAfAeEnum;)V", "getAfStatus", "setAfStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean.class */
public final class CameraAFAEStatusBean {

    @NotNull
    private CameraAfAeEnum aeStatus;

    @NotNull
    private CameraAfAeEnum afStatus;

    public CameraAFAEStatusBean(@NotNull CameraAfAeEnum cameraAfAeEnum, @NotNull CameraAfAeEnum cameraAfAeEnum2) {
        Intrinsics.checkNotNullParameter(cameraAfAeEnum, "aeStatus");
        Intrinsics.checkNotNullParameter(cameraAfAeEnum2, "afStatus");
        this.aeStatus = cameraAfAeEnum;
        this.afStatus = cameraAfAeEnum2;
    }

    public /* synthetic */ CameraAFAEStatusBean(CameraAfAeEnum cameraAfAeEnum, CameraAfAeEnum cameraAfAeEnum2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CameraAfAeEnum.UNKNOWN : cameraAfAeEnum, (i & 2) != 0 ? CameraAfAeEnum.UNKNOWN : cameraAfAeEnum2);
    }

    public static /* synthetic */ CameraAFAEStatusBean copy$default(CameraAFAEStatusBean cameraAFAEStatusBean, CameraAfAeEnum cameraAfAeEnum, CameraAfAeEnum cameraAfAeEnum2, int i, Object obj) {
        if ((i & 1) != 0) {
            cameraAfAeEnum = cameraAFAEStatusBean.aeStatus;
        }
        if ((i & 2) != 0) {
            cameraAfAeEnum2 = cameraAFAEStatusBean.afStatus;
        }
        return cameraAFAEStatusBean.copy(cameraAfAeEnum, cameraAfAeEnum2);
    }

    public CameraAFAEStatusBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final CameraAfAeEnum getAeStatus() {
        return this.aeStatus;
    }

    public final void setAeStatus(@NotNull CameraAfAeEnum cameraAfAeEnum) {
        Intrinsics.checkNotNullParameter(cameraAfAeEnum, "<set-?>");
        this.aeStatus = cameraAfAeEnum;
    }

    @NotNull
    public final CameraAfAeEnum getAfStatus() {
        return this.afStatus;
    }

    public final void setAfStatus(@NotNull CameraAfAeEnum cameraAfAeEnum) {
        Intrinsics.checkNotNullParameter(cameraAfAeEnum, "<set-?>");
        this.afStatus = cameraAfAeEnum;
    }

    @NotNull
    public final CameraAfAeEnum component1() {
        return this.aeStatus;
    }

    @NotNull
    public final CameraAfAeEnum component2() {
        return this.afStatus;
    }

    @NotNull
    public final CameraAFAEStatusBean copy(@NotNull CameraAfAeEnum cameraAfAeEnum, @NotNull CameraAfAeEnum cameraAfAeEnum2) {
        Intrinsics.checkNotNullParameter(cameraAfAeEnum, "aeStatus");
        Intrinsics.checkNotNullParameter(cameraAfAeEnum2, "afStatus");
        return new CameraAFAEStatusBean(cameraAfAeEnum, cameraAfAeEnum2);
    }

    @NotNull
    public String toString() {
        return "CameraAFAEStatusBean(aeStatus=" + this.aeStatus + ", afStatus=" + this.afStatus + ")";
    }

    public int hashCode() {
        return this.afStatus.hashCode() + (this.aeStatus.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraAFAEStatusBean)) {
            return false;
        }
        CameraAFAEStatusBean cameraAFAEStatusBean = (CameraAFAEStatusBean) obj;
        return this.aeStatus == cameraAFAEStatusBean.aeStatus && this.afStatus == cameraAFAEStatusBean.afStatus;
    }
}
