package io.netty.channel;

import com.autel.base.proguard.w;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelOutboundBuffer.class */
public final class ChannelOutboundBuffer {
    private final Channel channel;
    private Entry flushedEntry;
    private Entry unflushedEntry;
    private Entry tailEntry;
    private int flushed;
    private int nioBufferCount;
    private long nioBufferSize;
    private boolean inFail;
    private volatile long totalPendingSize;
    private volatile int unwritable;
    private volatile Runnable fireChannelWritabilityChangedTask;
    public static final /* synthetic */ boolean $assertionsDisabled = !ChannelOutboundBuffer.class.desiredAssertionStatus();
    public static final int CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.outboundBufferEntrySizeOverhead", 96);
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChannelOutboundBuffer.class);
    private static final FastThreadLocal<ByteBuffer[]> NIO_BUFFERS = new FastThreadLocal<ByteBuffer[]>() { // from class: io.netty.channel.ChannelOutboundBuffer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.concurrent.FastThreadLocal
        public ByteBuffer[] initialValue() {
            return new ByteBuffer[1024];
        }
    };
    private static final AtomicLongFieldUpdater<ChannelOutboundBuffer> TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(ChannelOutboundBuffer.class, "totalPendingSize");
    private static final AtomicIntegerFieldUpdater<ChannelOutboundBuffer> UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(ChannelOutboundBuffer.class, "unwritable");

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelOutboundBuffer$Entry.class */
    public static final class Entry {
        private static final Recycler<Entry> RECYCLER = new Recycler<Entry>() { // from class: io.netty.channel.ChannelOutboundBuffer.Entry.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.Recycler
            public Entry newObject(Recycler.Handle<Entry> handle) {
                return new Entry(handle);
            }
        };
        private final Recycler.Handle<Entry> handle;
        public Entry next;
        public Object msg;
        public ByteBuffer[] bufs;
        public ByteBuffer buf;
        public ChannelPromise promise;
        public long progress;
        public long total;
        public int pendingSize;
        public int count;
        public boolean cancelled;

        private Entry(Recycler.Handle<Entry> handle) {
            this.count = -1;
            this.handle = handle;
        }

        public static Entry newInstance(Object obj, int i, long j, ChannelPromise channelPromise) {
            Entry entry = RECYCLER.get();
            entry.msg = obj;
            entry.pendingSize = i + ChannelOutboundBuffer.CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
            entry.total = j;
            entry.promise = channelPromise;
            return entry;
        }

        public int cancel() {
            if (this.cancelled) {
                return 0;
            }
            this.cancelled = true;
            int i = this.pendingSize;
            ReferenceCountUtil.safeRelease(this.msg);
            this.msg = Unpooled.EMPTY_BUFFER;
            this.pendingSize = 0;
            this.total = 0L;
            this.progress = 0L;
            this.bufs = null;
            this.buf = null;
            return i;
        }

        public void recycle() {
            this.next = null;
            this.bufs = null;
            this.buf = null;
            this.msg = null;
            this.promise = null;
            this.progress = 0L;
            this.total = 0L;
            this.pendingSize = 0;
            this.count = -1;
            this.cancelled = false;
            this.handle.recycle(this);
        }

        public Entry recycleAndGetNext() {
            Entry entry = this.next;
            recycle();
            return entry;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelOutboundBuffer$MessageProcessor.class */
    public interface MessageProcessor {
        boolean processMessage(Object obj);
    }

    public ChannelOutboundBuffer(AbstractChannel abstractChannel) {
        this.channel = abstractChannel;
    }

    private void incrementPendingOutboundBytes(long j, boolean z) {
        if (j != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, j) > this.channel.config().getWriteBufferHighWaterMark()) {
            setUnwritable(z);
        }
    }

    private void decrementPendingOutboundBytes(long j, boolean z, boolean z2) {
        if (j == 0) {
            return;
        }
        long jAddAndGet = TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -j);
        if (!z2 || jAddAndGet >= this.channel.config().getWriteBufferLowWaterMark()) {
            return;
        }
        setWritable(z);
    }

    private static long total(Object obj) {
        if (obj instanceof ByteBuf) {
            return ((ByteBuf) obj).readableBytes();
        }
        if (obj instanceof FileRegion) {
            return ((FileRegion) obj).count();
        }
        if (obj instanceof ByteBufHolder) {
            return ((ByteBufHolder) obj).content().readableBytes();
        }
        return -1L;
    }

    private boolean remove0(Throwable th, boolean z) {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = entry.msg;
        ChannelPromise channelPromise = entry.promise;
        int i = entry.pendingSize;
        removeEntry(entry);
        if (!entry.cancelled) {
            ReferenceCountUtil.safeRelease(obj);
            safeFail(channelPromise, th);
            decrementPendingOutboundBytes(i, false, z);
        }
        entry.recycle();
        return true;
    }

    private void removeEntry(Entry entry) {
        int i = this.flushed - 1;
        this.flushed = i;
        if (i != 0) {
            this.flushedEntry = entry.next;
            return;
        }
        this.flushedEntry = null;
        if (entry == this.tailEntry) {
            this.tailEntry = null;
            this.unflushedEntry = null;
        }
    }

    private void clearNioBuffers() {
        int i = this.nioBufferCount;
        if (i > 0) {
            this.nioBufferCount = 0;
            Arrays.fill(NIO_BUFFERS.get(), 0, i, (Object) null);
        }
    }

    private static int nioBuffers(Entry entry, ByteBuf byteBuf, ByteBuffer[] byteBufferArr, int i, int i2) {
        ByteBuffer byteBuffer;
        ByteBuffer[] byteBufferArr2 = entry.bufs;
        ByteBuffer[] byteBufferArr3 = byteBufferArr2;
        if (byteBufferArr2 == null) {
            ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers();
            byteBufferArr3 = byteBufferArrNioBuffers;
            entry.bufs = byteBufferArrNioBuffers;
        }
        for (int i3 = 0; i3 < byteBufferArr3.length && i < i2 && (byteBuffer = byteBufferArr3[i3]) != null; i3++) {
            if (byteBuffer.hasRemaining()) {
                byteBufferArr[i] = byteBuffer;
                i++;
            }
        }
        return i;
    }

    private static ByteBuffer[] expandNioBufferArray(ByteBuffer[] byteBufferArr, int i, int i2) {
        int length = byteBufferArr.length;
        do {
            int i3 = length << 1;
            length = i3;
            if (i3 < 0) {
                throw new IllegalStateException();
            }
        } while (i > length);
        ByteBuffer[] byteBufferArr2 = new ByteBuffer[length];
        System.arraycopy(byteBufferArr, 0, byteBufferArr2, 0, i2);
        return byteBufferArr2;
    }

    private void setUserDefinedWritability(int i) {
        int i2;
        int i3;
        int iWritabilityMask = writabilityMask(i) ^ (-1);
        do {
            i2 = this.unwritable;
            i3 = i2 & iWritabilityMask;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i2, i3));
        if (i2 == 0 || i3 != 0) {
            return;
        }
        fireChannelWritabilityChanged(true);
    }

    private void clearUserDefinedWritability(int i) {
        int i2;
        int i3;
        int iWritabilityMask = writabilityMask(i);
        do {
            i2 = this.unwritable;
            i3 = i2 | iWritabilityMask;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i2, i3));
        if (i2 != 0 || i3 == 0) {
            return;
        }
        fireChannelWritabilityChanged(true);
    }

    private static int writabilityMask(int i) {
        if (i < 1 || i > 31) {
            throw new IllegalArgumentException(w.a("index: ", i, " (expected: 1~31)"));
        }
        return 1 << i;
    }

    private void setWritable(boolean z) {
        int i;
        int i2;
        do {
            i = this.unwritable;
            i2 = i & (-2);
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i, i2));
        if (i == 0 || i2 != 0) {
            return;
        }
        fireChannelWritabilityChanged(z);
    }

    private void setUnwritable(boolean z) {
        int i;
        int i2;
        do {
            i = this.unwritable;
            i2 = i | 1;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i, i2));
        if (i != 0 || i2 == 0) {
            return;
        }
        fireChannelWritabilityChanged(z);
    }

    private void fireChannelWritabilityChanged(boolean z) {
        final ChannelPipeline channelPipelinePipeline = this.channel.pipeline();
        if (!z) {
            channelPipelinePipeline.fireChannelWritabilityChanged();
            return;
        }
        Runnable runnable = this.fireChannelWritabilityChangedTask;
        Runnable runnable2 = runnable;
        if (runnable == null) {
            runnable2 = runnable;
            Runnable runnable3 = new Runnable() { // from class: io.netty.channel.ChannelOutboundBuffer.2
                @Override // java.lang.Runnable
                public void run() {
                    channelPipelinePipeline.fireChannelWritabilityChanged();
                }
            };
            this.fireChannelWritabilityChangedTask = runnable2;
        }
        this.channel.eventLoop().execute(runnable2);
    }

    private static void safeSuccess(ChannelPromise channelPromise) {
        PromiseNotificationUtil.trySuccess(channelPromise, null, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    private static void safeFail(ChannelPromise channelPromise, Throwable th) {
        PromiseNotificationUtil.tryFailure(channelPromise, th, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    private boolean isFlushedEntry(Entry entry) {
        return (entry == null || entry == this.unflushedEntry) ? false : true;
    }

    public void addMessage(Object obj, int i, ChannelPromise channelPromise) {
        Entry entryNewInstance = Entry.newInstance(obj, i, total(obj), channelPromise);
        Entry entry = this.tailEntry;
        if (entry == null) {
            this.flushedEntry = null;
        } else {
            entry.next = entryNewInstance;
        }
        this.tailEntry = entryNewInstance;
        if (this.unflushedEntry == null) {
            this.unflushedEntry = entryNewInstance;
        }
        incrementPendingOutboundBytes(entryNewInstance.pendingSize, false);
    }

    public void addFlush() {
        Entry entry;
        Entry entry2 = this.unflushedEntry;
        Entry entry3 = entry2;
        if (entry2 != null) {
            if (this.flushedEntry == null) {
                this.flushedEntry = entry3;
            }
            do {
                this.flushed++;
                if (!entry3.promise.setUncancellable()) {
                    decrementPendingOutboundBytes(entry3.cancel(), false, true);
                }
                entry = entry3.next;
                entry3 = entry;
            } while (entry != null);
            this.unflushedEntry = null;
        }
    }

    public void incrementPendingOutboundBytes(long j) {
        incrementPendingOutboundBytes(j, true);
    }

    public void decrementPendingOutboundBytes(long j) {
        decrementPendingOutboundBytes(j, true, true);
    }

    public Object current() {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            return null;
        }
        return entry.msg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.channel.ChannelPromise, long] */
    public void progress(long j) {
        Entry entry = this.flushedEntry;
        if (!$assertionsDisabled && entry == null) {
            throw new AssertionError();
        }
        ?? r0 = entry.promise;
        if (r0 instanceof ChannelProgressivePromise) {
            entry.progress += j;
            ((ChannelProgressivePromise) r0).tryProgress(r0, entry.total);
        }
    }

    public boolean remove() {
        Entry entry = this.flushedEntry;
        if (entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = entry.msg;
        ChannelPromise channelPromise = entry.promise;
        int i = entry.pendingSize;
        removeEntry(entry);
        if (!entry.cancelled) {
            ReferenceCountUtil.safeRelease(obj);
            safeSuccess(channelPromise);
            decrementPendingOutboundBytes(i, false, true);
        }
        entry.recycle();
        return true;
    }

    public boolean remove(Throwable th) {
        return remove0(th, true);
    }

    public void removeBytes(long j) {
        while (true) {
            Object objCurrent = current();
            if (objCurrent instanceof ByteBuf) {
                ByteBuf byteBuf = (ByteBuf) objCurrent;
                int i = byteBuf.readerIndex();
                long jWriterIndex = byteBuf.writerIndex() - i;
                if (jWriterIndex <= j) {
                    if (j != 0) {
                        progress(jWriterIndex);
                        j -= jWriterIndex;
                    }
                    remove();
                } else if (j != 0) {
                    byteBuf.readerIndex(i + ((int) j));
                    progress(j);
                }
            } else if (!$assertionsDisabled && j != 0) {
                throw new AssertionError();
            }
        }
        clearNioBuffers();
    }

    public ByteBuffer[] nioBuffers() {
        return nioBuffers(Integer.MAX_VALUE, 2147483647L);
    }

    public ByteBuffer[] nioBuffers(int i, long j) {
        boolean z = $assertionsDisabled;
        if (!z && i <= 0) {
            throw new AssertionError();
        }
        if (!z && j <= 0) {
            throw new AssertionError();
        }
        long j2 = 0;
        int iNioBuffers = 0;
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        ByteBuffer[] byteBufferArrExpandNioBufferArray = NIO_BUFFERS.get(internalThreadLocalMap);
        Entry entry = this.flushedEntry;
        while (true) {
            Entry entry2 = entry;
            if (!isFlushedEntry(entry2)) {
                break;
            }
            Object obj = entry2.msg;
            if (!(obj instanceof ByteBuf)) {
                break;
            }
            if (!entry2.cancelled) {
                ByteBuf byteBuf = (ByteBuf) obj;
                int i2 = byteBuf.readerIndex();
                int iWriterIndex = byteBuf.writerIndex() - i2;
                if (iWriterIndex > 0) {
                    long j3 = iWriterIndex;
                    if (j - j < j2 && iNioBuffers != 0) {
                        break;
                    }
                    j2 += j3;
                    int i3 = entry2.count;
                    int i4 = i3;
                    if (i3 == -1) {
                        int iNioBufferCount = byteBuf.nioBufferCount();
                        i4 = iNioBufferCount;
                        entry2.count = iNioBufferCount;
                    }
                    int iMin = Math.min(i, iNioBuffers + i4);
                    if (iMin > byteBufferArrExpandNioBufferArray.length) {
                        byteBufferArrExpandNioBufferArray = expandNioBufferArray(byteBufferArrExpandNioBufferArray, iMin, iNioBuffers);
                        NIO_BUFFERS.set(internalThreadLocalMap, byteBufferArrExpandNioBufferArray);
                    }
                    if (i4 == 1) {
                        ByteBuffer byteBuffer = entry2.buf;
                        ByteBuffer byteBuffer2 = byteBuffer;
                        if (byteBuffer == null) {
                            ByteBuffer byteBufferInternalNioBuffer = byteBuf.internalNioBuffer(i2, iWriterIndex);
                            byteBuffer2 = byteBufferInternalNioBuffer;
                            entry2.buf = byteBufferInternalNioBuffer;
                        }
                        byteBufferArrExpandNioBufferArray[iNioBuffers] = byteBuffer2;
                        iNioBuffers++;
                    } else {
                        iNioBuffers = nioBuffers(entry2, byteBuf, byteBufferArrExpandNioBufferArray, iNioBuffers, i);
                    }
                    if (iNioBuffers == i) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            entry = entry2.next;
        }
        ByteBuffer[] byteBufferArr = byteBufferArrExpandNioBufferArray;
        this.nioBufferCount = iNioBuffers;
        this.nioBufferSize = j2;
        return byteBufferArr;
    }

    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    public long nioBufferSize() {
        return this.nioBufferSize;
    }

    public boolean isWritable() {
        return this.unwritable == 0;
    }

    public boolean getUserDefinedWritability(int i) {
        return (this.unwritable & writabilityMask(i)) == 0;
    }

    public void setUserDefinedWritability(int i, boolean z) {
        if (z) {
            setUserDefinedWritability(i);
        } else {
            clearUserDefinedWritability(i);
        }
    }

    public int size() {
        return this.flushed;
    }

    public boolean isEmpty() {
        return this.flushed == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    public void failFlushed(Throwable th, boolean z) {
        ?? Remove0 = this.inFail;
        if (Remove0 != 0) {
            return;
        }
        try {
            this.inFail = true;
            do {
                Remove0 = remove0(th, z);
            } while (Remove0 != 0);
            this.inFail = false;
        } catch (Throwable th2) {
            th2.inFail = false;
            throw Remove0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [io.netty.channel.ChannelOutboundBuffer$Entry] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    public void close(final Throwable th, final boolean z) {
        if (this.inFail) {
            this.channel.eventLoop().execute(new Runnable() { // from class: io.netty.channel.ChannelOutboundBuffer.3
                @Override // java.lang.Runnable
                public void run() {
                    ChannelOutboundBuffer.this.close(th, z);
                }
            });
            return;
        }
        this.inFail = true;
        if (!z && this.channel.isOpen()) {
            throw new IllegalStateException("close() must be invoked after the channel is closed.");
        }
        ?? IsEmpty = isEmpty();
        if (IsEmpty == 0) {
            throw new IllegalStateException("close() must be invoked after all flushed writes are handled.");
        }
        try {
            Entry entryRecycleAndGetNext = this.unflushedEntry;
            while (true) {
                Entry entry = entryRecycleAndGetNext;
                if (entry == null) {
                    this.inFail = false;
                    clearNioBuffers();
                    return;
                }
                IsEmpty = entry;
                TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -IsEmpty.pendingSize);
                if (!IsEmpty.cancelled) {
                    ReferenceCountUtil.safeRelease(entry.msg);
                    safeFail(entry.promise, th);
                }
                entryRecycleAndGetNext = entry.recycleAndGetNext();
            }
        } catch (Throwable th2) {
            th2.inFail = false;
            throw IsEmpty;
        }
    }

    public void close(ClosedChannelException closedChannelException) {
        close(closedChannelException, false);
    }

    @Deprecated
    public void recycle() {
    }

    public long totalPendingWriteBytes() {
        return this.totalPendingSize;
    }

    public long bytesBeforeUnwritable() {
        long writeBufferHighWaterMark = this.channel.config().getWriteBufferHighWaterMark() - this.totalPendingSize;
        long j = writeBufferHighWaterMark;
        if (writeBufferHighWaterMark <= 0) {
            return 0L;
        }
        if (!isWritable()) {
            j = 0;
        }
        return j;
    }

    public long bytesBeforeWritable() {
        long writeBufferLowWaterMark = this.totalPendingSize - this.channel.config().getWriteBufferLowWaterMark();
        long j = writeBufferLowWaterMark;
        if (writeBufferLowWaterMark <= 0) {
            return 0L;
        }
        if (isWritable()) {
            j = 0;
        }
        return j;
    }

    public void forEachFlushedMessage(MessageProcessor messageProcessor) {
        Entry entry;
        if (messageProcessor == null) {
            throw new NullPointerException("processor");
        }
        Entry entry2 = this.flushedEntry;
        Entry entry3 = entry2;
        if (entry2 == null) {
            return;
        }
        do {
            if (!entry3.cancelled && !messageProcessor.processMessage(entry3.msg)) {
                return;
            }
            entry = entry3.next;
            entry3 = entry;
        } while (isFlushedEntry(entry));
    }
}
