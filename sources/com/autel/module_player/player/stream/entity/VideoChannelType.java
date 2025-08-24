package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/VideoChannelType.class */
public enum VideoChannelType {
    PRIMARY_STREAM_CHANNEL("PRIMARY_STREAM_CHANNEL"),
    SECONDARY_STREAM_CHANNEL("SECONDARY_STREAM_CHANNEL"),
    EXTENDED_STREAM_CHANNEL("EXTENDED_STREAM_CHANNEL");

    private final String value;

    VideoChannelType(String str) {
        this.value = str;
    }

    public static VideoChannelType find(String str) {
        VideoChannelType videoChannelType = PRIMARY_STREAM_CHANNEL;
        if (videoChannelType.value().equals(str)) {
            return videoChannelType;
        }
        VideoChannelType videoChannelType2 = SECONDARY_STREAM_CHANNEL;
        return videoChannelType2.value().equals(str) ? videoChannelType2 : EXTENDED_STREAM_CHANNEL;
    }

    public String value() {
        return this.value;
    }
}
