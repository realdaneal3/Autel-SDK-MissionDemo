package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode.class */
public class IrImageMode {

    @SerializedName("Mode")
    private List<Integer> mode;

    @SerializedName("Contrast")
    private Contrast contrast;

    @SerializedName("Lum")
    private Lum lum;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode$Contrast.class */
    public static class Contrast {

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

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IrImageMode$Lum.class */
    public static class Lum {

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

    public List<Integer> getMode() {
        return this.mode;
    }

    public void setMode(List<Integer> list) {
        this.mode = list;
    }

    public Contrast getContrast() {
        return this.contrast;
    }

    public void setContrast(Contrast contrast) {
        this.contrast = contrast;
    }

    public Lum getLum() {
        return this.lum;
    }

    public void setLum(Lum lum) {
        this.lum = lum;
    }
}
