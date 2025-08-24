package io.netty.buffer;

import com.autel.base.proguard.p0;
import com.autel.base.proguard.w;
import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolArena.class */
abstract class PoolArena<T> implements PoolArenaMetric {
    public static final int numTinySubpagePools = 32;
    public final PooledByteBufAllocator parent;
    private final int maxOrder;
    public final int pageSize;
    public final int pageShifts;
    public final int chunkSize;
    public final int subpageOverflowMask;
    public final int numSmallSubpagePools;
    public final int directMemoryCacheAlignment;
    public final int directMemoryCacheAlignmentMask;
    private final PoolSubpage<T>[] smallSubpagePools;
    private final PoolChunkList<T> q050;
    private final PoolChunkList<T> q025;
    private final PoolChunkList<T> q000;
    private final PoolChunkList<T> qInit;
    private final PoolChunkList<T> q075;
    private final PoolChunkList<T> q100;
    private final List<PoolChunkListMetric> chunkListMetrics;
    private long allocationsNormal;
    private long deallocationsTiny;
    private long deallocationsSmall;
    private long deallocationsNormal;
    public static final /* synthetic */ boolean $assertionsDisabled = !PoolArena.class.desiredAssertionStatus();
    public static final boolean HAS_UNSAFE = PlatformDependent.hasUnsafe();
    private final LongCounter allocationsTiny = PlatformDependent.newLongCounter();
    private final LongCounter allocationsSmall = PlatformDependent.newLongCounter();
    private final LongCounter allocationsHuge = PlatformDependent.newLongCounter();
    private final LongCounter activeBytesHuge = PlatformDependent.newLongCounter();
    private final LongCounter deallocationsHuge = PlatformDependent.newLongCounter();
    public final AtomicInteger numThreadCaches = new AtomicInteger();
    private final PoolSubpage<T>[] tinySubpagePools = newSubpagePoolArray(32);

    /* renamed from: io.netty.buffer.PoolArena$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolArena$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$buffer$PoolArena$SizeClass;

        static {
            int[] iArr = new int[SizeClass.values().length];
            $SwitchMap$io$netty$buffer$PoolArena$SizeClass = iArr;
            try {
                iArr[SizeClass.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$buffer$PoolArena$SizeClass[SizeClass.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$buffer$PoolArena$SizeClass[SizeClass.Tiny.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolArena$DirectArena.class */
    public static final class DirectArena extends PoolArena<ByteBuffer> {
        public DirectArena(PooledByteBufAllocator pooledByteBufAllocator, int i, int i2, int i3, int i4, int i5) {
            super(pooledByteBufAllocator, i, i2, i3, i4, i5);
        }

        private static ByteBuffer allocateDirect(int i) {
            return PlatformDependent.useDirectBufferNoCleaner() ? PlatformDependent.allocateDirectNoCleaner(i) : ByteBuffer.allocateDirect(i);
        }

        @Override // io.netty.buffer.PoolArena
        public boolean isDirect() {
            return true;
        }

        public int offsetCacheLine(ByteBuffer byteBuffer) {
            return this.directMemoryCacheAlignment - (PoolArena.HAS_UNSAFE ? (int) (PlatformDependent.directBufferAddress(byteBuffer) & this.directMemoryCacheAlignmentMask) : 0);
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<ByteBuffer> newChunk(int i, int i2, int i3, int i4) {
            int i5 = this.directMemoryCacheAlignment;
            if (i5 == 0) {
                return new PoolChunk<>(this, allocateDirect(i4), i, i2, i3, i4, 0);
            }
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i4 + i5);
            return new PoolChunk<>(this, byteBufferAllocateDirect, i, i2, i3, i4, offsetCacheLine(byteBufferAllocateDirect));
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<ByteBuffer> newUnpooledChunk(int i) {
            int i2 = this.directMemoryCacheAlignment;
            if (i2 == 0) {
                return new PoolChunk<>(this, allocateDirect(i), i, 0);
            }
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i + i2);
            return new PoolChunk<>(this, byteBufferAllocateDirect, i, offsetCacheLine(byteBufferAllocateDirect));
        }

