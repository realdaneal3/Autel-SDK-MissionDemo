package io.netty.handler.stream;

import com.autel.base.proguard.w;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/stream/ChunkedWriteHandler.class */
public class ChunkedWriteHandler extends ChannelDuplexHandler {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChunkedWriteHandler.class);
    private final Queue<PendingWrite> queue = new ArrayDeque();
    private volatile ChannelHandlerContext ctx;
    private PendingWrite currentWrite;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/stream/ChunkedWriteHandler$PendingWrite.class */
    public static final class PendingWrite {
        public final Object msg;
        public final ChannelPromise promise;

        public PendingWrite(Object obj, ChannelPromise channelPromise) {
            this.msg = obj;
            this.promise = channelPromise;
        }

        public void fail(Throwable th) {
            ReferenceCountUtil.release(this.msg);
            this.promise.tryFailure(th);
        }

        public void success(long j) {
            if (this.promise.isDone()) {
                return;
            }
            progress(j, j);
            this.promise.trySuccess();
        }

        public void progress(long j, long j2) {
            ChannelPromise channelPromise = this.promise;
            if (channelPromise instanceof ChannelProgressivePromise) {
                ((ChannelProgressivePromise) channelPromise).tryProgress(j, j2);
            }
        }
    }

    public ChunkedWriteHandler() {
    }

    @Deprecated
    public ChunkedWriteHandler(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(w.a("maxPendingWrites: ", i, " (expected: > 0)"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeTransfer0(ChannelHandlerContext channelHandlerContext) {
        try {
            doFlush(channelHandlerContext);
        } catch (Exception e) {
            if (logger.isWarnEnabled()) {
                logger.warn("Unexpected exception while sending chunks.", (Throwable) e);
            }
        }
    }

    private void discard(Throwable th) {
        while (true) {
            PendingWrite pendingWrite = this.currentWrite;
            PendingWrite pendingWritePoll = pendingWrite;
            if (pendingWrite == null) {
                pendingWritePoll = this.queue.poll();
            } else {
                this.currentWrite = null;
            }
            if (pendingWritePoll == null) {
                return;
            }
            Object obj = pendingWritePoll.msg;
            if (obj instanceof ChunkedInput) {
                ChunkedInput chunkedInput = (ChunkedInput) obj;
                try {
                    if (chunkedInput.isEndOfInput()) {
                        pendingWritePoll.success(chunkedInput.length());
                    } else {
                        if (th == null) {
                            th = new ClosedChannelException();
                        }
                        pendingWritePoll.fail(th);
                    }
                    closeInput(chunkedInput);
                } catch (Exception e) {
                    pendingWritePoll.fail(e);
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isWarnEnabled()) {
                        internalLogger.warn("ChunkedInput.isEndOfInput() failed", (Throwable) e);
                    }
                    closeInput(chunkedInput);
                }
            } else {
                if (th == null) {
                    th = closedChannelException;
                    ClosedChannelException closedChannelException = new ClosedChannelException();
                }
                pendingWritePoll.fail(th);
            }
        }
    }

    private void doFlush(ChannelHandlerContext channelHandlerContext) {
        final Channel channel = channelHandlerContext.channel();
        if (!channel.isActive()) {
            discard(null);
            return;
        }
        boolean z = true;
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        while (true) {
            if (!channel.isWritable()) {
                break;
            }
            if (this.currentWrite == null) {
                this.currentWrite = this.queue.poll();
            }
            PendingWrite pendingWrite = this.currentWrite;
            if (pendingWrite == null) {
                break;
            }
            if (pendingWrite.promise.isDone()) {
                this.currentWrite = null;
            } else {
                final PendingWrite pendingWrite2 = this.currentWrite;
                final Object obj = pendingWrite2.msg;
                if (obj instanceof ChunkedInput) {
                    final ChunkedInput chunkedInput = (ChunkedInput) obj;
                    try {
                        Object chunk = chunkedInput.readChunk(byteBufAllocatorAlloc);
                        Object obj2 = chunk;
                        boolean zIsEndOfInput = chunkedInput.isEndOfInput();
                        if (chunk == null ? !zIsEndOfInput : false) {
                            break;
                        }
                        if (obj2 == null) {
                            obj2 = Unpooled.EMPTY_BUFFER;
                        }
                        ChannelFuture channelFutureWrite = channelHandlerContext.write(obj2);
                        if (zIsEndOfInput) {
                            this.currentWrite = null;
                            channelFutureWrite.addListener2((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.stream.ChunkedWriteHandler.2
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) {
                                    if (channelFuture.isSuccess()) {
                                        pendingWrite2.progress(chunkedInput.progress(), chunkedInput.length());
                                        pendingWrite2.success(chunkedInput.length());
                                    } else {
                                        ChunkedWriteHandler.closeInput(chunkedInput);
                                        pendingWrite2.fail(channelFuture.cause());
                                    }
                                }
                            });
                        } else if (channel.isWritable()) {
                            channelFutureWrite.addListener2((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.stream.ChunkedWriteHandler.3
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) {
                                    if (channelFuture.isSuccess()) {
                                        pendingWrite2.progress(chunkedInput.progress(), chunkedInput.length());
                                    } else {
                                        ChunkedWriteHandler.closeInput((ChunkedInput) obj);
                                        pendingWrite2.fail(channelFuture.cause());
                                    }
                                }
                            });
                        } else {
                            channelFutureWrite.addListener2((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.stream.ChunkedWriteHandler.4
                                @Override // io.netty.util.concurrent.GenericFutureListener
                                public void operationComplete(ChannelFuture channelFuture) {
                                    if (!channelFuture.isSuccess()) {
                                        ChunkedWriteHandler.closeInput((ChunkedInput) obj);
                                        pendingWrite2.fail(channelFuture.cause());
                                    } else {
                                        pendingWrite2.progress(chunkedInput.progress(), chunkedInput.length());
                                        if (channel.isWritable()) {
                                            ChunkedWriteHandler.this.resumeTransfer();
                                        }
                                    }
                                }
                            });
                        }
                        channelHandlerContext.flush();
                        z = false;
                    } catch (Throwable th) {
                        this.currentWrite = null;
                        if (0 != 0) {
                            ReferenceCountUtil.release(null);
                        }
                        pendingWrite2.fail(th);
                        closeInput(chunkedInput);
                    }
                } else {
                    this.currentWrite = null;
                    channelHandlerContext.write(obj, pendingWrite2.promise);
                    z = true;
                }
                if (!channel.isActive()) {
                    discard(new ClosedChannelException());
                    break;
                }
            }
        }
        if (z) {
            channelHandlerContext.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeInput(ChunkedInput<?> chunkedInput) {
        try {
            chunkedInput.close();
        } catch (Throwable th) {
            if (logger.isWarnEnabled()) {
                logger.warn("Failed to close a chunked input.", th);
            }
        }
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
    }

    public void resumeTransfer() {
        final ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        if (channelHandlerContext.executor().inEventLoop()) {
            resumeTransfer0(channelHandlerContext);
        } else {
            channelHandlerContext.executor().execute(new Runnable() { // from class: io.netty.handler.stream.ChunkedWriteHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    ChunkedWriteHandler.this.resumeTransfer0(channelHandlerContext);
                }
            });
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        this.queue.add(new PendingWrite(obj, channelPromise));
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void flush(ChannelHandlerContext channelHandlerContext) {
        doFlush(channelHandlerContext);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) {
        doFlush(channelHandlerContext);
        channelHandlerContext.fireChannelInactive();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext.channel().isWritable()) {
            doFlush(channelHandlerContext);
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }
}
