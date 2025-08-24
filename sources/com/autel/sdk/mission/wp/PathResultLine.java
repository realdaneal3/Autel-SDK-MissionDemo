package com.autel.sdk.mission.wp;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/PathResultLine.class */
public class PathResultLine {
    public short WPTypeExe;
    public double VelRef_FP;
    public double VelRefNxt_FP;
    public short AltPrio_FP;
    public double FP_length;
    public double T_curr;
    public short Heading_Mode_FP;
    public short POI_Valid_FP;
    public short ActionNum_FP;
    public short EmgAct_FP;
    public float FPShoot_Num;
    public short ActExist;
    public double[] WPPrevLLAExe = new double[3];
    public double[] WPCurrLLAExe = new double[3];
    public double[] WPCentLLAExe = new double[3];
    public double[] POI_FP = new double[3];
    public PathResultCameraAction[] MSN_ActionInfo = new PathResultCameraAction[0];
}
