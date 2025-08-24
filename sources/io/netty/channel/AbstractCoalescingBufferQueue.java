package io.netty.channel;

import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/AbstractCoalescingBufferQueue.class */
public abstract class AbstractCoalescingBufferQueue {
    private final ArrayDeque<Object> bufAndListenerPairs;
    private final PendingBytesTracker tracker;
    private int readableBytes;
    public static final /* synthetic */ boolean $assertionsDisabled = !AbstractCoalescingBufferQueue.class.desiredAssertionStatus();
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractCoalescingBufferQueue.class);

    public AbstractCoalescingBufferQueue(Channel channel, int i) {
        this.bufAndListenerPairs = new ArrayDeque<>(i);
        this.tracker = channel == null ? null : PendingBytesTracker.newTracker(channel);
    }

    private void addFirst(ByteBuf byteBuf, ChannelFutureListener channelFutureListener) {
        if (channelFutureListener != null) {
            this.bufAndListenerPairs.addFirst(channelFutureListener);
        }
        this.bufAndListenerPairs.addFirst(byteBuf);
        incrementReadableBytes(byteBuf.readableBytes());
    }

    private void releaseAndCompleteAll(ChannelFuture channelFuture) {
        decrementReadableBytes(this.readableBytes);
        Throwable th = null;
        while (true) {
            Object objPoll = this.bufAndListenerPairs.poll();
            if (objPoll == null) {
                break;
            }
            try {
                if (objPoll instanceof ByteBuf) {
                    ReferenceCountUtil.safeRelease(objPoll);
                } else {
                    ((ChannelFutureListener) objPoll).operationComplete(channelFuture);
                }
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    logger.info("Throwable being suppressed because Throwable {} is already pending", th, th2);
                }
            }
        }
        if (th != null) {
            throw new IllegalStateException(th);
        }
    }

    private void incrementReadableBytes(int i) {
        int i2 = this.readableBytes;
        int i3 = i2 + i;
        if (i3 < i2) {
            throw new IllegalStateException(p0.a("buffer queue length overflow: ").append(this.readableBytes).append(" + ").append(i).toString());
        }
        this.readableBytes = i3;
        PendingBytesTracker pendingBytesTracker = this.tracker;
        if (pendingBytesTracker != null) {
            pendingBytesTracker.incrementPendingOutboundBytes(i);
        }
    }

    private void decrementReadableBytes(int i) {
        int i2 = this.readableBytes - i;
        this.readableBytes = i2;
        if (!$assertionsDisabled && i2 < 0) {
            throw new AssertionError();
        }
        PendingBytesTracker pendingBytesTracker = this.tracker;
        if (pendingBytesTracker != null) {
            pendingBytesTracker.decrementPendingOutboundBytes(i);
        }
    }

    private static ChannelFutureListener toChannelFutureListener(ChannelPromise channelPromise) {
        return channelPromise.isVoid() ? null : new DelegatingChannelPromiseNotifier(channelPromise);
    }

    public final void addFirst(ByteBuf byteBuf, ChannelPromise channelPromise) {
        addFirst(byteBuf, toChannelFutureListener(channelPromise));
    }

    public final void add(ByteBuf byteBuf) {
        add(byteBuf, (ChannelFutureListener) null);
    }

    public final void add(ByteBuf byteBuf, ChannelPromise channelPromise) {
        add(byteBuf, toChannelFutureListener(channelPromise));
    }

    public final void add(ByteBuf byteBuf, ChannelFutureListener channelFutureListener) {
        this.bufAndListenerPairs.add(byteBuf);
        if (channelFutureListener != null) {
            this.bufAndListenerPairs.add(channelFutureListener);
        }
        incrementReadableBytes(byteBuf.readableBytes());
    }

    public final ByteBuf removeFirst(ChannelPromise channelPromise) {
        Object objPoll = this.bufAndListenerPairs.poll();
        if (objPoll == null) {
            return null;
        }
        if (!$assertionsDisabled && !(objPoll instanceof ByteBuf)) {
            throw new AssertionError();
        }
        ByteBuf byteBuf = (ByteBuf) objPoll;
        decrementReadableBytes(byteBuf.readableBytes());
        Object objPeek = this.bufAndListenerPairs.peek();
        if (objPeek instanceof ChannelFutureListener) {
            channelPromise.addListener2((GenericFutureListener<? extends Future<? super Void>>) objPeek);
            this.bufAndListenerPairs.poll();
        }
        return byteBuf;
    }

    public final ByteBuf remove(ByteBufAllocator byteBufAllocator, int i, ChannelPromise channelPromise) {
        ObjectUtil.checkPositiveOrZero(i, "bytes");
        ObjectUtil.checkNotNull(channelPromise, "aggregatePromise");
        if (this.bufAndListenerPairs.isEmpty()) {
            return removeEmptyValue();
        }
        int iMin = Math.min(i, this.readableBytes);
        ByteBuf byteBufComposeFirst = null;
        int i2 = iMin;
        while (true) {
            try {
                Object objPoll = this.bufAndListenerPairs.poll();
                if (objPoll == null) {
                    break;
                }
                if (objPoll instanceof ChannelFutureListener) {
                    channelPromise.addListener2((GenericFutureListener<? extends Future<? super Void>>) objPoll);
                } else {
                    ByteBuf byteBuf = (ByteBuf) objPoll;
                    if (byteBuf.readableBytes() > i2) {
                        int i3 = i2;
                        this.bufAndListenerPairs.addFirst(byteBuf);
                        if (i3 > 0) {
                            ByteBuf byteBuf2 = byteBufComposeFirst;
                            ByteBuf retainedSlice = byteBuf.readRetainedSlice(i2);
                            byteBufComposeFirst = byteBuf2 == null ? composeFirst(byteBufAllocator, retainedSlice) : compose(byteBufAllocator, byteBufComposeFirst, retainedSlice);
                            i2 = 0;
                        }
                    } else {
                        ByteBuf byteBuf3 = byteBufComposeFirst;
                        i2 -= byteBuf.readableBytes();
                        byteBufComposeFirst = byteBuf3 == null ? composeFirst(byteBufAllocator, byteBuf) : compose(byteBufAllocator, byteBufComposeFirst, byteBuf);
                    }
                }
            } catch (Throwable th) {
                ReferenceCountUtil.safeRelease(null);
                ReferenceCountUtil.safeRelease(byteBufComposeFirst);
                channelPromise.setFailure(th);
                PlatformDependent.throwException(th);
            }
        }
        ByteBuf byteBuf4 = byteBufComposeFirst;
        decrementReadableBytes(iMin - i2);
        return byteBuf4;
    }

    public final int readableBytes() {
        return this.readableBytes;
    }

    public final boolean isEmpty() {
        return this.bufAndListenerPairs.isEmpty();
    }

    public final void releaseAndFailAll(ChannelOutboundInvoker channelOutboundInvoker, Throwable th) {
        releaseAndCompleteAll(channelOutboundInvoker.newFailedFuture(th));
    }

    public final void copyTo(AbstractCoalescingBufferQueue abstractCoalescingBufferQueue) {
        abstractCoalescingBufferQueue.bufAndListenerPairs.addAll(this.bufAndListenerPairs);
        abstractCoalescingBufferQueue.incrementReadableBytes(this.readableBytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void writeAndRemoveAll(io.netty.channel.ChannelHandlerContext r6) {
        /*
            r5 = this;
            r0 = r5
            r1 = r0
            int r1 = r1.readableBytes
            r0.decrementReadableBytes(r1)
            r0 = 0
            r7 = r0
            r0 = 0
            r8 = r0
        Lc:
            r0 = r5
            java.util.ArrayDeque<java.lang.Object> r0 = r0.bufAndListenerPairs
            java.lang.Object r0 = r0.poll()
            r1 = r0
            r9 = r1
            if (r0 != 0) goto L3a
            r0 = r8
            if (r0 == 0) goto L2c
            r0 = r6
            r1 = r0
            io.netty.channel.ChannelPromise r1 = r1.voidPromise()     // Catch: java.lang.Throwable -> L8d
            r2 = r8
            r3 = r1; r1 = r2; r2 = r3;      // Catch: java.lang.Throwable -> L8d
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L8d
        L2c:
            r0 = r7
            if (r0 != 0) goto L31
            return
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r7
            r1.<init>(r2)
            throw r0
        L3a:
            r0 = r9
            boolean r0 = r0 instanceof io.netty.buffer.ByteBuf     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L5e
            r0 = r8
            if (r0 == 0) goto L55
            r0 = r6
            r1 = r0
            io.netty.channel.ChannelPromise r1 = r1.voidPromise()     // Catch: java.lang.Throwable -> L8d
            r2 = r8
            r3 = r1; r1 = r2; r2 = r3;      // Catch: java.lang.Throwable -> L8d
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L8d
        L55:
            r0 = r9
            io.netty.buffer.ByteBuf r0 = (io.netty.buffer.ByteBuf) r0     // Catch: java.lang.Throwable -> L8d
            r8 = r0
            goto Lc
        L5e:
            r0 = r9
            boolean r0 = r0 instanceof io.netty.channel.ChannelPromise     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L79
            r0 = r6
            r1 = r9
            io.netty.channel.ChannelPromise r1 = (io.netty.channel.ChannelPromise) r1     // Catch: java.lang.Throwable -> L8d
            r2 = r8
            r3 = r1; r1 = r2; r2 = r3;      // Catch: java.lang.Throwable -> L8d
            io.netty.channel.ChannelFuture r0 = r0.write(r1, r2)     // Catch: java.lang.Throwable -> L8d
        L73:
            r0 = 0
            r8 = r0
            goto Lc
        L79:
            r0 = r6
            r1 = r8
            io.netty.channel.ChannelFuture r0 = r0.write(r1)     // Catch: java.lang.Throwable -> L8d
            r1 = r9
            io.netty.channel.ChannelFutureListener r1 = (io.netty.channel.ChannelFutureListener) r1     // Catch: java.lang.Throwable -> L8d
            io.netty.channel.ChannelFuture r0 = r0.addListener2(r1)     // Catch: java.lang.Throwable -> L8d
            goto L73
        L8d:
            r9 = move-exception
            r0 = r7
            if (r0 != 0) goto L99
            r0 = r9
            r7 = r0
            goto Lc
        L99:
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.channel.AbstractCoalescingBufferQueue.logger
            java.lang.String r1 = "Throwable being suppressed because Throwable {} is already pending"
            r2 = r7
            r3 = r9
            r0.info(r1, r2, r3)
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.AbstractCoalescingBufferQueue.writeAndRemoveAll(io.netty.channel.ChannelHandlerContext):void");
    }

    public abstract ByteBuf compose(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2);

    /* JADX WARN: Type inference failed for: r0v1, types: [io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.buffer.CompositeByteBuf, java.lang.Throwable] */
    public final ByteBuf composeIntoComposite(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        ?? CompositeBuffer = byteBufAllocator.compositeBuffer(size() + 2);
        try {
            CompositeBuffer.addComponent(true, byteBuf);
            CompositeBuffer.addComponent(true, byteBuf2);
        } catch (Throwable th) {
            CompositeBuffer.release();
            ReferenceCountUtil.safeRelease(th);
            PlatformDependent.throwException(CompositeBuffer);
        }
        return CompositeBuffer;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted, java.lang.Throwable] */
    public final ByteBuf copyAndCompose(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        ?? IoBuffer = byteBufAllocator.ioBuffer(byteBuf2.readableBytes() + byteBuf.readableBytes());
        try {
            IoBuffer.writeBytes(byteBuf).writeBytes(byteBuf2);
        } catch (Throwable th) {
            IoBuffer.release();
            ReferenceCountUtil.safeRelease(th);
            PlatformDependent.throwException(IoBuffer);
        }
        byteBuf.release();
        byteBuf2.release();
        return IoBuffer;
    }

    public ByteBuf composeFirst(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf) {
        return byteBuf;
    }

    public abstract ByteBuf removeEmptyValue();

    public final int size() {
        return this.bufAndListenerPairs.size();
    }
}
