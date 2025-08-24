package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeStateEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeStateConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeStateEnum;", "Lautel/protocol/CommonMessage$ParameterInt32;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/UpgradeStateConvert.class */
public final class UpgradeStateConvert extends IAutelConverter<UpgradeStateEnum, CommonMessage.ParameterInt32> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull UpgradeStateEnum upgradeStateEnum) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(upgradeStateEnum, "bean");
        CommonMessage.ParameterInt32.Builder builderNewBuilder = CommonMessage.ParameterInt32.newBuilder();
        builderNewBuilder.setValue(upgradeStateEnum.getValue());
        CommonMessage.ParameterInt32 parameterInt32M3829build = builderNewBuilder.m3829build();
        if (parameterInt32M3829build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterInt32M3829build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public UpgradeStateEnum unpack2(@Nullable Any any) {
        CommonMessage.ParameterInt32 parameterInt32UnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterInt32.class);
        if (parameterInt32UnpackMessage == null) {
            return null;
        }
        return UpgradeStateEnum.Companion.findEnum(parameterInt32UnpackMessage.getValue());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.INT32;
    }
}
