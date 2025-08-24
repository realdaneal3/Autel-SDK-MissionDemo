package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/StreamPriority.class */
public enum StreamPriority {
    HIGH(0),
    MEDIUM(1),
    LOW(2),
    UNKNOWN(3);

    private final int value;

    StreamPriority(int i) {
        this.value = i;
    }

    public static StreamPriority find(int i) {
        StreamPriority streamPriority = HIGH;
        if (streamPriority.value() == i) {
            return streamPriority;
        }
        StreamPriority streamPriority2 = MEDIUM;
        if (streamPriority2.value() == i) {
            return streamPriority2;
        }
        StreamPriority streamPriority3 = LOW;
        if (streamPriority3.value() == i) {
            return streamPriority3;
        }
        StreamPriority streamPriority4 = UNKNOWN;
        streamPriority4.value();
        return streamPriority4;
    }

    public int value() {
        return this.value;
    }
}
