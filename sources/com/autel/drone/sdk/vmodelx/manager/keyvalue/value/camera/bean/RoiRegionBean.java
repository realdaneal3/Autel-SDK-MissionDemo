package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003JO\u0010(\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006."}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RoiRegionBean;", "", "enable", "", "priority", "", "strength", "rectX", "", "rectY", "rectWidth", "rectHeight", "(ZIIDDDD)V", "getEnable", "()Z", "setEnable", "(Z)V", "getPriority", "()I", "setPriority", "(I)V", "getRectHeight", "()D", "setRectHeight", "(D)V", "getRectWidth", "setRectWidth", "getRectX", "setRectX", "getRectY", "setRectY", "getStrength", "setStrength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RoiRegionBean.class */
public final class RoiRegionBean {
    private boolean enable;
    private int priority;
    private int strength;
    private double rectX;
    private double rectY;
    private double rectWidth;
    private double rectHeight;

    public RoiRegionBean(boolean z, int i, int i2, double d, double d2, double d3, double d4) {
        this.enable = z;
        this.priority = i;
        this.strength = i2;
        this.rectX = d;
        this.rectY = d2;
        this.rectWidth = d3;
        this.rectHeight = d4;
    }

    public /* synthetic */ RoiRegionBean(boolean z, int i, int i2, double d, double d2, double d3, double d4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 0.0d : d, (i3 & 16) != 0 ? 0.0d : d2, (i3 & 32) != 0 ? 0.0d : d3, (i3 & 64) != 0 ? 0.0d : d4);
    }

    public static /* synthetic */ RoiRegionBean copy$default(RoiRegionBean roiRegionBean, boolean z, int i, int i2, double d, double d2, double d3, double d4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = roiRegionBean.enable;
        }
        if ((i3 & 2) != 0) {
            i = roiRegionBean.priority;
        }
        if ((i3 & 4) != 0) {
            i2 = roiRegionBean.strength;
        }
        if ((i3 & 8) != 0) {
            d = roiRegionBean.rectX;
        }
        if ((i3 & 16) != 0) {
            d2 = roiRegionBean.rectY;
        }
        if ((i3 & 32) != 0) {
            d3 = roiRegionBean.rectWidth;
        }
        if ((i3 & 64) != 0) {
            d4 = roiRegionBean.rectHeight;
        }
        return roiRegionBean.copy(z, i, i2, d, d2, d3, d4);
    }

    public RoiRegionBean() {
        this(false, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 127, null);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final int getStrength() {
        return this.strength;
    }

    public final void setStrength(int i) {
        this.strength = i;
    }

    public final double getRectX() {
        return this.rectX;
    }

    public final void setRectX(double d) {
        this.rectX = d;
    }

    public final double getRectY() {
        return this.rectY;
    }

    public final void setRectY(double d) {
        this.rectY = d;
    }

    public final double getRectWidth() {
        return this.rectWidth;
    }

    public final void setRectWidth(double d) {
        this.rectWidth = d;
    }

    public final double getRectHeight() {
        return this.rectHeight;
    }

    public final void setRectHeight(double d) {
        this.rectHeight = d;
    }

    public final boolean component1() {
        return this.enable;
    }

    public final int component2() {
        return this.priority;
    }

    public final int component3() {
        return this.strength;
    }

    public final double component4() {
        return this.rectX;
    }

    public final double component5() {
        return this.rectY;
    }

    public final double component6() {
        return this.rectWidth;
    }

    public final double component7() {
        return this.rectHeight;
    }

    @NotNull
    public final RoiRegionBean copy(boolean z, int i, int i2, double d, double d2, double d3, double d4) {
        return new RoiRegionBean(z, i, i2, d, d2, d3, d4);
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        int i = this.priority;
        int i2 = this.strength;
        double d = this.rectX;
        double d2 = this.rectY;
        double d3 = this.rectWidth;
        double d4 = this.rectHeight;
        return "RoiRegionBean(enable=" + z + ", priority=" + i + ", strength=" + i2 + ", rectX=" + d + ", rectY=" + z + ", rectWidth=" + d2 + ", rectHeight=" + z + ")";
    }

    public int hashCode() {
        boolean z = this.enable;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return Double.hashCode(this.rectHeight) + t.a(this.rectWidth, t.a(this.rectY, t.a(this.rectX, r0.a(this.strength, r0.a(this.priority, (z2 ? 1 : 0) * 31, 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoiRegionBean)) {
            return false;
        }
        RoiRegionBean roiRegionBean = (RoiRegionBean) obj;
        return this.enable == roiRegionBean.enable && this.priority == roiRegionBean.priority && this.strength == roiRegionBean.strength && Intrinsics.areEqual(Double.valueOf(this.rectX), Double.valueOf(roiRegionBean.rectX)) && Intrinsics.areEqual(Double.valueOf(this.rectY), Double.valueOf(roiRegionBean.rectY)) && Intrinsics.areEqual(Double.valueOf(this.rectWidth), Double.valueOf(roiRegionBean.rectWidth)) && Intrinsics.areEqual(Double.valueOf(this.rectHeight), Double.valueOf(roiRegionBean.rectHeight));
    }
}
