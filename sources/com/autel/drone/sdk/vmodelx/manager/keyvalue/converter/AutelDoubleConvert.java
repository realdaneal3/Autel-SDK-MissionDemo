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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelDoubleConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lautel/protocol/CommonMessage$ParameterDouble;", "()V", "fromJsonStr", "str", "", "(Ljava/lang/String;)Ljava/lang/Double;", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "(Lcom/google/protobuf/Any;)Ljava/lang/Double;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelDoubleConvert.class */
public final class AutelDoubleConvert extends IAutelConverter<Double, CommonMessage.ParameterDouble> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return "0.0";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Double fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StringsKt.toDoubleOrNull(str);
    }

    @Nullable
    public Any pack(double d) throws UninitializedMessageException {
        CommonMessage.ParameterDouble parameterDoubleM3735build = CommonMessage.ParameterDouble.newBuilder().setValue(d).m3735build();
        if (parameterDoubleM3735build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterDoubleM3735build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Double unpack(@Nullable Any any) {
        CommonMessage.ParameterDouble parameterDoubleUnpackMessage;
        if (any == null || (parameterDoubleUnpackMessage = ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterDouble.class)) == null) {
            return null;
        }
        return Double.valueOf(parameterDoubleUnpackMessage.getValue());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.DOUBLE;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    public /* bridge */ /* synthetic */ Any pack(Double d) {
        return pack(d.doubleValue());
    }
}
