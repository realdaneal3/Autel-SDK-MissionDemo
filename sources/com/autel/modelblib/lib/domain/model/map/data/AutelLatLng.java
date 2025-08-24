package com.autel.modelblib.lib.domain.model.map.data;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.autel.base.proguard.p0;
import java.util.Objects;

/* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/map/data/AutelLatLng.class */
public class AutelLatLng implements Cloneable {
    public static final float MIN_LATITUDE = -90.0f;
    public static final float MAX_LATITUDE = 90.0f;
    public static final float MIN_LONGITUDE = -180.0f;
    public static final float MAX_LONGITUDE = 180.0f;
    private double latitude;
    private double longitude;
    private float altitude;

    public AutelLatLng() {
        this.altitude = 0.0f;
        this.latitude = 0.0d;
        this.longitude = 0.0d;
    }

    public AutelLatLng(double d, double d2) {
        this.altitude = 0.0f;
        setLatitude(d);
        setLongitude(d2);
    }

    public AutelLatLng(double d, double d2, float f) {
        this.altitude = 0.0f;
        setLatitude(d);
        setLongitude(d2);
        setAltitude(f);
    }

    public AutelLatLng(AutelLatLng autelLatLng) {
        this(autelLatLng.latitude, autelLatLng.longitude, autelLatLng.altitude);
    }

    public static boolean checkLegality(double d, double d2) {
        return !Double.isNaN(d) && !Double.isNaN(d2) && d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }

    public static boolean isNoZeroValid(AutelLatLng autelLatLng) {
        return (autelLatLng == null || autelLatLng.getLatitude() == 0.0d || autelLatLng.getLongitude() == 0.0d) ? false : true;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public void setLatitude(@FloatRange(from = -90.0d, to = 90.0d) double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("latitude must not be NaN");
        }
        if (Math.abs(d) > 90.0d) {
            throw new IllegalArgumentException("latitude must be between -90 and 90 : " + d);
        }
        this.latitude = d;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLongitude(@FloatRange(from = -180.0d, to = 180.0d) double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("longitude must not be NaN");
        }
        if (Math.abs(this.latitude) > 180.0d) {
            throw new IllegalArgumentException("longitude must be between -180 and 180");
        }
        this.longitude = d;
    }

    public float getAltitude() {
        return this.altitude;
    }

    public void setAltitude(float f) {
        this.altitude = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutelLatLng)) {
            return false;
        }
        AutelLatLng autelLatLng = (AutelLatLng) obj;
        return Double.compare(autelLatLng.getLatitude(), getLatitude()) == 0 && Double.compare(autelLatLng.getLongitude(), getLongitude()) == 0 && Float.compare(autelLatLng.getAltitude(), getAltitude()) == 0;
    }

    @NonNull
    public Object clone() {
        return super.clone();
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(getLatitude()), Double.valueOf(getLongitude()), Float.valueOf(getAltitude()));
    }

    public boolean isNoZeroValid() {
        return (this.latitude == 0.0d || this.longitude == 0.0d) ? false : true;
    }

    @NonNull
    public String toString() {
        return p0.a("AutelLatlng: ").append(this.latitude).append(", ").append(this.longitude).append(", ").append(this.altitude).toString();
    }
}
