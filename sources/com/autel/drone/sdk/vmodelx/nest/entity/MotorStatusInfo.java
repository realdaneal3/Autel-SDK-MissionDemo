package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u001c\u001a\u00020\nJ\b\u0010\u001d\u001a\u0004\u0018\u00010\fJ\b\u0010\u001e\u001a\u0004\u0018\u00010\fJ\b\u0010\u001f\u001a\u0004\u0018\u00010\fJ\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\nJ\u0006\u0010#\u001a\u00020\u0004J\u0006\u0010$\u001a\u00020\u0004J\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\u0004J\u0006\u0010(\u001a\u00020\u0004J\u0006\u0010)\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020\u0004J\u0006\u0010+\u001a\u00020\u0004J\u0006\u0010,\u001a\u00020\u0004J\u0006\u0010-\u001a\u00020\u0004J\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0004J\u0010\u00102\u001a\u0002002\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u00103\u001a\u0002002\u0006\u0010\t\u001a\u00020\nJ\u0010\u00104\u001a\u0002002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u000e\u00105\u001a\u0002002\u0006\u0010\r\u001a\u00020\fJ\u0010\u00106\u001a\u0002002\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\u000e\u00107\u001a\u0002002\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u00108\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u00109\u001a\u0002002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010:\u001a\u0002002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010;\u001a\u0002002\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010<\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010=\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010>\u001a\u0002002\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010?\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010@\u001a\u0002002\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010A\u001a\u0002002\u0006\u0010\u0017\u001a\u00020\nJ\u000e\u0010B\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010C\u001a\u0002002\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010D\u001a\u0002002\u0006\u0010\u001a\u001a\u00020\u0004J\b\u0010E\u001a\u00020FH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u0006G"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/MotorStatusInfo;", "", "()V", "XRodPause", "", "YRodPause", "doorPause", "doorSta", "Lcom/autel/drone/sdk/vmodelx/nest/entity/DoorStatusEnum;", "door_angle", "", "positionXBar", "Lcom/autel/drone/sdk/vmodelx/nest/entity/RodStatusEnum;", "positionYBar", "positionZBar", "scram", "stall", "xRodCoor", "xScram", "xStall", "yRodCoor", "yScram", "yStall", "zRodCoor", "zRodPause", "zScram", "zStall", "getDoorSta", "getDoor_angle", "getPositionXBar", "getPositionYBar", "getPositionZBar", "getxRodCoor", "getyRodCoor", "getzRodCoor", "isDoorPause", "isScram", "isStall", "isXRodPause", "isYRodPause", "isxScram", "isxStall", "isyScram", "isyStall", "iszRodPause", "iszScram", "iszStall", "setDoorPause", "", "doorPaus", "setDoorSta", "setDoor_angle", "setPositionXBar", "setPositionYBar", "setPositionZBar", "setScram", "setStall", "setXRodPause", "setYRodPause", "setxRodCoor", "setxScram", "setxStall", "setyRodCoor", "setyScram", "setyStall", "setzRodCoor", "setzRodPause", "setzScram", "setzStall", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/MotorStatusInfo.class */
public final class MotorStatusInfo {

    @Nullable
    private DoorStatusEnum doorSta;
    private boolean doorPause;
    private int door_angle;
    private boolean stall;
    private boolean xStall;
    private boolean yStall;
    private boolean zStall;
    private boolean scram;
    private boolean xScram;
    private boolean yScram;
    private boolean zScram;
    private boolean XRodPause;
    private boolean YRodPause;
    private boolean zRodPause;

    @Nullable
    private RodStatusEnum positionXBar;

    @Nullable
    private RodStatusEnum positionYBar;

    @Nullable
    private RodStatusEnum positionZBar;
    private int xRodCoor;
    private int yRodCoor;
    private int zRodCoor;

    public final boolean isxStall() {
        return this.xStall;
    }

    public final void setxStall(boolean z) {
        this.xStall = z;
    }

    public final boolean isyStall() {
        return this.yStall;
    }

    public final void setyStall(boolean z) {
        this.yStall = z;
    }

