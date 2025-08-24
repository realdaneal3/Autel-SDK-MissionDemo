package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointGUIDBean;", "", "guid", "", "(I)V", "getGuid", "()I", "setGuid", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointGUIDBean.class */
public final class MissionWaypointGUIDBean {
    private int guid;

    public MissionWaypointGUIDBean(int i) {
        this.guid = i;
    }

    public /* synthetic */ MissionWaypointGUIDBean(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public static /* synthetic */ MissionWaypointGUIDBean copy$default(MissionWaypointGUIDBean missionWaypointGUIDBean, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = missionWaypointGUIDBean.guid;
        }
        return missionWaypointGUIDBean.copy(i);
    }

    public MissionWaypointGUIDBean() {
        this(0, 1, null);
    }

    public final int getGuid() {
        return this.guid;
    }

    public final void setGuid(int i) {
        this.guid = i;
    }

    public final int component1() {
        return this.guid;
    }

    @NotNull
    public final MissionWaypointGUIDBean copy(int i) {
        return new MissionWaypointGUIDBean(i);
    }

    @NotNull
    public String toString() {
        return "MissionWaypointGUIDBean(guid=" + this.guid + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.guid);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MissionWaypointGUIDBean) && this.guid == ((MissionWaypointGUIDBean) obj).guid;
    }
}
