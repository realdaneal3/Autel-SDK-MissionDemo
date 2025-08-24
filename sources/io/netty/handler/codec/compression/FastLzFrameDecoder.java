package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.internal.EmptyArrays;
import java.util.List;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/FastLzFrameDecoder.class */
public class FastLzFrameDecoder extends ByteToMessageDecoder {
    private State currentState;
    private final Checksum checksum;
    private int chunkLength;
    private int originalLength;
    private boolean isCompressed;
    private boolean hasChecksum;
    private int currentChecksum;

    /* renamed from: io.netty.handler.codec.compression.FastLzFrameDecoder$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/FastLzFrameDecoder$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State = iArr;
            try {
                iArr[State.INIT_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.INIT_BLOCK_PARAMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.DECOMPRESS_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.CORRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/FastLzFrameDecoder$State.class */
    public enum State {
        INIT_BLOCK,
        INIT_BLOCK_PARAMS,
        DECOMPRESS_DATA,
        CORRUPTED
    }

    public FastLzFrameDecoder() {
        this(false);
    }

    public FastLzFrameDecoder(boolean z) {
        Adler32 adler32;
        if (z) {
            adler32 = adler32;
            Adler32 adler322 = new Adler32();
        } else {
            adler32 = null;
        }
        this(adler32);
    }

    public FastLzFrameDecoder(Checksum checksum) {
        this.currentState = State.INIT_BLOCK;
        this.checksum = checksum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.handler.codec.compression.FastLzFrameDecoder, java.lang.Exception] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        ByteBuf byteBuf2;
        byte[] bArrArray;
        ?? r0;
        int i;
        byte[] bArrArray2;
        int iArrayOffset;
        try {
            switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[this.currentState.ordinal()]) {
                case 1:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    if (byteBuf.readUnsignedMedium() != 4607066) {
                        throw new DecompressionException("unexpected block identifier");
                    }
                    byte b = byteBuf.readByte();
                    this.isCompressed = (b & 1) == 1;
                    this.hasChecksum = (b & 16) == 16;
                    this.currentState = State.INIT_BLOCK_PARAMS;
                case 2:
                    int i2 = byteBuf.readableBytes();
                    int i3 = 2 + (this.isCompressed ? 2 : 0);
                    boolean z = this.hasChecksum;
                    if (i2 < i3 + (z ? 4 : 0)) {
                        return;
                    }
                    this.currentChecksum = z ? byteBuf.readInt() : 0;
                    int unsignedShort = byteBuf.readUnsignedShort();
                    int unsignedShort2 = unsignedShort;
                    this.chunkLength = unsignedShort;
                    if (this.isCompressed) {
                        unsignedShort2 = byteBuf.readUnsignedShort();
                    }
                    this.originalLength = unsignedShort2;
                    this.currentState = State.DECOMPRESS_DATA;
                case 3:
                    int i4 = this.chunkLength;
                    if (byteBuf.readableBytes() < i4) {
                        return;
                    }
                    int i5 = byteBuf.readerIndex();
                    int i6 = this.originalLength;
                    if (i6 != 0) {
                        ByteBuf byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i6, i6);
                        byteBuf2 = byteBufHeapBuffer;
                        bArrArray = byteBufHeapBuffer.array();
                        int iArrayOffset2 = byteBufHeapBuffer.arrayOffset() + byteBuf2.writerIndex();
                        i = iArrayOffset2;
                        r0 = iArrayOffset2;
                    } else {
                        byteBuf2 = null;
                        bArrArray = EmptyArrays.EMPTY_BYTES;
                        r0 = 0;
                        i = 0;
                    }
                    try {
                        if (this.isCompressed) {
                            if (byteBuf.hasArray()) {
                                bArrArray2 = byteBuf.array();
                                iArrayOffset = byteBuf.arrayOffset() + i5;
                            } else {
                                byte[] bArr = new byte[i4];
                                bArrArray2 = bArr;
                                byteBuf.getBytes(i5, bArr);
                                iArrayOffset = 0;
                            }
                            int iDecompress = FastLz.decompress(bArrArray2, iArrayOffset, i4, bArrArray, i, i6);
                            if (i6 != iDecompress) {
                                Object[] objArr = new Object[2];
                                objArr[0] = Integer.valueOf(i6);
                                objArr[1] = Integer.valueOf(iDecompress);
                                throw new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", objArr));
                            }
                        } else {
                            byteBuf.getBytes(i5, bArrArray, i, i4);
                        }
                        Checksum checksum = this.checksum;
                        if (this.hasChecksum && checksum != null) {
                            checksum.reset();
                            checksum.update(bArrArray, i, i6);
                            int value = (int) checksum.getValue();
                            if (value != this.currentChecksum) {
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = Integer.valueOf(value);
                                objArr2[1] = Integer.valueOf(this.currentChecksum);
                                throw new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", objArr2));
                            }
                        }
                        if (byteBuf2 != null) {
                            ByteBuf byteBuf3 = byteBuf2;
                            byteBuf3.writerIndex(byteBuf3.writerIndex() + i6);
                            list.add(byteBuf3);
                        }
                        byteBuf.skipBytes(i4);
                        this.currentState = State.INIT_BLOCK;
                        return;
                    } catch (Throwable th) {
                        if (byteBuf2 != null) {
                            byteBuf2.release();
                        }
                        throw th;
                    }
                case 4:
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                default:
                    throw new IllegalStateException();
            }
        } catch (Exception e) {
            e.currentState = State.CORRUPTED;
            throw r0;
        }
    }
}
