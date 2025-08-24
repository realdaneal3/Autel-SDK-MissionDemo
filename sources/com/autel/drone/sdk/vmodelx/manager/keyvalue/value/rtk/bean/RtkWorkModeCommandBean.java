package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import com.autel.base.proguard.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkWorkModeCommandBean;", "", "workMode", "", "latitude", "", "longitude", "altitude", "(IDDD)V", "getAltitude", "()D", "setAltitude", "(D)V", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getWorkMode", "()I", "setWorkMode", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkWorkModeCommandBean.class */
public final class RtkWorkModeCommandBean {
    private int workMode;
    private double latitude;
    private double longitude;
    private double altitude;

    public RtkWorkModeCommandBean(int i, double d, double d2, double d3) {
        this.workMode = i;
        this.latitude = d;
        this.longitude = d2;
        this.altitude = d3;
    }

    public /* synthetic */ RtkWorkModeCommandBean(int i, double d, double d2, double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? 0.0d : d, (i2 & 4) != 0 ? 0.0d : d2, (i2 & 8) != 0 ? 0.0d : d3);
    }

    public static /* synthetic */ RtkWorkModeCommandBean copy$default(RtkWorkModeCommandBean rtkWorkModeCommandBean, int i, double d, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rtkWorkModeCommandBean.workMode;
        }
        if ((i2 & 2) != 0) {
            d = rtkWorkModeCommandBean.latitude;
        }
        if ((i2 & 4) != 0) {
            d2 = rtkWorkModeCommandBean.longitude;
        }
        if ((i2 & 8) != 0) {
            d3 = rtkWorkModeCommandBean.altitude;
        }
        return rtkWorkModeCommandBean.copy(i, d, d2, d3);
    }

    public RtkWorkModeCommandBean() {
        this(0, 0.0d, 0.0d, 0.0d, 15, null);
    }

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
        return "RtkWorkModeCommandBean(workMode=" + i + ", latitude=" + d + ", longitude=" + i + ", altitude=" + d2 + ")";
    }

    public final int component1() {
        return this.workMode;
    }

    public final double component2() {
        return this.latitude;
    }

    public final double component3() {
        return this.longitude;
    }

    public final double component4() {
        return this.altitude;
    }

    @NotNull
    public final RtkWorkModeCommandBean copy(int i, double d, double d2, double d3) {
        return new RtkWorkModeCommandBean(i, d, d2, d3);
    }

    public int hashCode() {
        return Double.hashCode(this.altitude) + t.a(this.longitude, t.a(this.latitude, Integer.hashCode(this.workMode) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtkWorkModeCommandBean)) {
            return false;
        }
        RtkWorkModeCommandBean rtkWorkModeCommandBean = (RtkWorkModeCommandBean) obj;
        return this.workMode == rtkWorkModeCommandBean.workMode && Intrinsics.areEqual(Double.valueOf(this.latitude), Double.valueOf(rtkWorkModeCommandBean.latitude)) && Intrinsics.areEqual(Double.valueOf(this.longitude), Double.valueOf(rtkWorkModeCommandBean.longitude)) && Intrinsics.areEqual(Double.valueOf(this.altitude), Double.valueOf(rtkWorkModeCommandBean.altitude));
    }
}
