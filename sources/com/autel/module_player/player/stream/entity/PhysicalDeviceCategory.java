package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/PhysicalDeviceCategory.class */
public enum PhysicalDeviceCategory {
    CAMERA("CAMERA"),
    RADAR("RADAR"),
    PAYLOAD("PAYLOAD");

    private final String value;

    PhysicalDeviceCategory(String str) {
        this.value = str;
    }

    public static PhysicalDeviceCategory find(String str) {
        PhysicalDeviceCategory physicalDeviceCategory = CAMERA;
        if (physicalDeviceCategory.value().equals(str)) {
            return physicalDeviceCategory;
        }
        PhysicalDeviceCategory physicalDeviceCategory2 = RADAR;
        return physicalDeviceCategory2.value().equals(str) ? physicalDeviceCategory2 : PAYLOAD;
    }

    public String value() {
        return this.value;
    }
}
