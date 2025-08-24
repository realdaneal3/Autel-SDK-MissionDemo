package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/FastLzFrameEncoder.class */
public class FastLzFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private final int level;
    private final Checksum checksum;

    public FastLzFrameEncoder() {
        this(0, null);
    }

    public FastLzFrameEncoder(int i) {
        this(i, null);
    }

    public FastLzFrameEncoder(boolean z) {
        Adler32 adler32;
        if (z) {
            adler32 = adler32;
            Adler32 adler322 = new Adler32();
        } else {
            adler32 = null;
        }
        this(0, adler32);
    }

    public FastLzFrameEncoder(int i, Checksum checksum) {
        super(false);
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException(String.format("level: %d (expected: %d or %d or %d)", Integer.valueOf(i), 0, 1, 2));
        }
        this.level = i;
        this.checksum = checksum;
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) {
        byte[] bArrArray;
        int iArrayOffset;
        int i;
        int i2;
        byte[] bArrArray2;
        int iArrayOffset2;
        Checksum checksum = this.checksum;
        while (byteBuf.isReadable()) {
            int i3 = byteBuf.readerIndex();
            int iMin = Math.min(byteBuf.readableBytes(), FastLz.MAX_CHUNK_LENGTH);
            int iWriterIndex = byteBuf2.writerIndex();
            byteBuf2.setMedium(iWriterIndex, FastLz.MAGIC_NUMBER);
            int i4 = iWriterIndex + 4;
            int i5 = i4 + (checksum != null ? 4 : 0);
            if (iMin < 32) {
                i2 = 0;
                byteBuf2.ensureWritable(i5 + 2 + iMin);
                byte[] bArrArray3 = byteBuf2.array();
                int iArrayOffset3 = byteBuf2.arrayOffset() + i5 + 2;
                if (checksum != null) {
                    if (byteBuf.hasArray()) {
                        bArrArray2 = byteBuf.array();
                        iArrayOffset2 = byteBuf.arrayOffset() + i3;
                    } else {
                        bArrArray2 = new byte[iMin];
                        byteBuf.getBytes(i3, bArrArray2);
                        iArrayOffset2 = 0;
                    }
                    checksum.reset();
                    checksum.update(bArrArray2, iArrayOffset2, iMin);
                    byteBuf2.setInt(i4, (int) checksum.getValue());
                    System.arraycopy(bArrArray2, iArrayOffset2, bArrArray3, iArrayOffset3, iMin);
                } else {
                    byteBuf.getBytes(i3, bArrArray3, iArrayOffset3, iMin);
                }
                i = iMin;
            } else {
                if (byteBuf.hasArray()) {
                    bArrArray = byteBuf.array();
                    iArrayOffset = byteBuf.arrayOffset() + i3;
                } else {
                    bArrArray = new byte[iMin];
                    byteBuf.getBytes(i3, bArrArray);
                    iArrayOffset = 0;
                }
                if (checksum != null) {
                    checksum.reset();
                    checksum.update(bArrArray, iArrayOffset, iMin);
                    byteBuf2.setInt(i4, (int) checksum.getValue());
                }
                byteBuf2.ensureWritable(i5 + 4 + FastLz.calculateOutputBufferLength(iMin));
                byte[] bArrArray4 = byteBuf2.array();
                int iArrayOffset4 = byteBuf2.arrayOffset() + i5 + 4;
                int iCompress = FastLz.compress(bArrArray, iArrayOffset, iMin, bArrArray4, iArrayOffset4, this.level);
                i = iCompress;
                if (iCompress < iMin) {
                    i2 = 1;
                    byteBuf2.setShort(i5, i);
                    i5 += 2;
                } else {
                    byte[] bArr = bArrArray;
                    i2 = 0;
                    System.arraycopy(bArr, iArrayOffset, bArrArray4, iArrayOffset4 - 2, iMin);
                    i = iMin;
                }
            }
            byteBuf2.setShort(i5, iMin);
            byteBuf2.setByte(iWriterIndex + 3, i2 | (checksum != null ? 16 : 0));
            byteBuf2.writerIndex(i5 + 2 + i);
            byteBuf.skipBytes(iMin);
        }
    }
}
