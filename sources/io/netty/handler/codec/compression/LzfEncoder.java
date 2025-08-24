package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/LzfEncoder.class */
public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final ChunkEncoder encoder;
    private final BufferRecycler recycler;

    public LzfEncoder() {
        this(false, FastLz.MAX_CHUNK_LENGTH);
    }

    public LzfEncoder(boolean z) {
        this(z, FastLz.MAX_CHUNK_LENGTH);
    }

    public LzfEncoder(int i) {
        this(false, i);
    }

    public LzfEncoder(boolean z, int i) {
        super(false);
        if (i < 16 || i > 65535) {
            throw new IllegalArgumentException("totalLength: " + i + " (expected: 16-" + FastLz.MAX_CHUNK_LENGTH + ')');
        }
        this.encoder = z ? ChunkEncoderFactory.safeNonAllocatingInstance(i) : ChunkEncoderFactory.optimalNonAllocatingInstance(i);
        this.recycler = BufferRecycler.instance();
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) {
        byte[] bArrArray;
        int iArrayOffset;
        int i = byteBuf.readableBytes();
        int i2 = byteBuf.readerIndex();
        if (byteBuf.hasArray()) {
            bArrArray = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i2;
        } else {
            byte[] bArrAllocInputBuffer = this.recycler.allocInputBuffer(i);
            bArrArray = bArrAllocInputBuffer;
            byteBuf.getBytes(i2, bArrAllocInputBuffer, 0, i);
            iArrayOffset = 0;
        }
        byteBuf2.ensureWritable(LZFEncoder.estimateMaxWorkspaceSize(i));
        byte[] bArrArray2 = byteBuf2.array();
        int iWriterIndex = byteBuf2.writerIndex() + byteBuf2.arrayOffset();
        byteBuf2.writerIndex(byteBuf2.writerIndex() + (LZFEncoder.appendEncoded(this.encoder, bArrArray, iArrayOffset, i, bArrArray2, iWriterIndex) - iWriterIndex));
        byteBuf.skipBytes(i);
        if (byteBuf.hasArray()) {
            return;
        }
        this.recycler.releaseInputBuffer(bArrArray);
    }
}
