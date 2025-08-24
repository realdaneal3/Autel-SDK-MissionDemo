package com.autel.module_player.player;

import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/IVideoStreamListener.class */
public interface IVideoStreamListener {
    void onVideoInfoCallback(int i, int i2, int i3, int i4, int i5);

    void onFrameYuv(ByteBuffer byteBuffer);
}
