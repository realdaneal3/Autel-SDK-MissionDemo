package com.autel.AutelNet2.aircraft.flycontroller.interfaces;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/aircraft/flycontroller/interfaces/Evo2WaypointEnum.class */
public class Evo2WaypointEnum {
    public static final int WAYPOINT_MODE = 1;
    public static final int WAYPOINT_MODE_HOLD = 2;
    public static final int RECTANGLE = 3;
    public static final int RECTANGLE_HOLD = 4;
    public static final int POLYGON = 5;
    public static final int POLYGON_HOLD = 6;
    public static final int OBLIQUE_MISSION = 7;
    public static final int OBLIQUE_MISSION_PAUSE = 8;

    public static boolean isInMission(int i) {
        return i > 0;
    }

    public static boolean isMissionExecute(int i) {
        return i > 0 && i % 2 == 1;
    }

    public static boolean isMissionPause(int i) {
        return i > 0 && i % 2 == 0;
    }
}
