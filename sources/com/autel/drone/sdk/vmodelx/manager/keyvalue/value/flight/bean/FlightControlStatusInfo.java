package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.CompassCalibrationStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.EnvironmentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.GearLevelEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.IMUCalibrationStepEnum;
import io.netty.channel.internal.ChannelUtils;
import io.netty.handler.codec.compression.FastLz;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��B\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B¥\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\t\u0010U\u001a\u00020\u0012HÆ\u0003J\t\u0010V\u001a\u00020\u0014HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0018HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0007HÆ\u0003J\t\u0010\\\u001a\u00020\u0007HÆ\u0003J\t\u0010]\u001a\u00020\nHÆ\u0003J\t\u0010^\u001a\u00020\nHÆ\u0003J\t\u0010_\u001a\u00020\u0007HÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J©\u0001\u0010b\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010c\u001a\u00020\u00072\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010e\u001a\u00020\u0003HÖ\u0001J\b\u0010f\u001a\u00020gH\u0016R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010\u001c\"\u0004\b:\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010@\"\u0004\bC\u0010BR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u0010&\"\u0004\bE\u0010(R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bF\u0010@\"\u0004\bG\u0010BR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010@\"\u0004\bI\u0010BR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bL\u0010@\"\u0004\bM\u0010BR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bN\u0010@\"\u0004\bO\u0010BR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bP\u0010&\"\u0004\bQ\u0010(¨\u0006h"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;", "", "droneType", "", "droneGear", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;", "supportRTK", "", "isHomeInvalid", "homeLatitude", "", "homeLongitude", "obstacleAvoidanceEnabled", "radarChartDispalyed", "visionledStatus", "visionEnableSecureLanding", "visionEnablePreciseLanding", "compassCalibrationStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassCalibrationStatusEnum;", "imuCalibrationStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibrationStepEnum;", "numberOfDischarge", "batteryNotInPlaceFlag", "environmentInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/EnvironmentEnum;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;ZZDDZZIZZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassCalibrationStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibrationStepEnum;IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/EnvironmentEnum;)V", "backupHomeAlt", "getBackupHomeAlt", "()D", "setBackupHomeAlt", "(D)V", "backupHomeLatitude", "getBackupHomeLatitude", "setBackupHomeLatitude", "backupHomeLongitude", "getBackupHomeLongitude", "setBackupHomeLongitude", "getBatteryNotInPlaceFlag", "()I", "setBatteryNotInPlaceFlag", "(I)V", "getCompassCalibrationStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassCalibrationStatusEnum;", "setCompassCalibrationStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/CompassCalibrationStatusEnum;)V", "getDroneGear", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;", "setDroneGear", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;)V", "getDroneType", "setDroneType", "getEnvironmentInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/EnvironmentEnum;", "setEnvironmentInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/EnvironmentEnum;)V", "getHomeLatitude", "setHomeLatitude", "getHomeLongitude", "setHomeLongitude", "getImuCalibrationStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibrationStepEnum;", "setImuCalibrationStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibrationStepEnum;)V", "isBackupHomeValid", "()Z", "setBackupHomeValid", "(Z)V", "setHomeInvalid", "getNumberOfDischarge", "setNumberOfDischarge", "getObstacleAvoidanceEnabled", "setObstacleAvoidanceEnabled", "getRadarChartDispalyed", "setRadarChartDispalyed", "getSupportRTK", "setSupportRTK", "getVisionEnablePreciseLanding", "setVisionEnablePreciseLanding", "getVisionEnableSecureLanding", "setVisionEnableSecureLanding", "getVisionledStatus", "setVisionledStatus", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo.class */
public final class FlightControlStatusInfo {
    private int droneType;

    @NotNull
    private GearLevelEnum droneGear;
    private boolean supportRTK;
    private boolean isHomeInvalid;
    private double homeLatitude;
    private double homeLongitude;
    private boolean obstacleAvoidanceEnabled;
    private boolean radarChartDispalyed;
    private int visionledStatus;
    private boolean visionEnableSecureLanding;
    private boolean visionEnablePreciseLanding;

    @NotNull
    private CompassCalibrationStatusEnum compassCalibrationStatus;

    @NotNull
    private IMUCalibrationStepEnum imuCalibrationStatus;
    private int numberOfDischarge;
    private int batteryNotInPlaceFlag;

    @NotNull
    private EnvironmentEnum environmentInfo;
    private boolean isBackupHomeValid;
    private double backupHomeLatitude;
    private double backupHomeLongitude;
    private double backupHomeAlt;

