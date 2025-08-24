package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FrameBean;", "", "rate", "", "isHdrEnable", "", "(IZ)V", "()Z", "setHdrEnable", "(Z)V", "getRate", "()I", "setRate", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FrameBean.class */
public final class FrameBean {
    private int rate;
    private boolean isHdrEnable;

    public FrameBean(int i, boolean z) {
        this.rate = i;
        this.isHdrEnable = z;
    }

    public /* synthetic */ FrameBean(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z);
    }

    public static /* synthetic */ FrameBean copy$default(FrameBean frameBean, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = frameBean.rate;
        }
        if ((i2 & 2) != 0) {
            z = frameBean.isHdrEnable;
        }
        return frameBean.copy(i, z);
    }

    public FrameBean() {
        this(0, false, 3, null);
    }

    public final int getRate() {
        return this.rate;
    }

    public final void setRate(int i) {
        this.rate = i;
    }

    public final boolean isHdrEnable() {
        return this.isHdrEnable;
    }

    public final void setHdrEnable(boolean z) {
        this.isHdrEnable = z;
    }

    public final int component1() {
        return this.rate;
    }

    public final boolean component2() {
        return this.isHdrEnable;
    }

    @NotNull
    public final FrameBean copy(int i, boolean z) {
        return new FrameBean(i, z);
    }

    @NotNull
    public String toString() {
        return "FrameBean(rate=" + this.rate + ", isHdrEnable=" + this.isHdrEnable + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.rate) * 31;
        boolean z = this.isHdrEnable;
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
        if (!(obj instanceof FrameBean)) {
            return false;
        }
        FrameBean frameBean = (FrameBean) obj;
        return this.rate == frameBean.rate && this.isHdrEnable == frameBean.isHdrEnable;
    }
}
