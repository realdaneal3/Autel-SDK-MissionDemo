package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkCommandBean;", "", "rtkSwitch", "", "(Z)V", "getRtkSwitch", "()Z", "setRtkSwitch", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkCommandBean.class */
public final class RtkCommandBean {
    private boolean rtkSwitch;

    public RtkCommandBean(boolean z) {
        this.rtkSwitch = z;
    }

    public /* synthetic */ RtkCommandBean(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public static /* synthetic */ RtkCommandBean copy$default(RtkCommandBean rtkCommandBean, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rtkCommandBean.rtkSwitch;
        }
        return rtkCommandBean.copy(z);
    }

    public RtkCommandBean() {
        this(false, 1, null);
    }

    public final boolean getRtkSwitch() {
        return this.rtkSwitch;
    }

    public final void setRtkSwitch(boolean z) {
        this.rtkSwitch = z;
    }

    public final boolean component1() {
        return this.rtkSwitch;
    }

    @NotNull
    public final RtkCommandBean copy(boolean z) {
        return new RtkCommandBean(z);
    }

    @NotNull
    public String toString() {
        return "RtkCommandBean(rtkSwitch=" + this.rtkSwitch + ")";
    }

    public int hashCode() {
        boolean z = this.rtkSwitch;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return z2 ? 1 : 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RtkCommandBean) && this.rtkSwitch == ((RtkCommandBean) obj).rtkSwitch;
    }
}
