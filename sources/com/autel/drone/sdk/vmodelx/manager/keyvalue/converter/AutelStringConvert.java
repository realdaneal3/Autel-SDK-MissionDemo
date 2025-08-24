package com.autel.drone.sdk.vmodelx.manager.keyvalue.converter;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelStringConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lautel/protocol/CommonMessage$ParameterString;", "()V", "fromJsonStr", "str", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelStringConvert.class */
public final class AutelStringConvert extends IAutelConverter<String, CommonMessage.ParameterString> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return "String";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return str;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull String str) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(str, "bean");
        CommonMessage.ParameterString.Builder builderNewBuilder = CommonMessage.ParameterString.newBuilder();
        builderNewBuilder.setValue(str);
        CommonMessage.ParameterString parameterStringM3923build = builderNewBuilder.m3923build();
        if (parameterStringM3923build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterStringM3923build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String unpack(@Nullable Any any) {
        CommonMessage.ParameterString parameterStringUnpackMessage;
        if (any == null || (parameterStringUnpackMessage = ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterString.class)) == null) {
            return null;
        }
        return parameterStringUnpackMessage.getValue();
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.STRING;
    }
}
