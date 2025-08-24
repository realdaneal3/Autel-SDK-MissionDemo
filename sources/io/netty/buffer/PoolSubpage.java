package io.netty.buffer;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolSubpage.class */
final class PoolSubpage<T> implements PoolSubpageMetric {
    public static final /* synthetic */ boolean $assertionsDisabled = !PoolSubpage.class.desiredAssertionStatus();
    public final PoolChunk<T> chunk;
    private final int memoryMapIdx;
    private final int runOffset;
    private final int pageSize;
    private final long[] bitmap;
    public PoolSubpage<T> prev;
    public PoolSubpage<T> next;
    public boolean doNotDestroy;
    public int elemSize;
    private int maxNumElems;
    private int bitmapLength;
    private int nextAvail;
    private int numAvail;

    public PoolSubpage(int i) {
        this.chunk = null;
        this.memoryMapIdx = -1;
        this.runOffset = -1;
        this.elemSize = -1;
        this.pageSize = i;
        this.bitmap = null;
    }

    public PoolSubpage(PoolSubpage<T> poolSubpage, PoolChunk<T> poolChunk, int i, int i2, int i3, int i4) {
        this.chunk = poolChunk;
        this.memoryMapIdx = i;
        this.runOffset = i2;
        this.pageSize = i3;
        this.bitmap = new long[i3 >>> 10];
        init(poolSubpage, i4);
    }

    private void addToPool(PoolSubpage<T> poolSubpage) {
        if (!$assertionsDisabled && (this.prev != null || this.next != null)) {
            throw new AssertionError();
        }
        this.prev = poolSubpage;
        PoolSubpage<T> poolSubpage2 = poolSubpage.next;
        this.next = poolSubpage2;
        poolSubpage2.prev = this;
        poolSubpage.next = this;
    }

    private void removeFromPool() {
        if (!$assertionsDisabled && (this.prev == null || this.next == null)) {
            throw new AssertionError();
        }
        PoolSubpage<T> poolSubpage = this.prev;
        poolSubpage.next = this.next;
        this.next.prev = poolSubpage;
        this.next = null;
        this.prev = null;
    }

    private void setNextAvail(int i) {
        this.nextAvail = i;
    }

    private int getNextAvail() {
        int i = this.nextAvail;
        if (i < 0) {
            return findNextAvail();
        }
        this.nextAvail = -1;
        return i;
    }

    private int findNextAvail() {
        long[] jArr = this.bitmap;
        int i = this.bitmapLength;
        for (int i2 = 0; i2 < i; i2++) {
            long j = jArr[i2];
            if ((j ^ (-1)) != 0) {
                return findNextAvail0(i2, j);
            }
        }
        return -1;
    }

    private int findNextAvail0(int i, long j) {
        int i2 = this.maxNumElems;
        int i3 = i << 6;
        for (int i4 = 0; i4 < 64; i4++) {
            if ((j & 1) == 0) {
                int i5 = i3 | i4;
                if (i5 < i2) {
                    return i5;
                }
                return -1;
            }
            j >>>= 1;
        }
        return -1;
    }

    private long toHandle(int i) {
        return (i << 32) | 4611686018427387904L | this.memoryMapIdx;
    }

    public void init(PoolSubpage<T> poolSubpage, int i) {
        this.doNotDestroy = true;
        this.elemSize = i;
        if (i != 0) {
            int i2 = this.pageSize / i;
            this.numAvail = i2;
            this.maxNumElems = i2;
            this.nextAvail = 0;
            int i3 = i2 >>> 6;
            this.bitmapLength = i3;
            if ((i2 & 63) != 0) {
                this.bitmapLength = i3 + 1;
            }
            for (int i4 = 0; i4 < this.bitmapLength; i4++) {
                this.bitmap[i4] = 0;
            }
        }
        addToPool(poolSubpage);
    }

    public long allocate() {
        if (this.elemSize == 0) {
            return toHandle(0);
        }
        if (this.numAvail == 0 || !this.doNotDestroy) {
            return -1L;
        }
        int nextAvail = getNextAvail();
        int i = nextAvail >>> 6;
        int i2 = nextAvail & 63;
        if (!$assertionsDisabled && ((this.bitmap[i] >>> i2) & 1) != 0) {
            throw new AssertionError();
        }
        long[] jArr = this.bitmap;
        jArr[i] = jArr[i] | (1 << i2);
        int i3 = this.numAvail - 1;
        this.numAvail = i3;
        if (i3 == 0) {
            removeFromPool();
        }
        return toHandle(nextAvail);
    }

    public boolean free(PoolSubpage<T> poolSubpage, int i) {
        if (this.elemSize == 0) {
            return true;
        }
        int i2 = i >>> 6;
        int i3 = i & 63;
        if (!$assertionsDisabled && ((this.bitmap[i2] >>> i3) & 1) == 0) {
            throw new AssertionError();
        }
        long[] jArr = this.bitmap;
        jArr[i2] = jArr[i2] ^ (1 << i3);
        setNextAvail(i);
        int i4 = this.numAvail;
        int i5 = i4 + 1;
        this.numAvail = i5;
        if (i4 == 0) {
            addToPool(poolSubpage);
            return true;
        }
        if (i5 != this.maxNumElems || this.prev == this.next) {
            return true;
        }
        this.doNotDestroy = false;
        removeFromPool();
        return false;
    }

    public String toString() {
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        synchronized (this.chunk.arena) {
            if (this.doNotDestroy) {
                z = true;
                i = this.maxNumElems;
                i2 = this.numAvail;
                i3 = this.elemSize;
            } else {
                z = false;
                i = -1;
                i3 = -1;
                i2 = -1;
            }
            z2 = z;
        }
        return !z2 ? p0.a("(").append(this.memoryMapIdx).append(": not in use)").toString() : p0.a("(").append(this.memoryMapIdx).append(": ").append(i - i2).append('/').append(i).append(", offset: ").append(this.runOffset).append(", length: ").append(this.pageSize).append(", elemSize: ").append(i3).append(')').toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.buffer.PoolSubpage] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // io.netty.buffer.PoolSubpageMetric
    public int maxNumElements() {
        ?? r0 = this;
        synchronized (r0.chunk.arena) {
            r0 = r0.maxNumElems;
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.buffer.PoolSubpage] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // io.netty.buffer.PoolSubpageMetric
    public int numAvailable() {
        ?? r0 = this;
        synchronized (r0.chunk.arena) {
            r0 = r0.numAvail;
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.buffer.PoolSubpage] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // io.netty.buffer.PoolSubpageMetric
    public int elementSize() {
        ?? r0 = this;
        synchronized (r0.chunk.arena) {
            r0 = r0.elemSize;
        }
        return r0;
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int pageSize() {
        return this.pageSize;
    }

    public void destroy() {
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk != null) {
            poolChunk.destroy();
        }
    }
}
