package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JO\u0010\"\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus;", "", "err_code", "", "pressure", "temperature", "humidity", "wind_speed", "wind_dir", "rainfall", "(IIIIIII)V", "getErr_code", "()I", "setErr_code", "(I)V", "getHumidity", "setHumidity", "getPressure", "setPressure", "getRainfall", "setRainfall", "getTemperature", "setTemperature", "getWind_dir", "setWind_dir", "getWind_speed", "setWind_speed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/AtmosStatus.class */
public final class AtmosStatus {
    private int err_code;
    private int pressure;
    private int temperature;
    private int humidity;
    private int wind_speed;
    private int wind_dir;
    private int rainfall;

    public AtmosStatus(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.err_code = i;
        this.pressure = i2;
        this.temperature = i3;
        this.humidity = i4;
        this.wind_speed = i5;
        this.wind_dir = i6;
        this.rainfall = i7;
    }

    public /* synthetic */ AtmosStatus(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) != 0 ? 0 : i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? 0 : i7);
    }

    public static /* synthetic */ AtmosStatus copy$default(AtmosStatus atmosStatus, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = atmosStatus.err_code;
        }
        if ((i8 & 2) != 0) {
            i2 = atmosStatus.pressure;
        }
        if ((i8 & 4) != 0) {
            i3 = atmosStatus.temperature;
        }
        if ((i8 & 8) != 0) {
            i4 = atmosStatus.humidity;
        }
        if ((i8 & 16) != 0) {
            i5 = atmosStatus.wind_speed;
        }
        if ((i8 & 32) != 0) {
            i6 = atmosStatus.wind_dir;
        }
        if ((i8 & 64) != 0) {
            i7 = atmosStatus.rainfall;
        }
        return atmosStatus.copy(i, i2, i3, i4, i5, i6, i7);
    }

    public AtmosStatus() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public final int getErr_code() {
        return this.err_code;
    }

    public final void setErr_code(int i) {
        this.err_code = i;
    }

    public final int getPressure() {
        return this.pressure;
    }

    public final void setPressure(int i) {
        this.pressure = i;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public final void setTemperature(int i) {
        this.temperature = i;
    }

    public final int getHumidity() {
        return this.humidity;
    }

    public final void setHumidity(int i) {
        this.humidity = i;
    }

    public final int getWind_speed() {
        return this.wind_speed;
    }

    public final void setWind_speed(int i) {
        this.wind_speed = i;
    }

    public final int getWind_dir() {
        return this.wind_dir;
    }

    public final void setWind_dir(int i) {
        this.wind_dir = i;
    }

    public final int getRainfall() {
        return this.rainfall;
    }

    public final void setRainfall(int i) {
        this.rainfall = i;
    }

    public final int component1() {
        return this.err_code;
    }

    public final int component2() {
        return this.pressure;
    }

    public final int component3() {
        return this.temperature;
    }

    public final int component4() {
        return this.humidity;
    }

    public final int component5() {
        return this.wind_speed;
    }

    public final int component6() {
        return this.wind_dir;
    }

    public final int component7() {
        return this.rainfall;
    }

    @NotNull
    public final AtmosStatus copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new AtmosStatus(i, i2, i3, i4, i5, i6, i7);
    }

    @NotNull
    public String toString() {
        return "AtmosStatus(err_code=" + this.err_code + ", pressure=" + this.pressure + ", temperature=" + this.temperature + ", humidity=" + this.humidity + ", wind_speed=" + this.wind_speed + ", wind_dir=" + this.wind_dir + ", rainfall=" + this.rainfall + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.rainfall) + r0.a(this.wind_dir, r0.a(this.wind_speed, r0.a(this.humidity, r0.a(this.temperature, r0.a(this.pressure, Integer.hashCode(this.err_code) * 31, 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AtmosStatus)) {
            return false;
        }
        AtmosStatus atmosStatus = (AtmosStatus) obj;
        return this.err_code == atmosStatus.err_code && this.pressure == atmosStatus.pressure && this.temperature == atmosStatus.temperature && this.humidity == atmosStatus.humidity && this.wind_speed == atmosStatus.wind_speed && this.wind_dir == atmosStatus.wind_dir && this.rainfall == atmosStatus.rainfall;
    }
}
