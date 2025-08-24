package com.autel.module_player.player.stream;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/IVideoFrame.class */
public interface IVideoFrame {
    byte[] getData();

    int getWidth();

    int getHeight();

    int getFps();

    long getSeqNumber();
}
