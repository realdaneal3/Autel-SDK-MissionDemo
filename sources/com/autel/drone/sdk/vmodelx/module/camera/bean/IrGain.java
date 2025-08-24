package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/IrGain.class */
public class IrGain {

    @SerializedName("0")
    private RangIntValue highGain;

    @SerializedName("1")
    private RangIntValue lowGain;

    public RangIntValue getLowGain() {
        return this.lowGain;
    }

    public void setLowGain(RangIntValue rangIntValue) {
        this.lowGain = rangIntValue;
    }

    public RangIntValue getHighGain() {
        return this.highGain;
    }

    public void setHighGain(RangIntValue rangIntValue) {
        this.highGain = rangIntValue;
    }
}
