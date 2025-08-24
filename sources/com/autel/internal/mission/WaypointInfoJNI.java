package com.autel.internal.mission;

import com.autel.sdk.mission.wp.CameraActionJNI;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/WaypointInfoJNI.class */
public class WaypointInfoJNI {
    public int Waypoint_Type;
    public int lineType;
    public long Prev_Latitude;
    public long Prev_Longitude;
    public int Prev_Altitude;
    public long Cur_Latitude;
    public long Cur_Longitude;
    public int Cur_Altitude;
    public long Center_Latitude;
    public long Center_Longitude;
    public int Center_Altitude;
    public float Velocity_Ref;
    public float Velocity_Ref_Next;
    public int Altitude_Priority;
    public int Heading_Mode;
    public int Action_Num;
    public int POI_Valid;
    public int FP_Time;
    public int FP_Length;
    public PoiPointJNI POI;
    public int[] reserved = new int[2];
    public CameraActionJNI[] Actions = new CameraActionJNI[0];

    public void setEmgAct_FP(short s) {
        int[] iArr = this.reserved;
        iArr[0] = iArr[0] | s;
    }

    public void setIndex(int i) {
        int[] iArr = this.reserved;
        iArr[0] = iArr[0] | (i << 3);
    }
}
