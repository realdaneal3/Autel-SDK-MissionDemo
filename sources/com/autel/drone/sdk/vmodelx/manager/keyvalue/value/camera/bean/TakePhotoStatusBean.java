package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoStatusBean;", "", "currentMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "state", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoStatusEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoStatusEnum;)V", "getCurrentMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "setCurrentMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;)V", "getState", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoStatusEnum;", "setState", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoStatusEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoStatusBean.class */
public final class TakePhotoStatusBean {

    @NotNull
    private TakePhotoModeEnum currentMode;

    @NotNull
    private TakePhotoStatusEnum state;

    public TakePhotoStatusBean(@NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull TakePhotoStatusEnum takePhotoStatusEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(takePhotoStatusEnum, "state");
        this.currentMode = takePhotoModeEnum;
        this.state = takePhotoStatusEnum;
    }

    public /* synthetic */ TakePhotoStatusBean(TakePhotoModeEnum takePhotoModeEnum, TakePhotoStatusEnum takePhotoStatusEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TakePhotoModeEnum.UNKNOWN : takePhotoModeEnum, (i & 2) != 0 ? TakePhotoStatusEnum.UNKNOWN : takePhotoStatusEnum);
    }

    public static /* synthetic */ TakePhotoStatusBean copy$default(TakePhotoStatusBean takePhotoStatusBean, TakePhotoModeEnum takePhotoModeEnum, TakePhotoStatusEnum takePhotoStatusEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            takePhotoModeEnum = takePhotoStatusBean.currentMode;
        }
        if ((i & 2) != 0) {
            takePhotoStatusEnum = takePhotoStatusBean.state;
        }
        return takePhotoStatusBean.copy(takePhotoModeEnum, takePhotoStatusEnum);
    }

    public TakePhotoStatusBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final TakePhotoModeEnum getCurrentMode() {
        return this.currentMode;
    }

    public final void setCurrentMode(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "<set-?>");
        this.currentMode = takePhotoModeEnum;
    }

    @NotNull
    public final TakePhotoStatusEnum getState() {
        return this.state;
    }

    public final void setState(@NotNull TakePhotoStatusEnum takePhotoStatusEnum) {
        Intrinsics.checkNotNullParameter(takePhotoStatusEnum, "<set-?>");
        this.state = takePhotoStatusEnum;
    }

    @NotNull
    public final TakePhotoModeEnum component1() {
        return this.currentMode;
    }

    @NotNull
    public final TakePhotoStatusEnum component2() {
        return this.state;
    }

    @NotNull
    public final TakePhotoStatusBean copy(@NotNull TakePhotoModeEnum takePhotoModeEnum, @NotNull TakePhotoStatusEnum takePhotoStatusEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "currentMode");
        Intrinsics.checkNotNullParameter(takePhotoStatusEnum, "state");
        return new TakePhotoStatusBean(takePhotoModeEnum, takePhotoStatusEnum);
    }

    @NotNull
    public String toString() {
        return "TakePhotoStatusBean(currentMode=" + this.currentMode + ", state=" + this.state + ")";
    }

    public int hashCode() {
        return this.state.hashCode() + (this.currentMode.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TakePhotoStatusBean)) {
            return false;
        }
        TakePhotoStatusBean takePhotoStatusBean = (TakePhotoStatusBean) obj;
        return this.currentMode == takePhotoStatusBean.currentMode && this.state == takePhotoStatusBean.state;
    }
}
