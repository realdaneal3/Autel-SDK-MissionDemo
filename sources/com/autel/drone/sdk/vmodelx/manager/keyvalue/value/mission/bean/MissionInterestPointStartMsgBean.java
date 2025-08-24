package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionInterestPointEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JO\u0010%\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006,"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStartMsgBean;", "", "latitude", "", "longitude", "altitude", "missionType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;", "speed", "radius", "reqId", "(IIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;III)V", "getAltitude", "()I", "setAltitude", "(I)V", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getMissionType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;", "setMissionType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;)V", "getRadius", "setRadius", "getReqId", "setReqId", "getSpeed", "setSpeed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStartMsgBean.class */
public final class MissionInterestPointStartMsgBean {
    private int latitude;
    private int longitude;
    private int altitude;

    @NotNull
    private MissionInterestPointEnum missionType;
    private int speed;
    private int radius;
    private int reqId;

    public MissionInterestPointStartMsgBean(int i, int i2, int i3, @NotNull MissionInterestPointEnum missionInterestPointEnum, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "missionType");
        this.latitude = i;
        this.longitude = i2;
        this.altitude = i3;
        this.missionType = missionInterestPointEnum;
        this.speed = i4;
        this.radius = i5;
        this.reqId = i6;
    }

    public /* synthetic */ MissionInterestPointStartMsgBean(int i, int i2, int i3, MissionInterestPointEnum missionInterestPointEnum, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? MissionInterestPointEnum.UNKNOWN : missionInterestPointEnum, (i7 & 16) != 0 ? 0 : i4, (i7 & 32) != 0 ? 0 : i5, (i7 & 64) != 0 ? 0 : i6);
    }

    public static /* synthetic */ MissionInterestPointStartMsgBean copy$default(MissionInterestPointStartMsgBean missionInterestPointStartMsgBean, int i, int i2, int i3, MissionInterestPointEnum missionInterestPointEnum, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = missionInterestPointStartMsgBean.latitude;
        }
        if ((i7 & 2) != 0) {
            i2 = missionInterestPointStartMsgBean.longitude;
        }
        if ((i7 & 4) != 0) {
            i3 = missionInterestPointStartMsgBean.altitude;
        }
        if ((i7 & 8) != 0) {
            missionInterestPointEnum = missionInterestPointStartMsgBean.missionType;
        }
        if ((i7 & 16) != 0) {
            i4 = missionInterestPointStartMsgBean.speed;
        }
        if ((i7 & 32) != 0) {
            i5 = missionInterestPointStartMsgBean.radius;
        }
        if ((i7 & 64) != 0) {
            i6 = missionInterestPointStartMsgBean.reqId;
        }
        return missionInterestPointStartMsgBean.copy(i, i2, i3, missionInterestPointEnum, i4, i5, i6);
    }

    public MissionInterestPointStartMsgBean() {
        this(0, 0, 0, null, 0, 0, 0, 127, null);
    }

    public final int getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(int i) {
        this.latitude = i;
    }

    public final int getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(int i) {
        this.longitude = i;
    }

    public final int getAltitude() {
        return this.altitude;
    }

    public final void setAltitude(int i) {
        this.altitude = i;
    }

    @NotNull
    public final MissionInterestPointEnum getMissionType() {
        return this.missionType;
    }

    public final void setMissionType(@NotNull MissionInterestPointEnum missionInterestPointEnum) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "<set-?>");
        this.missionType = missionInterestPointEnum;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public final void setSpeed(int i) {
        this.speed = i;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final void setRadius(int i) {
        this.radius = i;
    }

    public final int getReqId() {
        return this.reqId;
    }

    public final void setReqId(int i) {
        this.reqId = i;
    }

    public final int component1() {
        return this.latitude;
    }

    public final int component2() {
        return this.longitude;
    }

    public final int component3() {
        return this.altitude;
    }

    @NotNull
    public final MissionInterestPointEnum component4() {
        return this.missionType;
    }

    public final int component5() {
        return this.speed;
    }

    public final int component6() {
        return this.radius;
    }

    public final int component7() {
        return this.reqId;
    }

    @NotNull
    public final MissionInterestPointStartMsgBean copy(int i, int i2, int i3, @NotNull MissionInterestPointEnum missionInterestPointEnum, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "missionType");
        return new MissionInterestPointStartMsgBean(i, i2, i3, missionInterestPointEnum, i4, i5, i6);
    }

    @NotNull
    public String toString() {
        return "MissionInterestPointStartMsgBean(latitude=" + this.latitude + ", longitude=" + this.longitude + ", altitude=" + this.altitude + ", missionType=" + this.missionType + ", speed=" + this.speed + ", radius=" + this.radius + ", reqId=" + this.reqId + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.reqId) + r0.a(this.radius, r0.a(this.speed, (this.missionType.hashCode() + r0.a(this.altitude, r0.a(this.longitude, Integer.hashCode(this.latitude) * 31, 31), 31)) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionInterestPointStartMsgBean)) {
            return false;
        }
        MissionInterestPointStartMsgBean missionInterestPointStartMsgBean = (MissionInterestPointStartMsgBean) obj;
        return this.latitude == missionInterestPointStartMsgBean.latitude && this.longitude == missionInterestPointStartMsgBean.longitude && this.altitude == missionInterestPointStartMsgBean.altitude && this.missionType == missionInterestPointStartMsgBean.missionType && this.speed == missionInterestPointStartMsgBean.speed && this.radius == missionInterestPointStartMsgBean.radius && this.reqId == missionInterestPointStartMsgBean.reqId;
    }
}
