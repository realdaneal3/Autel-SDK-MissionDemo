package com.autel.sdk.mission.wp;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/PathResultMission.class */
public class PathResultMission {
    public float T_ttl_fly;
    public float L_ttl_fly;
    public int Photo_Num;
    public double area;
    public short FPNum;
    public int Pts4PlotNum;
    public float UAVHeading;
    public int ArrowNum;
    public double[] ArrowPosDirLLA;
    public float[] R_max;
    public short errorCode;
    public double[] Pts4PlotLLA = new double[141030];
    public PathResultLine[] FP_Info_strc = new PathResultLine[1010];

    public int lineSize() {
        PathResultLine[] pathResultLineArr = this.FP_Info_strc;
        if (pathResultLineArr != null) {
            return pathResultLineArr.length;
        }
        return 0;
    }

    public double[] toLatlng() {
        double[] dArr = this.Pts4PlotLLA;
        if (dArr == null) {
            return new double[0];
        }
        int i = 0;
        int length = dArr.length / 3;
        double[] dArr2 = new double[dArr.length];
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i >= length) {
                return dArr2;
            }
            int i4 = i3 + 1;
            double[] dArr3 = this.Pts4PlotLLA;
            dArr2[i3] = dArr3[i];
            int i5 = i4 + 1;
            dArr2[i4] = dArr3[i + length];
            dArr2[i5] = dArr3[(length * 2) + i];
            i++;
            i2 = i5 + 1;
        }
    }

    public String toString() {
        return c1.a(this.ArrowPosDirLLA, c1.a(this.Pts4PlotLLA, p0.a("PathResultMission{T_ttl_fly=").append(this.T_ttl_fly).append(", L_ttl_fly=").append(this.L_ttl_fly).append(", Photo_Num=").append(this.Photo_Num).append(", area=").append(this.area).append(", FPNum=").append((int) this.FPNum).append(", Pts4PlotNum=").append(this.Pts4PlotNum).append(", UAVHeading=").append(this.UAVHeading).append(", Pts4PlotLLA="), ", ArrowNum=").append(this.ArrowNum).append(", ArrowPosDirLLA="), ", R_max=").append(Arrays.toString(this.R_max)).append(", FP_Info_strc=").append(Arrays.toString(this.FP_Info_strc)).append(", errorCode=").append((int) this.errorCode).append('}').toString();
    }
}
