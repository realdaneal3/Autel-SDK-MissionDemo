package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.handler.codec.marshalling.LimitingByteInput;
import java.util.List;
import org.jboss.marshalling.ByteInput;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/marshalling/CompatibleMarshallingDecoder.class */
public class CompatibleMarshallingDecoder extends ReplayingDecoder<Void> {
    public final UnmarshallerProvider provider;
    public final int maxObjectSize;
    private boolean discardingTooLongFrame;

    public CompatibleMarshallingDecoder(UnmarshallerProvider unmarshallerProvider, int i) {
        this.provider = unmarshallerProvider;
        this.maxObjectSize = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jboss.marshalling.ByteInput */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws ByteInput {
        if (this.discardingTooLongFrame) {
            byteBuf.skipBytes(actualReadableBytes());
            checkpoint();
            return;
        }
        ByteInput unmarshaller = this.provider.getUnmarshaller(channelHandlerContext);
        ByteInput byteInput = channelBufferByteInput;
        ByteInput channelBufferByteInput = new ChannelBufferByteInput(byteBuf);
        int i = this.maxObjectSize;
        ByteInput tooLongFrameException = i;
        if (i != 2147483647) {
            LimitingByteInput limitingByteInput = new LimitingByteInput(byteInput, this.maxObjectSize);
            byteInput = limitingByteInput;
            tooLongFrameException = limitingByteInput;
        }
        try {
            try {
                tooLongFrameException = unmarshaller;
                unmarshaller.start(byteInput);
                Object object = unmarshaller.readObject();
                unmarshaller.finish();
                list.add(object);
                tooLongFrameException.close();
            } catch (LimitingByteInput.TooBigObjectException unused) {
                this.discardingTooLongFrame = true;
                tooLongFrameException = new TooLongFrameException();
                throw tooLongFrameException;
            }
        } catch (Throwable unused2) {
            unmarshaller.close();
            throw tooLongFrameException;
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws ByteInput {
        int i = byteBuf.readableBytes();
        if (i != 0) {
            if (i == 1 && byteBuf.getByte(byteBuf.readerIndex()) == 121) {
                byteBuf.skipBytes(1);
            } else {
                decode(channelHandlerContext, byteBuf, list);
            }
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        if (th instanceof TooLongFrameException) {
            channelHandlerContext.close();
        } else {
            super.exceptionCaught(channelHandlerContext, th);
        }
    }
}
