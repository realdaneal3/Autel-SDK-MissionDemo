package com.autel.internal.mission;

import com.autel.modelblib.lib.domain.model.map.data.AutelLatLng;
import java.util.ArrayList;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/SubPolyLineInfoData.class */
public class SubPolyLineInfoData {
    public int Pts4PlotNum;
    public int VertexPtsNum;
    public float L_subpolyline;
    public float T_subpolyline;
    public float ShootNum;
    public SubPolyLineData[] subpolyline_InfoData = new SubPolyLineData[250];
    public double[] Pts4PlotOut = new double[750];
    public double[] SubAreaVertexPts = new double[750];

    public List<AutelLatLng> parsePts4Plot() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < this.Pts4PlotNum * 3) {
            double[] dArr = this.Pts4PlotOut;
            AutelLatLng autelLatLng = new AutelLatLng(dArr[i], dArr[i + 1], (float) dArr[i + 2]);
            i += 3;
            arrayList.add(autelLatLng);
        }
        return arrayList;
    }

    public List<AutelLatLng> parseVertexPts() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < this.VertexPtsNum * 3) {
            double[] dArr = this.SubAreaVertexPts;
            AutelLatLng autelLatLng = new AutelLatLng(dArr[i], dArr[i + 1], (float) dArr[i + 2]);
            i += 3;
            arrayList.add(autelLatLng);
        }
        return arrayList;
    }
}
