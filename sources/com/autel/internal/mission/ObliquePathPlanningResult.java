package com.autel.internal.mission;

import android.util.Pair;
import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;
import com.autel.sdk.mission.wp.ObliqueResultMission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/ObliquePathPlanningResult.class */
public class ObliquePathPlanningResult {
    private double[] whiteLineList;
    private double[] whiteLineList1;
    private double[] whiteLineList2;
    private double[] whiteLineList3;
    private double[] whiteLineList4;
    private double[] directionList;
    private double[] directionList1;
    private double[] directionList2;
    private double[] directionList3;
    private double[] directionList4;
    private double[] timeLengthList;
    private double[] timeLengthList1;
    private double[] timeLengthList2;
    private double[] timeLengthList3;
    private double[] timeLengthList4;
    private double optCourseAngle;
    private double optCourseAngle1;
    private double optCourseAngle2;
    private double optCourseAngle3;
    private double optCourseAngle4;
    private double flyLength;
    private double flyLength1;
    private double flyLength2;
    private double flyLength3;
    private double flyLength4;
    private double flyTime;
    private double flyTime1;
    private double flyTime2;
    private double flyTime3;
    private double flyTime4;
    private double pictNum;
    private double pictNum1;
    private double pictNum2;
    private double pictNum3;
    private double pictNum4;
    private double ignorePoints;
    private double ignorePoints1;
    private double ignorePoints2;
    private double ignorePoints3;
    private double ignorePoints4;
    private double area;
    private double area1;
    private double area2;
    private double area3;
    private double area4;
    private double direction;
    private double direction1;
    private double direction2;
    private double direction3;
    private double direction4;
    private int errorCode;
    private List<PathPlanningResult> mPathPlanningResultList = new ArrayList();
    public ObliqueResultMission mission;
    private double[] pointLengthList;
    private double[] pointLengthList1;
    private double[] pointLengthList2;
    private double[] pointLengthList3;
    private double[] pointLengthList4;
    private double[] pointTimeList;
    private double[] pointTimeList1;
    private double[] pointTimeList2;
    private double[] pointTimeList3;
    private double[] pointTimeList4;

    private Pair<Double, double[]> formatPointAndLength(double[] dArr, double d, int i) {
        int length = dArr.length / 2;
        if (dArr.length < 6) {
            return new Pair<>(Double.valueOf(d), new double[0]);
        }
        int i2 = length - 2;
        double[] dArr2 = new double[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3;
            int i5 = i3 + 1;
            i3 = i5;
            dArr2[i4] = d + dArr[(i5 * 2) + i];
        }
        if (i2 > 0) {
            d = dArr2[i2 - 1];
        }
        return new Pair<>(Double.valueOf(d), dArr2);
    }

