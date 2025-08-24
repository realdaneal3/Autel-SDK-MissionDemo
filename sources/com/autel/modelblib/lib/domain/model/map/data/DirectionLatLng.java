package com.autel.modelblib.lib.domain.model.map.data;

import com.autel.base.proguard.p0;
import java.util.Objects;

/* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/map/data/DirectionLatLng.class */
public class DirectionLatLng {
    private double latitude;
    private double longitude;
    private double degree;

    public DirectionLatLng(double d, double d2, double d3) {
        this.latitude = d;
        this.longitude = d2;
        this.degree = d3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectionLatLng)) {
            return false;
        }
        DirectionLatLng directionLatLng = (DirectionLatLng) obj;
        return Double.compare(directionLatLng.latitude, this.latitude) == 0 && Double.compare(directionLatLng.longitude, this.longitude) == 0 && Double.compare(directionLatLng.degree, this.degree) == 0;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.latitude), Double.valueOf(this.longitude), Double.valueOf(this.degree));
    }

    public String toString() {
        return p0.a("DirectionLatLng{latitude=").append(this.latitude).append(", longitude=").append(this.longitude).append(", degree=").append(this.degree).append('}').toString();
    }

    public double getLatitude() {
        return this.latitude;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public double getDegree() {
        return this.degree;
    }

    public void setDegree(double d) {
        this.degree = d;
    }
}
