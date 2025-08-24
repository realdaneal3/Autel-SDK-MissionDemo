package com.autel.drone.sdk.algor.utils;

import com.autel.drone.sdk.algor.bean.MissionFinishActionType;
import com.autel.drone.sdk.algor.bean.PolygonMission;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/utils/AirLineUtil.class */
public class AirLineUtil {
    public static float getSideScanWidth(float f, float f2) {
        return (float) (Math.tan((f2 * 3.141592653589793d) / 360.0d) * f * 2.0f);
    }

    public static float getCourseScanWidth(float f, float f2) {
        return (float) (Math.tan((f2 * 3.141592653589793d) / 360.0d) * f * 2.0f);
    }

    public static void ensureHome(PolygonMission polygonMission) {
        if (polygonMission.droneLLA == null) {
            polygonMission.droneLLA = copyPoint(polygonMission.vertexs, 0);
        }
        if (polygonMission.finishAction == MissionFinishActionType.HOVER.getValue()) {
            polygonMission.homeLLA = copyPoint(polygonMission.vertexs, -3);
        } else if (polygonMission.homeLLA == null) {
            polygonMission.homeLLA = polygonMission.droneLLA;
        }
    }

    private static double[] copyPoint(double[] dArr, int i) {
        double[] dArr2 = new double[3];
        if (dArr == null || dArr.length <= i) {
            return dArr2;
        }
        if (i < 0) {
            i = dArr.length + i;
        }
        int iMin = Math.min(Math.max(i, 0) + 3, dArr.length);
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i >= iMin) {
                return dArr2;
            }
            dArr2[i3] = dArr[i];
            i++;
            i2 = i3 + 1;
        }
    }
}
