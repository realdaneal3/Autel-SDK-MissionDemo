package io.netty.buffer;

import com.autel.base.proguard.m;
import com.autel.base.proguard.p0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolChunk.class */
final class PoolChunk<T> implements PoolChunkMetric {
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    public static final /* synthetic */ boolean $assertionsDisabled = !PoolChunk.class.desiredAssertionStatus();
    public final PoolArena<T> arena;
    public final T memory;
    public final boolean unpooled;
    public final int offset;
    private final byte[] memoryMap;
    private final byte[] depthMap;
    private final PoolSubpage<T>[] subpages;
    private final int subpageOverflowMask;
    private final int pageSize;
    private final int pageShifts;
    private final int maxOrder;
    private final int chunkSize;
    private final int log2ChunkSize;
    private final int maxSubpageAllocs;
    private final byte unusable;
    private final Deque<ByteBuffer> cachedNioBuffers;
    private int freeBytes;
    public PoolChunkList<T> parent;
    public PoolChunk<T> prev;
    public PoolChunk<T> next;

    public PoolChunk(PoolArena<T> poolArena, T t, int i, int i2, int i3, int i4, int i5) {
        this.unpooled = false;
        this.arena = poolArena;
        this.memory = t;
        this.pageSize = i;
        this.pageShifts = i3;
        this.maxOrder = i2;
        this.chunkSize = i4;
        this.offset = i5;
        this.unusable = (byte) (i2 + 1);
        this.log2ChunkSize = log2(i4);
        this.subpageOverflowMask = (i - 1) ^ (-1);
        this.freeBytes = i4;
        if (!$assertionsDisabled && i2 >= 30) {
            throw new AssertionError(m.a("maxOrder should be < 30, but is: ", i2));
        }
        int i6 = 1 << i2;
        this.maxSubpageAllocs = i6;
        byte[] bArr = new byte[i6 << 1];
        this.memoryMap = bArr;
        this.depthMap = new byte[bArr.length];
        int i7 = 1;
        for (int i8 = 0; i8 <= i2; i8++) {
            int i9 = 1 << i8;
            for (int i10 = 0; i10 < i9; i10++) {
                byte b = (byte) i8;
                this.memoryMap[i7] = b;
                this.depthMap[i7] = b;
                i7++;
            }
        }
        this.subpages = newSubpageArray(this.maxSubpageAllocs);
        this.cachedNioBuffers = new ArrayDeque(8);
    }

    public PoolChunk(PoolArena<T> poolArena, T t, int i, int i2) {
        this.unpooled = true;
        this.arena = poolArena;
        this.memory = t;
        this.offset = i2;
        this.memoryMap = null;
        this.depthMap = null;
        this.subpages = null;
        this.subpageOverflowMask = 0;
        this.pageSize = 0;
        this.pageShifts = 0;
        this.maxOrder = 0;
        this.unusable = (byte) (0 + 1);
        this.chunkSize = i;
        this.log2ChunkSize = log2(i);
        this.maxSubpageAllocs = 0;
        this.cachedNioBuffers = null;
    }

    private PoolSubpage<T>[] newSubpageArray(int i) {
        return new PoolSubpage[i];
    }

    private int usage(int i) {
        if (i == 0) {
            return 100;
        }
        int i2 = (int) ((i * 100) / this.chunkSize);
        if (i2 == 0) {
            return 99;
        }
        return 100 - i2;
    }

    private void updateParentsAlloc(int i) {
        while (i > 1) {
            int i2 = i;
            int i3 = i2 >>> 1;
            byte bValue = value(i2);
            byte b = bValue;
            byte bValue2 = value(i ^ 1);
            if (bValue >= bValue2) {
                b = bValue2;
            }
            setValue(i3, b);
            i = i3;
        }
    }

