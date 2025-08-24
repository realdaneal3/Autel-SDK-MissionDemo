package com.autel.lib.jniHelper;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/lib/jniHelper/CameraProjectionResult.class */
public class CameraProjectionResult {
    private double[] center_LLA;
    private double[] UL_LLA;
    private double[] UR_LLA;
    private double[] DL_LLA;
    private double[] DR_LLA;
    private short errorCode;

    public double[] getCenter_LLA() {
        return this.center_LLA;
    }

    public void setCenter_LLA(double[] dArr) {
        this.center_LLA = dArr;
    }

    public double[] getUL_LLA() {
        return this.UL_LLA;
    }

    public void setUL_LLA(double[] dArr) {
        this.UL_LLA = dArr;
    }

    public double[] getUR_LLA() {
        return this.UR_LLA;
    }

    public void setUR_LLA(double[] dArr) {
        this.UR_LLA = dArr;
    }

    public double[] getDL_LLA() {
        return this.DL_LLA;
    }

    public void setDL_LLA(double[] dArr) {
        this.DL_LLA = dArr;
    }

    public double[] getDR_LLA() {
        return this.DR_LLA;
    }

    public void setDR_LLA(double[] dArr) {
        this.DR_LLA = dArr;
    }

    public short getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(short s) {
        this.errorCode = s;
    }

    public String toString() {
        return c1.a(this.DR_LLA, c1.a(this.DL_LLA, c1.a(this.UR_LLA, c1.a(this.UL_LLA, c1.a(this.center_LLA, p0.a("CameraProjectionResult{center_LLA="), ", UL_LLA="), ", UR_LLA="), ", DL_LLA="), ", DR_LLA="), ", errorCode=").append((int) this.errorCode).append('}').toString();
    }
}
