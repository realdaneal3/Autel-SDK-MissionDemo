package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/PhysicalDevicePosition.class */
public enum PhysicalDevicePosition {
    PORTSIDE("PORTSIDE"),
    STARBOARD("STARBOARD"),
    UPSIDE("UPSIDE"),
    NOSE("NOSE"),
    DEFAULT("DEFAULT");

    private final String value;

    PhysicalDevicePosition(String str) {
        this.value = str;
    }

    public static PhysicalDevicePosition find(String str) {
        PhysicalDevicePosition physicalDevicePosition = PORTSIDE;
        if (physicalDevicePosition.value().equals(str)) {
            return physicalDevicePosition;
        }
        PhysicalDevicePosition physicalDevicePosition2 = STARBOARD;
        if (physicalDevicePosition2.value().equals(str)) {
            return physicalDevicePosition2;
        }
        PhysicalDevicePosition physicalDevicePosition3 = UPSIDE;
        if (physicalDevicePosition3.value().equals(str)) {
            return physicalDevicePosition3;
        }
        PhysicalDevicePosition physicalDevicePosition4 = NOSE;
        if (physicalDevicePosition4.value().equals(str)) {
            return physicalDevicePosition4;
        }
        PhysicalDevicePosition physicalDevicePosition5 = DEFAULT;
        physicalDevicePosition5.value().equals(str);
        return physicalDevicePosition5;
    }

    public String value() {
        return this.value;
    }
}
