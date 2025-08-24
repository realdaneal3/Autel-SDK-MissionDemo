package com.autel.drone.sdk.algor.bean;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/ObliqueMission.class */
public class ObliqueMission extends PolygonMission {
    private float tiltCourseRate;
    private float tiltSideRate;
    public float tiltSpeed;
    public float tiltHeight;
    public float tiltGimbalPitch;

    public float getTiltCourseRate() {
        return this.tiltCourseRate;
    }

    public void setTiltCourseRate(float f) {
        this.tiltCourseRate = Math.min(f, 0.95f);
    }

    public float getTiltSideRate() {
        return this.tiltSideRate;
    }

    public void setTiltSideRate(float f) {
        this.tiltSideRate = f;
    }

    @Override // com.autel.drone.sdk.algor.bean.PolygonMission
    public String toString() {
        return p0.a("ObliqueMission{tiltCourseRate=").append(this.tiltCourseRate).append(", tiltSideRate=").append(this.tiltSideRate).append(", tiltSpeed=").append(this.tiltSpeed).append(", tiltHeight=").append(this.tiltHeight).append(", tiltGimbalPitch=").append(this.tiltGimbalPitch).append(",").append(super.toString()).append('}').toString();
    }
}
