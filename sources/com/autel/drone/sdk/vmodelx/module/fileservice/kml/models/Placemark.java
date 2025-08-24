package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import java.util.List;

@XStreamAlias("Placemark")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Placemark.class */
public class Placemark {

    @XStreamAlias("wpml:waypointType")
    private Integer waypointType;

    @XStreamAlias("Point")
    private Point point;

    @XStreamAlias("wpml:index")
    private Integer index;

    @XStreamAlias("wpml:useGlobalHeight")
    private Integer useGlobalHeight;

    @XStreamAlias("wpml:ellipsoidHeight")
    private Float ellipsoidHeight;

    @XStreamAlias("wpml:height")
    private Float height;

    @XStreamAlias("wpml:executeHeight")
    private Float executeHeight;

    @XStreamAlias("wpml:useGlobalSpeed")
    private Integer useGlobalSpeed;

    @XStreamAlias("wpml:waypointSpeed")
    private double waypointSpeed;

    @XStreamAlias("wpml:useGlobalHeadingParam")
    private Integer useGlobalHeadingParam;

    @XStreamAlias("wpml:waypointHeadingParam")
    private WaypointHeadingParam waypointHeadingParam;

    @XStreamAlias("wpml:useGlobalTurnParam")
    private Integer useGlobalTurnParam;

    @XStreamAlias("wpml:waypointTurnParam")
    private WaypointTurnParam waypointTurnParam;

    @XStreamAlias("wpml:useStraightLine")
    private Integer useStraightLine;

    @XStreamAlias("wpml:gimbalPitchAngle")
    private Float gimbalPitchAngle;

    @XStreamAlias("wpml:hoverRadius")
    private Float hoverRadius;

    @XStreamAlias("wpml:interestingPointId")
    private String interestingPointId;

    @XStreamAlias("droneHeadingControlValue")
    private Integer droneHeadingControlValue;

    @XStreamAlias("wpml:actionGroup")
    @XStreamImplicit(itemFieldName = "actionGroup")
    private List<ActionGroup> actionGroupList;

    @XStreamAlias("wpml:smartObliqueGimbalPitch")
    private Integer smartObliqueGimbalPitch;

    @XStreamAlias("wpml:smartObliqueEnable")
    private Integer smartObliqueEnable;

    @XStreamAlias("wpml:shootType")
    private String shootType;

    @XStreamAlias("wpml:overlap")
    private Overlap overlap;

    @XStreamAlias("wpml:margin")
    private Integer margin;

    @XStreamAlias("wpml:elevationOpimizeEnable")
    private Integer elevationOpimizeEnable;

    @XStreamAlias("wpml:dualGrid")
    private Integer dualGrid;

    @XStreamAlias("wpml:direction")
    private Integer direction;

    @XStreamAlias("wpml:coordinatedTurn")
    private Integer coordinatedTurn;

    @XStreamAlias("wpml:cameraInterval")
    private Float cameraInterval;

    @XStreamAlias("wpml:caliFlightEnable")
    private Integer caliFlightEnable;

    @XStreamAlias("rectAngleRadian")
    private Float rectAngleRadian;

    @XStreamAlias("Polygon")
    private Polygon polygon;

    @XStreamAlias("wpml:elevationOptimizeEnable")
    private Integer elevationOptimizeEnable;

    @XStreamAlias("wpml:inclinedGimbalPitch")
    private Integer inclinedGimbalPitch;

    @XStreamAlias("wpml:inclinedFlightSpeed")
    private Float inclinedFlightSpeed;

    @XStreamAlias("wpml:heightForTilt")
    private Float heightForTilt;

    @XStreamAlias("wpml:relativeHeight")
    private Float relativeHeight;

    @XStreamAlias("wpml:singleLineEnable")
    private Integer singleLineEnable;

    @XStreamAlias("wpml:cuttingDistance")
    private Float cuttingDistance;

    @XStreamAlias("wpml:boundaryOptimEnable")
    private Integer boundaryOptimEnable;

    @XStreamAlias("wpml:leftExtend")
    private Integer leftExtend;

    @XStreamAlias("wpml:rightExtend")
    private Integer rightExtend;

    @XStreamAlias("wpml:includeCenterEnable")
    private Integer includeCenterEnable;

    @XStreamAlias("LineString")
    private String lineString;

    @XStreamAlias("wpml:waylineCount")
    private Integer waylineCount;

    @XStreamAlias("wpml:waylineWidth")
    private Float waylineWidth;

    @XStreamAlias("wpml:observePointHeightMode")
    private Integer observePointHeightMode;

