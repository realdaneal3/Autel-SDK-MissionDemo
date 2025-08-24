package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseMpscLinkedAtomicArrayQueue.class */
public abstract class BaseMpscLinkedAtomicArrayQueue<E> extends BaseMpscLinkedAtomicArrayQueueColdProducerFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
    private static final Object JUMP = new Object();

    public BaseMpscLinkedAtomicArrayQueue(int i) {
        RangeUtil.checkGreaterThanOrEqual(i, 2, "initialCapacity");
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i);
        long j = (iRoundToPowerOfTwo - 1) << 1;
        AtomicReferenceArray<E> atomicReferenceArrayAllocate = LinkedAtomicArrayQueueUtil.allocate(iRoundToPowerOfTwo + 1);
        this.producerBuffer = atomicReferenceArrayAllocate;
        this.producerMask = j;
        this.consumerBuffer = atomicReferenceArrayAllocate;
        this.consumerMask = j;
        soProducerLimit(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int offerSlowPath(long r9, long r11, long r13) {
        /*
            r8 = this;
            r0 = r8
            r1 = r9
            r2 = r8
            long r2 = r2.lvConsumerIndex()
            r9 = r2
            long r0 = r0.getCurrentBufferCapacity(r1)
            r1 = r9
            r2 = 0
            r15 = r2
            long r0 = r0 + r1
            r1 = r0; r1 = r0; 
            r16 = r1
            r1 = r11
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L28
            r0 = r8
            r1 = r13
            r2 = r16
            boolean r0 = r0.casProducerLimit(r1, r2)
            if (r0 != 0) goto L47
        L22:
            r0 = 1
            r15 = r0
            goto L47
        L28:
            r0 = r8
            r1 = r11
            r2 = r9
            long r0 = r0.availableInQueue(r1, r2)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L39
            r0 = 2
            r15 = r0
            goto L47
        L39:
            r0 = r8
            r1 = r11
            r2 = r1; r1 = r2; 
            r3 = 1
            long r2 = r2 + r3
            boolean r0 = r0.casProducerIndex(r1, r2)
            if (r0 == 0) goto L22
            r0 = 3
            r15 = r0
        L47:
            r0 = r15
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueue.offerSlowPath(long, long, long):int");
    }

    private AtomicReferenceArray<E> getNextBuffer(AtomicReferenceArray<E> atomicReferenceArray, long j) {
        int iNextArrayOffset = nextArrayOffset(j);
        AtomicReferenceArray<E> atomicReferenceArray2 = (AtomicReferenceArray) LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iNextArrayOffset);
        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, iNextArrayOffset, null);
        return atomicReferenceArray2;
    }

    private int nextArrayOffset(long j) {
        return LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j + 2, Long.MAX_VALUE);
    }

    private E newBufferPoll(AtomicReferenceArray<E> atomicReferenceArray, long j) {
        int iNewBufferAndOffset = newBufferAndOffset(atomicReferenceArray, j);
        E e = (E) LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iNewBufferAndOffset);
        if (e == null) {
            throw new IllegalStateException("new buffer must have at least one element");
        }
        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, iNewBufferAndOffset, null);
        soConsumerIndex(j + 2);
        return e;
    }

    private E newBufferPeek(AtomicReferenceArray<E> atomicReferenceArray, long j) {
        E e = (E) LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, newBufferAndOffset(atomicReferenceArray, j));
        if (e != null) {
            return e;
        }
        throw new IllegalStateException("new buffer must have at least one element");
    }

    private int newBufferAndOffset(AtomicReferenceArray<E> atomicReferenceArray, long j) {
        this.consumerBuffer = atomicReferenceArray;
        this.consumerMask = (LinkedAtomicArrayQueueUtil.length(atomicReferenceArray) - 2) << 1;
        return LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j, j);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.concurrent.atomic.AtomicReferenceArray, java.util.concurrent.atomic.AtomicReferenceArray<E>, long] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.concurrent.atomic.AtomicReferenceArray, long] */
    private void resize(long j, AtomicReferenceArray<E> atomicReferenceArray, long j2, E e) {
        ?? r6 = (AtomicReferenceArray<E>) LinkedAtomicArrayQueueUtil.allocate(getNextBufferSize(atomicReferenceArray));
        this.producerBuffer = r6;
        this.producerMask = r6;
        int iModifiedCalcElementOffset = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j2, j);
        LinkedAtomicArrayQueueUtil.soElement(r6, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j2, r6), e);
        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, nextArrayOffset(j), r6);
        ?? LvConsumerIndex = lvConsumerIndex();
        long jAvailableInQueue = availableInQueue(j2, LvConsumerIndex);
        RangeUtil.checkPositive(jAvailableInQueue, "availableInQueue");
        soProducerLimit(Math.min((r4 - 2) << 1, jAvailableInQueue) + j2);
        soProducerIndex(j2 + 2);
        LinkedAtomicArrayQueueUtil.soElement(LvConsumerIndex, iModifiedCalcElementOffset, JUMP);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public final int size() {
        long jLvProducerIndex;
        long jLvConsumerIndex;
        long jLvConsumerIndex2 = lvConsumerIndex();
        while (true) {
            long j = jLvConsumerIndex2;
            jLvProducerIndex = lvProducerIndex();
            jLvConsumerIndex = lvConsumerIndex();
            if (j == jLvConsumerIndex) {
                break;
            }
            jLvConsumerIndex2 = jLvConsumerIndex;
        }
        long j2 = (jLvProducerIndex - jLvConsumerIndex) >> 1;
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public final boolean isEmpty() {
        return lvConsumerIndex() == lvProducerIndex();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return getClass().getName();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueProducerFields, long] */
    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e) {
        e.getClass();
        while (true) {
            long jLvProducerLimit = lvProducerLimit();
            ?? LvProducerIndex = lvProducerIndex();
            if ((LvProducerIndex & 1) != 1) {
                long j = this.producerMask;
                AtomicReferenceArray<E> atomicReferenceArray = this.producerBuffer;
                if (jLvProducerLimit <= LvProducerIndex) {
                    int iOfferSlowPath = offerSlowPath(j, LvProducerIndex, jLvProducerLimit);
                    if (iOfferSlowPath == 1) {
                        continue;
                    } else {
                        if (iOfferSlowPath == 2) {
                            return false;
                        }
                        if (iOfferSlowPath == 3) {
                            resize(j, atomicReferenceArray, LvProducerIndex, e);
                            return true;
                        }
                    }
                }
                if (LvProducerIndex.casProducerIndex(LvProducerIndex, LvProducerIndex + 2)) {
                    LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(LvProducerIndex, j), e);
                    return true;
                }
            }
        }
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E poll() {
        Object objLvElement;
        AtomicReferenceArray<E> atomicReferenceArray = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        int iModifiedCalcElementOffset = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j, j2);
        Object objLvElement2 = LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iModifiedCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (j == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iModifiedCalcElementOffset);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        if (obj == JUMP) {
            return newBufferPoll(getNextBuffer(atomicReferenceArray, j2), j);
        }
        E e = (E) obj;
        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, iModifiedCalcElementOffset, null);
        soConsumerIndex(j + 2);
        return e;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E peek() {
        Object objLvElement;
        AtomicReferenceArray<E> atomicReferenceArray = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        int iModifiedCalcElementOffset = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j, j2);
        Object objLvElement2 = LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iModifiedCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null && j != lvProducerIndex()) {
            do {
                objLvElement = LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iModifiedCalcElementOffset);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        return obj == JUMP ? newBufferPeek(getNextBuffer(atomicReferenceArray, j2), j) : (E) obj;
    }

    public abstract long availableInQueue(long j, long j2);

    @Override // io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public long currentProducerIndex() {
        return lvProducerIndex() / 2;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators
    public long currentConsumerIndex() {
        return lvConsumerIndex() / 2;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public abstract int capacity();

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean relaxedOffer(E e) {
        return offer(e);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPoll() {
        AtomicReferenceArray<E> atomicReferenceArray = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        int iModifiedCalcElementOffset = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j, j2);
        E e = (E) LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, iModifiedCalcElementOffset);
        if (e == null) {
            return null;
        }
        if (e == JUMP) {
            return newBufferPoll(getNextBuffer(atomicReferenceArray, j2), j);
        }
        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, iModifiedCalcElementOffset, null);
        soConsumerIndex(j + 2);
        return e;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPeek() {
        AtomicReferenceArray<E> atomicReferenceArray = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        E e = (E) LinkedAtomicArrayQueueUtil.lvElement(atomicReferenceArray, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(j, j2));
        return e == JUMP ? newBufferPeek(getNextBuffer(atomicReferenceArray, j2), j) : e;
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

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier, int i) {
        while (true) {
            long jLvProducerLimit = lvProducerLimit();
            long jLvProducerIndex = lvProducerIndex();
            if ((jLvProducerIndex & 1) != 1) {
                long j = this.producerMask;
                AtomicReferenceArray<E> atomicReferenceArray = this.producerBuffer;
                long jMin = Math.min(jLvProducerLimit, jLvProducerIndex + (i * 2));
                if (jLvProducerIndex == jLvProducerIndex || jLvProducerLimit < jMin) {
                    int iOfferSlowPath = offerSlowPath(j, jLvProducerIndex, jLvProducerLimit);
                    if (iOfferSlowPath == 1) {
                        continue;
                    } else {
                        if (iOfferSlowPath == 2) {
                            return 0;
                        }
                        if (iOfferSlowPath == 3) {
                            resize(j, atomicReferenceArray, jLvProducerIndex, supplier.get());
                            return 1;
                        }
                    }
                }
                if (casProducerIndex(jLvProducerIndex, jMin)) {
                    int i2 = (int) ((jMin - jLvProducerIndex) / 2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        LinkedAtomicArrayQueueUtil.soElement(atomicReferenceArray, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(jLvProducerIndex + (i3 * 2), j), supplier.get());
                    }
                    return i2;
                }
            }
        }
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        while (exitCondition.keepRunning()) {
            while (fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0 && exitCondition.keepRunning()) {
            }
            int iIdle = 0;
            while (true) {
                int i = iIdle;
                if (!exitCondition.keepRunning() || fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0) {
                    break;
                } else {
                    iIdle = waitStrategy.idle(i);
                }
            }
        }
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return drain(consumer, capacity());
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer, int i) {
        E eRelaxedPoll;
        int i2 = 0;
        while (i2 < i && (eRelaxedPoll = relaxedPoll()) != null) {
            consumer.accept(eRelaxedPoll);
            i2++;
        }
        return i2;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        int iIdle = 0;
        while (exitCondition.keepRunning()) {
            E eRelaxedPoll = relaxedPoll();
            if (eRelaxedPoll == null) {
                iIdle = waitStrategy.idle(iIdle);
            } else {
                iIdle = 0;
                consumer.accept(eRelaxedPoll);
            }
        }
    }

    public abstract int getNextBufferSize(AtomicReferenceArray<E> atomicReferenceArray);

    public abstract long getCurrentBufferCapacity(long j);
}
