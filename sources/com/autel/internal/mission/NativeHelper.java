package com.autel.internal.mission;

import com.autel.modelblib.lib.domain.model.noFlyZone.AuthAreaBean;
import com.autel.sdk.mission.wp.PathMission;
import com.autel.sdk.mission.wp.PathResultMission;
import java.util.ArrayList;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/NativeHelper.class */
public class NativeHelper {
    public static native PathPlanningResult getMappingMissionPath(double[] dArr, double[] dArr2, double[] dArr3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, int[] iArr, int i2, int i3, int i4, double d10, int i5);

    public static native ObliquePathPlanningResult getObliqueMappingPath(double[] dArr, double[] dArr2, double[] dArr3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20, double d21, double d22, double d23, int i, int[] iArr, boolean z);

    public static native PolyLineResult getPolyLineMissionPath(double[] dArr, double[] dArr2, float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7, int i3, int i4, int i5, float f8, float f9, float f10, float f11);

    public static native void writeNfzFile(String str, String str2, String str3);

    public static native boolean writeAuthNfzFile(String str, ArrayList<AuthAreaBean> arrayList, String str2);

    public static native ArrayList<AuthAreaBean> readAuthNfzFile(String str);

    public static native PathResultMission getWaypointPath(PathMission pathMission);

    public static native int writeMissionFile(String str, MissionInfoJNI missionInfoJNI);

    public static native ArrayList<Object> readGeoFenceFile(String str);

    static {
        System.loadLibrary("mappingplaning-lib");
    }
}
