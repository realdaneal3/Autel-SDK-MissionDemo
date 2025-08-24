package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.CalibrationCommandOuterClass;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationScheduleBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CompassCalibrationStepEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.ImuCalibrationStepEnum;
import com.google.protobuf.Any;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001a\u0010\u0005\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationScheduleConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean;", "Lautel/protocol/CalibrationCommandOuterClass$CalibrationScheduleNtfy;", "()V", "bean", "getBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean;", "setBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean;)V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationScheduleConvert.class */
public final class CalibrationScheduleConvert extends IAutelConverter<CalibrationScheduleBean, CalibrationCommandOuterClass.CalibrationScheduleNtfy> {

    @NotNull
    private CalibrationScheduleBean bean = new CalibrationScheduleBean(null, null, 0, null, 15, null);

    @NotNull
    public final CalibrationScheduleBean getBean() {
        return this.bean;
    }

    public final void setBean(@NotNull CalibrationScheduleBean calibrationScheduleBean) {
        Intrinsics.checkNotNullParameter(calibrationScheduleBean, "<set-?>");
        this.bean = calibrationScheduleBean;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CalibrationScheduleBean unpack2(@Nullable Any any) {
        CalibrationCommandOuterClass.CalibrationScheduleNtfy calibrationScheduleNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CalibrationCommandOuterClass.CalibrationScheduleNtfy.class);
        if (calibrationScheduleNtfyUnpackMessage == null) {
            return null;
        }
        CalibrationScheduleBean bean = getBean();
        bean.setCalibrationPercent(calibrationScheduleNtfyUnpackMessage.getCalibrationPercent());
        bean.setCalibrationType(CalibrationTypeEnum.Companion.findEnum(calibrationScheduleNtfyUnpackMessage.getCalibrationType()));
        if (bean.getCalibrationType() == CalibrationTypeEnum.COMPASS) {
            bean.setCompassStep(CompassCalibrationStepEnum.Companion.findEnum(calibrationScheduleNtfyUnpackMessage.getCalibrationStep()));
        } else if (bean.getCalibrationType() == CalibrationTypeEnum.IMU) {
            bean.setImcStep(ImuCalibrationStepEnum.Companion.findEnum(calibrationScheduleNtfyUnpackMessage.getCalibrationStep()));
        }
        return getBean();
    }
}
