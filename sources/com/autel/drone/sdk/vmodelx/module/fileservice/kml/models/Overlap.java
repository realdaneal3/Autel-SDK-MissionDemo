package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:overlap")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Overlap.class */
public class Overlap {

    @XStreamAlias("wpml:orthoLidarOverlapH")
    private Integer orthoLidarOverlapH;

    @XStreamAlias("wpml:orthoLidarOverlapW")
    private Integer orthoLidarOverlapW;

    @XStreamAlias("wpml:orthoCameraOverlapH")
    private Integer orthoCameraOverlapH;

    @XStreamAlias("wpml:orthoCameraOverlapW")
    private Integer orthoCameraOverlapW;

    @XStreamAlias("wpml:inclinedLidarOverlapH")
    private Integer inclinedLidarOverlapH;

    @XStreamAlias("wpml:inclinedLidarOverlapW")
    private Integer inclinedLidarOverlapW;

    @XStreamAlias("wpml:inclinedCameraOverlapH")
    private Integer inclinedCameraOverlapH;

    @XStreamAlias("wpml:inclinedCameraOverlapW")
    private Integer inclinedCameraOverlapW;

    public Integer getOrthoLidarOverlapH() {
        return this.orthoLidarOverlapH;
    }

    public void setOrthoLidarOverlapH(Integer num) {
        this.orthoLidarOverlapH = num;
    }

    public Integer getOrthoLidarOverlapW() {
        return this.orthoLidarOverlapW;
    }

    public void setOrthoLidarOverlapW(Integer num) {
        this.orthoLidarOverlapW = num;
    }

    public Integer getOrthoCameraOverlapH() {
        return this.orthoCameraOverlapH;
    }

    public void setOrthoCameraOverlapH(Integer num) {
        this.orthoCameraOverlapH = num;
    }

    public Integer getOrthoCameraOverlapW() {
        return this.orthoCameraOverlapW;
    }

    public void setOrthoCameraOverlapW(Integer num) {
        this.orthoCameraOverlapW = num;
    }

    public Integer getInclinedLidarOverlapH() {
        return this.inclinedLidarOverlapH;
    }

    public void setInclinedLidarOverlapH(Integer num) {
        this.inclinedLidarOverlapH = num;
    }

    public Integer getInclinedLidarOverlapW() {
        return this.inclinedLidarOverlapW;
    }

    public void setInclinedLidarOverlapW(Integer num) {
        this.inclinedLidarOverlapW = num;
    }

    public Integer getInclinedCameraOverlapH() {
        return this.inclinedCameraOverlapH;
    }

    public void setInclinedCameraOverlapH(Integer num) {
        this.inclinedCameraOverlapH = num;
    }

    public Integer getInclinedCameraOverlapW() {
        return this.inclinedCameraOverlapW;
    }

    public void setInclinedCameraOverlapW(Integer num) {
        this.inclinedCameraOverlapW = num;
    }
}
