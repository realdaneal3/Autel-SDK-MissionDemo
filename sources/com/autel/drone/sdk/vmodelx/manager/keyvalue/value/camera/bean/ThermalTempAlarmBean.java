package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAlarmBean;", "", "enable", "", "hotThred", "", "coldThred", "(ZII)V", "getColdThred", "()I", "setColdThred", "(I)V", "getEnable", "()Z", "setEnable", "(Z)V", "getHotThred", "setHotThred", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAlarmBean.class */
public final class ThermalTempAlarmBean {
    private boolean enable;
    private int hotThred;
    private int coldThred;

    public ThermalTempAlarmBean(boolean z, int i, int i2) {
        this.enable = z;
        this.hotThred = i;
        this.coldThred = i2;
    }

    public /* synthetic */ ThermalTempAlarmBean(boolean z, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ ThermalTempAlarmBean copy$default(ThermalTempAlarmBean thermalTempAlarmBean, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = thermalTempAlarmBean.enable;
        }
        if ((i3 & 2) != 0) {
            i = thermalTempAlarmBean.hotThred;
        }
        if ((i3 & 4) != 0) {
            i2 = thermalTempAlarmBean.coldThred;
        }
        return thermalTempAlarmBean.copy(z, i, i2);
    }

    public ThermalTempAlarmBean() {
        this(false, 0, 0, 7, null);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final int getHotThred() {
        return this.hotThred;
    }

    public final void setHotThred(int i) {
        this.hotThred = i;
    }

    public final int getColdThred() {
        return this.coldThred;
    }

    public final void setColdThred(int i) {
        this.coldThred = i;
    }

    public final boolean component1() {
        return this.enable;
    }

    public final int component2() {
        return this.hotThred;
    }

    public final int component3() {
        return this.coldThred;
    }

    @NotNull
    public final ThermalTempAlarmBean copy(boolean z, int i, int i2) {
        return new ThermalTempAlarmBean(z, i, i2);
    }

    @NotNull
    public String toString() {
        return "ThermalTempAlarmBean(enable=" + this.enable + ", hotThred=" + this.hotThred + ", coldThred=" + this.coldThred + ")";
    }

    public int hashCode() {
        boolean z = this.enable;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return Integer.hashCode(this.coldThred) + r0.a(this.hotThred, (z2 ? 1 : 0) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermalTempAlarmBean)) {
            return false;
        }
        ThermalTempAlarmBean thermalTempAlarmBean = (ThermalTempAlarmBean) obj;
        return this.enable == thermalTempAlarmBean.enable && this.hotThred == thermalTempAlarmBean.hotThred && this.coldThred == thermalTempAlarmBean.coldThred;
    }
}
