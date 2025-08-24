package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/DecoderOutputMode.class */
public enum DecoderOutputMode {
    YUV_MODE(0),
    SURFACE_MODE(1);

    private final int value;

    DecoderOutputMode(int i) {
        this.value = i;
    }

    public static DecoderOutputMode find(int i) {
        DecoderOutputMode decoderOutputMode = YUV_MODE;
        return decoderOutputMode.value() == i ? decoderOutputMode : SURFACE_MODE;
    }

    public int value() {
        return this.value;
    }
}