    public void init() {
        ArrayList arrayList = new ArrayList();
        ObliqueResultMission obliqueResultMission = this.mission;
        if (obliqueResultMission != null) {
            arrayList.add(new PathPlanningResult(obliqueResultMission.FP_Info.toLatlng(), this.directionList, this.timeLengthList, this.optCourseAngle, this.flyLength, this.flyTime, this.pictNum, this.ignorePoints, this.area));
            arrayList.add(new PathPlanningResult(this.mission.FP_Info1.toLatlng(), this.directionList1, this.timeLengthList1, this.optCourseAngle1, this.flyLength1, this.flyTime1, this.pictNum1, this.ignorePoints1, this.area1));
            arrayList.add(new PathPlanningResult(this.mission.FP_Info2.toLatlng(), this.directionList2, this.timeLengthList2, this.optCourseAngle2, this.flyLength2, this.flyTime2, this.pictNum2, this.ignorePoints2, this.area2));
            arrayList.add(new PathPlanningResult(this.mission.FP_Info3.toLatlng(), this.directionList3, this.timeLengthList3, this.optCourseAngle3, this.flyLength3, this.flyTime3, this.pictNum3, this.ignorePoints3, this.area3));
            arrayList.add(new PathPlanningResult(this.mission.FP_Info4.toLatlng(), this.directionList4, this.timeLengthList4, this.optCourseAngle4, this.flyLength4, this.flyTime4, this.pictNum4, this.ignorePoints4, this.area4));
        } else {
            arrayList.add(new PathPlanningResult(this.whiteLineList, this.directionList, this.timeLengthList, this.optCourseAngle, this.flyLength, this.flyTime, this.pictNum, this.ignorePoints, this.area));
            arrayList.add(new PathPlanningResult(this.whiteLineList1, this.directionList1, this.timeLengthList1, this.optCourseAngle1, this.flyLength1, this.flyTime1, this.pictNum1, this.ignorePoints1, this.area1));
            arrayList.add(new PathPlanningResult(this.whiteLineList2, this.directionList2, this.timeLengthList2, this.optCourseAngle2, this.flyLength2, this.flyTime2, this.pictNum2, this.ignorePoints2, this.area2));
            arrayList.add(new PathPlanningResult(this.whiteLineList3, this.directionList3, this.timeLengthList3, this.optCourseAngle3, this.flyLength3, this.flyTime3, this.pictNum3, this.ignorePoints3, this.area3));
            arrayList.add(new PathPlanningResult(this.whiteLineList4, this.directionList4, this.timeLengthList4, this.optCourseAngle4, this.flyLength4, this.flyTime4, this.pictNum4, this.ignorePoints4, this.area4));
        }
        this.mPathPlanningResultList = new ArrayList(arrayList);
    }

    public List<PathPlanningResult> getPathPlanningResultList() {
        return this.mPathPlanningResultList;
    }

    public double[] getAllPointLengthList() {
        double[] dArr = this.pointLengthList;
        double[] dArr2 = new double[dArr.length + this.pointLengthList1.length + this.pointLengthList2.length + this.pointLengthList3.length + this.pointLengthList4.length];
        System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
        double[] dArr3 = this.pointLengthList1;
        System.arraycopy(dArr3, 0, dArr2, this.pointLengthList.length, dArr3.length);
        double[] dArr4 = this.pointLengthList2;
        System.arraycopy(dArr4, 0, dArr2, this.pointLengthList.length + this.pointLengthList1.length, dArr4.length);
        double[] dArr5 = this.pointLengthList3;
        System.arraycopy(dArr5, 0, dArr2, this.pointLengthList.length + this.pointLengthList1.length + this.pointLengthList2.length, dArr5.length);
        double[] dArr6 = this.pointLengthList4;
        System.arraycopy(dArr6, 0, dArr2, this.pointLengthList.length + this.pointLengthList1.length + this.pointLengthList2.length + this.pointLengthList3.length, dArr6.length);
        return dArr2;
    }

    public double[] getAllPointTimeList() {
        double[] dArr = this.pointTimeList;
        double[] dArr2 = new double[dArr.length + this.pointTimeList1.length + this.pointTimeList2.length + this.pointTimeList3.length + this.pointTimeList4.length];
        System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
        double[] dArr3 = this.pointTimeList1;
        System.arraycopy(dArr3, 0, dArr2, this.pointTimeList.length, dArr3.length);
        double[] dArr4 = this.pointTimeList2;
        System.arraycopy(dArr4, 0, dArr2, this.pointTimeList.length + this.pointTimeList1.length, dArr4.length);
        double[] dArr5 = this.pointTimeList3;
        System.arraycopy(dArr5, 0, dArr2, this.pointTimeList.length + this.pointTimeList1.length + this.pointTimeList2.length, dArr5.length);
        double[] dArr6 = this.pointTimeList4;
        System.arraycopy(dArr6, 0, dArr2, this.pointTimeList.length + this.pointTimeList1.length + this.pointTimeList2.length + this.pointTimeList3.length, dArr6.length);
        return dArr2;
    }

