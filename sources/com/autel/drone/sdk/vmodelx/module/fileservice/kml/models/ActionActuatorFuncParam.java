package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias("wpml:actionActuatorFuncParam")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/ActionActuatorFuncParam.class */
public class ActionActuatorFuncParam {

    @XStreamAlias("wpml:accurateFrameValid")
    private Integer accurateFrameValid;

    @XStreamAlias("wpml:actionInterval")
    private Integer actionInterval;

    @XStreamAlias("wpml:payloadPositionIndex")
    private Integer payloadPositionIndex;

    @XStreamAlias("wpml:fileSuffix")
    private String fileSuffix;

    @XStreamAlias("wpml:isPointFocus")
    private Integer isPointFocus;

    @XStreamAlias("wpml:focusX")
    private Float focusX;

    @XStreamAlias("wpml:focusY")
    private Float focusY;

    @XStreamAlias("wpml:focusRegionWidth")
    private Float focusRegionWidth;

    @XStreamAlias("wpml:focusRegionHeight")
    private Float focusRegionHeight;

    @XStreamAlias("wpml:focalLength")
    private Float focalLength;

    @XStreamAlias("wpml:directoryName")
    private String directoryName;

    @XStreamAlias("wpml:gimbalHeadingYawBase")
    private String gimbalHeadingYawBase;

    @XStreamAlias("wpml:gimbalRotateMode")
    private String gimbalRotateMode;

    @XStreamAlias("wpml:gimbalPitchRotateEnable")
    private Integer gimbalPitchRotateEnable;

    @XStreamAlias("wpml:gimbalPitchRotateAngle")
    private Float gimbalPitchRotateAngle;

    @XStreamAlias("wpml:targetAngle")
    private Float targetAngle;

    @XStreamAlias("wpml:imageWidth")
    private Float imageWidth;

    @XStreamAlias("wpml:imageHeight")
    private Float imageHeight;

    @XStreamAlias("wpml:AFPos")
    private Float AFPos;

    @XStreamAlias("wpml:gimbalPort")
    private Integer gimbalPort;

    @XStreamAlias("wpml:accurateCameraType")
    private Integer accurateCameraType;

    @XStreamAlias("wpml:accurateFilePath")
    private String accurateFilePath;

    @XStreamAlias("wpml:gimbalRollRotateEnable")
    private Integer gimbalRollRotateEnable;

    @XStreamAlias("wpml:gimbalRollRotateAngle")
    private Float gimbalRollRotateAngle;

    @XStreamAlias("wpml:gimbalYawRotateEnable")
    private Integer gimbalYawRotateEnable;

    @XStreamAlias("wpml:gimbalYawRotateAngle")
    private Float gimbalYawRotateAngle;

    @XStreamAlias("wpml:gimbalRotateTimeEnable")
    private Integer gimbalRotateTimeEnable;

    @XStreamAlias("wpml:gimbalRotateTime")
    private Float gimbalRotateTime;

    @XStreamAlias("wpml:aircraftHeading")
    private Float aircraftHeading;

    @XStreamAlias("wpml:aircraftPathMode")
    private String aircraftPathMode;

    @XStreamAlias("wpml:hoverTime")
    private Float hoverTime;

    @XStreamAlias("wpml:accurateFileSuffix")
    private String accurateFileSuffix;

    @XStreamAlias("wpml:accurateFileMD5")
    private String accurateFileMD5;

    @XStreamAlias("wpml:accurateFileSize")
    private Long accurateFileSize;

    public Integer getActionInterval() {
        return this.actionInterval;
    }

    public void setActionInterval(Integer num) {
        this.actionInterval = num;
    }

    public Integer getPayloadPositionIndex() {
        return this.payloadPositionIndex;
    }

    public void setPayloadPositionIndex(Integer num) {
        this.payloadPositionIndex = num;
    }

    public String getFileSuffix() {
        return this.fileSuffix;
    }