        @Override // io.netty.buffer.PoolArena
        public void destroyChunk(PoolChunk<ByteBuffer> poolChunk) {
            if (PlatformDependent.useDirectBufferNoCleaner()) {
                PlatformDependent.freeDirectNoCleaner(poolChunk.memory);
            } else {
                PlatformDependent.freeDirectBuffer(poolChunk.memory);
            }
        }

        @Override // io.netty.buffer.PoolArena
        public PooledByteBuf<ByteBuffer> newByteBuf(int i) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeDirectByteBuf.newInstance(i) : PooledDirectByteBuf.newInstance(i);
        }

        @Override // io.netty.buffer.PoolArena
        public void memoryCopy(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3) {
            if (i3 == 0) {
                return;
            }
            if (PoolArena.HAS_UNSAFE) {
                PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + i, PlatformDependent.directBufferAddress(byteBuffer2) + i2, i3);
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
            byteBufferDuplicate.position(i).limit(i + i3);
            byteBufferDuplicate2.position(i2);
            byteBufferDuplicate2.put(byteBufferDuplicate);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolArena$HeapArena.class */
    public static final class HeapArena extends PoolArena<byte[]> {
        public HeapArena(PooledByteBufAllocator pooledByteBufAllocator, int i, int i2, int i3, int i4, int i5) {
            super(pooledByteBufAllocator, i, i2, i3, i4, i5);
        }

        private static byte[] newByteArray(int i) {
            return PlatformDependent.allocateUninitializedArray(i);
        }

        @Override // io.netty.buffer.PoolArena
        public boolean isDirect() {
            return false;
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<byte[]> newChunk(int i, int i2, int i3, int i4) {
            return new PoolChunk<>(this, newByteArray(i4), i, i2, i3, i4, 0);
        }

        @Override // io.netty.buffer.PoolArena
        public PoolChunk<byte[]> newUnpooledChunk(int i) {
            return new PoolChunk<>(this, newByteArray(i), i, 0);
        }

        @Override // io.netty.buffer.PoolArena
        public void destroyChunk(PoolChunk<byte[]> poolChunk) {
        }

        @Override // io.netty.buffer.PoolArena
        public PooledByteBuf<byte[]> newByteBuf(int i) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeHeapByteBuf.newUnsafeInstance(i) : PooledHeapByteBuf.newInstance(i);
        }

        @Override // io.netty.buffer.PoolArena
        public void memoryCopy(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
            if (i3 == 0) {
                return;
            }
            System.arraycopy(bArr, i, bArr2, i2, i3);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolArena$SizeClass.class */
    public enum SizeClass {
        Tiny,
        Small,
        Normal
    }

    public PoolArena(PooledByteBufAllocator pooledByteBufAllocator, int i, int i2, int i3, int i4, int i5) {
        this.parent = pooledByteBufAllocator;
        this.pageSize = i;
        this.maxOrder = i2;
        this.pageShifts = i3;
        this.chunkSize = i4;
        this.directMemoryCacheAlignment = i5;
        this.directMemoryCacheAlignmentMask = i5 - 1;
        this.subpageOverflowMask = (i - 1) ^ (-1);
        int i6 = 0;
        while (true) {
            int i7 = i6;
            PoolSubpage<T>[] poolSubpageArr = this.tinySubpagePools;
            if (i7 >= poolSubpageArr.length) {
                break;
            }
            poolSubpageArr[i6] = newSubpagePoolHead(i);
            i6++;
        }
        int i8 = i3 - 9;
        this.numSmallSubpagePools = i8;
        this.smallSubpagePools = newSubpagePoolArray(i8);
        int i9 = 0;
        while (true) {
            int i10 = i9;
            PoolSubpage<T>[] poolSubpageArr2 = this.smallSubpagePools;
            if (i10 >= poolSubpageArr2.length) {
                PoolChunkList<T> poolChunkList = new PoolChunkList<>(this, null, 100, Integer.MAX_VALUE, i4);
                this.q100 = poolChunkList;
                PoolChunkList<T> poolChunkList2 = new PoolChunkList<>(this, poolChunkList, 75, 100, i4);
                this.q075 = poolChunkList2;
                PoolChunkList<T> poolChunkList3 = new PoolChunkList<>(this, poolChunkList2, 50, 100, i4);
                this.q050 = poolChunkList3;
                PoolChunkList<T> poolChunkList4 = new PoolChunkList<>(this, poolChunkList3, 25, 75, i4);
                this.q025 = poolChunkList4;
                PoolChunkList<T> poolChunkList5 = new PoolChunkList<>(this, poolChunkList4, 1, 50, i4);
                this.q000 = poolChunkList5;
                PoolChunkList<T> poolChunkList6 = new PoolChunkList<>(this, poolChunkList5, Integer.MIN_VALUE, 25, i4);
                this.qInit = poolChunkList6;
                poolChunkList.prevList(poolChunkList2);
                poolChunkList2.prevList(poolChunkList3);
                poolChunkList3.prevList(poolChunkList4);
                poolChunkList4.prevList(poolChunkList5);
                poolChunkList5.prevList(null);
                poolChunkList6.prevList(poolChunkList6);
                ArrayList arrayList = new ArrayList(6);
                arrayList.add(poolChunkList6);
                arrayList.add(poolChunkList5);
                arrayList.add(poolChunkList4);
                arrayList.add(poolChunkList3);
                arrayList.add(poolChunkList2);
                arrayList.add(poolChunkList);
                this.chunkListMetrics = Collections.unmodifiableList(arrayList);
                return;
            }
            poolSubpageArr2[i9] = newSubpagePoolHead(i);
            i9++;
        }
    }

    private PoolSubpage<T> newSubpagePoolHead(int i) {
        PoolSubpage<T> poolSubpage = new PoolSubpage<>(i);
        poolSubpage.prev = poolSubpage;
        poolSubpage.next = poolSubpage;
        return poolSubpage;
    }

    private PoolSubpage<T>[] newSubpagePoolArray(int i) {
        return new PoolSubpage[i];
    }

    public static int tinyIdx(int i) {
        return i >>> 4;
    }

    public static int smallIdx(int i) {
        int i2 = 0;
        int i3 = i >>> 10;
        while (i3 != 0) {
            i3 >>>= 1;
            i2++;
        }
        return i2;
    }

    public static boolean isTiny(int i) {
        return (i & (-512)) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [io.netty.buffer.PoolSubpage, java.lang.Throwable] */
    private void allocate(PoolThreadCache poolThreadCache, PooledByteBuf<T> pooledByteBuf, int i) {
        int iSmallIdx;
        Object[] objArr;
        int iNormalizeCapacity = normalizeCapacity(i);
        if (!isTinyOrSmall(iNormalizeCapacity)) {
            if (iNormalizeCapacity > this.chunkSize) {
                allocateHuge(pooledByteBuf, i);
                return;
            } else {
                if (poolThreadCache.allocateNormal(this, pooledByteBuf, i, iNormalizeCapacity)) {
                    return;
                }
                synchronized (this) {
                    allocateNormal(pooledByteBuf, i, iNormalizeCapacity);
                    this.allocationsNormal++;
                }
                return;
            }
        }
        boolean zIsTiny = isTiny(iNormalizeCapacity);
        if (zIsTiny) {
            if (poolThreadCache.allocateTiny(this, pooledByteBuf, i, iNormalizeCapacity)) {
                return;
            }
            iSmallIdx = tinyIdx(iNormalizeCapacity);
            objArr = this.tinySubpagePools;
        } else {
            if (poolThreadCache.allocateSmall(this, pooledByteBuf, i, iNormalizeCapacity)) {
                return;
            }
            iSmallIdx = smallIdx(iNormalizeCapacity);
            objArr = this.smallSubpagePools;
        }
        ?? r0 = objArr[iSmallIdx];
        synchronized (r0) {
            PoolSubpage<T> poolSubpage = r0.next;
            if (poolSubpage == r0) {
                synchronized (this) {
                    allocateNormal(pooledByteBuf, i, iNormalizeCapacity);
                }
                incTinySmallAllocation(zIsTiny);
                return;
            }
            boolean z = $assertionsDisabled;
            if (!z && (!poolSubpage.doNotDestroy || poolSubpage.elemSize != iNormalizeCapacity)) {
                throw new AssertionError();
            }
            long jAllocate = poolSubpage.allocate();
            if (!z && jAllocate < 0) {
                throw new AssertionError();
            }
            poolSubpage.chunk.initBufWithSubpage(pooledByteBuf, null, jAllocate, i);
            incTinySmallAllocation(zIsTiny);
        }
    }

    private void allocateNormal(PooledByteBuf<T> pooledByteBuf, int i, int i2) {
        if (this.q050.allocate(pooledByteBuf, i, i2) || this.q025.allocate(pooledByteBuf, i, i2) || this.q000.allocate(pooledByteBuf, i, i2) || this.qInit.allocate(pooledByteBuf, i, i2) || this.q075.allocate(pooledByteBuf, i, i2)) {
            return;
        }
        PoolChunk<T> poolChunkNewChunk = newChunk(this.pageSize, this.maxOrder, this.pageShifts, this.chunkSize);
        boolean zAllocate = poolChunkNewChunk.allocate(pooledByteBuf, i, i2);
        if (!$assertionsDisabled && !zAllocate) {
            throw new AssertionError();
        }
        this.qInit.add(poolChunkNewChunk);
    }

    private void incTinySmallAllocation(boolean z) {
        if (z) {
            this.allocationsTiny.increment();
        } else {
            this.allocationsSmall.increment();
        }
    }

    private void allocateHuge(PooledByteBuf<T> pooledByteBuf, int i) {
        PoolChunk<T> poolChunkNewUnpooledChunk = newUnpooledChunk(i);
        this.activeBytesHuge.add(poolChunkNewUnpooledChunk.chunkSize());
        pooledByteBuf.initUnpooled(poolChunkNewUnpooledChunk, i);
        this.allocationsHuge.increment();
    }

    private SizeClass sizeClass(int i) {
        return !isTinyOrSmall(i) ? SizeClass.Normal : isTiny(i) ? SizeClass.Tiny : SizeClass.Small;
    }

    private static List<PoolSubpageMetric> subPageMetricList(PoolSubpage<?>[] poolSubpageArr) {
        PoolSubpage<?> poolSubpage;
        ArrayList arrayList = new ArrayList();
        for (PoolSubpage<?> poolSubpage2 : poolSubpageArr) {
            PoolSubpage<?> poolSubpage3 = poolSubpage2.next;
            PoolSubpage<?> poolSubpage4 = poolSubpage3;
            if (poolSubpage3 != poolSubpage2) {
                do {
                    arrayList.add(poolSubpage4);
                    poolSubpage = poolSubpage4.next;
                    poolSubpage4 = poolSubpage;
                } while (poolSubpage != poolSubpage2);
            }
        }
        return arrayList;
    }

    private static void appendPoolSubPages(StringBuilder sb, PoolSubpage<?>[] poolSubpageArr) {
        PoolSubpage<T> poolSubpage;
        for (int i = 0; i < poolSubpageArr.length; i++) {
            PoolSubpage<?> poolSubpage2 = poolSubpageArr[i];
            if (poolSubpage2.next != poolSubpage2) {
                sb.append(StringUtil.NEWLINE).append(i).append(": ");
                PoolSubpage poolSubpage3 = poolSubpage2.next;
                do {
                    sb.append(poolSubpage3);
                    poolSubpage = poolSubpage3.next;
                    poolSubpage3 = poolSubpage;
                } while (poolSubpage != poolSubpage2);
            }
        }
    }

    private static void destroyPoolSubPages(PoolSubpage<?>[] poolSubpageArr) {
        for (PoolSubpage<?> poolSubpage : poolSubpageArr) {
            poolSubpage.destroy();
        }
    }

    private void destroyPoolChunkLists(PoolChunkList<T>... poolChunkListArr) {
        for (PoolChunkList<T> poolChunkList : poolChunkListArr) {
            poolChunkList.destroy(this);
        }
    }

    public abstract boolean isDirect();

    public PooledByteBuf<T> allocate(PoolThreadCache poolThreadCache, int i, int i2) {
        PooledByteBuf<T> pooledByteBufNewByteBuf = newByteBuf(i2);
        allocate(poolThreadCache, pooledByteBufNewByteBuf, i);
        return pooledByteBufNewByteBuf;
    }

    public boolean isTinyOrSmall(int i) {
        return (i & this.subpageOverflowMask) == 0;
    }

    public void free(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, int i, PoolThreadCache poolThreadCache) {
        if (poolChunk.unpooled) {
            int iChunkSize = poolChunk.chunkSize();
            destroyChunk(poolChunk);
            this.activeBytesHuge.add(-iChunkSize);
            this.deallocationsHuge.increment();
            return;
        }
        SizeClass sizeClass = sizeClass(i);
        if (poolThreadCache == null || !poolThreadCache.add(this, poolChunk, byteBuffer, j, i, sizeClass)) {
            freeChunk(poolChunk, j, sizeClass, byteBuffer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void freeChunk(PoolChunk<T> poolChunk, long j, SizeClass sizeClass, ByteBuffer byteBuffer) {
        boolean z;
        synchronized (this) {
            int i = AnonymousClass1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[sizeClass.ordinal()];
            if (i == 1) {
                this.deallocationsNormal++;
            } else if (i == 2) {
                this.deallocationsSmall++;
            } else {
                if (i != 3) {
                    throw new Error();
                }
                this.deallocationsTiny++;
            }
            z = !poolChunk.parent.free(poolChunk, j, byteBuffer);
        }
        if (z) {
            destroyChunk(poolChunk);
        }
    }

    public PoolSubpage<T> findSubpagePoolHead(int i) {
        PoolSubpage<T>[] poolSubpageArr;
        int i2;
        if (isTiny(i)) {
            i2 = i >>> 4;
            poolSubpageArr = this.tinySubpagePools;
        } else {
            int i3 = 0;
            int i4 = i >>> 10;
            while (i4 != 0) {
                i4 >>>= 1;
                i3++;
            }
            poolSubpageArr = this.smallSubpagePools;
            i2 = i3;
        }
        return poolSubpageArr[i2];
    }

    public int normalizeCapacity(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(w.a("capacity: ", i, " (expected: 0+)"));
        }
        if (i >= this.chunkSize) {
            if (this.directMemoryCacheAlignment != 0) {
                i = alignCapacity(i);
            }
            return i;
        }
        if (isTiny(i)) {
            return this.directMemoryCacheAlignment > 0 ? alignCapacity(i) : (i & 15) == 0 ? i : (i & (-16)) + 16;
        }
        int i2 = i - 1;
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = (i6 | (i6 >>> 16)) + 1;
        int i8 = i7;
        if (i7 < 0) {
            i8 >>>= 1;
        }
        if ($assertionsDisabled || this.directMemoryCacheAlignment == 0 || (i8 & this.directMemoryCacheAlignmentMask) == 0) {
            return i8;
        }
        throw new AssertionError();
    }

    public int alignCapacity(int i) {
        int i2 = i & this.directMemoryCacheAlignmentMask;
        if (i2 != 0) {
            i = (i + this.directMemoryCacheAlignment) - i2;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void reallocate(io.netty.buffer.PooledByteBuf<T> r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PoolArena.reallocate(io.netty.buffer.PooledByteBuf, int, boolean):void");
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numThreadCaches() {
        return this.numThreadCaches.get();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numTinySubpages() {
        return this.tinySubpagePools.length;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numSmallSubpages() {
        return this.smallSubpagePools.length;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public int numChunkLists() {
        return this.chunkListMetrics.size();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolSubpageMetric> tinySubpages() {
        return subPageMetricList(this.tinySubpagePools);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolSubpageMetric> smallSubpages() {
        return subPageMetricList(this.smallSubpagePools);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public List<PoolChunkListMetric> chunkLists() {
        return this.chunkListMetrics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.PoolArenaMetric
    public long numAllocations() {
        long j;
        synchronized (this) {
            j = this.allocationsNormal;
        }
        return this.allocationsHuge.value() + this.allocationsSmall.value() + this.allocationsTiny.value() + j;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numTinyAllocations() {
        return this.allocationsTiny.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numSmallAllocations() {
        return this.allocationsSmall.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numNormalAllocations() {
        return this.allocationsNormal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.PoolArenaMetric
    public long numDeallocations() {
        long j;
        synchronized (this) {
            j = this.deallocationsTiny + this.deallocationsSmall + this.deallocationsNormal;
        }
        return this.deallocationsHuge.value() + j;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numTinyDeallocations() {
        return this.deallocationsTiny;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numSmallDeallocations() {
        return this.deallocationsSmall;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public synchronized long numNormalDeallocations() {
        return this.deallocationsNormal;
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numHugeAllocations() {
        return this.allocationsHuge.value();
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numHugeDeallocations() {
        return this.deallocationsHuge.value();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.buffer.PoolArena] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveAllocations() {
        ?? r0 = this;
        long jValue = (r0.allocationsHuge.value() + (r0.allocationsSmall.value() + r0.allocationsTiny.value())) - this.deallocationsHuge.value();
        synchronized (r0) {
            r0 = (r0.allocationsNormal - ((this.deallocationsTiny + this.deallocationsSmall) + this.deallocationsNormal)) + jValue;
            return Math.max((long) r0, 0L);
        }
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveTinyAllocations() {
        return Math.max(numTinyAllocations() - numTinyDeallocations(), 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveSmallAllocations() {
        return Math.max(numSmallAllocations() - numSmallDeallocations(), 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveNormalAllocations() {
        long j;
        synchronized (this) {
            j = this.allocationsNormal - this.deallocationsNormal;
        }
        return Math.max(j, 0L);
    }

    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveHugeAllocations() {
        return Math.max(numHugeAllocations() - numHugeDeallocations(), 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // io.netty.buffer.PoolArenaMetric
    public long numActiveBytes() {
        boolean zHasNext;
        long jValue = this.activeBytesHuge.value();
        synchronized (this) {
            ?? r0 = 0;
            int i = 0;
            while (i < this.chunkListMetrics.size()) {
                Iterator<PoolChunkMetric> it = this.chunkListMetrics.get(i).iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    if (zHasNext) {
                        jValue += it.next().chunkSize();
                    }
                }
                i++;
                r0 = zHasNext;
            }
            r0 = this;
            return Math.max(0L, jValue);
        }
    }

    public abstract PoolChunk<T> newChunk(int i, int i2, int i3, int i4);

    public abstract PoolChunk<T> newUnpooledChunk(int i);

    public abstract PooledByteBuf<T> newByteBuf(int i);

    public abstract void memoryCopy(T t, int i, T t2, int i2, int i3);

    public abstract void destroyChunk(PoolChunk<T> poolChunk);

    public synchronized String toString() {
        StringBuilder sbA = p0.a("Chunk(s) at 0~25%:");
        String str = StringUtil.NEWLINE;
        StringBuilder sbAppend = sbA.append(str).append(this.qInit).append(str).append("Chunk(s) at 0~50%:").append(str).append(this.q000).append(str).append("Chunk(s) at 25~75%:").append(str).append(this.q025).append(str).append("Chunk(s) at 50~100%:").append(str).append(this.q050).append(str).append("Chunk(s) at 75~100%:").append(str).append(this.q075).append(str).append("Chunk(s) at 100%:").append(str).append(this.q100).append(str).append("tiny subpages:");
        appendPoolSubPages(sbAppend, this.tinySubpagePools);
        sbAppend.append(str).append("small subpages:");
        appendPoolSubPages(sbAppend, this.smallSubpagePools);
        sbAppend.append(str);
        return sbAppend.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void finalize() {
        try {
            super.finalize();
            destroyPoolSubPages(this.smallSubpagePools);
            destroyPoolSubPages(this.tinySubpagePools);
            destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
        } catch (Throwable th) {
            destroyPoolSubPages(th.smallSubpagePools);
            destroyPoolSubPages(th.tinySubpagePools);
            th.destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
            throw this;
        }
    }
}
