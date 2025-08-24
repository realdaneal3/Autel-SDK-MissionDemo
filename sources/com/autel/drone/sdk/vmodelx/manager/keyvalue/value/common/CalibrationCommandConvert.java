package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.CalibrationCommandOuterClass;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CalibrationTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CmdEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationCommandConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationCommandBean;", "Lautel/protocol/CalibrationCommandOuterClass$CalibrationCommand;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/CalibrationCommandConvert.class */
public final class CalibrationCommandConvert extends IAutelConverter<CalibrationCommandBean, CalibrationCommandOuterClass.CalibrationCommand> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new CalibrationCommandBean(CalibrationTypeEnum.IMU, CmdEnum.START));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public CalibrationCommandBean fromJsonStr2(@NotNull String str) {
        return (CalibrationCommandBean) n0.a(str, "str", str, CalibrationCommandBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CalibrationCommandBean calibrationCommandBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(calibrationCommandBean, "bean");
        CalibrationCommandOuterClass.CalibrationCommand.Builder builderNewBuilder = CalibrationCommandOuterClass.CalibrationCommand.newBuilder();
        builderNewBuilder.setType(calibrationCommandBean.getType().getValue());
        builderNewBuilder.setCmd(calibrationCommandBean.getCmd().getValue());
        CalibrationCommandOuterClass.CalibrationCommand calibrationCommandM1061build = builderNewBuilder.m1061build();
        if (calibrationCommandM1061build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(calibrationCommandM1061build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CalibrationCommandBean unpack2(@Nullable Any any) {
        CalibrationCommandBean calibrationCommandBean;
        CalibrationCommandOuterClass.CalibrationCommand calibrationCommandUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CalibrationCommandOuterClass.CalibrationCommand.class);
        if (calibrationCommandUnpackMessage == null) {
            calibrationCommandBean = null;
        } else {
            CalibrationCommandBean calibrationCommandBean2 = new CalibrationCommandBean(null, null, 3, null);
            calibrationCommandBean2.setType(CalibrationTypeEnum.Companion.findEnum(calibrationCommandUnpackMessage.getType()));
            calibrationCommandBean2.setCmd(CmdEnum.Companion.findEnum(calibrationCommandUnpackMessage.getCmd()));
            calibrationCommandBean = calibrationCommandBean2;
        }
        return calibrationCommandBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
