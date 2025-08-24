package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000e¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus;", "", "()V", "errCode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum;", "getErrCode", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum;", "setErrCode", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum;)V", "humidity", "", "getHumidity", "()F", "setHumidity", "(F)V", "pressure", "getPressure", "setPressure", "rainfall", "getRainfall", "setRainfall", "temp", "getTemp", "setTemp", "windDir", "getWindDir", "setWindDir", "windSpeed", "getWindSpeed", "setWindSpeed", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AtmosStatus.class */
public final class AtmosStatus {

    @Nullable
    private AtmosErrorEnum errCode;
    private float pressure;
    private float temp;
    private float humidity;
    private float windSpeed;
    private float windDir;
    private float rainfall;

    @Nullable
    public final AtmosErrorEnum getErrCode() {
        return this.errCode;
    }

    public final void setErrCode(@Nullable AtmosErrorEnum atmosErrorEnum) {
        this.errCode = atmosErrorEnum;
    }

    public final float getPressure() {
        return this.pressure;
    }

    public final void setPressure(float f) {
        this.pressure = f;
    }

    public final float getTemp() {
        return this.temp;
    }

    public final void setTemp(float f) {
        this.temp = f;
    }

    public final float getHumidity() {
        return this.humidity;
    }

    public final void setHumidity(float f) {
        this.humidity = f;
    }

    public final float getWindSpeed() {
        return this.windSpeed;
    }

    public final void setWindSpeed(float f) {
        this.windSpeed = f;
    }

    public final float getWindDir() {
        return this.windDir;
    }

    public final void setWindDir(float f) {
        this.windDir = f;
    }

    public final float getRainfall() {
        return this.rainfall;
    }

    public final void setRainfall(float f) {
        this.rainfall = f;
    }

    @NotNull
    public String toString() {
        return "AtmoStatus{errCode=" + this.errCode + ", pressure=" + this.pressure + ", temp=" + this.temp + ", humidity=" + this.humidity + ", wind_speed=" + this.windSpeed + ", wind_dir=" + this.windDir + ", rainfall=" + this.rainfall + "}";
    }
}
