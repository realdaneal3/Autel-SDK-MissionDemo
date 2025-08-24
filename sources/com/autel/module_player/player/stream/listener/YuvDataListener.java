package com.autel.module_player.player.stream.listener;

import android.media.MediaFormat;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/listener/YuvDataListener.class */
public interface YuvDataListener {
    void onReceive(MediaFormat mediaFormat, byte[] bArr, int i, int i2);
}
