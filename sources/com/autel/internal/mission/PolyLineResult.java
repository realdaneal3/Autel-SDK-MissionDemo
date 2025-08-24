package com.autel.internal.mission;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/internal/mission/PolyLineResult.class */
public class PolyLineResult {
    public CorridorDispInfo corridor_Disp_Info;
    public float[] total_dot_list = new float[50000];
    public int[] dot_num_list;
    public int subpolyline_num;
    public int ErrCode;

    public boolean isSuccess() {
        return this.ErrCode == 0;
    }

    public List<SubPolyLineInfoData> getSubPolyLineInfoData() {
        return new ArrayList(Arrays.asList(this.corridor_Disp_Info.corridor_Data).subList(0, this.subpolyline_num));
    }
}
