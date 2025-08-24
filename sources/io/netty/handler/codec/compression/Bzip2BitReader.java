package io.netty.handler.codec.compression;

import com.autel.base.proguard.w;
import io.netty.buffer.ByteBuf;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2BitReader.class */
class Bzip2BitReader {
    private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
    private ByteBuf in;
    private long bitBuffer;
    private int bitCount;

    public void setByteBuf(ByteBuf byteBuf) {
        this.in = byteBuf;
    }

    public int readBits(int i) {
        long unsignedByte;
        int i2;
        if (i < 0 || i > 32) {
            throw new IllegalArgumentException(w.a("count: ", i, " (expected: 0-32 )"));
        }
        int i3 = this.bitCount;
        int i4 = i3;
        long j = this.bitBuffer;
        if (i3 < i) {
            int i5 = this.in.readableBytes();
            if (i5 == 1) {
                unsignedByte = this.in.readUnsignedByte();
                i2 = 8;
            } else if (i5 == 2) {
                unsignedByte = this.in.readUnsignedShort();
                i2 = 16;
            } else if (i5 != 3) {
                unsignedByte = this.in.readUnsignedInt();
                i2 = 32;
            } else {
                unsignedByte = this.in.readUnsignedMedium();
                i2 = 24;
            }
            j = (j << i2) | unsignedByte;
            i4 += i2;
            this.bitBuffer = j;
        }
        int i6 = i4 - i;
        this.bitCount = i6;
        return (int) ((j >>> i6) & (i != 32 ? (1 << i) - 1 : 4294967295L));
    }

    public boolean readBoolean() {
        return readBits(1) != 0;
    }

    public int readInt() {
        return readBits(32);
    }

    public void refill() {
        this.bitBuffer = (this.bitBuffer << 8) | this.in.readUnsignedByte();
        this.bitCount += 8;
    }

    public boolean isReadable() {
        return this.bitCount > 0 || this.in.isReadable();
    }

    public boolean hasReadableBits(int i) {
        if (i >= 0) {
            return this.bitCount >= i || ((this.in.readableBytes() << 3) & Integer.MAX_VALUE) >= i - this.bitCount;
        }
        throw new IllegalArgumentException(w.a("count: ", i, " (expected value greater than 0)"));
    }

    public boolean hasReadableBytes(int i) {
        if (i < 0 || i > MAX_COUNT_OF_READABLE_BYTES) {
            throw new IllegalArgumentException("count: " + i + " (expected: 0-" + MAX_COUNT_OF_READABLE_BYTES + ')');
        }
        return hasReadableBits(i << 3);
    }
}
