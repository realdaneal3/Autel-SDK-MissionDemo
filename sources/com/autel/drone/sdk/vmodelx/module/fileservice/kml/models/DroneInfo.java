package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:droneInfo")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/DroneInfo.class */
public class DroneInfo {

    @XStreamAlias("wpml:droneEnumValue")
    private Integer droneEnumValue;

    @XStreamAlias("wpml:droneSubEnumValue")
    private Integer droneSubEnumValue;

    public Integer getDroneEnumValue() {
        return this.droneEnumValue;
    }

    public void setDroneEnumValue(Integer num) {
        this.droneEnumValue = num;
    }

    public Integer getDroneSubEnumValue() {
        return this.droneSubEnumValue;
    }

    public void setDroneSubEnumValue(Integer num) {
        this.droneSubEnumValue = num;
    }
}
