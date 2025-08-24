package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0004J\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010'\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010(\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010)\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010*\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010,\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010-\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0004J\b\u0010.\u001a\u00020/H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u00060"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo;", "", "()V", "batLimit", "", "busLimit", "chargeErrorA", "", "getChargeErrorA", "()Z", "setChargeErrorA", "(Z)V", "chargeErrorB", "getChargeErrorB", "setChargeErrorB", "chargeOpeningPos", "i2CError", "iBat", "iBus", "initFail", "status", "vBat", "vBus", "getBatLimit", "getBusLimit", "getStatus", "getiBat", "getiBus", "getvBat", "getvBus", "isChargeOpeningPos", "isI2CError", "isInitFail", "setBatLimit", "", "bat_limit", "setBusLimit", "bus_limit", "setChargeOpeningPos", "setI2CError", "setInitFail", "setStatus", "setiBat", "setiBus", "setvBat", "setvBus", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/ChargeInfo.class */
public final class ChargeInfo {
    private boolean chargeErrorA;
    private boolean chargeErrorB;
    private boolean chargeOpeningPos;
    private boolean i2CError;
    private boolean initFail;
    private int status;
    private int busLimit;
    private int batLimit;
    private int vBus;
    private int vBat;
    private int iBus;
    private int iBat;

    public final boolean getChargeErrorA() {
        return this.chargeErrorA;
    }

    public final void setChargeErrorA(boolean z) {
        this.chargeErrorA = z;
    }

    public final boolean getChargeErrorB() {
        return this.chargeErrorB;
    }

    public final void setChargeErrorB(boolean z) {
        this.chargeErrorB = z;
    }

    public final boolean isChargeOpeningPos() {
        return this.chargeOpeningPos;
    }

    public final void setChargeOpeningPos(boolean z) {
        this.chargeOpeningPos = z;
    }

    public final boolean isI2CError() {
        return this.i2CError;
    }

    public final void setI2CError(boolean z) {
        this.i2CError = z;
    }

    public final boolean isInitFail() {
        return this.initFail;
    }

    public final void setInitFail(boolean z) {
        this.initFail = z;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final int getBusLimit() {
        return this.busLimit;
    }

    public final void setBusLimit(int i) {
        this.busLimit = i;
    }

    public final int getBatLimit() {
        return this.batLimit;
    }

    public final void setBatLimit(int i) {
        this.batLimit = i;
    }

    public final int getvBus() {
        return this.vBus;
    }

    public final void setvBus(int i) {
        this.vBus = i;
    }

    public final int getvBat() {
        return this.vBat;
    }

    public final void setvBat(int i) {
        this.vBat = i;
    }

    public final int getiBus() {
        return this.iBus;
    }

    public final void setiBus(int i) {
        this.iBus = i;
    }

    public final int getiBat() {
        return this.iBat;
    }

    public final void setiBat(int i) {
        this.iBat = i;
    }

    @NotNull
    public String toString() {
        return "ChargeInfo{chargeOpeningPos=" + this.chargeOpeningPos + ", I2C_Error=" + this.i2CError + ", initFail=" + this.initFail + ", status=" + this.status + ", bus_limit=" + this.busLimit + ", bat_limit=" + this.batLimit + ", vbus=" + this.vBus + ", vbat=" + this.vBat + ", ibus=" + this.iBus + ", ibat=" + this.iBat + "}";
    }
}
