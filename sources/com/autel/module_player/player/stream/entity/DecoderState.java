package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/DecoderState.class */
public enum DecoderState {
    INITIALIZED(0),
    VIDEO_FRAME_INPUT(1),
    DECODING(2),
    PAUSED(3),
    UNKNOWN(4);

    private final int value;

    DecoderState(int i) {
        this.value = i;
    }

    public static DecoderState find(int i) {
        DecoderState decoderState = INITIALIZED;
        if (decoderState.value() == i) {
            return decoderState;
        }
        DecoderState decoderState2 = VIDEO_FRAME_INPUT;
        if (decoderState2.value() == i) {
            return decoderState2;
        }
        DecoderState decoderState3 = DECODING;
        if (decoderState3.value() == i) {
            return decoderState3;
        }
        DecoderState decoderState4 = PAUSED;
        return decoderState4.value() == i ? decoderState4 : UNKNOWN;
    }

    public int value() {
        return this.value;
    }
}
