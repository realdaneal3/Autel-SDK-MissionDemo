package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import java.util.List;

@XStreamAlias("wpml:missionConfig")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/MissionConfig.class */
public class MissionConfig {

    @XStreamAlias("wpml:flyToWaylineMode")
    private String flyToWaylineMode;

    @XStreamAlias("wpml:finishAction")
    private String finishAction;

    @XStreamAlias("wpml:exitOnRCLost")
    private String exitOnRCLost;

    @XStreamAlias("wpml:takeOffSecurityHeight")
    private Float takeOffSecurityHeight;

    @XStreamAlias("wpml:globalTransitionalSpeed")
    private String globalTransitionalSpeed;

    @XStreamAlias("wpml:takeOffRefPoint")
    private String takeOffRefPoint;

    @XStreamAlias("wpml:takeOffRefPointAGLHeight")
    private String takeOffRefPointAGLHeight;

    @XStreamAlias("wpml:verticalTakeOffHeight")
    private Float verticalTakeOffHeight;

    @XStreamAlias("wpml:verticalDescentHeight")
    private Float verticalDescentHeight;

    @XStreamAlias("wpml:executeRCLostAction")
    private String executeRCLostAction;

    @XStreamAlias("wpml:shootingMode")
    private Integer shootingMode;

    @XStreamAlias("wpml:mapingShottingAngle")
    private Integer mapingShottingAngle;

    @XStreamAlias("wpml:altitudeType")
    private Integer altitudeType;

    @XStreamAlias("wpml:droneInfo")
    private DroneInfo droneInfo;

    @XStreamAlias("wpml:payloadInfo")
    private PayloadInfo payloadInfo;

    @XStreamImplicit(itemFieldName = "wpml:interestingPoints")
    private List<InterestingPoints> interestingPoints;

    @XStreamAlias("wpml:homePoint")
    private HomePoint homePoint;

    public String getFlyToWaylineMode() {
        return this.flyToWaylineMode;
    }

    public void setFlyToWaylineMode(String str) {
        this.flyToWaylineMode = str;
    }

    public String getFinishAction() {
        return this.finishAction;
    }

    public void setFinishAction(String str) {
        this.finishAction = str;
    }

    public String getExitOnRCLost() {
        return this.exitOnRCLost;
    }

    public void setExitOnRCLost(String str) {
        this.exitOnRCLost = str;
    }

    public Float getTakeOffSecurityHeight() {
        return this.takeOffSecurityHeight;
    }

    public void setTakeOffSecurityHeight(Float f) {
        this.takeOffSecurityHeight = f;
    }

    public String getGlobalTransitionalSpeed() {
        return this.globalTransitionalSpeed;
    }

    public void setGlobalTransitionalSpeed(String str) {
        this.globalTransitionalSpeed = str;
    }

    public String getTakeOffRefPoint() {
        return this.takeOffRefPoint;
    }

    public void setTakeOffRefPoint(String str) {
        this.takeOffRefPoint = str;
    }

    public String getTakeOffRefPointAGLHeight() {
        return this.takeOffRefPointAGLHeight;
    }

    public void setTakeOffRefPointAGLHeight(String str) {
        this.takeOffRefPointAGLHeight = str;
    }

    public Float getVerticalTakeOffHeight() {
        return this.verticalTakeOffHeight;
    }

    public void setVerticalTakeOffHeight(Float f) {
        this.verticalTakeOffHeight = f;
    }

    public Float getVerticalDescentHeight() {
        return this.verticalDescentHeight;
    }

    public void setVerticalDescentHeight(Float f) {
        this.verticalDescentHeight = f;
    }

    public String getExecuteRCLostAction() {
        return this.executeRCLostAction;
    }

    public void setExecuteRCLostAction(String str) {
        this.executeRCLostAction = str;
    }

    public Integer getShootingMode() {
        return this.shootingMode;
    }

    public void setShootingMode(Integer num) {
        this.shootingMode = num;
    }

    public Integer getMapingShottingAngle() {
        return this.mapingShottingAngle;
    }

    public void setMapingShottingAngle(Integer num) {
        this.mapingShottingAngle = num;
    }

    public Integer getAltitudeType() {
        return this.altitudeType;
    }

    public void setAltitudeType(Integer num) {
        this.altitudeType = num;
    }

    public DroneInfo getDroneInfo() {
        return this.droneInfo;
    }

    public void setDroneInfo(DroneInfo droneInfo) {
        this.droneInfo = droneInfo;
    }

    public PayloadInfo getPayloadInfo() {
        return this.payloadInfo;
    }

    public void setPayloadInfo(PayloadInfo payloadInfo) {
        this.payloadInfo = payloadInfo;
    }

    public List<InterestingPoints> getInterestingPoints() {
        return this.interestingPoints;
    }

    public void setInterestingPoints(List<InterestingPoints> list) {
        this.interestingPoints = list;
    }

    public HomePoint getHomePoint() {
        return this.homePoint;
    }

    public void setHomePoint(HomePoint homePoint) {
        this.homePoint = homePoint;
    }
}
