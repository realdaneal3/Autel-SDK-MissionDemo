package com.autel.drone.sdk.algor.bean;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/MissionFinishActionType.class */
public enum MissionFinishActionType {
    UNKNOWN(-1),
    GO_HOME(0),
    HOVER(1),
    LAND(2),
    LAST(3);

    private int value;

    MissionFinishActionType(int i) {
        this.value = i;
    }

    public static MissionFinishActionType find(int i) {
        return i != 0 ? i != 1 ? UNKNOWN : HOVER : GO_HOME;
    }

    public int getValue() {
        return this.value;
    }
}
