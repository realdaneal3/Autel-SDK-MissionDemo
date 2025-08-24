package com.autel.drone.sdk.algor.bean;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/PolygonMission.class */
public class PolygonMission {
    public double[] homeLLA;
    public double[] droneLLA;
    public double[] vertexs;
    public int finishAction;
    public int userDefineAngle;
    public float courseAngle;
    private float courseRate;
    private float sideRate;
    public float speed;
    public float height;
    public float RelativeH;
    public int doubleGrid;
    public int altOptim;
    public int rEnable;
    public int photoAngle;
    public float gimbalPitch;
    public float hFov;
    public float vFov;
    public float UserEnlargeL;

    public float getUserEnlargeL() {
        return this.UserEnlargeL;
    }

    public void setUserEnlargeL(float f) {
        this.UserEnlargeL = f;
    }

    public void setCourseRate(float f) {
        this.courseRate = Math.min(f, 0.95f);
    }

    public void setSideRate(float f) {
        this.sideRate = f;
    }

    public float getCourseRate() {
        return this.courseRate;
    }

    public float getSideRate() {
        return this.sideRate;
    }

    public int getDoubleGrid() {
        return this.doubleGrid == 1 ? 1 : 0;
    }

    public int getAltOptim() {
        return this.altOptim == 1 ? 1 : 0;
    }

    public int getUserDefineAngle() {
        return this.userDefineAngle == 1 ? 1 : 0;
    }

    public int getREnable() {
        return this.rEnable == 1 ? 1 : 0;
    }

    public String toString() {
        return c1.a(this.vertexs, c1.a(this.droneLLA, c1.a(this.homeLLA, p0.a("PolygonMission{homeLLA="), ", droneLLA="), ", vertexs="), ", userDefineAngle=").append(this.userDefineAngle).append(", courseAngle=").append(this.courseAngle).append(", courseRate=").append(this.courseRate).append(", sideRate=").append(this.sideRate).append(", finishAction=").append(this.finishAction).append(", speed=").append(this.speed).append(", height=").append(this.height).append(", gimbalPitch=").append(this.gimbalPitch).append(", hFov=").append(this.hFov).append(", vFov=").append(this.vFov).append(", doubleGrid=").append(this.doubleGrid).append(", altOptim=").append(this.altOptim).append(", rEnable=").append(this.rEnable).append(", photoAngle=").append(this.photoAngle).append(", RelativeH=").append(this.RelativeH).append(", UserEnlargeL=").append(this.UserEnlargeL).append('}').toString();
    }
}
