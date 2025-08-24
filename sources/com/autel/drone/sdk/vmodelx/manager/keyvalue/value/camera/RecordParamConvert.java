package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordParametersBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoFormatEnum;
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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordParamConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordParametersBean;", "Lautel/protocol/CameraMessage$CameraVideoRecordSettingsInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordParamConvert.class */
public final class RecordParamConvert extends IAutelConverter<RecordParametersBean, CameraMessage.CameraVideoRecordSettingsInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new RecordParametersBean(VideoFormatEnum.MP4, true, true, true, 9, new VideoResolutionBean(VideoResolutionEnum.VR_3840_2160, 18), 10000));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RecordParametersBean fromJsonStr2(@NotNull String str) {
        return (RecordParametersBean) n0.a(str, "str", str, RecordParametersBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RecordParametersBean recordParametersBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordParametersBean, "bean");
        CameraMessage.CameraVideoRecordSettingsInfo.Builder builderNewBuilder = CameraMessage.CameraVideoRecordSettingsInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(recordParametersBean, builderNewBuilder, recordParametersBean.getClass(), builderNewBuilder.getClass());
        VideoResolutionBean resolutionInfo = recordParametersBean.getResolutionInfo();
        if (resolutionInfo != null) {
            CameraMessage.CameraVideoResolutionInfo.Builder builderNewBuilder2 = CameraMessage.CameraVideoResolutionInfo.newBuilder();
            builderNewBuilder2.setWidth(resolutionInfo.getVideoResolutionEnum().getWidth());
            builderNewBuilder2.setHight(resolutionInfo.getVideoResolutionEnum().getHeight());
            builderNewBuilder2.setFps(resolutionInfo.getFps());
            builderNewBuilder.setResolutionInfo(builderNewBuilder2.m3352build());
        }
        CameraMessage.CameraVideoRecordSettingsInfo cameraVideoRecordSettingsInfoM3305build = builderNewBuilder.m3305build();
        if (cameraVideoRecordSettingsInfoM3305build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraVideoRecordSettingsInfoM3305build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RecordParametersBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraMessage.CameraVideoRecordSettingsInfo cameraVideoRecordSettingsInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraVideoRecordSettingsInfo.class);
        if (cameraVideoRecordSettingsInfoUnpackMessage == null) {
            return null;
        }
        RecordParametersBean recordParametersBean = new RecordParametersBean(null, false, false, false, 0, null, 0, 127, null);
        ReflectUtil.INSTANCE.evaluationFromProto(recordParametersBean, cameraVideoRecordSettingsInfoUnpackMessage, RecordParametersBean.class, CameraMessage.CameraVideoRecordSettingsInfo.class);
        CameraMessage.CameraVideoResolutionInfo resolutionInfo = cameraVideoRecordSettingsInfoUnpackMessage.getResolutionInfo();
        if (resolutionInfo != null) {
            recordParametersBean.setResolutionInfo(new VideoResolutionBean(VideoResolutionEnum.Companion.findEnum(resolutionInfo.getWidth(), resolutionInfo.getHight()), resolutionInfo.getFps()));
        }
        return recordParametersBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
