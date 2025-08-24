package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalImageModeEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/IrImageModeConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;", "Lautel/protocol/CommonMessage$ParameterInt32;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/IrImageModeConvert.class */
public final class IrImageModeConvert extends IAutelConverter<ThermalImageModeEnum, CommonMessage.ParameterInt32> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(ThermalImageModeEnum.AUTO2);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(ThermalImageModeEnum.AUTO2)");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public ThermalImageModeEnum fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object objFromJson = new Gson().fromJson(str, ThermalImageModeEnum.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(str, The…mageModeEnum::class.java)");
        return (ThermalImageModeEnum) objFromJson;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.INT32;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ThermalImageModeEnum thermalImageModeEnum) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(thermalImageModeEnum, "bean");
        CommonMessage.ParameterInt32 parameterInt32M3829build = CommonMessage.ParameterInt32.newBuilder().setValue(thermalImageModeEnum.getValue()).m3829build();
        if (parameterInt32M3829build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterInt32M3829build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ThermalImageModeEnum unpack2(@Nullable Any any) {
        CommonMessage.ParameterInt32 parameterInt32UnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterInt32.class);
        if (parameterInt32UnpackMessage == null) {
            return null;
        }
        return ThermalImageModeEnum.Companion.findEnum(parameterInt32UnpackMessage.getValue());
    }
}
