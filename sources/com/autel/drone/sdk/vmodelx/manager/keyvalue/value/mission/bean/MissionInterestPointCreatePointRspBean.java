package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointRspBean;", "", "latitude", "", "longitude", "altitude", "", "(DDF)V", "getAltitude", "()F", "setAltitude", "(F)V", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointRspBean.class */
public final class MissionInterestPointCreatePointRspBean {
    private double latitude;
    private double longitude;
    private float altitude;

    public MissionInterestPointCreatePointRspBean(double d, double d2, float f) {
        this.latitude = d;
        this.longitude = d2;
        this.altitude = f;
    }

    public /* synthetic */ MissionInterestPointCreatePointRspBean(double d, double d2, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d, (i & 2) != 0 ? 0.0d : d2, (i & 4) != 0 ? 0.0f : f);
    }

    public static /* synthetic */ MissionInterestPointCreatePointRspBean copy$default(MissionInterestPointCreatePointRspBean missionInterestPointCreatePointRspBean, double d, double d2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            d = missionInterestPointCreatePointRspBean.latitude;
        }
        if ((i & 2) != 0) {
            d2 = missionInterestPointCreatePointRspBean.longitude;
        }
        if ((i & 4) != 0) {
            f = missionInterestPointCreatePointRspBean.altitude;
        }
        return missionInterestPointCreatePointRspBean.copy(d, d2, f);
    }

    public MissionInterestPointCreatePointRspBean() {
        this(0.0d, 0.0d, 0.0f, 7, null);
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

    public final float getAltitude() {
        return this.altitude;
    }

    public final void setAltitude(float f) {
        this.altitude = f;
    }

    public final double component1() {
        return this.latitude;
    }

    public final double component2() {
        return this.longitude;
    }

    public final float component3() {
        return this.altitude;
    }

    @NotNull
    public final MissionInterestPointCreatePointRspBean copy(double d, double d2, float f) {
        return new MissionInterestPointCreatePointRspBean(d, d2, f);
    }

    @NotNull
    public String toString() {
        double d = this.latitude;
        double d2 = this.longitude;
        float f = this.altitude;
        return "MissionInterestPointCreatePointRspBean(latitude=" + d + ", longitude=" + d + ", altitude=" + d2 + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.altitude) + t.a(this.longitude, Double.hashCode(this.latitude) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionInterestPointCreatePointRspBean)) {
            return false;
        }
        MissionInterestPointCreatePointRspBean missionInterestPointCreatePointRspBean = (MissionInterestPointCreatePointRspBean) obj;
        return Intrinsics.areEqual(Double.valueOf(this.latitude), Double.valueOf(missionInterestPointCreatePointRspBean.latitude)) && Intrinsics.areEqual(Double.valueOf(this.longitude), Double.valueOf(missionInterestPointCreatePointRspBean.longitude)) && Intrinsics.areEqual(Float.valueOf(this.altitude), Float.valueOf(missionInterestPointCreatePointRspBean.altitude));
    }
}
