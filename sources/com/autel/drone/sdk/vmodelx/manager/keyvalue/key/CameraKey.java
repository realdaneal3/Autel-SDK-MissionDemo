package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelDoubleConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelStringConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.AFMeterModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.AFStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.AntiflickerConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ApertureModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraAFAEStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraBaseParamConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraEisReportConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraEncryptProgressReportConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraEncryptSetConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraGearConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraModeSwitchConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraPreviewConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraTransferInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraVideoPhotoStorageGetConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraVideoPhotoStorageSetConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraWorkModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraWorkModeTakePhotoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.CameraWorkModeVideoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.DefogConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.DelayShotStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.DeviceInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.DisplayModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.FocusInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.FocusModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ISOModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ImageColorConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ImageStyleConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ImageStyleTypeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.InfraredCameraTempInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.IrImageModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.IrTempModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.MeteringPointConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.MissionRecordWaypointConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.MotionDelayShotStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.PanoramaStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ParameterPointConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ParameterRectConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.PatternModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.PhotoExposureConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.PhotoFileFormatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.PhotoFileInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ProfessionalParamInfoBeanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ROIConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordFileInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordPacketConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordParamConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordPivConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordResolutionConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.RecordStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ShutterModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ShutterSpeedConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.StorageStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.StorageStatusInfoBeanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.StorageTypeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.TakePhotoParamConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.TakePhotoResolutionConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.TakePhotoStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.TempAlarmConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalColorConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalEnhanceConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalGainConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalImageConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalIsothermConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalTempAlarmConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.ThermalTempAttrConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.VideoEncodeFormatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.VideoEncoderConfigConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.VideoFileFormatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.VideoSourceConfigConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.WatermarkConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.WhiteBalanceConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.WhiteBalanceTypeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraAFAEStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraBaseParamBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraEisReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraEncryptProgressReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraEncryptSetBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraModeSwitchBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraRecordPivInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraTransferInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraVideoPhotoStorageBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraVideoPhotoStorageListBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraWorkModeInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CardStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DefogBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DelayShotStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DeviceInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.FocusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ImageStyleBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.InfraredCameraTempInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.MeteringPointBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.MissionRecordWaypointBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.MotionDelayShotBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PanoramaStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ParameterPointBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ParameterRectBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoFileInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ProfessionalParamInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ROIBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordFileInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordPacketBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordParametersBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.RecordStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ShutterSpeedBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.StorageStatusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TakePhotoParametersBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TakePhotoStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TempAlarmBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalEnhanceBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalImageBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalIsothermBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalTempAlarmBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalTempAttrBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoEncoderConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoSourceConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.WatermarkBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.WhiteBalanceBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AFLensFocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AFStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AntiflickerEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ApertureModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraGearEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraPreviewResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.DisplayModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ExposureEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.FocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ISOModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ImageColorEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ImageStyleEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PatternModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ShutterModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TemperatureModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalColorEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalGainEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalImageModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u008e\u0005\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\b\n��\u001a\u0004\b \u0010\u0007R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004¢\u0006\b\n��\u001a\u0004\b*\u0010\u0007R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n��\u001a\u0004\b-\u0010\u0007R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0004¢\u0006\b\n��\u001a\u0004\b4\u0010\u0007R\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\b\n��\u001a\u0004\b8\u00109R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u0004¢\u0006\b\n��\u001a\u0004\b<\u0010\u0007R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u0004¢\u0006\b\n��\u001a\u0004\b?\u0010\u0007R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bA\u0010\u0007R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bC\u0010\u0007R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bE\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bG\u0010\u0007R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bI\u0010\u0007R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0004¢\u0006\b\n��\u001a\u0004\bL\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bN\u0010\u0007R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bP\u0010\u0007R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bR\u0010\u0007R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bT\u0010\u0007R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u0004¢\u0006\b\n��\u001a\u0004\bW\u0010\u0007R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bY\u0010\u0007R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b[\u0010\u0007R\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\b]\u0010\u0007R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u0004¢\u0006\b\n��\u001a\u0004\b`\u0010\u0007R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020_0\u0004¢\u0006\b\n��\u001a\u0004\bb\u0010\u0007R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u0004¢\u0006\b\n��\u001a\u0004\be\u0010\u0007R\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020g0\u0004¢\u0006\b\n��\u001a\u0004\bh\u0010\u0007R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bj\u0010\u0007R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bl\u0010\u0007R\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bn\u0010\u0007R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020p0\u0004¢\u0006\b\n��\u001a\u0004\bq\u0010\u0007R\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u0004¢\u0006\b\n��\u001a\u0004\bt\u0010\u0007R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bv\u0010\u0007R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\bx\u0010\u0007R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020z0\u0004¢\u0006\b\n��\u001a\u0004\b{\u0010\u0007R\u001d\u0010|\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\b\n��\u001a\u0004\b}\u00109R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n��\u001a\u0004\b\u007f\u0010\u0007R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b\u0081\u0001\u0010\u0007R\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b\u0083\u0001\u0010\u0007R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b\u0085\u0001\u0010\u0007R\u001f\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b\u0087\u0001\u00109R\u0019\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\t\n��\u001a\u0005\b\u0089\u0001\u0010\u0007R\u0019\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\t\n��\u001a\u0005\b\u008b\u0001\u0010\u0007R\u001a\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010\u0004¢\u0006\t\n��\u001a\u0005\b\u008e\u0001\u0010\u0007R\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b\u0090\u0001\u0010\u0007R\u001a\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\u0004¢\u0006\t\n��\u001a\u0005\b\u0093\u0001\u0010\u0007R\u001a\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u0004¢\u0006\t\n��\u001a\u0005\b\u0096\u0001\u0010\u0007R\u0019\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b\u0098\u0001\u0010\u0007R\u0019\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b\u009a\u0001\u0010\u0007R \u0010\u009b\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009c\u0001\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b\u009d\u0001\u00109R\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b\u009f\u0001\u0010\u0007R\u0019\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b¡\u0001\u0010\u0007R!\u0010¢\u0001\u001a\u0010\u0012\u0005\u0012\u00030£\u0001\u0012\u0005\u0012\u00030¤\u000106¢\u0006\t\n��\u001a\u0005\b¥\u0001\u00109R \u0010¦\u0001\u001a\u000f\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b§\u0001\u00109R\u0019\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b©\u0001\u0010\u0007R\u0019\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b«\u0001\u0010\u0007R\u0019\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b\u00ad\u0001\u0010\u0007R\u0019\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b¯\u0001\u0010\u0007R\u0019\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b±\u0001\u0010\u0007R\u001a\u0010²\u0001\u001a\t\u0012\u0005\u0012\u00030³\u00010\u0004¢\u0006\t\n��\u001a\u0005\b´\u0001\u0010\u0007R\u001a\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010\u0004¢\u0006\t\n��\u001a\u0005\b·\u0001\u0010\u0007R\u001a\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u0004¢\u0006\t\n��\u001a\u0005\bº\u0001\u0010\u0007R\u001a\u0010»\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010\u0004¢\u0006\t\n��\u001a\u0005\b½\u0001\u0010\u0007R\u001a\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030¿\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÀ\u0001\u0010\u0007R\u001a\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030Â\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÃ\u0001\u0010\u0007R\u0019\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bÅ\u0001\u0010\u0007R\u001a\u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÈ\u0001\u0010\u0007R\u001a\u0010É\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010\u0004¢\u0006\t\n��\u001a\u0005\bË\u0001\u0010\u0007R\u001a\u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030Í\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÎ\u0001\u0010\u0007R\u001f\u0010Ï\u0001\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\bÐ\u0001\u00109R\u001f\u0010Ñ\u0001\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\bÒ\u0001\u00109R\u001a\u0010Ó\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÕ\u0001\u0010\u0007R\u0019\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b×\u0001\u0010\u0007R\u0019\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\bÙ\u0001\u0010\u0007R\u001a\u0010Ú\u0001\u001a\t\u0012\u0005\u0012\u00030Û\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÜ\u0001\u0010\u0007R\u001a\u0010Ý\u0001\u001a\t\u0012\u0005\u0012\u00030Þ\u00010\u0004¢\u0006\t\n��\u001a\u0005\bß\u0001\u0010\u0007R\u0019\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\t\n��\u001a\u0005\bá\u0001\u0010\u0007R\u0019\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bã\u0001\u0010\u0007R\u001a\u0010ä\u0001\u001a\t\u0012\u0005\u0012\u00030å\u00010\u0004¢\u0006\t\n��\u001a\u0005\bæ\u0001\u0010\u0007R\u001a\u0010ç\u0001\u001a\t\u0012\u0005\u0012\u00030è\u00010\u0004¢\u0006\t\n��\u001a\u0005\bé\u0001\u0010\u0007R\u0019\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bë\u0001\u0010\u0007R\u0019\u0010ì\u0001\u001a\b\u0012\u0004\u0012\u00020;0\u0004¢\u0006\t\n��\u001a\u0005\bí\u0001\u0010\u0007R\u001a\u0010î\u0001\u001a\t\u0012\u0005\u0012\u00030ï\u00010\u0004¢\u0006\t\n��\u001a\u0005\bð\u0001\u0010\u0007R\u001a\u0010ñ\u0001\u001a\t\u0012\u0005\u0012\u00030ï\u00010\u0004¢\u0006\t\n��\u001a\u0005\bò\u0001\u0010\u0007R\u0019\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u00020;0\u0004¢\u0006\t\n��\u001a\u0005\bô\u0001\u0010\u0007R\u001a\u0010õ\u0001\u001a\t\u0012\u0005\u0012\u00030ö\u00010\u0004¢\u0006\t\n��\u001a\u0005\b÷\u0001\u0010\u0007R\u001a\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010\u0004¢\u0006\t\n��\u001a\u0005\bú\u0001\u0010\u0007R\u001a\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030ü\u00010\u0004¢\u0006\t\n��\u001a\u0005\bý\u0001\u0010\u0007R\u001a\u0010þ\u0001\u001a\t\u0012\u0005\u0012\u00030ÿ\u00010\u0004¢\u0006\t\n��\u001a\u0005\b\u0080\u0002\u0010\u0007R\u001a\u0010\u0081\u0002\u001a\t\u0012\u0005\u0012\u00030\u0082\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0083\u0002\u0010\u0007R\u001a\u0010\u0084\u0002\u001a\t\u0012\u0005\u0012\u00030\u0085\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0086\u0002\u0010\u0007R\u001a\u0010\u0087\u0002\u001a\t\u0012\u0005\u0012\u00030\u0088\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0089\u0002\u0010\u0007R\u001a\u0010\u008a\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u008c\u0002\u0010\u0007R\u001a\u0010\u008d\u0002\u001a\t\u0012\u0005\u0012\u00030\u008e\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u008f\u0002\u0010\u0007R\u001a\u0010\u0090\u0002\u001a\t\u0012\u0005\u0012\u00030\u0091\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0092\u0002\u0010\u0007R\u001a\u0010\u0093\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u0004¢\u0006\t\n��\u001a\u0005\b\u0094\u0002\u0010\u0007R\u001a\u0010\u0095\u0002\u001a\t\u0012\u0005\u0012\u00030\u0096\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0097\u0002\u0010\u0007R\u001a\u0010\u0098\u0002\u001a\t\u0012\u0005\u0012\u00030\u0099\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u009a\u0002\u0010\u0007R\u001a\u0010\u009b\u0002\u001a\t\u0012\u0005\u0012\u00030\u009c\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u009d\u0002\u0010\u0007R\u001a\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030\u009f\u00020\u0004¢\u0006\t\n��\u001a\u0005\b \u0002\u0010\u0007R\u001a\u0010¡\u0002\u001a\t\u0012\u0005\u0012\u00030¢\u00020\u0004¢\u0006\t\n��\u001a\u0005\b£\u0002\u0010\u0007R\u001a\u0010¤\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00020\u0004¢\u0006\t\n��\u001a\u0005\b¦\u0002\u0010\u0007R\u001a\u0010§\u0002\u001a\t\u0012\u0005\u0012\u00030¨\u00020\u0004¢\u0006\t\n��\u001a\u0005\b©\u0002\u0010\u0007R\u0019\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\b«\u0002\u0010\u0007R\u001a\u0010¬\u0002\u001a\t\u0012\u0005\u0012\u00030\u0091\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u00ad\u0002\u0010\u0007R\u001a\u0010®\u0002\u001a\t\u0012\u0005\u0012\u00030ï\u00010\u0004¢\u0006\t\n��\u001a\u0005\b¯\u0002\u0010\u0007R\u001a\u0010°\u0002\u001a\t\u0012\u0005\u0012\u00030±\u00020\u0004¢\u0006\t\n��\u001a\u0005\b²\u0002\u0010\u0007R\u001a\u0010³\u0002\u001a\t\u0012\u0005\u0012\u00030´\u00020\u0004¢\u0006\t\n��\u001a\u0005\bµ\u0002\u0010\u0007R\u0019\u0010¶\u0002\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b·\u0002\u0010\u0007R\u001f\u0010¸\u0002\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b¹\u0002\u00109R\u001f\u0010º\u0002\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b»\u0002\u00109R\u001f\u0010¼\u0002\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b½\u0002\u00109R\u001f\u0010¾\u0002\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706¢\u0006\t\n��\u001a\u0005\b¿\u0002\u00109R\u001a\u0010À\u0002\u001a\t\u0012\u0005\u0012\u00030ï\u00010\u0004¢\u0006\t\n��\u001a\u0005\bÁ\u0002\u0010\u0007R\u001a\u0010Â\u0002\u001a\t\u0012\u0005\u0012\u00030Ã\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÄ\u0002\u0010\u0007R\u001a\u0010Å\u0002\u001a\t\u0012\u0005\u0012\u00030Æ\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÇ\u0002\u0010\u0007R\u0019\u0010È\u0002\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bÉ\u0002\u0010\u0007R\u0019\u0010Ê\u0002\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bË\u0002\u0010\u0007R\u001a\u0010Ì\u0002\u001a\t\u0012\u0005\u0012\u00030Í\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÎ\u0002\u0010\u0007R\u001a\u0010Ï\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÐ\u0002\u0010\u0007R\u001a\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030Ò\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÓ\u0002\u0010\u0007R\u0019\u0010Ô\u0002\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bÕ\u0002\u0010\u0007R\u001a\u0010Ö\u0002\u001a\t\u0012\u0005\u0012\u00030×\u00020\u0004¢\u0006\t\n��\u001a\u0005\bØ\u0002\u0010\u0007R\u001a\u0010Ù\u0002\u001a\t\u0012\u0005\u0012\u00030Ú\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÛ\u0002\u0010\u0007R\u0019\u0010Ü\u0002\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n��\u001a\u0005\bÝ\u0002\u0010\u0007R\u001a\u0010Þ\u0002\u001a\t\u0012\u0005\u0012\u00030ß\u00020\u0004¢\u0006\t\n��\u001a\u0005\bà\u0002\u0010\u0007R\u001a\u0010á\u0002\u001a\t\u0012\u0005\u0012\u00030â\u00020\u0004¢\u0006\t\n��\u001a\u0005\bã\u0002\u0010\u0007R\u001a\u0010ä\u0002\u001a\t\u0012\u0005\u0012\u00030å\u00020\u0004¢\u0006\t\n��\u001a\u0005\bæ\u0002\u0010\u0007R\u001a\u0010ç\u0002\u001a\t\u0012\u0005\u0012\u00030è\u00020\u0004¢\u0006\t\n��\u001a\u0005\bé\u0002\u0010\u0007R\u0019\u0010ê\u0002\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\bë\u0002\u0010\u0007R\u001a\u0010ì\u0002\u001a\t\u0012\u0005\u0012\u00030í\u00020\u0004¢\u0006\t\n��\u001a\u0005\bî\u0002\u0010\u0007R\u001a\u0010ï\u0002\u001a\t\u0012\u0005\u0012\u00030ð\u00020\u0004¢\u0006\t\n��\u001a\u0005\bñ\u0002\u0010\u0007R\u001a\u0010ò\u0002\u001a\t\u0012\u0005\u0012\u00030ó\u00020\u0004¢\u0006\t\n��\u001a\u0005\bô\u0002\u0010\u0007R\u001a\u0010õ\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00020\u0004¢\u0006\t\n��\u001a\u0005\bö\u0002\u0010\u0007R\u001a\u0010÷\u0002\u001a\t\u0012\u0005\u0012\u00030ø\u00020\u0004¢\u0006\t\n��\u001a\u0005\bù\u0002\u0010\u0007R\u001a\u0010ú\u0002\u001a\t\u0012\u0005\u0012\u00030û\u00020\u0004¢\u0006\t\n��\u001a\u0005\bü\u0002\u0010\u0007R\u001a\u0010ý\u0002\u001a\t\u0012\u0005\u0012\u00030þ\u00020\u0004¢\u0006\t\n��\u001a\u0005\bÿ\u0002\u0010\u0007R\u001a\u0010\u0080\u0003\u001a\t\u0012\u0005\u0012\u00030þ\u00020\u0004¢\u0006\t\n��\u001a\u0005\b\u0081\u0003\u0010\u0007R\u0019\u0010\u0082\u0003\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n��\u001a\u0005\b\u0083\u0003\u0010\u0007R\u0010\u0010\u0084\u0003\u001a\u00030\u0085\u0003X\u0082\u0004¢\u0006\u0002\n��¨\u0006\u0086\u0003"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/CameraKey;", "", "()V", "KeyAELock", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getKeyAELock", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyAFMeterMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFLensFocusModeEnum;", "getKeyAFMeterMode", "KeyAFState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFStateEnum;", "getKeyAFState", "KeyAeAfStatusChange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;", "getKeyAeAfStatusChange", "KeyAeLockNtfy", "getKeyAeLockNtfy", "KeyApertureMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ApertureModeEnum;", "getKeyApertureMode", "KeyApertureSize", "", "getKeyApertureSize", "KeyCameraAFAssistFocusEnable", "getKeyCameraAFAssistFocusEnable", "KeyCameraAntiflicker", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AntiflickerEnum;", "getKeyCameraAntiflicker", "KeyCameraCapabilityVersion", "", "getKeyCameraCapabilityVersion", "KeyCameraDebugEvent", "", "getKeyCameraDebugEvent", "KeyCameraDehazeEnable", "getKeyCameraDehazeEnable", "KeyCameraDehazeStrength", "getKeyCameraDehazeStrength", "KeyCameraDeviceInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DeviceInfoBean;", "getKeyCameraDeviceInfo", "KeyCameraEisNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEisReportBean;", "getKeyCameraEisNtfy", "KeyCameraElectronicAntiShaking", "getKeyCameraElectronicAntiShaking", "KeyCameraEnable", "getKeyCameraEnable", "KeyCameraEncryptProgressReportNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptProgressReportBean;", "getKeyCameraEncryptProgressReportNtfy", "KeyCameraFfc", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Ljava/lang/Void;", "getKeyCameraFfc", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyCameraFocusSpotArea", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MeteringPointBean;", "getKeyCameraFocusSpotArea", "KeyCameraGear", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraGearEnum;", "getKeyCameraGear", "KeyCameraImageStyleBrightness", "getKeyCameraImageStyleBrightness", "KeyCameraImageStyleContrast", "getKeyCameraImageStyleContrast", "KeyCameraImageStyleHue", "getKeyCameraImageStyleHue", "KeyCameraImageStyleSaturation", "getKeyCameraImageStyleSaturation", "KeyCameraImageStyleSharpness", "getKeyCameraImageStyleSharpness", "KeyCameraImageStyleType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;", "getKeyCameraImageStyleType", "KeyCameraIrEnhanceEnable", "getKeyCameraIrEnhanceEnable", "KeyCameraIrEnhanceStrength", "getKeyCameraIrEnhanceStrength", "KeyCameraIrImageModeContrast", "getKeyCameraIrImageModeContrast", "KeyCameraIrImageModeLum", "getKeyCameraIrImageModeLum", "KeyCameraIrImageModeType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;", "getKeyCameraIrImageModeType", "KeyCameraIrTempAlarmColdthred", "getKeyCameraIrTempAlarmColdthred", "KeyCameraIrTempAlarmEnable", "getKeyCameraIrTempAlarmEnable", "KeyCameraIrTempAlarmHotthred", "getKeyCameraIrTempAlarmHotthred", "KeyCameraIrTempAttrLimitTemp", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ParameterRectBean;", "getKeyCameraIrTempAttrLimitTemp", "KeyCameraIrTempAttrRegion", "getKeyCameraIrTempAttrRegion", "KeyCameraIrTempAttrTouch", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ParameterPointBean;", "getKeyCameraIrTempAttrTouch", "KeyCameraIrTempAttrType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TemperatureModeEnum;", "getKeyCameraIrTempAttrType", "KeyCameraLinkageZoom", "getKeyCameraLinkageZoom", "KeyCameraMFAssistFocusEnable", "getKeyCameraMFAssistFocusEnable", "KeyCameraMFObjectDistance", "getKeyCameraMFObjectDistance", "KeyCameraMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraWorkModeInfoBean;", "getKeyCameraMode", "KeyCameraModeSwitch", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraModeSwitchBean;", "getKeyCameraModeSwitch", "KeyCameraPivEnable", "getKeyCameraPivEnable", "KeyCameraPivInterval", "getKeyCameraPivInterval", "KeyCameraPreviewResolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraPreviewResolutionEnum;", "getKeyCameraPreviewResolution", "KeyCameraReboot", "getKeyCameraReboot", "KeyCameraRecordDuration", "getKeyCameraRecordDuration", "KeyCameraRecordEnable", "getKeyCameraRecordEnable", "KeyCameraRecordFps", "getKeyCameraRecordFps", "KeyCameraRecordNumber", "getKeyCameraRecordNumber", "KeyCameraReset", "getKeyCameraReset", "KeyCameraSaveMapTaskName", "getKeyCameraSaveMapTaskName", "KeyCameraSaveMapUserDirName", "getKeyCameraSaveMapUserDirName", "KeyCameraStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;", "getKeyCameraStatus", "KeyCameraSubtitleKey", "getKeyCameraSubtitleKey", "KeyCameraTransferInfoNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraTransferInfoBean;", "getKeyCameraTransferInfoNtfy", "KeyCameraTransferPayLoadType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "getKeyCameraTransferPayLoadType", "KeyCameraTurnOffArmLight", "getKeyCameraTurnOffArmLight", "KeyCameraTypeEncryptEnable", "getKeyCameraTypeEncryptEnable", "KeyCameraTypeEncryptionKey", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptSetBean;", "getKeyCameraTypeEncryptionKey", "KeyCameraTypeXoomFixedFactor", "getKeyCameraTypeXoomFixedFactor", "KeyCameraUltraPixelEnable", "getKeyCameraUltraPixelEnable", "KeyCameraVideoPictureStorageTypeGet", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageListBean;", "getKeyCameraVideoPictureStorageTypeGet", "KeyCameraVideoPictureStorageTypeSet", "getKeyCameraVideoPictureStorageTypeSet", "KeyCameraVisualEnable", "getKeyCameraVisualEnable", "KeyCameraVisualTransfer", "getKeyCameraVisualTransfer", "KeyCameraWaterMarkSnEnable", "getKeyCameraWaterMarkSnEnable", "KeyCameraWatermarkGpsEnable", "getKeyCameraWatermarkGpsEnable", "KeyCameraWhiteBalanceColorTemp", "getKeyCameraWhiteBalanceColorTemp", "KeyCameraWhiteBalanceType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "getKeyCameraWhiteBalanceType", "KeyCameraWorkMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "getKeyCameraWorkMode", "KeyCameraWorkModeTakePhoto", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "getKeyCameraWorkModeTakePhoto", "KeyCameraWorkModeVideo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "getKeyCameraWorkModeVideo", "KeyDefog", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;", "getKeyDefog", "KeyDelayShotStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DelayShotStatusBean;", "getKeyDelayShotStatus", "KeyDisplayMode", "getKeyDisplayMode", "KeyDisplayModeSwitch", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/DisplayModeEnum;", "getKeyDisplayModeSwitch", "KeyFocusInfoMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/FocusModeEnum;", "getKeyFocusInfoMode", "KeyFocusNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;", "getKeyFocusNtfy", "KeyFormatMMC", "getKeyFormatMMC", "KeyFormatSDCard", "getKeyFormatSDCard", "KeyGetBaseParamMsg", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraBaseParamBean;", "getKeyGetBaseParamMsg", "KeyHDR", "getKeyHDR", "KeyHdrNtfy", "getKeyHdrNtfy", "KeyISOMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ISOModeEnum;", "getKeyISOMode", "KeyImageColor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageColorEnum;", "getKeyImageColor", "KeyImageExposure", "getKeyImageExposure", "KeyImageIso", "getKeyImageIso", "KeyImageStyle", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;", "getKeyImageStyle", "KeyInfraredCameraTempInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/InfraredCameraTempInfoBean;", "getKeyInfraredCameraTempInfo", "KeyIntervalShotStatus", "getKeyIntervalShotStatus", "KeyLocationMeterInfo", "getKeyLocationMeterInfo", "KeyMMCStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;", "getKeyMMCStatus", "KeyMMCStatusInfo", "getKeyMMCStatusInfo", "KeyMeteringPoint", "getKeyMeteringPoint", "KeyMissionRecordWaypoint", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean;", "getKeyMissionRecordWaypoint", "KeyMotionDelayShotStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MotionDelayShotBean;", "getKeyMotionDelayShotStatus", "KeyPanoramaStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PanoramaStatusBean;", "getKeyPanoramaStatus", "KeyPatternMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PatternModeEnum;", "getKeyPatternMode", "KeyPhotoExposure", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ExposureEnum;", "getKeyPhotoExposure", "KeyPhotoFileFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "getKeyPhotoFileFormat", "KeyPhotoFileInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoFileInfoBean;", "getKeyPhotoFileInfo", "KeyPhotoResolutionNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "getKeyPhotoResolutionNtfy", "KeyProfessionalParamInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "getKeyProfessionalParamInfo", "KeyROI", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ROIBean;", "getKeyROI", "KeyRecordFileEncodeFormat", "getKeyRecordFileEncodeFormat", "KeyRecordFileFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "getKeyRecordFileFormat", "KeyRecordFileInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordFileInfoBean;", "getKeyRecordFileInfo", "KeyRecordPacket", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordPacketBean;", "getKeyRecordPacket", "KeyRecordParameters", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordParametersBean;", "getKeyRecordParameters", "KeyRecordPiv", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;", "getKeyRecordPiv", "KeyRecordResolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "getKeyRecordResolution", "KeyRecordStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordStatusBean;", "getKeyRecordStatus", "KeyResetCameraState", "getKeyResetCameraState", "KeyRoiNtfy", "getKeyRoiNtfy", "KeySDCardStatus", "getKeySDCardStatus", "KeyShutterMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ShutterModeEnum;", "getKeyShutterMode", "KeyShutterSpeed", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;", "getKeyShutterSpeed", "KeySmoothZoom", "getKeySmoothZoom", "KeyStartRecord", "getKeyStartRecord", "KeyStartTakePhoto", "getKeyStartTakePhoto", "KeyStopRecord", "getKeyStopRecord", "KeyStopTakePhoto", "getKeyStopTakePhoto", "KeyStorageStatus", "getKeyStorageStatus", "KeyStorageStatusInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;", "getKeyStorageStatusInfo", "KeyStorageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "getKeyStorageType", "KeyTakePhotoAebCount", "getKeyTakePhotoAebCount", "KeyTakePhotoBustCount", "getKeyTakePhotoBustCount", "KeyTakePhotoParameters", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoParametersBean;", "getKeyTakePhotoParameters", "KeyTakePhotoResolution", "getKeyTakePhotoResolution", "KeyTakePhotoStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoStatusBean;", "getKeyTakePhotoStatus", "KeyTakePhotoTimeLapse", "getKeyTakePhotoTimeLapse", "KeyTempAlarm", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TempAlarmBean;", "getKeyTempAlarm", "KeyThermalColor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "getKeyThermalColor", "KeyThermalDenoising", "getKeyThermalDenoising", "KeyThermalEnhance", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;", "getKeyThermalEnhance", "KeyThermalGain", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalGainEnum;", "getKeyThermalGain", "KeyThermalIsotherm", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;", "getKeyThermalIsotherm", "KeyThermalMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;", "getKeyThermalMode", "KeyThermalRadiance", "getKeyThermalRadiance", "KeyThermalTemperature", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAttrBean;", "getKeyThermalTemperature", "KeyThermalTemperatureAlarm", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAlarmBean;", "getKeyThermalTemperatureAlarm", "KeyVideoEncoderConfig", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoEncoderConfigBean;", "getKeyVideoEncoderConfig", "KeyVideoResolutionNtfy", "getKeyVideoResolutionNtfy", "KeyVideoSourceConfig", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoSourceConfigBean;", "getKeyVideoSourceConfig", "KeyWatermark", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;", "getKeyWatermark", "KeyWhiteBalance", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WhiteBalanceBean;", "getKeyWhiteBalance", "KeyWhiteBalanceNtfy", "getKeyWhiteBalanceNtfy", "KeyZoomFactor", "getKeyZoomFactor", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/CameraKey.class */
public final class CameraKey {

    @NotNull
    public static final CameraKey INSTANCE = new CameraKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<DeviceInfoBean> KeyCameraDeviceInfo;

    @NotNull
    private static final AutelKeyInfo<StorageTypeEnum> KeyStorageType;

    @NotNull
    private static final AutelKeyInfo<CardStatusBean> KeyStorageStatus;

    @NotNull
    private static final AutelKeyInfo<CardStatusBean> KeyMMCStatus;

    @NotNull
    private static final AutelKeyInfo<VideoEncoderConfigBean> KeyVideoEncoderConfig;

    @NotNull
    private static final AutelKeyInfo<VideoSourceConfigBean> KeyVideoSourceConfig;

    @NotNull
    private static final AutelKeyInfo<CameraGearEnum> KeyCameraGear;

    @NotNull
    private static final AutelKeyInfo<CameraWorkModeInfoBean> KeyCameraMode;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyDisplayMode;

    @NotNull
    private static final AutelKeyInfo<TakePhotoParametersBean> KeyTakePhotoParameters;

    @NotNull
    private static final AutelKeyInfo<RecordParametersBean> KeyRecordParameters;

    @NotNull
    private static final AutelKeyInfo<MeteringPointBean> KeyMeteringPoint;

    @NotNull
    private static final AutelKeyInfo<ImageStyleBean> KeyImageStyle;

    @NotNull
    private static final AutelKeyInfo<WhiteBalanceBean> KeyWhiteBalance;

    @NotNull
    private static final AutelKeyInfo<ImageColorEnum> KeyImageColor;

    @NotNull
    private static final AutelKeyInfo<Double> KeyImageExposure;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyImageIso;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyAELock;

    @NotNull
    private static final AutelKeyInfo<ShutterSpeedBean> KeyShutterSpeed;

    @NotNull
    private static final AutelKeyInfo<ShutterModeEnum> KeyShutterMode;

    @NotNull
    private static final AutelKeyInfo<FocusModeEnum> KeyFocusInfoMode;

    @NotNull
    private static final AutelKeyInfo<AFLensFocusModeEnum> KeyAFMeterMode;

    @NotNull
    private static final AutelKeyInfo<MeteringPointBean> KeyCameraFocusSpotArea;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraMFObjectDistance;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraAFAssistFocusEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraMFAssistFocusEnable;

    @NotNull
    private static final AutelKeyInfo<Double> KeyApertureSize;

    @NotNull
    private static final AutelKeyInfo<ApertureModeEnum> KeyApertureMode;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyZoomFactor;

    @NotNull
    private static final AutelKeyInfo<PatternModeEnum> KeyPatternMode;

    @NotNull
    private static final AutelKeyInfo<CameraRecordPivInfoBean> KeyRecordPiv;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyHDR;

    @NotNull
    private static final AutelKeyInfo<DefogBean> KeyDefog;

    @NotNull
    private static final AutelKeyInfo<ROIBean> KeyROI;

    @NotNull
    private static final AutelKeyInfo<ISOModeEnum> KeyISOMode;

    @NotNull
    private static final AutelKeyInfo<RecordPacketBean> KeyRecordPacket;

    @NotNull
    private static final AutelKeyInfo<WatermarkBean> KeyWatermark;

    @NotNull
    private static final AutelKeyInfo<ThermalColorEnum> KeyThermalColor;

    @NotNull
    private static final AutelKeyInfo<ThermalImageBean> KeyThermalMode;

    @NotNull
    private static final AutelKeyInfo<ThermalEnhanceBean> KeyThermalEnhance;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyThermalDenoising;

    @NotNull
    private static final AutelKeyInfo<ThermalGainEnum> KeyThermalGain;

    @NotNull
    private static final AutelKeyInfo<ThermalIsothermBean> KeyThermalIsotherm;

    @NotNull
    private static final AutelKeyInfo<ThermalTempAttrBean> KeyThermalTemperature;

    @NotNull
    private static final AutelKeyInfo<ThermalTempAlarmBean> KeyThermalTemperatureAlarm;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyThermalRadiance;

    @NotNull
    private static final AutelKeyInfo<PhotoResolutionEnum> KeyTakePhotoResolution;

    @NotNull
    private static final AutelKeyInfo<VideoResolutionBean> KeyRecordResolution;

    @NotNull
    private static final AutelKeyInfo<PhotoFormatEnum> KeyPhotoFileFormat;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyTakePhotoAebCount;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyTakePhotoBustCount;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyTakePhotoTimeLapse;

    @NotNull
    private static final AutelKeyInfo<VideoFormatEnum> KeyRecordFileFormat;

    @NotNull
    private static final AutelKeyInfo<VideoCompressStandardEnum> KeyRecordFileEncodeFormat;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraSubtitleKey;

    @NotNull
    private static final AutelKeyInfo<CameraBaseParamBean> KeyGetBaseParamMsg;

    @NotNull
    private static final AutelKeyInfo<AntiflickerEnum> KeyCameraAntiflicker;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraTurnOffArmLight;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraLinkageZoom;

    @NotNull
    private static final AutelKeyInfo<Integer> KeySmoothZoom;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraVisualTransfer;

    @NotNull
    private static final AutelKeyInfo<CameraWorkModeEnum> KeyCameraWorkMode;

    @NotNull
    private static final AutelKeyInfo<TakePhotoModeEnum> KeyCameraWorkModeTakePhoto;

    @NotNull
    private static final AutelKeyInfo<RecordModeEnum> KeyCameraWorkModeVideo;

    @NotNull
    private static final AutelKeyInfo<ImageStyleEnum> KeyCameraImageStyleType;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraImageStyleBrightness;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraImageStyleContrast;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraImageStyleSaturation;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraImageStyleHue;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraImageStyleSharpness;

    @NotNull
    private static final AutelKeyInfo<WhiteBalanceEnum> KeyCameraWhiteBalanceType;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraWhiteBalanceColorTemp;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraPivEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraPivInterval;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraDehazeEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraDehazeStrength;

    @NotNull
    private static final AutelKeyInfo<ThermalImageModeEnum> KeyCameraIrImageModeType;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraIrImageModeContrast;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraIrImageModeLum;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraIrEnhanceEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraIrEnhanceStrength;

    @NotNull
    private static final AutelKeyInfo<TemperatureModeEnum> KeyCameraIrTempAttrType;

    @NotNull
    private static final AutelKeyInfo<ParameterPointBean> KeyCameraIrTempAttrTouch;

    @NotNull
    private static final AutelKeyInfo<ParameterRectBean> KeyCameraIrTempAttrRegion;

    @NotNull
    private static final AutelKeyInfo<ParameterRectBean> KeyCameraIrTempAttrLimitTemp;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraIrTempAlarmEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraIrTempAlarmHotthred;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraIrTempAlarmColdthred;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraElectronicAntiShaking;

    @NotNull
    private static final AutelKeyInfo<String> KeyCameraSaveMapTaskName;

    @NotNull
    private static final AutelKeyInfo<String> KeyCameraSaveMapUserDirName;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraTypeXoomFixedFactor;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraTypeEncryptEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraDebugEvent;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraRecordEnable;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraRecordFps;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraRecordDuration;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyCameraRecordNumber;

    @NotNull
    private static final AutelKeyInfo<String> KeyCameraCapabilityVersion;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraWatermarkGpsEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraWaterMarkSnEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraVisualEnable;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCameraUltraPixelEnable;

    @NotNull
    private static final AutelKeyInfo<VideoCompressStandardEnum> KeyCameraTransferPayLoadType;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCameraReboot;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyFormatSDCard;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyFormatMMC;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCameraReset;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStartTakePhoto;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStopTakePhoto;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStartRecord;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStopRecord;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCameraFfc;

    @NotNull
    private static final AutelActionKeyInfo<CameraVideoPhotoStorageBean, CameraVideoPhotoStorageListBean> KeyCameraVideoPictureStorageTypeGet;

    @NotNull
    private static final AutelActionKeyInfo<CameraVideoPhotoStorageListBean, Void> KeyCameraVideoPictureStorageTypeSet;

    @NotNull
    private static final AutelActionKeyInfo<CameraEncryptSetBean, Void> KeyCameraTypeEncryptionKey;

    @NotNull
    private static final AutelKeyInfo<CameraStatusBean> KeyCameraStatus;

    @NotNull
    private static final AutelKeyInfo<ProfessionalParamInfoBean> KeyProfessionalParamInfo;

    @NotNull
    private static final AutelKeyInfo<PhotoFileInfoBean> KeyPhotoFileInfo;

    @NotNull
    private static final AutelKeyInfo<TakePhotoStatusBean> KeyTakePhotoStatus;

    @NotNull
    private static final AutelKeyInfo<RecordStatusBean> KeyRecordStatus;

    @NotNull
    private static final AutelKeyInfo<RecordFileInfoBean> KeyRecordFileInfo;

    @NotNull
    private static final AutelKeyInfo<CardStatusBean> KeySDCardStatus;

    @NotNull
    private static final AutelKeyInfo<CardStatusBean> KeyMMCStatusInfo;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyIntervalShotStatus;

    @NotNull
    private static final AutelKeyInfo<PanoramaStatusBean> KeyPanoramaStatus;

    @NotNull
    private static final AutelKeyInfo<DelayShotStatusBean> KeyDelayShotStatus;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyResetCameraState;

    @NotNull
    private static final AutelKeyInfo<CameraAFAEStatusBean> KeyAeAfStatusChange;

    @NotNull
    private static final AutelKeyInfo<TempAlarmBean> KeyTempAlarm;

    @NotNull
    private static final AutelKeyInfo<MotionDelayShotBean> KeyMotionDelayShotStatus;

    @NotNull
    private static final AutelKeyInfo<ExposureEnum> KeyPhotoExposure;

    @NotNull
    private static final AutelKeyInfo<MissionRecordWaypointBean> KeyMissionRecordWaypoint;

    @NotNull
    private static final AutelKeyInfo<AFStateEnum> KeyAFState;

    @NotNull
    private static final AutelKeyInfo<CameraModeSwitchBean> KeyCameraModeSwitch;

    @NotNull
    private static final AutelKeyInfo<DisplayModeEnum> KeyDisplayModeSwitch;

    @NotNull
    private static final AutelKeyInfo<InfraredCameraTempInfoBean> KeyInfraredCameraTempInfo;

    @NotNull
    private static final AutelKeyInfo<StorageStatusInfoBean> KeyStorageStatusInfo;

    @NotNull
    private static final AutelKeyInfo<MeteringPointBean> KeyLocationMeterInfo;

    @NotNull
    private static final AutelKeyInfo<WhiteBalanceBean> KeyWhiteBalanceNtfy;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyAeLockNtfy;

    @NotNull
    private static final AutelKeyInfo<FocusInfoBean> KeyFocusNtfy;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyHdrNtfy;

    @NotNull
    private static final AutelKeyInfo<ROIBean> KeyRoiNtfy;

    @NotNull
    private static final AutelKeyInfo<PhotoResolutionEnum> KeyPhotoResolutionNtfy;

    @NotNull
    private static final AutelKeyInfo<VideoResolutionBean> KeyVideoResolutionNtfy;

    @NotNull
    private static final AutelKeyInfo<CameraEncryptProgressReportBean> KeyCameraEncryptProgressReportNtfy;

    @NotNull
    private static final AutelKeyInfo<CameraTransferInfoBean> KeyCameraTransferInfoNtfy;

    @NotNull
    private static final AutelKeyInfo<CameraEisReportBean> KeyCameraEisNtfy;

    @NotNull
    private static final AutelKeyInfo<CameraPreviewResolutionEnum> KeyCameraPreviewResolution;

    private CameraKey() {
    }

    static {
        ComponentType componentType = ComponentType.CAMERA;
        component = componentType;
        AutelKeyInfo<DeviceInfoBean> autelKeyInfoCanGet = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.DeviceInfo, new DeviceInfoConvert()).canGet(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanGet, "AutelKeyInfo(component.v…())\n        .canGet(true)");
        KeyCameraDeviceInfo = autelKeyInfoCanGet;
        KeyStorageType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.StorageType, new StorageTypeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        AutelKeyInfo<CardStatusBean> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.StorageStatus, new StorageStatusConvert()).canGet(true).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(component.v…Get(true).canListen(true)");
        KeyStorageStatus = autelKeyInfoCanListen;
        AutelKeyInfo<CardStatusBean> autelKeyInfoCanGet2 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.MMCStatus, new StorageStatusConvert()).canGet(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanGet2, "AutelKeyInfo(component.v…())\n        .canGet(true)");
        KeyMMCStatus = autelKeyInfoCanGet2;
        KeyVideoEncoderConfig = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.VideoEncoderConfig, new VideoEncoderConfigConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyVideoSourceConfig = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.VideoSourceConfig, new VideoSourceConfigConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraGear = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraGear, new CameraGearConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraMode, new CameraModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        AutelKeyInfo<Integer> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.DisplayMode, new AutelIntConvert()).canGet(true).canSet(true).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyDisplayMode = autelKeyInfoCanListen2;
        KeyTakePhotoParameters = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoParameters, new TakePhotoParamConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordParameters = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordParameters, new RecordParamConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyMeteringPoint = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.MeteringPoint, new MeteringPointConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyImageStyle = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ImageStyle, new ImageStyleConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyWhiteBalance = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.WhiteBalance, new WhiteBalanceConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyImageColor = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ImageColor, new ImageColorConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyImageExposure = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ImageExposure, new AutelDoubleConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyImageIso = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ImageIso, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyAELock = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.AELock, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyShutterSpeed = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ShutterSpeed, new ShutterSpeedConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyShutterMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ShutterMode, new ShutterModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyFocusInfoMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.FocusInfoMode, new FocusModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyAFMeterMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.AFMeterMode, new AFMeterModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraFocusSpotArea = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraFocusSpotArea, new MeteringPointConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraMFObjectDistance = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraMFObjectDistance, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraAFAssistFocusEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraAFAssistFocusEnable, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraMFAssistFocusEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraMFAssistFocusEnable, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyApertureSize = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ApertureSize, new AutelDoubleConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyApertureMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ApertureMode, new ApertureModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyZoomFactor = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ZoomFactor, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyPatternMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PatternMode, new PatternModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordPiv = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordPiv, new RecordPivConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyHDR = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.HDR, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyDefog = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.Defog, new DefogConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyROI = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ROI, new ROIConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyISOMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ISOMode, new ISOModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordPacket = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordPacket, new RecordPacketConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyWatermark = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.Watermark, new WatermarkConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalColor = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalColor, new ThermalColorConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalMode, new ThermalImageConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalEnhance = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalEnhance, new ThermalEnhanceConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalDenoising = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalDenoising, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalGain = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalGain, new ThermalGainConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalIsotherm = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalIsotherm, new ThermalIsothermConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalTemperature = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalTemperature, new ThermalTempAttrConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalTemperatureAlarm = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalTemperatureAlarm, new ThermalTempAlarmConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyThermalRadiance = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ThermalRadiance, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyTakePhotoResolution = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoResolution, new TakePhotoResolutionConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordResolution = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordResolution, new RecordResolutionConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyPhotoFileFormat = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PhotoFileFormat, new PhotoFileFormatConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyTakePhotoAebCount = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoAebCount, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyTakePhotoBustCount = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoBustCount, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyTakePhotoTimeLapse = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoTimeLapse, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordFileFormat = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordFileFormat, new VideoFileFormatConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyRecordFileEncodeFormat = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordFileEncodeFormat, new VideoEncodeFormatConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraSubtitleKey = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraSubtitleKey, new AutelBooleanConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyGetBaseParamMsg = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.GetBaseParamMsg, new CameraBaseParamConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraAntiflicker = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraAntiflicker, new AntiflickerConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraTurnOffArmLight = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraTurnOffArmLight, new AutelBooleanConvert()), true, true, "AutelKeyInfo(\n        co…canGet(true).canSet(true)");
        KeyCameraLinkageZoom = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraLinkageZoom, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canGet(true).canSet(true)");
        KeySmoothZoom = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.SmoothZoom, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraVisualTransfer = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraVisualTransfer, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWorkMode = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WORK_MODE_NEW_MSG, new CameraWorkModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWorkModeTakePhoto = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WORK_MODE_TAKE_PHOTO_MSG, new CameraWorkModeTakePhotoConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWorkModeVideo = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WORK_MODE_VIDEO_MSG, new CameraWorkModeVideoConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_TYPE_MSG, new ImageStyleTypeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleBrightness = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleContrast = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_CONTRAST_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleSaturation = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_SATURATION_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleHue = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_HUE_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraImageStyleSharpness = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IMAGE_STYLE_SHARPNESS_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWhiteBalanceType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WHITE_BALANCE_TYPE_MSG, new WhiteBalanceTypeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWhiteBalanceColorTemp = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraPivEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_PIV_ENABLE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraPivInterval = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_PIV_INTERVAL_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraDehazeEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_DEHAZE_ENABLE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraDehazeStrength = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_DEHAZE_STRENGTH_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrImageModeType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_IMAGE_MODE_TYPE_MSG, new IrImageModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrImageModeContrast = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_IMAGE_MODE_CONTRAST_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrImageModeLum = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_IMAGE_MODE_LUM_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrEnhanceEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_ENHANCE_ENABLE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrEnhanceStrength = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_ENHANCE_STRENGTH_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAttrType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ATTR_TYPE_MSG, new IrTempModeConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAttrTouch = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ATTR_TOUCH_MSG, new ParameterPointConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAttrRegion = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ATTR_REGION_MSG, new ParameterRectConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAttrLimitTemp = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG, new ParameterRectConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAlarmEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ALARM_ENABLE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAlarmHotthred = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraIrTempAlarmColdthred = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraElectronicAntiShaking = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraElectronicAntiShaking, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraSaveMapTaskName = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_SAVE_MAP_TASK_NAME, new AutelStringConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraSaveMapUserDirName = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_SAVE_MAP_USER_DIR_NAME, new AutelStringConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraTypeXoomFixedFactor = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        AutelKeyInfo<Boolean> autelKeyInfoCanGet3 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_TYPE_ENCRYPT_ENABLE, new AutelIntToBoolConverter()).canGet(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanGet3, "AutelKeyInfo(component.v…            .canGet(true)");
        KeyCameraTypeEncryptEnable = autelKeyInfoCanGet3;
        KeyCameraDebugEvent = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_DEBUG_EVENT, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraRecordEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_RECORD_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraRecordFps = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_RECORD_FPS, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraRecordDuration = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_RECORD_DURATION, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraRecordNumber = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_RECORD_NUMBER, new AutelIntConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraCapabilityVersion = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_CAPABILITY_VERSION, new AutelStringConvert()), true, false, "AutelKeyInfo(component.v…anGet(true).canSet(false)");
        KeyCameraEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWatermarkGpsEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WATERMARK_GPS_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraWaterMarkSnEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_WATERMARK_SN_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraVisualEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_VISUAL_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraUltraPixelEnable = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_ULTRA_PIXEL_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        KeyCameraTransferPayLoadType = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_TRANSFER_PAYLOAD_TYPE, new VideoEncodeFormatConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CameraReboot, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyCameraReboot = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.FormatSDCard, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyFormatSDCard = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.FormatMMC, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyFormatMMC = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CameraReset, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyCameraReset = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.StartTakePhoto, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyStartTakePhoto = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.StopTakePhoto, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyStopTakePhoto = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.StartRecord, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyStartRecord = autelActionKeyInfoCanPerformAction7;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.StopRecord, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyStopRecord = autelActionKeyInfoCanPerformAction8;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction9 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_FFC_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction9, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyCameraFfc = autelActionKeyInfoCanPerformAction9;
        AutelActionKeyInfo<CameraVideoPhotoStorageBean, CameraVideoPhotoStorageListBean> autelActionKeyInfoCanPerformAction10 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_VIDEO_PICTURE_STORAGE_TYPE_GET_MSG, new CameraVideoPhotoStorageGetConvert(), new CameraVideoPhotoStorageSetConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction10, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCameraVideoPictureStorageTypeGet = autelActionKeyInfoCanPerformAction10;
        AutelActionKeyInfo<CameraVideoPhotoStorageListBean, Void> autelActionKeyInfoCanPerformAction11 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_VIDEO_PICTURE_STORAGE_TYPE_SET_MSG, new CameraVideoPhotoStorageSetConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction11, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCameraVideoPictureStorageTypeSet = autelActionKeyInfoCanPerformAction11;
        AutelActionKeyInfo<CameraEncryptSetBean, Void> autelActionKeyInfoCanPerformAction12 = new AutelActionKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_TYPE_ENCRYPT_SET, new CameraEncryptSetConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction12, "AutelActionKeyInfo(compo…  .canPerformAction(true)");
        KeyCameraTypeEncryptionKey = autelActionKeyInfoCanPerformAction12;
        AutelKeyInfo<CameraStatusBean> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraStatus, new CameraStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyCameraStatus = autelKeyInfoCanListen3;
        AutelKeyInfo<ProfessionalParamInfoBean> autelKeyInfoCanListen4 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ProfessionalParamInfo, new ProfessionalParamInfoBeanConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen4, "AutelKeyInfo(component.v…onvert()).canListen(true)");
        KeyProfessionalParamInfo = autelKeyInfoCanListen4;
        AutelKeyInfo<PhotoFileInfoBean> autelKeyInfoCanSet = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PhotoFileInfo, new PhotoFileInfoConvert()).canListen(true).canSet(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanSet, "AutelKeyInfo(component.v…Listen(true).canSet(true)");
        KeyPhotoFileInfo = autelKeyInfoCanSet;
        AutelKeyInfo<TakePhotoStatusBean> autelKeyInfoCanListen5 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TakePhotoStatus, new TakePhotoStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen5, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyTakePhotoStatus = autelKeyInfoCanListen5;
        AutelKeyInfo<RecordStatusBean> autelKeyInfoCanListen6 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordStatus, new RecordStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen6, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyRecordStatus = autelKeyInfoCanListen6;
        AutelKeyInfo<RecordFileInfoBean> autelKeyInfoCanListen7 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RecordFileInfo, new RecordFileInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen7, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyRecordFileInfo = autelKeyInfoCanListen7;
        AutelKeyInfo<CardStatusBean> autelKeyInfoCanListen8 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.SDCardStatus, new StorageStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen8, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeySDCardStatus = autelKeyInfoCanListen8;
        AutelKeyInfo<CardStatusBean> autelKeyInfoCanListen9 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.MMCStatusInfo, new StorageStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen9, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyMMCStatusInfo = autelKeyInfoCanListen9;
        AutelKeyInfo<Integer> autelKeyInfoCanListen10 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.IntervalShotStatus, new AutelIntConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen10, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyIntervalShotStatus = autelKeyInfoCanListen10;
        AutelKeyInfo<PanoramaStatusBean> autelKeyInfoCanListen11 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PanoramaStatus, new PanoramaStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen11, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyPanoramaStatus = autelKeyInfoCanListen11;
        AutelKeyInfo<DelayShotStatusBean> autelKeyInfoCanListen12 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.DelayShotStatus, new DelayShotStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen12, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyDelayShotStatus = autelKeyInfoCanListen12;
        AutelKeyInfo<Boolean> autelKeyInfoCanListen13 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.ResetCameraState, new AutelBooleanConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen13, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyResetCameraState = autelKeyInfoCanListen13;
        AutelKeyInfo<CameraAFAEStatusBean> autelKeyInfoCanListen14 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.AeAfStatusChange, new CameraAFAEStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen14, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyAeAfStatusChange = autelKeyInfoCanListen14;
        AutelKeyInfo<TempAlarmBean> autelKeyInfoCanListen15 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.TempAlarm, new TempAlarmConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen15, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyTempAlarm = autelKeyInfoCanListen15;
        AutelKeyInfo<MotionDelayShotBean> autelKeyInfoCanListen16 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.MotionDelayShotStatus, new MotionDelayShotStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen16, "AutelKeyInfo(component.v…onvert()).canListen(true)");
        KeyMotionDelayShotStatus = autelKeyInfoCanListen16;
        AutelKeyInfo<ExposureEnum> autelKeyInfoCanListen17 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PhotoExposure, new PhotoExposureConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen17, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyPhotoExposure = autelKeyInfoCanListen17;
        AutelKeyInfo<MissionRecordWaypointBean> autelKeyInfoCanListen18 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.MissionRecordWaypoint, new MissionRecordWaypointConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen18, "AutelKeyInfo(component.v…onvert()).canListen(true)");
        KeyMissionRecordWaypoint = autelKeyInfoCanListen18;
        AutelKeyInfo<AFStateEnum> autelKeyInfoCanListen19 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.AFState, new AFStateConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen19, "AutelKeyInfo(component.v…\n        .canListen(true)");
        KeyAFState = autelKeyInfoCanListen19;
        AutelKeyInfo<CameraModeSwitchBean> autelKeyInfoCanListen20 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraModeSwitch, new CameraModeSwitchConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen20, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyCameraModeSwitch = autelKeyInfoCanListen20;
        AutelKeyInfo<DisplayModeEnum> autelKeyInfoCanListen21 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.DisplayModeSwitch, new DisplayModeConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen21, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyDisplayModeSwitch = autelKeyInfoCanListen21;
        AutelKeyInfo<InfraredCameraTempInfoBean> autelKeyInfoCanListen22 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.InfraredCameraTempInfo, new InfraredCameraTempInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen22, "AutelKeyInfo(component.v…onvert()).canListen(true)");
        KeyInfraredCameraTempInfo = autelKeyInfoCanListen22;
        AutelKeyInfo<StorageStatusInfoBean> autelKeyInfoCanListen23 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.StorageStatusInfo, new StorageStatusInfoBeanConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen23, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyStorageStatusInfo = autelKeyInfoCanListen23;
        AutelKeyInfo<MeteringPointBean> autelKeyInfoCanListen24 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.LocationMeterInfo, new MeteringPointConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen24, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyLocationMeterInfo = autelKeyInfoCanListen24;
        AutelKeyInfo<WhiteBalanceBean> autelKeyInfoCanListen25 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.WhiteBalanceNtfy, new WhiteBalanceConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen25, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyWhiteBalanceNtfy = autelKeyInfoCanListen25;
        AutelKeyInfo<Boolean> autelKeyInfoCanListen26 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.AeLockNtfy, new AutelBooleanConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen26, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyAeLockNtfy = autelKeyInfoCanListen26;
        AutelKeyInfo<FocusInfoBean> autelKeyInfoCanListen27 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.FocusNtfy, new FocusInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen27, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyFocusNtfy = autelKeyInfoCanListen27;
        AutelKeyInfo<Boolean> autelKeyInfoCanListen28 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.HdrNtfy, new AutelBooleanConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen28, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyHdrNtfy = autelKeyInfoCanListen28;
        AutelKeyInfo<ROIBean> autelKeyInfoCanListen29 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.RoiNtfy, new ROIConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen29, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyRoiNtfy = autelKeyInfoCanListen29;
        AutelKeyInfo<PhotoResolutionEnum> autelKeyInfoCanListen30 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.PhotoResolutionNtfy, new TakePhotoResolutionConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen30, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyPhotoResolutionNtfy = autelKeyInfoCanListen30;
        AutelKeyInfo<VideoResolutionBean> autelKeyInfoCanListen31 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.VideoResolutionNtfy, new RecordResolutionConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen31, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyVideoResolutionNtfy = autelKeyInfoCanListen31;
        AutelKeyInfo<CameraEncryptProgressReportBean> autelKeyInfoCanListen32 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CameraEncryptProgressReportNtfy, new CameraEncryptProgressReportConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen32, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyCameraEncryptProgressReportNtfy = autelKeyInfoCanListen32;
        AutelKeyInfo<CameraTransferInfoBean> autelKeyInfoCanListen33 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_TRANSFER_INFO_NTFY, new CameraTransferInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen33, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyCameraTransferInfoNtfy = autelKeyInfoCanListen33;
        AutelKeyInfo<CameraEisReportBean> autelKeyInfoCanListen34 = new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_EIS_NTFY, new CameraEisReportConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen34, "AutelKeyInfo(component.v…         .canListen(true)");
        KeyCameraEisNtfy = autelKeyInfoCanListen34;
        KeyCameraPreviewResolution = d.a(new AutelKeyInfo(componentType.getValue(), CameraKeyConstants.CAMERA_PREVIEW_RESOLUTION, new CameraPreviewConvert()), true, true, "AutelKeyInfo(component.v…canGet(true).canSet(true)");
    }

    @NotNull
    public final AutelKeyInfo<DeviceInfoBean> getKeyCameraDeviceInfo() {
        return KeyCameraDeviceInfo;
    }

    @NotNull
    public final AutelKeyInfo<StorageTypeEnum> getKeyStorageType() {
        return KeyStorageType;
    }

    @NotNull
    public final AutelKeyInfo<CardStatusBean> getKeyStorageStatus() {
        return KeyStorageStatus;
    }

    @NotNull
    public final AutelKeyInfo<CardStatusBean> getKeyMMCStatus() {
        return KeyMMCStatus;
    }

    @NotNull
    public final AutelKeyInfo<VideoEncoderConfigBean> getKeyVideoEncoderConfig() {
        return KeyVideoEncoderConfig;
    }

    @NotNull
    public final AutelKeyInfo<VideoSourceConfigBean> getKeyVideoSourceConfig() {
        return KeyVideoSourceConfig;
    }

    @NotNull
    public final AutelKeyInfo<CameraGearEnum> getKeyCameraGear() {
        return KeyCameraGear;
    }

    @NotNull
    public final AutelKeyInfo<CameraWorkModeInfoBean> getKeyCameraMode() {
        return KeyCameraMode;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyDisplayMode() {
        return KeyDisplayMode;
    }

    @NotNull
    public final AutelKeyInfo<TakePhotoParametersBean> getKeyTakePhotoParameters() {
        return KeyTakePhotoParameters;
    }

    @NotNull
    public final AutelKeyInfo<RecordParametersBean> getKeyRecordParameters() {
        return KeyRecordParameters;
    }

    @NotNull
    public final AutelKeyInfo<MeteringPointBean> getKeyMeteringPoint() {
        return KeyMeteringPoint;
    }

    @NotNull
    public final AutelKeyInfo<ImageStyleBean> getKeyImageStyle() {
        return KeyImageStyle;
    }

    @NotNull
    public final AutelKeyInfo<WhiteBalanceBean> getKeyWhiteBalance() {
        return KeyWhiteBalance;
    }

    @NotNull
    public final AutelKeyInfo<ImageColorEnum> getKeyImageColor() {
        return KeyImageColor;
    }

    @NotNull
    public final AutelKeyInfo<Double> getKeyImageExposure() {
        return KeyImageExposure;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyImageIso() {
        return KeyImageIso;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyAELock() {
        return KeyAELock;
    }

    @NotNull
    public final AutelKeyInfo<ShutterSpeedBean> getKeyShutterSpeed() {
        return KeyShutterSpeed;
    }

    @NotNull
    public final AutelKeyInfo<ShutterModeEnum> getKeyShutterMode() {
        return KeyShutterMode;
    }

    @NotNull
    public final AutelKeyInfo<FocusModeEnum> getKeyFocusInfoMode() {
        return KeyFocusInfoMode;
    }

    @NotNull
    public final AutelKeyInfo<AFLensFocusModeEnum> getKeyAFMeterMode() {
        return KeyAFMeterMode;
    }

    @NotNull
    public final AutelKeyInfo<MeteringPointBean> getKeyCameraFocusSpotArea() {
        return KeyCameraFocusSpotArea;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraMFObjectDistance() {
        return KeyCameraMFObjectDistance;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraAFAssistFocusEnable() {
        return KeyCameraAFAssistFocusEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraMFAssistFocusEnable() {
        return KeyCameraMFAssistFocusEnable;
    }

    @NotNull
    public final AutelKeyInfo<Double> getKeyApertureSize() {
        return KeyApertureSize;
    }

    @NotNull
    public final AutelKeyInfo<ApertureModeEnum> getKeyApertureMode() {
        return KeyApertureMode;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyZoomFactor() {
        return KeyZoomFactor;
    }

    @NotNull
    public final AutelKeyInfo<PatternModeEnum> getKeyPatternMode() {
        return KeyPatternMode;
    }

    @NotNull
    public final AutelKeyInfo<CameraRecordPivInfoBean> getKeyRecordPiv() {
        return KeyRecordPiv;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyHDR() {
        return KeyHDR;
    }

    @NotNull
    public final AutelKeyInfo<DefogBean> getKeyDefog() {
        return KeyDefog;
    }

    @NotNull
    public final AutelKeyInfo<ROIBean> getKeyROI() {
        return KeyROI;
    }

    @NotNull
    public final AutelKeyInfo<ISOModeEnum> getKeyISOMode() {
        return KeyISOMode;
    }

    @NotNull
    public final AutelKeyInfo<RecordPacketBean> getKeyRecordPacket() {
        return KeyRecordPacket;
    }

    @NotNull
    public final AutelKeyInfo<WatermarkBean> getKeyWatermark() {
        return KeyWatermark;
    }

    @NotNull
    public final AutelKeyInfo<ThermalColorEnum> getKeyThermalColor() {
        return KeyThermalColor;
    }

    @NotNull
    public final AutelKeyInfo<ThermalImageBean> getKeyThermalMode() {
        return KeyThermalMode;
    }

    @NotNull
    public final AutelKeyInfo<ThermalEnhanceBean> getKeyThermalEnhance() {
        return KeyThermalEnhance;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyThermalDenoising() {
        return KeyThermalDenoising;
    }

    @NotNull
    public final AutelKeyInfo<ThermalGainEnum> getKeyThermalGain() {
        return KeyThermalGain;
    }

    @NotNull
    public final AutelKeyInfo<ThermalIsothermBean> getKeyThermalIsotherm() {
        return KeyThermalIsotherm;
    }

    @NotNull
    public final AutelKeyInfo<ThermalTempAttrBean> getKeyThermalTemperature() {
        return KeyThermalTemperature;
    }

    @NotNull
    public final AutelKeyInfo<ThermalTempAlarmBean> getKeyThermalTemperatureAlarm() {
        return KeyThermalTemperatureAlarm;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyThermalRadiance() {
        return KeyThermalRadiance;
    }

    @NotNull
    public final AutelKeyInfo<PhotoResolutionEnum> getKeyTakePhotoResolution() {
        return KeyTakePhotoResolution;
    }

    @NotNull
    public final AutelKeyInfo<VideoResolutionBean> getKeyRecordResolution() {
        return KeyRecordResolution;
    }

    @NotNull
    public final AutelKeyInfo<PhotoFormatEnum> getKeyPhotoFileFormat() {
        return KeyPhotoFileFormat;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyTakePhotoAebCount() {
        return KeyTakePhotoAebCount;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyTakePhotoBustCount() {
        return KeyTakePhotoBustCount;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyTakePhotoTimeLapse() {
        return KeyTakePhotoTimeLapse;
    }

    @NotNull
    public final AutelKeyInfo<VideoFormatEnum> getKeyRecordFileFormat() {
        return KeyRecordFileFormat;
    }

    @NotNull
    public final AutelKeyInfo<VideoCompressStandardEnum> getKeyRecordFileEncodeFormat() {
        return KeyRecordFileEncodeFormat;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraSubtitleKey() {
        return KeyCameraSubtitleKey;
    }

    @NotNull
    public final AutelKeyInfo<CameraBaseParamBean> getKeyGetBaseParamMsg() {
        return KeyGetBaseParamMsg;
    }

    @NotNull
    public final AutelKeyInfo<AntiflickerEnum> getKeyCameraAntiflicker() {
        return KeyCameraAntiflicker;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraTurnOffArmLight() {
        return KeyCameraTurnOffArmLight;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraLinkageZoom() {
        return KeyCameraLinkageZoom;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeySmoothZoom() {
        return KeySmoothZoom;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraVisualTransfer() {
        return KeyCameraVisualTransfer;
    }

    @NotNull
    public final AutelKeyInfo<CameraWorkModeEnum> getKeyCameraWorkMode() {
        return KeyCameraWorkMode;
    }

    @NotNull
    public final AutelKeyInfo<TakePhotoModeEnum> getKeyCameraWorkModeTakePhoto() {
        return KeyCameraWorkModeTakePhoto;
    }

    @NotNull
    public final AutelKeyInfo<RecordModeEnum> getKeyCameraWorkModeVideo() {
        return KeyCameraWorkModeVideo;
    }

    @NotNull
    public final AutelKeyInfo<ImageStyleEnum> getKeyCameraImageStyleType() {
        return KeyCameraImageStyleType;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraImageStyleBrightness() {
        return KeyCameraImageStyleBrightness;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraImageStyleContrast() {
        return KeyCameraImageStyleContrast;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraImageStyleSaturation() {
        return KeyCameraImageStyleSaturation;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraImageStyleHue() {
        return KeyCameraImageStyleHue;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraImageStyleSharpness() {
        return KeyCameraImageStyleSharpness;
    }

    @NotNull
    public final AutelKeyInfo<WhiteBalanceEnum> getKeyCameraWhiteBalanceType() {
        return KeyCameraWhiteBalanceType;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraWhiteBalanceColorTemp() {
        return KeyCameraWhiteBalanceColorTemp;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraPivEnable() {
        return KeyCameraPivEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraPivInterval() {
        return KeyCameraPivInterval;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraDehazeEnable() {
        return KeyCameraDehazeEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraDehazeStrength() {
        return KeyCameraDehazeStrength;
    }

    @NotNull
    public final AutelKeyInfo<ThermalImageModeEnum> getKeyCameraIrImageModeType() {
        return KeyCameraIrImageModeType;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraIrImageModeContrast() {
        return KeyCameraIrImageModeContrast;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraIrImageModeLum() {
        return KeyCameraIrImageModeLum;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraIrEnhanceEnable() {
        return KeyCameraIrEnhanceEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraIrEnhanceStrength() {
        return KeyCameraIrEnhanceStrength;
    }

    @NotNull
    public final AutelKeyInfo<TemperatureModeEnum> getKeyCameraIrTempAttrType() {
        return KeyCameraIrTempAttrType;
    }

    @NotNull
    public final AutelKeyInfo<ParameterPointBean> getKeyCameraIrTempAttrTouch() {
        return KeyCameraIrTempAttrTouch;
    }

    @NotNull
    public final AutelKeyInfo<ParameterRectBean> getKeyCameraIrTempAttrRegion() {
        return KeyCameraIrTempAttrRegion;
    }

    @NotNull
    public final AutelKeyInfo<ParameterRectBean> getKeyCameraIrTempAttrLimitTemp() {
        return KeyCameraIrTempAttrLimitTemp;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraIrTempAlarmEnable() {
        return KeyCameraIrTempAlarmEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraIrTempAlarmHotthred() {
        return KeyCameraIrTempAlarmHotthred;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraIrTempAlarmColdthred() {
        return KeyCameraIrTempAlarmColdthred;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraElectronicAntiShaking() {
        return KeyCameraElectronicAntiShaking;
    }

    @NotNull
    public final AutelKeyInfo<String> getKeyCameraSaveMapTaskName() {
        return KeyCameraSaveMapTaskName;
    }

    @NotNull
    public final AutelKeyInfo<String> getKeyCameraSaveMapUserDirName() {
        return KeyCameraSaveMapUserDirName;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraTypeXoomFixedFactor() {
        return KeyCameraTypeXoomFixedFactor;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraTypeEncryptEnable() {
        return KeyCameraTypeEncryptEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraDebugEvent() {
        return KeyCameraDebugEvent;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraRecordEnable() {
        return KeyCameraRecordEnable;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraRecordFps() {
        return KeyCameraRecordFps;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraRecordDuration() {
        return KeyCameraRecordDuration;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyCameraRecordNumber() {
        return KeyCameraRecordNumber;
    }

    @NotNull
    public final AutelKeyInfo<String> getKeyCameraCapabilityVersion() {
        return KeyCameraCapabilityVersion;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraEnable() {
        return KeyCameraEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraWatermarkGpsEnable() {
        return KeyCameraWatermarkGpsEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraWaterMarkSnEnable() {
        return KeyCameraWaterMarkSnEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraVisualEnable() {
        return KeyCameraVisualEnable;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCameraUltraPixelEnable() {
        return KeyCameraUltraPixelEnable;
    }

    @NotNull
    public final AutelKeyInfo<VideoCompressStandardEnum> getKeyCameraTransferPayLoadType() {
        return KeyCameraTransferPayLoadType;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCameraReboot() {
        return KeyCameraReboot;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyFormatSDCard() {
        return KeyFormatSDCard;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyFormatMMC() {
        return KeyFormatMMC;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCameraReset() {
        return KeyCameraReset;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStartTakePhoto() {
        return KeyStartTakePhoto;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStopTakePhoto() {
        return KeyStopTakePhoto;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStartRecord() {
        return KeyStartRecord;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStopRecord() {
        return KeyStopRecord;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCameraFfc() {
        return KeyCameraFfc;
    }

    @NotNull
    public final AutelActionKeyInfo<CameraVideoPhotoStorageBean, CameraVideoPhotoStorageListBean> getKeyCameraVideoPictureStorageTypeGet() {
        return KeyCameraVideoPictureStorageTypeGet;
    }

    @NotNull
    public final AutelActionKeyInfo<CameraVideoPhotoStorageListBean, Void> getKeyCameraVideoPictureStorageTypeSet() {
        return KeyCameraVideoPictureStorageTypeSet;
    }

    @NotNull
    public final AutelActionKeyInfo<CameraEncryptSetBean, Void> getKeyCameraTypeEncryptionKey() {
        return KeyCameraTypeEncryptionKey;
    }

    @NotNull
    public final AutelKeyInfo<CameraStatusBean> getKeyCameraStatus() {
        return KeyCameraStatus;
    }

    @NotNull
    public final AutelKeyInfo<ProfessionalParamInfoBean> getKeyProfessionalParamInfo() {
        return KeyProfessionalParamInfo;
    }

    @NotNull
    public final AutelKeyInfo<PhotoFileInfoBean> getKeyPhotoFileInfo() {
        return KeyPhotoFileInfo;
    }

    @NotNull
    public final AutelKeyInfo<TakePhotoStatusBean> getKeyTakePhotoStatus() {
        return KeyTakePhotoStatus;
    }

    @NotNull
    public final AutelKeyInfo<RecordStatusBean> getKeyRecordStatus() {
        return KeyRecordStatus;
    }

    @NotNull
    public final AutelKeyInfo<RecordFileInfoBean> getKeyRecordFileInfo() {
        return KeyRecordFileInfo;
    }

    @NotNull
    public final AutelKeyInfo<CardStatusBean> getKeySDCardStatus() {
        return KeySDCardStatus;
    }

    @NotNull
    public final AutelKeyInfo<CardStatusBean> getKeyMMCStatusInfo() {
        return KeyMMCStatusInfo;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyIntervalShotStatus() {
        return KeyIntervalShotStatus;
    }

    @NotNull
    public final AutelKeyInfo<PanoramaStatusBean> getKeyPanoramaStatus() {
        return KeyPanoramaStatus;
    }

    @NotNull
    public final AutelKeyInfo<DelayShotStatusBean> getKeyDelayShotStatus() {
        return KeyDelayShotStatus;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyResetCameraState() {
        return KeyResetCameraState;
    }

    @NotNull
    public final AutelKeyInfo<CameraAFAEStatusBean> getKeyAeAfStatusChange() {
        return KeyAeAfStatusChange;
    }

    @NotNull
    public final AutelKeyInfo<TempAlarmBean> getKeyTempAlarm() {
        return KeyTempAlarm;
    }

    @NotNull
    public final AutelKeyInfo<MotionDelayShotBean> getKeyMotionDelayShotStatus() {
        return KeyMotionDelayShotStatus;
    }

    @NotNull
    public final AutelKeyInfo<ExposureEnum> getKeyPhotoExposure() {
        return KeyPhotoExposure;
    }

    @NotNull
    public final AutelKeyInfo<MissionRecordWaypointBean> getKeyMissionRecordWaypoint() {
        return KeyMissionRecordWaypoint;
    }

    @NotNull
    public final AutelKeyInfo<AFStateEnum> getKeyAFState() {
        return KeyAFState;
    }

    @NotNull
    public final AutelKeyInfo<CameraModeSwitchBean> getKeyCameraModeSwitch() {
        return KeyCameraModeSwitch;
    }

    @NotNull
    public final AutelKeyInfo<DisplayModeEnum> getKeyDisplayModeSwitch() {
        return KeyDisplayModeSwitch;
    }

    @NotNull
    public final AutelKeyInfo<InfraredCameraTempInfoBean> getKeyInfraredCameraTempInfo() {
        return KeyInfraredCameraTempInfo;
    }

    @NotNull
    public final AutelKeyInfo<StorageStatusInfoBean> getKeyStorageStatusInfo() {
        return KeyStorageStatusInfo;
    }

    @NotNull
    public final AutelKeyInfo<MeteringPointBean> getKeyLocationMeterInfo() {
        return KeyLocationMeterInfo;
    }

    @NotNull
    public final AutelKeyInfo<WhiteBalanceBean> getKeyWhiteBalanceNtfy() {
        return KeyWhiteBalanceNtfy;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyAeLockNtfy() {
        return KeyAeLockNtfy;
    }

    @NotNull
    public final AutelKeyInfo<FocusInfoBean> getKeyFocusNtfy() {
        return KeyFocusNtfy;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyHdrNtfy() {
        return KeyHdrNtfy;
    }

    @NotNull
    public final AutelKeyInfo<ROIBean> getKeyRoiNtfy() {
        return KeyRoiNtfy;
    }

    @NotNull
    public final AutelKeyInfo<PhotoResolutionEnum> getKeyPhotoResolutionNtfy() {
        return KeyPhotoResolutionNtfy;
    }

    @NotNull
    public final AutelKeyInfo<VideoResolutionBean> getKeyVideoResolutionNtfy() {
        return KeyVideoResolutionNtfy;
    }

    @NotNull
    public final AutelKeyInfo<CameraEncryptProgressReportBean> getKeyCameraEncryptProgressReportNtfy() {
        return KeyCameraEncryptProgressReportNtfy;
    }

    @NotNull
    public final AutelKeyInfo<CameraTransferInfoBean> getKeyCameraTransferInfoNtfy() {
        return KeyCameraTransferInfoNtfy;
    }

    @NotNull
    public final AutelKeyInfo<CameraEisReportBean> getKeyCameraEisNtfy() {
        return KeyCameraEisNtfy;
    }

    @NotNull
    public final AutelKeyInfo<CameraPreviewResolutionEnum> getKeyCameraPreviewResolution() {
        return KeyCameraPreviewResolution;
    }
}