    @XStreamAlias("wpml:observePointHeight")
    private Integer observePointHeight;

    @XStreamAlias("wpml:offsetDistance")
    private Integer offsetDistance;

    @XStreamAlias("wpml:referenceViewingHeight")
    private Integer referenceViewingHeight;

    @XStreamAlias("wpml:inspectionWidth")
    private Integer inspectionWidth;

    @XStreamAlias("wpml:inspectionType")
    private Integer inspectionType;

    public Integer getWaypointType() {
        return this.waypointType;
    }

    public void setWaypointType(Integer num) {
        this.waypointType = num;
    }

    public Point getPoint() {
        return this.point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public Integer getIndex() {
        return this.index;
    }

    public void setIndex(Integer num) {
        this.index = num;
    }

    public Integer getUseGlobalHeight() {
        return this.useGlobalHeight;
    }

    public void setUseGlobalHeight(Integer num) {
        this.useGlobalHeight = num;
    }

    public Float getEllipsoidHeight() {
        return this.ellipsoidHeight;
    }

    public void setEllipsoidHeight(Float f) {
        this.ellipsoidHeight = f;
    }

    public Float getHeight() {
        return this.height;
    }

    public void setHeight(Float f) {
        this.height = f;
    }

    public Float getExecuteHeight() {
        return this.executeHeight;
    }

    public void setExecuteHeight(Float f) {
        this.executeHeight = f;
    }

    public Integer getUseGlobalSpeed() {
        return this.useGlobalSpeed;
    }

    public void setUseGlobalSpeed(Integer num) {
        this.useGlobalSpeed = num;
    }

    public double getWaypointSpeed() {
        return this.waypointSpeed;
    }

    public void setWaypointSpeed(double d) {
        this.waypointSpeed = d;
    }

    public Integer getUseGlobalHeadingParam() {
        return this.useGlobalHeadingParam;
    }

    public void setUseGlobalHeadingParam(Integer num) {
        this.useGlobalHeadingParam = num;
    }

    public WaypointHeadingParam getWaypointHeadingParam() {
        return this.waypointHeadingParam;
    }

    public void setWaypointHeadingParam(WaypointHeadingParam waypointHeadingParam) {
        this.waypointHeadingParam = waypointHeadingParam;
    }

    public Integer getUseGlobalTurnParam() {
        return this.useGlobalTurnParam;
    }

    public void setUseGlobalTurnParam(Integer num) {
        this.useGlobalTurnParam = num;
    }

    public WaypointTurnParam getWaypointTurnParam() {
        return this.waypointTurnParam;
    }

    public void setWaypointTurnParam(WaypointTurnParam waypointTurnParam) {
        this.waypointTurnParam = waypointTurnParam;
    }

    public Integer getUseStraightLine() {
        return this.useStraightLine;
    }

    public void setUseStraightLine(Integer num) {
        this.useStraightLine = num;
    }

    public Float getGimbalPitchAngle() {
        return this.gimbalPitchAngle;
    }

    public void setGimbalPitchAngle(Float f) {
        this.gimbalPitchAngle = f;
    }

    public Float getHoverRadius() {
        return this.hoverRadius;
    }

    public void setHoverRadius(Float f) {
        this.hoverRadius = f;
    }

    public String getInterestingPointId() {
        return this.interestingPointId;
    }

    public void setInterestingPointId(String str) {
        this.interestingPointId = str;
    }

    public Integer getDroneHeadingControlValue() {
        return this.droneHeadingControlValue;
    }

    public void setDroneHeadingControlValue(Integer num) {
        this.droneHeadingControlValue = num;
    }

    public List<ActionGroup> getActionGroup() {
        return this.actionGroupList;
    }

    public void setActionGroup(List<ActionGroup> list) {
        this.actionGroupList = list;
    }

    public Integer getSmartObliqueGimbalPitch() {
        return this.smartObliqueGimbalPitch;
    }

    public void setSmartObliqueGimbalPitch(Integer num) {
        this.smartObliqueGimbalPitch = num;
    }

    public Integer getSmartObliqueEnable() {
        return this.smartObliqueEnable;
    }

    public void setSmartObliqueEnable(Integer num) {
        this.smartObliqueEnable = num;
    }

    public String getShootType() {
        return this.shootType;
    }

    public void setShootType(String str) {
        this.shootType = str;
    }

    public Overlap getOverlap() {
        return this.overlap;
    }

    public void setOverlap(Overlap overlap) {
        this.overlap = overlap;
    }

    public Integer getMargin() {
        return this.margin;
    }

    public void setMargin(Integer num) {
        this.margin = num;
    }

    public Integer getElevationOpimizeEnable() {
        return this.elevationOpimizeEnable;
    }

    public void setElevationOpimizeEnable(Integer num) {
        this.elevationOpimizeEnable = num;
    }

    public Integer getDualGrid() {
        return this.dualGrid;
    }

    public void setDualGrid(Integer num) {
        this.dualGrid = num;
    }

    public Integer getDirection() {
        return this.direction;
    }

    public void setDirection(Integer num) {
        this.direction = num;
    }

    public Integer getCoordinatedTurn() {
        return this.coordinatedTurn;
    }

    public void setCoordinatedTurn(Integer num) {
        this.coordinatedTurn = num;
    }

    public Float getCameraInterval() {
        return this.cameraInterval;
    }

    public void setCameraInterval(Float f) {
        this.cameraInterval = f;
    }

    public Integer getCaliFlightEnable() {
        return this.caliFlightEnable;
    }

    public void setCaliFlightEnable(Integer num) {
        this.caliFlightEnable = num;
    }

    public Float getRectAngleRadian() {
        return this.rectAngleRadian;
    }

    public void setRectAngleRadian(Float f) {
        this.rectAngleRadian = f;
    }

    public Polygon getPolygon() {
        return this.polygon;
    }

    public void setPolygon(Polygon polygon) {
        this.polygon = polygon;
    }

    public Integer getInclinedGimbalPitch() {
        return this.inclinedGimbalPitch;
    }

    public void setInclinedGimbalPitch(Integer num) {
        this.inclinedGimbalPitch = num;
    }

    public Float getInclinedFlightSpeed() {
        return this.inclinedFlightSpeed;
    }

    public void setInclinedFlightSpeed(Float f) {
        this.inclinedFlightSpeed = f;
    }

    public Float getHeightForTilt() {
        return this.heightForTilt;
    }

    public void setHeightForTilt(Float f) {
        this.heightForTilt = f;
    }

    public Float getRelativeHeight() {
        return this.relativeHeight;
    }

    public void setRelativeHeight(Float f) {
        this.relativeHeight = f;
    }

    public Integer getSingleLineEnable() {
        return this.singleLineEnable;
    }

    public void setSingleLineEnable(Integer num) {
        this.singleLineEnable = num;
    }

    public Float getCuttingDistance() {
        return this.cuttingDistance;
    }

    public void setCuttingDistance(Float f) {
        this.cuttingDistance = f;
    }

    public Integer getBoundaryOptimEnable() {
        return this.boundaryOptimEnable;
    }

    public void setBoundaryOptimEnable(Integer num) {
        this.boundaryOptimEnable = num;
    }

    public Integer getLeftExtend() {
        return this.leftExtend;
    }

    public void setLeftExtend(Integer num) {
        this.leftExtend = num;
    }

    public Integer getRightExtend() {
        return this.rightExtend;
    }

    public void setRightExtend(Integer num) {
        this.rightExtend = num;
    }

    public Integer getIncludeCenterEnable() {
        return this.includeCenterEnable;
    }

    public void setIncludeCenterEnable(Integer num) {
        this.includeCenterEnable = num;
    }

    public String getLineString() {
        return this.lineString;
    }

    public void setLineString(String str) {
        this.lineString = str;
    }

    public Integer getWaylineCount() {
        return this.waylineCount;
    }

    public void setWaylineCount(Integer num) {
        this.waylineCount = num;
    }

    public Float getWaylineWidth() {
        return this.waylineWidth;
    }

    public void setWaylineWidth(Float f) {
        this.waylineWidth = f;
    }

    public Integer getObservePointHeightMode() {
        return this.observePointHeightMode;
    }

    public void setObservePointHeightMode(Integer num) {
        this.observePointHeightMode = num;
    }

    public Integer getObservePointHeight() {
        return this.observePointHeight;
    }

    public void setObservePointHeight(Integer num) {
        this.observePointHeight = num;
    }

    public Integer getOffsetDistance() {
        return this.offsetDistance;
    }

    public void setOffsetDistance(Integer num) {
        this.offsetDistance = num;
    }

    public Integer getReferenceViewingHeight() {
        return this.referenceViewingHeight;
    }

    public void setReferenceViewingHeight(Integer num) {
        this.referenceViewingHeight = num;
    }

    public Integer getInspectionWidth() {
        return this.inspectionWidth;
    }

    public void setInspectionWidth(Integer num) {
        this.inspectionWidth = num;
    }

    public Integer getInspectionType() {
        return this.inspectionType;
    }

    public void setInspectionType(Integer num) {
        this.inspectionType = num;
    }
}
