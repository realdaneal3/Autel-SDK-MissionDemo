package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus;", "", "err_code", "", "temperature", "humidity", "surface_temperature", "(IIII)V", "getErr_code", "()I", "setErr_code", "(I)V", "getHumidity", "setHumidity", "getSurface_temperature", "setSurface_temperature", "getTemperature", "setTemperature", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/TemperatureStatus.class */
public final class TemperatureStatus {
    private int err_code;
    private int temperature;
    private int humidity;
    private int surface_temperature;

    public TemperatureStatus(int i, int i2, int i3, int i4) {
        this.err_code = i;
        this.temperature = i2;
        this.humidity = i3;
        this.surface_temperature = i4;
    }

    public /* synthetic */ TemperatureStatus(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ TemperatureStatus copy$default(TemperatureStatus temperatureStatus, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = temperatureStatus.err_code;
        }
        if ((i5 & 2) != 0) {
            i2 = temperatureStatus.temperature;
        }
        if ((i5 & 4) != 0) {
            i3 = temperatureStatus.humidity;
        }
        if ((i5 & 8) != 0) {
            i4 = temperatureStatus.surface_temperature;
        }
        return temperatureStatus.copy(i, i2, i3, i4);
    }

    public TemperatureStatus() {
        this(0, 0, 0, 0, 15, null);
    }

    public final int getErr_code() {
        return this.err_code;
    }

    public final void setErr_code(int i) {
        this.err_code = i;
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

    public final int getSurface_temperature() {
        return this.surface_temperature;
    }

    public final void setSurface_temperature(int i) {
        this.surface_temperature = i;
    }

    public final int component1() {
        return this.err_code;
    }

    public final int component2() {
        return this.temperature;
    }

    public final int component3() {
        return this.humidity;
    }

    public final int component4() {
        return this.surface_temperature;
    }

    @NotNull
    public final TemperatureStatus copy(int i, int i2, int i3, int i4) {
        return new TemperatureStatus(i, i2, i3, i4);
    }

    @NotNull
    public String toString() {
        return "TemperatureStatus(err_code=" + this.err_code + ", temperature=" + this.temperature + ", humidity=" + this.humidity + ", surface_temperature=" + this.surface_temperature + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.surface_temperature) + r0.a(this.humidity, r0.a(this.temperature, Integer.hashCode(this.err_code) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemperatureStatus)) {
            return false;
        }
        TemperatureStatus temperatureStatus = (TemperatureStatus) obj;
        return this.err_code == temperatureStatus.err_code && this.temperature == temperatureStatus.temperature && this.humidity == temperatureStatus.humidity && this.surface_temperature == temperatureStatus.surface_temperature;
    }
}
