package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:payloadInfo")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/PayloadInfo.class */
public class PayloadInfo {

    @XStreamAlias("wpml:payloadEnumValue")
    private Integer payloadEnumValue;

    @XStreamAlias("wpml:payloadSubEnumValue")
    private Integer payloadSubEnumValue;

    @XStreamAlias("wpml:payloadPositionIndex")
    private Integer payloadPositionIndex;

    public Integer getPayloadEnumValue() {
        return this.payloadEnumValue;
    }

    public void setPayloadEnumValue(Integer num) {
        this.payloadEnumValue = num;
    }

    public Integer getPayloadSubEnumValue() {
        return this.payloadSubEnumValue;
    }

    public void setPayloadSubEnumValue(Integer num) {
        this.payloadSubEnumValue = num;
    }

    public Integer getPayloadPositionIndex() {
        return this.payloadPositionIndex;
    }

    public void setPayloadPositionIndex(Integer num) {
        this.payloadPositionIndex = num;
    }
}
