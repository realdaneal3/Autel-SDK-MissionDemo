package com.autel.drone.sdk.vmodelx.manager.keyvalue.converter;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelIntConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lautel/protocol/CommonMessage$ParameterInt32;", "()V", "fromJsonStr", "str", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "(Lcom/google/protobuf/Any;)Ljava/lang/Integer;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelIntConvert.class */
public final class AutelIntConvert extends IAutelConverter<Integer, CommonMessage.ParameterInt32> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return "1";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Integer fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StringsKt.toIntOrNull(str);
    }

    @Nullable
    public Any pack(int i) throws UninitializedMessageException {
        CommonMessage.ParameterInt32 parameterInt32M3829build = CommonMessage.ParameterInt32.newBuilder().setValue(i).m3829build();
        if (parameterInt32M3829build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterInt32M3829build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Integer unpack(@Nullable Any any) {
        CommonMessage.ParameterInt32 parameterInt32UnpackMessage;
        if (any == null || (parameterInt32UnpackMessage = ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterInt32.class)) == null) {
            return null;
        }
        return Integer.valueOf(parameterInt32UnpackMessage.getValue());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.INT32;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    public /* bridge */ /* synthetic */ Any pack(Integer num) {
        return pack(num.intValue());
    }
}
