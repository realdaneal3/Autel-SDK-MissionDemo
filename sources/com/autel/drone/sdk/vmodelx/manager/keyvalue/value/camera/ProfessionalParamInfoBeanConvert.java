package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraDefine;
import autel.protocol.CameraMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ProfessionalParamInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ShutterSpeedBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ApertureModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ISOModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ShutterModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ProfessionalParamInfoBeanConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "Lautel/protocol/CameraMessage$CameraSpecialParametersReportNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ProfessionalParamInfoBeanConvert.class */
public final class ProfessionalParamInfoBeanConvert extends IAutelConverter<ProfessionalParamInfoBean, CameraMessage.CameraSpecialParametersReportNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new ProfessionalParamInfoBean(1, ISOModeEnum.MANUAL, ApertureModeEnum.MANUAL, ShutterModeEnum.AUTO, 5, 6.0d, new ShutterSpeedBean(1, 2), 1.0d, WhiteBalanceEnum.CLOUDY, 3, 0, 1024, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public ProfessionalParamInfoBean fromJsonStr2(@NotNull String str) {
        return (ProfessionalParamInfoBean) n0.a(str, "str", str, ProfessionalParamInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ProfessionalParamInfoBean professionalParamInfoBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(professionalParamInfoBean, "bean");
        CameraMessage.CameraSpecialParametersReportNtfy.Builder builderNewBuilder = CameraMessage.CameraSpecialParametersReportNtfy.newBuilder();
        builderNewBuilder.setCameraId(professionalParamInfoBean.getCameraID());
        builderNewBuilder.setIsoMode(CameraDefine.CAMERA_ISO_MODE_TYPE.forNumber(professionalParamInfoBean.getIsoMode().getValue()));
        builderNewBuilder.setApertureMode(CameraDefine.CAMERA_APERTURE_MODE_TYPE.forNumber(professionalParamInfoBean.getApertureMode().getValue()));
        builderNewBuilder.setShutterMode(CameraDefine.CAMERA_SHUTTER_MODE_TYPE.forNumber(professionalParamInfoBean.getShutterMode().getValue()));
        builderNewBuilder.setIsoValue(professionalParamInfoBean.getIsoValue());
        builderNewBuilder.setApertureValue(professionalParamInfoBean.getApertureValue());
        ShutterSpeedBean shutterSpeed = professionalParamInfoBean.getShutterSpeed();
        if (shutterSpeed != null) {
            CameraMessage.CameraShutterSpeedInfo.Builder builderNewBuilder2 = CameraMessage.CameraShutterSpeedInfo.newBuilder();
            builderNewBuilder2.setNumerator(shutterSpeed.getNumerator());
            builderNewBuilder2.setDenominator(shutterSpeed.getDenominator());
            builderNewBuilder.setShutterSpeed(builderNewBuilder2.m2647build());
        }
        builderNewBuilder.setExposureValue(professionalParamInfoBean.getExposureValue());
        builderNewBuilder.setWhiteMode(CameraDefine.CAMERA_WHITE_BALANCE_TYPE.forNumber(professionalParamInfoBean.getWhiteMode().getValue()));
        builderNewBuilder.setColorTemperature(professionalParamInfoBean.getColorTemperature());
        builderNewBuilder.setZoomValue(professionalParamInfoBean.getZoomValue());
        CameraMessage.CameraSpecialParametersReportNtfy cameraSpecialParametersReportNtfyM2694build = builderNewBuilder.m2694build();
        if (cameraSpecialParametersReportNtfyM2694build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraSpecialParametersReportNtfyM2694build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ProfessionalParamInfoBean unpack2(@Nullable Any any) {
        CameraMessage.CameraSpecialParametersReportNtfy cameraSpecialParametersReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraSpecialParametersReportNtfy.class);
        if (cameraSpecialParametersReportNtfyUnpackMessage == null) {
            return null;
        }
        ProfessionalParamInfoBean professionalParamInfoBean = new ProfessionalParamInfoBean(0, null, null, null, 0, 0.0d, null, 0.0d, null, 0, 0, 2047, null);
        professionalParamInfoBean.setCameraID(cameraSpecialParametersReportNtfyUnpackMessage.getCameraId());
        professionalParamInfoBean.setIsoMode(ISOModeEnum.Companion.findEnum(cameraSpecialParametersReportNtfyUnpackMessage.getIsoMode().getNumber()));
        professionalParamInfoBean.setApertureMode(ApertureModeEnum.Companion.findEnum(cameraSpecialParametersReportNtfyUnpackMessage.getApertureMode().getNumber()));
        professionalParamInfoBean.setShutterMode(ShutterModeEnum.Companion.findEnum(cameraSpecialParametersReportNtfyUnpackMessage.getShutterMode().getNumber()));
        professionalParamInfoBean.setIsoValue(cameraSpecialParametersReportNtfyUnpackMessage.getIsoValue());
        professionalParamInfoBean.setApertureValue(cameraSpecialParametersReportNtfyUnpackMessage.getApertureValue());
        CameraMessage.CameraShutterSpeedInfo shutterSpeed = cameraSpecialParametersReportNtfyUnpackMessage.getShutterSpeed();
        if (shutterSpeed != null) {
            professionalParamInfoBean.setShutterSpeed(new ShutterSpeedBean(shutterSpeed.getNumerator(), shutterSpeed.getDenominator()));
        }
        professionalParamInfoBean.setExposureValue(cameraSpecialParametersReportNtfyUnpackMessage.getExposureValue());
        professionalParamInfoBean.setWhiteMode(WhiteBalanceEnum.Companion.findEnum(cameraSpecialParametersReportNtfyUnpackMessage.getWhiteMode().getNumber()));
        professionalParamInfoBean.setColorTemperature(cameraSpecialParametersReportNtfyUnpackMessage.getColorTemperature());
        professionalParamInfoBean.setZoomValue(cameraSpecialParametersReportNtfyUnpackMessage.getZoomValue());
        return professionalParamInfoBean;
    }
}
