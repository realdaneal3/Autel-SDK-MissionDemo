package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTransmitBeatBean;", "", "temprature", "", "flightmode", "timestamp", "nettyConnectStatus", "appConnectStatus", "(IIIII)V", "getAppConnectStatus", "()I", "setAppConnectStatus", "(I)V", "getFlightmode", "setFlightmode", "getNettyConnectStatus", "setNettyConnectStatus", "getTemprature", "setTemprature", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTransmitBeatBean.class */
public final class NestTransmitBeatBean {
    private int temprature;
    private int flightmode;
    private int timestamp;
    private int nettyConnectStatus;
    private int appConnectStatus;

    public NestTransmitBeatBean(int i, int i2, int i3, int i4, int i5) {
        this.temprature = i;
        this.flightmode = i2;
        this.timestamp = i3;
        this.nettyConnectStatus = i4;
        this.appConnectStatus = i5;
    }

    public /* synthetic */ NestTransmitBeatBean(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5);
    }

    public static /* synthetic */ NestTransmitBeatBean copy$default(NestTransmitBeatBean nestTransmitBeatBean, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = nestTransmitBeatBean.temprature;
        }
        if ((i6 & 2) != 0) {
            i2 = nestTransmitBeatBean.flightmode;
        }
        if ((i6 & 4) != 0) {
            i3 = nestTransmitBeatBean.timestamp;
        }
        if ((i6 & 8) != 0) {
            i4 = nestTransmitBeatBean.nettyConnectStatus;
        }
        if ((i6 & 16) != 0) {
            i5 = nestTransmitBeatBean.appConnectStatus;
        }
        return nestTransmitBeatBean.copy(i, i2, i3, i4, i5);
    }

    public NestTransmitBeatBean() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public final int getTemprature() {
        return this.temprature;
    }

    public final void setTemprature(int i) {
        this.temprature = i;
    }

    public final int getFlightmode() {
        return this.flightmode;
    }

    public final void setFlightmode(int i) {
        this.flightmode = i;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    public final int getNettyConnectStatus() {
        return this.nettyConnectStatus;
    }

    public final void setNettyConnectStatus(int i) {
        this.nettyConnectStatus = i;
    }

    public final int getAppConnectStatus() {
        return this.appConnectStatus;
    }

    public final void setAppConnectStatus(int i) {
        this.appConnectStatus = i;
    }

    public final int component1() {
        return this.temprature;
    }

    public final int component2() {
        return this.flightmode;
    }

    public final int component3() {
        return this.timestamp;
    }

    public final int component4() {
        return this.nettyConnectStatus;
    }

    public final int component5() {
        return this.appConnectStatus;
    }

    @NotNull
    public final NestTransmitBeatBean copy(int i, int i2, int i3, int i4, int i5) {
        return new NestTransmitBeatBean(i, i2, i3, i4, i5);
    }

    @NotNull
    public String toString() {
        return "NestTransmitBeatBean(temprature=" + this.temprature + ", flightmode=" + this.flightmode + ", timestamp=" + this.timestamp + ", nettyConnectStatus=" + this.nettyConnectStatus + ", appConnectStatus=" + this.appConnectStatus + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.appConnectStatus) + r0.a(this.nettyConnectStatus, r0.a(this.timestamp, r0.a(this.flightmode, Integer.hashCode(this.temprature) * 31, 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestTransmitBeatBean)) {
            return false;
        }
        NestTransmitBeatBean nestTransmitBeatBean = (NestTransmitBeatBean) obj;
        return this.temprature == nestTransmitBeatBean.temprature && this.flightmode == nestTransmitBeatBean.flightmode && this.timestamp == nestTransmitBeatBean.timestamp && this.nettyConnectStatus == nestTransmitBeatBean.nettyConnectStatus && this.appConnectStatus == nestTransmitBeatBean.appConnectStatus;
    }
}
