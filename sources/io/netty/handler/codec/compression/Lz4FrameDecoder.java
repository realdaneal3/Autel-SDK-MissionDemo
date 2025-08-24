package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.ReferenceCounted;
import java.util.List;
import java.util.zip.Checksum;
import net.jpountz.lz4.LZ4Exception;
import net.jpountz.lz4.LZ4Factory;
import net.jpountz.lz4.LZ4FastDecompressor;
import net.jpountz.xxhash.XXHashFactory;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Lz4FrameDecoder.class */
public class Lz4FrameDecoder extends ByteToMessageDecoder {
    private State currentState;
    private LZ4FastDecompressor decompressor;
    private ByteBufChecksum checksum;
    private int blockType;
    private int compressedLength;
    private int decompressedLength;
    private int currentChecksum;

    /* renamed from: io.netty.handler.codec.compression.Lz4FrameDecoder$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Lz4FrameDecoder$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State = iArr;
            try {
                iArr[State.INIT_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[State.DECOMPRESS_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[State.FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[State.CORRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Lz4FrameDecoder$State.class */
    public enum State {
        INIT_BLOCK,
        DECOMPRESS_DATA,
        FINISHED,
        CORRUPTED
    }

    public Lz4FrameDecoder() {
        this(false);
    }

    public Lz4FrameDecoder(boolean z) {
        this(LZ4Factory.fastestInstance(), z);
    }

    public Lz4FrameDecoder(LZ4Factory lZ4Factory, boolean z) {
        this(lZ4Factory, z ? XXHashFactory.fastestInstance().newStreamingHash32(Lz4Constants.DEFAULT_SEED).asChecksum() : null);
    }

    public Lz4FrameDecoder(LZ4Factory lZ4Factory, Checksum checksum) {
        this.currentState = State.INIT_BLOCK;
        if (lZ4Factory == null) {
            throw new NullPointerException("factory");
        }
        this.decompressor = lZ4Factory.fastDecompressor();
        this.checksum = checksum == null ? null : ByteBufChecksum.wrapChecksum(checksum);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.handler.codec.compression.Lz4FrameDecoder, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, java.lang.Throwable] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        ?? r4;
        ByteBuf byteBufRetainedSlice;
        try {
            switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[this.currentState.ordinal()]) {
                case 1:
                    if (byteBuf.readableBytes() < 21) {
                        return;
                    }
                    if (byteBuf.readLong() != Lz4Constants.MAGIC_NUMBER) {
                        throw new DecompressionException("unexpected block identifier");
                    }
                    byte b = byteBuf.readByte();
                    int i = (b & 15) + 10;
                    int i2 = b & 240;
                    int iReverseBytes = Integer.reverseBytes(byteBuf.readInt());
                    if (iReverseBytes < 0 || iReverseBytes > 33554432) {
                        Object[] objArr = new Object[2];
                        objArr[0] = Integer.valueOf(iReverseBytes);
                        objArr[1] = Integer.valueOf(Lz4Constants.MAX_BLOCK_SIZE);
                        throw new DecompressionException(String.format("invalid compressedLength: %d (expected: 0-%d)", objArr));
                    }
                    int iReverseBytes2 = Integer.reverseBytes(byteBuf.readInt());
                    int i3 = 1 << i;
                    if (iReverseBytes2 < 0 || iReverseBytes2 > i3) {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = Integer.valueOf(iReverseBytes2);
                        objArr2[1] = Integer.valueOf(i3);
                        throw new DecompressionException(String.format("invalid decompressedLength: %d (expected: 0-%d)", objArr2));
                    }
                    if ((iReverseBytes2 == 0 && iReverseBytes != 0) || ((iReverseBytes2 != 0 && iReverseBytes == 0) || (i2 == 16 && iReverseBytes2 != iReverseBytes))) {
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = Integer.valueOf(iReverseBytes);
                        objArr3[1] = Integer.valueOf(iReverseBytes2);
                        throw new DecompressionException(String.format("stream corrupted: compressedLength(%d) and decompressedLength(%d) mismatch", objArr3));
                    }
                    int iReverseBytes3 = Integer.reverseBytes(byteBuf.readInt());
                    if (iReverseBytes2 == 0 && iReverseBytes == 0) {
                        if (iReverseBytes3 != 0) {
                            throw new DecompressionException("stream corrupted: checksum error");
                        }
                        this.currentState = State.FINISHED;
                        this.decompressor = null;
                        this.checksum = null;
                        return;
                    }
                    this.blockType = i2;
                    this.compressedLength = iReverseBytes;
                    this.decompressedLength = iReverseBytes2;
                    this.currentChecksum = iReverseBytes3;
                    this.currentState = State.DECOMPRESS_DATA;
                    break;
                case 2:
                    r4 = this.blockType;
                    int i4 = this.compressedLength;
                    int i5 = this.decompressedLength;
                    int i6 = this.currentChecksum;
                    if (byteBuf.readableBytes() < i4) {
                        return;
                    }
                    ByteBufChecksum byteBufChecksum = this.checksum;
                    ReferenceCounted referenceCounted = null;
                    try {
                        try {
                            if (r4 == 16) {
                                byteBufRetainedSlice = byteBuf.retainedSlice(byteBuf.readerIndex(), i5);
                            } else {
                                if (r4 != 32) {
                                    Object[] objArr4 = new Object[3];
                                    objArr4[0] = Integer.valueOf((int) r4);
                                    objArr4[1] = 16;
                                    objArr4[2] = 32;
                                    throw new DecompressionException(String.format("unexpected blockType: %d (expected: %d or %d)", objArr4));
                                }
                                ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(i5, i5);
                                byteBufRetainedSlice = byteBufBuffer;
                                this.decompressor.decompress(CompressionUtil.safeNioBuffer(byteBuf), byteBufRetainedSlice.internalNioBuffer(byteBufRetainedSlice.writerIndex(), i5));
                                byteBufBuffer.writerIndex(byteBufBuffer.writerIndex() + i5);
                            }
                            byteBuf.skipBytes(i4);
                            if (byteBufChecksum != null) {
                                CompressionUtil.checkChecksum(byteBufChecksum, byteBufRetainedSlice, i6);
                            }
                            list.add(byteBufRetainedSlice);
                            this.currentState = State.INIT_BLOCK;
                            return;
                        } catch (LZ4Exception e) {
                            throw new DecompressionException((Throwable) e);
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            referenceCounted.release();
                        }
                        throw th;
                    }
                case 3:
                case 4:
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                default:
                    throw new IllegalStateException();
            }
        } catch (Exception e2) {
            e2.currentState = State.CORRUPTED;
            throw r4;
        }
    }

    public boolean isClosed() {
        return this.currentState == State.FINISHED;
    }
}