    public double[] getWhiteLineList() {
        return this.whiteLineList;
    }

    public double[] getWhiteLineList1() {
        return this.whiteLineList1;
    }

    public double[] getWhiteLineList2() {
        return this.whiteLineList2;
    }

    public double[] getWhiteLineList3() {
        return this.whiteLineList3;
    }

    public double[] getWhiteLineList4() {
        return this.whiteLineList4;
    }

    public double[] getDirectionList() {
        return this.directionList;
    }

    public double[] getDirectionList1() {
        return this.directionList1;
    }

    public double[] getDirectionList2() {
        return this.directionList2;
    }

    public double[] getDirectionList3() {
        return this.directionList3;
    }

    public double[] getDirectionList4() {
        return this.directionList4;
    }

    public double[] getTimeLengthList() {
        return this.timeLengthList;
    }

    public double[] getTimeLengthList1() {
        return this.timeLengthList1;
    }

    public double[] getTimeLengthList2() {
        return this.timeLengthList2;
    }

    public double[] getTimeLengthList3() {
        return this.timeLengthList3;
    }

    public double[] getTimeLengthList4() {
        return this.timeLengthList4;
    }

    public double getOptCourseAngle() {
        return this.optCourseAngle;
    }

    public double getOptCourseAngle1() {
        return this.optCourseAngle1;
    }

    public double getOptCourseAngle2() {
        return this.optCourseAngle2;
    }

    public double getOptCourseAngle3() {
        return this.optCourseAngle3;
    }

    public double getOptCourseAngle4() {
        return this.optCourseAngle4;
    }

    public double getFlyLength() {
        return this.flyLength;
    }

    public double getFlyLength1() {
        return this.flyLength1;
    }

    public double getFlyLength2() {
        return this.flyLength2;
    }

    public double getFlyLength3() {
        return this.flyLength3;
    }

    public double getFlyLength4() {
        return this.flyLength4;
    }

    public double getFlyTime() {
        return this.flyTime;
    }

    public double getFlyTime1() {
        return this.flyTime1;
    }

    public double getFlyTime2() {
        return this.flyTime2;
    }

    public double getFlyTime3() {
        return this.flyTime3;
    }

    public double getFlyTime4() {
        return this.flyTime4;
    }

    public double getPictNum() {
        return this.pictNum;
    }

    public double getPictNum1() {
        return this.pictNum1;
    }

    public double getPictNum2() {
        return this.pictNum2;
    }

    public double getPictNum3() {
        return this.pictNum3;
    }

    public double getPictNum4() {
        return this.pictNum4;
    }

    public double getIgnorePoints() {
        return this.ignorePoints;
    }

    public double getIgnorePoints1() {
        return this.ignorePoints1;
    }

    public double getIgnorePoints2() {
        return this.ignorePoints2;
    }

    public double getIgnorePoints3() {
        return this.ignorePoints3;
    }

    public double getIgnorePoints4() {
        return this.ignorePoints4;
    }

    public double getArea() {
        return this.area;
    }

    public double getArea1() {
        return this.area1 / 100.0d;
    }

    public double getArea2() {
        return this.area2 / 100.0d;
    }

    public double getArea3() {
        return this.area3 / 100.0d;
    }

    public double getArea4() {
        return this.area4 / 100.0d;
    }

    public double getDirection() {
        return this.direction;
    }

    public double getDirection1() {
        return this.direction1;
    }

    public double getDirection2() {
        return this.direction2;
    }

    public double getDirection3() {
        return this.direction3;
    }

