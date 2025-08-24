package com.autel.base.proguard;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/z0.class */
public interface z0 {
    void onRenderFrameTimestamp(long j);

    void onFrameStream(byte[] bArr, boolean z, int i, long j);

    void onFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, int i, int i2, int i3);
}
