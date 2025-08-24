package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:payloadParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/PayloadParam.class */
public class PayloadParam {

    @XStreamAlias("wpml:payloadPositionIndex")
    private Integer payloadPositionIndex;

    @XStreamAlias("wpml:focusMode")
    private String focusMode;

    @XStreamAlias("wpml:meteringMode")
    private String meteringMode;

    @XStreamAlias("wpml:dewarpingEnable")
    private Integer dewarpingEnable;

    @XStreamAlias("wpml:returnMode")
    private String returnMode;

    @XStreamAlias("wpml:samplingRate")
    private Integer samplingRate;

    @XStreamAlias("wpml:scanningMode")
    private String scanningMode;

    @XStreamAlias("wpml:modelColoringEnable")
    private Integer modelColoringEnable;

    @XStreamAlias("wpml:imageFormat")
    private String imageFormat;

    public Integer getPayloadPositionIndex() {
        return this.payloadPositionIndex;
    }

    public void setPayloadPositionIndex(Integer num) {
        this.payloadPositionIndex = num;
    }

    public String getFocusMode() {
        return this.focusMode;
    }

    public void setFocusMode(String str) {
        this.focusMode = str;
    }

    public String getMeteringMode() {
        return this.meteringMode;
    }

    public void setMeteringMode(String str) {
        this.meteringMode = str;
    }

    public Integer getDewarpingEnable() {
        return this.dewarpingEnable;
    }

    public void setDewarpingEnable(Integer num) {
        this.dewarpingEnable = num;
    }

    public String getReturnMode() {
        return this.returnMode;
    }

    public void setReturnMode(String str) {
        this.returnMode = str;
    }

    public Integer getSamplingRate() {
        return this.samplingRate;
    }

    public void setSamplingRate(Integer num) {
        this.samplingRate = num;
    }

    public String getScanningMode() {
        return this.scanningMode;
    }

    public void setScanningMode(String str) {
        this.scanningMode = str;
    }

    public Integer getModelColoringEnable() {
        return this.modelColoringEnable;
    }

    public void setModelColoringEnable(Integer num) {
        this.modelColoringEnable = num;
    }

    public String getImageFormat() {
        return this.imageFormat;
    }

    public void setImageFormat(String str) {
        this.imageFormat = str;
    }
}
