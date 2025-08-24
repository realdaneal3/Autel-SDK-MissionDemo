package com.autel.module_player.player.autelplayer;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import com.autel.base.proguard.g1;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/IMediaDataListener.class */
public interface IMediaDataListener {
    void onRequestKeyFrameData(int i, int i2);

    void onDecodedFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i, int i2, int i3);

    void notifyDecodedLastPts(long j);

    void notifyVideoViewInitlized(SurfaceTexture surfaceTexture, int i, int i2);

    void notifyVideoViewSizeChanged(int i, int i2);

    void onFirstKeyFrameDecodedFin(boolean z);

    void onStreamByteArrive(byte[] bArr);

    void onStreamFrame(g1 g1Var);

    void onNotifyRecvKeyFrame(g1 g1Var);

    void onRenderFrameSizeChanged(int i, int i2);

    void onUpdateFps(int i, int i2);
}