    private void updateParentsFree(int i) {
        int iDepth = depth(i) + 1;
        while (i > 1) {
            int i2 = i;
            int i3 = i2 >>> 1;
            byte bValue = value(i2);
            byte b = bValue;
            byte bValue2 = value(i ^ 1);
            int i4 = iDepth - 1;
            iDepth = i4;
            if (bValue == i4 && bValue2 == iDepth) {
                setValue(i3, (byte) (iDepth - 1));
            } else {
                if (b >= bValue2) {
                    b = bValue2;
                }
                setValue(i3, b);
            }
            i = i3;
        }
    }

    private int allocateNode(int i) {
        int i2;
        int i3 = 1;
        int i4 = 1 << i;
        int i5 = -i4;
        byte bValue = value(1);
        byte bValue2 = bValue;
        if (bValue > i) {
            return -1;
        }
        while (true) {
            if (bValue2 >= i && (i2 = i3 & i5) != 0) {
                break;
            }
            int i6 = i3 << 1;
            i3 = i6;
            byte bValue3 = value(i6);
            bValue2 = bValue3;
            if (bValue3 > i) {
                int i7 = i3 ^ 1;
                i3 = i7;
                bValue2 = value(i7);
            }
        }
        byte bValue4 = value(i3);
        if (!$assertionsDisabled && (bValue4 != i || i2 != i4)) {
            throw new AssertionError(String.format("val = %d, id & initial = %d, d = %d", Byte.valueOf(bValue4), Integer.valueOf(i2), Integer.valueOf(i)));
        }
        int i8 = i3;
        setValue(i3, this.unusable);
        updateParentsAlloc(i3);
        return i8;
    }

