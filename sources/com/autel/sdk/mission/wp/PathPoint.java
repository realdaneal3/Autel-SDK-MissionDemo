package com.autel.sdk.mission.wp;

import com.autel.base.proguard.c1;
import com.autel.base.proguard.p0;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:com/autel/sdk/mission/wp/PathPoint.class */
public class PathPoint {
    public short WPTypeUsr;
    public float WP2ArcDistUsr;
    public double RadUsr;
    public double VelRefUsr;
    public short AltPrioUsr;
    public short Heading_Mode;
    public short POI_Valid;
    public short ActionNum;
    public short EmgActUsr = 3;
    public double[] WPLLAUsr = new double[3];
    public double[] POIUsr = new double[3];
    public CameraActionJNI[] MSN_ActionInfo = new CameraActionJNI[0];

    public String toString() {
        return c1.a(this.POIUsr, c1.a(this.WPLLAUsr, p0.a("PathPoint{WPTypeUsr=").append((int) this.WPTypeUsr).append(", WP2ArcDistUsr=").append(this.WP2ArcDistUsr).append(", WPLLAUsr="), ", RadUsr=").append(this.RadUsr).append(", VelRefUsr=").append(this.VelRefUsr).append(", AltPrioUsr=").append((int) this.AltPrioUsr).append(", Heading_Mode=").append((int) this.Heading_Mode).append(", POI_Valid=").append((int) this.POI_Valid).append(", POIUsr="), ", EmgActUsr=").append((int) this.EmgActUsr).append(", ActionNum=").append((int) this.ActionNum).append(", MSN_ActionInfo=").append(Arrays.toString(this.MSN_ActionInfo)).append('}').toString();
    }
}
