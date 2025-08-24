package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:waypointTurnParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/WaypointTurnParam.class */
public class WaypointTurnParam {

    @XStreamAlias("wpml:waypointTurnMode")
    private String waypointTurnMode;

    @XStreamAlias("wpml:waypointTurnDampingDist")
    private Float waypointTurnDampingDist;

    public String getWaypointTurnMode() {
        return this.waypointTurnMode;
    }

    public void setWaypointTurnMode(String str) {
        this.waypointTurnMode = str;
    }

    public Float getWaypointTurnDampingDist() {
        return this.waypointTurnDampingDist;
    }

    public void setWaypointTurnDampingDist(Float f) {
        this.waypointTurnDampingDist = f;
    }
}
