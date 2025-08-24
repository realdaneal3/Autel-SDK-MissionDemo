package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoResolutionConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "Lautel/protocol/CameraMessage$CameraPhotoResolutionInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoResolutionConvert.class */
public final class TakePhotoResolutionConvert extends IAutelConverter<PhotoResolutionEnum, CameraMessage.CameraPhotoResolutionInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(PhotoResolutionEnum.PR_4096_3072);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(PhotoResolutionEnum.PR_4096_3072)");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public PhotoResolutionEnum fromJsonStr2(@NotNull String str) {
        return (PhotoResolutionEnum) n0.a(str, "str", str, PhotoResolutionEnum.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull PhotoResolutionEnum photoResolutionEnum) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "bean");
        CameraMessage.CameraPhotoResolutionInfo.Builder builderNewBuilder = CameraMessage.CameraPhotoResolutionInfo.newBuilder();
        builderNewBuilder.setWidth(photoResolutionEnum.getWidth());
        builderNewBuilder.setHight(photoResolutionEnum.getHeight());
        CameraMessage.CameraPhotoResolutionInfo cameraPhotoResolutionInfoM2177build = builderNewBuilder.m2177build();
        if (cameraPhotoResolutionInfoM2177build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraPhotoResolutionInfoM2177build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public PhotoResolutionEnum unpack2(@Nullable Any any) {
        CameraMessage.CameraPhotoResolutionInfo cameraPhotoResolutionInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraPhotoResolutionInfo.class);
        if (cameraPhotoResolutionInfoUnpackMessage == null) {
            return null;
        }
        CameraMessage.CameraPhotoResolutionInfo cameraPhotoResolutionInfo = cameraPhotoResolutionInfoUnpackMessage;
        return PhotoResolutionEnum.Companion.find(cameraPhotoResolutionInfo.getWidth(), cameraPhotoResolutionInfo.getHight());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
