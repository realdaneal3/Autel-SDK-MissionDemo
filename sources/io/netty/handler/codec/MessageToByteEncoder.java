package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.util.internal.TypeParameterMatcher;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/MessageToByteEncoder.class */
public abstract class MessageToByteEncoder<I> extends ChannelOutboundHandlerAdapter {
    private final TypeParameterMatcher matcher;
    private final boolean preferDirect;

    public MessageToByteEncoder() {
        this(true);
    }

    public MessageToByteEncoder(Class<? extends I> cls) {
        this(cls, true);
    }

    public MessageToByteEncoder(boolean z) {
        this.matcher = TypeParameterMatcher.find(this, MessageToByteEncoder.class, "I");
        this.preferDirect = z;
    }

    public MessageToByteEncoder(Class<? extends I> cls, boolean z) {
        this.matcher = TypeParameterMatcher.get(cls);
        this.preferDirect = z;
    }

    public boolean acceptOutboundMessage(Object obj) {
        return this.matcher.match(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        throw io.netty.util.ReferenceCountUtil.release(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        throw r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, java.lang.Throwable] */
    @Override // io.netty.channel.ChannelOutboundHandlerAdapter, io.netty.channel.ChannelOutboundHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(io.netty.channel.ChannelHandlerContext r9, java.lang.Object r10, io.netty.channel.ChannelPromise r11) {
        /*
            r8 = this;
            r0 = r8
            r1 = r10
            r2 = 0
            r12 = r2
            boolean r0 = r0.acceptOutboundMessage(r1)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            if (r0 == 0) goto L55
            r0 = r10
            r1 = r8
            r2 = r9
            r3 = r8
            r4 = r9
            r5 = r8
            boolean r5 = r5.preferDirect     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            r6 = r10
            r7 = r5; r5 = r6; r6 = r7;      // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            io.netty.buffer.ByteBuf r3 = r3.allocateBuffer(r4, r5, r6)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            r12 = r3
            r3 = r10
            r4 = r12
            r1.encode(r2, r3, r4)     // Catch: java.lang.Throwable -> L4f
            boolean r0 = io.netty.util.ReferenceCountUtil.release(r0)     // Catch: java.lang.Throwable -> L4f java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            r0 = r12
            boolean r0 = r0.isReadable()     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            if (r0 == 0) goto L3a
            r0 = r9
            r1 = r12
            r2 = r11
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
        L36:
            goto L60
        L3a:
            r0 = r9
            r1 = r12
            boolean r1 = r1.release()     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            io.netty.buffer.ByteBuf r1 = io.netty.buffer.Unpooled.EMPTY_BUFFER     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            r2 = r11
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            goto L36
        L4f:
            r1 = move-exception
            boolean r1 = io.netty.util.ReferenceCountUtil.release(r1)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            throw r0     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
        L55:
            r0 = r9
            r1 = r10
            r2 = r11
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L61 io.netty.handler.codec.EncoderException -> L6b
            goto L36
        L60:
            return
        L61:
            r8 = move-exception
            io.netty.handler.codec.EncoderException r0 = new io.netty.handler.codec.EncoderException     // Catch: java.lang.Throwable -> L6c
            r1 = r0
            r2 = r8
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L6c
            throw r0     // Catch: java.lang.Throwable -> L6c
        L6b:
            throw r0     // Catch: java.lang.Throwable -> L6c java.lang.Throwable -> L6c
        L6c:
            r8 = move-exception
            r0 = r12
            if (r0 == 0) goto L7a
            r0 = r12
            boolean r0 = r0.release()
        L7a:
            r0 = r8
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.MessageToByteEncoder.write(io.netty.channel.ChannelHandlerContext, java.lang.Object, io.netty.channel.ChannelPromise):void");
    }

    public ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, I i, boolean z) {
        return z ? channelHandlerContext.alloc().ioBuffer() : channelHandlerContext.alloc().heapBuffer();
    }

    public abstract void encode(ChannelHandlerContext channelHandlerContext, I i, ByteBuf byteBuf);

    public boolean isPreferDirect() {
        return this.preferDirect;
    }
}
