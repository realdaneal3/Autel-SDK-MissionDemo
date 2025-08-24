package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.DisplayModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PatternModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.SystemStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;", "Lautel/protocol/CameraMessage$CameraStatusReportNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraStatusConvert.class */
public final class CameraStatusConvert extends IAutelConverter<CameraStatusBean, CameraMessage.CameraStatusReportNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new CameraStatusBean("abc", SystemStatusEnum.TAKING_PHOTO, CameraWorkModeEnum.PHOTO, PatternModeEnum.MISSION_FLY, DisplayModeEnum.OVERLAP, RecordModeEnum.ULTRA_PIXEL, TakePhotoModeEnum.BUST, StorageTypeEnum.EMMC, 4.0f, 5.0f, 5.0d, 6.3d, 10));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public CameraStatusBean fromJsonStr2(@NotNull String str) {
        return (CameraStatusBean) n0.a(str, "str", str, CameraStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CameraStatusBean cameraStatusBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(cameraStatusBean, "bean");
        CameraMessage.CameraStatusReportNtfy.Builder builderNewBuilder = CameraMessage.CameraStatusReportNtfy.newBuilder();
        String deviceType = cameraStatusBean.getDeviceType();
        if (deviceType != null) {
            builderNewBuilder.setDeviceType(deviceType);
        }
        builderNewBuilder.setSystemStatus(cameraStatusBean.getSystemStatus().getValue());
        builderNewBuilder.setCurrentMode(cameraStatusBean.getCurrentMode().getValue());
        builderNewBuilder.setPattern(cameraStatusBean.getPattern().getValue());
        builderNewBuilder.setDisplayMode(cameraStatusBean.getDisplayMode().getValue());
        builderNewBuilder.setRecordMode(cameraStatusBean.getRecordMode().getValue());
        builderNewBuilder.setPhotoTakingMode(cameraStatusBean.getPhotoTakingMode().getValue());
        builderNewBuilder.setStorageType(cameraStatusBean.getStorageType().getValue());
        builderNewBuilder.setFovH(cameraStatusBean.getFovH());
        builderNewBuilder.setFovV(cameraStatusBean.getFovV());
        builderNewBuilder.setPixelSize(cameraStatusBean.getPixelSize());
        builderNewBuilder.setFocalLength(cameraStatusBean.getFocalLength());
        builderNewBuilder.setPhotoIntervalMin(cameraStatusBean.getPhotoIntervalMin());
        CameraMessage.CameraStatusReportNtfy cameraStatusReportNtfyM2741build = builderNewBuilder.m2741build();
        if (cameraStatusReportNtfyM2741build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraStatusReportNtfyM2741build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraStatusBean unpack2(@Nullable Any any) {
        CameraStatusBean cameraStatusBean;
        CameraMessage.CameraStatusReportNtfy cameraStatusReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraStatusReportNtfy.class);
        if (cameraStatusReportNtfyUnpackMessage == null) {
            cameraStatusBean = null;
        } else {
            CameraStatusBean cameraStatusBean2 = new CameraStatusBean(null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0.0d, 0.0d, 0, 8191, null);
            cameraStatusBean2.setDeviceType(cameraStatusReportNtfyUnpackMessage.getDeviceType());
            cameraStatusBean2.setSystemStatus(SystemStatusEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getSystemStatus()));
            cameraStatusBean2.setCurrentMode(CameraWorkModeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getCurrentMode()));
            cameraStatusBean2.setPattern(PatternModeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getPattern()));
            cameraStatusBean2.setDisplayMode(DisplayModeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getDisplayMode()));
            cameraStatusBean2.setRecordMode(RecordModeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getRecordMode()));
            cameraStatusBean2.setPhotoTakingMode(TakePhotoModeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getPhotoTakingMode()));
            cameraStatusBean2.setStorageType(StorageTypeEnum.Companion.findEnum(cameraStatusReportNtfyUnpackMessage.getStorageType()));
            cameraStatusBean2.setFovH(cameraStatusReportNtfyUnpackMessage.getFovH());
            cameraStatusBean2.setFovV(cameraStatusReportNtfyUnpackMessage.getFovV());
            cameraStatusBean2.setPixelSize(cameraStatusReportNtfyUnpackMessage.getPixelSize());
            cameraStatusBean2.setFocalLength(cameraStatusReportNtfyUnpackMessage.getFocalLength());
            cameraStatusBean2.setPhotoIntervalMin(cameraStatusReportNtfyUnpackMessage.getPhotoIntervalMin());
            cameraStatusBean = cameraStatusBean2;
        }
        return cameraStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
