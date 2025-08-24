package com.autel.module_player.player.stream.entity;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/entity/VideoChannelState.class */
public enum VideoChannelState {
    CLOSE(0),
    ON(1),
    SOCKET_ON(2);

    private final int value;

    VideoChannelState(int i) {
        this.value = i;
    }

    public static VideoChannelState find(int i) {
        VideoChannelState videoChannelState = CLOSE;
        if (videoChannelState.value() == i) {
            return videoChannelState;
        }
        VideoChannelState videoChannelState2 = ON;
        return videoChannelState2.value() == i ? videoChannelState2 : SOCKET_ON;
    }

    public int value() {
        return this.value;
    }
}
