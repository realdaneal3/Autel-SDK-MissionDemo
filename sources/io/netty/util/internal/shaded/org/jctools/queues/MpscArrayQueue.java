package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/queues/MpscArrayQueue.class */
public class MpscArrayQueue<E> extends MpscArrayQueueL3Pad<E> {
    public MpscArrayQueue(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean offerIfBelowThreshold(E e, int i) {
        long jLvProducerIndex;
        e.getClass();
        long j = this.mask;
        long j2 = j + 1;
        long jLvProducerLimit = lvProducerLimit();
        do {
            jLvProducerIndex = lvProducerIndex();
            long j3 = j2 - (jLvProducerLimit - j2);
            long j4 = i;
            if (j3 >= j3) {
                long jLvConsumerIndex = lvConsumerIndex();
                if (jLvProducerIndex - jLvProducerIndex >= j4) {
                    return false;
                }
                jLvProducerLimit = this;
                soProducerLimit(jLvConsumerIndex + j2);
            }
        } while (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1));
        UnsafeRefArrayAccess.soElement(this.buffer, ConcurrentCircularArrayQueue.calcElementOffset(jLvProducerIndex, j), e);
        return true;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public boolean offer(E e) {
        long jLvProducerIndex;
        e.getClass();
        long j = this.mask;
        long jLvProducerLimit = lvProducerLimit();
        do {
            jLvProducerIndex = lvProducerIndex();
            if (jLvProducerIndex >= jLvProducerLimit) {
                jLvProducerLimit = jLvProducerIndex;
                if (jLvProducerIndex >= lvConsumerIndex() + j + 1) {
                    return false;
                }
                soProducerLimit(jLvProducerLimit);
            }
        } while (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1));
        UnsafeRefArrayAccess.soElement(this.buffer, ConcurrentCircularArrayQueue.calcElementOffset(jLvProducerIndex, j), e);
        return true;
    }

    public final int failFastOffer(E e) {
        e.getClass();
        long j = this.mask;
        long j2 = j + 1;
        long jLvProducerIndex = lvProducerIndex();
        if (jLvProducerIndex >= lvProducerLimit()) {
            if (jLvProducerIndex >= lvConsumerIndex() + j2) {
                return 1;
            }
            soProducerLimit(jLvProducerIndex);
        }
        if (!casProducerIndex(jLvProducerIndex, jLvProducerIndex + 1)) {
            return -1;
        }
        UnsafeRefArrayAccess.soElement(this.buffer, ConcurrentCircularArrayQueue.calcElementOffset(jLvProducerIndex, j), e);
        return 0;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E poll() {
        Object objLvElement;
        long jLpConsumerIndex = lpConsumerIndex();
        long jCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        E[] eArr = this.buffer;
        Object objLvElement2 = UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (jLpConsumerIndex == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
                obj = objLvElement;
            } while (objLvElement == null);
        }
        E e = (E) obj;
        UnsafeRefArrayAccess.spElement(eArr, jCalcElementOffset, null);
        soConsumerIndex(jLpConsumerIndex + 1);
        return e;
    }

    @Override // java.util.Queue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E peek() {
        Object objLvElement;
        E[] eArr = this.buffer;
        long jLpConsumerIndex = lpConsumerIndex();
        long jCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        Object objLvElement2 = UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
        Object obj = objLvElement2;
        if (objLvElement2 == null) {
            if (jLpConsumerIndex == lvProducerIndex()) {
                return null;
            }
            do {
                objLvElement = UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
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
        E[] eArr = this.buffer;
        long jLpConsumerIndex = lpConsumerIndex();
        long jCalcElementOffset = calcElementOffset(jLpConsumerIndex);
        E e = (E) UnsafeRefArrayAccess.lvElement(eArr, jCalcElementOffset);
        if (e == null) {
            return null;
        }
        UnsafeRefArrayAccess.spElement(eArr, jCalcElementOffset, null);
        soConsumerIndex(jLpConsumerIndex + 1);
        return e;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public E relaxedPeek() {
        return (E) UnsafeRefArrayAccess.lvElement(this.buffer, ConcurrentCircularArrayQueue.calcElementOffset(lpConsumerIndex(), this.mask));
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
    /* JADX WARN: Type inference failed for: r2v1, types: [E[], java.lang.Object[], long] */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int drain(MessagePassingQueue.Consumer<E> consumer, int i) {
        E[] eArr = this.buffer;
        long j = this.mask;
        long jLpConsumerIndex = lpConsumerIndex();
        for (int i2 = 0; i2 < i; i2++) {
            Object objLvElement = UnsafeRefArrayAccess.lvElement(eArr, ConcurrentCircularArrayQueue.calcElementOffset(jLpConsumerIndex + i2, j));
            if (objLvElement == null) {
                return i2;
            }
            UnsafeRefArrayAccess.spElement(eArr, eArr, null);
            soConsumerIndex(eArr + 1);
            consumer.accept(objLvElement);
        }
        return i;
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int fill(MessagePassingQueue.Supplier<E> supplier, int i) {
        long j;
        int iMin;
        long j2 = this.mask;
        long j3 = j2 + 1;
        long jLvProducerLimit = lvProducerLimit();
        do {
            j = jLvProducerLimit;
            long jLvProducerIndex = j - lvProducerIndex();
            long j4 = jLvProducerIndex;
            if (jLvProducerIndex <= 0) {
                long jLvConsumerIndex = lvConsumerIndex() + j3;
                jLvProducerLimit = jLvConsumerIndex;
                long j5 = jLvConsumerIndex - j;
                j4 = j5;
                if (j5 <= 0) {
                    return 0;
                }
                soProducerLimit(jLvProducerLimit);
            }
            iMin = Math.min((int) j4, i);
        } while (!casProducerIndex(j, j + iMin));
        E[] eArr = this.buffer;
        for (int i2 = 0; i2 < iMin; i2++) {
            UnsafeRefArrayAccess.soElement(eArr, ConcurrentCircularArrayQueue.calcElementOffset(j + i2, j2), supplier.get());
        }
        return iMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [E[], java.lang.Object[], long] */
    @Override // io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        E[] eArr = this.buffer;
        long j = this.mask;
        long jLpConsumerIndex = lpConsumerIndex();
        int iIdle = 0;
        while (exitCondition.keepRunning()) {
            for (int i = 0; i < 4096; i++) {
                Object objLvElement = UnsafeRefArrayAccess.lvElement(eArr, ConcurrentCircularArrayQueue.calcElementOffset(jLpConsumerIndex, j));
                if (objLvElement == null) {
                    iIdle = waitStrategy.idle(iIdle);
                } else {
                    jLpConsumerIndex++;
                    iIdle = 0;
                    UnsafeRefArrayAccess.spElement(eArr, eArr, null);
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
}
