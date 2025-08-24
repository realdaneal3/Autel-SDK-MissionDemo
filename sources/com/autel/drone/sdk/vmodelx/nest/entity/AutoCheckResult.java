package com.autel.drone.sdk.vmodelx.nest.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b?\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010O\u001a\u00020\u0005H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\"\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001a\u0010%\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001a\u0010(\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015R\u001a\u0010+\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R\u001a\u0010.\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010\u0015R\u001a\u00101\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010\u0015R\u001a\u00104\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010\u0015R\u001a\u00107\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b8\u0010\u0013\"\u0004\b9\u0010\u0015R\u001a\u0010:\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010\u0013\"\u0004\b<\u0010\u0015R\u001a\u0010=\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b>\u0010\u0013\"\u0004\b?\u0010\u0015R\u001a\u0010@\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bA\u0010\u0013\"\u0004\bB\u0010\u0015R\u001a\u0010C\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bD\u0010\u0013\"\u0004\bE\u0010\u0015R\u001a\u0010F\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010\u0015R\u001a\u0010I\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bJ\u0010\u0013\"\u0004\bK\u0010\u0015R\u001a\u0010L\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bM\u0010\u0013\"\u0004\bN\u0010\u0015¨\u0006P"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoCheckResult;", "", "()V", "airCheckState", "", "", "getAirCheckState", "()Ljava/util/List;", "setAirCheckState", "(Ljava/util/List;)V", "autoCheckState", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoCheckStateEnum;", "getAutoCheckState", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoCheckStateEnum;", "setAutoCheckState", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoCheckStateEnum;)V", "backupBattery", "", "getBackupBattery", "()Z", "setBackupBattery", "(Z)V", "cabinCloseLimit", "getCabinCloseLimit", "setCabinCloseLimit", "cabinOpenLimit", "getCabinOpenLimit", "setCabinOpenLimit", "cabinStall", "getCabinStall", "setCabinStall", "downTempHumSensor", "getDownTempHumSensor", "setDownTempHumSensor", "motorDriver", "getMotorDriver", "setMotorDriver", "motorDriverChip", "getMotorDriverChip", "setMotorDriverChip", "motorPower", "getMotorPower", "setMotorPower", "upTempHumSensor", "getUpTempHumSensor", "setUpTempHumSensor", "vibrateSensor", "getVibrateSensor", "setVibrateSensor", "weatherStation", "getWeatherStation", "setWeatherStation", "xRodLock", "getXRodLock", "setXRodLock", "xRodRelease", "getXRodRelease", "setXRodRelease", "xRodStall", "getXRodStall", "setXRodStall", "yRodLock", "getYRodLock", "setYRodLock", "yRodRelease", "getYRodRelease", "setYRodRelease", "yRodStall", "getYRodStall", "setYRodStall", "zRodLock", "getZRodLock", "setZRodLock", "zRodRelease", "getZRodRelease", "setZRodRelease", "zRodStall", "getZRodStall", "setZRodStall", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AutoCheckResult.class */
public final class AutoCheckResult {
    private boolean cabinOpenLimit;
    private boolean cabinCloseLimit;
    private boolean cabinStall;
    private boolean xRodLock;
    private boolean xRodRelease;
    private boolean xRodStall;
    private boolean yRodLock;
    private boolean yRodRelease;
    private boolean yRodStall;
    private boolean zRodLock;
    private boolean zRodRelease;
    private boolean zRodStall;
    private boolean weatherStation;
    private boolean upTempHumSensor;
    private boolean downTempHumSensor;
    private boolean vibrateSensor;
    private boolean backupBattery;
    private boolean motorDriver;
    private boolean motorPower;
    private boolean motorDriverChip;

    @Nullable
    private List<String> airCheckState;

    @NotNull
    private AutoCheckStateEnum autoCheckState = AutoCheckStateEnum.NOT_START;

    public final boolean getCabinOpenLimit() {
        return this.cabinOpenLimit;
    }

    public final void setCabinOpenLimit(boolean z) {
        this.cabinOpenLimit = z;
    }

    public final boolean getCabinCloseLimit() {
        return this.cabinCloseLimit;
    }

    public final void setCabinCloseLimit(boolean z) {
        this.cabinCloseLimit = z;
    }

    public final boolean getCabinStall() {
        return this.cabinStall;
    }

    public final void setCabinStall(boolean z) {
        this.cabinStall = z;
    }

    public final boolean getXRodLock() {
        return this.xRodLock;
    }

