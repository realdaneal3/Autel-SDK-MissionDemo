package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JO\u0010!\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\f\"\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCStateNtfyBean;", "", "rcSignalQuality", "", "dspSignalQuality", "remainPowerPercent", "calibrationState", "batteryTemperature", "chargingVoltage", "isDroneNestMode", "(IIIIIII)V", "getBatteryTemperature", "()I", "setBatteryTemperature", "(I)V", "getCalibrationState", "setCalibrationState", "getChargingVoltage", "setChargingVoltage", "getDspSignalQuality", "setDspSignalQuality", "setDroneNestMode", "getRcSignalQuality", "setRcSignalQuality", "getRemainPowerPercent", "setRemainPowerPercent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCStateNtfyBean.class */
public final class RCStateNtfyBean {
    private int rcSignalQuality;
    private int dspSignalQuality;
    private int remainPowerPercent;
    private int calibrationState;
    private int batteryTemperature;
    private int chargingVoltage;
    private int isDroneNestMode;

    public RCStateNtfyBean(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.rcSignalQuality = i;
        this.dspSignalQuality = i2;
        this.remainPowerPercent = i3;
        this.calibrationState = i4;
        this.batteryTemperature = i5;
        this.chargingVoltage = i6;
        this.isDroneNestMode = i7;
    }

    public /* synthetic */ RCStateNtfyBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) != 0 ? 0 : i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? 0 : i7);
    }

    public static /* synthetic */ RCStateNtfyBean copy$default(RCStateNtfyBean rCStateNtfyBean, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = rCStateNtfyBean.rcSignalQuality;
        }
        if ((i8 & 2) != 0) {
            i2 = rCStateNtfyBean.dspSignalQuality;
        }
        if ((i8 & 4) != 0) {
            i3 = rCStateNtfyBean.remainPowerPercent;
        }
        if ((i8 & 8) != 0) {
            i4 = rCStateNtfyBean.calibrationState;
        }
        if ((i8 & 16) != 0) {
            i5 = rCStateNtfyBean.batteryTemperature;
        }
        if ((i8 & 32) != 0) {
            i6 = rCStateNtfyBean.chargingVoltage;
        }
        if ((i8 & 64) != 0) {
            i7 = rCStateNtfyBean.isDroneNestMode;
        }
        return rCStateNtfyBean.copy(i, i2, i3, i4, i5, i6, i7);
    }

    public RCStateNtfyBean() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public final int getRcSignalQuality() {
        return this.rcSignalQuality;
    }

    public final void setRcSignalQuality(int i) {
        this.rcSignalQuality = i;
    }

    public final int getDspSignalQuality() {
        return this.dspSignalQuality;
    }

    public final void setDspSignalQuality(int i) {
        this.dspSignalQuality = i;
    }

    public final int getRemainPowerPercent() {
        return this.remainPowerPercent;
    }

    public final void setRemainPowerPercent(int i) {
        this.remainPowerPercent = i;
    }

    public final int getCalibrationState() {
        return this.calibrationState;
    }

    public final void setCalibrationState(int i) {
        this.calibrationState = i;
    }

    public final int getBatteryTemperature() {
        return this.batteryTemperature;
    }

    public final void setBatteryTemperature(int i) {
        this.batteryTemperature = i;
    }

    public final int getChargingVoltage() {
        return this.chargingVoltage;
    }

    public final void setChargingVoltage(int i) {
        this.chargingVoltage = i;
    }

    public final int isDroneNestMode() {
        return this.isDroneNestMode;
    }

    public final void setDroneNestMode(int i) {
        this.isDroneNestMode = i;
    }

    public final int component1() {
        return this.rcSignalQuality;
    }

    public final int component2() {
        return this.dspSignalQuality;
    }

    public final int component3() {
        return this.remainPowerPercent;
    }

    public final int component4() {
        return this.calibrationState;
    }

    public final int component5() {
        return this.batteryTemperature;
    }

    public final int component6() {
        return this.chargingVoltage;
    }

    public final int component7() {
        return this.isDroneNestMode;
    }

    @NotNull
    public final RCStateNtfyBean copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new RCStateNtfyBean(i, i2, i3, i4, i5, i6, i7);
    }

    @NotNull
    public String toString() {
        return "RCStateNtfyBean(rcSignalQuality=" + this.rcSignalQuality + ", dspSignalQuality=" + this.dspSignalQuality + ", remainPowerPercent=" + this.remainPowerPercent + ", calibrationState=" + this.calibrationState + ", batteryTemperature=" + this.batteryTemperature + ", chargingVoltage=" + this.chargingVoltage + ", isDroneNestMode=" + this.isDroneNestMode + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.isDroneNestMode) + r0.a(this.chargingVoltage, r0.a(this.batteryTemperature, r0.a(this.calibrationState, r0.a(this.remainPowerPercent, r0.a(this.dspSignalQuality, Integer.hashCode(this.rcSignalQuality) * 31, 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RCStateNtfyBean)) {
            return false;
        }
        RCStateNtfyBean rCStateNtfyBean = (RCStateNtfyBean) obj;
        return this.rcSignalQuality == rCStateNtfyBean.rcSignalQuality && this.dspSignalQuality == rCStateNtfyBean.dspSignalQuality && this.remainPowerPercent == rCStateNtfyBean.remainPowerPercent && this.calibrationState == rCStateNtfyBean.calibrationState && this.batteryTemperature == rCStateNtfyBean.batteryTemperature && this.chargingVoltage == rCStateNtfyBean.chargingVoltage && this.isDroneNestMode == rCStateNtfyBean.isDroneNestMode;
    }
}
