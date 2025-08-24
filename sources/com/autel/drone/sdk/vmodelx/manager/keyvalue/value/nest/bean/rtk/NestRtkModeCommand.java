package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkModeCommand;", "", "()V", "altitude", "", "getAltitude", "()D", "setAltitude", "(D)V", "latitude", "getLatitude", "setLatitude", "longitude", "getLongitude", "setLongitude", "workMode", "", "getWorkMode", "()I", "setWorkMode", "(I)V", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkModeCommand.class */
public final class NestRtkModeCommand {
    private int workMode;
    private double latitude;
    private double longitude;
    private double altitude;

    public final int getWorkMode() {
        return this.workMode;
    }

    public final void setWorkMode(int i) {
        this.workMode = i;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final double getAltitude() {
        return this.altitude;
    }

    public final void setAltitude(double d) {
        this.altitude = d;
    }

    @NotNull
    public String toString() {
        int i = this.workMode;
        double d = this.latitude;
        double d2 = this.longitude;
        double d3 = this.altitude;
        return "NestRtkModeCommand(workMode=" + i + ", latitude=" + d + ", longitude=" + i + ", altitude=" + d2 + ")";
    }
}
