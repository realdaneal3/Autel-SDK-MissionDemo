package com.autel.rtmp.publisher;

import android.media.MediaCodec;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/RtmpFrame.class */
public class RtmpFrame {
    private byte[] data;
    private int type;
    private long presentationTimeUs;
    private int size;
    private MediaCodec.BufferInfo mBufferInfo;

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getPresentationTimeUs() {
        return this.presentationTimeUs;
    }

    public void setPresentationTimeUs(long j) {
        this.presentationTimeUs = j;
    }

    public void setDataSize(int i) {
        this.size = i;
    }

    public int getDataSize() {
        return this.size;
    }

    public MediaCodec.BufferInfo getBufferInfo() {
        return this.mBufferInfo;
    }

    public void setBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        this.mBufferInfo = bufferInfo;
    }
}
