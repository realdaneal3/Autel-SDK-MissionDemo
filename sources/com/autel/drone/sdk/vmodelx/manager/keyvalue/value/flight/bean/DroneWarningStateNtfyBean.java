package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import autel.protocol.MessageTypeOuterClass;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.battery.enums.BatteryPowerWarning;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.CompassInterferenceLevelEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlTurnOnMotorStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.IMUCalibratoionWarningEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.MainControllerNoflyZoneStatusEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��B\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\bK\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bá\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fJ\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0010HÆ\u0003J\t\u0010R\u001a\u00020\u0012HÆ\u0003J\t\u0010S\u001a\u00020\u0014HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\t\u0010]\u001a\u00020\u001eHÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0005HÆ\u0003J\t\u0010`\u001a\u00020\tHÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u0005HÆ\u0003J\t\u0010c\u001a\u00020\u0005HÆ\u0003J\t\u0010d\u001a\u00020\u0005HÆ\u0003Jå\u0001\u0010e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001eHÆ\u0001J\u0013\u0010f\u001a\u00020\u00052\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020\u001eHÖ\u0001J\t\u0010i\u001a\u00020jHÖ\u0001R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u001b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010%\"\u0004\b0\u0010'R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0004\u0010%\"\u0004\b1\u0010'R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010%\"\u0004\b2\u0010'R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010%\"\u0004\b3\u0010'R\u001a\u0010\u0018\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010%\"\u0004\b4\u0010'R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010%\"\u0004\b5\u0010'R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010%\"\u0004\b6\u0010'R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010%\"\u0004\b7\u0010'R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010%\"\u0004\b8\u0010'R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010%\"\u0004\b9\u0010'R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010%\"\u0004\b:\u0010'R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bC\u0010%\"\u0004\bD\u0010'R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010\u001a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bM\u0010%\"\u0004\bN\u0010'¨\u0006k"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;", "", "lowPowerWarning", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryPowerWarning;", "isBatteryOverheated", "", "isBatteryLowTemperature", "isBatteryVoltageDiff", "turnOnMotorError", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;", "isIMUOverheated", "isStickLimited", "highWindWarning", "isHomePointNotAccurate", "overloadWarning", "imuCalibrationWarn", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;", "noFlyStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/MainControllerNoflyZoneStatusEnum;", "compassInterferenceLevel", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassInterferenceLevelEnum;", "isReachMaxRange", "isNearMaxRange", "isReachMaxHeight", "isGPSValid", "isCompassValid", "visionLimitedWhenDark", "insufficientSpaceToPass", "flyToOpenSpace", "visionErrorCode", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryPowerWarning;ZZZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;ZZZZZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/MainControllerNoflyZoneStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassInterferenceLevelEnum;ZZZZZZZZI)V", "getCompassInterferenceLevel", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassInterferenceLevelEnum;", "setCompassInterferenceLevel", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassInterferenceLevelEnum;)V", "getFlyToOpenSpace", "()Z", "setFlyToOpenSpace", "(Z)V", "getHighWindWarning", "setHighWindWarning", "getImuCalibrationWarn", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;", "setImuCalibrationWarn", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;)V", "getInsufficientSpaceToPass", "setInsufficientSpaceToPass", "setBatteryLowTemperature", "setBatteryOverheated", "setBatteryVoltageDiff", "setCompassValid", "setGPSValid", "setHomePointNotAccurate", "setIMUOverheated", "setNearMaxRange", "setReachMaxHeight", "setReachMaxRange", "setStickLimited", "getLowPowerWarning", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryPowerWarning;", "setLowPowerWarning", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryPowerWarning;)V", "getNoFlyStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/MainControllerNoflyZoneStatusEnum;", "setNoFlyStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/MainControllerNoflyZoneStatusEnum;)V", "getOverloadWarning", "setOverloadWarning", "getTurnOnMotorError", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;", "setTurnOnMotorError", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;)V", "getVisionErrorCode", "()I", "setVisionErrorCode", "(I)V", "getVisionLimitedWhenDark", "setVisionLimitedWhenDark", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean.class */
public final class DroneWarningStateNtfyBean {

    @NotNull
    private BatteryPowerWarning lowPowerWarning;
    private boolean isBatteryOverheated;
    private boolean isBatteryLowTemperature;
    private boolean isBatteryVoltageDiff;

    @NotNull
    private FlightControlTurnOnMotorStatusEnum turnOnMotorError;
    private boolean isIMUOverheated;
    private boolean isStickLimited;
    private boolean highWindWarning;
    private boolean isHomePointNotAccurate;
    private boolean overloadWarning;

    @NotNull
    private IMUCalibratoionWarningEnum imuCalibrationWarn;

    @NotNull
    private MainControllerNoflyZoneStatusEnum noFlyStatus;

    @NotNull
    private CompassInterferenceLevelEnum compassInterferenceLevel;
    private boolean isReachMaxRange;
    private boolean isNearMaxRange;
    private boolean isReachMaxHeight;
    private boolean isGPSValid;
    private boolean isCompassValid;
    private boolean visionLimitedWhenDark;
    private boolean insufficientSpaceToPass;
    private boolean flyToOpenSpace;
    private int visionErrorCode;

    public DroneWarningStateNtfyBean(@NotNull BatteryPowerWarning batteryPowerWarning, boolean z, boolean z2, boolean z3, @NotNull FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, @NotNull IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum, @NotNull MainControllerNoflyZoneStatusEnum mainControllerNoflyZoneStatusEnum, @NotNull CompassInterferenceLevelEnum compassInterferenceLevelEnum, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i) {
        Intrinsics.checkNotNullParameter(batteryPowerWarning, "lowPowerWarning");
        Intrinsics.checkNotNullParameter(flightControlTurnOnMotorStatusEnum, "turnOnMotorError");
        Intrinsics.checkNotNullParameter(iMUCalibratoionWarningEnum, "imuCalibrationWarn");
        Intrinsics.checkNotNullParameter(mainControllerNoflyZoneStatusEnum, "noFlyStatus");
        Intrinsics.checkNotNullParameter(compassInterferenceLevelEnum, "compassInterferenceLevel");
        this.lowPowerWarning = batteryPowerWarning;
        this.isBatteryOverheated = z;
        this.isBatteryLowTemperature = z2;
        this.isBatteryVoltageDiff = z3;
        this.turnOnMotorError = flightControlTurnOnMotorStatusEnum;
        this.isIMUOverheated = z4;
        this.isStickLimited = z5;
        this.highWindWarning = z6;
        this.isHomePointNotAccurate = z7;
        this.overloadWarning = z8;
        this.imuCalibrationWarn = iMUCalibratoionWarningEnum;
        this.noFlyStatus = mainControllerNoflyZoneStatusEnum;
        this.compassInterferenceLevel = compassInterferenceLevelEnum;
        this.isReachMaxRange = z9;
        this.isNearMaxRange = z10;
        this.isReachMaxHeight = z11;
        this.isGPSValid = z12;
        this.isCompassValid = z13;
        this.visionLimitedWhenDark = z14;
        this.insufficientSpaceToPass = z15;
        this.flyToOpenSpace = z16;
        this.visionErrorCode = i;
    }

    public /* synthetic */ DroneWarningStateNtfyBean(BatteryPowerWarning batteryPowerWarning, boolean z, boolean z2, boolean z3, FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum, MainControllerNoflyZoneStatusEnum mainControllerNoflyZoneStatusEnum, CompassInterferenceLevelEnum compassInterferenceLevelEnum, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BatteryPowerWarning.NONE : batteryPowerWarning, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? FlightControlTurnOnMotorStatusEnum.NO_ERROR : flightControlTurnOnMotorStatusEnum, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? false : z5, (i2 & 128) != 0 ? false : z6, (i2 & 256) != 0 ? false : z7, (i2 & 512) != 0 ? false : z8, (i2 & 1024) != 0 ? IMUCalibratoionWarningEnum.NONE : iMUCalibratoionWarningEnum, (i2 & 2048) != 0 ? MainControllerNoflyZoneStatusEnum.FLY_STATUS_UNKNOW : mainControllerNoflyZoneStatusEnum, (i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? CompassInterferenceLevelEnum.LEVEL0 : compassInterferenceLevelEnum, (i2 & 8192) != 0 ? false : z9, (i2 & 16384) != 0 ? false : z10, (i2 & 32768) != 0 ? false : z11, (i2 & 65536) != 0 ? false : z12, (i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0 ? false : z13, (i2 & 262144) != 0 ? false : z14, (i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0 ? false : z15, (i2 & 1048576) != 0 ? false : z16, (i2 & 2097152) != 0 ? 0 : i);
    }

    public static /* synthetic */ DroneWarningStateNtfyBean copy$default(DroneWarningStateNtfyBean droneWarningStateNtfyBean, BatteryPowerWarning batteryPowerWarning, boolean z, boolean z2, boolean z3, FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum, MainControllerNoflyZoneStatusEnum mainControllerNoflyZoneStatusEnum, CompassInterferenceLevelEnum compassInterferenceLevelEnum, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            batteryPowerWarning = droneWarningStateNtfyBean.lowPowerWarning;
        }
        if ((i2 & 2) != 0) {
            z = droneWarningStateNtfyBean.isBatteryOverheated;
        }
        if ((i2 & 4) != 0) {
            z2 = droneWarningStateNtfyBean.isBatteryLowTemperature;
        }
        if ((i2 & 8) != 0) {
            z3 = droneWarningStateNtfyBean.isBatteryVoltageDiff;
        }
        if ((i2 & 16) != 0) {
            flightControlTurnOnMotorStatusEnum = droneWarningStateNtfyBean.turnOnMotorError;
        }
        if ((i2 & 32) != 0) {
            z4 = droneWarningStateNtfyBean.isIMUOverheated;
        }
        if ((i2 & 64) != 0) {
            z5 = droneWarningStateNtfyBean.isStickLimited;
        }
        if ((i2 & 128) != 0) {
            z6 = droneWarningStateNtfyBean.highWindWarning;
        }
        if ((i2 & 256) != 0) {
            z7 = droneWarningStateNtfyBean.isHomePointNotAccurate;
        }
        if ((i2 & 512) != 0) {
            z8 = droneWarningStateNtfyBean.overloadWarning;
        }
        if ((i2 & 1024) != 0) {
            iMUCalibratoionWarningEnum = droneWarningStateNtfyBean.imuCalibrationWarn;
        }
        if ((i2 & 2048) != 0) {
            mainControllerNoflyZoneStatusEnum = droneWarningStateNtfyBean.noFlyStatus;
        }
        if ((i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            compassInterferenceLevelEnum = droneWarningStateNtfyBean.compassInterferenceLevel;
        }
        if ((i2 & 8192) != 0) {
            z9 = droneWarningStateNtfyBean.isReachMaxRange;
        }
        if ((i2 & 16384) != 0) {
            z10 = droneWarningStateNtfyBean.isNearMaxRange;
        }
        if ((i2 & 32768) != 0) {
            z11 = droneWarningStateNtfyBean.isReachMaxHeight;
        }
        if ((i2 & 65536) != 0) {
            z12 = droneWarningStateNtfyBean.isGPSValid;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            z13 = droneWarningStateNtfyBean.isCompassValid;
        }
        if ((i2 & 262144) != 0) {
            z14 = droneWarningStateNtfyBean.visionLimitedWhenDark;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.GIMBAL_HEART_BEAT_MSG_VALUE) != 0) {
            z15 = droneWarningStateNtfyBean.insufficientSpaceToPass;
        }
        if ((i2 & 1048576) != 0) {
            z16 = droneWarningStateNtfyBean.flyToOpenSpace;
        }
        if ((i2 & 2097152) != 0) {
            i = droneWarningStateNtfyBean.visionErrorCode;
        }
        return droneWarningStateNtfyBean.copy(batteryPowerWarning, z, z2, z3, flightControlTurnOnMotorStatusEnum, z4, z5, z6, z7, z8, iMUCalibratoionWarningEnum, mainControllerNoflyZoneStatusEnum, compassInterferenceLevelEnum, z9, z10, z11, z12, z13, z14, z15, z16, i);
    }

    public DroneWarningStateNtfyBean() {
        this(null, false, false, false, null, false, false, false, false, false, null, null, null, false, false, false, false, false, false, false, false, 0, 4194303, null);
    }

    @NotNull
    public final BatteryPowerWarning getLowPowerWarning() {
        return this.lowPowerWarning;
    }

    public final void setLowPowerWarning(@NotNull BatteryPowerWarning batteryPowerWarning) {
        Intrinsics.checkNotNullParameter(batteryPowerWarning, "<set-?>");
        this.lowPowerWarning = batteryPowerWarning;
    }

    public final boolean isBatteryOverheated() {
        return this.isBatteryOverheated;
    }

    public final void setBatteryOverheated(boolean z) {
        this.isBatteryOverheated = z;
    }

    public final boolean isBatteryLowTemperature() {
        return this.isBatteryLowTemperature;
    }

    public final void setBatteryLowTemperature(boolean z) {
        this.isBatteryLowTemperature = z;
    }

    public final boolean isBatteryVoltageDiff() {
        return this.isBatteryVoltageDiff;
    }

    public final void setBatteryVoltageDiff(boolean z) {
        this.isBatteryVoltageDiff = z;
    }

    @NotNull
    public final FlightControlTurnOnMotorStatusEnum getTurnOnMotorError() {
        return this.turnOnMotorError;
    }

    public final void setTurnOnMotorError(@NotNull FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum) {
        Intrinsics.checkNotNullParameter(flightControlTurnOnMotorStatusEnum, "<set-?>");
        this.turnOnMotorError = flightControlTurnOnMotorStatusEnum;
    }

    public final boolean isIMUOverheated() {
        return this.isIMUOverheated;
    }

    public final void setIMUOverheated(boolean z) {
        this.isIMUOverheated = z;
    }

    public final boolean isStickLimited() {
        return this.isStickLimited;
    }

    public final void setStickLimited(boolean z) {
        this.isStickLimited = z;
    }

    public final boolean getHighWindWarning() {
        return this.highWindWarning;
    }

    public final void setHighWindWarning(boolean z) {
        this.highWindWarning = z;
    }

    public final boolean isHomePointNotAccurate() {
        return this.isHomePointNotAccurate;
    }

    public final void setHomePointNotAccurate(boolean z) {
        this.isHomePointNotAccurate = z;
    }

    public final boolean getOverloadWarning() {
        return this.overloadWarning;
    }

    public final void setOverloadWarning(boolean z) {
        this.overloadWarning = z;
    }

    @NotNull
    public final IMUCalibratoionWarningEnum getImuCalibrationWarn() {
        return this.imuCalibrationWarn;
    }

    public final void setImuCalibrationWarn(@NotNull IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum) {
        Intrinsics.checkNotNullParameter(iMUCalibratoionWarningEnum, "<set-?>");
        this.imuCalibrationWarn = iMUCalibratoionWarningEnum;
    }

    @NotNull
    public final MainControllerNoflyZoneStatusEnum getNoFlyStatus() {
        return this.noFlyStatus;
    }

    public final void setNoFlyStatus(@NotNull MainControllerNoflyZoneStatusEnum mainControllerNoflyZoneStatusEnum) {
        Intrinsics.checkNotNullParameter(mainControllerNoflyZoneStatusEnum, "<set-?>");
        this.noFlyStatus = mainControllerNoflyZoneStatusEnum;
    }

    @NotNull
    public final CompassInterferenceLevelEnum getCompassInterferenceLevel() {
        return this.compassInterferenceLevel;
    }

    public final void setCompassInterferenceLevel(@NotNull CompassInterferenceLevelEnum compassInterferenceLevelEnum) {
        Intrinsics.checkNotNullParameter(compassInterferenceLevelEnum, "<set-?>");
        this.compassInterferenceLevel = compassInterferenceLevelEnum;
    }

    public final boolean isReachMaxRange() {
        return this.isReachMaxRange;
    }

    public final void setReachMaxRange(boolean z) {
        this.isReachMaxRange = z;
    }

    public final boolean isNearMaxRange() {
        return this.isNearMaxRange;
    }

    public final void setNearMaxRange(boolean z) {
        this.isNearMaxRange = z;
    }

    public final boolean isReachMaxHeight() {
        return this.isReachMaxHeight;
    }

    public final void setReachMaxHeight(boolean z) {
        this.isReachMaxHeight = z;
    }

    public final boolean isGPSValid() {
        return this.isGPSValid;
    }

    public final void setGPSValid(boolean z) {
        this.isGPSValid = z;
    }

    public final boolean isCompassValid() {
        return this.isCompassValid;
    }

    public final void setCompassValid(boolean z) {
        this.isCompassValid = z;
    }

    public final boolean getVisionLimitedWhenDark() {
        return this.visionLimitedWhenDark;
    }

    public final void setVisionLimitedWhenDark(boolean z) {
        this.visionLimitedWhenDark = z;
    }

    public final boolean getInsufficientSpaceToPass() {
        return this.insufficientSpaceToPass;
    }

    public final void setInsufficientSpaceToPass(boolean z) {
        this.insufficientSpaceToPass = z;
    }

    public final boolean getFlyToOpenSpace() {
        return this.flyToOpenSpace;
    }

    public final void setFlyToOpenSpace(boolean z) {
        this.flyToOpenSpace = z;
    }

    public final int getVisionErrorCode() {
        return this.visionErrorCode;
    }

    public final void setVisionErrorCode(int i) {
        this.visionErrorCode = i;
    }

    @NotNull
    public final BatteryPowerWarning component1() {
        return this.lowPowerWarning;
    }

    public final boolean component2() {
        return this.isBatteryOverheated;
    }

    public final boolean component3() {
        return this.isBatteryLowTemperature;
    }

    public final boolean component4() {
        return this.isBatteryVoltageDiff;
    }

    @NotNull
    public final FlightControlTurnOnMotorStatusEnum component5() {
        return this.turnOnMotorError;
    }

    public final boolean component6() {
        return this.isIMUOverheated;
    }

    public final boolean component7() {
        return this.isStickLimited;
    }

    public final boolean component8() {
        return this.highWindWarning;
    }

    public final boolean component9() {
        return this.isHomePointNotAccurate;
    }

    public final boolean component10() {
        return this.overloadWarning;
    }

    @NotNull
    public final IMUCalibratoionWarningEnum component11() {
        return this.imuCalibrationWarn;
    }

    @NotNull
    public final MainControllerNoflyZoneStatusEnum component12() {
        return this.noFlyStatus;
    }

    @NotNull
    public final CompassInterferenceLevelEnum component13() {
        return this.compassInterferenceLevel;
    }

    public final boolean component14() {
        return this.isReachMaxRange;
    }

    public final boolean component15() {
        return this.isNearMaxRange;
    }

    public final boolean component16() {
        return this.isReachMaxHeight;
    }

    public final boolean component17() {
        return this.isGPSValid;
    }

    public final boolean component18() {
        return this.isCompassValid;
    }

    public final boolean component19() {
        return this.visionLimitedWhenDark;
    }

    public final boolean component20() {
        return this.insufficientSpaceToPass;
    }

    public final boolean component21() {
        return this.flyToOpenSpace;
    }

    public final int component22() {
        return this.visionErrorCode;
    }

    @NotNull
    public final DroneWarningStateNtfyBean copy(@NotNull BatteryPowerWarning batteryPowerWarning, boolean z, boolean z2, boolean z3, @NotNull FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, @NotNull IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum, @NotNull MainControllerNoflyZoneStatusEnum mainControllerNoflyZoneStatusEnum, @NotNull CompassInterferenceLevelEnum compassInterferenceLevelEnum, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i) {
        Intrinsics.checkNotNullParameter(batteryPowerWarning, "lowPowerWarning");
        Intrinsics.checkNotNullParameter(flightControlTurnOnMotorStatusEnum, "turnOnMotorError");
        Intrinsics.checkNotNullParameter(iMUCalibratoionWarningEnum, "imuCalibrationWarn");
        Intrinsics.checkNotNullParameter(mainControllerNoflyZoneStatusEnum, "noFlyStatus");
        Intrinsics.checkNotNullParameter(compassInterferenceLevelEnum, "compassInterferenceLevel");
        return new DroneWarningStateNtfyBean(batteryPowerWarning, z, z2, z3, flightControlTurnOnMotorStatusEnum, z4, z5, z6, z7, z8, iMUCalibratoionWarningEnum, mainControllerNoflyZoneStatusEnum, compassInterferenceLevelEnum, z9, z10, z11, z12, z13, z14, z15, z16, i);
    }

    @NotNull
    public String toString() {
        return "DroneWarningStateNtfyBean(lowPowerWarning=" + this.lowPowerWarning + ", isBatteryOverheated=" + this.isBatteryOverheated + ", isBatteryLowTemperature=" + this.isBatteryLowTemperature + ", isBatteryVoltageDiff=" + this.isBatteryVoltageDiff + ", turnOnMotorError=" + this.turnOnMotorError + ", isIMUOverheated=" + this.isIMUOverheated + ", isStickLimited=" + this.isStickLimited + ", highWindWarning=" + this.highWindWarning + ", isHomePointNotAccurate=" + this.isHomePointNotAccurate + ", overloadWarning=" + this.overloadWarning + ", imuCalibrationWarn=" + this.imuCalibrationWarn + ", noFlyStatus=" + this.noFlyStatus + ", compassInterferenceLevel=" + this.compassInterferenceLevel + ", isReachMaxRange=" + this.isReachMaxRange + ", isNearMaxRange=" + this.isNearMaxRange + ", isReachMaxHeight=" + this.isReachMaxHeight + ", isGPSValid=" + this.isGPSValid + ", isCompassValid=" + this.isCompassValid + ", visionLimitedWhenDark=" + this.visionLimitedWhenDark + ", insufficientSpaceToPass=" + this.insufficientSpaceToPass + ", flyToOpenSpace=" + this.flyToOpenSpace + ", visionErrorCode=" + this.visionErrorCode + ")";
    }

    public int hashCode() {
        int iHashCode = this.lowPowerWarning.hashCode() * 31;
        boolean z = this.isBatteryOverheated;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.isBatteryLowTemperature;
        int i3 = z2 ? 1 : 0;
        if (z2) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.isBatteryVoltageDiff;
        int i5 = z3 ? 1 : 0;
        if (z3) {
            i5 = 1;
        }
        int iHashCode2 = (this.turnOnMotorError.hashCode() + ((i4 + i5) * 31)) * 31;
        boolean z4 = this.isIMUOverheated;
        int i6 = z4 ? 1 : 0;
        if (z4) {
            i6 = 1;
        }
        int i7 = (iHashCode2 + i6) * 31;
        boolean z5 = this.isStickLimited;
        int i8 = z5 ? 1 : 0;
        if (z5) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        boolean z6 = this.highWindWarning;
        int i10 = z6 ? 1 : 0;
        if (z6) {
            i10 = 1;
        }
        int i11 = (i9 + i10) * 31;
        boolean z7 = this.isHomePointNotAccurate;
        int i12 = z7 ? 1 : 0;
        if (z7) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        boolean z8 = this.overloadWarning;
        int i14 = z8 ? 1 : 0;
        if (z8) {
            i14 = 1;
        }
        int iHashCode3 = (this.compassInterferenceLevel.hashCode() + ((this.noFlyStatus.hashCode() + ((this.imuCalibrationWarn.hashCode() + ((i13 + i14) * 31)) * 31)) * 31)) * 31;
        boolean z9 = this.isReachMaxRange;
        int i15 = z9 ? 1 : 0;
        if (z9) {
            i15 = 1;
        }
        int i16 = (iHashCode3 + i15) * 31;
        boolean z10 = this.isNearMaxRange;
        int i17 = z10 ? 1 : 0;
        if (z10) {
            i17 = 1;
        }
        int i18 = (i16 + i17) * 31;
        boolean z11 = this.isReachMaxHeight;
        int i19 = z11 ? 1 : 0;
        if (z11) {
            i19 = 1;
        }
        int i20 = (i18 + i19) * 31;
        boolean z12 = this.isGPSValid;
        int i21 = z12 ? 1 : 0;
        if (z12) {
            i21 = 1;
        }
        int i22 = (i20 + i21) * 31;
        boolean z13 = this.isCompassValid;
        int i23 = z13 ? 1 : 0;
        if (z13) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        boolean z14 = this.visionLimitedWhenDark;
        int i25 = z14 ? 1 : 0;
        if (z14) {
            i25 = 1;
        }
        int i26 = (i24 + i25) * 31;
        boolean z15 = this.insufficientSpaceToPass;
        int i27 = z15 ? 1 : 0;
        if (z15) {
            i27 = 1;
        }
        int i28 = (i26 + i27) * 31;
        boolean z16 = this.flyToOpenSpace;
        int i29 = z16 ? 1 : 0;
        if (z16) {
            i29 = 1;
        }
        return Integer.hashCode(this.visionErrorCode) + ((i28 + i29) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneWarningStateNtfyBean)) {
            return false;
        }
        DroneWarningStateNtfyBean droneWarningStateNtfyBean = (DroneWarningStateNtfyBean) obj;
        return this.lowPowerWarning == droneWarningStateNtfyBean.lowPowerWarning && this.isBatteryOverheated == droneWarningStateNtfyBean.isBatteryOverheated && this.isBatteryLowTemperature == droneWarningStateNtfyBean.isBatteryLowTemperature && this.isBatteryVoltageDiff == droneWarningStateNtfyBean.isBatteryVoltageDiff && this.turnOnMotorError == droneWarningStateNtfyBean.turnOnMotorError && this.isIMUOverheated == droneWarningStateNtfyBean.isIMUOverheated && this.isStickLimited == droneWarningStateNtfyBean.isStickLimited && this.highWindWarning == droneWarningStateNtfyBean.highWindWarning && this.isHomePointNotAccurate == droneWarningStateNtfyBean.isHomePointNotAccurate && this.overloadWarning == droneWarningStateNtfyBean.overloadWarning && this.imuCalibrationWarn == droneWarningStateNtfyBean.imuCalibrationWarn && this.noFlyStatus == droneWarningStateNtfyBean.noFlyStatus && this.compassInterferenceLevel == droneWarningStateNtfyBean.compassInterferenceLevel && this.isReachMaxRange == droneWarningStateNtfyBean.isReachMaxRange && this.isNearMaxRange == droneWarningStateNtfyBean.isNearMaxRange && this.isReachMaxHeight == droneWarningStateNtfyBean.isReachMaxHeight && this.isGPSValid == droneWarningStateNtfyBean.isGPSValid && this.isCompassValid == droneWarningStateNtfyBean.isCompassValid && this.visionLimitedWhenDark == droneWarningStateNtfyBean.visionLimitedWhenDark && this.insufficientSpaceToPass == droneWarningStateNtfyBean.insufficientSpaceToPass && this.flyToOpenSpace == droneWarningStateNtfyBean.flyToOpenSpace && this.visionErrorCode == droneWarningStateNtfyBean.visionErrorCode;
    }
}
