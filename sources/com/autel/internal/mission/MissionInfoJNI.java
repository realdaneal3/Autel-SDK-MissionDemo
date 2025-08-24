package com.autel.internal.mission;

import com.autel.base.proguard.p0;
import com.autel.sdk.mission.wp.CameraActionJNI;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/MissionInfoJNI.class */
public class MissionInfoJNI {
    public int Mission_ID;
    public int Altitude_type;
    public int Mission_type;
    public int Finish_Action;
    public int RC_Lost_Action;

    @Deprecated
    public int POI_Num;
    public int Min_OA_Dist;
    public int Waypoint_Num;
    public int Obstacle_Mode;
    public int Gride_Enable_Mapping;
    public float VFOV_Mapping;
    public float Yaw_Ref_Mapping;
    public int Overlap_Mapping;
    public float Gimbal_Pitch_Mapping;
    public int Mission_Time;
    public int Mission_Length;
    public long GUID;
    public int[] reserved = new int[2];
    public CameraActionJNI Action_Default = new CameraActionJNI();
    public WaypointInfoJNI[] Waypoints = new WaypointInfoJNI[0];

    public String toString() {
        return p0.a("MissionInfoJNI{Mission_ID=").append(this.Mission_ID).append(", Altitude_type=").append(this.Altitude_type).append(", Mission_type=").append(this.Mission_type).append(", Finish_Action=").append(this.Finish_Action).append(", RC_Lost_Action=").append(this.RC_Lost_Action).append(", POI_Num=").append(this.POI_Num).append(", Min_OA_Dist=").append(this.Min_OA_Dist).append(", Waypoint_Num=").append(this.Waypoint_Num).append(", Obstacle_Mode=").append(this.Obstacle_Mode).append(", Gride_Enable_Mapping=").append(this.Gride_Enable_Mapping).append(", VFOV_Mapping=").append(this.VFOV_Mapping).append(", Yaw_Ref_Mapping=").append(this.Yaw_Ref_Mapping).append(", Overlap_Mapping=").append(this.Overlap_Mapping).append(", Gimbal_Pitch_Mapping=").append(this.Gimbal_Pitch_Mapping).append(", Mission_Time=").append(this.Mission_Time).append(", Mission_Length=").append(this.Mission_Length).append(", reserved=").append(Arrays.toString(this.reserved)).append(", Action_Default=").append(this.Action_Default).append(", GUID=").append(this.GUID).append('}').toString();
    }
}
