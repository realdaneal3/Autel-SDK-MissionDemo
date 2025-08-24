package com.autel.module_player.player.autelplayer;

import com.autel.video.VideoSource;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/AutelPlayerChannel.class */
public class AutelPlayerChannel {
    public int mChannelPort;

    public AutelPlayerChannel(int i) {
        this.mChannelPort = i;
        if (VideoSource.IsChannelExist(i) == 0) {
            VideoSource.InitChannel(i, " ");
            VideoSource.StartChannel(i);
        }
    }

    public void stopAutelPlayerChannel(int i) {
    }
}
