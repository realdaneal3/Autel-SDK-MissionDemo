package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0004J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus;", "", "()V", "XRobError", "", "YRobError", "ZRobError", "cabinError", "commandError", "dataError", "isScram", "isCabinError", "isCommandError", "isDataError", "isXRobError", "isYRobError", "isZRobError", "setCabinError", "", "setCommandError", "setDataError", "setScram", "scram", "setXRobError", "setYRobError", "setZRobError", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/MotorCommandStatus.class */
public final class MotorCommandStatus {
    private boolean dataError;
    private boolean cabinError;
    private boolean XRobError;
    private boolean YRobError;
    private boolean ZRobError;
    private boolean commandError;
    private boolean isScram;

    public final boolean isDataError() {
        return this.dataError;
    }

    public final void setDataError(boolean z) {
        this.dataError = z;
    }

    public final boolean isCabinError() {
        return this.cabinError;
    }

    public final boolean isZRobError() {
        return this.ZRobError;
    }

    public final void setZRobError(boolean z) {
        this.ZRobError = z;
    }

    public final void setCabinError(boolean z) {
        this.cabinError = z;
    }

    public final boolean isXRobError() {
        return this.XRobError;
    }

    public final void setXRobError(boolean z) {
        this.XRobError = z;
    }

    public final boolean isYRobError() {
        return this.YRobError;
    }

    public final void setYRobError(boolean z) {
        this.YRobError = z;
    }

    public final boolean isCommandError() {
        return this.commandError;
    }

    public final void setCommandError(boolean z) {
        this.commandError = z;
    }

    public final boolean isScram() {
        return this.isScram;
    }

    public final void setScram(boolean z) {
        this.isScram = z;
    }

    @NotNull
    public String toString() {
        return "MotorCommandStatus{dataError=" + this.dataError + ", cabinError=" + this.cabinError + ", XRobError=" + this.XRobError + ", YRobError=" + this.YRobError + ", commandError=" + this.commandError + ", isScram=" + this.isScram + "}";
    }
}
