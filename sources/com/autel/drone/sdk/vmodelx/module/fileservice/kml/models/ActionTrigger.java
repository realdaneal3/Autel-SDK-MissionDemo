package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:actionTrigger")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/ActionTrigger.class */
public class ActionTrigger {

    @XStreamAlias("wpml:actionTriggerType")
    private String actionTriggerType;

    @XStreamAlias("wpml:actionTriggerParam")
    private Float actionTriggerParam;

    public String getActionTriggerType() {
        return this.actionTriggerType;
    }

    public void setActionTriggerType(String str) {
        this.actionTriggerType = str;
    }

    public Float getActionTriggerParam() {
        return this.actionTriggerParam;
    }

    public void setActionTriggerParam(Float f) {
        this.actionTriggerParam = f;
    }
}
