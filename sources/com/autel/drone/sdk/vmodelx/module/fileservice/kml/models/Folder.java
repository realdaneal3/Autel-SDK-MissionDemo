package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import java.util.List;

@XStreamAlias("Folder")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Folder.class */
public class Folder {

    @XStreamAlias("wpml:templateType")
    private String templateType;

    @XStreamAlias("wpml:useGlobalTransitionalSpeed")
    private String useGlobalTransitionalSpeed;

    @XStreamAlias("wpml:globalHeight")
    private Float globalHeight;

    @XStreamAlias("wpml:caliFlightEnable")
    private Integer caliFlightEnable;

    @XStreamAlias("wpml:templateId")
    private String templateId;

    @XStreamAlias("wpml:waylineCoordinateSysParam")
    private WaylineCoordinateSysParam waylineCoordinateSysParam;

    @XStreamAlias("wpml:autoFlightSpeed")
    private Float autoFlightSpeed;

    @XStreamAlias("wpml:transitionalSpeed")
    private String transitionalSpeed;

    @XStreamAlias("wpml:gimbalPitchMode")
    private String gimbalPitchMode;

    @XStreamAlias("wpml:globalWaypointHeadingParam")
    private GlobalWaypointHeadingParam globalWaypointHeadingParam;

    @XStreamAlias("wpml:height")
    private Float height;

    @XStreamAlias("wpml:globalUseStraightLine")
    private Integer globalUseStraightLine;

    @XStreamAlias("wpml:ellipsoidHeight")
    private Float ellipsoidHeight;

    @XStreamAlias("wpml:globalWaypointTurnMode")
    private String globalWaypointTurnMode;

    @XStreamAlias("wpml:obstacleMode")
    private Integer obstacleMode;

    @XStreamAlias("wpml:payloadParam")
    private PayloadParam payloadParam;

    @XStreamImplicit(itemFieldName = "Placemark")
    private List<Placemark> placemarkList;

    public String getTemplateType() {
        return this.templateType;
    }

    public void setTemplateType(String str) {
        this.templateType = str;
    }

    public String getUseGlobalTransitionalSpeed() {
        return this.useGlobalTransitionalSpeed;
    }

    public void setUseGlobalTransitionalSpeed(String str) {
        this.useGlobalTransitionalSpeed = str;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public void setTemplateId(String str) {
        this.templateId = str;
    }

    public WaylineCoordinateSysParam getWaylineCoordinateSysParam() {
        return this.waylineCoordinateSysParam;
    }

    public void setWaylineCoordinateSysParam(WaylineCoordinateSysParam waylineCoordinateSysParam) {
        this.waylineCoordinateSysParam = waylineCoordinateSysParam;
    }

    public Float getAutoFlightSpeed() {
        return this.autoFlightSpeed;
    }

    public void setAutoFlightSpeed(Float f) {
        this.autoFlightSpeed = f;
    }

    public String getTransitionalSpeed() {
        return this.transitionalSpeed;
    }

    public void setTransitionalSpeed(String str) {
        this.transitionalSpeed = str;
    }

    public String getGimbalPitchMode() {
        return this.gimbalPitchMode;
    }

    public void setGimbalPitchMode(String str) {
        this.gimbalPitchMode = str;
    }

    public GlobalWaypointHeadingParam getGlobalWaypointHeadingParam() {
        return this.globalWaypointHeadingParam;
    }

    public void setGlobalWaypointHeadingParam(GlobalWaypointHeadingParam globalWaypointHeadingParam) {
        this.globalWaypointHeadingParam = globalWaypointHeadingParam;
    }

    public String getGlobalWaypointTurnMode() {
        return this.globalWaypointTurnMode;
    }

    public void setGlobalWaypointTurnMode(String str) {
        this.globalWaypointTurnMode = str;
    }

    public List<Placemark> getPlacemarkList() {
        return this.placemarkList;
    }

    public void setPlacemarkList(List<Placemark> list) {
        this.placemarkList = list;
    }

    public Float getHeight() {
        return this.height;
    }

    public void setHeight(Float f) {
        this.height = f;
    }

    public Integer getGlobalUseStraightLine() {
        return this.globalUseStraightLine;
    }

    public void setGlobalUseStraightLine(Integer num) {
        this.globalUseStraightLine = num;
    }

    public Float getEllipsoidHeight() {
        return this.ellipsoidHeight;
    }

    public void setEllipsoidHeight(Float f) {
        this.ellipsoidHeight = f;
    }

    public Integer getObstacleMode() {
        return this.obstacleMode;
    }

    public void setObstacleMode(Integer num) {
        this.obstacleMode = num;
    }

    public PayloadParam getPayloadParam() {
        return this.payloadParam;
    }

    public void setPayloadParam(PayloadParam payloadParam) {
        this.payloadParam = payloadParam;
    }

    public Float getGlobalHeight() {
        return this.globalHeight;
    }

    public void setGlobalHeight(Float f) {
        this.globalHeight = f;
    }

    public Integer getCaliFlightEnable() {
        return this.caliFlightEnable;
    }

    public void setCaliFlightEnable(Integer num) {
        this.caliFlightEnable = num;
    }
}