    public void setFileSuffix(String str) {
        this.fileSuffix = str;
    }

    public Integer getIsPointFocus() {
        return this.isPointFocus;
    }

    public void setIsPointFocus(Integer num) {
        this.isPointFocus = num;
    }

    public Float getFocusX() {
        return this.focusX;
    }

    public void setFocusX(Float f) {
        this.focusX = f;
    }

    public Float getFocusY() {
        return this.focusY;
    }

    public void setFocusY(Float f) {
        this.focusY = f;
    }

    public Float getFocusRegionWidth() {
        return this.focusRegionWidth;
    }

    public void setFocusRegionWidth(Float f) {
        this.focusRegionWidth = f;
    }

    public Float getFocusRegionHeight() {
        return this.focusRegionHeight;
    }

    public void setFocusRegionHeight(Float f) {
        this.focusRegionHeight = f;
    }

    public Float getFocalLength() {
        return this.focalLength;
    }

    public void setFocalLength(Float f) {
        this.focalLength = f;
    }

    public String getDirectoryName() {
        return this.directoryName;
    }

    public void setDirectoryName(String str) {
        this.directoryName = str;
    }

    public String getGimbalHeadingYawBase() {
        return this.gimbalHeadingYawBase;
    }

    public void setGimbalHeadingYawBase(String str) {
        this.gimbalHeadingYawBase = str;
    }

    public String getGimbalRotateMode() {
        return this.gimbalRotateMode;
    }

    public void setGimbalRotateMode(String str) {
        this.gimbalRotateMode = str;
    }

    public Integer getGimbalPitchRotateEnable() {
        return this.gimbalPitchRotateEnable;
    }

    public void setGimbalPitchRotateEnable(Integer num) {
        this.gimbalPitchRotateEnable = num;
    }

    public Float getGimbalPitchRotateAngle() {
        return this.gimbalPitchRotateAngle;
    }

    public void setGimbalPitchRotateAngle(Float f) {
        this.gimbalPitchRotateAngle = f;
    }

    public Integer getGimbalRollRotateEnable() {
        return this.gimbalRollRotateEnable;
    }

    public void setGimbalRollRotateEnable(Integer num) {
        this.gimbalRollRotateEnable = num;
    }

    public Float getGimbalRollRotateAngle() {
        return this.gimbalRollRotateAngle;
    }

    public void setGimbalRollRotateAngle(Float f) {
        this.gimbalRollRotateAngle = f;
    }

    public Integer getGimbalYawRotateEnable() {
        return this.gimbalYawRotateEnable;
    }

    public void setGimbalYawRotateEnable(Integer num) {
        this.gimbalYawRotateEnable = num;
    }

    public Float getGimbalYawRotateAngle() {
        return this.gimbalYawRotateAngle;
    }

    public void setGimbalYawRotateAngle(Float f) {
        this.gimbalYawRotateAngle = f;
    }

    public Integer getGimbalRotateTimeEnable() {
        return this.gimbalRotateTimeEnable;
    }

    public void setGimbalRotateTimeEnable(Integer num) {
        this.gimbalRotateTimeEnable = num;
    }

    public Float getGimbalRotateTime() {
        return this.gimbalRotateTime;
    }

    public void setGimbalRotateTime(Float f) {
        this.gimbalRotateTime = f;
    }

    public Float getAircraftHeading() {
        return this.aircraftHeading;
    }

    public void setAircraftHeading(Float f) {
        this.aircraftHeading = f;
    }

    public String getAircraftPathMode() {
        return this.aircraftPathMode;
    }

    public void setAircraftPathMode(String str) {
        this.aircraftPathMode = str;
    }

    public Float getHoverTime() {
        return this.hoverTime;
    }

    public void setHoverTime(Float f) {
        this.hoverTime = f;
    }

    public Integer getAccurateFrameValid() {
        return this.accurateFrameValid;
    }

    public void setAccurateFrameValid(Integer num) {
        this.accurateFrameValid = num;
    }
}
