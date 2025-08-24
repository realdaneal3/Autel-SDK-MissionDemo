package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TakePhotoParametersBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.GimbalRotateDirectionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoParamConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoParametersBean;", "Lautel/protocol/CameraMessage$CameraPhotoTakingSettingsInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoParamConvert.class */
public final class TakePhotoParamConvert extends IAutelConverter<TakePhotoParametersBean, CameraMessage.CameraPhotoTakingSettingsInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new TakePhotoParametersBean(PhotoFormatEnum.JPGDNG, PhotoResolutionEnum.PR_4096_3072, 6, 4, GimbalRotateDirectionEnum.COUNTER_CLOCKWISE, true, 5, 6, 3000, true, new VideoResolutionBean(VideoResolutionEnum.VR_3840_2160, 10), 7));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public TakePhotoParametersBean fromJsonStr2(@NotNull String str) {
        return (TakePhotoParametersBean) n0.a(str, "str", str, TakePhotoParametersBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull TakePhotoParametersBean takePhotoParametersBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(takePhotoParametersBean, "bean");
        CameraMessage.CameraPhotoTakingSettingsInfo.Builder builderNewBuilder = CameraMessage.CameraPhotoTakingSettingsInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(takePhotoParametersBean, builderNewBuilder, takePhotoParametersBean.getClass(), builderNewBuilder.getClass());
        PhotoResolutionEnum resolution = takePhotoParametersBean.getResolution();
        builderNewBuilder.setResolution(CameraMessage.CameraPhotoResolutionInfo.newBuilder().setHight(resolution.getHeight()).setWidth(resolution.getWidth()).m2177build());
        VideoResolutionBean resolutionInfo = takePhotoParametersBean.getResolutionInfo();
        if (resolutionInfo != null) {
            builderNewBuilder.setResolutionInfo(CameraMessage.CameraVideoResolutionInfo.newBuilder().setHight(resolutionInfo.getVideoResolutionEnum().getHeight()).setWidth(resolutionInfo.getVideoResolutionEnum().getWidth()).setFps(resolutionInfo.getFps()).m3352build());
        }
        CameraMessage.CameraPhotoTakingSettingsInfo cameraPhotoTakingSettingsInfoM2224build = builderNewBuilder.m2224build();
        if (cameraPhotoTakingSettingsInfoM2224build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraPhotoTakingSettingsInfoM2224build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public TakePhotoParametersBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraMessage.CameraPhotoTakingSettingsInfo cameraPhotoTakingSettingsInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraPhotoTakingSettingsInfo.class);
        if (cameraPhotoTakingSettingsInfoUnpackMessage == null) {
            return null;
        }
        TakePhotoParametersBean takePhotoParametersBean = new TakePhotoParametersBean(null, null, 0, 0, null, false, 0, 0, 0, false, null, 0, 4095, null);
        ReflectUtil.INSTANCE.evaluationFromProto(takePhotoParametersBean, cameraPhotoTakingSettingsInfoUnpackMessage, TakePhotoParametersBean.class, CameraMessage.CameraPhotoTakingSettingsInfo.class);
        CameraMessage.CameraPhotoResolutionInfo resolution = cameraPhotoTakingSettingsInfoUnpackMessage.getResolution();
        if (resolution != null) {
            takePhotoParametersBean.setResolution(PhotoResolutionEnum.Companion.find(resolution.getWidth(), resolution.getHight()));
        }
        CameraMessage.CameraVideoResolutionInfo resolutionInfo = cameraPhotoTakingSettingsInfoUnpackMessage.getResolutionInfo();
        if (resolutionInfo != null) {
            takePhotoParametersBean.setResolutionInfo(new VideoResolutionBean(VideoResolutionEnum.Companion.findEnum(resolutionInfo.getWidth(), resolutionInfo.getHight()), resolutionInfo.getFps()));
        }
        return takePhotoParametersBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
