package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:globalWaypointHeadingParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/GlobalWaypointHeadingParam.class */
public class GlobalWaypointHeadingParam {

    @XStreamAlias("wpml:waypointHeadingMode")
    private String waypointHeadingMode;

    @XStreamAlias("wpml:waypointHeadingAngle")
    private float waypointHeadingAngle;

    @XStreamAlias("wpml:waypointHeadingYawPathMode")
    private String waypointHeadingYawPathMode;

    @XStreamAlias("wpml:waypointPoiPoint")
    private String waypointPoiPoint;

    public String getWaypointHeadingMode() {
        return this.waypointHeadingMode;
    }

    public void setWaypointHeadingMode(String str) {
        this.waypointHeadingMode = str;
    }

    public float getWaypointHeadingAngle() {
        return this.waypointHeadingAngle;
    }

    public void setWaypointHeadingAngle(Integer num) {
        this.waypointHeadingAngle = num.intValue();
    }

    public String getWaypointHeadingYawPathMode() {
        return this.waypointHeadingYawPathMode;
    }

    public void setWaypointHeadingYawPathMode(String str) {
        this.waypointHeadingYawPathMode = str;
    }

    public String getWaypointPoiPoint() {
        return this.waypointPoiPoint;
    }

    public void setWaypointPoiPoint(String str) {
        this.waypointPoiPoint = str;
    }
}
