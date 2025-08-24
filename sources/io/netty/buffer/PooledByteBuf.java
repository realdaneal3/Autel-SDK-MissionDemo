package io.netty.buffer;

import io.netty.util.Recycler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PooledByteBuf.class */
abstract class PooledByteBuf<T> extends AbstractReferenceCountedByteBuf {
    public static final /* synthetic */ boolean $assertionsDisabled = !PooledByteBuf.class.desiredAssertionStatus();
    private final Recycler.Handle<PooledByteBuf<T>> recyclerHandle;
    public PoolChunk<T> chunk;
    public long handle;
    public T memory;
    public int offset;
    public int length;
    public int maxLength;
    public PoolThreadCache cache;
    public ByteBuffer tmpNioBuf;
    private ByteBufAllocator allocator;

    /* JADX WARN: Multi-variable type inference failed */
    public PooledByteBuf(Recycler.Handle<? extends PooledByteBuf<T>> handle, int i) {
        super(i);
        this.recyclerHandle = handle;
    }

    private void init0(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, int i, int i2, int i3, PoolThreadCache poolThreadCache) {
        boolean z = $assertionsDisabled;
        if (!z && j < 0) {
            throw new AssertionError();
        }
        if (!z && poolChunk == null) {
            throw new AssertionError();
        }
        this.chunk = poolChunk;
        this.memory = poolChunk.memory;
        this.tmpNioBuf = byteBuffer;
        this.allocator = poolChunk.arena.parent;
        this.cache = poolThreadCache;
        this.handle = j;
        this.offset = i;
        this.length = i2;
        this.maxLength = i3;
    }

    private void recycle() {
        this.recyclerHandle.recycle(this);
    }

    public void init(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, int i, int i2, int i3, PoolThreadCache poolThreadCache) {
        init0(poolChunk, byteBuffer, j, i, i2, i3, poolThreadCache);
    }

    public void initUnpooled(PoolChunk<T> poolChunk, int i) {
        init0(poolChunk, null, 0L, poolChunk.offset, i, i, null);
    }

    public final void reuse(int i) {
        maxCapacity(i);
        setRefCnt(1);
        setIndex0(0, 0);
        discardMarks();
    }

    @Override // io.netty.buffer.ByteBuf
    public final int capacity() {
        return this.length;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf capacity(int i) {
        checkNewCapacity(i);
        PoolChunk<T> poolChunk = this.chunk;
        if (!poolChunk.unpooled) {
            int i2 = this.length;
            if (i > i2) {
                if (i <= this.maxLength) {
                    this.length = i;
                    return this;
                }
            } else {
                if (i >= i2) {
                    return this;
                }
                int i3 = this.maxLength;
                if (i > (i3 >>> 1)) {
                    if (i3 > 512) {
                        this.length = i;
                        setIndex(Math.min(readerIndex(), i), Math.min(writerIndex(), i));
                        return this;
                    }
                    if (i > i3 - 16) {
                        this.length = i;
                        setIndex(Math.min(readerIndex(), i), Math.min(writerIndex(), i));
                        return this;
                    }
                }
            }
        } else if (i == this.length) {
            return this;
        }
        poolChunk.arena.reallocate(this, i, true);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(this, this, readerIndex(), writerIndex());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice() {
        int i = readerIndex();
        return retainedSlice(i, writerIndex() - i);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice(int i, int i2) {
        return PooledSlicedByteBuf.newInstance(this, this, i, i2);
    }

    public final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        ByteBuffer byteBuffer2 = byteBuffer;
        if (byteBuffer == null) {
            ByteBuffer byteBufferNewInternalNioBuffer = newInternalNioBuffer(this.memory);
            byteBuffer2 = byteBufferNewInternalNioBuffer;
            this.tmpNioBuf = byteBufferNewInternalNioBuffer;
        }
        return byteBuffer2;
    }

    public abstract ByteBuffer newInternalNioBuffer(T t);

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public final void deallocate() {
        long j = this.handle;
        if (j >= 0) {
            this.handle = -1L;
            this.memory = null;
            PoolChunk<T> poolChunk = this.chunk;
            poolChunk.arena.free(poolChunk, this.tmpNioBuf, j, this.maxLength, this.cache);
            this.tmpNioBuf = null;
            this.chunk = null;
            recycle();
        }
    }

    public final int idx(int i) {
        return this.offset + i;
    }
}
