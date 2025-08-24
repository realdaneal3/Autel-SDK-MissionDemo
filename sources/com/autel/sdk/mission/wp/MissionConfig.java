package com.autel.sdk.mission.wp;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/MissionConfig.class */
public class MissionConfig {
    public int id;
    public int altitudeType;
    public int type;
    public int finishAction;
    public int lossAction;
    public int obstacleMode;
    public int sideObstacle;
    public boolean doubleGrid;
    public boolean altOptim;

    @Deprecated
    public int poiNum;
    public int Min_OA_Dist;
    public float vFov;
    public float yawRef;
    public float gimbalPitch;
    public float courseRate;
    public int defaultAction;

    public String toString() {
        return p0.a("MissionConfig{id=").append(this.id).append(", altitudeType=").append(this.altitudeType).append(", type=").append(this.type).append(", finishAction=").append(this.finishAction).append(", lossAction=").append(this.lossAction).append(", obstacleMode=").append(this.obstacleMode).append(", sideObstacle=").append(this.sideObstacle).append(", doubleGrid=").append(this.doubleGrid).append(", altOptim=").append(this.altOptim).append(", poiNum=").append(this.poiNum).append(", Min_OA_Dist=").append(this.Min_OA_Dist).append(", vFov=").append(this.vFov).append(", yawRef=").append(this.yawRef).append(", gimbalPitch=").append(this.gimbalPitch).append(", courseRate=").append(this.courseRate).append(", defaultAction=").append(this.defaultAction).append('}').toString();
    }
}
