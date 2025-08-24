package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n��\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020+H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001a\u0010\u0014\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000e¨\u0006,"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkStatusNotifyBean;", "", "()V", "altitude", "", "getAltitude", "()D", "setAltitude", "(D)V", "fixStatus", "", "getFixStatus", "()I", "setFixStatus", "(I)V", "latitude", "getLatitude", "setLatitude", "longitude", "getLongitude", "setLongitude", "rtcmIsValid", "", "getRtcmIsValid", "()Z", "setRtcmIsValid", "(Z)V", "rtcmSwitch", "getRtcmSwitch", "setRtcmSwitch", "rtkDebug", "getRtkDebug", "setRtkDebug", "getSetAltitude", "setSetAltitude", "getSetLatitude", "setSetLatitude", "getSetLongitude", "setSetLongitude", "workMode", "getWorkMode", "setWorkMode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkStatusNotifyBean.class */
public final class NestRtkStatusNotifyBean {
    private int fixStatus = 3;
    private double latitude;
    private double longitude;
    private double altitude;
    private double setLatitude;
    private double setLongitude;
    private double setAltitude;
    private int workMode;
    private boolean rtcmIsValid;
    private boolean rtcmSwitch;
    private boolean rtkDebug;

    public final int getFixStatus() {
        return this.fixStatus;
    }

    public final void setFixStatus(int i) {
        this.fixStatus = i;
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

    public final double getSetLatitude() {
        return this.setLatitude;
    }

    public final void setSetLatitude(double d) {
        this.setLatitude = d;
    }

    public final double getSetLongitude() {
        return this.setLongitude;
    }

    public final void setSetLongitude(double d) {
        this.setLongitude = d;
    }

    public final double getSetAltitude() {
        return this.setAltitude;
    }

    public final void setSetAltitude(double d) {
        this.setAltitude = d;
    }

    public final int getWorkMode() {
        return this.workMode;
    }

    public final void setWorkMode(int i) {
        this.workMode = i;
    }

    public final boolean getRtcmIsValid() {
        return this.rtcmIsValid;
    }

    public final void setRtcmIsValid(boolean z) {
        this.rtcmIsValid = z;
    }

    public final boolean getRtcmSwitch() {
        return this.rtcmSwitch;
    }

    public final void setRtcmSwitch(boolean z) {
        this.rtcmSwitch = z;
    }

    public final boolean getRtkDebug() {
        return this.rtkDebug;
    }

    public final void setRtkDebug(boolean z) {
        this.rtkDebug = z;
    }

    @NotNull
    public String toString() {
        int i = this.fixStatus;
        double d = this.latitude;
        double d2 = this.longitude;
        double d3 = this.altitude;
        double d4 = this.setLatitude;
        double d5 = this.setLongitude;
        double d6 = this.setAltitude;
        int i2 = this.workMode;
        boolean z = this.rtcmIsValid;
        boolean z2 = this.rtcmSwitch;
        boolean z3 = this.rtkDebug;
        return "NestRtkStatusNotifyBean(fixStatus=" + i + ", latitude=" + d + ", longitude=" + i + ", altitude=" + d2 + ", setLatitude=" + i + ", setLongitude=" + d3 + ", setAltitude=" + i + ", workMode=" + d4 + ", rtcmIsValid=" + i + ", rtcmSwitch=" + d5 + ", rtkDebug=" + i + ")";
    }
}
