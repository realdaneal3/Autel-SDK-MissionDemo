package com.autel.drone.sdk.vmodelx.module.camera;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.VideoTransMissionModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolution;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionFrameBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalColorEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoFormatEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CameraModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CameraPatternEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ExposureExposureCompensationEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ExposureModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.FightModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.IRHotColdValue;
import com.autel.drone.sdk.vmodelx.module.camera.bean.IRTempModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ISOModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ImageISOEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.IrGain;
import com.autel.drone.sdk.vmodelx.module.camera.bean.IrImageMode;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LrisEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.RangeStepIntValue;
import com.autel.drone.sdk.vmodelx.module.camera.bean.RangeStepValue;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ShutterSpeedEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.VideoPivEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.VideoZoomTypeEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010 \n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010!\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\bf\u0018��2\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J4\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0006j\b\u0012\u0004\u0012\u00020\u000f`\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0015\u001a\u00020\u0016H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003H&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003H&J\u0018\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0006j\b\u0012\u0004\u0012\u00020\u001d`\bH&J\u0018\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u0006j\b\u0012\u0004\u0012\u00020\u001f`\bH&J&\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u000fH&J6\u0010$\u001a\u0012\u0012\u0004\u0012\u00020%0\u0006j\b\u0012\u0004\u0012\u00020%`\b2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\n\u0010)\u001a\u0004\u0018\u00010*H&J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\n\u0010,\u001a\u0004\u0018\u00010\u0016H&J\n\u0010-\u001a\u0004\u0018\u00010.H&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u000fH&J\b\u00100\u001a\u00020\u0016H&J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020#0\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u000e\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0003H&J\u0018\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bH&J(\u00107\u001a\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J(\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010:\u001a\u00020;2\u0006\u0010\n\u001a\u00020\u000bH&J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010>\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&J&\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020AH&J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J2\u0010D\u001a\u0012\u0012\u0004\u0012\u00020E0\u0006j\b\u0012\u0004\u0012\u00020E`\b2\u0006\u0010&\u001a\u00020'2\u0006\u0010F\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u0003H&J\n\u0010K\u001a\u0004\u0018\u00010\u0016H&J\n\u0010L\u001a\u0004\u0018\u00010MH&J\u000e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040OH&J\u000e\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\u0003H&J\b\u0010R\u001a\u00020\rH&J\u000e\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u0003H&J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u000e\u0010W\u001a\b\u0012\u0004\u0012\u0002050\u0003H&J\u0016\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010Z\u001a\u00020;2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010[\u001a\u00020\\H&J\u0018\u0010]\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#H&J\u0018\u0010^\u001a\u0012\u0012\u0004\u0012\u00020_0\u0006j\b\u0012\u0004\u0012\u00020_`\bH&J\u000e\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u0003H&¨\u0006b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/ICameraSupport;", "", "getAntiFlickerRange", "", "", "getApertureRange", "Ljava/util/ArrayList;", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum;", "Lkotlin/collections/ArrayList;", "getCameraID", "lensType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;", "gimbal", "", "getCameraModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "flightMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/FightModeEnum;", "modeEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "getContrastRange", "getCustomColorTemperatureRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepIntValue;", "getDehazeModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogModeEnum;", "getDehazeSettingSwitchMergeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;", "getDehazeSettingSwitchRange", "getExposureCompensationRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum;", "getExposureModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureModeEnum;", "getHDRSupportPhoto", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "photoFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "getImageISOList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum;", "isPhoto", "", "pattern", "getIrGain", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrGain;", "getIrIsoThermMode", "getIrNrEmit", "getIrTempAlarm", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRHotColdValue;", "getLensFocusModeRange", "getManualFocus", "getPhotoAEBCaptureCountRange", "getPhotoBurstCountRange", "getPhotoFileFormatRange", "getPhotoISOModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ISOModeEnum;", "getPhotoIntervalParamRange", "getPhotoResolution", "getPhotoResolutionTwice", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolution;", "getPhotoZoom", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepValue;", "getPicInVideoIntervalRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoPivEnum;", "getPlayerID", "getResolutionAndFrameRate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionFrameBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "getSaturationRange", "getSharpnessRange", "getShutterList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum;", "fps", "getStorageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "getThermalIRTempMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRTempModeEnum;", "getThermalIrImageEnhance", "getThermalIrImageMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode;", "getThermalIrNr", "", "getTransferMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/VideoTransMissionModeEnum;", "getVersion", "getVideoFileCompressionStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "getVideoFileFormatRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "getVideoISOModeRange", "getVideoStandardRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "getVideoZoom", "videoZoomType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoZoomTypeEnum;", "getWatermarkTimestamp", "getWhiteBalanceList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "supportedIrColor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/ICameraSupport.class */
public interface ICameraSupport {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/ICameraSupport$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ ArrayList getCameraModeRange$default(ICameraSupport iCameraSupport, LensTypeEnum lensTypeEnum, FightModeEnum fightModeEnum, TakePhotoModeEnum takePhotoModeEnum, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCameraModeRange");
            }
            if ((i & 2) != 0) {
                fightModeEnum = FightModeEnum.Manual;
            }
            if ((i & 4) != 0) {
                takePhotoModeEnum = TakePhotoModeEnum.UNKNOWN;
            }
            return iCameraSupport.getCameraModeRange(lensTypeEnum, fightModeEnum, takePhotoModeEnum);
        }

        public static /* synthetic */ RangeStepValue getVideoZoom$default(ICameraSupport iCameraSupport, LensTypeEnum lensTypeEnum, VideoZoomTypeEnum videoZoomTypeEnum, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoZoom");
            }
            if ((i & 2) != 0) {
                videoZoomTypeEnum = VideoZoomTypeEnum.Default;
            }
            return iCameraSupport.getVideoZoom(lensTypeEnum, videoZoomTypeEnum);
        }

        public static /* synthetic */ ArrayList getImageISOList$default(ICameraSupport iCameraSupport, boolean z, int i, TakePhotoModeEnum takePhotoModeEnum, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getImageISOList");
            }
            if ((i2 & 1) != 0) {
                z = true;
            }
            if ((i2 & 2) != 0) {
                i = CameraPatternEnum.MANUAL_FLIGHT.getValue();
            }
            if ((i2 & 4) != 0) {
                takePhotoModeEnum = TakePhotoModeEnum.UNKNOWN;
            }
            return iCameraSupport.getImageISOList(z, i, takePhotoModeEnum);
        }

        public static /* synthetic */ ArrayList getShutterList$default(ICameraSupport iCameraSupport, boolean z, int i, TakePhotoModeEnum takePhotoModeEnum, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShutterList");
            }
            if ((i2 & 4) != 0) {
                takePhotoModeEnum = TakePhotoModeEnum.UNKNOWN;
            }
            return iCameraSupport.getShutterList(z, i, takePhotoModeEnum);
        }

        public static /* synthetic */ List getPhotoIntervalParamRange$default(ICameraSupport iCameraSupport, LensTypeEnum lensTypeEnum, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPhotoIntervalParamRange");
            }
            if ((i & 1) != 0) {
                lensTypeEnum = LensTypeEnum.Zoom;
            }
            return iCameraSupport.getPhotoIntervalParamRange(lensTypeEnum);
        }

        public static /* synthetic */ List getPhotoResolution$default(ICameraSupport iCameraSupport, LensTypeEnum lensTypeEnum, FightModeEnum fightModeEnum, TakePhotoModeEnum takePhotoModeEnum, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPhotoResolution");
            }
            if ((i & 1) != 0) {
                lensTypeEnum = LensTypeEnum.Zoom;
            }
            return iCameraSupport.getPhotoResolution(lensTypeEnum, fightModeEnum, takePhotoModeEnum);
        }

        public static /* synthetic */ List getPhotoResolutionTwice$default(ICameraSupport iCameraSupport, LensTypeEnum lensTypeEnum, FightModeEnum fightModeEnum, TakePhotoModeEnum takePhotoModeEnum, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPhotoResolutionTwice");
            }
            if ((i & 1) != 0) {
                lensTypeEnum = LensTypeEnum.Zoom;
            }
            return iCameraSupport.getPhotoResolutionTwice(lensTypeEnum, fightModeEnum, takePhotoModeEnum);
        }
    }

    @NotNull
    List<VideoResolutionFrameBean> getResolutionAndFrameRate(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull RecordModeEnum recordModeEnum);

    @NotNull
    List<PhotoResolutionEnum> getHDRSupportPhoto(@NotNull FightModeEnum fightModeEnum, @NotNull PhotoFormatEnum photoFormatEnum, @NotNull CameraModeEnum cameraModeEnum);

    @NotNull
    ArrayList<CameraModeEnum> getCameraModeRange(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    RangeStepIntValue getManualFocus();

    @NotNull
    RangeStepValue getPhotoZoom(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    RangeStepValue getVideoZoom(@NotNull LensTypeEnum lensTypeEnum, @NotNull VideoZoomTypeEnum videoZoomTypeEnum);

    int getWatermarkTimestamp(@NotNull LensTypeEnum lensTypeEnum, @NotNull PhotoFormatEnum photoFormatEnum);

    @NotNull
    ArrayList<ExposureModeEnum> getExposureModeRange();

    @NotNull
    ArrayList<ExposureExposureCompensationEnum> getExposureCompensationRange();

    @NotNull
    ArrayList<ImageISOEnum> getImageISOList(boolean z, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<ISOModeEnum> getPhotoISOModeRange();

    @NotNull
    List<ISOModeEnum> getVideoISOModeRange();

    @NotNull
    ArrayList<ShutterSpeedEnum> getShutterList(boolean z, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    ArrayList<LrisEnum> getApertureRange();

    @NotNull
    List<VideoFormatEnum> getVideoFileFormatRange(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    List<VideoPivEnum> getPicInVideoIntervalRange(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    List<VideoStandardEnum> getVideoStandardRange(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    List<PhotoFormatEnum> getPhotoFileFormatRange(@NotNull LensTypeEnum lensTypeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<Integer> getPhotoBurstCountRange(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    List<Integer> getPhotoAEBCaptureCountRange();

    @NotNull
    List<Integer> getPhotoIntervalParamRange(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    ArrayList<WhiteBalanceEnum> getWhiteBalanceList();

    @NotNull
    RangeStepIntValue getCustomColorTemperatureRange();

    @NotNull
    List<DefogModeEnum> getDehazeModeRange();

    @NotNull
    List<DefogEnum> getDehazeSettingSwitchRange();

    @NotNull
    List<DefogEnum> getDehazeSettingSwitchMergeRange();

    @NotNull
    List<Integer> getAntiFlickerRange();

    @NotNull
    List<VideoTransMissionModeEnum> getTransferMode();

    @NotNull
    List<PhotoResolutionEnum> getPhotoResolution(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<PhotoResolution> getPhotoResolutionTwice(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<Integer> getSharpnessRange(@NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<Integer> getContrastRange(@NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<Integer> getSaturationRange(@NotNull TakePhotoModeEnum takePhotoModeEnum);

    @NotNull
    List<Integer> getLensFocusModeRange(@NotNull CameraModeEnum cameraModeEnum);

    @NotNull
    List<ThermalColorEnum> supportedIrColor();

    @NotNull
    List<IRTempModeEnum> getThermalIRTempMode();

    @Nullable
    IrImageMode getThermalIrImageMode();

    @Nullable
    RangeStepIntValue getThermalIrImageEnhance();

    @NotNull
    List<Integer> getThermalIrNr();

    @Nullable
    IrGain getIrGain();

    @NotNull
    List<Integer> getIrIsoThermMode();

    @Nullable
    IRHotColdValue getIrTempAlarm();

    @Nullable
    RangeStepIntValue getIrNrEmit();

    @NotNull
    List<VideoCompressStandardEnum> getVideoFileCompressionStandard();

    @NotNull
    List<StorageTypeEnum> getStorageType(@NotNull LensTypeEnum lensTypeEnum);

    @NotNull
    String getVersion();

    int getCameraID(@NotNull LensTypeEnum lensTypeEnum, @NotNull String str);

    int getPlayerID(@NotNull LensTypeEnum lensTypeEnum);
}
