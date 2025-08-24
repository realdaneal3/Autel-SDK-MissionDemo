package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/ByteToMessageDecoder.class */
public abstract class ByteToMessageDecoder extends ChannelInboundHandlerAdapter {
    public static final Cumulator MERGE_CUMULATOR = new Cumulator() { // from class: io.netty.handler.codec.ByteToMessageDecoder.1
        /* JADX WARN: Type inference failed for: r0v5, types: [io.netty.buffer.ByteBuf, java.lang.Throwable] */
        @Override // io.netty.handler.codec.ByteToMessageDecoder.Cumulator
        public ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
            ?? r0;
            try {
                if (byteBuf.writerIndex() > byteBuf.maxCapacity() - byteBuf2.readableBytes() || byteBuf.refCnt() > 1 || byteBuf.isReadOnly()) {
                    byteBuf = ByteToMessageDecoder.expandCumulation(byteBufAllocator, byteBuf, byteBuf2.readableBytes());
                }
                r0 = byteBuf;
                byteBuf.writeBytes(byteBuf2);
                byteBuf2.release();
                return r0;
            } catch (Throwable th) {
                th.release();
                throw r0;
            }
        }
    };
    public static final Cumulator COMPOSITE_CUMULATOR = new Cumulator() { // from class: io.netty.handler.codec.ByteToMessageDecoder.2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.netty.handler.codec.ByteToMessageDecoder.Cumulator
        public ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
            CompositeByteBuf compositeByteBuf;
            try {
                if (byteBuf.refCnt() > 1) {
                    ByteBuf byteBufExpandCumulation = ByteToMessageDecoder.expandCumulation(byteBufAllocator, byteBuf, byteBuf2.readableBytes());
                    compositeByteBuf = byteBufExpandCumulation;
                    byteBufExpandCumulation.writeBytes(byteBuf2);
                } else {
                    if (byteBuf instanceof CompositeByteBuf) {
                        compositeByteBuf = (CompositeByteBuf) byteBuf;
                    } else {
                        CompositeByteBuf compositeByteBufCompositeBuffer = byteBufAllocator.compositeBuffer(Integer.MAX_VALUE);
                        compositeByteBuf = compositeByteBufCompositeBuffer;
                        compositeByteBufCompositeBuffer.addComponent(true, byteBuf);
                    }
                    compositeByteBuf.addComponent(true, byteBuf2);
                    byteBuf2 = null;
                }
                if (byteBuf2 != null) {
                    byteBuf2.release();
                }
                return compositeByteBuf;
            } catch (Throwable th) {
                if (byteBuf2 != null) {
                    byteBuf2.release();
                }
                throw th;
            }
        }
    };
    private static final byte STATE_INIT = 0;
    private static final byte STATE_CALLING_CHILD_DECODE = 1;
    private static final byte STATE_HANDLER_REMOVED_PENDING = 2;
    public ByteBuf cumulation;
    private boolean singleDecode;
    private boolean decodeWasNull;
    private boolean first;
    private int numReads;
    private Cumulator cumulator = MERGE_CUMULATOR;
    private byte decodeState = 0;
    private int discardAfterReads = 16;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/ByteToMessageDecoder$Cumulator.class */
    public interface Cumulator {
        ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2);
    }

    public ByteToMessageDecoder() {
        ensureNotSharable();
    }

    public static void fireChannelRead(ChannelHandlerContext channelHandlerContext, List<Object> list, int i) {
        if (list instanceof CodecOutputList) {
            fireChannelRead(channelHandlerContext, (CodecOutputList) list, i);
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            channelHandlerContext.fireChannelRead(list.get(i2));
        }
    }

    public static void fireChannelRead(ChannelHandlerContext channelHandlerContext, CodecOutputList codecOutputList, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            channelHandlerContext.fireChannelRead(codecOutputList.getUnsafe(i2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void channelInputClosed(io.netty.channel.ChannelHandlerContext r7, boolean r8) {
        /*
            r6 = this;
            r0 = r6
            r1 = r0
            r2 = r7
            io.netty.handler.codec.CodecOutputList r3 = io.netty.handler.codec.CodecOutputList.newInstance()
            r4 = r3
            r9 = r4
            r1.channelInputClosed(r2, r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L51 io.netty.handler.codec.DecoderException -> L5d
            io.netty.buffer.ByteBuf r0 = r0.cumulation     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L4c java.lang.Exception -> L51 io.netty.handler.codec.DecoderException -> L5d
            r1 = r0
            r10 = r1
            if (r0 == 0) goto L21
            r0 = r6
            r1 = r10
            boolean r1 = r1.release()     // Catch: java.lang.Throwable -> L47
            r1 = 0
            r0.cumulation = r1     // Catch: java.lang.Throwable -> L47
        L21:
            r0 = r9
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L47
            r1 = r0
            r6 = r1
            r1 = r7
            r2 = r9
            r3 = r6
            fireChannelRead(r1, r2, r3)     // Catch: java.lang.Throwable -> L47
            if (r0 <= 0) goto L37
            r0 = r7
            io.netty.channel.ChannelHandlerContext r0 = r0.fireChannelReadComplete()     // Catch: java.lang.Throwable -> L47
        L37:
            r0 = r8
            if (r0 == 0) goto L42
            r0 = r7
            io.netty.channel.ChannelHandlerContext r0 = r0.fireChannelInactive()     // Catch: java.lang.Throwable -> L47
        L42:
            r0 = r9
            r0.recycle()
            return
        L47:
            r1 = move-exception
            r1.recycle()
            throw r0
        L4c:
            r10 = move-exception
            goto L5e
        L51:
            r10 = move-exception
            io.netty.handler.codec.DecoderException r0 = new io.netty.handler.codec.DecoderException     // Catch: java.lang.Throwable -> L4c
            r1 = r0
            r2 = r10
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4c
            throw r0     // Catch: java.lang.Throwable -> L4c
        L5d:
            throw r0     // Catch: java.lang.Throwable -> L4c java.lang.Throwable -> L4c
        L5e:
            r0 = r6
            io.netty.buffer.ByteBuf r0 = r0.cumulation     // Catch: java.lang.Throwable -> L9d
            r1 = r0
            r11 = r1
            if (r0 == 0) goto L75
            r0 = r6
            r1 = r11
            boolean r1 = r1.release()     // Catch: java.lang.Throwable -> L9d
            r1 = 0
            r0.cumulation = r1     // Catch: java.lang.Throwable -> L9d
        L75:
            r0 = r9
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L9d
            r1 = r0
            r6 = r1
            r1 = r7
            r2 = r9
            r3 = r6
            fireChannelRead(r1, r2, r3)     // Catch: java.lang.Throwable -> L9d
            if (r0 <= 0) goto L8b
            r0 = r7
            io.netty.channel.ChannelHandlerContext r0 = r0.fireChannelReadComplete()     // Catch: java.lang.Throwable -> L9d
        L8b:
            r0 = r8
            if (r0 == 0) goto L96
            r0 = r7
            io.netty.channel.ChannelHandlerContext r0 = r0.fireChannelInactive()     // Catch: java.lang.Throwable -> L9d
        L96:
            r0 = r10
            r1 = r9
            r1.recycle()
            throw r0
        L9d:
            r1 = move-exception
            r1.recycle()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.ByteToMessageDecoder.channelInputClosed(io.netty.channel.ChannelHandlerContext, boolean):void");
    }

    public static ByteBuf expandCumulation(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, int i) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(byteBuf.readableBytes() + i);
        byteBufBuffer.writeBytes(byteBuf);
        byteBuf.release();
        return byteBufBuffer;
    }

    public void setSingleDecode(boolean z) {
        this.singleDecode = z;
    }

    public boolean isSingleDecode() {
        return this.singleDecode;
    }

    public void setCumulator(Cumulator cumulator) {
        if (cumulator == null) {
            throw new NullPointerException("cumulator");
        }
        this.cumulator = cumulator;
    }

    public void setDiscardAfterReads(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("discardAfterReads must be > 0");
        }
        this.discardAfterReads = i;
    }

    public int actualReadableBytes() {
        return internalBuffer().readableBytes();
    }

    public ByteBuf internalBuffer() {
        ByteBuf byteBuf = this.cumulation;
        return byteBuf != null ? byteBuf : Unpooled.EMPTY_BUFFER;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public final void handlerRemoved(ChannelHandlerContext channelHandlerContext) {
        if (this.decodeState == 1) {
            this.decodeState = (byte) 2;
            return;
        }
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf != null) {
            this.cumulation = null;
            int i = byteBuf.readableBytes();
            if (i > 0) {
                ByteBuf bytes = byteBuf.readBytes(i);
                byteBuf.release();
                channelHandlerContext.fireChannelRead((Object) bytes);
            } else {
                byteBuf.release();
            }
            this.numReads = 0;
            channelHandlerContext.fireChannelReadComplete();
        }
        handlerRemoved0(channelHandlerContext);
    }

    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [io.netty.buffer.ByteBuf, java.lang.Throwable] */
    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void channelRead(io.netty.channel.ChannelHandlerContext r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.ByteToMessageDecoder.channelRead(io.netty.channel.ChannelHandlerContext, java.lang.Object):void");
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) {
        this.numReads = 0;
        discardSomeReadBytes();
        if (this.decodeWasNull) {
            this.decodeWasNull = false;
            if (!channelHandlerContext.channel().config().isAutoRead()) {
                channelHandlerContext.read();
            }
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    public final void discardSomeReadBytes() {
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf == null || this.first || byteBuf.refCnt() != 1) {
            return;
        }
        this.cumulation.discardSomeReadBytes();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) {
        channelInputClosed(channelHandlerContext, true);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) {
        if (obj instanceof ChannelInputShutdownEvent) {
            channelInputClosed(channelHandlerContext, false);
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }

    public void channelInputClosed(ChannelHandlerContext channelHandlerContext, List<Object> list) {
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf == null) {
            decodeLast(channelHandlerContext, Unpooled.EMPTY_BUFFER, list);
        } else {
            callDecode(channelHandlerContext, byteBuf, list);
            decodeLast(channelHandlerContext, this.cumulation, list);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void callDecode(io.netty.channel.ChannelHandlerContext r7, io.netty.buffer.ByteBuf r8, java.util.List<java.lang.Object> r9) {
        /*
            r6 = this;
        L0:
            r0 = r8
            boolean r0 = r0.isReadable()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 == 0) goto L95
            r0 = r9
            int r0 = r0.size()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r1 = r0
            r10 = r1
            if (r0 <= 0) goto L2f
            r0 = r7
            r1 = r9
            r2 = r7
            r3 = r9
            r4 = r10
            fireChannelRead(r2, r3, r4)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r1.clear()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            boolean r0 = r0.isRemoved()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 == 0) goto L2c
            goto L95
        L2c:
            r0 = 0
            r10 = r0
        L2f:
            r0 = r7
            r1 = r6
            r2 = r7
            r3 = r8
            int r3 = r3.readableBytes()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r11 = r3
            r3 = r8
            r4 = r9
            r1.decodeRemovalReentryProtection(r2, r3, r4)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            boolean r0 = r0.isRemoved()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 == 0) goto L48
            goto L95
        L48:
            r0 = r10
            r1 = r9
            int r1 = r1.size()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 != r1) goto L5f
            r0 = r11
            r1 = r8
            int r1 = r1.readableBytes()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 != r1) goto L0
            goto L95
        L5f:
            r0 = r11
            r1 = r8
            int r1 = r1.readableBytes()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 == r1) goto L72
            r0 = r6
            boolean r0 = r0.isSingleDecode()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            if (r0 == 0) goto L0
            goto L95
        L72:
            io.netty.handler.codec.DecoderException r0 = new io.netty.handler.codec.DecoderException     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r1 = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r3 = r2
            r4 = r6
            r5 = r3; r3 = r4; r4 = r5;      // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r4.<init>()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            java.lang.String r3 = io.netty.util.internal.StringUtil.simpleClassName(r3)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            java.lang.String r3 = ".decode() did not read anything but decoded a message."
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            r1.<init>(r2)     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
            throw r0     // Catch: java.lang.Exception -> L96 io.netty.handler.codec.DecoderException -> La0
        L95:
            return
        L96:
            r6 = move-exception
            io.netty.handler.codec.DecoderException r0 = new io.netty.handler.codec.DecoderException
            r1 = r0
            r2 = r6
            r1.<init>(r2)
            throw r0
        La0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.ByteToMessageDecoder.callDecode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    public abstract void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list);

    public final void decodeRemovalReentryProtection(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        this.decodeState = (byte) 1;
        try {
            decode(channelHandlerContext, byteBuf, list);
            boolean z = this.decodeState == 2;
            this.decodeState = (byte) 0;
            if (z) {
                handlerRemoved(channelHandlerContext);
            }
        } catch (Throwable th) {
            boolean z2 = this.decodeState == 2;
            this.decodeState = (byte) 0;
            if (z2) {
                handlerRemoved(channelHandlerContext);
            }
            throw th;
        }
    }

    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.isReadable()) {
            decodeRemovalReentryProtection(channelHandlerContext, byteBuf, list);
        }
    }
}
