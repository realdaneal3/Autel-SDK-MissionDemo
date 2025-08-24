package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraBaseParamBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraRecordPivInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CardStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DefogBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.FocusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ImageStyleBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalEnhanceBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalImageBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalIsothermBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.WatermarkBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AFLensFocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CardStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.FocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ImageStyleEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.IsothermEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ResistanceBlinkEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalColorEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalGainEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalImageModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoStandardEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraBaseParamConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraBaseParamBean;", "Lautel/protocol/CameraMessage$CameraBaseParam;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraBaseParamConvert.class */
public final class CameraBaseParamConvert extends IAutelConverter<CameraBaseParamBean, CameraMessage.CameraBaseParam> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        CardStatusBean cardStatusBean = new CardStatusBean(CardStatusEnum.FORMATTING, 2L, 3L, 5L, 6L);
        CardStatusBean cardStatusBean2 = new CardStatusBean(CardStatusEnum.FULL, 12L, 13L, 15L, 16L);
        WatermarkBean watermarkBean = new WatermarkBean(1000, true, "124");
        CameraRecordPivInfoBean cameraRecordPivInfoBean = new CameraRecordPivInfoBean(true, 10);
        ImageStyleBean imageStyleBean = new ImageStyleBean(ImageStyleEnum.CONTRAST, 1, 1, 2, 3, 1);
        DefogBean defogBean = new DefogBean(true, DefogEnum.DEFOG_MID);
        ThermalImageBean thermalImageBean = new ThermalImageBean(ThermalImageModeEnum.AUTO2, 20, 22);
        ThermalEnhanceBean thermalEnhanceBean = new ThermalEnhanceBean(true, 6);
        ThermalIsothermBean thermalIsothermBean = new ThermalIsothermBean(IsothermEnum.CUSTOMIZE, 2, 3);
        FocusInfoBean focusInfoBean = new FocusInfoBean(FocusModeEnum.MF, AFLensFocusModeEnum.SPOT, 3, 4, 4, true, true);
        CameraBaseParamBean cameraBaseParamBean = new CameraBaseParamBean(null, null, null, null, false, null, null, 0, 0, 0, null, null, false, null, null, null, false, null, null, null, null, null, null, null, false, null, null, 0, 268435455, null);
        cameraBaseParamBean.setStorageType(StorageTypeEnum.EMMC);
        cameraBaseParamBean.setSdStatus(cardStatusBean);
        cameraBaseParamBean.setMmcStatus(cardStatusBean2);
        cameraBaseParamBean.setWaterMark(watermarkBean);
        cameraBaseParamBean.setResolution(PhotoResolutionEnum.PR_4096_3072);
        cameraBaseParamBean.setBurstCount(10);
        cameraBaseParamBean.setInterval(5);
        cameraBaseParamBean.setAebCount(2);
        cameraBaseParamBean.setPivStatus(cameraRecordPivInfoBean);
        cameraBaseParamBean.setFileFormat(VideoFormatEnum.MP4);
        cameraBaseParamBean.setEnableSubtitle(true);
        cameraBaseParamBean.setResolutionInfo(new VideoResolutionBean(VideoResolutionEnum.VR_1920_1080, 30));
        cameraBaseParamBean.setEncoding(VideoCompressStandardEnum.H265);
        cameraBaseParamBean.setImageStyleInfo(imageStyleBean);
        cameraBaseParamBean.setAeLock(true);
        cameraBaseParamBean.setDehazeInfo(defogBean);
        cameraBaseParamBean.setVideoStandard(VideoStandardEnum.PAL);
        cameraBaseParamBean.setAntiFlicker(ResistanceBlinkEnum.TYPE_60HZ);
        cameraBaseParamBean.setIrImageModeInfo(thermalImageBean);
        cameraBaseParamBean.setIrEnhanceInfo(thermalEnhanceBean);
        cameraBaseParamBean.setIrIsoThermInfo(thermalIsothermBean);
        cameraBaseParamBean.setHdrStatus(true);
        cameraBaseParamBean.setPicType(PhotoFormatEnum.JPGDNG);
        cameraBaseParamBean.setFocusInfo(focusInfoBean);
        cameraBaseParamBean.setColor(ThermalColorEnum.ARCTIC);
        cameraBaseParamBean.setIrNr(true);
        cameraBaseParamBean.setGain(ThermalGainEnum.HIGH);
        cameraBaseParamBean.setIrTempEmit(10);
        String json = new Gson().toJson(cameraBaseParamBean);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(baseParamBean)");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public CameraBaseParamBean fromJsonStr2(@NotNull String str) {
        return (CameraBaseParamBean) n0.a(str, "str", str, CameraBaseParamBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CameraBaseParamBean cameraBaseParamBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cameraBaseParamBean, "bean");
        CameraMessage.CameraBaseParam.Builder builderNewBuilder = CameraMessage.CameraBaseParam.newBuilder();
        ReflectUtil reflectUtil = ReflectUtil.INSTANCE;
        reflectUtil.evaluationToProto(cameraBaseParamBean, builderNewBuilder, cameraBaseParamBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraPhotoResolutionInfo.Builder builderNewBuilder2 = CameraMessage.CameraPhotoResolutionInfo.newBuilder();
        builderNewBuilder2.setWidth(cameraBaseParamBean.getResolution().getWidth());
        builderNewBuilder2.setHight(cameraBaseParamBean.getResolution().getHeight());
        builderNewBuilder.setResolution(builderNewBuilder2.m2177build());
        CardStatusBean sdStatus = cameraBaseParamBean.getSdStatus();
        if (sdStatus != null) {
            CameraMessage.CameraStorageStatus.Builder builderNewBuilder3 = CameraMessage.CameraStorageStatus.newBuilder();
            reflectUtil.evaluationToProto(sdStatus, builderNewBuilder3, CardStatusBean.class, builderNewBuilder3.getClass());
            builderNewBuilder.setSdStatus(builderNewBuilder3.m2835build());
        }
        CardStatusBean mmcStatus = cameraBaseParamBean.getMmcStatus();
        if (mmcStatus != null) {
            CameraMessage.CameraStorageStatus.Builder builderNewBuilder4 = CameraMessage.CameraStorageStatus.newBuilder();
            reflectUtil.evaluationToProto(mmcStatus, builderNewBuilder4, CardStatusBean.class, builderNewBuilder4.getClass());
            builderNewBuilder.setMmcStatus(builderNewBuilder4.m2835build());
        }
        WatermarkBean waterMark = cameraBaseParamBean.getWaterMark();
        if (waterMark != null) {
            CameraMessage.CameraWaterMarkInfo.Builder builderNewBuilder5 = CameraMessage.CameraWaterMarkInfo.newBuilder();
            builderNewBuilder5.setEnableTime(waterMark.getEnableTime());
            builderNewBuilder5.setEnableCustom(waterMark.getEnableCustom() ? 1 : 0);
            String custom = waterMark.getCustom();
            if (custom != null) {
                builderNewBuilder5.setCustom(custom);
            }
            builderNewBuilder.setWaterMark(builderNewBuilder5.m3446build());
        }
        PhotoResolutionEnum resolution = cameraBaseParamBean.getResolution();
        CameraMessage.CameraPhotoResolutionInfo.Builder builderNewBuilder6 = CameraMessage.CameraPhotoResolutionInfo.newBuilder();
        builderNewBuilder6.setWidth(resolution.getWidth());
        builderNewBuilder6.setHight(resolution.getHeight());
        builderNewBuilder.setResolution(builderNewBuilder6.m2177build());
        CameraRecordPivInfoBean pivStatus = cameraBaseParamBean.getPivStatus();
        if (pivStatus != null) {
            CameraMessage.CameraRecordPivInfo.Builder builderNewBuilder7 = CameraMessage.CameraRecordPivInfo.newBuilder();
            reflectUtil.evaluationToProto(pivStatus, builderNewBuilder7, CameraRecordPivInfoBean.class, builderNewBuilder7.getClass());
            builderNewBuilder.setPivStatus(builderNewBuilder7.m2318build());
        }
        VideoResolutionBean resolutionInfo = cameraBaseParamBean.getResolutionInfo();
        if (resolutionInfo != null) {
            CameraMessage.CameraVideoResolutionInfo.Builder builderNewBuilder8 = CameraMessage.CameraVideoResolutionInfo.newBuilder();
            builderNewBuilder8.setWidth(resolutionInfo.getVideoResolutionEnum().getWidth());
            builderNewBuilder8.setHight(resolutionInfo.getVideoResolutionEnum().getHeight());
            builderNewBuilder8.setFps(resolutionInfo.getFps());
            builderNewBuilder.setResolutionInfo(builderNewBuilder8.m3352build());
        }
        ImageStyleBean imageStyleInfo = cameraBaseParamBean.getImageStyleInfo();
        if (imageStyleInfo != null) {
            CameraMessage.CameraImageStyleInfo.Builder builderNewBuilder9 = CameraMessage.CameraImageStyleInfo.newBuilder();
            reflectUtil.evaluationToProto(imageStyleInfo, builderNewBuilder9, ImageStyleBean.class, builderNewBuilder9.getClass());
            builderNewBuilder.setImageStyleInfo(builderNewBuilder9.m1707build());
        }
        DefogBean dehazeInfo = cameraBaseParamBean.getDehazeInfo();
        if (dehazeInfo != null) {
            CameraMessage.CameraDehazeInfo.Builder builderNewBuilder10 = CameraMessage.CameraDehazeInfo.newBuilder();
            builderNewBuilder10.setEnable(dehazeInfo.getEnable());
            builderNewBuilder10.setStrength(dehazeInfo.getStrength().getValue());
            builderNewBuilder.setDehazeInfo(builderNewBuilder10.m1378build());
        }
        ThermalImageBean irImageModeInfo = cameraBaseParamBean.getIrImageModeInfo();
        if (irImageModeInfo != null) {
            CameraMessage.CameraIrImageModeInfo.Builder builderNewBuilder11 = CameraMessage.CameraIrImageModeInfo.newBuilder();
            reflectUtil.evaluationToProto(irImageModeInfo, builderNewBuilder11, ThermalImageBean.class, builderNewBuilder11.getClass());
            builderNewBuilder.setIrImageModeInfo(builderNewBuilder11.m1801build());
        }
        ThermalEnhanceBean irEnhanceInfo = cameraBaseParamBean.getIrEnhanceInfo();
        if (irEnhanceInfo != null) {
            CameraMessage.CameraIrEnhanceInfo.Builder builderNewBuilder12 = CameraMessage.CameraIrEnhanceInfo.newBuilder();
            builderNewBuilder12.setEnable(irEnhanceInfo.getEnable() ? 1 : 0);
            builderNewBuilder12.setStrength(irEnhanceInfo.getStrength());
            builderNewBuilder.setIrEnhanceInfo(builderNewBuilder12.m1754build());
        }
        ThermalIsothermBean irIsoThermInfo = cameraBaseParamBean.getIrIsoThermInfo();
        if (irIsoThermInfo != null) {
            CameraMessage.CameraIrIsoThermInfo.Builder builderNewBuilder13 = CameraMessage.CameraIrIsoThermInfo.newBuilder();
            reflectUtil.evaluationToProto(irIsoThermInfo, builderNewBuilder13, ThermalIsothermBean.class, builderNewBuilder13.getClass());
            builderNewBuilder.setIrIsoThermInfo(builderNewBuilder13.m1848build());
        }
        FocusInfoBean focusInfo = cameraBaseParamBean.getFocusInfo();
        if (focusInfo != null) {
            CameraMessage.CameraFocusInfo.Builder builderNewBuilder14 = CameraMessage.CameraFocusInfo.newBuilder();
            reflectUtil.evaluationToProto(focusInfo, builderNewBuilder14, FocusInfoBean.class, builderNewBuilder14.getClass());
            builderNewBuilder.setFocusInfo(builderNewBuilder14.m1660build());
        }
        CameraMessage.CameraBaseParam cameraBaseParamM1331build = builderNewBuilder.m1331build();
        if (cameraBaseParamM1331build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraBaseParamM1331build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraBaseParamBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraBaseParamBean cameraBaseParamBean;
        CameraMessage.CameraBaseParam cameraBaseParamUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraBaseParam.class);
        if (cameraBaseParamUnpackMessage == null) {
            cameraBaseParamBean = null;
        } else {
            CameraBaseParamBean cameraBaseParamBean2 = new CameraBaseParamBean(null, null, null, null, false, null, null, 0, 0, 0, null, null, false, null, null, null, false, null, null, null, null, null, null, null, false, null, null, 0, 268435455, null);
            ReflectUtil reflectUtil = ReflectUtil.INSTANCE;
            reflectUtil.evaluationFromProto(cameraBaseParamBean2, cameraBaseParamUnpackMessage, CameraBaseParamBean.class, CameraMessage.CameraBaseParam.class);
            CameraMessage.CameraStorageStatus sdStatus = cameraBaseParamUnpackMessage.getSdStatus();
            if (sdStatus != null) {
                CardStatusBean cardStatusBean = new CardStatusBean(null, 0L, 0L, 0L, 0L, 31, null);
                cameraBaseParamBean2.setSdStatus(cardStatusBean);
                reflectUtil.evaluationFromProto(cardStatusBean, sdStatus, CardStatusBean.class, CameraMessage.CameraStorageStatus.class);
            }
            CameraMessage.CameraStorageStatus mmcStatus = cameraBaseParamUnpackMessage.getMmcStatus();
            if (mmcStatus != null) {
                CardStatusBean cardStatusBean2 = new CardStatusBean(null, 0L, 0L, 0L, 0L, 31, null);
                cameraBaseParamBean2.setMmcStatus(cardStatusBean2);
                reflectUtil.evaluationFromProto(cardStatusBean2, mmcStatus, CardStatusBean.class, CameraMessage.CameraStorageStatus.class);
            }
            CameraMessage.CameraWaterMarkInfo waterMark = cameraBaseParamUnpackMessage.getWaterMark();
            if (waterMark != null) {
                WatermarkBean watermarkBean = new WatermarkBean(0, false, null, 7, null);
                watermarkBean.setEnableTime(waterMark.getEnableTime());
                watermarkBean.setEnableCustom(waterMark.getEnableCustom() == 1);
                watermarkBean.setCustom(waterMark.getCustom());
                cameraBaseParamBean2.setWaterMark(watermarkBean);
            }
            CameraMessage.CameraPhotoResolutionInfo resolution = cameraBaseParamUnpackMessage.getResolution();
            if (resolution != null) {
                cameraBaseParamBean2.setResolution(PhotoResolutionEnum.Companion.find(resolution.getWidth(), resolution.getHight()));
            }
            CameraMessage.CameraRecordPivInfo pivStatus = cameraBaseParamUnpackMessage.getPivStatus();
            if (pivStatus != null) {
                CameraRecordPivInfoBean cameraRecordPivInfoBean = new CameraRecordPivInfoBean(false, 0, 3, null);
                cameraBaseParamBean2.setPivStatus(cameraRecordPivInfoBean);
                reflectUtil.evaluationFromProto(cameraRecordPivInfoBean, pivStatus, CameraRecordPivInfoBean.class, CameraMessage.CameraRecordPivInfo.class);
            }
            CameraMessage.CameraVideoResolutionInfo resolutionInfo = cameraBaseParamUnpackMessage.getResolutionInfo();
            if (resolutionInfo != null) {
                cameraBaseParamBean2.setResolutionInfo(new VideoResolutionBean(VideoResolutionEnum.Companion.findEnum(resolutionInfo.getWidth(), resolutionInfo.getHight()), resolutionInfo.getFps()));
            }
            CameraMessage.CameraImageStyleInfo imageStyleInfo = cameraBaseParamUnpackMessage.getImageStyleInfo();
            if (imageStyleInfo != null) {
                ImageStyleBean imageStyleBean = new ImageStyleBean(null, 0, 0, 0, 0, 0, 63, null);
                cameraBaseParamBean2.setImageStyleInfo(imageStyleBean);
                reflectUtil.evaluationFromProto(imageStyleBean, imageStyleInfo, ImageStyleBean.class, CameraMessage.CameraImageStyleInfo.class);
            }
            CameraMessage.CameraDehazeInfo dehazeInfo = cameraBaseParamUnpackMessage.getDehazeInfo();
            if (dehazeInfo != null) {
                DefogBean defogBean = new DefogBean(false, null, 3, null);
                defogBean.setEnable(dehazeInfo.getEnable());
                defogBean.setStrength(DefogEnum.Companion.find(dehazeInfo.getStrength()));
                cameraBaseParamBean2.setDehazeInfo(defogBean);
            }
            CameraMessage.CameraIrImageModeInfo irImageModeInfo = cameraBaseParamUnpackMessage.getIrImageModeInfo();
            if (irImageModeInfo != null) {
                ThermalImageBean thermalImageBean = new ThermalImageBean(null, 0, 0, 7, null);
                cameraBaseParamBean2.setIrImageModeInfo(thermalImageBean);
                reflectUtil.evaluationFromProto(thermalImageBean, irImageModeInfo, ThermalImageBean.class, CameraMessage.CameraIrImageModeInfo.class);
            }
            CameraMessage.CameraIrEnhanceInfo irEnhanceInfo = cameraBaseParamUnpackMessage.getIrEnhanceInfo();
            if (irEnhanceInfo != null) {
                ThermalEnhanceBean thermalEnhanceBean = new ThermalEnhanceBean(false, 0, 3, null);
                thermalEnhanceBean.setEnable(irEnhanceInfo.getEnable() == 1);
                thermalEnhanceBean.setStrength(irEnhanceInfo.getStrength());
                cameraBaseParamBean2.setIrEnhanceInfo(thermalEnhanceBean);
            }
            CameraMessage.CameraIrIsoThermInfo irIsoThermInfo = cameraBaseParamUnpackMessage.getIrIsoThermInfo();
            if (irIsoThermInfo != null) {
                ThermalIsothermBean thermalIsothermBean = new ThermalIsothermBean(null, 0, 0, 7, null);
                cameraBaseParamBean2.setIrIsoThermInfo(thermalIsothermBean);
                reflectUtil.evaluationFromProto(thermalIsothermBean, irIsoThermInfo, ThermalIsothermBean.class, CameraMessage.CameraIrIsoThermInfo.class);
            }
            CameraMessage.CameraFocusInfo focusInfo = cameraBaseParamUnpackMessage.getFocusInfo();
            if (focusInfo != null) {
                FocusInfoBean focusInfoBean = new FocusInfoBean(null, null, 0, 0, 0, false, false, 127, null);
                cameraBaseParamBean2.setFocusInfo(focusInfoBean);
                reflectUtil.evaluationFromProto(focusInfoBean, focusInfo, FocusInfoBean.class, CameraMessage.CameraFocusInfo.class);
            }
            cameraBaseParamBean = cameraBaseParamBean2;
        }
        return cameraBaseParamBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
