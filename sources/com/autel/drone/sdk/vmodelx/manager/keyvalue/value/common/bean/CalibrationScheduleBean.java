package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CompassCalibrationStepEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.ImuCalibrationStepEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J1\u0010\u001f\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean;", "", "imcStep", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/ImuCalibrationStepEnum;", "compassStep", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CompassCalibrationStepEnum;", "calibrationPercent", "", "calibrationType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/ImuCalibrationStepEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CompassCalibrationStepEnum;ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;)V", "getCalibrationPercent", "()I", "setCalibrationPercent", "(I)V", "getCalibrationType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;", "setCalibrationType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationTypeEnum;)V", "getCompassStep", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CompassCalibrationStepEnum;", "setCompassStep", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CompassCalibrationStepEnum;)V", "getImcStep", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/ImuCalibrationStepEnum;", "setImcStep", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/ImuCalibrationStepEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean.class */
public final class CalibrationScheduleBean {

    @NotNull
    private ImuCalibrationStepEnum imcStep;

    @NotNull
    private CompassCalibrationStepEnum compassStep;
    private int calibrationPercent;

    @NotNull
    private CalibrationTypeEnum calibrationType;

    public CalibrationScheduleBean(@NotNull ImuCalibrationStepEnum imuCalibrationStepEnum, @NotNull CompassCalibrationStepEnum compassCalibrationStepEnum, int i, @NotNull CalibrationTypeEnum calibrationTypeEnum) {
        Intrinsics.checkNotNullParameter(imuCalibrationStepEnum, "imcStep");
        Intrinsics.checkNotNullParameter(compassCalibrationStepEnum, "compassStep");
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "calibrationType");
        this.imcStep = imuCalibrationStepEnum;
        this.compassStep = compassCalibrationStepEnum;
        this.calibrationPercent = i;
        this.calibrationType = calibrationTypeEnum;
    }

    public /* synthetic */ CalibrationScheduleBean(ImuCalibrationStepEnum imuCalibrationStepEnum, CompassCalibrationStepEnum compassCalibrationStepEnum, int i, CalibrationTypeEnum calibrationTypeEnum, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ImuCalibrationStepEnum.STEP0 : imuCalibrationStepEnum, (i2 & 2) != 0 ? CompassCalibrationStepEnum.STEP0 : compassCalibrationStepEnum, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? CalibrationTypeEnum.UNKNOWN : calibrationTypeEnum);
    }

    public static /* synthetic */ CalibrationScheduleBean copy$default(CalibrationScheduleBean calibrationScheduleBean, ImuCalibrationStepEnum imuCalibrationStepEnum, CompassCalibrationStepEnum compassCalibrationStepEnum, int i, CalibrationTypeEnum calibrationTypeEnum, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            imuCalibrationStepEnum = calibrationScheduleBean.imcStep;
        }
        if ((i2 & 2) != 0) {
            compassCalibrationStepEnum = calibrationScheduleBean.compassStep;
        }
        if ((i2 & 4) != 0) {
            i = calibrationScheduleBean.calibrationPercent;
        }
        if ((i2 & 8) != 0) {
            calibrationTypeEnum = calibrationScheduleBean.calibrationType;
        }
        return calibrationScheduleBean.copy(imuCalibrationStepEnum, compassCalibrationStepEnum, i, calibrationTypeEnum);
    }

    public CalibrationScheduleBean() {
        this(null, null, 0, null, 15, null);
    }

    @NotNull
    public final ImuCalibrationStepEnum getImcStep() {
        return this.imcStep;
    }

    public final void setImcStep(@NotNull ImuCalibrationStepEnum imuCalibrationStepEnum) {
        Intrinsics.checkNotNullParameter(imuCalibrationStepEnum, "<set-?>");
        this.imcStep = imuCalibrationStepEnum;
    }

    @NotNull
    public final CompassCalibrationStepEnum getCompassStep() {
        return this.compassStep;
    }

    public final void setCompassStep(@NotNull CompassCalibrationStepEnum compassCalibrationStepEnum) {
        Intrinsics.checkNotNullParameter(compassCalibrationStepEnum, "<set-?>");
        this.compassStep = compassCalibrationStepEnum;
    }

    public final int getCalibrationPercent() {
        return this.calibrationPercent;
    }

    public final void setCalibrationPercent(int i) {
        this.calibrationPercent = i;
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
    public final ImuCalibrationStepEnum component1() {
        return this.imcStep;
    }

    @NotNull
    public final CompassCalibrationStepEnum component2() {
        return this.compassStep;
    }

    public final int component3() {
        return this.calibrationPercent;
    }

    @NotNull
    public final CalibrationTypeEnum component4() {
        return this.calibrationType;
    }

    @NotNull
    public final CalibrationScheduleBean copy(@NotNull ImuCalibrationStepEnum imuCalibrationStepEnum, @NotNull CompassCalibrationStepEnum compassCalibrationStepEnum, int i, @NotNull CalibrationTypeEnum calibrationTypeEnum) {
        Intrinsics.checkNotNullParameter(imuCalibrationStepEnum, "imcStep");
        Intrinsics.checkNotNullParameter(compassCalibrationStepEnum, "compassStep");
        Intrinsics.checkNotNullParameter(calibrationTypeEnum, "calibrationType");
        return new CalibrationScheduleBean(imuCalibrationStepEnum, compassCalibrationStepEnum, i, calibrationTypeEnum);
    }

    @NotNull
    public String toString() {
        return "CalibrationScheduleBean(imcStep=" + this.imcStep + ", compassStep=" + this.compassStep + ", calibrationPercent=" + this.calibrationPercent + ", calibrationType=" + this.calibrationType + ")";
    }

    public int hashCode() {
        return this.calibrationType.hashCode() + r0.a(this.calibrationPercent, (this.compassStep.hashCode() + (this.imcStep.hashCode() * 31)) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalibrationScheduleBean)) {
            return false;
        }
        CalibrationScheduleBean calibrationScheduleBean = (CalibrationScheduleBean) obj;
        return this.imcStep == calibrationScheduleBean.imcStep && this.compassStep == calibrationScheduleBean.compassStep && this.calibrationPercent == calibrationScheduleBean.calibrationPercent && this.calibrationType == calibrationScheduleBean.calibrationType;
    }
}
