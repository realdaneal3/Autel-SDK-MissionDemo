package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/VideoStreamFormat.class */
public enum VideoStreamFormat {
    DEFAULT(0),
    H264(1),
    H265(2),
    RAW(3),
    UNKNOWN(4);

    private final int value;

    VideoStreamFormat(int i) {
        this.value = i;
    }

    public static VideoStreamFormat find(int i) {
        VideoStreamFormat videoStreamFormat = H264;
        if (videoStreamFormat.value() == i) {
            return videoStreamFormat;
        }
        VideoStreamFormat videoStreamFormat2 = H265;
        if (videoStreamFormat2.value() == i) {
            return videoStreamFormat2;
        }
        VideoStreamFormat videoStreamFormat3 = DEFAULT;
        if (videoStreamFormat3.value() == i) {
            return videoStreamFormat3;
        }
        VideoStreamFormat videoStreamFormat4 = RAW;
        return videoStreamFormat4.value() == i ? videoStreamFormat4 : UNKNOWN;
    }

    public int value() {
        return this.value;
    }
}
