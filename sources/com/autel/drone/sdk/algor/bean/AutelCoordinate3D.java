package com.autel.drone.sdk.algor.bean;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/algor/bean/AutelCoordinate3D;", "Ljava/io/Serializable;", "latitude", "", "longitude", "(DD)V", "altitude", "(D)V", "(DDD)V", "getAltitude", "()D", "setAltitude", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "toString", "", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/AutelCoordinate3D.class */
public final class AutelCoordinate3D implements Serializable {
    private double latitude;
    private double longitude;
    private double altitude;

    public AutelCoordinate3D(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }

    public AutelCoordinate3D(double d) {
        this.longitude = -1000.0d;
        this.latitude = d;
    }

    public AutelCoordinate3D(double d, double d2, double d3) {
        this.latitude = d;
        this.longitude = d2;
        this.altitude = d3;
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
        double d = this.latitude;
        double d2 = this.longitude;
        double d3 = this.altitude;
        return "latitude = " + d + "  longitude = " + d + "  altitude = " + d2;
    }
}
