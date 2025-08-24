package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.base.proguard.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DigitalZoomScaleBean;", "", "min", "", "max", "step", "(FFF)V", "getMax", "()F", "setMax", "(F)V", "getMin", "setMin", "getStep", "setStep", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/DigitalZoomScaleBean.class */
public final class DigitalZoomScaleBean {
    private float min;
    private float max;
    private float step;

    public DigitalZoomScaleBean(float f, float f2, float f3) {
        this.min = f;
        this.max = f2;
        this.step = f3;
    }

    public /* synthetic */ DigitalZoomScaleBean(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3);
    }

    public static /* synthetic */ DigitalZoomScaleBean copy$default(DigitalZoomScaleBean digitalZoomScaleBean, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = digitalZoomScaleBean.min;
        }
        if ((i & 2) != 0) {
            f2 = digitalZoomScaleBean.max;
        }
        if ((i & 4) != 0) {
            f3 = digitalZoomScaleBean.step;
        }
        return digitalZoomScaleBean.copy(f, f2, f3);
    }

    public DigitalZoomScaleBean() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public final float getMin() {
        return this.min;
    }

    public final void setMin(float f) {
        this.min = f;
    }

    public final float getMax() {
        return this.max;
    }

    public final void setMax(float f) {
        this.max = f;
    }

    public final float getStep() {
        return this.step;
    }

    public final void setStep(float f) {
        this.step = f;
    }

    public final float component1() {
        return this.min;
    }

    public final float component2() {
        return this.max;
    }

    public final float component3() {
        return this.step;
    }

    @NotNull
    public final DigitalZoomScaleBean copy(float f, float f2, float f3) {
        return new DigitalZoomScaleBean(f, f2, f3);
    }

    @NotNull
    public String toString() {
        return "DigitalZoomScaleBean(min=" + this.min + ", max=" + this.max + ", step=" + this.step + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.step) + y.a(this.max, Float.hashCode(this.min) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DigitalZoomScaleBean)) {
            return false;
        }
        DigitalZoomScaleBean digitalZoomScaleBean = (DigitalZoomScaleBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.min), Float.valueOf(digitalZoomScaleBean.min)) && Intrinsics.areEqual(Float.valueOf(this.max), Float.valueOf(digitalZoomScaleBean.max)) && Intrinsics.areEqual(Float.valueOf(this.step), Float.valueOf(digitalZoomScaleBean.step));
    }
}
