package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscAtomicArrayQueue.class */
public class MpscAtomicArrayQueue<E> extends MpscAtomicArrayQueueL3Pad<E> {
    public MpscAtomicArrayQueue(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean offerIfBelowThreshold(E e, int i) {
        long jLvProducerIndex;
        e.getClass();
        int i2 = this.mask;
        long j = i2 + 1;
        long jLvProducerLimit = lvProducerLimit();
        do {
            jLvProducerIndex = lvProducerIndex();
            long j2 = j - (jLvProducerLimit - j);
            long j3 = i;
            if (j2 >= j2) {
                long jLvConsumerIndex = lvConsumerIndex();
                if (jLvProducerIndex - jLvProducerIndex >= j3) {
                    return false;
                }
                jLvProducerLimit = this;
                soProducerLimit(jLvConsumerIndex + j);
            }
        } while (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1));
        AtomicReferenceArrayQueue.soElement(this.buffer, calcElementOffset(jLvProducerIndex, i2), e);
        return true;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e) {
        long jLvProducerIndex;
        e.getClass();
        int i = this.mask;
        long jLvProducerLimit = lvProducerLimit();
        do {
            jLvProducerIndex = lvProducerIndex();
            if (jLvProducerIndex >= jLvProducerLimit) {
                jLvProducerLimit = jLvProducerIndex;
                if (jLvProducerIndex >= lvConsumerIndex() + i + 1) {
                    return false;
                }
                soProducerLimit(jLvProducerLimit);
            }
        } while (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1));
        AtomicReferenceArrayQueue.soElement(this.buffer, calcElementOffset(jLvProducerIndex, i), e);
        return true;
    }

    public final int failFastOffer(E e) {
        e.getClass();
        int i = this.mask;
        long j = i + 1;
        long jLvProducerIndex = lvProducerIndex();
        if (jLvProducerIndex >= lvProducerLimit()) {
            if (jLvProducerIndex >= lvConsumerIndex() + j) {
                return 1;
            }
            soProducerLimit(jLvProducerIndex);
        }
        if (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1)) {
            return -1;
        }
        AtomicReferenceArrayQueue.soElement(this.buffer, calcElementOffset(jLvProducerIndex, i), e);
        return 0;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E poll() {
        Object objLvElement;
        long jLpConsumerIndex = lpConsumerIndex();
        int iCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        Object objLvElement2 = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (jLpConsumerIndex == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        E e = (E) obj;
        AtomicReferenceArrayQueue.spElement(atomicReferenceArray, iCalcElementOffset, null);
        soConsumerIndex(jLpConsumerIndex + 1);
        return e;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E peek() {
        Object objLvElement;
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        long jLpConsumerIndex = lpConsumerIndex();
        int iCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        Object objLvElement2 = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (jLpConsumerIndex == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        return (E) obj;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean relaxedOffer(E e) {
        return offer(e);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPoll() {
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        long jLpConsumerIndex = lpConsumerIndex();
        int iCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        E e = (E) AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
        if (e == null) {
            return null;
        }
        AtomicReferenceArrayQueue.spElement(atomicReferenceArray, iCalcElementOffset, null);
        soConsumerIndex(jLpConsumerIndex + 1);
        return e;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPeek() {
        return (E) AtomicReferenceArrayQueue.lvElement(this.buffer, calcElementOffset(lpConsumerIndex(), this.mask));
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return drain(consumer, capacity());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        long j;
        long j2 = 0;
        int iCapacity = capacity();
        do {
            ?? r1 = PortableJvmInfo.RECOMENDED_OFFER_BATCH;
            int iFill = fill(supplier, r1);
            if (iFill == 0) {
                return (int) j2;
            }
            j = j2 + iFill;
            j2 = r1;
        } while (j <= iCapacity);
        return (int) j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.atomic.AtomicReferenceArray, java.util.concurrent.atomic.AtomicReferenceArray<E>, long] */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer, int i) {
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        int i2 = this.mask;
        long jLpConsumerIndex = lpConsumerIndex();
        for (int i3 = 0; i3 < i; i3++) {
            int iCalcElementOffset = calcElementOffset(jLpConsumerIndex + i3, i2);
            Object objLvElement = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
            if (objLvElement == null) {
                return i3;
            }
            AtomicReferenceArrayQueue.spElement(atomicReferenceArray, iCalcElementOffset, null);
            soConsumerIndex(atomicReferenceArray + 1);
            consumer.accept(objLvElement);
        }
        return i;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier, int i) {
        long j;
        int iMin;
        int i2 = this.mask;
        long j2 = i2 + 1;
        long jLvProducerLimit = lvProducerLimit();
        do {
            j = jLvProducerLimit;
            long jLvProducerIndex = j - lvProducerIndex();
            long j3 = jLvProducerIndex;
            if (jLvProducerIndex <= 0) {
                long jLvConsumerIndex = lvConsumerIndex() + j2;
                jLvProducerLimit = jLvConsumerIndex;
                long j4 = jLvConsumerIndex - j;
                j3 = j4;
                if (j4 <= 0) {
                    return 0;
                }
                soProducerLimit(jLvProducerLimit);
            }
            iMin = Math.min((int) j3, i);
        } while (!casProducerIndex(j, j + iMin));
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        for (int i3 = 0; i3 < iMin; i3++) {
            AtomicReferenceArrayQueue.soElement(atomicReferenceArray, calcElementOffset(j + i3, i2), supplier.get());
        }
        return iMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        int i = this.mask;
        long jLpConsumerIndex = lpConsumerIndex();
        int iIdle = 0;
        while (exitCondition.keepRunning()) {
            for (int i2 = 0; i2 < 4096; i2++) {
                int iCalcElementOffset = calcElementOffset(jLpConsumerIndex, i);
                Object objLvElement = AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, iCalcElementOffset);
                if (objLvElement == null) {
                    iIdle = waitStrategy.idle(iIdle);
                } else {
                    jLpConsumerIndex++;
                    iIdle = 0;
                    AtomicReferenceArrayQueue.spElement(atomicReferenceArray, iCalcElementOffset, null);
                    soConsumerIndex(jLpConsumerIndex);
                    consumer.accept(objLvElement);
                }
            }
        }
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        int iIdle = 0;
        while (true) {
            int i = iIdle;
            if (!exitCondition.keepRunning()) {
                return;
            } else {
                iIdle = fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) == 0 ? waitStrategy.idle(i) : 0;
            }
        }
    }

    @Deprecated
    public int weakOffer(E e) {
        return failFastOffer(e);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue, java.util.AbstractCollection
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }
}
