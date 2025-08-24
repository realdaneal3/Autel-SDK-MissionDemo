package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u0014"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/TempStatus;", "", "()V", "errCode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/TempErrorEnum;", "humididy", "", "surface_temp", "temp", "getErrCode", "getHumididy", "getSurface_temp", "getTemp", "setErrCode", "", "setHumididy", "setSurfaceTemp", "setTemp", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/TempStatus.class */
public final class TempStatus {

    @Nullable
    private TempErrorEnum errCode;
    private int temp;
    private int humididy;
    private int surface_temp;

    @Nullable
    public final TempErrorEnum getErrCode() {
        return this.errCode;
    }

    public final void setErrCode(@Nullable TempErrorEnum tempErrorEnum) {
        this.errCode = tempErrorEnum;
    }

    public final int getTemp() {
        return this.temp;
    }

    public final void setTemp(int i) {
        this.temp = i;
    }

    public final int getHumididy() {
        return this.humididy;
    }

    public final void setHumididy(int i) {
        this.humididy = i;
    }

    public final int getSurface_temp() {
        return this.surface_temp;
    }

    public final void setSurfaceTemp(int i) {
        this.surface_temp = i;
    }

    @NotNull
    public String toString() {
        return "TempStatus{errCode=" + this.errCode + ", temp=" + this.temp + ", humididy=" + this.humididy + ", surface_temp=" + this.surface_temp + "}";
    }
}