    public FlightControlStatusInfo(int i, @NotNull GearLevelEnum gearLevelEnum, boolean z, boolean z2, double d, double d2, boolean z3, boolean z4, int i2, boolean z5, boolean z6, @NotNull CompassCalibrationStatusEnum compassCalibrationStatusEnum, @NotNull IMUCalibrationStepEnum iMUCalibrationStepEnum, int i3, int i4, @NotNull EnvironmentEnum environmentEnum) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "droneGear");
        Intrinsics.checkNotNullParameter(compassCalibrationStatusEnum, "compassCalibrationStatus");
        Intrinsics.checkNotNullParameter(iMUCalibrationStepEnum, "imuCalibrationStatus");
        Intrinsics.checkNotNullParameter(environmentEnum, "environmentInfo");
        this.droneType = i;
        this.droneGear = gearLevelEnum;
        this.supportRTK = z;
        this.isHomeInvalid = z2;
        this.homeLatitude = d;
        this.homeLongitude = d2;
        this.obstacleAvoidanceEnabled = z3;
        this.radarChartDispalyed = z4;
        this.visionledStatus = i2;
        this.visionEnableSecureLanding = z5;
        this.visionEnablePreciseLanding = z6;
        this.compassCalibrationStatus = compassCalibrationStatusEnum;
        this.imuCalibrationStatus = iMUCalibrationStepEnum;
        this.numberOfDischarge = i3;
        this.batteryNotInPlaceFlag = i4;
        this.environmentInfo = environmentEnum;
    }

    public /* synthetic */ FlightControlStatusInfo(int i, GearLevelEnum gearLevelEnum, boolean z, boolean z2, double d, double d2, boolean z3, boolean z4, int i2, boolean z5, boolean z6, CompassCalibrationStatusEnum compassCalibrationStatusEnum, IMUCalibrationStepEnum iMUCalibrationStepEnum, int i3, int i4, EnvironmentEnum environmentEnum, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? GearLevelEnum.UNKNOWN : gearLevelEnum, (i5 & 4) != 0 ? false : z, (i5 & 8) != 0 ? false : z2, (i5 & 16) != 0 ? 0.0d : d, (i5 & 32) != 0 ? 0.0d : d2, (i5 & 64) != 0 ? false : z3, (i5 & 128) != 0 ? false : z4, (i5 & 256) != 0 ? 0 : i2, (i5 & 512) != 0 ? false : z5, (i5 & 1024) != 0 ? false : z6, (i5 & 2048) != 0 ? CompassCalibrationStatusEnum.NONE : compassCalibrationStatusEnum, (i5 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? IMUCalibrationStepEnum.NONE : iMUCalibrationStepEnum, (i5 & 8192) != 0 ? 0 : i3, (i5 & 16384) != 0 ? 0 : i4, (i5 & 32768) != 0 ? EnvironmentEnum.NORMAL_BRIGHTNESS : environmentEnum);
    }

    public static /* synthetic */ FlightControlStatusInfo copy$default(FlightControlStatusInfo flightControlStatusInfo, int i, GearLevelEnum gearLevelEnum, boolean z, boolean z2, double d, double d2, boolean z3, boolean z4, int i2, boolean z5, boolean z6, CompassCalibrationStatusEnum compassCalibrationStatusEnum, IMUCalibrationStepEnum iMUCalibrationStepEnum, int i3, int i4, EnvironmentEnum environmentEnum, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = flightControlStatusInfo.droneType;
        }
        if ((i5 & 2) != 0) {
            gearLevelEnum = flightControlStatusInfo.droneGear;
        }
        if ((i5 & 4) != 0) {
            z = flightControlStatusInfo.supportRTK;
        }
        if ((i5 & 8) != 0) {
            z2 = flightControlStatusInfo.isHomeInvalid;
        }
        if ((i5 & 16) != 0) {
            d = flightControlStatusInfo.homeLatitude;
        }
        if ((i5 & 32) != 0) {
            d2 = flightControlStatusInfo.homeLongitude;
        }
        if ((i5 & 64) != 0) {
            z3 = flightControlStatusInfo.obstacleAvoidanceEnabled;
        }
        if ((i5 & 128) != 0) {
            z4 = flightControlStatusInfo.radarChartDispalyed;
        }
        if ((i5 & 256) != 0) {
            i2 = flightControlStatusInfo.visionledStatus;
        }
        if ((i5 & 512) != 0) {
            z5 = flightControlStatusInfo.visionEnableSecureLanding;
        }
        if ((i5 & 1024) != 0) {
            z6 = flightControlStatusInfo.visionEnablePreciseLanding;
        }
        if ((i5 & 2048) != 0) {
            compassCalibrationStatusEnum = flightControlStatusInfo.compassCalibrationStatus;
        }
        if ((i5 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            iMUCalibrationStepEnum = flightControlStatusInfo.imuCalibrationStatus;
        }
        if ((i5 & 8192) != 0) {
            i3 = flightControlStatusInfo.numberOfDischarge;
        }
        if ((i5 & 16384) != 0) {
            i4 = flightControlStatusInfo.batteryNotInPlaceFlag;
        }
        if ((i5 & 32768) != 0) {
            environmentEnum = flightControlStatusInfo.environmentInfo;
        }
        return flightControlStatusInfo.copy(i, gearLevelEnum, z, z2, d, d2, z3, z4, i2, z5, z6, compassCalibrationStatusEnum, iMUCalibrationStepEnum, i3, i4, environmentEnum);
    }

    public FlightControlStatusInfo() {
        this(0, null, false, false, 0.0d, 0.0d, false, false, 0, false, false, null, null, 0, 0, null, FastLz.MAX_CHUNK_LENGTH, null);
    }

    public final int getDroneType() {
        return this.droneType;
    }

    public final void setDroneType(int i) {
        this.droneType = i;
    }

    @NotNull
    public final GearLevelEnum getDroneGear() {
        return this.droneGear;
    }

    public final void setDroneGear(@NotNull GearLevelEnum gearLevelEnum) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "<set-?>");
        this.droneGear = gearLevelEnum;
    }

    public final boolean getSupportRTK() {
        return this.supportRTK;
    }

    public final void setSupportRTK(boolean z) {
        this.supportRTK = z;
    }

    public final boolean isHomeInvalid() {
        return this.isHomeInvalid;
    }

    public final void setHomeInvalid(boolean z) {
        this.isHomeInvalid = z;
    }

    public final double getHomeLatitude() {
        return this.homeLatitude;
    }

    public final void setHomeLatitude(double d) {
        this.homeLatitude = d;
    }

    public final double getHomeLongitude() {
        return this.homeLongitude;
    }

    public final void setHomeLongitude(double d) {
        this.homeLongitude = d;
    }

    public final boolean getObstacleAvoidanceEnabled() {
        return this.obstacleAvoidanceEnabled;
    }

    public final void setObstacleAvoidanceEnabled(boolean z) {
        this.obstacleAvoidanceEnabled = z;
    }

    public final boolean getRadarChartDispalyed() {
        return this.radarChartDispalyed;
    }

    public final void setRadarChartDispalyed(boolean z) {
        this.radarChartDispalyed = z;
    }

    public final int getVisionledStatus() {
        return this.visionledStatus;
    }

    public final void setVisionledStatus(int i) {
        this.visionledStatus = i;
    }

    public final boolean getVisionEnableSecureLanding() {
        return this.visionEnableSecureLanding;
    }

    public final void setVisionEnableSecureLanding(boolean z) {
        this.visionEnableSecureLanding = z;
    }

    public final boolean getVisionEnablePreciseLanding() {
        return this.visionEnablePreciseLanding;
    }

    public final void setVisionEnablePreciseLanding(boolean z) {
        this.visionEnablePreciseLanding = z;
    }

    @NotNull
    public final CompassCalibrationStatusEnum getCompassCalibrationStatus() {
        return this.compassCalibrationStatus;
    }

    public final void setCompassCalibrationStatus(@NotNull CompassCalibrationStatusEnum compassCalibrationStatusEnum) {
        Intrinsics.checkNotNullParameter(compassCalibrationStatusEnum, "<set-?>");
        this.compassCalibrationStatus = compassCalibrationStatusEnum;
    }

    @NotNull
    public final IMUCalibrationStepEnum getImuCalibrationStatus() {
        return this.imuCalibrationStatus;
    }

    public final void setImuCalibrationStatus(@NotNull IMUCalibrationStepEnum iMUCalibrationStepEnum) {
        Intrinsics.checkNotNullParameter(iMUCalibrationStepEnum, "<set-?>");
        this.imuCalibrationStatus = iMUCalibrationStepEnum;
    }

    public final int getNumberOfDischarge() {
        return this.numberOfDischarge;
    }

    public final void setNumberOfDischarge(int i) {
        this.numberOfDischarge = i;
    }

    public final int getBatteryNotInPlaceFlag() {
        return this.batteryNotInPlaceFlag;
    }

    public final void setBatteryNotInPlaceFlag(int i) {
        this.batteryNotInPlaceFlag = i;
    }

    @NotNull
    public final EnvironmentEnum getEnvironmentInfo() {
        return this.environmentInfo;
    }

    public final void setEnvironmentInfo(@NotNull EnvironmentEnum environmentEnum) {
        Intrinsics.checkNotNullParameter(environmentEnum, "<set-?>");
        this.environmentInfo = environmentEnum;
    }

    public final boolean isBackupHomeValid() {
        return this.isBackupHomeValid;
    }

    public final void setBackupHomeValid(boolean z) {
        this.isBackupHomeValid = z;
    }

    public final double getBackupHomeLatitude() {
        return this.backupHomeLatitude;
    }

    public final void setBackupHomeLatitude(double d) {
        this.backupHomeLatitude = d;
    }

    public final double getBackupHomeLongitude() {
        return this.backupHomeLongitude;
    }

    public final void setBackupHomeLongitude(double d) {
        this.backupHomeLongitude = d;
    }

    public final double getBackupHomeAlt() {
        return this.backupHomeAlt;
    }

    public final void setBackupHomeAlt(double d) {
        this.backupHomeAlt = d;
    }

    @NotNull
    public String toString() {
        int i = this.droneType;
        GearLevelEnum gearLevelEnum = this.droneGear;
        boolean z = this.supportRTK;
        boolean z2 = this.isHomeInvalid;
        double d = this.homeLatitude;
        double d2 = this.homeLongitude;
        boolean z3 = this.obstacleAvoidanceEnabled;
        boolean z4 = this.radarChartDispalyed;
        int i2 = this.visionledStatus;
        boolean z5 = this.visionEnableSecureLanding;
        boolean z6 = this.visionEnablePreciseLanding;
        CompassCalibrationStatusEnum compassCalibrationStatusEnum = this.compassCalibrationStatus;
        IMUCalibrationStepEnum iMUCalibrationStepEnum = this.imuCalibrationStatus;
        int i3 = this.numberOfDischarge;
        int i4 = this.batteryNotInPlaceFlag;
        EnvironmentEnum environmentEnum = this.environmentInfo;
        boolean z7 = this.isBackupHomeValid;
        double d3 = this.backupHomeLatitude;
        double d4 = this.backupHomeLongitude;
        double d5 = this.backupHomeAlt;
        return "FlightControlStatusInfo(droneType=" + i + ", droneGear=" + gearLevelEnum + ", supportRTK=" + z + ", isHomeInvalid=" + z2 + ", homeLatitude=" + d + ", homeLongitude=" + i + ", obstacleAvoidanceEnabled=" + d2 + ", radarChartDispalyed=" + i + ", visionledStatus=" + z3 + ", visionEnableSecureLanding=" + z4 + ", visionEnablePreciseLanding=" + i2 + ", compassCalibrationStatus=" + z5 + ", imuCalibrationStatus=" + z6 + ", numberOfDischarge=" + compassCalibrationStatusEnum + ", batteryNotInPlaceFlag=" + iMUCalibrationStepEnum + ", environmentInfo=" + i3 + ", isBackupHomeValid=" + i4 + ", backupHomeLatitude=" + environmentEnum + ", backupHomeLongitude=" + z7 + ", backupHomeAlt=" + d3 + ")";
    }

    public final int component1() {
        return this.droneType;
    }

    @NotNull
    public final GearLevelEnum component2() {
        return this.droneGear;
    }

    public final boolean component3() {
        return this.supportRTK;
    }

    public final boolean component4() {
        return this.isHomeInvalid;
    }

    public final double component5() {
        return this.homeLatitude;
    }

    public final double component6() {
        return this.homeLongitude;
    }

    public final boolean component7() {
        return this.obstacleAvoidanceEnabled;
    }

    public final boolean component8() {
        return this.radarChartDispalyed;
    }

    public final int component9() {
        return this.visionledStatus;
    }

    public final boolean component10() {
        return this.visionEnableSecureLanding;
    }

    public final boolean component11() {
        return this.visionEnablePreciseLanding;
    }

    @NotNull
    public final CompassCalibrationStatusEnum component12() {
        return this.compassCalibrationStatus;
    }

    @NotNull
    public final IMUCalibrationStepEnum component13() {
        return this.imuCalibrationStatus;
    }

    public final int component14() {
        return this.numberOfDischarge;
    }

    public final int component15() {
        return this.batteryNotInPlaceFlag;
    }

    @NotNull
    public final EnvironmentEnum component16() {
        return this.environmentInfo;
    }

    @NotNull
    public final FlightControlStatusInfo copy(int i, @NotNull GearLevelEnum gearLevelEnum, boolean z, boolean z2, double d, double d2, boolean z3, boolean z4, int i2, boolean z5, boolean z6, @NotNull CompassCalibrationStatusEnum compassCalibrationStatusEnum, @NotNull IMUCalibrationStepEnum iMUCalibrationStepEnum, int i3, int i4, @NotNull EnvironmentEnum environmentEnum) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "droneGear");
        Intrinsics.checkNotNullParameter(compassCalibrationStatusEnum, "compassCalibrationStatus");
        Intrinsics.checkNotNullParameter(iMUCalibrationStepEnum, "imuCalibrationStatus");
        Intrinsics.checkNotNullParameter(environmentEnum, "environmentInfo");
        return new FlightControlStatusInfo(i, gearLevelEnum, z, z2, d, d2, z3, z4, i2, z5, z6, compassCalibrationStatusEnum, iMUCalibrationStepEnum, i3, i4, environmentEnum);
    }

    public int hashCode() {
        int iHashCode = (this.droneGear.hashCode() + (Integer.hashCode(this.droneType) * 31)) * 31;
        boolean z = this.supportRTK;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.isHomeInvalid;
        int i3 = z2 ? 1 : 0;
        if (z2) {
            i3 = 1;
        }
        int iA = t.a(this.homeLongitude, t.a(this.homeLatitude, (i2 + i3) * 31, 31), 31);
        boolean z3 = this.obstacleAvoidanceEnabled;
        int i4 = z3 ? 1 : 0;
        if (z3) {
            i4 = 1;
        }
        int i5 = (iA + i4) * 31;
        boolean z4 = this.radarChartDispalyed;
        int i6 = z4 ? 1 : 0;
        if (z4) {
            i6 = 1;
        }
        int iA2 = r0.a(this.visionledStatus, (i5 + i6) * 31, 31);
        boolean z5 = this.visionEnableSecureLanding;
        int i7 = z5 ? 1 : 0;
        if (z5) {
            i7 = 1;
        }
        int i8 = (iA2 + i7) * 31;
        boolean z6 = this.visionEnablePreciseLanding;
        int i9 = z6 ? 1 : 0;
        if (z6) {
            i9 = 1;
        }
        int iHashCode2 = this.compassCalibrationStatus.hashCode();
        return this.environmentInfo.hashCode() + r0.a(this.batteryNotInPlaceFlag, r0.a(this.numberOfDischarge, (this.imuCalibrationStatus.hashCode() + ((iHashCode2 + ((i8 + i9) * 31)) * 31)) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlightControlStatusInfo)) {
            return false;
        }
        FlightControlStatusInfo flightControlStatusInfo = (FlightControlStatusInfo) obj;
        return this.droneType == flightControlStatusInfo.droneType && this.droneGear == flightControlStatusInfo.droneGear && this.supportRTK == flightControlStatusInfo.supportRTK && this.isHomeInvalid == flightControlStatusInfo.isHomeInvalid && Intrinsics.areEqual(Double.valueOf(this.homeLatitude), Double.valueOf(flightControlStatusInfo.homeLatitude)) && Intrinsics.areEqual(Double.valueOf(this.homeLongitude), Double.valueOf(flightControlStatusInfo.homeLongitude)) && this.obstacleAvoidanceEnabled == flightControlStatusInfo.obstacleAvoidanceEnabled && this.radarChartDispalyed == flightControlStatusInfo.radarChartDispalyed && this.visionledStatus == flightControlStatusInfo.visionledStatus && this.visionEnableSecureLanding == flightControlStatusInfo.visionEnableSecureLanding && this.visionEnablePreciseLanding == flightControlStatusInfo.visionEnablePreciseLanding && this.compassCalibrationStatus == flightControlStatusInfo.compassCalibrationStatus && this.imuCalibrationStatus == flightControlStatusInfo.imuCalibrationStatus && this.numberOfDischarge == flightControlStatusInfo.numberOfDischarge && this.batteryNotInPlaceFlag == flightControlStatusInfo.batteryNotInPlaceFlag && this.environmentInfo == flightControlStatusInfo.environmentInfo;
    }
}
