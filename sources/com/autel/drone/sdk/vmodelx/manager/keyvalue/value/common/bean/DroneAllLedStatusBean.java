package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J%\u0010\u0012\u001a\u00020��2\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneAllLedStatusBean;", "", "ledsStatus", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneLedStatusBean;", "nightLedStatus", "", "(Ljava/util/List;Z)V", "getLedsStatus", "()Ljava/util/List;", "setLedsStatus", "(Ljava/util/List;)V", "getNightLedStatus", "()Z", "setNightLedStatus", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneAllLedStatusBean.class */
public final class DroneAllLedStatusBean {

    @Nullable
    private List<DroneLedStatusBean> ledsStatus;
    private boolean nightLedStatus;

    public DroneAllLedStatusBean(@Nullable List<DroneLedStatusBean> list, boolean z) {
        this.ledsStatus = list;
        this.nightLedStatus = z;
    }

    public /* synthetic */ DroneAllLedStatusBean(List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? false : z);
    }

    public static /* synthetic */ DroneAllLedStatusBean copy$default(DroneAllLedStatusBean droneAllLedStatusBean, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = droneAllLedStatusBean.ledsStatus;
        }
        if ((i & 2) != 0) {
            z = droneAllLedStatusBean.nightLedStatus;
        }
        return droneAllLedStatusBean.copy(list, z);
    }

    public DroneAllLedStatusBean() {
        this(null, false, 3, null);
    }

    @Nullable
    public final List<DroneLedStatusBean> getLedsStatus() {
        return this.ledsStatus;
    }

    public final void setLedsStatus(@Nullable List<DroneLedStatusBean> list) {
        this.ledsStatus = list;
    }

    public final boolean getNightLedStatus() {
        return this.nightLedStatus;
    }

    public final void setNightLedStatus(boolean z) {
        this.nightLedStatus = z;
    }

    @Nullable
    public final List<DroneLedStatusBean> component1() {
        return this.ledsStatus;
    }

    public final boolean component2() {
        return this.nightLedStatus;
    }

    @NotNull
    public final DroneAllLedStatusBean copy(@Nullable List<DroneLedStatusBean> list, boolean z) {
        return new DroneAllLedStatusBean(list, z);
    }

    @NotNull
    public String toString() {
        return "DroneAllLedStatusBean(ledsStatus=" + this.ledsStatus + ", nightLedStatus=" + this.nightLedStatus + ")";
    }

    public int hashCode() {
        List<DroneLedStatusBean> list = this.ledsStatus;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        boolean z = this.nightLedStatus;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        return iHashCode + i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneAllLedStatusBean)) {
            return false;
        }
        DroneAllLedStatusBean droneAllLedStatusBean = (DroneAllLedStatusBean) obj;
        return Intrinsics.areEqual(this.ledsStatus, droneAllLedStatusBean.ledsStatus) && this.nightLedStatus == droneAllLedStatusBean.nightLedStatus;
    }
}