    private long allocateRun(int i) {
        int iAllocateNode = allocateNode(this.maxOrder - (log2(i) - this.pageShifts));
        if (iAllocateNode < 0) {
            return iAllocateNode;
        }
        this.freeBytes -= runLength(iAllocateNode);
        return iAllocateNode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long allocateSubpage(int i) {
        PoolSubpage<T> poolSubpage;
        PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(i);
        int i2 = this.maxOrder;
        synchronized (poolSubpageFindSubpagePoolHead) {
            int iAllocateNode = allocateNode(i2);
            if (iAllocateNode < 0) {
                return iAllocateNode;
            }
            PoolSubpage<T>[] poolSubpageArr = this.subpages;
            int i3 = this.pageSize;
            this.freeBytes -= i3;
            int iSubpageIdx = subpageIdx(iAllocateNode);
            PoolSubpage<T> poolSubpage2 = poolSubpageArr[iSubpageIdx];
            PoolSubpage<T> poolSubpage3 = poolSubpage2;
            if (poolSubpage2 == null) {
                poolSubpage3 = poolSubpage;
                poolSubpage = new PoolSubpage<>(poolSubpageFindSubpagePoolHead, this, iAllocateNode, runOffset(iAllocateNode), i3, i);
                poolSubpageArr[iSubpageIdx] = poolSubpage3;
            } else {
                poolSubpage3.init(poolSubpageFindSubpagePoolHead, i);
            }
            return poolSubpage3.allocate();
        }
    }

    private void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j, int i, int i2) {
        boolean z = $assertionsDisabled;
        if (!z && i == 0) {
            throw new AssertionError();
        }
        int iMemoryMapIdx = memoryMapIdx(j);
        PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(iMemoryMapIdx)];
        if (!z && !poolSubpage.doNotDestroy) {
            throw new AssertionError();
        }
        if (!z && i2 > poolSubpage.elemSize) {
            throw new AssertionError();
        }
        int iRunOffset = runOffset(iMemoryMapIdx);
        int i3 = poolSubpage.elemSize;
        pooledByteBuf.init(this, byteBuffer, j, ((i & 1073741823) * i3) + iRunOffset + this.offset, i2, i3, this.arena.parent.threadCache());
    }

    private byte value(int i) {
        return this.memoryMap[i];
    }

    private void setValue(int i, byte b) {
        this.memoryMap[i] = b;
    }

    private byte depth(int i) {
        return this.depthMap[i];
    }

    private static int log2(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    private int runLength(int i) {
        return 1 << (this.log2ChunkSize - depth(i));
    }

    private int runOffset(int i) {
        return (i ^ (1 << depth(i))) * runLength(i);
    }

    private int subpageIdx(int i) {
        return i ^ this.maxSubpageAllocs;
    }

    private static int memoryMapIdx(long j) {
        return (int) j;
    }

    private static int bitmapIdx(long j) {
        return (int) (j >>> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.PoolChunkMetric
    public int usage() {
        int i;
        synchronized (this.arena) {
            i = this.freeBytes;
        }
        return usage(i);
    }

    public boolean allocate(PooledByteBuf<T> pooledByteBuf, int i, int i2) {
        long jAllocateRun = (i2 & this.subpageOverflowMask) != 0 ? allocateRun(i2) : allocateSubpage(i2);
        if (jAllocateRun < 0) {
            return false;
        }
        Deque<ByteBuffer> deque = this.cachedNioBuffers;
        initBuf(pooledByteBuf, deque != null ? deque.pollLast() : null, jAllocateRun, i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [io.netty.buffer.PoolSubpage, java.lang.Throwable] */
    public void free(long j, ByteBuffer byteBuffer) {
        Deque<ByteBuffer> deque;
        int iMemoryMapIdx = memoryMapIdx(j);
        int iBitmapIdx = bitmapIdx(j);
        if (iBitmapIdx != 0) {
            ?? r0 = this.subpages[subpageIdx(iMemoryMapIdx)];
            if (!$assertionsDisabled && (r0 == 0 || !r0.doNotDestroy)) {
                throw new AssertionError();
            }
            PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(r0.elemSize);
            synchronized (poolSubpageFindSubpagePoolHead) {
                if (r0.free(poolSubpageFindSubpagePoolHead, iBitmapIdx & 1073741823)) {
                    return;
                }
            }
        }
        this.freeBytes += runLength(iMemoryMapIdx);
        setValue(iMemoryMapIdx, depth(iMemoryMapIdx));
        updateParentsFree(iMemoryMapIdx);
        if (byteBuffer == null || (deque = this.cachedNioBuffers) == null || deque.size() >= PooledByteBufAllocator.DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK) {
            return;
        }
        this.cachedNioBuffers.offer(byteBuffer);
    }

    public void initBuf(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j, int i) {
        int iMemoryMapIdx = memoryMapIdx(j);
        int iBitmapIdx = bitmapIdx(j);
        if (iBitmapIdx != 0) {
            initBufWithSubpage(pooledByteBuf, byteBuffer, j, iBitmapIdx, i);
            return;
        }
        byte bValue = value(iMemoryMapIdx);
        if (!$assertionsDisabled && bValue != this.unusable) {
            throw new AssertionError(String.valueOf((int) bValue));
        }
        pooledByteBuf.init(this, byteBuffer, j, runOffset(iMemoryMapIdx) + this.offset, i, runLength(iMemoryMapIdx), this.arena.parent.threadCache());
    }

    public void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j, int i) {
        initBufWithSubpage(pooledByteBuf, byteBuffer, j, bitmapIdx(j), i);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int chunkSize() {
        return this.chunkSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.buffer.PoolChunk] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // io.netty.buffer.PoolChunkMetric
    public int freeBytes() {
        ?? r0 = this;
        synchronized (r0.arena) {
            r0 = r0.freeBytes;
        }
        return r0;
    }

    public String toString() {
        int i;
        synchronized (this.arena) {
            i = this.freeBytes;
        }
        return p0.a("Chunk(").append(Integer.toHexString(System.identityHashCode(this))).append(": ").append(usage(i)).append("%, ").append(this.chunkSize - i).append('/').append(this.chunkSize).append(')').toString();
    }

    public void destroy() {
        this.arena.destroyChunk(this);
    }
}