    public double getDirection4() {
        return this.direction4;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public double getTotalFlyTime() {
        return this.flyTime + this.flyTime1 + this.flyTime2 + this.flyTime3 + this.flyTime4;
    }

    public double getTotalFlyLength() {
        return this.flyLength + this.flyLength1 + this.flyLength2 + this.flyLength3 + this.flyLength4;
    }

    public double getTotalPictNum() {
        return this.pictNum + this.pictNum1 + this.pictNum2 + this.pictNum3 + this.pictNum4;
    }

    public void formatPointLengthAndTime() {
        Pair<Double, double[]> pointAndLength = formatPointAndLength(this.timeLengthList, 0.0d, 0);
        this.pointLengthList = (double[]) pointAndLength.second;
        Pair<Double, double[]> pointAndLength2 = formatPointAndLength(this.timeLengthList1, ((Double) pointAndLength.first).doubleValue(), 0);
        this.pointLengthList1 = (double[]) pointAndLength2.second;
        Pair<Double, double[]> pointAndLength3 = formatPointAndLength(this.timeLengthList2, ((Double) pointAndLength2.first).doubleValue(), 0);
        this.pointLengthList2 = (double[]) pointAndLength3.second;
        Pair<Double, double[]> pointAndLength4 = formatPointAndLength(this.timeLengthList3, ((Double) pointAndLength3.first).doubleValue(), 0);
        this.pointLengthList3 = (double[]) pointAndLength4.second;
        Pair<Double, double[]> pointAndLength5 = formatPointAndLength(this.timeLengthList4, ((Double) pointAndLength4.first).doubleValue(), 0);
        this.pointLengthList4 = (double[]) pointAndLength5.second;
        ((Double) pointAndLength5.first).doubleValue();
        Pair<Double, double[]> pointAndLength6 = formatPointAndLength(this.timeLengthList, 0.0d, 1);
        this.pointTimeList = (double[]) pointAndLength6.second;
        Pair<Double, double[]> pointAndLength7 = formatPointAndLength(this.timeLengthList1, ((Double) pointAndLength6.first).doubleValue(), 1);
        this.pointTimeList1 = (double[]) pointAndLength7.second;
        Pair<Double, double[]> pointAndLength8 = formatPointAndLength(this.timeLengthList2, ((Double) pointAndLength7.first).doubleValue(), 1);
        this.pointTimeList2 = (double[]) pointAndLength8.second;
        Pair<Double, double[]> pointAndLength9 = formatPointAndLength(this.timeLengthList3, ((Double) pointAndLength8.first).doubleValue(), 1);
        this.pointTimeList3 = (double[]) pointAndLength9.second;
        Pair<Double, double[]> pointAndLength10 = formatPointAndLength(this.timeLengthList4, ((Double) pointAndLength9.first).doubleValue(), 1);
        this.pointTimeList4 = (double[]) pointAndLength10.second;
        ((Double) pointAndLength10.first).doubleValue();
    }

    public double[] getPointLengthList() {
        return this.pointLengthList;
    }

    public void setPointLengthList(double[] dArr) {
        this.pointLengthList = dArr;
    }

    public double[] getPointLengthList1() {
        return this.pointLengthList1;
    }

    public void setPointLengthList1(double[] dArr) {
        this.pointLengthList1 = dArr;
    }

    public double[] getPointLengthList2() {
        return this.pointLengthList2;
    }

    public void setPointLengthList2(double[] dArr) {
        this.pointLengthList2 = dArr;
    }

    public double[] getPointLengthList3() {
        return this.pointLengthList3;
    }

    public void setPointLengthList3(double[] dArr) {
        this.pointLengthList3 = dArr;
    }

    public double[] getPointLengthList4() {
        return this.pointLengthList4;
    }

    public void setPointLengthList4(double[] dArr) {
        this.pointLengthList4 = dArr;
    }

    public double[] getPointTimeList() {
        return this.pointTimeList;
    }

    public void setPointTimeList(double[] dArr) {
        this.pointTimeList = dArr;
    }

    public double[] getPointTimeList1() {
        return this.pointTimeList1;
    }

    public void setPointTimeList1(double[] dArr) {
        this.pointTimeList1 = dArr;
    }

    public double[] getPointTimeList2() {
        return this.pointTimeList2;
    }

    public void setPointTimeList2(double[] dArr) {
        this.pointTimeList2 = dArr;
    }

    public double[] getPointTimeList3() {
        return this.pointTimeList3;
    }

    public void setPointTimeList3(double[] dArr) {
        this.pointTimeList3 = dArr;
    }

    public double[] getPointTimeList4() {
        return this.pointTimeList4;
    }

    public void setPointTimeList4(double[] dArr) {
        this.pointTimeList4 = dArr;
    }

    public String toString() {
        return c1.a(this.pointTimeList3, c1.a(this.pointTimeList2, c1.a(this.pointTimeList1, c1.a(this.pointTimeList, c1.a(this.pointLengthList4, c1.a(this.pointLengthList3, c1.a(this.pointLengthList2, c1.a(this.pointLengthList1, c1.a(this.pointLengthList, c1.a(this.timeLengthList4, c1.a(this.timeLengthList3, c1.a(this.timeLengthList2, c1.a(this.timeLengthList1, c1.a(this.timeLengthList, c1.a(this.directionList4, c1.a(this.directionList3, c1.a(this.directionList2, c1.a(this.directionList1, c1.a(this.directionList, c1.a(this.whiteLineList4, c1.a(this.whiteLineList3, c1.a(this.whiteLineList2, c1.a(this.whiteLineList1, c1.a(this.whiteLineList, p0.a("ObliquePathPlanningResult{whiteLineList="), ", whiteLineList1="), ", whiteLineList2="), ", whiteLineList3="), ", whiteLineList4="), ", directionList="), ", directionList1="), ", directionList2="), ", directionList3="), ", directionList4="), ", timeLengthList="), ", timeLengthList1="), ", timeLengthList2="), ", timeLengthList3="), ", timeLengthList4="), ", optCourseAngle=").append(this.optCourseAngle).append(", optCourseAngle1=").append(this.optCourseAngle1).append(", optCourseAngle2=").append(this.optCourseAngle2).append(", optCourseAngle3=").append(this.optCourseAngle3).append(", optCourseAngle4=").append(this.optCourseAngle4).append(", flyLength=").append(this.flyLength).append(", flyLength1=").append(this.flyLength1).append(", flyLength2=").append(this.flyLength2).append(", flyLength3=").append(this.flyLength3).append(", flyLength4=").append(this.flyLength4).append(", flyTime=").append(this.flyTime).append(", flyTime1=").append(this.flyTime1).append(", flyTime2=").append(this.flyTime2).append(", flyTime3=").append(this.flyTime3).append(", flyTime4=").append(this.flyTime4).append(", pictNum=").append(this.pictNum).append(", pictNum1=").append(this.pictNum1).append(", pictNum2=").append(this.pictNum2).append(", pictNum3=").append(this.pictNum3).append(", pictNum4=").append(this.pictNum4).append(", ignorePoints=").append(this.ignorePoints).append(", ignorePoints1=").append(this.ignorePoints1).append(", ignorePoints2=").append(this.ignorePoints2).append(", ignorePoints3=").append(this.ignorePoints3).append(", ignorePoints4=").append(this.ignorePoints4).append(", area=").append(this.area).append(", area1=").append(this.area1).append(", area2=").append(this.area2).append(", area3=").append(this.area3).append(", area4=").append(this.area4).append(", direction=").append(this.direction).append(", direction1=").append(this.direction1).append(", direction2=").append(this.direction2).append(", direction3=").append(this.direction3).append(", direction4=").append(this.direction4).append(", errorCode=").append(this.errorCode).append(", mPathPlanningResultList=").append(this.mPathPlanningResultList).append(", pointLengthList="), ", pointLengthList1="), ", pointLengthList2="), ", pointLengthList3="), ", pointLengthList4="), ", pointTimeList="), ", pointTimeList1="), ", pointTimeList2="), ", pointTimeList3="), ", pointTimeList4=").append(Arrays.toString(this.pointTimeList4)).append('}').toString();
    }
}
