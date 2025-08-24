package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.VersionMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordFileInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordVideoFileEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordFileInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordFileInfoBean;", "Lautel/protocol/CameraMessage$CameraRecordVideoFileReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/RecordFileInfoConvert.class */
public final class RecordFileInfoConvert extends IAutelConverter<RecordFileInfoBean, CameraMessage.CameraRecordVideoFileReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new RecordFileInfoBean(RecordStatusEnum.RECORDING, RecordVideoFileEnum.BUFFER_FULL, "/jkjk/a", "bhh", System.currentTimeMillis(), 1024L, 2, 1200, new VideoResolutionBean(VideoResolutionEnum.VR_3840_2160, 30), VideoCompressStandardEnum.H265));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RecordFileInfoBean fromJsonStr2(@NotNull String str) {
        return (RecordFileInfoBean) n0.a(str, "str", str, RecordFileInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RecordFileInfoBean recordFileInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordFileInfoBean, "bean");
        CameraMessage.CameraRecordVideoFileReportNtfy.Builder builderNewBuilder = CameraMessage.CameraRecordVideoFileReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(recordFileInfoBean, builderNewBuilder, recordFileInfoBean.getClass(), builderNewBuilder.getClass());
        VideoResolutionBean videoResolution = recordFileInfoBean.getVideoResolution();
        if (videoResolution != null) {
            CameraMessage.CameraVideoResolutionInfo.Builder builderNewBuilder2 = CameraMessage.CameraVideoResolutionInfo.newBuilder();
            builderNewBuilder2.setHight(videoResolution.getVideoResolutionEnum().getHeight());
            builderNewBuilder2.setWidth(videoResolution.getVideoResolutionEnum().getWidth());
            builderNewBuilder2.setFps(videoResolution.getFps());
            builderNewBuilder.setVideoResolution(builderNewBuilder2.m3352build());
        }
        CameraMessage.CameraRecordVideoFileReportNtfy cameraRecordVideoFileReportNtfyM2412build = builderNewBuilder.m2412build();
        if (cameraRecordVideoFileReportNtfyM2412build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraRecordVideoFileReportNtfyM2412build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RecordFileInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        RecordFileInfoBean recordFileInfoBean;
        CameraMessage.CameraRecordVideoFileReportNtfy cameraRecordVideoFileReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraRecordVideoFileReportNtfy.class);
        if (cameraRecordVideoFileReportNtfyUnpackMessage == null) {
            recordFileInfoBean = null;
        } else {
            RecordFileInfoBean recordFileInfoBean2 = new RecordFileInfoBean(null, null, null, null, 0L, 0L, 0, 0, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
            ReflectUtil.INSTANCE.evaluationFromProto(recordFileInfoBean2, cameraRecordVideoFileReportNtfyUnpackMessage, RecordFileInfoBean.class, CameraMessage.CameraRecordVideoFileReportNtfy.class);
            CameraMessage.CameraVideoResolutionInfo videoResolution = cameraRecordVideoFileReportNtfyUnpackMessage.getVideoResolution();
            if (videoResolution != null) {
                recordFileInfoBean2.setVideoResolution(new VideoResolutionBean(VideoResolutionEnum.Companion.findEnum(videoResolution.getWidth(), videoResolution.getHight()), videoResolution.getFps()));
            }
            recordFileInfoBean = recordFileInfoBean2;
        }
        return recordFileInfoBean;
    }
}
