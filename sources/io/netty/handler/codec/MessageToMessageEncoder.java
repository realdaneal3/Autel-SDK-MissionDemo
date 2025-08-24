package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/MessageToMessageEncoder.class */
public abstract class MessageToMessageEncoder<I> extends ChannelOutboundHandlerAdapter {
    private final TypeParameterMatcher matcher;

    public MessageToMessageEncoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageEncoder.class, "I");
    }

    public MessageToMessageEncoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }

    private static void writeVoidPromise(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList) {
        ChannelPromise channelPromiseVoidPromise = channelHandlerContext.voidPromise();
        for (int i = 0; i < codecOutputList.size(); i++) {
            channelHandlerContext.write(codecOutputList.getUnsafe(i), channelPromiseVoidPromise);
        }
    }

    private static void writePromiseCombiner(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList, ChannelPromise channelPromise) {
        PromiseCombiner promiseCombiner = new PromiseCombiner();
        for (int i = 0; i < codecOutputList.size(); i++) {
            promiseCombiner.add(channelHandlerContext.write(codecOutputList.getUnsafe(i)));
        }
        promiseCombiner.finish(channelPromise);
    }

    public boolean acceptOutboundMessage(Object obj) {
        return this.matcher.match(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.channel.ChannelOutboundHandlerAdapter, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        CodecOutputList codecOutputListNewInstance = null;
        try {
            try {
                if (acceptOutboundMessage(obj)) {
                    codecOutputListNewInstance = CodecOutputList.newInstance();
                    try {
                        encode(channelHandlerContext, obj, codecOutputListNewInstance);
                        ReferenceCountUtil.release(obj);
                        if (codecOutputListNewInstance.isEmpty()) {
                            codecOutputListNewInstance.recycle();
                            throw new EncoderException(StringUtil.simpleClassName(this) + " must produce at least one message.");
                        }
                    } catch (Throwable th) {
                        ReferenceCountUtil.release(th);
                        throw obj;
                    }
                } else {
                    channelHandlerContext.write(obj, channelPromise);
                }
                if (codecOutputListNewInstance != null) {
                    int size = codecOutputListNewInstance.size() - 1;
                    if (size == 0) {
                        channelHandlerContext.write(codecOutputListNewInstance.getUnsafe(0), channelPromise);
                    } else if (size > 0) {
                        if (channelPromise == channelHandlerContext.voidPromise()) {
                            writeVoidPromise(channelHandlerContext, codecOutputListNewInstance);
                        } else {
                            writePromiseCombiner(channelHandlerContext, codecOutputListNewInstance, channelPromise);
                        }
                    }
                    codecOutputListNewInstance.recycle();
                }
            } catch (EncoderException unused) {
                throw this;
            } catch (Throwable th2) {
                throw new EncoderException(th2);
            }
        } catch (Throwable th3) {
            if (0 != 0) {
                int size2 = codecOutputListNewInstance.size() - 1;
                if (size2 == 0) {
                    channelHandlerContext.write(codecOutputListNewInstance.getUnsafe(0), channelPromise);
                } else if (size2 > 0) {
                    if (channelPromise == channelHandlerContext.voidPromise()) {
                        writeVoidPromise(channelHandlerContext, null);
                    } else {
                        writePromiseCombiner(channelHandlerContext, null, channelPromise);
                    }
                }
                codecOutputListNewInstance.recycle();
            }
            throw th3;
        }
    }

    public abstract void encode(ChannelHandlerContext channelHandlerContext, I i, List<Object> list);
}
