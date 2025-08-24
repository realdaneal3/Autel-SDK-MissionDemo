package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.CalibrationCommandOuterClass;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationEventBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationEventEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationEventConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationEventBean;", "Lautel/protocol/CalibrationCommandOuterClass$CalibrationEventNtfy;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationEventConvert.class */
public final class CalibrationEventConvert extends IAutelConverter<CalibrationEventBean, CalibrationCommandOuterClass.CalibrationEventNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CalibrationEventBean calibrationEventBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(calibrationEventBean, "bean");
        CalibrationCommandOuterClass.CalibrationEventNtfy.Builder builderNewBuilder = CalibrationCommandOuterClass.CalibrationEventNtfy.newBuilder();
        builderNewBuilder.setCalibrationType(calibrationEventBean.getCalibrationType().getValue());
        builderNewBuilder.setCalibrationEvent(calibrationEventBean.getCalibrationEvent().getValue());
        CalibrationCommandOuterClass.CalibrationEventNtfy calibrationEventNtfyM1108build = builderNewBuilder.m1108build();
        if (calibrationEventNtfyM1108build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(calibrationEventNtfyM1108build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CalibrationEventBean unpack2(@Nullable Any any) {
        CalibrationEventBean calibrationEventBean;
        CalibrationCommandOuterClass.CalibrationEventNtfy calibrationEventNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CalibrationCommandOuterClass.CalibrationEventNtfy.class);
        if (calibrationEventNtfyUnpackMessage == null) {
            calibrationEventBean = null;
        } else {
            CalibrationEventBean calibrationEventBean2 = new CalibrationEventBean(null, null, 3, null);
            calibrationEventBean2.setCalibrationType(CalibrationTypeEnum.Companion.findEnum(calibrationEventNtfyUnpackMessage.getCalibrationType()));
            calibrationEventBean2.setCalibrationEvent(CalibrationEventEnum.Companion.findEnum(calibrationEventNtfyUnpackMessage.getCalibrationEvent()));
            calibrationEventBean = calibrationEventBean2;
        }
        return calibrationEventBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
