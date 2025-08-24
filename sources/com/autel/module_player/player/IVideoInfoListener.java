package com.autel.module_player.player;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/IVideoInfoListener.class */
public interface IVideoInfoListener {
    void onVideoInfoCallback(int i, int i2, int i3, int i4, int i5);

    void onRenderFps(int i);

    void onRenderGapStats(int i, int i2);
}
