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
import com.autel.drone.sdk.vmodelx.module.camera.bean.CamerasXL715;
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

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n��\n\u0002\u0010!\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018�� t2\u00020\u0001:\u0001tB\u0005¢\u0006\u0002\u0010\u0002J$\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\rH\u0016J0\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u0019j\b\u0012\u0004\u0012\u00020!`\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020(H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\u0018\u0010,\u001a\u0012\u0012\u0004\u0012\u00020-0\u0019j\b\u0012\u0004\u0012\u00020-`\u001bH\u0016J\u0018\u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0\u0019j\b\u0012\u0004\u0012\u00020/`\u001bH\u0016J&\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00132\u0006\u0010\"\u001a\u00020#2\u0006\u00102\u001a\u0002032\u0006\u0010$\u001a\u00020!H\u0016J0\u00104\u001a\u0012\u0012\u0004\u0012\u0002050\u0019j\b\u0012\u0004\u0012\u000205`\u001b2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0016J\b\u00109\u001a\u00020:H\u0016J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\b\u0010<\u001a\u00020(H\u0016J\b\u0010=\u001a\u00020>H\u0016J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010$\u001a\u00020!H\u0016J\b\u0010@\u001a\u00020(H\u0016J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u0002030\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u0013H\u0016J\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J&\u0010G\u001a\b\u0012\u0004\u0012\u0002010\f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J&\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010J\u001a\u00020K2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020M0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010N\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J&\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020QH\u0016J\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010$\u001a\u00020%H\u0016J0\u0010T\u001a\u0012\u0012\u0004\u0012\u00020U0\u0019j\b\u0012\u0004\u0012\u00020U`\u001b2\u0006\u00106\u001a\u0002072\u0006\u0010V\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u0013H\u0016J\b\u0010[\u001a\u00020(H\u0016J\b\u0010\\\u001a\u00020]H\u0016J\u000e\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\fH\u0016J\u000e\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\u0013H\u0016J\b\u0010a\u001a\u00020\rH\u0016J\u000e\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u0013H\u0016J\u0016\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u0010f\u001a\b\u0012\u0004\u0012\u00020E0\u0013H\u0016J\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010i\u001a\u00020K2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010j\u001a\u00020kH\u0016J\u0018\u0010l\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00102\u001a\u000203H\u0016J\u0018\u0010m\u001a\u0012\u0012\u0004\u0012\u00020n0\u0019j\b\u0012\u0004\u0012\u00020n`\u001bH\u0016J\u001c\u0010o\u001a\b\u0012\u0004\u0012\u00020I0\f2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\u001c\u0010q\u001a\b\u0012\u0004\u0012\u0002010\f2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006u"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/CameraXL715Support;", "Lcom/autel/drone/sdk/vmodelx/module/camera/ICameraSupport;", "()V", "camerasXL715", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL715;", "getCamerasXL715", "()Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL715;", "setCamerasXL715", "(Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL715;)V", "convertToRateList", "", "resolutionList", "", "", "rateList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FrameBean;", "dehazeConverter", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;", "dehaze", "", "", "dehazeModeConverter", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogModeEnum;", "getAntiFlickerRange", "getApertureRange", "Ljava/util/ArrayList;", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LrisEnum;", "Lkotlin/collections/ArrayList;", "getCameraID", "lensType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;", "gimbal", "getCameraModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraModeEnum;", "flightMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/FightModeEnum;", "modeEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TakePhotoModeEnum;", "getContrastRange", "getCustomColorTemperatureRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepIntValue;", "getDehazeModeRange", "getDehazeSettingSwitchMergeRange", "getDehazeSettingSwitchRange", "getExposureCompensationRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureExposureCompensationEnum;", "getExposureModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ExposureModeEnum;", "getHDRSupportPhoto", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "photoFormat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "getImageISOList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum;", "isPhoto", "", "pattern", "getIrGain", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrGain;", "getIrIsoThermMode", "getIrNrEmit", "getIrTempAlarm", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRHotColdValue;", "getLensFocusModeRange", "getManualFocus", "getPhotoAEBCaptureCountRange", "getPhotoBurstCountRange", "getPhotoFileFormatRange", "getPhotoISOModeRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ISOModeEnum;", "getPhotoIntervalParamRange", "getPhotoResolution", "getPhotoResolutionTwice", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolution;", "getPhotoZoom", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepValue;", "getPicInVideoIntervalRange", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoPivEnum;", "getPlayerID", "getResolutionAndFrameRate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionFrameBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordModeEnum;", "getSaturationRange", "getSharpnessRange", "getShutterList", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ShutterSpeedEnum;", "fps", "getStorageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "getThermalIRTempMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IRTempModeEnum;", "getThermalIrImageEnhance", "getThermalIrImageMode", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode;", "getThermalIrNr", "getTransferMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/VideoTransMissionModeEnum;", "getVersion", "getVideoFileCompressionStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "getVideoFileFormatRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoFormatEnum;", "getVideoISOModeRange", "getVideoStandardRange", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "getVideoZoom", "videoZoomType", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/VideoZoomTypeEnum;", "getWatermarkTimestamp", "getWhiteBalanceList", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "photoResolutionConverter", "photoResolution", "photoResolutionEnumConverter", "supportedIrColor", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalColorEnum;", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL715Support.class */
public final class CameraXL715Support implements ICameraSupport {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String TAG = "CameraXL715Support";
    public CamerasXL715 camerasXL715;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/CameraXL715Support$Companion;", "", "()V", "TAG", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL715Support$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/CameraXL715Support$WhenMappings.class */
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
            iArr6[LensTypeEnum.WideAngle.ordinal()] = 1;
            iArr6[LensTypeEnum.TeleZoom.ordinal()] = 2;
            iArr6[LensTypeEnum.Zoom.ordinal()] = 3;
            iArr6[LensTypeEnum.Thermal.ordinal()] = 4;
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
    public final CamerasXL715 getCamerasXL715() {
        CamerasXL715 camerasXL715 = this.camerasXL715;
        if (camerasXL715 != null) {
            return camerasXL715;
        }
        Intrinsics.throwUninitializedPropertyAccessException("camerasXL715");
        return null;
    }

    public final void setCamerasXL715(@NotNull CamerasXL715 camerasXL715) {
        Intrinsics.checkNotNullParameter(camerasXL715, "<set-?>");
        this.camerasXL715 = camerasXL715;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoResolutionFrameBean> getResolutionAndFrameRate(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull RecordModeEnum recordModeEnum) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(recordModeEnum, "modeEnum");
        ArrayList arrayList = new ArrayList();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            HashMap<String, List<String>> defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.ther…tionAndFrameRate.defaultX");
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
        } else if (lensTypeEnum == LensTypeEnum.TeleZoom) {
            HashMap<String, List<String>> defaultX2 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL715.gimbal.tele…tionAndFrameRate.defaultX");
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
        } else if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            HashMap<String, List<String>> defaultX3 = getCamerasXL715().getGimbal().getWideAngle().getTask().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX3, "camerasXL715.gimbal.wide…tionAndFrameRate.defaultX");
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
        } else {
            HashMap<String, List<String>> defaultX4 = getCamerasXL715().getGimbal().getWideAngle().getManual().getResolutionAndFrameRate().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX4, "camerasXL715.gimbal.wide…tionAndFrameRate.defaultX");
            for (Map.Entry<String, List<String>> entry4 : defaultX4.entrySet()) {
                String key4 = entry4.getKey();
                List<String> value4 = entry4.getValue();
                List<String> list4 = value4;
                ArrayList arrayList8 = new ArrayList();
                if (value4 == null) {
                    list4 = arrayList;
                    ArrayList arrayList9 = new ArrayList();
                }
                convertToRateList(list4, arrayList8);
                VideoResolutionEnum.Companion companion4 = VideoResolutionEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(key4, "k");
                arrayList.add(new VideoResolutionFrameBean(companion4.findEnum(key4), arrayList8));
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
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getWorkMode().getDefaultX();
        TakePhotoModeEnum takePhotoModeEnum2 = TakePhotoModeEnum.HDR;
        if (takePhotoModeEnum == takePhotoModeEnum2) {
            defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getWorkMode().getHdr();
        }
        if (fightModeEnum == FightModeEnum.Task) {
            defaultX = getCamerasXL715().getGimbal().getWideAngle().getTask().getWorkMode().getDefaultX();
            if (takePhotoModeEnum == takePhotoModeEnum2) {
                defaultX = getCamerasXL715().getGimbal().getWideAngle().getTask().getWorkMode().getHdr();
            }
        }
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getWorkMode().getDefaultX();
            if (takePhotoModeEnum == takePhotoModeEnum2) {
                defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getWorkMode().getHdr();
            }
        }
        if (lensTypeEnum == LensTypeEnum.TeleZoom) {
            defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getWorkMode().getDefaultX();
            if (takePhotoModeEnum == takePhotoModeEnum2) {
                defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getWorkMode().getHdr();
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
        RangeStepIntValue defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getManualFocus().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.wide…nual.manualFocus.defaultX");
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepValue getPhotoZoom(@NotNull LensTypeEnum lensTypeEnum) {
        RangeStepValue rangeStepValue;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            RangeStepValue defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getPhotoZoomValue().getDefaultX();
            rangeStepValue = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…mValue.defaultX\n        }");
        } else if (lensTypeEnum == LensTypeEnum.TeleZoom) {
            RangeStepValue defaultX2 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoZoomValue().getDefaultX();
            rangeStepValue = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL7…mValue.defaultX\n        }");
        } else {
            RangeStepValue defaultX3 = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoZoomValue().getDefaultX();
            rangeStepValue = defaultX3;
            Intrinsics.checkNotNullExpressionValue(defaultX3, "{\n            camerasXL7…mValue.defaultX\n        }");
        }
        return rangeStepValue;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepValue getVideoZoom(@NotNull LensTypeEnum lensTypeEnum, @NotNull VideoZoomTypeEnum videoZoomTypeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(videoZoomTypeEnum, "videoZoomType");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            RangeStepValue defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getVideoZoomValue().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…mValue.defaultX\n        }");
            return defaultX;
        }
        if (lensTypeEnum != LensTypeEnum.TeleZoom) {
            RangeStepValue defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getVideoZoomValue().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL715.gimbal.wide…l.videoZoomValue.defaultX");
            return defaultX2;
        }
        int i = WhenMappings.$EnumSwitchMapping$2[videoZoomTypeEnum.ordinal()];
        if (i == 1) {
            RangeStepValue rangeStepValue = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoZoomValue().get_$8k25();
            Intrinsics.checkNotNullExpressionValue(rangeStepValue, "camerasXL715.gimbal.tele…l.videoZoomValue.`_$8k25`");
            return rangeStepValue;
        }
        if (i != 2) {
            RangeStepValue defaultX3 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoZoomValue().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX3, "camerasXL715.gimbal.tele…l.videoZoomValue.defaultX");
            return defaultX3;
        }
        RangeStepValue superNightVideo = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoZoomValue().getSuperNightVideo();
        Intrinsics.checkNotNullExpressionValue(superNightVideo, "camerasXL715.gimbal.tele…ZoomValue.superNightVideo");
        return superNightVideo;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    public int getWatermarkTimestamp(@NotNull LensTypeEnum lensTypeEnum, @NotNull PhotoFormatEnum photoFormatEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(photoFormatEnum, "photoFormat");
        if (WhenMappings.$EnumSwitchMapping$3[photoFormatEnum.ordinal()] == 1) {
            Integer jpg = getCamerasXL715().getGimbal().getWideAngle().getManual().getWatermarkTimestamp().getJpg();
            Intrinsics.checkNotNullExpressionValue(jpg, "camerasXL715.gimbal.wide…al.watermarkTimestamp.jpg");
            return jpg.intValue();
        }
        Integer defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getWatermarkTimestamp().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "{\n                camera…mp.defaultX\n            }");
        return defaultX.intValue();
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ExposureModeEnum> getExposureModeRange() {
        return CollectionsKt.arrayListOf(new ExposureModeEnum[]{ExposureModeEnum.AUTO, ExposureModeEnum.Shutter, ExposureModeEnum.Aperture});
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<ExposureExposureCompensationEnum> getExposureCompensationRange() {
        List<Double> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getExposureCompensation().getDefaultX();
        if (defaultX.isEmpty()) {
            return CollectionsKt.arrayListOf(new ExposureExposureCompensationEnum[]{ExposureExposureCompensationEnum.N30, ExposureExposureCompensationEnum.N20, ExposureExposureCompensationEnum.N10, ExposureExposureCompensationEnum.N00, ExposureExposureCompensationEnum.P10, ExposureExposureCompensationEnum.P20, ExposureExposureCompensationEnum.P30});
        }
        ArrayList<ExposureExposureCompensationEnum> arrayList = new ArrayList<>();
        int i = 0;
        int size = defaultX.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                arrayList.add(ExposureExposureCompensationEnum.Companion.find((float) defaultX.get(i).doubleValue()));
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
            List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoISO().getDefaultX();
            list = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…otoISO.defaultX\n        }");
        } else {
            List<Integer> defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getVideoISO().getDefaultX();
            list = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL7…deoISO.defaultX\n        }");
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
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoISOMode().getDefaultX();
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
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getVideoISOMode().getDefaultX();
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
                    List<String> single = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getSingle();
                    listEmptyList = single;
                    Intrinsics.checkNotNullExpressionValue(single, "camerasXL715.gimbal.wide….photoShutterSpeed.single");
                    break;
                case 2:
                    List<String> burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getBurst();
                    listEmptyList = burst;
                    Intrinsics.checkNotNullExpressionValue(burst, "camerasXL715.gimbal.wide…l.photoShutterSpeed.burst");
                    break;
                case 3:
                    List<String> hdr = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getHdr();
                    listEmptyList = hdr;
                    Intrinsics.checkNotNullExpressionValue(hdr, "camerasXL715.gimbal.wide…ual.photoShutterSpeed.hdr");
                    break;
                case 4:
                    List<String> aeb = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getAeb();
                    listEmptyList = aeb;
                    Intrinsics.checkNotNullExpressionValue(aeb, "camerasXL715.gimbal.wide…ual.photoShutterSpeed.aeb");
                    break;
                case 5:
                    List<String> nightShot = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getNightShot();
                    listEmptyList = nightShot;
                    Intrinsics.checkNotNullExpressionValue(nightShot, "camerasXL715.gimbal.wide…otoShutterSpeed.nightShot");
                    break;
                case 6:
                    List<String> linkedZoom = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getLinkedZoom();
                    listEmptyList = linkedZoom;
                    Intrinsics.checkNotNullExpressionValue(linkedZoom, "camerasXL715.gimbal.wide…toShutterSpeed.linkedZoom");
                    break;
                default:
                    List<String> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getDefaultX();
                    listEmptyList = defaultX;
                    Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.wide…hotoShutterSpeed.defaultX");
                    break;
            }
            if (listEmptyList.isEmpty()) {
                List<String> defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoShutterSpeed().getDefaultX();
                listEmptyList = defaultX2;
                Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL715.gimbal.wide…hotoShutterSpeed.defaultX");
            }
        } else {
            if (i == 30) {
                getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoShutterSpeed().get_$30();
            } else if (i != 60) {
                List<String> defaultX3 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoShutterSpeed().getDefaultX();
                listEmptyList = defaultX3;
                Intrinsics.checkNotNullExpressionValue(defaultX3, "camerasXL715.gimbal.tele…ideoShutterSpeed.defaultX");
            } else {
                getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoShutterSpeed().get_$60();
            }
            if (listEmptyList == null || listEmptyList.isEmpty()) {
                List<String> defaultX4 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoShutterSpeed().getDefaultX();
                listEmptyList = defaultX4;
                Intrinsics.checkNotNullExpressionValue(defaultX4, "camerasXL715.gimbal.tele…ideoShutterSpeed.defaultX");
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
        List<Integer> defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoFileFormat().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getVideoFileFormat().getDefaultX();
        } else if (lensTypeEnum == LensTypeEnum.WideAngle) {
            defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getVideoFileFormat().getDefaultX();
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
        List<Integer> defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getPiv().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            getCamerasXL715().getGimbal().getThermal().getManual().getPiv().getDefaultX();
        } else if (lensTypeEnum == LensTypeEnum.WideAngle) {
            getCamerasXL715().getGimbal().getWideAngle().getManual().getPiv().getDefaultX();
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
        List<Integer> defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getVideoStandard().getDefaultX();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getVideoStandard().getDefaultX();
        } else if (lensTypeEnum == LensTypeEnum.WideAngle) {
            getCamerasXL715().getGimbal().getWideAngle().getManual().getVideoStandard().getDefaultX();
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
            List<Integer> defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getPhotoFileFormat().getDefaultX();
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
        } else if (lensTypeEnum == LensTypeEnum.WideAngle) {
            List<Integer> single = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()] == 1 ? getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoFileFormat().getSingle() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoFileFormat().getDefaultX();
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
        } else {
            List<Integer> single2 = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()] == 1 ? getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoFileFormat().getSingle() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoFileFormat().getDefaultX();
            if (single2 == null || single2.isEmpty()) {
                return CollectionsKt.arrayListOf(new PhotoFormatEnum[]{PhotoFormatEnum.JPG});
            }
            arrayList = arrayList;
            ArrayList arrayList4 = new ArrayList();
            int i5 = 0;
            int size3 = single2.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i6 = i5 + 1;
                    Integer num3 = single2.get(i5);
                    PhotoFormatEnum.Companion companion3 = PhotoFormatEnum.Companion;
                    Intrinsics.checkNotNullExpressionValue(num3, "shutter");
                    arrayList.add(companion3.findEnum(num3.intValue()));
                    if (i6 > size3) {
                        break;
                    }
                    i5 = i6;
                }
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoBurstCountRange(@NotNull LensTypeEnum lensTypeEnum) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        int i = WhenMappings.$EnumSwitchMapping$5[lensTypeEnum.ordinal()];
        if (i == 1 || i != 2) {
            List<Integer> photoBurstCount = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoBurstCount();
            list = photoBurstCount;
            Intrinsics.checkNotNullExpressionValue(photoBurstCount, "camerasXL715.gimbal.wide…le.manual.photoBurstCount");
        } else {
            List<Integer> photoBurstCount2 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoBurstCount();
            list = photoBurstCount2;
            Intrinsics.checkNotNullExpressionValue(photoBurstCount2, "camerasXL715.gimbal.tele…om.manual.photoBurstCount");
        }
        return list;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoAEBCaptureCountRange() {
        List<Integer> list = getCamerasXL715().getGimbal().getWideAngle().getManual().getaEBCaptureCount();
        Intrinsics.checkNotNullExpressionValue(list, "camerasXL715.gimbal.wide…nual.getaEBCaptureCount()");
        return list;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getPhotoIntervalParamRange(@NotNull LensTypeEnum lensTypeEnum) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        if (lensTypeEnum == LensTypeEnum.TeleZoom) {
            List<Integer> timeLapseInterval = getCamerasXL715().getGimbal().getTeleZoom().getManual().getTimeLapseInterval();
            list = timeLapseInterval;
            Intrinsics.checkNotNullExpressionValue(timeLapseInterval, "{\n            camerasXL7…meLapseInterval\n        }");
        } else if (lensTypeEnum == LensTypeEnum.WideAngle) {
            List<Integer> timeLapseInterval2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getTimeLapseInterval();
            list = timeLapseInterval2;
            Intrinsics.checkNotNullExpressionValue(timeLapseInterval2, "{\n            camerasXL7…meLapseInterval\n        }");
        } else {
            List<Integer> timeLapseInterval3 = getCamerasXL715().getGimbal().getThermal().getManual().getTimeLapseInterval();
            list = timeLapseInterval3;
            Intrinsics.checkNotNullExpressionValue(timeLapseInterval3, "{\n            camerasXL7…meLapseInterval\n        }");
        }
        return list;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public ArrayList<WhiteBalanceEnum> getWhiteBalanceList() {
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getWhiteBalance().getDefaultX();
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
        RangeStepIntValue defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getWhiteBalanceColorTem().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.tele…eBalanceColorTem.defaultX");
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogModeEnum> getDehazeModeRange() {
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getDehazeMode().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.wide…anual.dehazeMode.defaultX");
        return dehazeModeConverter(defaultX);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogEnum> getDehazeSettingSwitchRange() {
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getDehaze().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX, "camerasXL715.gimbal.wide…le.manual.dehaze.defaultX");
        return dehazeConverter(defaultX);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<DefogEnum> getDehazeSettingSwitchMergeRange() {
        List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getDehazeMode().getDefaultX();
        if (defaultX != null) {
            DefogModeEnum defogModeEnum = DefogModeEnum.DEFOG_CLOSE;
            if (defaultX.contains(Integer.valueOf(defogModeEnum.getValue())) && getCamerasXL715().getGimbal().getWideAngle().getManual().getDehaze().getDefaultX() != null && !getCamerasXL715().getGimbal().getWideAngle().getManual().getDehaze().getDefaultX().contains(Integer.valueOf(defogModeEnum.getValue()))) {
                getCamerasXL715().getGimbal().getWideAngle().getManual().getDehaze().getDefaultX().add(0, Integer.valueOf(defogModeEnum.getValue()));
            }
        }
        List<Integer> defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getDehaze().getDefaultX();
        Intrinsics.checkNotNullExpressionValue(defaultX2, "camerasXL715.gimbal.wide…le.manual.dehaze.defaultX");
        return dehazeConverter(defaultX2);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getAntiFlickerRange() {
        List<Integer> antiFlicker = getCamerasXL715().getGimbal().getWideAngle().getManual().getAntiFlicker();
        Intrinsics.checkNotNullExpressionValue(antiFlicker, "camerasXL715.gimbal.wideAngle.manual.antiFlicker");
        return antiFlicker;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoTransMissionModeEnum> getTransferMode() {
        ArrayList arrayList = new ArrayList();
        List<Integer> transferMode = getCamerasXL715().getGimbal().getWideAngle().getManual().getTransferMode();
        if (!(transferMode == null || transferMode.isEmpty())) {
            List<Integer> transferMode2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getTransferMode();
            Intrinsics.checkNotNullExpressionValue(transferMode2, "camerasXL715.gimbal.wideAngle.manual.transferMode");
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
            List<String> defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "resolutionList");
            return photoResolutionEnumConverter(defaultX);
        }
        if (lensTypeEnum == LensTypeEnum.TeleZoom) {
            if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
                List<String> defaultX2 = getCamerasXL715().getGimbal().getTeleZoom().getTask().getPhotoResolution().getDefaultX();
                Intrinsics.checkNotNullExpressionValue(defaultX2, "resolutionList");
                return photoResolutionEnumConverter(defaultX2);
            }
            int i = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
            List<String> defaultX3 = i != 2 ? i != 4 ? i != 6 ? i != 7 ? getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getDefaultX() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getNightShot() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getAeb() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getBust();
            if (defaultX3 == null || defaultX3.isEmpty()) {
                defaultX3 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getDefaultX();
            }
            Intrinsics.checkNotNullExpressionValue(defaultX3, "resolutionList");
            return photoResolutionEnumConverter(defaultX3);
        }
        if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            List<String> defaultX4 = getCamerasXL715().getGimbal().getWideAngle().getTask().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX4, "resolutionList");
            return photoResolutionEnumConverter(defaultX4);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
        List<String> defaultX5 = i2 != 2 ? i2 != 4 ? i2 != 6 ? i2 != 7 ? getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getDefaultX() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getNightShot() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getAeb() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getBust();
        if (defaultX5 == null || defaultX5.isEmpty()) {
            defaultX5 = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getDefaultX();
        }
        Intrinsics.checkNotNullExpressionValue(defaultX5, "resolutionList");
        return photoResolutionEnumConverter(defaultX5);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<PhotoResolution> getPhotoResolutionTwice(@NotNull LensTypeEnum lensTypeEnum, @NotNull FightModeEnum fightModeEnum, @NotNull TakePhotoModeEnum takePhotoModeEnum) {
        Intrinsics.checkNotNullParameter(lensTypeEnum, "lensType");
        Intrinsics.checkNotNullParameter(fightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            List<String> defaultX = getCamerasXL715().getGimbal().getThermal().getManual().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX, "resolutionList");
            return photoResolutionConverter(defaultX);
        }
        if (lensTypeEnum == LensTypeEnum.WideAngle) {
            if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
                List<String> defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getTask().getPhotoResolution().getDefaultX();
                Intrinsics.checkNotNullExpressionValue(defaultX2, "resolutionList");
                return photoResolutionConverter(defaultX2);
            }
            int i = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
            List<String> defaultX3 = i != 2 ? i != 4 ? i != 6 ? i != 7 ? getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getDefaultX() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getNightShot() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getAeb() : getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getBust();
            if (defaultX3 == null || defaultX3.isEmpty()) {
                defaultX3 = getCamerasXL715().getGimbal().getWideAngle().getManual().getPhotoResolution().getDefaultX();
            }
            Intrinsics.checkNotNullExpressionValue(defaultX3, "resolutionList");
            return photoResolutionConverter(defaultX3);
        }
        if (WhenMappings.$EnumSwitchMapping$0[fightModeEnum.ordinal()] == 1) {
            List<String> defaultX4 = getCamerasXL715().getGimbal().getTeleZoom().getTask().getPhotoResolution().getDefaultX();
            Intrinsics.checkNotNullExpressionValue(defaultX4, "resolutionList");
            return photoResolutionConverter(defaultX4);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()];
        List<String> defaultX5 = i2 != 2 ? i2 != 4 ? i2 != 6 ? i2 != 7 ? getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getDefaultX() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getNightShot() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getLinkedZoom() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getAeb() : getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getBust();
        if (defaultX5 == null || defaultX5.isEmpty()) {
            defaultX5 = getCamerasXL715().getGimbal().getTeleZoom().getManual().getPhotoResolution().getDefaultX();
        }
        Intrinsics.checkNotNullExpressionValue(defaultX5, "resolutionList");
        return photoResolutionConverter(defaultX5);
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getSharpnessRange(@NotNull TakePhotoModeEnum takePhotoModeEnum) {
        List<Integer> burst;
        Intrinsics.checkNotNullParameter(takePhotoModeEnum, "modeEnum");
        switch (WhenMappings.$EnumSwitchMapping$4[takePhotoModeEnum.ordinal()]) {
            case 2:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getBurst();
                break;
            case 3:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getHdr();
                break;
            case 4:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getAeb();
                break;
            case 5:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getNightShot();
                break;
            default:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getSharpness().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…rpness.defaultX\n        }");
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
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getBurst();
                break;
            case 3:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getHdr();
                break;
            case 4:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getAeb();
                break;
            case 5:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getNightShot();
                break;
            default:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getContrast().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…ntrast.defaultX\n        }");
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
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getBurst();
                break;
            case 3:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getHdr();
                break;
            case 4:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getAeb();
                break;
            case 5:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getNightShot();
                break;
            default:
                burst = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getDefaultX();
                break;
        }
        if (burst == null || burst.isEmpty()) {
            List<Integer> defaultX = getCamerasXL715().getGimbal().getWideAngle().getManual().getSaturation().getDefaultX();
            burst = defaultX;
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            camerasXL7…ration.defaultX\n        }");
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
        List<Integer> defaultX = i != 1 ? i != 3 ? getCamerasXL715().getGimbal().getWideAngle().getManual().getLensFocusMode().getDefaultX() : getCamerasXL715().getGimbal().getWideAngle().getManual().getLensFocusMode().getTimeLapse() : getCamerasXL715().getGimbal().getWideAngle().getManual().getLensFocusMode().getSingle();
        if (defaultX == null || defaultX.isEmpty()) {
            List<Integer> defaultX2 = getCamerasXL715().getGimbal().getWideAngle().getManual().getLensFocusMode().getDefaultX();
            defaultX = defaultX2;
            Intrinsics.checkNotNullExpressionValue(defaultX2, "{\n            camerasXL7…usMode.defaultX\n        }");
        } else {
            Intrinsics.checkNotNullExpressionValue(defaultX, "{\n            lensFocusList\n        }");
        }
        return defaultX;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<ThermalColorEnum> supportedIrColor() {
        ArrayList arrayList = new ArrayList();
        List<Integer> irColor = getCamerasXL715().getGimbal().getThermal().getManual().getIrColor();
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
        List<Integer> list = getCamerasXL715().getGimbal().getThermal().getManual().getiRTempMode();
        int i = 0;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                IRTempModeEnum.Companion companion = IRTempModeEnum.Companion;
                Integer num = list.get(i);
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
        IrImageMode irImageMode = getCamerasXL715().getGimbal().getThermal().getManual().getIrImageMode();
        Intrinsics.checkNotNullExpressionValue(irImageMode, "camerasXL715.gimbal.thermal.manual.irImageMode");
        return irImageMode;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getThermalIrImageEnhance() {
        RangeStepIntValue irImageEnhance = getCamerasXL715().getGimbal().getThermal().getManual().getIrImageEnhance();
        Intrinsics.checkNotNullExpressionValue(irImageEnhance, "camerasXL715.gimbal.thermal.manual.irImageEnhance");
        return irImageEnhance;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getThermalIrNr() {
        List<Integer> irNr = getCamerasXL715().getGimbal().getThermal().getManual().getIrNr();
        Intrinsics.checkNotNullExpressionValue(irNr, "camerasXL715.gimbal.thermal.manual.irNr");
        return irNr;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public IrGain getIrGain() {
        IrGain irGain = getCamerasXL715().getGimbal().getThermal().getManual().getIrGain();
        Intrinsics.checkNotNullExpressionValue(irGain, "camerasXL715.gimbal.thermal.manual.irGain");
        return irGain;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<Integer> getIrIsoThermMode() {
        List<Integer> irIsoThermMode = getCamerasXL715().getGimbal().getThermal().getManual().getIrIsoThermMode();
        Intrinsics.checkNotNullExpressionValue(irIsoThermMode, "camerasXL715.gimbal.thermal.manual.irIsoThermMode");
        return irIsoThermMode;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public IRHotColdValue getIrTempAlarm() {
        IRHotColdValue irTempAlarm = getCamerasXL715().getGimbal().getThermal().getManual().getIrTempAlarm();
        Intrinsics.checkNotNullExpressionValue(irTempAlarm, "camerasXL715.gimbal.thermal.manual.irTempAlarm");
        return irTempAlarm;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public RangeStepIntValue getIrNrEmit() {
        RangeStepIntValue irNrEmit = getCamerasXL715().getGimbal().getThermal().getManual().getIrNrEmit();
        Intrinsics.checkNotNullExpressionValue(irNrEmit, "camerasXL715.gimbal.thermal.manual.irNrEmit");
        return irNrEmit;
    }

    @Override // com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport
    @NotNull
    public List<VideoCompressStandardEnum> getVideoFileCompressionStandard() {
        ArrayList arrayList = new ArrayList();
        List<Integer> defaultX = getCamerasXL715().getGimbal().getTeleZoom().getManual().getVideoComprassionStandard().getDefaultX();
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
        List<Integer> storageType = getCamerasXL715().getGimbal().getTeleZoom().getManual().getStorageType();
        if (lensTypeEnum == LensTypeEnum.Thermal) {
            storageType = getCamerasXL715().getGimbal().getThermal().getManual().getStorageType();
        }
        if (lensTypeEnum == LensTypeEnum.WideAngle) {
            storageType = getCamerasXL715().getGimbal().getWideAngle().getManual().getStorageType();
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
        String verion = getCamerasXL715().getGimbal().getVerion();
        Intrinsics.checkNotNullExpressionValue(verion, "camerasXL715.gimbal.verion");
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
        switch (WhenMappings.$EnumSwitchMapping$5[lensTypeEnum.ordinal()]) {
            case 1:
            case 3:
                return getCamerasXL715().getGimbal().getWideAngle().getSendPort() + 100;
            case 2:
                return getCamerasXL715().getGimbal().getTeleZoom().getSendPort() + 100;
            case 4:
                return getCamerasXL715().getGimbal().getThermal().getSendPort() + 100;
            default:
                return SDKConstants.STREAM_CHANNEL_16110;
        }
    }
}
