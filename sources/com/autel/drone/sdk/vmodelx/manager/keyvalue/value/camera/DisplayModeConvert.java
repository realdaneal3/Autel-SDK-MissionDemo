package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.DisplayModeEnum;
import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DisplayModeConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;", "Lautel/protocol/CommonMessage$ParameterInt32;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DisplayModeConvert.class */
public final class DisplayModeConvert extends IAutelConverter<DisplayModeEnum, CommonMessage.ParameterInt32> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return String.valueOf(DisplayModeEnum.OVERLAP.getValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DisplayModeEnum fromJsonStr(@NotNull String str) {
        DisplayModeEnum displayModeEnumFindEnum;
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            displayModeEnumFindEnum = DisplayModeEnum.Companion.findEnum(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            displayModeEnumFindEnum = DisplayModeEnum.UNKNOWN;
        }
        return displayModeEnumFindEnum;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DisplayModeEnum displayModeEnum) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(displayModeEnum, "bean");
        CommonMessage.ParameterInt32 parameterInt32M3829build = CommonMessage.ParameterInt32.newBuilder().setValue(displayModeEnum.getValue()).m3829build();
        if (parameterInt32M3829build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterInt32M3829build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DisplayModeEnum unpack2(@Nullable Any any) {
        CommonMessage.ParameterInt32 parameterInt32UnpackMessage;
        Any any2;
        Any anyFindEnum = any;
        if (anyFindEnum == null) {
            parameterInt32UnpackMessage = null;
        } else {
            try {
                parameterInt32UnpackMessage = ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.ParameterInt32.class);
            } catch (InvalidProtocolBufferException unused) {
                anyFindEnum.printStackTrace();
                return null;
            }
        }
        if (parameterInt32UnpackMessage == null) {
            any2 = null;
        } else {
            anyFindEnum = DisplayModeEnum.Companion.findEnum(parameterInt32UnpackMessage.getValue());
            any2 = anyFindEnum;
        }
        return any2;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.INT32;
    }
}
