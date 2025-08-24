package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/AbstractReferenceCountedByteBuf.class */
public abstract class AbstractReferenceCountedByteBuf extends AbstractByteBuf {
    private static final long REFCNT_FIELD_OFFSET;
    private static final AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> refCntUpdater = AtomicIntegerFieldUpdater.newUpdater(AbstractReferenceCountedByteBuf.class, "refCnt");
    private volatile int refCnt;

    private static int realRefCnt(int i) {
        if ((i & 1) != 0) {
            return 0;
        }
        return i >>> 1;
    }

    public AbstractReferenceCountedByteBuf(int i) {
        super(i);
        this.refCnt = 2;
    }

    private int nonVolatileRawCnt() {
        long j = REFCNT_FIELD_OFFSET;
        return j != -1 ? PlatformDependent.getInt(this, j) : refCntUpdater.get(this);
    }

    private ByteBuf retain0(int i) {
        int i2 = i << 1;
        AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> atomicIntegerFieldUpdater = refCntUpdater;
        int andAdd = atomicIntegerFieldUpdater.getAndAdd(this, i2);
        if ((andAdd & 1) != 0) {
            throw new IllegalReferenceCountException(0, i);
        }
        if ((andAdd > 0 || andAdd + i2 < 0) && (andAdd < 0 || andAdd + i2 >= andAdd)) {
            return this;
        }
        atomicIntegerFieldUpdater.getAndAdd(this, -i2);
        throw new IllegalReferenceCountException(realRefCnt(andAdd), i);
    }

    private boolean release0(int i) {
        int iNonVolatileRawCnt = nonVolatileRawCnt();
        int liveRealCnt = toLiveRealCnt(iNonVolatileRawCnt, i);
        if (i != liveRealCnt) {
            return releaseNonFinal0(i, iNonVolatileRawCnt, liveRealCnt);
        }
        if (!refCntUpdater.compareAndSet(this, iNonVolatileRawCnt, 1)) {
            return retryRelease0(i);
        }
        deallocate();
        return true;
    }

    private boolean releaseNonFinal0(int i, int i2, int i3) {
        if (i >= i3 || !refCntUpdater.compareAndSet(this, i2, i2 - (i << 1))) {
            return retryRelease0(i);
        }
        return false;
    }

    private boolean retryRelease0(int i) {
        while (true) {
            AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> atomicIntegerFieldUpdater = refCntUpdater;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int liveRealCnt = toLiveRealCnt(i2, i);
            if (i == liveRealCnt) {
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, 1)) {
                    deallocate();
                    return true;
                }
            } else {
                if (i >= liveRealCnt) {
                    throw new IllegalReferenceCountException(liveRealCnt, -i);
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - (i << 1))) {
                    return false;
                }
            }
            Thread.yield();
        }
    }

    private static int toLiveRealCnt(int i, int i2) {
        if ((i & 1) == 0) {
            return i >>> 1;
        }
        throw new IllegalReferenceCountException(0, -i2);
    }

    static {
        long jObjectFieldOffset = -1;
        try {
            if (PlatformDependent.hasUnsafe()) {
                jObjectFieldOffset = PlatformDependent.objectFieldOffset(AbstractReferenceCountedByteBuf.class.getDeclaredField("refCnt"));
            }
        } catch (Throwable unused) {
            jObjectFieldOffset = -1;
        }
        REFCNT_FIELD_OFFSET = jObjectFieldOffset;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int internalRefCnt() {
        return realRefCnt(nonVolatileRawCnt());
    }

    @Override // io.netty.util.ReferenceCounted
    public int refCnt() {
        return realRefCnt(refCntUpdater.get(this));
    }

    public final void setRefCnt(int i) {
        refCntUpdater.set(this, i << 1);
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf retain() {
        return retain0(1);
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf retain(int i) {
        return retain0(ObjectUtil.checkPositive(i, "increment"));
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release() {
        return release0(1);
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release(int i) {
        return release0(ObjectUtil.checkPositive(i, "decrement"));
    }

    public abstract void deallocate();
}
