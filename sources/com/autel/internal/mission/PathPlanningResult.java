package com.autel.internal.mission;

import com.autel.modelblib.lib.domain.model.map.data.AutelLatLng;
import com.autel.modelblib.lib.domain.model.map.data.DirectionLatLng;
import com.autel.sdk.mission.wp.PathResultMission;
import java.util.ArrayList;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/PathPlanningResult.class */
public class PathPlanningResult {
    private double[] whiteLineList;
    private double[] directionList;
    private double[] timeLengthList;
    private double optCourseAngle;
    private double flyLength;
    private double flyTime;
    private double pictNum;
    private double ignorePoints;
    private double area;
    private int errorCode;
    private List<AutelLatLng> whiteLatLngList;
    private List<DirectionLatLng> directionLatLngList;
    public PathResultMission mission;

    public PathPlanningResult() {
        this.whiteLatLngList = new ArrayList();
        this.directionLatLngList = new ArrayList();
    }

    public PathPlanningResult(double[] dArr, double[] dArr2, double[] dArr3, double d, double d2, double d3, double d4, double d5, double d6) {
        this.whiteLatLngList = new ArrayList();
        this.directionLatLngList = new ArrayList();
        this.whiteLineList = dArr;
        this.directionList = dArr2;
        this.timeLengthList = dArr3;
        this.optCourseAngle = d;
        this.flyLength = d2;
        this.flyTime = d3;
        this.pictNum = d4;
        this.ignorePoints = d5;
        this.area = d6;
        this.whiteLatLngList = new ArrayList();
    }

    public void setWhiteLineList(double[] dArr) {
        this.whiteLineList = dArr;
    }

    public void setDirectionList(double[] dArr) {
        this.directionList = dArr;
    }

    public void setTimeLengthList(double[] dArr) {
        this.timeLengthList = dArr;
    }

    public void setOptCourseAngle(double d) {
        this.optCourseAngle = d;
    }

    public void setFlyLength(double d) {
        this.flyLength = d;
    }

    public void setFlyTime(double d) {
        this.flyTime = d;
    }

    public void setPictNum(double d) {
        this.pictNum = d;
    }

    public void setIgnorePoints(double d) {
        this.ignorePoints = d;
    }

    public void setArea(double d) {
        this.area = d;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setWhiteLatLngList(List<AutelLatLng> list) {
        this.whiteLatLngList = list;
    }

    public void setDirectionLatLngList(List<DirectionLatLng> list) {
        this.directionLatLngList = list;
    }

    public double getOptCourseAngle() {
        return this.optCourseAngle;
    }

    public double getFlyLength() {
        return this.flyLength;
    }

    public double getFlyTime() {
        return this.flyTime;
    }

    public double getPictNum() {
        return this.pictNum;
    }

    public double getIgnorePoints() {
        return this.ignorePoints;
    }

    public double getArea() {
        return this.area;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public List<AutelLatLng> getWhiteLatLngList() {
        double[] dArr;
        this.whiteLatLngList.clear();
        PathResultMission pathResultMission = this.mission;
        double[] latlng = (pathResultMission == null || (dArr = pathResultMission.Pts4PlotLLA) == null || dArr.length <= 0) ? this.whiteLineList : pathResultMission.toLatlng();
        if (latlng != null) {
            int length = latlng.length;
            int i = 0;
            while (i < length) {
                double[] dArr2 = latlng;
                int i2 = i;
                int i3 = i2 + 1;
                double d = dArr2[i2];
                int i4 = i3 + 1;
                double d2 = dArr2[i3];
                i = i4 + 1;
                double d3 = dArr2[i4];
                if (!Double.isNaN(d) && !Double.isNaN(d2)) {
                    this.whiteLatLngList.add(new AutelLatLng(d, d2, (float) d3));
                }
            }
        }
        return this.whiteLatLngList;
    }

    public List<DirectionLatLng> getDirectionLatLngList() {
        this.directionLatLngList.clear();
        double[] dArr = this.directionList;
        if (dArr != null) {
            int length = dArr.length;
            int i = 0;
            while (i < length) {
                double[] dArr2 = this.directionList;
                int i2 = i;
                int i3 = i2 + 1;
                double d = dArr2[i2];
                double d2 = dArr2[i3];
                int i4 = i3 + 1 + 1;
                double d3 = dArr2[i4];
                if (!Double.isNaN(d) && !Double.isNaN(d2)) {
                    this.directionLatLngList.add(new DirectionLatLng(d, d2, d3));
                }
                i = i4 + 1;
            }
        }
        return this.directionLatLngList;
    }

    public double[] getPointLengthList() {
        double[] dArr = this.timeLengthList;
        if (dArr.length < 6) {
            return new double[0];
        }
        int length = (dArr.length / 2) - 2;
        double[] dArr2 = new double[length];
        int i = 0;
        while (i < length) {
            int i2 = i;
            int i3 = i + 1;
            i = i3;
            dArr2[i2] = this.timeLengthList[i3 * 2];
        }
        return dArr2;
    }

    public double[] getPointTimeList() {
        double[] dArr = this.timeLengthList;
        if (dArr.length < 6) {
            return new double[0];
        }
        int length = (dArr.length / 2) - 2;
        double[] dArr2 = new double[length];
        int i = 0;
        while (i < length) {
            int i2 = i;
            int i3 = i + 1;
            i = i3;
            dArr2[i2] = this.timeLengthList[(i3 * 2) + 1];
        }
        return dArr2;
    }
}
