package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.base.proguard.p0;
import com.google.gson.annotations.SerializedName;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepValue.class */
public class RangeStepValue {

    @SerializedName("Min")
    private int min;

    @SerializedName("Max")
    private int max;

    @SerializedName("Step")
    private double step;

    public int getMin() {
        return this.min;
    }

    public void setMin(int i) {
        this.min = i;
    }

    public int getMax() {
        return this.max;
    }

    public void setMax(int i) {
        this.max = i;
    }

    public double getStep() {
        return this.step;
    }

    public void setStep(double d) {
        this.step = d;
    }

    public String toString() {
        return p0.a("RangeStepValue{min=").append(this.min).append(", max=").append(this.max).append(", step=").append(this.step).append('}').toString();
    }
}
