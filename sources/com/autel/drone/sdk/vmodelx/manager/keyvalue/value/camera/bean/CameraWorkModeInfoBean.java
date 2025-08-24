package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraWorkModeInfoBean;", "", "workMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "photoMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "videoMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;)V", "getPhotoMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "setPhotoMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;)V", "getVideoMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "setVideoMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;)V", "getWorkMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "setWorkMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraWorkModeInfoBean.class */
public final class CameraWorkModeInfoBean {

    @NotNull
    private CameraWorkModeEnum workMode;

    @NotNull
    private TakePhotoModeEnum photoMode;

    @NotNull
    private RecordModeEnum videoMode;

    public CameraWorkModeInfoBean(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull RecordModeEnum recordModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "workMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "videoMode");
        this.workMode = cameraWorkModeEnum;
        this.photoMode = takePhotoModeEnum;
        this.videoMode = recordModeEnum;
    }

    public /* synthetic */ CameraWorkModeInfoBean(CameraWorkModeEnum cameraWorkModeEnum, TakePhotoModeEnum takePhotoModeEnum, RecordModeEnum recordModeEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CameraWorkModeEnum.UNKNOWN : cameraWorkModeEnum, (i & 2) != 0 ? TakePhotoModeEnum.UNKNOWN : takePhotoModeEnum, (i & 4) != 0 ? RecordModeEnum.UNKNOWN : recordModeEnum);
    }

    public static /* synthetic */ CameraWorkModeInfoBean copy$default(CameraWorkModeInfoBean cameraWorkModeInfoBean, CameraWorkModeEnum cameraWorkModeEnum, TakePhotoModeEnum takePhotoModeEnum, RecordModeEnum recordModeEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            cameraWorkModeEnum = cameraWorkModeInfoBean.workMode;
        }
        if ((i & 2) != 0) {
            takePhotoModeEnum = cameraWorkModeInfoBean.photoMode;
        }
        if ((i & 4) != 0) {
            recordModeEnum = cameraWorkModeInfoBean.videoMode;
        }
        return cameraWorkModeInfoBean.copy(cameraWorkModeEnum, takePhotoModeEnum, recordModeEnum);
    }

    public CameraWorkModeInfoBean() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final CameraWorkModeEnum getWorkMode() {
        return this.workMode;
    }

    public final void setWorkMode(@NotNull CameraWorkModeEnum cameraWorkModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "<set-?>");
        this.workMode = cameraWorkModeEnum;
    }

    @NotNull
    public final TakePhotoModeEnum getPhotoMode() {
        return this.photoMode;
    }

    public final void setPhotoMode(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "<set-?>");
        this.photoMode = takePhotoModeEnum;
    }

    @NotNull
    public final RecordModeEnum getVideoMode() {
        return this.videoMode;
    }

    public final void setVideoMode(@NotNull RecordModeEnum recordModeEnum) {
        Intrinsics.checkNotNullParameter(recordModeEnum, "<set-?>");
        this.videoMode = recordModeEnum;
    }

    @NotNull
    public final CameraWorkModeEnum component1() {
        return this.workMode;
    }

    @NotNull
    public final TakePhotoModeEnum component2() {
        return this.photoMode;
    }

    @NotNull
    public final RecordModeEnum component3() {
        return this.videoMode;
    }

    @NotNull
    public final CameraWorkModeInfoBean copy(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull RecordModeEnum recordModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "workMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "videoMode");
        return new CameraWorkModeInfoBean(cameraWorkModeEnum, takePhotoModeEnum, recordModeEnum);
    }

    @NotNull
    public String toString() {
        return "CameraWorkModeInfoBean(workMode=" + this.workMode + ", photoMode=" + this.photoMode + ", videoMode=" + this.videoMode + ")";
    }

    public int hashCode() {
        return this.videoMode.hashCode() + ((this.photoMode.hashCode() + (this.workMode.hashCode() * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraWorkModeInfoBean)) {
            return false;
        }
        CameraWorkModeInfoBean cameraWorkModeInfoBean = (CameraWorkModeInfoBean) obj;
        return this.workMode == cameraWorkModeInfoBean.workMode && this.photoMode == cameraWorkModeInfoBean.photoMode && this.videoMode == cameraWorkModeInfoBean.videoMode;
    }
}
