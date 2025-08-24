package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean;", "", "enable", "", "interval", "", "(ZI)V", "getEnable", "()Z", "setEnable", "(Z)V", "getInterval", "()I", "setInterval", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraRecordPivInfoBean.class */
public final class CameraRecordPivInfoBean {
    private boolean enable;
    private int interval;

    public CameraRecordPivInfoBean(boolean z, int i) {
        this.enable = z;
        this.interval = i;
    }

    public /* synthetic */ CameraRecordPivInfoBean(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ CameraRecordPivInfoBean copy$default(CameraRecordPivInfoBean cameraRecordPivInfoBean, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = cameraRecordPivInfoBean.enable;
        }
        if ((i2 & 2) != 0) {
            i = cameraRecordPivInfoBean.interval;
        }
        return cameraRecordPivInfoBean.copy(z, i);
    }

    public CameraRecordPivInfoBean() {
        this(false, 0, 3, null);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final boolean component1() {
        return this.enable;
    }

    public final int component2() {
        return this.interval;
    }

    @NotNull
    public final CameraRecordPivInfoBean copy(boolean z, int i) {
        return new CameraRecordPivInfoBean(z, i);
    }

    @NotNull
    public String toString() {
        return "CameraRecordPivInfoBean(enable=" + this.enable + ", interval=" + this.interval + ")";
    }

    public int hashCode() {
        boolean z = this.enable;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return Integer.hashCode(this.interval) + ((z2 ? 1 : 0) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraRecordPivInfoBean)) {
            return false;
        }
        CameraRecordPivInfoBean cameraRecordPivInfoBean = (CameraRecordPivInfoBean) obj;
        return this.enable == cameraRecordPivInfoBean.enable && this.interval == cameraRecordPivInfoBean.interval;
    }
}
