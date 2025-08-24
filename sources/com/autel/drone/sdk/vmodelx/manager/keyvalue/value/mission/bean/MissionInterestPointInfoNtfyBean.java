package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.t;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionResultEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J;\u0010 \u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointInfoNtfyBean;", "", "req_id", "", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionResultEnum;", "latitude", "", "longitude", "altitude", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionResultEnum;DDD)V", "getAltitude", "()D", "setAltitude", "(D)V", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getReq_id", "()I", "setReq_id", "(I)V", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionResultEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionResultEnum;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointInfoNtfyBean.class */
public final class MissionInterestPointInfoNtfyBean {
    private int req_id;

    @NotNull
    private MissionResultEnum status;
    private double latitude;
    private double longitude;
    private double altitude;

    public MissionInterestPointInfoNtfyBean(int i, @NotNull MissionResultEnum missionResultEnum, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(missionResultEnum, "status");
        this.req_id = i;
        this.status = missionResultEnum;
        this.latitude = d;
        this.longitude = d2;
        this.altitude = d3;
    }

    public /* synthetic */ MissionInterestPointInfoNtfyBean(int i, MissionResultEnum missionResultEnum, double d, double d2, double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? MissionResultEnum.FAILED : missionResultEnum, (i2 & 4) != 0 ? 0.0d : d, (i2 & 8) != 0 ? 0.0d : d2, (i2 & 16) != 0 ? 0.0d : d3);
    }

    public static /* synthetic */ MissionInterestPointInfoNtfyBean copy$default(MissionInterestPointInfoNtfyBean missionInterestPointInfoNtfyBean, int i, MissionResultEnum missionResultEnum, double d, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = missionInterestPointInfoNtfyBean.req_id;
        }
        if ((i2 & 2) != 0) {
            missionResultEnum = missionInterestPointInfoNtfyBean.status;
        }
        if ((i2 & 4) != 0) {
            d = missionInterestPointInfoNtfyBean.latitude;
        }
        if ((i2 & 8) != 0) {
            d2 = missionInterestPointInfoNtfyBean.longitude;
        }
        if ((i2 & 16) != 0) {
            d3 = missionInterestPointInfoNtfyBean.altitude;
        }
        return missionInterestPointInfoNtfyBean.copy(i, missionResultEnum, d, d2, d3);
    }

    public MissionInterestPointInfoNtfyBean() {
        this(0, null, 0.0d, 0.0d, 0.0d, 31, null);
    }

    public final int getReq_id() {
        return this.req_id;
    }

    public final void setReq_id(int i) {
        this.req_id = i;
    }

    @NotNull
    public final MissionResultEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MissionResultEnum missionResultEnum) {
        Intrinsics.checkNotNullParameter(missionResultEnum, "<set-?>");
        this.status = missionResultEnum;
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

    public final int component1() {
        return this.req_id;
    }

    @NotNull
    public final MissionResultEnum component2() {
        return this.status;
    }

    public final double component3() {
        return this.latitude;
    }

    public final double component4() {
        return this.longitude;
    }

    public final double component5() {
        return this.altitude;
    }

    @NotNull
    public final MissionInterestPointInfoNtfyBean copy(int i, @NotNull MissionResultEnum missionResultEnum, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(missionResultEnum, "status");
        return new MissionInterestPointInfoNtfyBean(i, missionResultEnum, d, d2, d3);
    }

    @NotNull
    public String toString() {
        int i = this.req_id;
        MissionResultEnum missionResultEnum = this.status;
        double d = this.latitude;
        double d2 = this.longitude;
        double d3 = this.altitude;
        return "MissionInterestPointInfoNtfyBean(req_id=" + i + ", status=" + missionResultEnum + ", latitude=" + d + ", longitude=" + i + ", altitude=" + d2 + ")";
    }

    public int hashCode() {
        return Double.hashCode(this.altitude) + t.a(this.longitude, t.a(this.latitude, (this.status.hashCode() + (Integer.hashCode(this.req_id) * 31)) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionInterestPointInfoNtfyBean)) {
            return false;
        }
        MissionInterestPointInfoNtfyBean missionInterestPointInfoNtfyBean = (MissionInterestPointInfoNtfyBean) obj;
        return this.req_id == missionInterestPointInfoNtfyBean.req_id && this.status == missionInterestPointInfoNtfyBean.status && Intrinsics.areEqual(Double.valueOf(this.latitude), Double.valueOf(missionInterestPointInfoNtfyBean.latitude)) && Intrinsics.areEqual(Double.valueOf(this.longitude), Double.valueOf(missionInterestPointInfoNtfyBean.longitude)) && Intrinsics.areEqual(Double.valueOf(this.altitude), Double.valueOf(missionInterestPointInfoNtfyBean.altitude));
    }
}
