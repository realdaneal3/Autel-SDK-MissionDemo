package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/SnappyFrameDecoder.class */
public class SnappyFrameDecoder extends ByteToMessageDecoder {
    private static final int SNAPPY_IDENTIFIER_LEN = 6;
    private static final int MAX_UNCOMPRESSED_DATA_SIZE = 65540;
    private final Snappy snappy;
    private final boolean validateChecksums;
    private boolean started;
    private boolean corrupted;

    /* renamed from: io.netty.handler.codec.compression.SnappyFrameDecoder$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/SnappyFrameDecoder$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType;

        static {
            int[] iArr = new int[ChunkType.values().length];
            $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType = iArr;
            try {
                iArr[ChunkType.STREAM_IDENTIFIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[ChunkType.RESERVED_SKIPPABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[ChunkType.RESERVED_UNSKIPPABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[ChunkType.UNCOMPRESSED_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[ChunkType.COMPRESSED_DATA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/SnappyFrameDecoder$ChunkType.class */
    public enum ChunkType {
        STREAM_IDENTIFIER,
        COMPRESSED_DATA,
        UNCOMPRESSED_DATA,
        RESERVED_UNSKIPPABLE,
        RESERVED_SKIPPABLE
    }

    public SnappyFrameDecoder() {
        this(false);
    }

    public SnappyFrameDecoder(boolean z) {
        this.snappy = new Snappy();
        this.validateChecksums = z;
    }

    private static void checkByte(byte b, byte b2) {
        if (b != b2) {
            throw new DecompressionException("Unexpected stream identifier contents. Mismatched snappy protocol version?");
        }
    }

    private static ChunkType mapChunkType(byte b) {
        return b == 0 ? ChunkType.COMPRESSED_DATA : b == 1 ? ChunkType.UNCOMPRESSED_DATA : b == -1 ? ChunkType.STREAM_IDENTIFIER : (b & 128) == 128 ? ChunkType.RESERVED_SKIPPABLE : ChunkType.RESERVED_UNSKIPPABLE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v38, types: [io.netty.handler.codec.compression.SnappyFrameDecoder] */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.handler.codec.compression.SnappyFrameDecoder, java.lang.Exception] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        int i;
        int i2;
        ?? r0 = this.corrupted;
        if (r0 != 0) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        try {
            i = byteBuf.readerIndex();
            i2 = byteBuf.readableBytes();
        } catch (Exception e) {
            e.corrupted = true;
            throw r0;
        }
        if (i2 < 4) {
            return;
        }
        short unsignedByte = byteBuf.getUnsignedByte(i);
        ChunkType chunkTypeMapChunkType = mapChunkType((byte) unsignedByte);
        int unsignedMediumLE = byteBuf.getUnsignedMediumLE(i + 1);
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[chunkTypeMapChunkType.ordinal()]) {
            case 1:
                if (unsignedMediumLE != 6) {
                    throw new DecompressionException("Unexpected length of stream identifier: " + unsignedMediumLE);
                }
                if (i2 < 10) {
                    return;
                }
                byteBuf.skipBytes(4);
                int i3 = byteBuf.readerIndex();
                byteBuf.skipBytes(6);
                int i4 = i3 + 1;
                checkByte(byteBuf.getByte(i3), (byte) 115);
                int i5 = i4 + 1;
                checkByte(byteBuf.getByte(i4), (byte) 78);
                int i6 = i5 + 1;
                checkByte(byteBuf.getByte(i5), (byte) 97);
                int i7 = i6 + 1;
                checkByte(byteBuf.getByte(i6), (byte) 80);
                int i8 = i7 + 1;
                checkByte(byteBuf.getByte(i7), (byte) 112);
                checkByte(byteBuf.getByte(i8), (byte) 89);
                this.started = true;
                return;
            case 2:
                if (!this.started) {
                    throw new DecompressionException("Received RESERVED_SKIPPABLE tag before STREAM_IDENTIFIER");
                }
                int i9 = unsignedMediumLE + 4;
                if (i2 < i9) {
                    return;
                }
                byteBuf.skipBytes(i9);
                return;
            case 3:
                throw new DecompressionException("Found reserved unskippable chunk type: 0x" + Integer.toHexString(unsignedByte));
            case 4:
                if (!this.started) {
                    throw new DecompressionException("Received UNCOMPRESSED_DATA tag before STREAM_IDENTIFIER");
                }
                if (unsignedMediumLE > 65540) {
                    throw new DecompressionException("Received UNCOMPRESSED_DATA larger than 65540 bytes");
                }
                if (i2 < unsignedMediumLE + 4) {
                    return;
                }
                byteBuf.skipBytes(4);
                if (this.validateChecksums) {
                    Snappy.validateChecksum(byteBuf.readIntLE(), byteBuf, byteBuf.readerIndex(), unsignedMediumLE - 4);
                } else {
                    byteBuf.skipBytes(4);
                }
                list.add(byteBuf.readRetainedSlice(unsignedMediumLE - 4));
                return;
            case 5:
                if (!this.started) {
                    throw new DecompressionException("Received COMPRESSED_DATA tag before STREAM_IDENTIFIER");
                }
                if (i2 < unsignedMediumLE + 4) {
                    return;
                }
                r0 = this;
                byteBuf.skipBytes(4);
                int intLE = byteBuf.readIntLE();
                ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
                try {
                    if (r0.validateChecksums) {
                        r0 = intLE;
                        int iWriterIndex = byteBuf.writerIndex();
                        try {
                            byteBuf.writerIndex((byteBuf.readerIndex() + unsignedMediumLE) - 4);
                            this.snappy.decode(byteBuf, byteBufBuffer);
                            byteBuf.writerIndex(iWriterIndex);
                            Snappy.validateChecksum(r0, byteBufBuffer, 0, byteBufBuffer.writerIndex());
                        } catch (Throwable th) {
                            byteBuf.writerIndex(iWriterIndex);
                            throw th;
                        }
                    } else {
                        this.snappy.decode(byteBuf.readSlice(unsignedMediumLE - 4), byteBufBuffer);
                    }
                    list.add(byteBufBuffer);
                    this.snappy.reset();
                    return;
                } catch (Throwable th2) {
                    if (byteBufBuffer != null) {
                        byteBufBuffer.release();
                    }
                    throw th2;
                }
            default:
                return;
        }
        e.corrupted = true;
        throw r0;
    }
}
