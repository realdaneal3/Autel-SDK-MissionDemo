package io.netty.handler.codec.compression;

import com.autel.base.proguard.w;
import io.netty.buffer.ByteBuf;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2BitWriter.class */
final class Bzip2BitWriter {
    private long bitBuffer;
    private int bitCount;

    public void writeBits(ByteBuf byteBuf, int i, long j) {
        if (i < 0 || i > 32) {
            throw new IllegalArgumentException(w.a("count: ", i, " (expected: 0-32)"));
        }
        int i2 = this.bitCount;
        long j2 = this.bitBuffer | ((j << (64 - i)) >>> i2);
        int i3 = i2 + i;
        int i4 = i3;
        if (i3 >= 32) {
            byteBuf.writeInt((int) (j2 >>> 32));
            j2 <<= 32;
            i4 -= 32;
        }
        this.bitBuffer = j2;
        this.bitCount = i4;
    }

    public void writeBoolean(ByteBuf byteBuf, boolean z) {
        int i = this.bitCount + 1;
        long j = this.bitBuffer | (z ? 1 << (64 - i) : 0L);
        if (i == 32) {
            byteBuf.writeInt((int) (j >>> 32));
            j = 0;
            i = 0;
        }
        this.bitBuffer = j;
        this.bitCount = i;
    }

    public void writeUnary(ByteBuf byteBuf, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(w.a("value: ", i, " (expected 0 or more)"));
        }
        while (true) {
            int i2 = i;
            i = i2 - 1;
            if (i2 <= 0) {
                writeBoolean(byteBuf, false);
                return;
            }
            writeBoolean(byteBuf, true);
        }
    }

    public void writeInt(ByteBuf byteBuf, int i) {
        writeBits(byteBuf, 32, i);
    }

    public void flush(ByteBuf byteBuf) {
        int i = this.bitCount;
        if (i > 0) {
            long j = this.bitBuffer;
            int i2 = 64 - i;
            if (i <= 8) {
                byteBuf.writeByte((int) ((j >>> i2) << (8 - i)));
                return;
            }
            if (i <= 16) {
                byteBuf.writeShort((int) ((j >>> i2) << (16 - i)));
            } else if (i <= 24) {
                byteBuf.writeMedium((int) ((j >>> i2) << (24 - i)));
            } else {
                byteBuf.writeInt((int) ((j >>> i2) << (32 - i)));
            }
        }
    }
}
