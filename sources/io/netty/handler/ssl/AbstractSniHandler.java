package io.netty.handler.ssl;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/AbstractSniHandler.class */
public abstract class AbstractSniHandler<T> extends ByteToMessageDecoder implements ChannelOutboundHandler {
    private static final int MAX_SSL_RECORDS = 4;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractSniHandler.class);
    private boolean handshakeFailed;
    private boolean suppressRead;
    private boolean readPending;

    private void select(final ChannelHandlerContext channelHandlerContext, final String str) {
        Future<T> futureLookup = lookup(channelHandlerContext, str);
        if (futureLookup.isDone()) {
            fireSniCompletionEvent(channelHandlerContext, str, futureLookup);
            onLookupComplete(channelHandlerContext, str, futureLookup);
        } else {
            this.suppressRead = true;
            futureLookup.addListener2(new FutureListener<T>() { // from class: io.netty.handler.ssl.AbstractSniHandler.1
                /* JADX WARN: Removed duplicated region for block: B:17:0x0068 A[DONT_GENERATE] */
                /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
                @Override // io.netty.util.concurrent.GenericFutureListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void operationComplete(io.netty.util.concurrent.Future<T> r7) {
                    /*
                        r6 = this;
                        r0 = r6
                        r1 = r0
                        r2 = r1
                        io.netty.handler.ssl.AbstractSniHandler r2 = io.netty.handler.ssl.AbstractSniHandler.this     // Catch: java.lang.Throwable -> L7c
                        r3 = 0
                        boolean r2 = io.netty.handler.ssl.AbstractSniHandler.access$002(r2, r3)     // Catch: java.lang.Throwable -> L7c
                        io.netty.handler.ssl.AbstractSniHandler r1 = io.netty.handler.ssl.AbstractSniHandler.this     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r2 = r6
                        r3 = r2
                        io.netty.channel.ChannelHandlerContext r3 = r8     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r8 = r3
                        java.lang.String r2 = r9     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r3 = r8
                        r4 = r2; r2 = r3; r3 = r4;      // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r4 = r7
                        io.netty.handler.ssl.AbstractSniHandler.access$100(r1, r2, r3, r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        io.netty.handler.ssl.AbstractSniHandler r0 = io.netty.handler.ssl.AbstractSniHandler.this     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r1 = r6
                        r2 = r1
                        io.netty.channel.ChannelHandlerContext r2 = r8     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r8 = r2
                        java.lang.String r1 = r9     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r2 = r8
                        r3 = r1; r1 = r2; r2 = r3;      // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        r3 = r7
                        r0.onLookupComplete(r1, r2, r3)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L41 io.netty.handler.codec.DecoderException -> L56
                        goto L5e
                    L32:
                        r7 = move-exception
                        r0 = r6
                        io.netty.channel.ChannelHandlerContext r0 = r8     // Catch: java.lang.Throwable -> L7c
                    L37:
                        r1 = r7
                        io.netty.channel.ChannelHandlerContext r0 = r0.fireExceptionCaught(r1)     // Catch: java.lang.Throwable -> L7c
                    L3d:
                        goto L5e
                    L41:
                        r7 = move-exception
                        r0 = r6
                        io.netty.channel.ChannelHandlerContext r0 = r8     // Catch: java.lang.Throwable -> L7c
                        io.netty.handler.codec.DecoderException r1 = new io.netty.handler.codec.DecoderException     // Catch: java.lang.Throwable -> L7c
                        r2 = r1
                        r3 = r7
                        r2.<init>(r3)     // Catch: java.lang.Throwable -> L7c
                        io.netty.channel.ChannelHandlerContext r0 = r0.fireExceptionCaught(r1)     // Catch: java.lang.Throwable -> L7c
                        goto L3d
                    L56:
                        r7 = move-exception
                        r0 = r6
                        io.netty.channel.ChannelHandlerContext r0 = r8     // Catch: java.lang.Throwable -> L7c
                        goto L37
                    L5e:
                        r0 = r6
                        io.netty.handler.ssl.AbstractSniHandler r0 = io.netty.handler.ssl.AbstractSniHandler.this
                        boolean r0 = io.netty.handler.ssl.AbstractSniHandler.access$200(r0)
                        if (r0 == 0) goto L7b
                        r0 = r6
                        r1 = r0
                        io.netty.handler.ssl.AbstractSniHandler r1 = io.netty.handler.ssl.AbstractSniHandler.this
                        r2 = 0
                        boolean r1 = io.netty.handler.ssl.AbstractSniHandler.access$202(r1, r2)
                        io.netty.channel.ChannelHandlerContext r0 = r8
                        io.netty.channel.ChannelHandlerContext r0 = r0.read()
                    L7b:
                        return
                    L7c:
                        r7 = move-exception
                        r0 = r6
                        io.netty.handler.ssl.AbstractSniHandler r0 = io.netty.handler.ssl.AbstractSniHandler.this
                        boolean r0 = io.netty.handler.ssl.AbstractSniHandler.access$200(r0)
                        if (r0 == 0) goto L9a
                        r0 = r6
                        r1 = r0
                        io.netty.handler.ssl.AbstractSniHandler r1 = io.netty.handler.ssl.AbstractSniHandler.this
                        r2 = 0
                        boolean r1 = io.netty.handler.ssl.AbstractSniHandler.access$202(r1, r2)
                        io.netty.channel.ChannelHandlerContext r0 = r8
                        io.netty.channel.ChannelHandlerContext r0 = r0.read()
                    L9a:
                        r0 = r7
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.AbstractSniHandler.AnonymousClass1.operationComplete(io.netty.util.concurrent.Future):void");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireSniCompletionEvent(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) {
        Throwable thCause = future.cause();
        if (thCause == null) {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str));
        } else {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str, thCause));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void decode(io.netty.channel.ChannelHandlerContext r11, io.netty.buffer.ByteBuf r12, java.util.List<java.lang.Object> r13) throws io.netty.handler.ssl.NotSslRecordException {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.AbstractSniHandler.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    public abstract Future<T> lookup(ChannelHandlerContext channelHandlerContext, String str);

    public abstract void onLookupComplete(ChannelHandlerContext channelHandlerContext, String str, Future<T> future);

    @Override // io.netty.channel.ChannelOutboundHandler
    public void read(ChannelHandlerContext channelHandlerContext) {
        if (this.suppressRead) {
            this.readPending = true;
        } else {
            channelHandlerContext.read();
        }
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        channelHandlerContext.disconnect(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        channelHandlerContext.close(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        channelHandlerContext.deregister(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        channelHandlerContext.write(obj, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void flush(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.flush();
    }
}
