package com.autel.drone.sdk.vmodelx.nest.entity;

import autel.protocol.VersionMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\b\u0010%\u001a\u00020&H\u0016R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011¨\u0006'"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo;", "", "motorBoardError", "", "imageTransPowerError", "imageTransPower", "motorPower", "upsPower", "fanPowerA", "fanPowerB", "fanPowerC", "airPowerA", "airPowerB", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAirPowerA", "()Ljava/lang/Boolean;", "setAirPowerA", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAirPowerB", "setAirPowerB", "getFanPowerA", "setFanPowerA", "getFanPowerB", "setFanPowerB", "getFanPowerC", "setFanPowerC", "getImageTransPower", "setImageTransPower", "getImageTransPowerError", "setImageTransPowerError", "getMotorBoardError", "setMotorBoardError", "getMotorPower", "setMotorPower", "getUpsPower", "setUpsPower", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/PowerStatusInfo.class */
public final class PowerStatusInfo {

    @Nullable
    private Boolean motorBoardError;

    @Nullable
    private Boolean imageTransPowerError;

    @Nullable
    private Boolean imageTransPower;

    @Nullable
    private Boolean motorPower;

    @Nullable
    private Boolean upsPower;

    @Nullable
    private Boolean fanPowerA;

    @Nullable
    private Boolean fanPowerB;

    @Nullable
    private Boolean fanPowerC;

    @Nullable
    private Boolean airPowerA;

    @Nullable
    private Boolean airPowerB;

    public PowerStatusInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10) {
        this.motorBoardError = bool;
        this.imageTransPowerError = bool2;
        this.imageTransPower = bool3;
        this.motorPower = bool4;
        this.upsPower = bool5;
        this.fanPowerA = bool6;
        this.fanPowerB = bool7;
        this.fanPowerC = bool8;
        this.airPowerA = bool9;
        this.airPowerB = bool10;
    }

    public /* synthetic */ PowerStatusInfo(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.FALSE : bool3, (i & 8) != 0 ? Boolean.FALSE : bool4, (i & 16) != 0 ? Boolean.FALSE : bool5, (i & 32) != 0 ? Boolean.FALSE : bool6, (i & 64) != 0 ? Boolean.FALSE : bool7, (i & 128) != 0 ? Boolean.FALSE : bool8, (i & 256) != 0 ? Boolean.FALSE : bool9, (i & 512) != 0 ? Boolean.FALSE : bool10);
    }

    public PowerStatusInfo() {
        this(null, null, null, null, null, null, null, null, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
    }

    @Nullable
    public final Boolean getMotorBoardError() {
        return this.motorBoardError;
    }

    public final void setMotorBoardError(@Nullable Boolean bool) {
        this.motorBoardError = bool;
    }

    @Nullable
    public final Boolean getImageTransPowerError() {
        return this.imageTransPowerError;
    }

    public final void setImageTransPowerError(@Nullable Boolean bool) {
        this.imageTransPowerError = bool;
    }

    @Nullable
    public final Boolean getImageTransPower() {
        return this.imageTransPower;
    }

    public final void setImageTransPower(@Nullable Boolean bool) {
        this.imageTransPower = bool;
    }

    @Nullable
    public final Boolean getMotorPower() {
        return this.motorPower;
    }

    public final void setMotorPower(@Nullable Boolean bool) {
        this.motorPower = bool;
    }

    @Nullable
    public final Boolean getUpsPower() {
        return this.upsPower;
    }

    public final void setUpsPower(@Nullable Boolean bool) {
        this.upsPower = bool;
    }

    @Nullable
    public final Boolean getFanPowerA() {
        return this.fanPowerA;
    }

    public final void setFanPowerA(@Nullable Boolean bool) {
        this.fanPowerA = bool;
    }

    @Nullable
    public final Boolean getFanPowerB() {
        return this.fanPowerB;
    }

    public final void setFanPowerB(@Nullable Boolean bool) {
        this.fanPowerB = bool;
    }

    @Nullable
    public final Boolean getFanPowerC() {
        return this.fanPowerC;
    }

    public final void setFanPowerC(@Nullable Boolean bool) {
        this.fanPowerC = bool;
    }

    @Nullable
    public final Boolean getAirPowerA() {
        return this.airPowerA;
    }

    public final void setAirPowerA(@Nullable Boolean bool) {
        this.airPowerA = bool;
    }

    @Nullable
    public final Boolean getAirPowerB() {
        return this.airPowerB;
    }

    public final void setAirPowerB(@Nullable Boolean bool) {
        this.airPowerB = bool;
    }

    @NotNull
    public String toString() {
        return "PowerStatusInfo(motorBoardError=" + this.motorBoardError + ", imageTransPowerError=" + this.imageTransPowerError + ", imageTransPower=" + this.imageTransPower + ", motorPower=" + this.motorPower + ", upsPower=" + this.upsPower + ", fanPowerA=" + this.fanPowerA + ", fanPowerB=" + this.fanPowerB + ", fanPowerC=" + this.fanPowerC + ", airPowerA=" + this.airPowerA + ", airPowerB=" + this.airPowerB + ")";
    }
}
