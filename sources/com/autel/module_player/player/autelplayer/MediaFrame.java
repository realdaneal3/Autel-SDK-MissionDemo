package com.autel.module_player.player.autelplayer;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaFrame.class */
public class MediaFrame {
    private ByteBuffer buffer;
    private int width;
    private int height;
    private byte[] data;
    private MediaCodec.BufferInfo mediaInfo;

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public void setBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public MediaCodec.BufferInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public void setMediaInfo(MediaCodec.BufferInfo bufferInfo) {
        this.mediaInfo = bufferInfo;
    }
}
