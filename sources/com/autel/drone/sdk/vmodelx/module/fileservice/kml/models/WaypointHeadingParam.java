package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:waypointHeadingParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/WaypointHeadingParam.class */
public class WaypointHeadingParam {

    @XStreamAlias("wpml:waypointHeadingMode")
    private String waypointHeadingMode;

    @XStreamAlias("wpml:waypointHeadingAngle")
    private float waypointHeadingAngle;

    @XStreamAlias("wpml:waypointHeadingYawPathMode")
    private String waypointHeadingYawPathMode;

    public String getWaypointHeadingMode() {
        return this.waypointHeadingMode;
    }

    public void setWaypointHeadingMode(String str) {
        this.waypointHeadingMode = str;
    }

    public float getWaypointHeadingAngle() {
        return this.waypointHeadingAngle;
    }

    public void setWaypointHeadingAngle(float f) {
        this.waypointHeadingAngle = f;
    }

    public String getWaypointHeadingYawPathMode() {
        return this.waypointHeadingYawPathMode;
    }

    public void setWaypointHeadingYawPathMode(String str) {
        this.waypointHeadingYawPathMode = str;
    }
}
