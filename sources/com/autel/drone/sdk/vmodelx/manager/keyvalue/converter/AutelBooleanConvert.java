package com.autel.drone.sdk.vmodelx.manager.keyvalue.converter;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018�� \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelBooleanConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lautel/protocol/CommonMessage$ParameterBool;", "()V", "fromJsonStr", "str", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "(Lcom/google/protobuf/Any;)Ljava/lang/Boolean;", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelBooleanConvert.class */
public final class AutelBooleanConvert extends IAutelConverter<Boolean, CommonMessage.ParameterBool> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String CONSTANT_TRUE = "true";

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelBooleanConvert$Companion;", "", "()V", "CONSTANT_TRUE", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/converter/AutelBooleanConvert$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return CONSTANT_TRUE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public Boolean fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Intrinsics.areEqual(lowerCase, CONSTANT_TRUE) ? Boolean.TRUE : Boolean.FALSE;
    }

    @Nullable
    public Any pack(boolean z) throws UninitializedMessageException {
        CommonMessage.ParameterBool parameterBoolM3688build = CommonMessage.ParameterBool.newBuilder().setValue(z).m3688build();
        if (parameterBoolM3688build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterBoolM3688build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Boolean unpack(@Nullable Any any) {
        CommonMessage.ParameterBool parameterBoolUnpackMessage;
        if (any == null || (parameterBoolUnpackMessage = ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterBool.class)) == null) {
            return null;
        }
        return Boolean.valueOf(parameterBoolUnpackMessage.getValue());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.BOOL;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    public /* bridge */ /* synthetic */ Any pack(Boolean bool) {
        return pack(bool.booleanValue());
    }
}
