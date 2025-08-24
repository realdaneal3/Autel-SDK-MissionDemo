package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:waylineCoordinateSysParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/WaylineCoordinateSysParam.class */
public class WaylineCoordinateSysParam {

    @XStreamAlias("wpml:coordinateMode")
    private String coordinateMode;

    @XStreamAlias("wpml:heightMode")
    private String heightMode;

    @XStreamAlias("wpml:ellipsoidHeight")
    private Integer ellipsoidHeight;

    @XStreamAlias("wpml:height")
    private Integer height;

    @XStreamAlias("wpml:globalShootHeight")
    private Float globalShootHeight;

    @XStreamAlias("wpml:surfaceFollowModeEnable")
    private Integer surfaceFollowModeEnable;

    @XStreamAlias("wpml:surfaceRelativeHeight")
    private Float surfaceRelativeHeight;

    @XStreamAlias("wpml:positioningType")
    private String positioningType;

    public String getCoordinateMode() {
        return this.coordinateMode;
    }

    public void setCoordinateMode(String str) {
        this.coordinateMode = str;
    }

    public String getHeightMode() {
        return this.heightMode;
    }

    public void setHeightMode(String str) {
        this.heightMode = str;
    }

    public Float getGlobalShootHeight() {
        return this.globalShootHeight;
    }

    public void setGlobalShootHeight(Float f) {
        this.globalShootHeight = f;
    }

    public Integer getSurfaceFollowModeEnable() {
        return this.surfaceFollowModeEnable;
    }

    public void setSurfaceFollowModeEnable(Integer num) {
        this.surfaceFollowModeEnable = num;
    }

    public Float getSurfaceRelativeHeight() {
        return this.surfaceRelativeHeight;
    }

    public void setSurfaceRelativeHeight(Float f) {
        this.surfaceRelativeHeight = f;
    }

    public String getPositioningType() {
        return this.positioningType;
    }

    public void setPositioningType(String str) {
        this.positioningType = str;
    }

    public Integer getEllipsoidHeight() {
        return this.ellipsoidHeight;
    }

    public void setEllipsoidHeight(Integer num) {
        this.ellipsoidHeight = num;
    }

    public Integer getHeight() {
        return this.height;
    }

    public void setHeight(Integer num) {
        this.height = num;
    }
}
