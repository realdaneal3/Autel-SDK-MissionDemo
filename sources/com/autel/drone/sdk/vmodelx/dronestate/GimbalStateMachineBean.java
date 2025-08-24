package com.autel.drone.sdk.vmodelx.dronestate;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean.DroneGimbalStateBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/dronestate/GimbalStateMachineBean;", "", "gimbalId", "", "droneGimbalStateBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;)V", "getDroneGimbalStateBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;", "setDroneGimbalStateBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;)V", "getGimbalId", "()I", "setGimbalId", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/dronestate/GimbalStateMachineBean.class */
public final class GimbalStateMachineBean {
    private int gimbalId;

    @Nullable
    private DroneGimbalStateBean droneGimbalStateBean;

    public GimbalStateMachineBean(int i, @Nullable DroneGimbalStateBean droneGimbalStateBean) {
        this.gimbalId = i;
        this.droneGimbalStateBean = droneGimbalStateBean;
    }

    public /* synthetic */ GimbalStateMachineBean(int i, DroneGimbalStateBean droneGimbalStateBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : droneGimbalStateBean);
    }

    public static /* synthetic */ GimbalStateMachineBean copy$default(GimbalStateMachineBean gimbalStateMachineBean, int i, DroneGimbalStateBean droneGimbalStateBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = gimbalStateMachineBean.gimbalId;
        }
        if ((i2 & 2) != 0) {
            droneGimbalStateBean = gimbalStateMachineBean.droneGimbalStateBean;
        }
        return gimbalStateMachineBean.copy(i, droneGimbalStateBean);
    }

    public GimbalStateMachineBean() {
        this(0, null, 3, null);
    }

    public final int getGimbalId() {
        return this.gimbalId;
    }

    public final void setGimbalId(int i) {
        this.gimbalId = i;
    }

    @Nullable
    public final DroneGimbalStateBean getDroneGimbalStateBean() {
        return this.droneGimbalStateBean;
    }

    public final void setDroneGimbalStateBean(@Nullable DroneGimbalStateBean droneGimbalStateBean) {
        this.droneGimbalStateBean = droneGimbalStateBean;
    }

    public final int component1() {
        return this.gimbalId;
    }

    @Nullable
    public final DroneGimbalStateBean component2() {
        return this.droneGimbalStateBean;
    }

    @NotNull
    public final GimbalStateMachineBean copy(int i, @Nullable DroneGimbalStateBean droneGimbalStateBean) {
        return new GimbalStateMachineBean(i, droneGimbalStateBean);
    }

    @NotNull
    public String toString() {
        return "GimbalStateMachineBean(gimbalId=" + this.gimbalId + ", droneGimbalStateBean=" + this.droneGimbalStateBean + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.gimbalId) * 31;
        DroneGimbalStateBean droneGimbalStateBean = this.droneGimbalStateBean;
        return iHashCode + (droneGimbalStateBean == null ? 0 : droneGimbalStateBean.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GimbalStateMachineBean)) {
            return false;
        }
        GimbalStateMachineBean gimbalStateMachineBean = (GimbalStateMachineBean) obj;
        return this.gimbalId == gimbalStateMachineBean.gimbalId && Intrinsics.areEqual(this.droneGimbalStateBean, gimbalStateMachineBean.droneGimbalStateBean);
    }
}
