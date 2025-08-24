package io.netty.handler.codec;

import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ByteProcessor;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/LineBasedFrameDecoder.class */
public class LineBasedFrameDecoder extends ByteToMessageDecoder {
    private final int maxLength;
    private final boolean failFast;
    private final boolean stripDelimiter;
    private boolean discarding;
    private int discardedBytes;
    private int offset;

    public LineBasedFrameDecoder(int i) {
        this(i, true, false);
    }

    public LineBasedFrameDecoder(int i, boolean z, boolean z2) {
        this.maxLength = i;
        this.failFast = z2;
        this.stripDelimiter = z;
    }

    private void fail(ChannelHandlerContext channelHandlerContext, int i) {
        fail(channelHandlerContext, String.valueOf(i));
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str) {
        channelHandlerContext.fireExceptionCaught((Throwable) new TooLongFrameException("frame length (" + str + ") exceeds the allowed maximum (" + this.maxLength + ')'));
    }

    private int findEndOfLine(ByteBuf byteBuf) {
        int i = byteBuf.readableBytes();
        int i2 = byteBuf.readerIndex();
        int i3 = this.offset;
        int iForEachByte = byteBuf.forEachByte(i2 + i3, i - i3, ByteProcessor.FIND_LF);
        int i4 = iForEachByte;
        if (iForEachByte >= 0) {
            this.offset = 0;
            if (i4 > 0 && byteBuf.getByte(i4 - 1) == 13) {
                i4--;
            }
        } else {
            this.offset = i;
        }
        return i4;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        ByteBuf retainedSlice;
        int iFindEndOfLine = findEndOfLine(byteBuf);
        if (this.discarding) {
            if (iFindEndOfLine < 0) {
                this.discardedBytes = byteBuf.readableBytes() + this.discardedBytes;
                byteBuf.readerIndex(byteBuf.writerIndex());
                this.offset = 0;
                return null;
            }
            int i = (this.discardedBytes + iFindEndOfLine) - byteBuf.readerIndex();
            byteBuf.readerIndex(iFindEndOfLine + (byteBuf.getByte(iFindEndOfLine) == 13 ? 2 : 1));
            this.discardedBytes = 0;
            this.discarding = false;
            if (this.failFast) {
                return null;
            }
            fail(channelHandlerContext, i);
            return null;
        }
        if (iFindEndOfLine >= 0) {
            int i2 = iFindEndOfLine - byteBuf.readerIndex();
            int i3 = byteBuf.getByte(iFindEndOfLine) == 13 ? 2 : 1;
            if (i2 > this.maxLength) {
                byteBuf.readerIndex(iFindEndOfLine + i3);
                fail(channelHandlerContext, i2);
                return null;
            }
            if (this.stripDelimiter) {
                retainedSlice = byteBuf.readRetainedSlice(i2);
                byteBuf.skipBytes(i3);
            } else {
                retainedSlice = byteBuf.readRetainedSlice(i2 + i3);
            }
            return retainedSlice;
        }
        int i4 = byteBuf.readableBytes();
        if (i4 <= this.maxLength) {
            return null;
        }
        this.discardedBytes = i4;
        byteBuf.readerIndex(byteBuf.writerIndex());
        this.discarding = true;
        this.offset = 0;
        if (!this.failFast) {
            return null;
        }
        fail(channelHandlerContext, p0.a("over ").append(this.discardedBytes).toString());
        return null;
    }
}
