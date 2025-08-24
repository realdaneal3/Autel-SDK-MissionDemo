package com.autel.drone.sdk.algor.bean;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/algor/bean/CameraAction.class */
public enum CameraAction {
    NONE(10),
    TAKE_PHOTO(1),
    RECORD(2),
    TIMELAPSE(3),
    DISTANCE(4),
    DISTANCE_SCAN(5),
    STOP_RECORD(6),
    STOP_PHOTO(7),
    POINT_TAKE_PHOTO(11),
    POINT_RECORD(12),
    POINT_TIMELAPSE(13),
    POINT_NONE(20),
    UNKNOWN(-1);

    private final int value;

    CameraAction(int i) {
        this.value = i;
    }

    public static CameraAction find(int i) {
        CameraAction[] cameraActionArrValues = values();
        for (int length = cameraActionArrValues.length - 1; length >= 0; length--) {
            if (cameraActionArrValues[length].value == i) {
                return cameraActionArrValues[length];
            }
        }
        return UNKNOWN;
    }

    public int getValue() {
        return this.value;
    }
}
