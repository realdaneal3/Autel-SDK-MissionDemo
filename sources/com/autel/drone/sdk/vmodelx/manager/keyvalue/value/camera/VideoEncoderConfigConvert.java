package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoEncoderConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/VideoEncoderConfigConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoEncoderConfigBean;", "Lautel/protocol/CameraMessage$CameraVideoEnCodeConfigInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/VideoEncoderConfigConvert.class */
public final class VideoEncoderConfigConvert extends IAutelConverter<VideoEncoderConfigBean, CameraMessage.CameraVideoEnCodeConfigInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new VideoEncoderConfigBean(1, null, new VideoResolutionBean(VideoResolutionEnum.VR_1920_1080, 3), 0, 0, null, null, 0, false, 506, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public VideoEncoderConfigBean fromJsonStr2(@NotNull String str) {
        return (VideoEncoderConfigBean) n0.a(str, "str", str, VideoEncoderConfigBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull VideoEncoderConfigBean videoEncoderConfigBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(videoEncoderConfigBean, "bean");
        CameraMessage.CameraVideoEnCodeConfigInfo.Builder builderNewBuilder = CameraMessage.CameraVideoEnCodeConfigInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(videoEncoderConfigBean, builderNewBuilder, videoEncoderConfigBean.getClass(), builderNewBuilder.getClass());
        VideoResolutionBean resolution = videoEncoderConfigBean.getResolution();
        if (resolution != null) {
            CameraMessage.CameraVideoResolutionInfo.Builder builderNewBuilder2 = CameraMessage.CameraVideoResolutionInfo.newBuilder();
            builderNewBuilder2.setWidth(resolution.getVideoResolutionEnum().getWidth());
            builderNewBuilder2.setHight(resolution.getVideoResolutionEnum().getHeight());
            builderNewBuilder2.setFps(resolution.getFps());
            builderNewBuilder.setResolution(builderNewBuilder2.m3352build());
        }
        CameraMessage.CameraVideoEnCodeConfigInfo cameraVideoEnCodeConfigInfoM3117build = builderNewBuilder.m3117build();
        if (cameraVideoEnCodeConfigInfoM3117build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraVideoEnCodeConfigInfoM3117build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public VideoEncoderConfigBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        VideoEncoderConfigBean videoEncoderConfigBean;
        CameraMessage.CameraVideoEnCodeConfigInfo cameraVideoEnCodeConfigInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraVideoEnCodeConfigInfo.class);
        if (cameraVideoEnCodeConfigInfoUnpackMessage == null) {
            videoEncoderConfigBean = null;
        } else {
            VideoEncoderConfigBean videoEncoderConfigBean2 = new VideoEncoderConfigBean(0, null, null, 0, 0, null, null, 0, false, 511, null);
            ReflectUtil.INSTANCE.evaluationFromProto(videoEncoderConfigBean2, cameraVideoEnCodeConfigInfoUnpackMessage, VideoEncoderConfigBean.class, CameraMessage.CameraVideoEnCodeConfigInfo.class);
            CameraMessage.CameraVideoResolutionInfo resolution = cameraVideoEnCodeConfigInfoUnpackMessage.getResolution();
            if (resolution != null) {
                videoEncoderConfigBean2.setResolution(new VideoResolutionBean(VideoResolutionEnum.Companion.findEnum(resolution.getWidth(), resolution.getHight()), resolution.getFps()));
            }
            videoEncoderConfigBean = videoEncoderConfigBean2;
        }
        return videoEncoderConfigBean;
    }
}
