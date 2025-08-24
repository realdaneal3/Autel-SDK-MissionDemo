package com.autel.sdk.mission.wp;

import com.autel.base.proguard.p0;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/CameraActionJNI.class */
public class CameraActionJNI {
    public int Action_Type;
    public float Gimbal_Pitch;
    public float Gimbal_Roll;
    public float Action_Yaw_Ref;
    public int Shoot_Time_Interval;
    public float Shoot_Dis_Interval;
    public int Action_Time;
    public int Zoom_Rate;
    public int[] reserved = new int[2];

    public String toString() {
        return p0.a("CameraActionJNI{Action_Type=").append(this.Action_Type).append(", Gimbal_Pitch=").append(this.Gimbal_Pitch).append(", Gimbal_Roll=").append(this.Gimbal_Roll).append(", Action_Yaw_Ref=").append(this.Action_Yaw_Ref).append(", Shoot_Time_Interval=").append(this.Shoot_Time_Interval).append(", Shoot_Dis_Interval=").append(this.Shoot_Dis_Interval).append(", Action_Time=").append(this.Action_Time).append(", Zoom_Rate=").append(this.Zoom_Rate).append(", reserved=").append(Arrays.toString(this.reserved)).append('}').toString();
    }
}
