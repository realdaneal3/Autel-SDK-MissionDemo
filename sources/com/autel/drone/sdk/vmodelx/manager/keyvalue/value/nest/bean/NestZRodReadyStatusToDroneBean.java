package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestZRodReadyStatusToDroneBean;", "", "wait_time", "", "(I)V", "getWait_time", "()I", "setWait_time", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestZRodReadyStatusToDroneBean.class */
public final class NestZRodReadyStatusToDroneBean {
    private int wait_time;

    public NestZRodReadyStatusToDroneBean(int i) {
        this.wait_time = i;
    }

    public /* synthetic */ NestZRodReadyStatusToDroneBean(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public static /* synthetic */ NestZRodReadyStatusToDroneBean copy$default(NestZRodReadyStatusToDroneBean nestZRodReadyStatusToDroneBean, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nestZRodReadyStatusToDroneBean.wait_time;
        }
        return nestZRodReadyStatusToDroneBean.copy(i);
    }

    public NestZRodReadyStatusToDroneBean() {
        this(0, 1, null);
    }

    public final int getWait_time() {
        return this.wait_time;
    }

    public final void setWait_time(int i) {
        this.wait_time = i;
    }

    public final int component1() {
        return this.wait_time;
    }

    @NotNull
    public final NestZRodReadyStatusToDroneBean copy(int i) {
        return new NestZRodReadyStatusToDroneBean(i);
    }

    @NotNull
    public String toString() {
        return "NestZRodReadyStatusToDroneBean(wait_time=" + this.wait_time + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.wait_time);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NestZRodReadyStatusToDroneBean) && this.wait_time == ((NestZRodReadyStatusToDroneBean) obj).wait_time;
    }
}
