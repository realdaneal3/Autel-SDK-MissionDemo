package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:action")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Action.class */
public class Action {

    @XStreamAlias("wpml:actionId")
    private Integer actionId;

    @XStreamAlias("wpml:actionActuatorFunc")
    private String actionActuatorFunc;

    @XStreamAlias("wpml:actionTimeLen")
    private Integer actionTimeLen;

    @XStreamAlias("wpml:missionActionType")
    private String missionActionType;

    @XStreamAlias("wpml:gimbalPitchAngle")
    private Float gimbalPitchAngle;

    @XStreamAlias("wpml:waypointHeadingMode")
    private String waypointHeadingMode;

    @XStreamAlias("wpml:waypointHeadingAngle")
    private Integer waypointHeadingAngle;

    @XStreamAlias("wpml:actionActuatorFuncParam")
    private ActionActuatorFuncParam actionActuatorFuncParam;

    public Integer getActionId() {
        return this.actionId;
    }

    public void setActionId(Integer num) {
        this.actionId = num;
    }

    public String getActionActuatorFunc() {
        return this.actionActuatorFunc;
    }

    public void setActionActuatorFunc(String str) {
        this.actionActuatorFunc = str;
    }

    public Integer getActionTimeLen() {
        return this.actionTimeLen;
    }

    public void setActionTimeLen(Integer num) {
        this.actionTimeLen = num;
    }

    public String getMissionActionType() {
        return this.missionActionType;
    }

    public void setMissionActionType(String str) {
        this.missionActionType = str;
    }

    public Float getGimbalPitchAngle() {
        return this.gimbalPitchAngle;
    }

    public void setGimbalPitchAngle(Float f) {
        this.gimbalPitchAngle = f;
    }

    public String getWaypointHeadingMode() {
        return this.waypointHeadingMode;
    }

    public void setWaypointHeadingMode(String str) {
        this.waypointHeadingMode = str;
    }

    public Integer getWaypointHeadingAngle() {
        return this.waypointHeadingAngle;
    }

    public void setWaypointHeadingAngle(Integer num) {
        this.waypointHeadingAngle = num;
    }

    public ActionActuatorFuncParam getActionActuatorFuncParam() {
        return this.actionActuatorFuncParam;
    }

    public void setActionActuatorFuncParam(ActionActuatorFuncParam actionActuatorFuncParam) {
        this.actionActuatorFuncParam = actionActuatorFuncParam;
    }
}
