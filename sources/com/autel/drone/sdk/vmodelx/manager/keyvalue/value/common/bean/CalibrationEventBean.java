package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationEventEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationEventBean;", "", "calibrationType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "calibrationEvent", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;)V", "getCalibrationEvent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;", "setCalibrationEvent", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;)V", "getCalibrationType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "setCalibrationType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationEventBean.class */
public final class CalibrationEventBean {

    @NotNull
    private CalibrationTypeEnum calibrationType;

    @NotNull
    private CalibrationEventEnum calibrationEvent;

    public CalibrationEventBean(@NotNull CalibrationTypeEnum calibrationTypeEnum, @NotNull CalibrationEventEnum calibrationEventEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "calibrationType");
        Intrinsics.checkNotNullParameter(calibrationEventEnum, "calibrationEvent");
        this.calibrationType = calibrationTypeEnum;
        this.calibrationEvent = calibrationEventEnum;
    }

    public /* synthetic */ CalibrationEventBean(CalibrationTypeEnum calibrationTypeEnum, CalibrationEventEnum calibrationEventEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CalibrationTypeEnum.UNKNOWN : calibrationTypeEnum, (i & 2) != 0 ? CalibrationEventEnum.UNKNOWN : calibrationEventEnum);
    }

    public static /* synthetic */ CalibrationEventBean copy$default(CalibrationEventBean calibrationEventBean, CalibrationTypeEnum calibrationTypeEnum, CalibrationEventEnum calibrationEventEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            calibrationTypeEnum = calibrationEventBean.calibrationType;
        }
        if ((i & 2) != 0) {
            calibrationEventEnum = calibrationEventBean.calibrationEvent;
        }
        return calibrationEventBean.copy(calibrationTypeEnum, calibrationEventEnum);
    }

    public CalibrationEventBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final CalibrationTypeEnum getCalibrationType() {
        return this.calibrationType;
    }

    public final void setCalibrationType(@NotNull CalibrationTypeEnum calibrationTypeEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "<set-?>");
        this.calibrationType = calibrationTypeEnum;
    }

    @NotNull
    public final CalibrationEventEnum getCalibrationEvent() {
        return this.calibrationEvent;
    }

    public final void setCalibrationEvent(@NotNull CalibrationEventEnum calibrationEventEnum) {
        Intrinsics.checkNotNullParameter(calibrationEventEnum, "<set-?>");
        this.calibrationEvent = calibrationEventEnum;
    }

    @NotNull
    public final CalibrationTypeEnum component1() {
        return this.calibrationType;
    }

    @NotNull
    public final CalibrationEventEnum component2() {
        return this.calibrationEvent;
    }

    @NotNull
    public final CalibrationEventBean copy(@NotNull CalibrationTypeEnum calibrationTypeEnum, @NotNull CalibrationEventEnum calibrationEventEnum) {
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "calibrationType");
        Intrinsics.checkNotNullParameter(calibrationEventEnum, "calibrationEvent");
        return new CalibrationEventBean(calibrationTypeEnum, calibrationEventEnum);
    }

    @NotNull
    public String toString() {
        return "CalibrationEventBean(calibrationType=" + this.calibrationType + ", calibrationEvent=" + this.calibrationEvent + ")";
    }

    public int hashCode() {
        return this.calibrationEvent.hashCode() + (this.calibrationType.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalibrationEventBean)) {
            return false;
        }
        CalibrationEventBean calibrationEventBean = (CalibrationEventBean) obj;
        return this.calibrationType == calibrationEventBean.calibrationType && this.calibrationEvent == calibrationEventBean.calibrationEvent;
    }
}
