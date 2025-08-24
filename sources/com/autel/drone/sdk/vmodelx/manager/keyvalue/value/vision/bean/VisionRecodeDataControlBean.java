package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0002\u0010\u0007\"\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRecodeDataControlBean;", "", "isOpen", "", "arbitraryValue", "(II)V", "getArbitraryValue", "()I", "setArbitraryValue", "(I)V", "setOpen", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRecodeDataControlBean.class */
public final class VisionRecodeDataControlBean {
    private int isOpen;
    private int arbitraryValue;

    public VisionRecodeDataControlBean(int i, int i2) {
        this.isOpen = i;
        this.arbitraryValue = i2;
    }

    public /* synthetic */ VisionRecodeDataControlBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ VisionRecodeDataControlBean copy$default(VisionRecodeDataControlBean visionRecodeDataControlBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = visionRecodeDataControlBean.isOpen;
        }
        if ((i3 & 2) != 0) {
            i2 = visionRecodeDataControlBean.arbitraryValue;
        }
        return visionRecodeDataControlBean.copy(i, i2);
    }

    public VisionRecodeDataControlBean() {
        this(0, 0, 3, null);
    }

    public final int isOpen() {
        return this.isOpen;
    }

    public final void setOpen(int i) {
        this.isOpen = i;
    }

    public final int getArbitraryValue() {
        return this.arbitraryValue;
    }

    public final void setArbitraryValue(int i) {
        this.arbitraryValue = i;
    }

    public final int component1() {
        return this.isOpen;
    }

    public final int component2() {
        return this.arbitraryValue;
    }

    @NotNull
    public final VisionRecodeDataControlBean copy(int i, int i2) {
        return new VisionRecodeDataControlBean(i, i2);
    }

    @NotNull
    public String toString() {
        return "VisionRecodeDataControlBean(isOpen=" + this.isOpen + ", arbitraryValue=" + this.arbitraryValue + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.arbitraryValue) + (Integer.hashCode(this.isOpen) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisionRecodeDataControlBean)) {
            return false;
        }
        VisionRecodeDataControlBean visionRecodeDataControlBean = (VisionRecodeDataControlBean) obj;
        return this.isOpen == visionRecodeDataControlBean.isOpen && this.arbitraryValue == visionRecodeDataControlBean.arbitraryValue;
    }
}
