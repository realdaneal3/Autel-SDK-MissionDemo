package com.autel.sdk.mission.wp;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/PathMission.class */
public class PathMission {
    public short WPNum;
    public short default_R_flag;
    public double[] HomeLLA = new double[3];
    public PathPoint[] WP_Info_strc = new PathPoint[0];

    public String toString() {
        return c1.a(this.HomeLLA, p0.a("PathMission{WPNum=").append((int) this.WPNum).append(", default_R_flag=").append((int) this.default_R_flag).append(", HomeLLA="), ", WP_Info_strc=").append(Arrays.toString(this.WP_Info_strc)).append('}').toString();
    }
}
