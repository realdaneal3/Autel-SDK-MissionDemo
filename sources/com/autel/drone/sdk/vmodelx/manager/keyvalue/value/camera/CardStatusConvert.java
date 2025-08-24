package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CardStatusEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CardStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "Lautel/protocol/CameraMessage$CameraSDStaueReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CardStatusConvert.class */
public final class CardStatusConvert extends IAutelConverter<CardStatusEnum, CameraMessage.CameraSDStaueReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        return String.valueOf(CardStatusEnum.FORMATTING.getValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    /* renamed from: fromJsonStr */
    public CardStatusEnum fromJsonStr2(@NotNull String str) {
        CardStatusEnum cardStatusEnumFindEnum;
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            cardStatusEnumFindEnum = CardStatusEnum.Companion.findEnum(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            cardStatusEnumFindEnum = CardStatusEnum.UNKNOWN;
        }
        return cardStatusEnumFindEnum;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CardStatusEnum cardStatusEnum) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "bean");
        CameraMessage.CameraSDStaueReportNtfy.Builder builderNewBuilder = CameraMessage.CameraSDStaueReportNtfy.newBuilder();
        builderNewBuilder.setStorageSatusValue(cardStatusEnum.getValue());
        CameraMessage.CameraSDStaueReportNtfy cameraSDStaueReportNtfyM2600build = builderNewBuilder.m2600build();
        if (cameraSDStaueReportNtfyM2600build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraSDStaueReportNtfyM2600build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CardStatusEnum unpack2(@Nullable Any any) {
        CameraMessage.CameraSDStaueReportNtfy cameraSDStaueReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraSDStaueReportNtfy.class);
        if (cameraSDStaueReportNtfyUnpackMessage == null) {
            return null;
        }
        return CardStatusEnum.Companion.findEnum(cameraSDStaueReportNtfyUnpackMessage.getStorageSatusValue());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
