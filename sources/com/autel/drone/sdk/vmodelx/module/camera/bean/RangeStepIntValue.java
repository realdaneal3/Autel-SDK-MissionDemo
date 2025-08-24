package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/RangeStepIntValue.class */
public class RangeStepIntValue {

    @SerializedName("Min")
    private int min;

    @SerializedName("Max")
    private int max;

    @SerializedName("Step")
    private int step;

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

    public int getStep() {
        return this.step;
    }

    public void setStep(int i) {
        this.step = i;
    }
}
