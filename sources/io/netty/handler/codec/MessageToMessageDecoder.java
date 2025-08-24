package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/MessageToMessageDecoder.class */
public abstract class MessageToMessageDecoder<I> extends ChannelInboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    public MessageToMessageDecoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageDecoder.class, "I");
    }

    public MessageToMessageDecoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }

    public boolean acceptInboundMessage(Object obj) {
        return this.matcher.match(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, java.lang.Throwable] */
    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        CodecOutputList codecOutputListNewInstance = CodecOutputList.newInstance();
        try {
            try {
                ?? AcceptInboundMessage = acceptInboundMessage(obj);
                if (AcceptInboundMessage != 0) {
                    try {
                        decode(channelHandlerContext, obj, codecOutputListNewInstance);
                        ReferenceCountUtil.release(obj);
                    } catch (Throwable th) {
                        ReferenceCountUtil.release(th);
                        throw AcceptInboundMessage;
                    }
                } else {
                    codecOutputListNewInstance.add(obj);
                }
            } catch (DecoderException unused) {
                throw this;
            } catch (Exception e) {
                throw new DecoderException(e);
            }
        } finally {
            int size = codecOutputListNewInstance.size();
            for (int i = 0; i < size; i++) {
                channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i));
            }
            codecOutputListNewInstance.recycle();
        }
    }

    public abstract void decode(ChannelHandlerContext channelHandlerContext, I i, List<Object> list);
}
