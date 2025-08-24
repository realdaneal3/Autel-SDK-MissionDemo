package com.autel.drone.sdk.algor;

import android.text.TextUtils;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.algor.bean.ObliqueMission;
import com.autel.drone.sdk.algor.bean.PolyLineMission;
import com.autel.drone.sdk.algor.bean.PolygonMission;
import com.autel.drone.sdk.algor.utils.AirLineUtil;
import com.autel.drone.sdk.libbase.callback.CallbackWithParam;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.libbase.error.IAutelCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.internal.mission.MissionInfoJNI;
import com.autel.internal.mission.NativeHelper;
import com.autel.internal.mission.ObliquePathPlanningResult;
import com.autel.internal.mission.PathPlanningResult;
import com.autel.internal.mission.PolyLineResult;
import com.autel.modelblib.lib.domain.model.noFlyZone.AuthAreaBean;
import com.autel.modelblib.lib.domain.model.noFlyZone.NoFlyAreaBaseBean;
import com.autel.sdk.mission.wp.PathMission;
import com.autel.sdk.mission.wp.PathResultMission;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/AlgorithmManager.class */
public class AlgorithmManager {
    private static final String TAG = "AlgorithmFactory";
    private final Gson gson = new Gson();

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/AlgorithmManager$FactoryHolder.class */
    public static class FactoryHolder {
        public static final AlgorithmManager instance = new AlgorithmManager();
    }

    private AlgorithmManager() {
    }

    public static AlgorithmManager getInstance() {
        return FactoryHolder.instance;
    }