    public final boolean iszStall() {
        return this.zStall;
    }

    public final void setzStall(boolean z) {
        this.zStall = z;
    }

    public final boolean isxScram() {
        return this.xScram;
    }

    public final void setxScram(boolean z) {
        this.xScram = z;
    }

    public final boolean isyScram() {
        return this.yScram;
    }

    public final void setyScram(boolean z) {
        this.yScram = z;
    }

    public final boolean iszScram() {
        return this.zScram;
    }

    public final void setzScram(boolean z) {
        this.zScram = z;
    }

    public final boolean iszRodPause() {
        return this.zRodPause;
    }

    public final void setzRodPause(boolean z) {
        this.zRodPause = z;
    }

    public final boolean isStall() {
        return this.stall;
    }

    public final void setStall(boolean z) {
        this.stall = z;
    }

    public final boolean isScram() {
        return this.scram;
    }

    public final void setScram(boolean z) {
        this.scram = z;
    }

    public final int getzRodCoor() {
        return this.zRodCoor;
    }

    public final void setzRodCoor(int i) {
        this.zRodCoor = i;
    }

    @Nullable
    public final DoorStatusEnum getDoorSta() {
        return this.doorSta;
    }

    public final void setDoorSta(@Nullable DoorStatusEnum doorStatusEnum) {
        this.doorSta = doorStatusEnum;
    }

    public final boolean isDoorPause() {
        return this.doorPause;
    }

    public final void setDoorPause(boolean z) {
        this.doorPause = z;
    }

    public final boolean isXRodPause() {
        return this.XRodPause;
    }

    public final void setXRodPause(boolean z) {
        this.XRodPause = z;
    }

    public final boolean isYRodPause() {
        return this.YRodPause;
    }

    public final void setYRodPause(boolean z) {
        this.YRodPause = z;
    }

    public final int getDoor_angle() {
        return this.door_angle;
    }

    public final void setDoor_angle(int i) {
        this.door_angle = i;
    }

    public final int getxRodCoor() {
        return this.xRodCoor;
    }

    public final void setxRodCoor(int i) {
        this.xRodCoor = i;
    }

    public final int getyRodCoor() {
        return this.yRodCoor;
    }

    @NotNull
    public String toString() {
        return "MotorStatusInfo{doorSta=" + this.doorSta + ", doorPause=" + this.doorPause + ", door_angle=" + this.door_angle + ", stall=" + this.stall + ", xStall=" + this.xStall + ", yStall=" + this.yStall + ", zStall=" + this.zStall + ", scram=" + this.scram + ", xScram=" + this.xScram + ", yScram=" + this.yScram + ", zScram=" + this.zScram + ", XRodPause=" + this.XRodPause + ", YRodPause=" + this.YRodPause + ", zRodPause=" + this.zRodPause + ", positionXBar=" + this.positionXBar + ", positionYBar=" + this.positionYBar + ", positionZBar=" + this.positionZBar + ", xRodCoor=" + this.xRodCoor + ", yRodCoor=" + this.yRodCoor + ", zRodCoor=" + this.zRodCoor + "}";
    }

    public final void setyRodCoor(int i) {
        this.yRodCoor = i;
    }

    @Nullable
    public final RodStatusEnum getPositionXBar() {
        return this.positionXBar;
    }

    public final void setPositionXBar(@Nullable RodStatusEnum rodStatusEnum) {
        this.positionXBar = rodStatusEnum;
    }

    @Nullable
    public final RodStatusEnum getPositionYBar() {
        return this.positionYBar;
    }

    public final void setPositionYBar(@NotNull RodStatusEnum rodStatusEnum) {
        Intrinsics.checkNotNullParameter(rodStatusEnum, "positionYBar");
        this.positionYBar = rodStatusEnum;
    }

    @Nullable
    public final RodStatusEnum getPositionZBar() {
        return this.positionZBar;
    }

    public final void setPositionZBar(@Nullable RodStatusEnum rodStatusEnum) {
        this.positionZBar = rodStatusEnum;
    }
}
