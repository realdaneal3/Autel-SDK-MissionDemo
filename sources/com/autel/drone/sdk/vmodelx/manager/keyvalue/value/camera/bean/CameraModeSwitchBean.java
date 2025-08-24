package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraModeSwitchBean;", "", "currentMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "recordMode", "", "photoTakingMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;)V", "getCurrentMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "setCurrentMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;)V", "getPhotoTakingMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "setPhotoTakingMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;)V", "getRecordMode", "()I", "setRecordMode", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraModeSwitchBean.class */
public final class CameraModeSwitchBean {

    @NotNull
    private CameraWorkModeEnum currentMode;
    private int recordMode;

    @NotNull
    private TakePhotoModeEnum photoTakingMode;

    public CameraModeSwitchBean(@NotNull CameraWorkModeEnum cameraWorkModeEnum, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoTakingMode");
        this.currentMode = cameraWorkModeEnum;
        this.recordMode = i;
        this.photoTakingMode = takePhotoModeEnum;
    }

    public /* synthetic */ CameraModeSwitchBean(CameraWorkModeEnum cameraWorkModeEnum, int i, TakePhotoModeEnum takePhotoModeEnum, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CameraWorkModeEnum.UNKNOWN : cameraWorkModeEnum, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? TakePhotoModeEnum.UNKNOWN : takePhotoModeEnum);
    }

    public static /* synthetic */ CameraModeSwitchBean copy$default(CameraModeSwitchBean cameraModeSwitchBean, CameraWorkModeEnum cameraWorkModeEnum, int i, TakePhotoModeEnum takePhotoModeEnum, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cameraWorkModeEnum = cameraModeSwitchBean.currentMode;
        }
        if ((i2 & 2) != 0) {
            i = cameraModeSwitchBean.recordMode;
        }
        if ((i2 & 4) != 0) {
            takePhotoModeEnum = cameraModeSwitchBean.photoTakingMode;
        }
        return cameraModeSwitchBean.copy(cameraWorkModeEnum, i, takePhotoModeEnum);
    }

    public CameraModeSwitchBean() {
        this(null, 0, null, 7, null);
    }

    @NotNull
    public final CameraWorkModeEnum getCurrentMode() {
        return this.currentMode;
    }

    public final void setCurrentMode(@NotNull CameraWorkModeEnum cameraWorkModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "<set-?>");
        this.currentMode = cameraWorkModeEnum;
    }

    public final int getRecordMode() {
        return this.recordMode;
    }

    public final void setRecordMode(int i) {
        this.recordMode = i;
    }

    @NotNull
    public final TakePhotoModeEnum getPhotoTakingMode() {
        return this.photoTakingMode;
    }

    public final void setPhotoTakingMode(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "<set-?>");
        this.photoTakingMode = takePhotoModeEnum;
    }

    @NotNull
    public final CameraWorkModeEnum component1() {
        return this.currentMode;
    }

    public final int component2() {
        return this.recordMode;
    }

    @NotNull
    public final TakePhotoModeEnum component3() {
        return this.photoTakingMode;
    }

    @NotNull
    public final CameraModeSwitchBean copy(@NotNull CameraWorkModeEnum cameraWorkModeEnum, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoTakingMode");
        return new CameraModeSwitchBean(cameraWorkModeEnum, i, takePhotoModeEnum);
    }

    @NotNull
    public String toString() {
        return "CameraModeSwitchBean(currentMode=" + this.currentMode + ", recordMode=" + this.recordMode + ", photoTakingMode=" + this.photoTakingMode + ")";
    }

    public int hashCode() {
        return this.photoTakingMode.hashCode() + r0.a(this.recordMode, this.currentMode.hashCode() * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraModeSwitchBean)) {
            return false;
        }
        CameraModeSwitchBean cameraModeSwitchBean = (CameraModeSwitchBean) obj;
        return this.currentMode == cameraModeSwitchBean.currentMode && this.recordMode == cameraModeSwitchBean.recordMode && this.photoTakingMode == cameraModeSwitchBean.photoTakingMode;
    }
}