    private static int checkAndMkDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File parentFile = new File(str).getParentFile();
        if (parentFile == null) {
            return -2;
        }
        try {
            if (parentFile.exists()) {
                return 0;
            }
            return !parentFile.mkdir() ? -2 : 0;
        } catch (Exception unused) {
            SDKLog.i(TAG, "create mission file dir error " + str);
            return -3;
        }
    }

    private int getInnerType(AutelStatusCode autelStatusCode) {
        return AutelStatusCode.Companion.getInnerCode(autelStatusCode);
    }

    public PathResultMission getWaypointPath(PathMission pathMission) {
        return NativeHelper.getWaypointPath(pathMission);
    }

    public PathPlanningResult getMappingMissionPath(PolygonMission polygonMission) {
        double sideScanWidth = AirLineUtil.getSideScanWidth(polygonMission.height, polygonMission.hFov);
        double courseScanWidth = AirLineUtil.getCourseScanWidth(polygonMission.height, polygonMission.vFov);
        int[] iArr = {0, polygonMission.getDoubleGrid()};
        AirLineUtil.ensureHome(polygonMission);
        SDKLog.d(TAG, "sideWidth=" + sideScanWidth + ",courseWidth=" + courseScanWidth + "," + polygonMission);
        double[] dArr = polygonMission.droneLLA;
        double[] dArr2 = polygonMission.homeLLA;
        double[] dArr3 = polygonMission.vertexs;
        double d = polygonMission.speed;
        float f = polygonMission.height;
        return NativeHelper.getMappingMissionPath(dArr, dArr2, dArr3, d, f - r9, polygonMission.RelativeH, polygonMission.getSideRate(), polygonMission.getCourseRate(), polygonMission.getUserDefineAngle(), polygonMission.courseAngle, sideScanWidth, courseScanWidth, polygonMission.finishAction, iArr, polygonMission.getAltOptim(), polygonMission.photoAngle, polygonMission.getREnable(), polygonMission.gimbalPitch, -((int) polygonMission.getUserEnlargeL()));
    }

    public ObliquePathPlanningResult getObliqueMappingPath(ObliqueMission obliqueMission) {
        double sideScanWidth = AirLineUtil.getSideScanWidth(obliqueMission.height, obliqueMission.hFov);
        double courseScanWidth = AirLineUtil.getCourseScanWidth(obliqueMission.height, obliqueMission.vFov);
        double sideScanWidth2 = AirLineUtil.getSideScanWidth(obliqueMission.tiltHeight, obliqueMission.hFov);
        double courseScanWidth2 = AirLineUtil.getCourseScanWidth(obliqueMission.tiltHeight, obliqueMission.vFov);
        int[] iArr = {0, obliqueMission.getDoubleGrid()};
        AirLineUtil.ensureHome(obliqueMission);
        SDKLog.d(TAG, "sizeWidth=" + sideScanWidth + ",courseWidth=" + courseScanWidth + ",tiltSideWidth=" + sideScanWidth2 + ",tiltCourseWidth=" + courseScanWidth2 + "," + obliqueMission);
        double[] dArr = obliqueMission.droneLLA;
        double[] dArr2 = obliqueMission.homeLLA;
        double[] dArr3 = obliqueMission.vertexs;
        double d = obliqueMission.speed;
        float f = obliqueMission.height;
        return NativeHelper.getObliqueMappingPath(dArr, dArr2, dArr3, d, f - r11, obliqueMission.RelativeH, obliqueMission.getSideRate(), obliqueMission.getCourseRate(), obliqueMission.getUserDefineAngle(), obliqueMission.courseAngle, sideScanWidth, courseScanWidth, 90.0d, 0.0d, 0.0d, obliqueMission.tiltSpeed, obliqueMission.tiltHeight - obliqueMission.RelativeH, obliqueMission.getTiltSideRate(), obliqueMission.getTiltCourseRate(), 1.0d, 0.0d, sideScanWidth2, courseScanWidth2, obliqueMission.tiltGimbalPitch, 0.0d, 0.0d, obliqueMission.finishAction, iArr, obliqueMission.getREnable() == 1);
    }

    public PolyLineResult getPolyLineMissionPath(PolyLineMission polyLineMission) {
        return NativeHelper.getPolyLineMissionPath(polyLineMission.getAnchorLLA_in(), polyLineMission.getHomeLLA(), polyLineMission.getUAVFlyAlt(), polyLineMission.getUAVFlyVel(), polyLineMission.getAnchor_num_input(), polyLineMission.getScan_mode(), polyLineMission.getCut_interval(), polyLineMission.getWidth_left(), polyLineMission.getWidth_right(), polyLineMission.getWidthSide(), polyLineMission.getOverlapSide(), polyLineMission.getCoverEdge(), polyLineMission.getEdgeImgImprove(), polyLineMission.getLeftSameRight(), polyLineMission.getWidthHead(), polyLineMission.getOverlapHead(), polyLineMission.getCenterLine(), polyLineMission.getAltOptim());
    }

    public int writeMissionFile(String str, MissionInfoJNI missionInfoJNI) {
        return NativeHelper.writeMissionFile(str, missionInfoJNI);
    }

    public void writeMissionFile(String str, MissionInfoJNI missionInfoJNI, CallbackWithParam<String> callbackWithParam) {
        new Thread(() -> {
            checkAndMkDir(str);
            int iWriteMissionFile = NativeHelper.writeMissionFile(str, missionInfoJNI);
            AutelStatusCode autelStatusCode = AutelStatusCode.FILE_GEN_SUCCESS;
            IAutelCode iAutelCode = autelStatusCode;
            if (iWriteMissionFile != getInnerType(autelStatusCode)) {
                AutelStatusCode autelStatusCode2 = AutelStatusCode.FILE_GEN_FAILED_PATH_EMPTY;
                iAutelCode = autelStatusCode2;
                if (iWriteMissionFile != getInnerType(autelStatusCode2)) {
                    AutelStatusCode autelStatusCode3 = AutelStatusCode.FILE_GEN_FAILED_CREATE_DIR_FAILED;
                    iAutelCode = autelStatusCode3;
                    if (iWriteMissionFile != getInnerType(autelStatusCode3)) {
                        AutelStatusCode autelStatusCode4 = AutelStatusCode.FILE_GEN_FAILED_CREATE_DIR_ERROR;
                        iAutelCode = autelStatusCode4;
                        if (iWriteMissionFile != getInnerType(autelStatusCode4)) {
                            AutelStatusCode autelStatusCode5 = AutelStatusCode.FILE_GEN_FAILED_WAYPOINT_EMPTY;
                            if (iWriteMissionFile == getInnerType(autelStatusCode5)) {
                                callbackWithParam.onResult(autelStatusCode5, str);
                                return;
                            } else {
                                callbackWithParam.onResult(AutelStatusCode.FILE_GEN_UNKNOWN, str);
                                return;
                            }
                        }
                    }
                }
            }
            callbackWithParam.onResult(iAutelCode, str);
        }).start();
    }

    public void writeMissionFile(MissionInfoJNI missionInfoJNI, CallbackWithParam<String> callbackWithParam) {
        writeMissionFile(p0.a("data/data/com.autel.enterprise/files/waypoint_mission/").append(missionInfoJNI.GUID).toString(), missionInfoJNI, callbackWithParam);
    }

    public void writeNfzFile(String str, NoFlyAreaBaseBean noFlyAreaBaseBean, String str2) {
        NativeHelper.writeNfzFile(str, this.gson.toJson(noFlyAreaBaseBean), str2);
    }

    public boolean writeAuthNfzFile(String str, ArrayList<AuthAreaBean> arrayList, String str2) {
        return NativeHelper.writeAuthNfzFile(str, arrayList, str2);
    }
}
