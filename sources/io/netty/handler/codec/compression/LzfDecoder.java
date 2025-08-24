package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkDecoder;
import com.ning.compress.lzf.util.ChunkDecoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/LzfDecoder.class */
public class LzfDecoder extends ByteToMessageDecoder {
    private static final short MAGIC_NUMBER = 23126;
    private State currentState;
    private ChunkDecoder decoder;
    private BufferRecycler recycler;
    private int chunkLength;
    private int originalLength;
    private boolean isCompressed;

    /* renamed from: io.netty.handler.codec.compression.LzfDecoder$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/LzfDecoder$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State = iArr;
            try {
                iArr[State.INIT_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.INIT_ORIGINAL_LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.DECOMPRESS_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.CORRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/LzfDecoder$State.class */
    public enum State {
        INIT_BLOCK,
        INIT_ORIGINAL_LENGTH,
        DECOMPRESS_DATA,
        CORRUPTED
    }

    public LzfDecoder() {
        this(false);
    }

    public LzfDecoder(boolean z) {
        this.currentState = State.INIT_BLOCK;
        this.decoder = z ? ChunkDecoderFactory.safeInstance() : ChunkDecoderFactory.optimalInstance();
        this.recycler = BufferRecycler.instance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.handler.codec.compression.LzfDecoder, java.lang.Exception] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        byte[] bArrArray;
        int iArrayOffset;
        LzfDecoder lzfDecoder;
        State state;
        try {
            switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[this.currentState.ordinal()]) {
                case 1:
                    if (byteBuf.readableBytes() < 5) {
                        return;
                    }
                    if (byteBuf.readUnsignedShort() != MAGIC_NUMBER) {
                        throw new DecompressionException("unexpected block identifier");
                    }
                    byte b = byteBuf.readByte();
                    if (b == 0) {
                        lzfDecoder = this;
                        lzfDecoder.isCompressed = false;
                        state = State.DECOMPRESS_DATA;
                    } else {
                        if (b != 1) {
                            Object[] objArr = new Object[3];
                            objArr[0] = Integer.valueOf(b);
                            objArr[1] = 0;
                            objArr[2] = 1;
                            throw new DecompressionException(String.format("unknown type of chunk: %d (expected: %d or %d)", objArr));
                        }
                        lzfDecoder = this;
                        lzfDecoder.isCompressed = true;
                        state = State.INIT_ORIGINAL_LENGTH;
                    }
                    lzfDecoder.currentState = state;
                    this.chunkLength = byteBuf.readUnsignedShort();
                    if (b != 1) {
                        return;
                    }
                case 2:
                    if (byteBuf.readableBytes() < 2) {
                        return;
                    }
                    this.originalLength = byteBuf.readUnsignedShort();
                    this.currentState = State.DECOMPRESS_DATA;
                case 3:
                    int i = this.chunkLength;
                    if (byteBuf.readableBytes() < i) {
                        return;
                    }
                    int i2 = this.originalLength;
                    if (this.isCompressed) {
                        int i3 = byteBuf.readerIndex();
                        if (byteBuf.hasArray()) {
                            bArrArray = byteBuf.array();
                            iArrayOffset = byteBuf.arrayOffset() + i3;
                        } else {
                            byte[] bArrAllocInputBuffer = this.recycler.allocInputBuffer(i);
                            bArrArray = bArrAllocInputBuffer;
                            byteBuf.getBytes(i3, bArrAllocInputBuffer, 0, i);
                            iArrayOffset = 0;
                        }
                        ByteBuf byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i2, i2);
                        byte[] bArrArray2 = byteBufHeapBuffer.array();
                        int iArrayOffset2 = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                        try {
                            this.decoder.decodeChunk(bArrArray, iArrayOffset, bArrArray2, iArrayOffset2, iArrayOffset2 + i2);
                            byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i2);
                            list.add(byteBufHeapBuffer);
                            byteBuf.skipBytes(i);
                            if (!byteBuf.hasArray()) {
                                this.recycler.releaseInputBuffer(bArrArray);
                            }
                        } catch (Throwable th) {
                            byteBufHeapBuffer.release();
                            throw th;
                        }
                    } else if (i > 0) {
                        list.add(byteBuf.readRetainedSlice(i));
                    }
                    this.currentState = State.INIT_BLOCK;
                    return;
                case 4:
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                default:
                    throw new IllegalStateException();
            }
        } catch (Exception e) {
            e.currentState = State.CORRUPTED;
            e.decoder = null;
            e.recycler = null;
            throw byteBuf;
        }
    }
}