    public final void setXRodLock(boolean z) {
        this.xRodLock = z;
    }

    public final boolean getXRodRelease() {
        return this.xRodRelease;
    }

    public final void setXRodRelease(boolean z) {
        this.xRodRelease = z;
    }

    public final boolean getXRodStall() {
        return this.xRodStall;
    }

    public final void setXRodStall(boolean z) {
        this.xRodStall = z;
    }

    public final boolean getYRodLock() {
        return this.yRodLock;
    }

    public final void setYRodLock(boolean z) {
        this.yRodLock = z;
    }

    public final boolean getYRodRelease() {
        return this.yRodRelease;
    }

    public final void setYRodRelease(boolean z) {
        this.yRodRelease = z;
    }

    public final boolean getYRodStall() {
        return this.yRodStall;
    }

    public final void setYRodStall(boolean z) {
        this.yRodStall = z;
    }

    public final boolean getZRodLock() {
        return this.zRodLock;
    }

    public final void setZRodLock(boolean z) {
        this.zRodLock = z;
    }

    public final boolean getZRodRelease() {
        return this.zRodRelease;
    }

    public final void setZRodRelease(boolean z) {
        this.zRodRelease = z;
    }

    public final boolean getZRodStall() {
        return this.zRodStall;
    }

    public final void setZRodStall(boolean z) {
        this.zRodStall = z;
    }

    public final boolean getWeatherStation() {
        return this.weatherStation;
    }

    public final void setWeatherStation(boolean z) {
        this.weatherStation = z;
    }

    public final boolean getUpTempHumSensor() {
        return this.upTempHumSensor;
    }

    public final void setUpTempHumSensor(boolean z) {
        this.upTempHumSensor = z;
    }

    public final boolean getDownTempHumSensor() {
        return this.downTempHumSensor;
    }

    public final void setDownTempHumSensor(boolean z) {
        this.downTempHumSensor = z;
    }

    public final boolean getVibrateSensor() {
        return this.vibrateSensor;
    }

    public final void setVibrateSensor(boolean z) {
        this.vibrateSensor = z;
    }

    public final boolean getBackupBattery() {
        return this.backupBattery;
    }

    public final void setBackupBattery(boolean z) {
        this.backupBattery = z;
    }

    public final boolean getMotorDriver() {
        return this.motorDriver;
    }

    public final void setMotorDriver(boolean z) {
        this.motorDriver = z;
    }

    public final boolean getMotorPower() {
        return this.motorPower;
    }

    public final void setMotorPower(boolean z) {
        this.motorPower = z;
    }

    public final boolean getMotorDriverChip() {
        return this.motorDriverChip;
    }

    public final void setMotorDriverChip(boolean z) {
        this.motorDriverChip = z;
    }

    @Nullable
    public final List<String> getAirCheckState() {
        return this.airCheckState;
    }

    public final void setAirCheckState(@Nullable List<String> list) {
        this.airCheckState = list;
    }

    @NotNull
    public final AutoCheckStateEnum getAutoCheckState() {
        return this.autoCheckState;
    }

    public final void setAutoCheckState(@NotNull AutoCheckStateEnum autoCheckStateEnum) {
        Intrinsics.checkNotNullParameter(autoCheckStateEnum, "<set-?>");
        this.autoCheckState = autoCheckStateEnum;
    }

    @NotNull
    public String toString() {
        return "AutoCheckResult(cabinOpenLimit=" + this.cabinOpenLimit + ", cabinCloseLimit=" + this.cabinCloseLimit + ", cabinStall=" + this.cabinStall + ", xRodLock=" + this.xRodLock + ", xRodRelease=" + this.xRodRelease + ", xRodStall=" + this.xRodStall + ", yRodLock=" + this.yRodLock + ", yRodRelease=" + this.yRodRelease + ", yRodStall=" + this.yRodStall + ", zRodLock=" + this.zRodLock + ", zRodRelease=" + this.zRodRelease + ", zRodStall=" + this.zRodStall + ", weatherStation=" + this.weatherStation + ", upTempHumSensor=" + this.upTempHumSensor + ", downTempHumSensor=" + this.downTempHumSensor + ", vibrateSensor=" + this.vibrateSensor + ", backupBattery=" + this.backupBattery + ", motorDriver=" + this.motorDriver + ", motorPower=" + this.motorPower + ", motorDriverChip=" + this.motorDriverChip + ", airCheckState=" + this.airCheckState + ", autoCheckState=" + this.autoCheckState + ")";
    }
}
