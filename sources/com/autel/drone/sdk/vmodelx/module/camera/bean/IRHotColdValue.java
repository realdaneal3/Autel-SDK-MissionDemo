package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IRHotColdValue.class */
public class IRHotColdValue {

    @SerializedName("0")
    private IRValue highGainValue;

    @SerializedName("1")
    private IRValue lowGainValue;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IRHotColdValue$IRValue.class */
    public static class IRValue {

        @SerializedName("Max")
        private int max;

        @SerializedName("Min")
        private int min;

        @SerializedName("Step")
        private int step;

        public int getMax() {
            return this.max;
        }

        public void setMax(int i) {
            this.max = i;
        }

        public int getMin() {
            return this.min;
        }

        public void setMin(int i) {
            this.min = i;
        }

        public int getStep() {
            return this.step;
        }

        public void setStep(int i) {
            this.step = i;
        }
    }

    public IRValue getHighGainValue() {
        return this.highGainValue;
    }

    public void setHighGainValue(IRValue iRValue) {
        this.highGainValue = iRValue;
    }

    public IRValue getLowGainValue() {
        return this.lowGainValue;
    }

    public void setLowGainValue(IRValue iRValue) {
        this.lowGainValue = iRValue;
    }
}
