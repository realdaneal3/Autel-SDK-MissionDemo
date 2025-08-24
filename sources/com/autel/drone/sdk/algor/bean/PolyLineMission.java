package com.autel.drone.sdk.algor.bean;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/PolyLineMission.class */
public class PolyLineMission {
    private double[] AnchorLLA_in;
    private double[] HomeLLA;
    private float UAVFlyAlt;
    private float UAVFlyVel;
    private int anchor_num_input;
    private int scan_mode;
    private float cut_interval;
    private float width_left;
    private float width_right;
    private float WidthSide;
    private float OverlapSide;
    private int CoverEdge;
    private int EdgeImgImprove;
    private int LeftSameRight;
    private float WidthHead;
    private float OverlapHead;
    private float centerLine;
    private float altOptim;
    public float UserEnlargeL;

    public double[] getAnchorLLA_in() {
        return this.AnchorLLA_in;
    }

    public void setAnchorLLA_in(double[] dArr) {
        this.AnchorLLA_in = dArr;
    }

    public double[] getHomeLLA() {
        return this.HomeLLA;
    }

    public void setHomeLLA(double[] dArr) {
        this.HomeLLA = dArr;
    }

    public float getUAVFlyAlt() {
        return this.UAVFlyAlt;
    }

    public void setUAVFlyAlt(float f) {
        this.UAVFlyAlt = f;
    }

    public float getUAVFlyVel() {
        return this.UAVFlyVel;
    }

    public void setUAVFlyVel(float f) {
        this.UAVFlyVel = f;
    }

    public int getAnchor_num_input() {
        return this.anchor_num_input;
    }

    public void setAnchor_num_input(int i) {
        this.anchor_num_input = i;
    }

    public int getScan_mode() {
        return this.scan_mode;
    }

    public void setScan_mode(int i) {
        this.scan_mode = i;
    }

    public float getCut_interval() {
        return this.cut_interval;
    }

    public void setCut_interval(float f) {
        this.cut_interval = f;
    }

    public float getWidth_left() {
        return this.width_left;
    }

    public void setWidth_left(float f) {
        this.width_left = f;
    }

    public float getWidth_right() {
        return this.width_right;
    }

    public void setWidth_right(float f) {
        this.width_right = f;
    }

    public float getWidthSide() {
        return this.WidthSide;
    }

    public void setWidthSide(float f) {
        this.WidthSide = f;
    }

    public float getOverlapSide() {
        return this.OverlapSide;
    }

    public void setOverlapSide(float f) {
        this.OverlapSide = f;
    }

    public int getCoverEdge() {
        return this.CoverEdge;
    }

    public void setCoverEdge(int i) {
        this.CoverEdge = i;
    }

    public int getEdgeImgImprove() {
        return this.EdgeImgImprove;
    }

    public void setEdgeImgImprove(int i) {
        this.EdgeImgImprove = i;
    }

    public int getLeftSameRight() {
        return this.LeftSameRight;
    }

    public void setLeftSameRight(int i) {
        this.LeftSameRight = i;
    }

    public float getWidthHead() {
        return this.WidthHead;
    }

    public void setWidthHead(float f) {
        this.WidthHead = f;
    }

    public float getOverlapHead() {
        return this.OverlapHead;
    }

    public void setOverlapHead(float f) {
        this.OverlapHead = f;
    }

    public float getCenterLine() {
        return this.centerLine;
    }

    public void setCenterLine(float f) {
        this.centerLine = f;
    }

    public float getAltOptim() {
        return this.altOptim;
    }

    public void setAltOptim(float f) {
        this.altOptim = f;
    }

    public float getUserEnlargeL() {
        return this.UserEnlargeL;
    }

    public void setUserEnlargeL(float f) {
        this.UserEnlargeL = f;
    }

    public String toString() {
        return c1.a(this.HomeLLA, c1.a(this.AnchorLLA_in, p0.a("PolyLineMission{AnchorLLA_in="), ", HomeLLA="), ", UAVFlyAlt=").append(this.UAVFlyAlt).append(", UAVFlyVel=").append(this.UAVFlyVel).append(", anchor_num_input=").append(this.anchor_num_input).append(", scan_mode=").append(this.scan_mode).append(", cut_interval=").append(this.cut_interval).append(", width_left=").append(this.width_left).append(", width_right=").append(this.width_right).append(", WidthSide=").append(this.WidthSide).append(", OverlapSide=").append(this.OverlapSide).append(", CoverEdge=").append(this.CoverEdge).append(", EdgeImgImprove=").append(this.EdgeImgImprove).append(", LeftSameRight=").append(this.LeftSameRight).append(", WidthHead=").append(this.WidthHead).append(", OverlapHead=").append(this.OverlapHead).append(", altOptim=").append(this.altOptim).append(", UserEnlargeL=").append(this.UserEnlargeL).append('}').toString();
    }
}
