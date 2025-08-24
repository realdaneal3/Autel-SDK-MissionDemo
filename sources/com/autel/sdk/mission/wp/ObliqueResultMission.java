package com.autel.sdk.mission.wp;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/ObliqueResultMission.class */
public class ObliqueResultMission {
    public PathResultMission FP_Info;
    public PathResultMission FP_Info1;
    public PathResultMission FP_Info2;
    public PathResultMission FP_Info3;
    public PathResultMission FP_Info4;

    private int size(PathResultMission pathResultMission) {
        if (pathResultMission != null) {
            return pathResultMission.lineSize();
        }
        return 0;
    }

    private double time(PathResultMission pathResultMission) {
        if (pathResultMission != null) {
            return pathResultMission.T_ttl_fly;
        }
        return 0.0d;
    }

    private int photoNum(PathResultMission pathResultMission) {
        if (pathResultMission != null) {
            return pathResultMission.Photo_Num;
        }
        return 0;
    }

    private double len(PathResultMission pathResultMission) {
        if (pathResultMission != null) {
            return pathResultMission.L_ttl_fly;
        }
        return 0.0d;
    }

    private double area(PathResultMission pathResultMission) {
        if (pathResultMission != null) {
            return pathResultMission.area;
        }
        return 0.0d;
    }

    public int lineSize() {
        return size(this.FP_Info) + size(this.FP_Info1) + size(this.FP_Info2) + size(this.FP_Info3) + size(this.FP_Info4);
    }

    public double totalTime() {
        return time(this.FP_Info) + time(this.FP_Info1) + time(this.FP_Info2) + time(this.FP_Info3) + time(this.FP_Info4);
    }

    public int totalPhotoNum() {
        return photoNum(this.FP_Info) + photoNum(this.FP_Info1) + photoNum(this.FP_Info2) + photoNum(this.FP_Info3) + photoNum(this.FP_Info4);
    }

    public double totalLen() {
        return len(this.FP_Info) + len(this.FP_Info1) + len(this.FP_Info2) + len(this.FP_Info3) + len(this.FP_Info4);
    }

    public double totalArea() {
        return area(this.FP_Info) + area(this.FP_Info1) + area(this.FP_Info2) + area(this.FP_Info3) + area(this.FP_Info4);
    }

    public String toString() {
        return p0.a("ObliqueResultMission{FP_Info=").append(this.FP_Info).append(", FP_Info1=").append(this.FP_Info1).append(", FP_Info2=").append(this.FP_Info2).append(", FP_Info3=").append(this.FP_Info3).append(", FP_Info4=").append(this.FP_Info4).append('}').toString();
    }
}
