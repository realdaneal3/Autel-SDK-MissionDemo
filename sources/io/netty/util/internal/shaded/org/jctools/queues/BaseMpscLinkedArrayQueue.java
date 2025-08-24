package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/queues/BaseMpscLinkedArrayQueue.class */
public abstract class BaseMpscLinkedArrayQueue<E> extends BaseMpscLinkedArrayQueueColdProducerFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
    private static final Object JUMP = new Object();
    private static final int CONTINUE_TO_P_INDEX_CAS = 0;
    private static final int RETRY = 1;
    private static final int QUEUE_FULL = 2;
    private static final int QUEUE_RESIZE = 3;

    public BaseMpscLinkedArrayQueue(int i) {
        RangeUtil.checkGreaterThanOrEqual(i, 2, "initialCapacity");
        int iRoundToPowerOfTwo = Pow2.roundToPowerOfTwo(i);
        long j = (iRoundToPowerOfTwo - 1) << 1;
        E[] eArr = (E[]) CircularArrayOffsetCalculator.allocate(iRoundToPowerOfTwo + 1);
        this.producerBuffer = eArr;
        this.producerMask = j;
        this.consumerBuffer = eArr;
        this.consumerMask = j;
        soProducerLimit(j);
    }

    private int offerSlowPath(long j, long j2, long j3) {
        long jLvConsumerIndex = lvConsumerIndex();
        long currentBufferCapacity = getCurrentBufferCapacity(j) + jLvConsumerIndex;
        if (currentBufferCapacity > j2) {
            return !casProducerLimit(j3, currentBufferCapacity) ? 1 : 0;
        }
        if (availableInQueue(j2, jLvConsumerIndex) <= 0) {
            return 2;
        }
        return casProducerIndex(j2, j2 + 1) ? 3 : 1;
    }

    private E[] getNextBuffer(E[] eArr, long j) {
        long jNextArrayOffset = nextArrayOffset(j);
        E[] eArr2 = (E[]) ((Object[]) UnsafeRefArrayAccess.lvElement(eArr, jNextArrayOffset));
        UnsafeRefArrayAccess.soElement(eArr, jNextArrayOffset, null);
        return eArr2;
    }

    private long nextArrayOffset(long j) {
        return LinkedArrayQueueUtil.modifiedCalcElementOffset(j + 2, Long.MAX_VALUE);
    }

    private E newBufferPoll(E[] eArr, long j) {
        long jNewBufferAndOffset = newBufferAndOffset(eArr, j);
        E e = (E) UnsafeRefArrayAccess.lvElement(eArr, jNewBufferAndOffset);
        if (e == null) {
            throw new IllegalStateException("new buffer must have at least one element");
        }
        UnsafeRefArrayAccess.soElement(eArr, jNewBufferAndOffset, null);
        soConsumerIndex(j + 2);
        return e;
    }

    private E newBufferPeek(E[] eArr, long j) {
        E e = (E) UnsafeRefArrayAccess.lvElement(eArr, newBufferAndOffset(eArr, j));
        if (e != null) {
            return e;
        }
        throw new IllegalStateException("new buffer must have at least one element");
    }

    private long newBufferAndOffset(E[] eArr, long j) {
        this.consumerBuffer = eArr;
        this.consumerMask = (LinkedArrayQueueUtil.length(eArr) - 2) << 1;
        return LinkedArrayQueueUtil.modifiedCalcElementOffset(j, j);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [E[], java.lang.Object, java.lang.Object[], long] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object[], long] */
    private void resize(long j, E[] eArr, long j2, E e) {
        ?? r6 = (E[]) CircularArrayOffsetCalculator.allocate(getNextBufferSize(eArr));
        this.producerBuffer = r6;
        this.producerMask = r6;
        long jModifiedCalcElementOffset = LinkedArrayQueueUtil.modifiedCalcElementOffset(j2, j);
        UnsafeRefArrayAccess.soElement(r6, LinkedArrayQueueUtil.modifiedCalcElementOffset(j2, r6), e);
        UnsafeRefArrayAccess.soElement(eArr, nextArrayOffset(j), r6);
        ?? LvConsumerIndex = lvConsumerIndex();
        long jAvailableInQueue = availableInQueue(j2, LvConsumerIndex);
        RangeUtil.checkPositive(jAvailableInQueue, "availableInQueue");
        soProducerLimit(Math.min((r4 - 2) << 1, jAvailableInQueue) + j2);
        soProducerIndex(j2 + 2);
        UnsafeRefArrayAccess.soElement(LvConsumerIndex, jModifiedCalcElementOffset, JUMP);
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

    /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueProducerFields, long] */
    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e) {
        e.getClass();
        while (true) {
            long jLvProducerLimit = lvProducerLimit();
            ?? LvProducerIndex = lvProducerIndex();
            if ((LvProducerIndex & 1) != 1) {
                long j = this.producerMask;
                E[] eArr = this.producerBuffer;
                if (jLvProducerLimit <= LvProducerIndex) {
                    int iOfferSlowPath = offerSlowPath(j, LvProducerIndex, jLvProducerLimit);
                    if (iOfferSlowPath == 1) {
                        continue;
                    } else {
                        if (iOfferSlowPath == 2) {
                            return false;
                        }
                        if (iOfferSlowPath == 3) {
                            resize(j, eArr, LvProducerIndex, e);
                            return true;
                        }
                    }
                }
                if (LvProducerIndex.casProducerIndex(LvProducerIndex, LvProducerIndex + 2)) {
                    UnsafeRefArrayAccess.soElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(LvProducerIndex, j), e);
                    return true;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [E[], java.lang.Object[], long] */
    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E poll() {
        Object objLvElement;
        E[] eArr = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        Object objLvElement2 = UnsafeRefArrayAccess.lvElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(j, j2));
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (j == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = UnsafeRefArrayAccess.lvElement(eArr, eArr);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        if (obj == JUMP) {
            return (E) newBufferPoll(getNextBuffer(eArr, j2), j);
        }
        E e = (E) obj;
        UnsafeRefArrayAccess.soElement(eArr, eArr, null);
        soConsumerIndex(j + 2);
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [E[], java.lang.Object[], long] */
    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E peek() {
        Object objLvElement;
        E[] eArr = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        Object objLvElement2 = UnsafeRefArrayAccess.lvElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(j, j2));
        Object obj = objLvElement2;
        if (objLvElement2 == null && j != lvProducerIndex()) {
            do {
                objLvElement = UnsafeRefArrayAccess.lvElement(eArr, eArr);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        return obj == JUMP ? (E) newBufferPeek(getNextBuffer(eArr, j2), j) : (E) obj;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [E[], java.lang.Object[], long] */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPoll() {
        E[] eArr = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        E e = (E) UnsafeRefArrayAccess.lvElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(j, j2));
        if (e == null) {
            return null;
        }
        if (e == JUMP) {
            return (E) newBufferPoll(getNextBuffer(eArr, j2), j);
        }
        UnsafeRefArrayAccess.soElement(eArr, eArr, null);
        soConsumerIndex(j + 2);
        return e;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPeek() {
        E[] eArr = this.consumerBuffer;
        long j = this.consumerIndex;
        long j2 = this.consumerMask;
        E e = (E) UnsafeRefArrayAccess.lvElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(j, j2));
        return e == JUMP ? newBufferPeek(getNextBuffer(eArr, j2), j) : e;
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
                E[] eArr = this.producerBuffer;
                long jMin = Math.min(jLvProducerLimit, jLvProducerIndex + (i * 2));
                if (jLvProducerIndex >= jLvProducerIndex || jLvProducerLimit < jMin) {
                    switch (offerSlowPath(j, jLvProducerIndex, jLvProducerLimit)) {
                        case 2:
                            return 0;
                        case 3:
                            resize(j, eArr, jLvProducerIndex, supplier.get());
                            return 1;
                    }
                }
                if (casProducerIndex(jLvProducerIndex, jMin)) {
                    int i2 = (int) ((jMin - jLvProducerIndex) / 2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        UnsafeRefArrayAccess.soElement(eArr, LinkedArrayQueueUtil.modifiedCalcElementOffset(jLvProducerIndex + (i3 * 2), j), supplier.get());
                    }
                    return i2;
                }
            }
        }
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        while (exitCondition.keepRunning()) {
            if (fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) == 0) {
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

    public abstract int getNextBufferSize(E[] eArr);

    public abstract long getCurrentBufferCapacity(long j);
}
