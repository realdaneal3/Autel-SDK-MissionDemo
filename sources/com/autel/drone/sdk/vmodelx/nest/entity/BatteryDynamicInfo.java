package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryDynamicInfo;", "", "()V", "cellNum", "", "getCellNum", "()I", "setCellNum", "(I)V", "cellVol", "getCellVol", "setCellVol", "current", "getCurrent", "setCurrent", "fullCap", "getFullCap", "setFullCap", "remainCap", "getRemainCap", "setRemainCap", "remainTime", "getRemainTime", "setRemainTime", "rsoc", "getRsoc", "setRsoc", "safeStatus", "getSafeStatus", "setSafeStatus", "status", "getStatus", "setStatus", "temperature", "getTemperature", "setTemperature", "voltage", "getVoltage", "setVoltage", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/BatteryDynamicInfo.class */
public final class BatteryDynamicInfo {
    private int status;
    private int safeStatus;
    private int voltage;
    private int current;
    private int remainCap;
    private int fullCap;
    private int temperature;
    private int cellVol;
    private int rsoc;
    private int cellNum;
    private int remainTime;

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final int getSafeStatus() {
        return this.safeStatus;
    }

    public final void setSafeStatus(int i) {
        this.safeStatus = i;
    }

    public final int getVoltage() {
        return this.voltage;
    }

    public final void setVoltage(int i) {
        this.voltage = i;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final int getRemainCap() {
        return this.remainCap;
    }

    public final void setRemainCap(int i) {
        this.remainCap = i;
    }

    public final int getFullCap() {
        return this.fullCap;
    }

    public final void setFullCap(int i) {
        this.fullCap = i;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public final void setTemperature(int i) {
        this.temperature = i;
    }

    public final int getCellVol() {
        return this.cellVol;
    }

    public final void setCellVol(int i) {
        this.cellVol = i;
    }

    public final int getRsoc() {
        return this.rsoc;
    }

    public final void setRsoc(int i) {
        this.rsoc = i;
    }

    public final int getCellNum() {
        return this.cellNum;
    }

    public final void setCellNum(int i) {
        this.cellNum = i;
    }

    public final int getRemainTime() {
        return this.remainTime;
    }

    public final void setRemainTime(int i) {
        this.remainTime = i;
    }

    @NotNull
    public String toString() {
        return "BatteryDynamicInfo(status=" + this.status + ", safeStatus=" + this.safeStatus + ", voltage=" + this.voltage + ", current=" + this.current + ", remainCap=" + this.remainCap + ", fullCap=" + this.fullCap + ", temperature=" + this.temperature + ", cellVol=" + this.cellVol + ", rsoc=" + this.rsoc + ", cellNum=" + this.cellNum + ", remainTime=" + this.remainTime + ")";
    }
}
