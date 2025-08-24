package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordResolutionConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "Lautel/protocol/CameraMessage$CameraVideoResolutionInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordResolutionConvert.class */
public final class RecordResolutionConvert extends IAutelConverter<VideoResolutionBean, CameraMessage.CameraVideoResolutionInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new VideoResolutionBean(VideoResolutionEnum.VR_3840_2160, 30));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(VideoResol…onEnum.VR_3840_2160, 30))");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public VideoResolutionBean fromJsonStr2(@NotNull String str) {
        return (VideoResolutionBean) n0.a(str, "str", str, VideoResolutionBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull VideoResolutionBean videoResolutionBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(videoResolutionBean, "bean");
        CameraMessage.CameraVideoResolutionInfo.Builder builderNewBuilder = CameraMessage.CameraVideoResolutionInfo.newBuilder();
        builderNewBuilder.setWidth(videoResolutionBean.getVideoResolutionEnum().getWidth());
        builderNewBuilder.setHight(videoResolutionBean.getVideoResolutionEnum().getHeight());
        builderNewBuilder.setFps(videoResolutionBean.getFps());
        CameraMessage.CameraVideoResolutionInfo cameraVideoResolutionInfoM3352build = builderNewBuilder.m3352build();
        if (cameraVideoResolutionInfoM3352build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraVideoResolutionInfoM3352build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public VideoResolutionBean unpack2(@Nullable Any any) {
        VideoResolutionBean videoResolutionBean;
        CameraMessage.CameraVideoResolutionInfo cameraVideoResolutionInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraVideoResolutionInfo.class);
        if (cameraVideoResolutionInfoUnpackMessage == null) {
            videoResolutionBean = null;
        } else {
            VideoResolutionBean videoResolutionBean2 = new VideoResolutionBean(null, 0, 3, null);
            CameraMessage.CameraVideoResolutionInfo cameraVideoResolutionInfo = cameraVideoResolutionInfoUnpackMessage;
            videoResolutionBean2.setVideoResolutionEnum(VideoResolutionEnum.Companion.findEnum(cameraVideoResolutionInfo.getWidth(), cameraVideoResolutionInfo.getHight()));
            videoResolutionBean2.setFps(cameraVideoResolutionInfoUnpackMessage.getFps());
            videoResolutionBean = videoResolutionBean2;
        }
        return videoResolutionBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
