package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003JY\u0010/\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00066"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean;", "", "missionId", "", "executeIndex", "missionType", "lat", "", "lon", "alt", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionQueryStatusEnum;", "executeStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "(IIIDDDLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionQueryStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getAlt", "()D", "setAlt", "(D)V", "getExecuteIndex", "()I", "setExecuteIndex", "(I)V", "getExecuteStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "setExecuteStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getLat", "setLat", "getLon", "setLon", "getMissionId", "setMissionId", "getMissionType", "setMissionType", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionQueryStatusEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionQueryStatusEnum;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean.class */
public final class MissionWaypointBreakRspBean {
    private int missionId;
    private int executeIndex;
    private int missionType;
    private double lat;
    private double lon;
    private double alt;

    @NotNull
    private MissionQueryStatusEnum status;

    @NotNull
    private MissionCurrentStateEnum executeStatus;

    public MissionWaypointBreakRspBean(int i, int i2, int i3, double d, double d2, double d3, @NotNull MissionQueryStatusEnum missionQueryStatusEnum, @NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionQueryStatusEnum, "status");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "executeStatus");
        this.missionId = i;
        this.executeIndex = i2;
        this.missionType = i3;
        this.lat = d;
        this.lon = d2;
        this.alt = d3;
        this.status = missionQueryStatusEnum;
        this.executeStatus = missionCurrentStateEnum;
    }

    public /* synthetic */ MissionWaypointBreakRspBean(int i, int i2, int i3, double d, double d2, double d3, MissionQueryStatusEnum missionQueryStatusEnum, MissionCurrentStateEnum missionCurrentStateEnum, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0.0d : d2, (i4 & 32) != 0 ? 0.0d : d3, (i4 & 64) != 0 ? MissionQueryStatusEnum.UNKNOWN : missionQueryStatusEnum, (i4 & 128) != 0 ? MissionCurrentStateEnum.UNKNOWN : missionCurrentStateEnum);
    }

    public static /* synthetic */ MissionWaypointBreakRspBean copy$default(MissionWaypointBreakRspBean missionWaypointBreakRspBean, int i, int i2, int i3, double d, double d2, double d3, MissionQueryStatusEnum missionQueryStatusEnum, MissionCurrentStateEnum missionCurrentStateEnum, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = missionWaypointBreakRspBean.missionId;
        }
        if ((i4 & 2) != 0) {
            i2 = missionWaypointBreakRspBean.executeIndex;
        }
        if ((i4 & 4) != 0) {
            i3 = missionWaypointBreakRspBean.missionType;
        }
        if ((i4 & 8) != 0) {
            d = missionWaypointBreakRspBean.lat;
        }
        if ((i4 & 16) != 0) {
            d2 = missionWaypointBreakRspBean.lon;
        }
        if ((i4 & 32) != 0) {
            d3 = missionWaypointBreakRspBean.alt;
        }
        if ((i4 & 64) != 0) {
            missionQueryStatusEnum = missionWaypointBreakRspBean.status;
        }
        if ((i4 & 128) != 0) {
            missionCurrentStateEnum = missionWaypointBreakRspBean.executeStatus;
        }
        return missionWaypointBreakRspBean.copy(i, i2, i3, d, d2, d3, missionQueryStatusEnum, missionCurrentStateEnum);
    }

    public MissionWaypointBreakRspBean() {
        this(0, 0, 0, 0.0d, 0.0d, 0.0d, null, null, 255, null);
    }

    public final int getMissionId() {
        return this.missionId;
    }

    public final void setMissionId(int i) {
        this.missionId = i;
    }

    public final int getExecuteIndex() {
        return this.executeIndex;
    }

    public final void setExecuteIndex(int i) {
        this.executeIndex = i;
    }

    public final int getMissionType() {
        return this.missionType;
    }

    public final void setMissionType(int i) {
        this.missionType = i;
    }

    public final double getLat() {
        return this.lat;
    }

    public final void setLat(double d) {
        this.lat = d;
    }

    public final double getLon() {
        return this.lon;
    }

    public final void setLon(double d) {
        this.lon = d;
    }

    public final double getAlt() {
        return this.alt;
    }

    public final void setAlt(double d) {
        this.alt = d;
    }

    @NotNull
    public final MissionQueryStatusEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MissionQueryStatusEnum missionQueryStatusEnum) {
        Intrinsics.checkNotNullParameter(missionQueryStatusEnum, "<set-?>");
        this.status = missionQueryStatusEnum;
    }

    @NotNull
    public final MissionCurrentStateEnum getExecuteStatus() {
        return this.executeStatus;
    }

    public final void setExecuteStatus(@NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "<set-?>");
        this.executeStatus = missionCurrentStateEnum;
    }

    public final int component1() {
        return this.missionId;
    }

    public final int component2() {
        return this.executeIndex;
    }

    public final int component3() {
        return this.missionType;
    }

    public final double component4() {
        return this.lat;
    }

    public final double component5() {
        return this.lon;
    }

    public final double component6() {
        return this.alt;
    }

    @NotNull
    public final MissionQueryStatusEnum component7() {
        return this.status;
    }

    @NotNull
    public final MissionCurrentStateEnum component8() {
        return this.executeStatus;
    }

    @NotNull
    public final MissionWaypointBreakRspBean copy(int i, int i2, int i3, double d, double d2, double d3, @NotNull MissionQueryStatusEnum missionQueryStatusEnum, @NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionQueryStatusEnum, "status");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "executeStatus");
        return new MissionWaypointBreakRspBean(i, i2, i3, d, d2, d3, missionQueryStatusEnum, missionCurrentStateEnum);
    }

    @NotNull
    public String toString() {
        int i = this.missionId;
        int i2 = this.executeIndex;
        int i3 = this.missionType;
        double d = this.lat;
        double d2 = this.lon;
        double d3 = this.alt;
        MissionQueryStatusEnum missionQueryStatusEnum = this.status;
        MissionCurrentStateEnum missionCurrentStateEnum = this.executeStatus;
        return "MissionWaypointBreakRspBean(missionId=" + i + ", executeIndex=" + i2 + ", missionType=" + i3 + ", lat=" + d + ", lon=" + i + ", alt=" + d2 + ", status=" + i + ", executeStatus=" + d3 + ")";
    }

    public int hashCode() {
        return this.executeStatus.hashCode() + ((this.status.hashCode() + t.a(this.alt, t.a(this.lon, t.a(this.lat, r0.a(this.missionType, r0.a(this.executeIndex, Integer.hashCode(this.missionId) * 31, 31), 31), 31), 31), 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionWaypointBreakRspBean)) {
            return false;
        }
        MissionWaypointBreakRspBean missionWaypointBreakRspBean = (MissionWaypointBreakRspBean) obj;
        return this.missionId == missionWaypointBreakRspBean.missionId && this.executeIndex == missionWaypointBreakRspBean.executeIndex && this.missionType == missionWaypointBreakRspBean.missionType && Intrinsics.areEqual(Double.valueOf(this.lat), Double.valueOf(missionWaypointBreakRspBean.lat)) && Intrinsics.areEqual(Double.valueOf(this.lon), Double.valueOf(missionWaypointBreakRspBean.lon)) && Intrinsics.areEqual(Double.valueOf(this.alt), Double.valueOf(missionWaypointBreakRspBean.alt)) && this.status == missionWaypointBreakRspBean.status && this.executeStatus == missionWaypointBreakRspBean.executeStatus;
    }
}
