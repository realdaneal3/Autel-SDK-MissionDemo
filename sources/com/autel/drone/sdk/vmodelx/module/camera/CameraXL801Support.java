package com.autel.drone.sdk.vmodelx.module.camera;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.autel.drone.sdk.vmodelx.constants.SDKConstants;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.VideoTransMissionModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.FrameBean;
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
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoStandardEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CameraModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CameraPatternEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.CamerasXL801;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ExposureExposureCompensationEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.ExposureModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.FightModeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum;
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0010!\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018�� v2\u00020\u0001:\u0001vB\u0005¢\u0006\u0002\u0010\u0002J$\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\rH\u0016J0\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u0019j\b\u0012\u0004\u0012\u00020!`\u001b2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020&H\u0016J\b\u0010)\u001a\u00020*H\u0016J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\u0018\u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0\u0019j\b\u0012\u0004\u0012\u00020/`\u001bH\u0016J\u0018\u00100\u001a\u0012\u0012\u0004\u0012\u0002010\u0019j\b\u0012\u0004\u0012\u000201`\u001bH\u0016J&\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00132\u0006\u0010#\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u0010(\u001a\u00020!H\u0016J0\u00106\u001a\u0012\u0012\u0004\u0012\u0002070\u0019j\b\u0012\u0004\u0012\u000207`\u001b2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00142\u0006\u0010(\u001a\u00020&H\u0016J\b\u0010;\u001a\u00020<H\u0016J\u000e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\b\u0010>\u001a\u00020*H\u0016J\b\u0010?\u001a\u00020@H\u0016J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020!H\u0016J\b\u0010B\u001a\u00020*H\u0016J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u0002050\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020&H\u0016J\u000e\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u0013H\u0016J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J&\u0010I\u001a\b\u0012\u0004\u0012\u0002030\f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020&H\u0016J&\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020&H\u0016J\u0010\u0010L\u001a\u00020M2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010P\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J&\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020SH\u0016J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020&H\u0016J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020&H\u0016J0\u0010V\u001a\u0012\u0012\u0004\u0012\u00020W0\u0019j\b\u0012\u0004\u0012\u00020W`\u001b2\u0006\u00108\u001a\u0002092\u0006\u0010X\u001a\u00020\u00142\u0006\u0010(\u001a\u00020&H\u0016J\u0016\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\u0013H\u0016J\b\u0010]\u001a\u00020*H\u0016J\b\u0010^\u001a\u00020_H\u0016J\u000e\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0016J\u000e\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\u0013H\u0016J\b\u0010c\u001a\u00020\rH\u0016J\u000e\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u0013H\u0016J\u0016\u0010f\u001a\b\u0012\u0004\u0012\u00020g0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u00020G0\u0013H\u0016J\u0016\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010k\u001a\u00020M2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010l\u001a\u00020mH\u0016J\u0018\u0010n\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00104\u001a\u000205H\u0016J\u0018\u0010o\u001a\u0012\u0012\u0004\u0012\u00020p0\u0019j\b\u0012\u0004\u0012\u00020p`\u001bH\u0016J\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020K0\f2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\u001c\u0010s\u001a\b\u0012\u0004\u0012\u0002030\f2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\u000e\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006w"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/CameraXL801Support;", "Lcom/autel/drone/sdk/vmodelx/module/camera/ICameraSupport;", "()V", "camerasXL801", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801;", "getCamerasXL801", "()Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801;", "setCamerasXL801", "(Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801;)V", "convertToRateList", "", "resolutionList", "", "", "rateList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FrameBean;", "dehazeConverter", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;", "dehaze", "", "", "dehazeModeConverter", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogModeEnum;", "getAntiFlickerRange", "getApertureRange", "Ljava/util/ArrayList;", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum;", "Lkotlin/collections/ArrayList;", "getCameraID", "lensType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;", "gimbal", "getCameraModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "type", "flightMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/FightModeEnum;", "photoModeEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "getContrastRange", "modeEnum", "getCustomColorTemperatureRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepIntValue;", "getDehazeModeRange", "getDehazeSettingSwitchMergeRange", "getDehazeSettingSwitchRange", "getExposureCompensationRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum;", "getExposureModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureModeEnum;", "getHDRSupportPhoto", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "photoFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "getImageISOList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum;", "isPhoto", "", "pattern", "getIrGain", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrGain;", "getIrIsoThermMode", "getIrNrEmit", "getIrTempAlarm", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRHotColdValue;", "getLensFocusModeRange", "getManualFocus", "getPhotoAEBCaptureCountRange", "getPhotoBurstCountRange", "getPhotoFileFormatRange", "getPhotoISOModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ISOModeEnum;", "getPhotoIntervalParamRange", "getPhotoResolution", "getPhotoResolutionTwice", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolution;", "getPhotoZoom", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepValue;", "getPicInVideoIntervalRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoPivEnum;", "getPlayerID", "getResolutionAndFrameRate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionFrameBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "getSaturationRange", "getSharpnessRange", "getShutterList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum;", "fps", "getStorageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "getThermalIRTempMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRTempModeEnum;", "getThermalIrImageEnhance", "getThermalIrImageMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode;", "getThermalIrNr", "getTransferMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/VideoTransMissionModeEnum;", "getVersion", "getVideoFileCompressionStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "getVideoFileFormatRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "getVideoISOModeRange", "getVideoStandardRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "getVideoZoom", "videoZoomType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoZoomTypeEnum;", "getWatermarkTimestamp", "getWhiteBalanceList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "photoResolutionConverter", "photoResolution", "photoResolutionEnumConverter", "supportedIrColor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL801Support.class */
public final class CameraXL801Support implements ICameraSupport {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "CameraXL801Support";
    public CamerasXL801 camerasXL801;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/CameraXL801Support$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL801Support$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL801Support$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[FightModeEnum.values().length];
            iArr[FightModeEnum.Task.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CameraModeEnum.values().length];
            iArr2[CameraModeEnum.SINGLE.ordinal()] = 1;
            iArr2[CameraModeEnum.RECORD.ordinal()] = 2;
            iArr2[CameraModeEnum.TIMELAPSE.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[VideoZoomTypeEnum.values().length];
            iArr3[VideoZoomTypeEnum.VR_8K_25.ordinal()] = 1;
            iArr3[VideoZoomTypeEnum.SuperNightVideo.ordinal()] = 2;
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PhotoFormatEnum.values().length];
            iArr4[PhotoFormatEnum.JPG.ordinal()] = 1;
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[TakePhotoModeEnum.values().length];
            iArr5[TakePhotoModeEnum.SINGLE.ordinal()] = 1;
            iArr5[TakePhotoModeEnum.BUST.ordinal()] = 2;
            iArr5[TakePhotoModeEnum.HDR.ordinal()] = 3;
            iArr5[TakePhotoModeEnum.AEB.ordinal()] = 4;
            iArr5[TakePhotoModeEnum.HYPERSEN.ordinal()] = 5;
            iArr5[TakePhotoModeEnum.LinkedZoom.ordinal()] = 6;
            iArr5[TakePhotoModeEnum.NightShot.ordinal()] = 7;
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[LensTypeEnum.values().length];
            iArr6[LensTypeEnum.Zoom.ordinal()] = 1;
            iArr6[LensTypeEnum.WideAngle.ordinal()] = 2;
            iArr6[LensTypeEnum.Thermal.ordinal()] = 3;
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    private final void convertToRateList(List<String> list, List<FrameBean> list2) throws NumberFormatException {
        boolean z;
        int i;
        for (String str : list) {
            if (StringsKt.contains$default(str, CameraKeyConstants.HDR, false, 2, (Object) null)) {
                z = true;
                i = Integer.parseInt(StringsKt.removeSuffix(str, CameraKeyConstants.HDR));
            } else {
                z = false;
                i = Integer.parseInt(str);
            }
            list2.add(new FrameBean(i, z));
        }
    }

    private final List<DefogModeEnum> dehazeModeConverter(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(DefogModeEnum.Companion.find(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    private final List<DefogEnum> dehazeConverter(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(DefogEnum.Companion.find(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    private final List<PhotoResolutionEnum> photoResolutionEnumConverter(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(PhotoResolutionEnum.Companion.find((String) it.next()));
        }
        return arrayList;
    }

    private final List<PhotoResolution> photoResolutionConverter(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"x"}, false, 0, 6, (Object) null);
            arrayList.add(new PhotoResolution(Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1))));
        }
        return arrayList;
    }

    @NotNull
    public final CamerasXL801 getCamerasXL801() {
        CamerasXL801 camerasXL801 = this.camerasXL801;
        if (camerasXL801 != null) {
            return camerasXL801;
        }
        Intrinsics.throwUninitializedPropertyAccessException("camerasXL801");
        return null;
    }

    public final void setCamerasXL801(@NotNull CamerasXL801 camerasXL801) {
        Intrinsics.checkNotNullParameter(camerasXL801, "<set-?>");
        this.camerasXL801 = camerasXL801;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoResolutionFrameBean> getResolutionAndFrameRate(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull RecordModeEnum recordModeEnum) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "modeEnum");
        ArrayList arrayList = new ArrayList();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            HashMap<String, List<String>> defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.ther…tionAndFrameRate.defaultX");
            for (Map.Entry<String, List<String>> entry : defaultX.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                List<String> list = value;
                ArrayList arrayList2 = new ArrayList();
                if (value == null) {
                    list = arrayList;
                    ArrayList arrayList3 = new ArrayList();
                }
                convertToRateList(list, arrayList2);
                VideoResolutionEnum.Companion companion = VideoResolutionEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(key, "k");
                arrayList.add(new VideoResolutionFrameBean(companion.findEnum(key), arrayList2));
            }
        } else if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            HashMap<String, List<String>> defaultX2 = getCamerasXL801().getGimbal().getZoom().getTask().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL801.gimbal.zoom…tionAndFrameRate.defaultX");
            for (Map.Entry<String, List<String>> entry2 : defaultX2.entrySet()) {
                String key2 = entry2.getKey();
                List<String> value2 = entry2.getValue();
                List<String> list2 = value2;
                ArrayList arrayList4 = new ArrayList();
                if (value2 == null) {
                    list2 = arrayList;
                    ArrayList arrayList5 = new ArrayList();
                }
                convertToRateList(list2, arrayList4);
                VideoResolutionEnum.Companion companion2 = VideoResolutionEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(key2, "k");
                arrayList.add(new VideoResolutionFrameBean(companion2.findEnum(key2), arrayList4));
            }
        } else {
            HashMap<String, List<String>> defaultX3 = getCamerasXL801().getGimbal().getZoom().getManual().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX3, "camerasXL801.gimbal.zoom…tionAndFrameRate.defaultX");
            for (Map.Entry<String, List<String>> entry3 : defaultX3.entrySet()) {
                String key3 = entry3.getKey();
                List<String> value3 = entry3.getValue();
                List<String> list3 = value3;
                ArrayList arrayList6 = new ArrayList();
                if (value3 == null) {
                    list3 = arrayList;
                    ArrayList arrayList7 = new ArrayList();
                }
                convertToRateList(list3, arrayList6);
                VideoResolutionEnum.Companion companion3 = VideoResolutionEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(key3, "k");
                arrayList.add(new VideoResolutionFrameBean(companion3.findEnum(key3), arrayList6));
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<PhotoResolutionEnum> getHDRSupportPhoto(@NotNull FightModeEnum fightModeEnum, @NotNull PhotoFormatEnum photoFormatEnum, @NotNull CameraModeEnum cameraModeEnum) {
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(photoFormatEnum, "photoFormat");
        Intrinsics.checkNotNullParameter(cameraModeEnum, "modeEnum");
        if (photoFormatEnum == PhotoFormatEnum.JPG && WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] != 1) {
            int i = WhenMappings.$EnumSwitchMapping$1[cameraModeEnum.ordinal()];
            if (i == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(PhotoResolutionEnum.PR_4096_3072);
                arrayList.add(PhotoResolutionEnum.PR_8192_6144);
                return arrayList;
            }
            if (i != 2) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(PhotoResolutionEnum.PR_1920_1080);
            return arrayList2;
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<CameraModeEnum> getCameraModeRange(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "type");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "photoModeEnum");
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getWorkMode().getDefaultX();
        TakePhotoModeEnum takePhotoModeEnum2 = TakePhotoModeEnum.HDR;
        if (takePhotoModeEnum == takePhotoModeEnum2) {
            defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getWorkMode().getHDR();
        }
        if (fightModeEnum == FightModeEnum.Task) {
            defaultX = getCamerasXL801().getGimbal().getZoom().getTask().getWorkMode().getDefaultX();
            if (takePhotoModeEnum == takePhotoModeEnum2) {
                defaultX = getCamerasXL801().getGimbal().getZoom().getTask().getWorkMode().getHDR();
            }
        }
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getWorkMode().getDefaultX();
            if (takePhotoModeEnum == takePhotoModeEnum2) {
                defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getWorkMode().getHDR();
            }
        }
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new CameraModeEnum[]{CameraModeEnum.SINGLE, CameraModeEnum.RECORD, CameraModeEnum.BURST, CameraModeEnum.TIMELAPSE, CameraModeEnum.AEB, CameraModeEnum.SLOW_MOTION_RECORD, CameraModeEnum.MFNR, CameraModeEnum.RECORDMFNR});
        }
        ArrayList<CameraModeEnum> arrayList = new ArrayList<>();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                CameraModeEnum.Companion companion = CameraModeEnum.Companion;
                Integer num = defaultX.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "cameraModeList[x]");
                arrayList.add(companion.find(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getManualFocus() {
        RangeStepIntValue defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getManualFocus().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.zoom…nual.manualFocus.defaultX");
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepValue getPhotoZoom(@NotNull LensTypeEnum lensTypeEnum) {
        RangeStepValue rangeStepValue;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            RangeStepValue defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getPhotoZoomValue().getDefaultX();
            rangeStepValue = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…mValue.defaultX\n        }");
        } else {
            RangeStepValue defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoZoomValue().getDefaultX();
            rangeStepValue = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL8…mValue.defaultX\n        }");
        }
        return rangeStepValue;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepValue getVideoZoom(@NotNull LensTypeEnum lensTypeEnum, @NotNull VideoZoomTypeEnum videoZoomTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(videoZoomTypeEnum, "videoZoomType");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            RangeStepValue defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getVideoZoomValue().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…mValue.defaultX\n        }");
            return defaultX;
        }
        int i = WhenMappings.$EnumSwitchMapping$2[videoZoomTypeEnum.ordinal()];
        if (i == 1) {
            RangeStepValue rangeStepValue = getCamerasXL801().getGimbal().getZoom().getManual().getVideoZoomValue().get_$8k25();
            Intrinsics.checkNotNullExpressionValue(rangeStepValue, "camerasXL801.gimbal.zoom…l.videoZoomValue.`_$8k25`");
            return rangeStepValue;
        }
        if (i != 2) {
            RangeStepValue defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getVideoZoomValue().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL801.gimbal.zoom…l.videoZoomValue.defaultX");
            return defaultX2;
        }
        RangeStepValue superNightVideo = getCamerasXL801().getGimbal().getZoom().getManual().getVideoZoomValue().getSuperNightVideo();
        Intrinsics.checkNotNullExpressionValue(superNightVideo, "camerasXL801.gimbal.zoom…ZoomValue.superNightVideo");
        return superNightVideo;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    public int getWatermarkTimestamp(@NotNull LensTypeEnum lensTypeEnum, @NotNull PhotoFormatEnum photoFormatEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(photoFormatEnum, "photoFormat");
        return WhenMappings.$EnumSwitchMapping$3[photoFormatEnum.ordinal()] == 1 ? getCamerasXL801().getGimbal().getZoom().getManual().getWatermarkTimestamp().getJPG() : getCamerasXL801().getGimbal().getZoom().getManual().getWatermarkTimestamp().getDefaultX();
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ExposureModeEnum> getExposureModeRange() {
        return CollectionsKt.arrayListOf(new ExposureModeEnum[]{ExposureModeEnum.AUTO, ExposureModeEnum.Shutter, ExposureModeEnum.Aperture});
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ExposureExposureCompensationEnum> getExposureCompensationRange() {
        List<Float> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getExposureCompensation().getDefaultX();
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new ExposureExposureCompensationEnum[]{ExposureExposureCompensationEnum.N30, ExposureExposureCompensationEnum.N20, ExposureExposureCompensationEnum.N10, ExposureExposureCompensationEnum.N00, ExposureExposureCompensationEnum.P10, ExposureExposureCompensationEnum.P20, ExposureExposureCompensationEnum.P30});
        }
        ArrayList<ExposureExposureCompensationEnum> arrayList = new ArrayList<>();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Float f = defaultX.get(i);
                ExposureExposureCompensationEnum.Companion companion = ExposureExposureCompensationEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(f, "shutter");
                arrayList.add(companion.find(f.floatValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ImageISOEnum> getImageISOList(boolean z, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        if (z) {
            List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoISO().getDefaultX();
            list = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…otoISO.defaultX\n        }");
        } else {
            List<Integer> defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getVideoISO().getDefaultX();
            list = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL8…deoISO.defaultX\n        }");
        }
        if (!list.isEmpty()) {
            ArrayList<ImageISOEnum> arrayList = new ArrayList<>();
            int i2 = 0;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i3 = i2 + 1;
                    arrayList.add(ImageISOEnum.Companion.find(list.get(i2).intValue()));
                    if (i3 > size) {
                        break;
                    }
                    i2 = i3;
                }
            }
            return arrayList;
        }
        ArrayList<ImageISOEnum> arrayListArrayListOf = CollectionsKt.arrayListOf(new ImageISOEnum[]{ImageISOEnum.ISO_100, ImageISOEnum.ISO_200, ImageISOEnum.ISO_400, ImageISOEnum.ISO_800, ImageISOEnum.ISO_1600, ImageISOEnum.ISO_2400, ImageISOEnum.ISO_3200, ImageISOEnum.ISO_4800, ImageISOEnum.ISO_6400});
        if (i == CameraPatternEnum.NIGHT.getValue()) {
            arrayListArrayListOf.add(ImageISOEnum.ISO_12800);
            arrayListArrayListOf.add(ImageISOEnum.ISO_17200);
            arrayListArrayListOf.add(ImageISOEnum.ISO_21600);
            arrayListArrayListOf.add(ImageISOEnum.ISO_25600);
            arrayListArrayListOf.add(ImageISOEnum.ISO_30400);
            arrayListArrayListOf.add(ImageISOEnum.ISO_34800);
            arrayListArrayListOf.add(ImageISOEnum.ISO_39600);
            arrayListArrayListOf.add(ImageISOEnum.ISO_44000);
            arrayListArrayListOf.add(ImageISOEnum.ISO_48000);
            arrayListArrayListOf.add(ImageISOEnum.ISO_52000);
            arrayListArrayListOf.add(ImageISOEnum.ISO_56000);
            arrayListArrayListOf.add(ImageISOEnum.ISO_60000);
            arrayListArrayListOf.add(ImageISOEnum.ISO_64000);
        }
        return arrayListArrayListOf;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<ISOModeEnum> getPhotoISOModeRange() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoISOMode().getDefaultX();
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new ISOModeEnum[]{ISOModeEnum.AUTO, ISOModeEnum.MANUAL});
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                ISOModeEnum.Companion companion = ISOModeEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.find(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<ISOModeEnum> getVideoISOModeRange() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getVideoISOMode().getDefaultX();
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new ISOModeEnum[]{ISOModeEnum.AUTO, ISOModeEnum.MANUAL});
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                ISOModeEnum.Companion companion = ISOModeEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.find(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ShutterSpeedEnum> getShutterList(boolean z, int i, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        List<String> listEmptyList = CollectionsKt.emptyList();
        if (z) {
            switch (WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()]) {
                case 1:
                    List<String> single = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getSingle();
                    listEmptyList = single;
                    Intrinsics.checkNotNullExpressionValue(single, "camerasXL801.gimbal.zoom….photoShutterSpeed.single");
                    break;
                case 2:
                    List<String> burst = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getBurst();
                    listEmptyList = burst;
                    Intrinsics.checkNotNullExpressionValue(burst, "camerasXL801.gimbal.zoom…l.photoShutterSpeed.burst");
                    break;
                case 3:
                    List<String> hdr = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getHDR();
                    listEmptyList = hdr;
                    Intrinsics.checkNotNullExpressionValue(hdr, "camerasXL801.gimbal.zoom…ual.photoShutterSpeed.hdr");
                    break;
                case 4:
                    List<String> aeb = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getAEB();
                    listEmptyList = aeb;
                    Intrinsics.checkNotNullExpressionValue(aeb, "camerasXL801.gimbal.zoom…ual.photoShutterSpeed.aeb");
                    break;
                case 5:
                    List<String> nightShot = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getNightShot();
                    listEmptyList = nightShot;
                    Intrinsics.checkNotNullExpressionValue(nightShot, "camerasXL801.gimbal.zoom…otoShutterSpeed.nightShot");
                    break;
                case 6:
                    List<String> linkedZoom = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getLinkedZoom();
                    listEmptyList = linkedZoom;
                    Intrinsics.checkNotNullExpressionValue(linkedZoom, "camerasXL801.gimbal.zoom…toShutterSpeed.linkedZoom");
                    break;
                default:
                    List<String> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getDefaultX();
                    listEmptyList = defaultX;
                    Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.zoom…hotoShutterSpeed.defaultX");
                    break;
            }
            if (listEmptyList.isEmpty()) {
                List<String> defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoShutterSpeed().getDefaultX();
                listEmptyList = defaultX2;
                Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL801.gimbal.zoom…hotoShutterSpeed.defaultX");
            }
        } else {
            if (i == 30) {
                getCamerasXL801().getGimbal().getZoom().getManual().getVideoShutterSpeed().get_$30();
            } else if (i != 60) {
                List<String> defaultX3 = getCamerasXL801().getGimbal().getZoom().getManual().getVideoShutterSpeed().getDefaultX();
                listEmptyList = defaultX3;
                Intrinsics.checkNotNullExpressionValue(defaultX3, "camerasXL801.gimbal.zoom…ideoShutterSpeed.defaultX");
            } else {
                getCamerasXL801().getGimbal().getZoom().getManual().getVideoShutterSpeed().get_$60();
            }
            if (listEmptyList == null || listEmptyList.isEmpty()) {
                List<String> defaultX4 = getCamerasXL801().getGimbal().getZoom().getManual().getVideoShutterSpeed().getDefaultX();
                listEmptyList = defaultX4;
                Intrinsics.checkNotNullExpressionValue(defaultX4, "camerasXL801.gimbal.zoom…ideoShutterSpeed.defaultX");
            }
        }
        ArrayList<ShutterSpeedEnum> arrayList = new ArrayList<>();
        int i2 = 0;
        int size = listEmptyList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i3 = i2 + 1;
                arrayList.add(ShutterSpeedEnum.Companion.find(listEmptyList.get(i2)));
                if (i3 <= size) {
                    i2 = i3;
                }
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<LrisEnum> getApertureRange() {
        return CollectionsKt.arrayListOf(new LrisEnum[]{LrisEnum.LRIS_2_8, LrisEnum.LRIS_3_2, LrisEnum.LRIS_3_5, LrisEnum.LRIS_4_0, LrisEnum.LRIS_4_5, LrisEnum.LRIS_5_0, LrisEnum.LRIS_5_6, LrisEnum.LRIS_6_3, LrisEnum.LRIS_7_1, LrisEnum.LRIS_8_0, LrisEnum.LRIS_9_0, LrisEnum.LRIS_10, LrisEnum.LRIS_11});
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoFormatEnum> getVideoFileFormatRange(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getVideoFileFormat().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getVideoFileFormat().getDefaultX();
        }
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new VideoFormatEnum[]{VideoFormatEnum.MP4});
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                VideoFormatEnum.Companion companion = VideoFormatEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoPivEnum> getPicInVideoIntervalRange(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getPIV().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            getCamerasXL801().getGimbal().getThermal().getManual().getPIV().getDefaultX();
        }
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new VideoPivEnum[]{VideoPivEnum.TIME_3S, VideoPivEnum.TIME_5S, VideoPivEnum.TIME_10S});
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                VideoPivEnum.Companion companion = VideoPivEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.find(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoStandardEnum> getVideoStandardRange(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        List<Integer> defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getVideoStandard().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getVideoStandard().getDefaultX();
        }
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new VideoStandardEnum[]{VideoStandardEnum.PAL, VideoStandardEnum.NTSC});
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                VideoStandardEnum.Companion companion = VideoStandardEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<PhotoFormatEnum> getPhotoFileFormatRange(@NotNull LensTypeEnum lensTypeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            List<Integer> defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getPhotoFileFormat().getDefaultX();
            if (defaultX == null || defaultX.isEmpty()) {
                return CollectionsKt.arrayListOf(new PhotoFormatEnum[]{PhotoFormatEnum.JPG});
            }
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            int size = defaultX.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i2 = i + 1;
                    Integer num = defaultX.get(i);
                    PhotoFormatEnum.Companion companion = PhotoFormatEnum.Companion;
                    Intrinsics.checkNotNullExpressionValue(num, "shutter");
                    arrayList.add(companion.findEnum(num.intValue()));
                    if (i2 > size) {
                        break;
                    }
                    i = i2;
                }
            }
        } else {
            List<Integer> single = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()] == 1 ? getCamerasXL801().getGimbal().getZoom().getManual().getPhotoFileFormat().getSingle() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoFileFormat().getDefaultX();
            if (single == null || single.isEmpty()) {
                return CollectionsKt.arrayListOf(new PhotoFormatEnum[]{PhotoFormatEnum.JPG});
            }
            arrayList = arrayList;
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            int size2 = single.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i4 = i3 + 1;
                    Integer num2 = single.get(i3);
                    PhotoFormatEnum.Companion companion2 = PhotoFormatEnum.Companion;
                    Intrinsics.checkNotNullExpressionValue(num2, "shutter");
                    arrayList.add(companion2.findEnum(num2.intValue()));
                    if (i4 > size2) {
                        break;
                    }
                    i3 = i4;
                }
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoBurstCountRange(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        List<Integer> photoBurstCount = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoBurstCount();
        Intrinsics.checkNotNullExpressionValue(photoBurstCount, "camerasXL801.gimbal.zoom.manual.photoBurstCount");
        return photoBurstCount;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoAEBCaptureCountRange() {
        List<Integer> aEBCaptureCount = getCamerasXL801().getGimbal().getZoom().getManual().getAEBCaptureCount();
        Intrinsics.checkNotNullExpressionValue(aEBCaptureCount, "camerasXL801.gimbal.zoom.manual.aebCaptureCount");
        return aEBCaptureCount;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoIntervalParamRange(@NotNull LensTypeEnum lensTypeEnum) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        if (lensTypeEnum == LensTypeEnum.Zoom) {
            List<Integer> timeLapseInterval = getCamerasXL801().getGimbal().getZoom().getManual().getTimeLapseInterval();
            list = timeLapseInterval;
            Intrinsics.checkNotNullExpressionValue(timeLapseInterval, "{\n            camerasXL8…meLapseInterval\n        }");
        } else {
            List<Integer> timeLapseInterval2 = getCamerasXL801().getGimbal().getThermal().getManual().getTimeLapseInterval();
            list = timeLapseInterval2;
            Intrinsics.checkNotNullExpressionValue(timeLapseInterval2, "{\n            camerasXL8…meLapseInterval\n        }");
        }
        return list;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<WhiteBalanceEnum> getWhiteBalanceList() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getWhiteBalance().getDefaultX();
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new WhiteBalanceEnum[]{WhiteBalanceEnum.AUTO, WhiteBalanceEnum.SUNNY, WhiteBalanceEnum.CLOUDY, WhiteBalanceEnum.INCANDESCENT, WhiteBalanceEnum.FLUORESCENT, WhiteBalanceEnum.CUSTOM});
        }
        ArrayList<WhiteBalanceEnum> arrayList = new ArrayList<>();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Integer num = defaultX.get(i);
                WhiteBalanceEnum.Companion companion = WhiteBalanceEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "shutter");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getCustomColorTemperatureRange() {
        RangeStepIntValue defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getWhiteBalanceColorTem().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.zoom…eBalanceColorTem.defaultX");
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogModeEnum> getDehazeModeRange() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getDehazeMode().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.zoom…anual.dehazeMode.defaultX");
        return dehazeModeConverter(defaultX);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogEnum> getDehazeSettingSwitchRange() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getDehaze().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL801.gimbal.zoom.manual.dehaze.defaultX");
        return dehazeConverter(defaultX);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogEnum> getDehazeSettingSwitchMergeRange() {
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getDehazeMode().getDefaultX();
        if (defaultX != null) {
            DefogModeEnum defogModeEnum = DefogModeEnum.DEFOG_CLOSE;
            if (defaultX.contains(Integer.valueOf(defogModeEnum.getValue())) && getCamerasXL801().getGimbal().getZoom().getManual().getDehaze().getDefaultX() != null && !getCamerasXL801().getGimbal().getZoom().getManual().getDehaze().getDefaultX().contains(Integer.valueOf(defogModeEnum.getValue()))) {
                getCamerasXL801().getGimbal().getZoom().getManual().getDehaze().getDefaultX().add(0, Integer.valueOf(defogModeEnum.getValue()));
            }
        }
        List<Integer> defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getDehaze().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL801.gimbal.zoom.manual.dehaze.defaultX");
        return dehazeConverter(defaultX2);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getAntiFlickerRange() {
        List<Integer> antiFlicker = getCamerasXL801().getGimbal().getZoom().getManual().getAntiFlicker();
        Intrinsics.checkNotNullExpressionValue(antiFlicker, "camerasXL801.gimbal.zoom.manual.antiFlicker");
        return antiFlicker;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoTransMissionModeEnum> getTransferMode() {
        ArrayList arrayList = new ArrayList();
        List<Integer> transferMode = getCamerasXL801().getGimbal().getZoom().getManual().getTransferMode();
        if (!(transferMode == null || transferMode.isEmpty())) {
            List<Integer> transferMode2 = getCamerasXL801().getGimbal().getZoom().getManual().getTransferMode();
            Intrinsics.checkNotNullExpressionValue(transferMode2, "camerasXL801.gimbal.zoom.manual.transferMode");
            for (Integer num : transferMode2) {
                VideoTransMissionModeEnum.Companion companion = VideoTransMissionModeEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "it");
                arrayList.add(companion.findEnum(num.intValue()));
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<PhotoResolutionEnum> getPhotoResolution(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            List<String> defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "resolutionList");
            return photoResolutionEnumConverter(defaultX);
        }
        if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            List<String> defaultX2 = getCamerasXL801().getGimbal().getZoom().getTask().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "resolutionList");
            return photoResolutionEnumConverter(defaultX2);
        }
        int i = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
        List<String> defaultX3 = i != 2 ? i != 4 ? i != 6 ? i != 7 ? getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getDefaultX() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getNightShot() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getAEB() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getBust();
        if (defaultX3 == null || defaultX3.isEmpty()) {
            defaultX3 = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getDefaultX();
        }
        Intrinsics.checkNotNullExpressionValue(defaultX3, "resolutionList");
        return photoResolutionEnumConverter(defaultX3);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<PhotoResolution> getPhotoResolutionTwice(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            List<String> defaultX = getCamerasXL801().getGimbal().getThermal().getManual().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "resolutionList");
            return photoResolutionConverter(defaultX);
        }
        if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            List<String> defaultX2 = getCamerasXL801().getGimbal().getZoom().getTask().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "resolutionList");
            return photoResolutionConverter(defaultX2);
        }
        int i = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
        List<String> defaultX3 = i != 2 ? i != 4 ? i != 6 ? i != 7 ? getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getDefaultX() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getNightShot() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getAEB() : getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getBust();
        if (defaultX3 == null || defaultX3.isEmpty()) {
            defaultX3 = getCamerasXL801().getGimbal().getZoom().getManual().getPhotoResolution().getDefaultX();
        }
        Intrinsics.checkNotNullExpressionValue(defaultX3, "resolutionList");
        return photoResolutionConverter(defaultX3);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getSharpnessRange(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        List<Integer> burst;
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        switch (WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()]) {
            case 2:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getBurst();
                break;
            case 3:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getHDR();
                break;
            case 4:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getAEB();
                break;
            case 5:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getNightShot();
                break;
            default:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getSharpness().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…rpness.defaultX\n        }");
        } else {
            Intrinsics.checkNotNullExpressionValue(burst, "{\n            sharpnessList\n        }");
        }
        return burst;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getContrastRange(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        List<Integer> burst;
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        switch (WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()]) {
            case 2:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getBurst();
                break;
            case 3:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getHDR();
                break;
            case 4:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getAEB();
                break;
            case 5:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getNightShot();
                break;
            default:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getContrast().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…ntrast.defaultX\n        }");
        } else {
            Intrinsics.checkNotNullExpressionValue(burst, "{\n            contrastList\n        }");
        }
        return burst;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getSaturationRange(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        List<Integer> burst;
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        switch (WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()]) {
            case 2:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getBurst();
                break;
            case 3:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getHDR();
                break;
            case 4:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getAEB();
                break;
            case 5:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getNightShot();
                break;
            default:
                burst = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getSaturation().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL8…ration.defaultX\n        }");
        } else {
            Intrinsics.checkNotNullExpressionValue(burst, "{\n            saturationList\n        }");
        }
        return burst;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getLensFocusModeRange(@NotNull CameraModeEnum cameraModeEnum) {
        Intrinsics.checkNotNullParameter(cameraModeEnum, "modeEnum");
        int i = WhenMappings.$EnumSwitchMapping$1[cameraModeEnum.ordinal()];
        List<Integer> defaultX = i != 1 ? i != 3 ? getCamerasXL801().getGimbal().getZoom().getManual().getLensFocusMode().getDefaultX() : getCamerasXL801().getGimbal().getZoom().getManual().getLensFocusMode().getTimeLapse() : getCamerasXL801().getGimbal().getZoom().getManual().getLensFocusMode().getSingle();
        if (defaultX == null || defaultX.isEmpty()) {
            List<Integer> defaultX2 = getCamerasXL801().getGimbal().getZoom().getManual().getLensFocusMode().getDefaultX();
            defaultX = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL8…usMode.defaultX\n        }");
        } else {
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            lensFocusList\n        }");
        }
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<ThermalColorEnum> supportedIrColor() {
        ArrayList arrayList = new ArrayList();
        List<Integer> irColor = getCamerasXL801().getGimbal().getThermal().getManual().getIrColor();
        int i = 0;
        int size = irColor.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                ThermalColorEnum.Companion companion = ThermalColorEnum.Companion;
                Integer num = irColor.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "irColorList[x]");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<IRTempModeEnum> getThermalIRTempMode() {
        ArrayList arrayList = new ArrayList();
        List<Integer> iRTempMode = getCamerasXL801().getGimbal().getThermal().getManual().getIRTempMode();
        int i = 0;
        int size = iRTempMode.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                IRTempModeEnum.Companion companion = IRTempModeEnum.Companion;
                Integer num = iRTempMode.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "irColorList[x]");
                arrayList.add(companion.find(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public IrImageMode getThermalIrImageMode() {
        IrImageMode irImageMode = getCamerasXL801().getGimbal().getThermal().getManual().getIrImageMode();
        Intrinsics.checkNotNullExpressionValue(irImageMode, "camerasXL801.gimbal.thermal.manual.irImageMode");
        return irImageMode;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getThermalIrImageEnhance() {
        RangeStepIntValue irImageEnhance = getCamerasXL801().getGimbal().getThermal().getManual().getIrImageEnhance();
        Intrinsics.checkNotNullExpressionValue(irImageEnhance, "camerasXL801.gimbal.thermal.manual.irImageEnhance");
        return irImageEnhance;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getThermalIrNr() {
        List<Integer> irNr = getCamerasXL801().getGimbal().getThermal().getManual().getIrNr();
        Intrinsics.checkNotNullExpressionValue(irNr, "camerasXL801.gimbal.thermal.manual.irNr");
        return irNr;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public IrGain getIrGain() {
        IrGain irGain = getCamerasXL801().getGimbal().getThermal().getManual().getIrGain();
        Intrinsics.checkNotNullExpressionValue(irGain, "camerasXL801.gimbal.thermal.manual.irGain");
        return irGain;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getIrIsoThermMode() {
        List<Integer> irIsoThermMode = getCamerasXL801().getGimbal().getThermal().getManual().getIrIsoThermMode();
        Intrinsics.checkNotNullExpressionValue(irIsoThermMode, "camerasXL801.gimbal.thermal.manual.irIsoThermMode");
        return irIsoThermMode;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public IRHotColdValue getIrTempAlarm() {
        IRHotColdValue irTempAlarm = getCamerasXL801().getGimbal().getThermal().getManual().getIrTempAlarm();
        Intrinsics.checkNotNullExpressionValue(irTempAlarm, "camerasXL801.gimbal.thermal.manual.irTempAlarm");
        return irTempAlarm;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getIrNrEmit() {
        RangeStepIntValue irNrEmit = getCamerasXL801().getGimbal().getThermal().getManual().getIrNrEmit();
        Intrinsics.checkNotNullExpressionValue(irNrEmit, "camerasXL801.gimbal.thermal.manual.irNrEmit");
        return irNrEmit;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoCompressStandardEnum> getVideoFileCompressionStandard() {
        ArrayList arrayList = new ArrayList();
        List<Integer> defaultX = getCamerasXL801().getGimbal().getZoom().getManual().getVideoComprassionStandard().getDefaultX();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                VideoCompressStandardEnum.Companion companion = VideoCompressStandardEnum.Companion;
                Integer num = defaultX.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "defaultXList[x]");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<StorageTypeEnum> getStorageType(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        ArrayList arrayList = new ArrayList();
        List<Integer> storageType = getCamerasXL801().getGimbal().getZoom().getManual().getStorageType();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            storageType = getCamerasXL801().getGimbal().getThermal().getManual().getStorageType();
        }
        int i = 0;
        int size = storageType.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                StorageTypeEnum.Companion companion = StorageTypeEnum.Companion;
                Integer num = storageType.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "storageTypeList[x]");
                arrayList.add(companion.findEnum(num.intValue()));
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public String getVersion() {
        String verion = getCamerasXL801().getGimbal().getVerion();
        Intrinsics.checkNotNullExpressionValue(verion, "camerasXL801.gimbal.verion");
        return verion;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    public int getCameraID(@NotNull LensTypeEnum lensTypeEnum, @NotNull String str) {
        ICameraAbilitySetManager cameraAbilitySetManger;
        Map<LensTypeEnum, Integer> gimbals;
        Integer num;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(str, "gimbal");
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getFirstDroneDevice();
        if (firstDroneDevice == null || (cameraAbilitySetManger = firstDroneDevice.getCameraAbilitySetManger()) == null || (gimbals = cameraAbilitySetManger.getGimbals(GimbalTypeEnum.Companion.find(str))) == null || (num = gimbals.get(lensTypeEnum)) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    public int getPlayerID(@NotNull LensTypeEnum lensTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        int i = WhenMappings.$EnumSwitchMapping$5[lensTypeEnum.ordinal()];
        return (i == 1 || i == 2 || i != 3) ? SDKConstants.STREAM_CHANNEL_16110 : SDKConstants.STREAM_CHANNEL_16115;
    }
}
