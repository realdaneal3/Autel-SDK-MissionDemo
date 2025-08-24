package io.netty.handler.codec;

import com.autel.base.proguard.m;
import com.autel.base.proguard.w;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;

@ChannelHandler.Sharable
/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/LengthFieldPrepender.class */
public class LengthFieldPrepender extends MessageToMessageEncoder<ByteBuf> {
    private final ByteOrder byteOrder;
    private final int lengthFieldLength;
    private final boolean lengthIncludesLengthFieldLength;
    private final int lengthAdjustment;

    public LengthFieldPrepender(int i) {
        this(i, false);
    }

    public LengthFieldPrepender(int i, boolean z) {
        this(i, 0, z);
    }

    public LengthFieldPrepender(int i, int i2) {
        this(i, i2, false);
    }

    public LengthFieldPrepender(int i, int i2, boolean z) {
        this(ByteOrder.BIG_ENDIAN, i, i2, z);
    }

    public LengthFieldPrepender(ByteOrder byteOrder, int i, int i2, boolean z) {
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 8) {
            throw new IllegalArgumentException(m.a("lengthFieldLength must be either 1, 2, 3, 4, or 8: ", i));
        }
        ObjectUtil.checkNotNull(byteOrder, "byteOrder");
        this.byteOrder = byteOrder;
        this.lengthFieldLength = i;
        this.lengthIncludesLengthFieldLength = z;
        this.lengthAdjustment = i2;
    }

    /* renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        int i = byteBuf.readableBytes() + this.lengthAdjustment;
        if (this.lengthIncludesLengthFieldLength) {
            i += this.lengthFieldLength;
        }
        if (i < 0) {
            throw new IllegalArgumentException(w.a("Adjusted frame length (", i, ") is less than zero"));
        }
        int i2 = this.lengthFieldLength;
        if (i2 != 8) {
            switch (i2) {
                case 1:
                    if (i >= 256) {
                        throw new IllegalArgumentException(m.a("length does not fit into a byte: ", i));
                    }
                    list.add(channelHandlerContext.alloc().buffer(1).order(this.byteOrder).writeByte((byte) i));
                    break;
                case 2:
                    if (i >= 65536) {
                        throw new IllegalArgumentException(m.a("length does not fit into a short integer: ", i));
                    }
                    list.add(channelHandlerContext.alloc().buffer(2).order(this.byteOrder).writeShort((short) i));
                    break;
                case 3:
                    if (i >= 16777216) {
                        throw new IllegalArgumentException(m.a("length does not fit into a medium integer: ", i));
                    }
                    list.add(channelHandlerContext.alloc().buffer(3).order(this.byteOrder).writeMedium(i));
                    break;
                case 4:
                    list.add(channelHandlerContext.alloc().buffer(4).order(this.byteOrder).writeInt(i));
                    break;
                default:
                    throw new Error("should not reach here");
            }
        } else {
            list.add(channelHandlerContext.alloc().buffer(8).order(this.byteOrder).writeLong(i));
        }
        list.add(byteBuf.retain());
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List list) {
        encode2(channelHandlerContext, byteBuf, (List<Object>) list);
    }
}
