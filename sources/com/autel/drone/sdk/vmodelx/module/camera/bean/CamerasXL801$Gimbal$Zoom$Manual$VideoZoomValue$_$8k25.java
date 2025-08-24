package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoZoomValue$_$8k25.class */
public class CamerasXL801$Gimbal$Zoom$Manual$VideoZoomValue$_$8k25 {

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
}
