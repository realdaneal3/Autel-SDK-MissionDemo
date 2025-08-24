package io.netty.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler.class */
public abstract class Recycler<T> {
    private static final InternalLogger logger;
    private static final Handle NOOP_HANDLE;
    private static final AtomicInteger ID_GENERATOR;
    private static final int OWN_THREAD_ID;
    private static final int DEFAULT_INITIAL_MAX_CAPACITY_PER_THREAD = 4096;
    private static final int DEFAULT_MAX_CAPACITY_PER_THREAD;
    private static final int INITIAL_CAPACITY;
    private static final int MAX_SHARED_CAPACITY_FACTOR;
    private static final int MAX_DELAYED_QUEUES_PER_THREAD;
    private static final int LINK_CAPACITY;
    private static final int RATIO;
    private static final FastThreadLocal<Map<Stack<?>, WeakOrderQueue>> DELAYED_RECYCLED;
    private final int maxCapacityPerThread;
    private final int maxSharedCapacityFactor;
    private final int ratioMask;
    private final int maxDelayedQueuesPerThread;
    private final FastThreadLocal<Stack<T>> threadLocal;

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$DefaultHandle.class */
    public static final class DefaultHandle<T> implements Handle<T> {
        private int lastRecycledId;
        private int recycleId;
        public boolean hasBeenRecycled;
        private Stack<?> stack;
        private Object value;

        public DefaultHandle(Stack<?> stack) {
            this.stack = stack;
        }

        @Override // io.netty.util.Recycler.Handle
        public void recycle(Object obj) {
            if (obj != this.value) {
                throw new IllegalArgumentException("object does not belong to handle");
            }
            Stack<?> stack = this.stack;
            if (this.lastRecycledId != this.recycleId || stack == null) {
                throw new IllegalStateException("recycled already");
            }
            stack.push(this);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$Handle.class */
    public interface Handle<T> {
        void recycle(T t);
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$Stack.class */
    public static final class Stack<T> {
        public final Recycler<T> parent;
        public final WeakReference<Thread> threadRef;
        public final AtomicInteger availableSharedCapacity;
        public final int maxDelayedQueues;
        private final int maxCapacity;
        private final int ratioMask;
        private DefaultHandle<?>[] elements;
        private int size;
        private int handleRecycleCount = -1;
        private WeakOrderQueue cursor;
        private WeakOrderQueue prev;
        private volatile WeakOrderQueue head;

        public Stack(Recycler<T> recycler, Thread thread, int i, int i2, int i3, int i4) {
            this.parent = recycler;
            this.threadRef = new WeakReference<>(thread);
            this.maxCapacity = i;
            this.availableSharedCapacity = new AtomicInteger(Math.max(i / i2, Recycler.LINK_CAPACITY));
            this.elements = new DefaultHandle[Math.min(Recycler.INITIAL_CAPACITY, i)];
            this.ratioMask = i3;
            this.maxDelayedQueues = i4;
        }

        private void pushNow(DefaultHandle<?> defaultHandle) {
            if ((((DefaultHandle) defaultHandle).recycleId | ((DefaultHandle) defaultHandle).lastRecycledId) != 0) {
                throw new IllegalStateException("recycled already");
            }
            ((DefaultHandle) defaultHandle).recycleId = ((DefaultHandle) defaultHandle).lastRecycledId = Recycler.OWN_THREAD_ID;
            int i = this.size;
            if (i >= this.maxCapacity || dropHandle(defaultHandle)) {
                return;
            }
            DefaultHandle<?>[] defaultHandleArr = this.elements;
            if (i == defaultHandleArr.length) {
                this.elements = (DefaultHandle[]) Arrays.copyOf(defaultHandleArr, Math.min(i << 1, this.maxCapacity));
            }
            this.elements[i] = defaultHandle;
            this.size = i + 1;
        }

        private void pushLater(DefaultHandle<?> defaultHandle, Thread thread) {
            Map map = (Map) Recycler.DELAYED_RECYCLED.get();
            WeakOrderQueue weakOrderQueue = (WeakOrderQueue) map.get(this);
            WeakOrderQueue weakOrderQueue2 = weakOrderQueue;
            if (weakOrderQueue == null) {
                if (map.size() >= this.maxDelayedQueues) {
                    map.put(this, WeakOrderQueue.DUMMY);
                    return;
                }
                WeakOrderQueue weakOrderQueueAllocate = WeakOrderQueue.allocate(this, thread);
                weakOrderQueue2 = weakOrderQueueAllocate;
                if (weakOrderQueueAllocate == null) {
                    return;
                } else {
                    map.put(this, weakOrderQueue2);
                }
            } else if (weakOrderQueue2 == WeakOrderQueue.DUMMY) {
                return;
            }
            weakOrderQueue2.add(defaultHandle);
        }

        public synchronized void setHead(WeakOrderQueue weakOrderQueue) {
            weakOrderQueue.setNext(this.head);
            this.head = weakOrderQueue;
        }

        public int increaseCapacity(int i) {
            int length = this.elements.length;
            int i2 = this.maxCapacity;
            do {
                int i3 = length << 1;
                length = i3;
                if (i3 >= i) {
                    break;
                }
            } while (length < i2);
            int iMin = Math.min(length, i2);
            DefaultHandle<?>[] defaultHandleArr = this.elements;
            if (iMin != defaultHandleArr.length) {
                this.elements = (DefaultHandle[]) Arrays.copyOf(defaultHandleArr, iMin);
            }
            return iMin;
        }

        public DefaultHandle<T> pop() {
            int i = this.size;
            int i2 = i;
            if (i == 0) {
                if (!scavenge()) {
                    return null;
                }
                i2 = this.size;
            }
            int i3 = i2 - 1;
            Object[] objArr = this.elements;
            DefaultHandle<T> defaultHandle = (DefaultHandle<T>) objArr[i3];
            objArr[i3] = null;
            if (((DefaultHandle) defaultHandle).lastRecycledId != ((DefaultHandle) defaultHandle).recycleId) {
                throw new IllegalStateException("recycled multiple times");
            }
            ((DefaultHandle) defaultHandle).recycleId = 0;
            ((DefaultHandle) defaultHandle).lastRecycledId = 0;
            this.size = i3;
            return defaultHandle;
        }

        public boolean scavenge() {
            if (scavengeSome()) {
                return true;
            }
            this.prev = null;
            this.cursor = this.head;
            return false;
        }

        public boolean scavengeSome() {
            WeakOrderQueue weakOrderQueue;
            WeakOrderQueue weakOrderQueue2;
            WeakOrderQueue weakOrderQueue3 = this.cursor;
            if (weakOrderQueue3 == null) {
                weakOrderQueue2 = null;
                WeakOrderQueue weakOrderQueue4 = this.head;
                weakOrderQueue = weakOrderQueue4;
                if (weakOrderQueue4 == null) {
                    return false;
                }
            } else {
                weakOrderQueue = weakOrderQueue3;
                weakOrderQueue2 = this.prev;
            }
            boolean z = false;
            while (!weakOrderQueue.transfer(this)) {
                WeakOrderQueue weakOrderQueue5 = weakOrderQueue;
                WeakOrderQueue weakOrderQueue6 = weakOrderQueue5.next;
                if (weakOrderQueue5.owner.get() == null) {
                    if (weakOrderQueue.hasFinalData()) {
                        while (weakOrderQueue.transfer(this)) {
                            z = true;
                        }
                    }
                    if (weakOrderQueue2 != null) {
                        weakOrderQueue2.setNext(weakOrderQueue6);
                    }
                } else {
                    weakOrderQueue2 = weakOrderQueue;
                }
                if (weakOrderQueue6 == null || z) {
                    weakOrderQueue = weakOrderQueue6;
                    break;
                }
                weakOrderQueue = weakOrderQueue6;
            }
            z = true;
            boolean z2 = z;
            this.prev = weakOrderQueue2;
            this.cursor = weakOrderQueue;
            return z2;
        }

        public void push(DefaultHandle<?> defaultHandle) {
            Thread threadCurrentThread = Thread.currentThread();
            if (this.threadRef.get() == threadCurrentThread) {
                pushNow(defaultHandle);
            } else {
                pushLater(defaultHandle, threadCurrentThread);
            }
        }

        public boolean dropHandle(DefaultHandle<?> defaultHandle) {
            if (defaultHandle.hasBeenRecycled) {
                return false;
            }
            int i = this.handleRecycleCount + 1;
            this.handleRecycleCount = i;
            if ((i & this.ratioMask) != 0) {
                return true;
            }
            defaultHandle.hasBeenRecycled = true;
            return false;
        }

        public DefaultHandle<T> newHandle() {
            return new DefaultHandle<>(this);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$WeakOrderQueue.class */
    public static final class WeakOrderQueue {
        private final Head head;
        private Link tail;
        private WeakOrderQueue next;
        private final WeakReference<Thread> owner;
        private final int id;
        public static final /* synthetic */ boolean $assertionsDisabled = !Recycler.class.desiredAssertionStatus();
        public static final WeakOrderQueue DUMMY = new WeakOrderQueue();

        /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$WeakOrderQueue$Head.class */
        public static final class Head {
            public static final /* synthetic */ boolean $assertionsDisabled = !Recycler.class.desiredAssertionStatus();
            private final AtomicInteger availableSharedCapacity;
            public Link link;

            public Head(AtomicInteger atomicInteger) {
                this.availableSharedCapacity = atomicInteger;
            }

            public static boolean reserveSpace(AtomicInteger atomicInteger, int i) {
                int i2;
                if (!$assertionsDisabled && i < 0) {
                    throw new AssertionError();
                }
                do {
                    i2 = atomicInteger.get();
                    if (i2 < i) {
                        return false;
                    }
                } while (!atomicInteger.compareAndSet(i2, i2 - i));
                return true;
            }

            public void finalize() {
                try {
                    super.finalize();
                    Link link = this.link;
                    this.link = null;
                    while (link != null) {
                        Link link2 = link;
                        reclaimSpace(Recycler.LINK_CAPACITY);
                        link = link2.next;
                        link2.next = null;
                    }
                } catch (Throwable th) {
                    Link link3 = this.link;
                    this.link = null;
                    while (link3 != null) {
                        Link link4 = link3;
                        reclaimSpace(Recycler.LINK_CAPACITY);
                        link3 = link4.next;
                        link4.next = null;
                    }
                    throw th;
                }
            }

            public void reclaimSpace(int i) {
                if (!$assertionsDisabled && i < 0) {
                    throw new AssertionError();
                }
                this.availableSharedCapacity.addAndGet(i);
            }

            public boolean reserveSpace(int i) {
                return reserveSpace(this.availableSharedCapacity, i);
            }
        }

        /* loaded from: expose-release.aar:classes.jar:io/netty/util/Recycler$WeakOrderQueue$Link.class */
        public static final class Link extends AtomicInteger {
            private final DefaultHandle<?>[] elements = new DefaultHandle[Recycler.LINK_CAPACITY];
            private int readIndex;
            public Link next;
        }

        private WeakOrderQueue() {
            this.id = Recycler.ID_GENERATOR.getAndIncrement();
            this.owner = null;
            this.head = new Head(null);
        }

        private WeakOrderQueue(Stack<?> stack, Thread thread) {
            this.id = Recycler.ID_GENERATOR.getAndIncrement();
            this.tail = new Link();
            Head head = new Head(stack.availableSharedCapacity);
            this.head = head;
            head.link = this.tail;
            this.owner = new WeakReference<>(thread);
        }

        public static WeakOrderQueue newQueue(Stack<?> stack, Thread thread) {
            WeakOrderQueue weakOrderQueue = new WeakOrderQueue(stack, thread);
            stack.setHead(weakOrderQueue);
            return weakOrderQueue;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNext(WeakOrderQueue weakOrderQueue) {
            if (!$assertionsDisabled && weakOrderQueue == this) {
                throw new AssertionError();
            }
            this.next = weakOrderQueue;
        }

        public static WeakOrderQueue allocate(Stack<?> stack, Thread thread) {
            if (Head.reserveSpace(stack.availableSharedCapacity, Recycler.LINK_CAPACITY)) {
                return newQueue(stack, thread);
            }
            return null;
        }

        public void add(DefaultHandle<?> defaultHandle) {
            ((DefaultHandle) defaultHandle).lastRecycledId = this.id;
            Link link = this.tail;
            Link link2 = link;
            int i = link.get();
            int i2 = i;
            if (i == Recycler.LINK_CAPACITY) {
                if (!this.head.reserveSpace(Recycler.LINK_CAPACITY)) {
                    return;
                }
                Link link3 = new Link();
                link2.next = link3;
                this.tail = link3;
                i2 = link3.get();
                link2 = link3;
            }
            link2.elements[i2] = defaultHandle;
            ((DefaultHandle) defaultHandle).stack = null;
            link2.lazySet(i2 + 1);
        }

        public boolean hasFinalData() {
            return this.tail.readIndex != this.tail.get();
        }

        public boolean transfer(Stack<?> stack) {
            Link link = this.head.link;
            Link link2 = link;
            if (link == null) {
                return false;
            }
            if (link2.readIndex == Recycler.LINK_CAPACITY) {
                Link link3 = link2.next;
                link2 = link3;
                if (link3 == null) {
                    return false;
                }
                this.head.link = link2;
            }
            Link link4 = link2;
            int i = link4.readIndex;
            int i2 = link4.get();
            int iMin = i2;
            int i3 = i2 - i;
            if (i3 == 0) {
                return false;
            }
            int i4 = ((Stack) stack).size;
            int i5 = i4;
            int i6 = i4 + i3;
            if (i6 > ((Stack) stack).elements.length) {
                iMin = Math.min((i + stack.increaseCapacity(i6)) - i5, iMin);
            }
            if (i == iMin) {
                return false;
            }
            DefaultHandle<?>[] defaultHandleArr = link2.elements;
            DefaultHandle[] defaultHandleArr2 = ((Stack) stack).elements;
            while (i < iMin) {
                DefaultHandle<?> defaultHandle = defaultHandleArr[i];
                if (((DefaultHandle) defaultHandle).recycleId == 0) {
                    ((DefaultHandle) defaultHandle).recycleId = ((DefaultHandle) defaultHandle).lastRecycledId;
                } else if (((DefaultHandle) defaultHandle).recycleId != ((DefaultHandle) defaultHandle).lastRecycledId) {
                    throw new IllegalStateException("recycled already");
                }
                defaultHandleArr[i] = null;
                if (!stack.dropHandle(defaultHandle)) {
                    ((DefaultHandle) defaultHandle).stack = stack;
                    defaultHandleArr2[i5] = defaultHandle;
                    i5++;
                }
                i++;
            }
            if (iMin == Recycler.LINK_CAPACITY && link2.next != null) {
                this.head.reclaimSpace(Recycler.LINK_CAPACITY);
                this.head.link = link2.next;
            }
            link2.readIndex = iMin;
            if (((Stack) stack).size == i5) {
                return false;
            }
            ((Stack) stack).size = i5;
            return true;
        }
    }

    public Recycler() {
        this(DEFAULT_MAX_CAPACITY_PER_THREAD);
    }

    public Recycler(int i) {
        this(i, MAX_SHARED_CAPACITY_FACTOR);
    }

    public Recycler(int i, int i2) {
        this(i, i2, RATIO, MAX_DELAYED_QUEUES_PER_THREAD);
    }

    public Recycler(int i, int i2, int i3, int i4) {
        this.threadLocal = new FastThreadLocal<Stack<T>>() { // from class: io.netty.util.Recycler.2
            @Override // io.netty.util.concurrent.FastThreadLocal
            public Stack<T> initialValue() {
                return new Stack<>(Recycler.this, Thread.currentThread(), Recycler.this.maxCapacityPerThread, Recycler.this.maxSharedCapacityFactor, Recycler.this.ratioMask, Recycler.this.maxDelayedQueuesPerThread);
            }

            @Override // io.netty.util.concurrent.FastThreadLocal
            public void onRemoval(Stack<T> stack) {
                if (stack.threadRef.get() == Thread.currentThread() && Recycler.DELAYED_RECYCLED.isSet()) {
                    ((Map) Recycler.DELAYED_RECYCLED.get()).remove(stack);
                }
            }
        };
        this.ratioMask = MathUtil.safeFindNextPositivePowerOfTwo(i3) - 1;
        if (i <= 0) {
            this.maxCapacityPerThread = 0;
            this.maxSharedCapacityFactor = 1;
            this.maxDelayedQueuesPerThread = 0;
        } else {
            this.maxCapacityPerThread = i;
            this.maxSharedCapacityFactor = Math.max(1, i2);
            this.maxDelayedQueuesPerThread = Math.max(0, i4);
        }
    }

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) Recycler.class);
        logger = internalLoggerFactory;
        NOOP_HANDLE = new Handle() { // from class: io.netty.util.Recycler.1
            @Override // io.netty.util.Recycler.Handle
            public void recycle(Object obj) {
            }
        };
        AtomicInteger atomicInteger = new AtomicInteger(Integer.MIN_VALUE);
        ID_GENERATOR = atomicInteger;
        OWN_THREAD_ID = atomicInteger.getAndIncrement();
        int i = SystemPropertyUtil.getInt("io.netty.recycler.maxCapacityPerThread", SystemPropertyUtil.getInt("io.netty.recycler.maxCapacity", 4096));
        int i2 = i;
        if (i < 0) {
            i2 = 4096;
        }
        DEFAULT_MAX_CAPACITY_PER_THREAD = i2;
        int iMax = Math.max(2, SystemPropertyUtil.getInt("io.netty.recycler.maxSharedCapacityFactor", 2));
        MAX_SHARED_CAPACITY_FACTOR = iMax;
        MAX_DELAYED_QUEUES_PER_THREAD = Math.max(0, SystemPropertyUtil.getInt("io.netty.recycler.maxDelayedQueuesPerThread", NettyRuntime.availableProcessors() * 2));
        int iSafeFindNextPositivePowerOfTwo = MathUtil.safeFindNextPositivePowerOfTwo(Math.max(SystemPropertyUtil.getInt("io.netty.recycler.linkCapacity", 16), 16));
        LINK_CAPACITY = iSafeFindNextPositivePowerOfTwo;
        int iSafeFindNextPositivePowerOfTwo2 = MathUtil.safeFindNextPositivePowerOfTwo(SystemPropertyUtil.getInt("io.netty.recycler.ratio", 8));
        RATIO = iSafeFindNextPositivePowerOfTwo2;
        if (internalLoggerFactory.isDebugEnabled()) {
            if (i2 == 0) {
                internalLoggerFactory.debug("-Dio.netty.recycler.maxCapacityPerThread: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.maxSharedCapacityFactor: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.linkCapacity: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.ratio: disabled");
            } else {
                internalLoggerFactory.debug("-Dio.netty.recycler.maxCapacityPerThread: {}", Integer.valueOf(i2));
                internalLoggerFactory.debug("-Dio.netty.recycler.maxSharedCapacityFactor: {}", Integer.valueOf(iMax));
                internalLoggerFactory.debug("-Dio.netty.recycler.linkCapacity: {}", Integer.valueOf(iSafeFindNextPositivePowerOfTwo));
                internalLoggerFactory.debug("-Dio.netty.recycler.ratio: {}", Integer.valueOf(iSafeFindNextPositivePowerOfTwo2));
            }
        }
        INITIAL_CAPACITY = Math.min(i2, 256);
        DELAYED_RECYCLED = new FastThreadLocal<Map<Stack<?>, WeakOrderQueue>>() { // from class: io.netty.util.Recycler.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.concurrent.FastThreadLocal
            public Map<Stack<?>, WeakOrderQueue> initialValue() {
                return new WeakHashMap();
            }
        };
    }

    public final T get() {
        if (this.maxCapacityPerThread == 0) {
            return newObject(NOOP_HANDLE);
        }
        Stack<T> stack = this.threadLocal.get();
        DefaultHandle<T> defaultHandlePop = stack.pop();
        DefaultHandle<T> defaultHandle = defaultHandlePop;
        if (defaultHandlePop == null) {
            DefaultHandle<T> defaultHandleNewHandle = stack.newHandle();
            defaultHandle = defaultHandleNewHandle;
            ((DefaultHandle) defaultHandleNewHandle).value = newObject(defaultHandle);
        }
        return (T) ((DefaultHandle) defaultHandle).value;
    }

    @Deprecated
    public final boolean recycle(T t, Handle<T> handle) {
        if (handle == NOOP_HANDLE) {
            return false;
        }
        DefaultHandle defaultHandle = (DefaultHandle) handle;
        if (defaultHandle.stack.parent != this) {
            return false;
        }
        defaultHandle.recycle(t);
        return true;
    }

    public final int threadLocalCapacity() {
        return ((Stack) this.threadLocal.get()).elements.length;
    }

    public final int threadLocalSize() {
        return ((Stack) this.threadLocal.get()).size;
    }

    public abstract T newObject(Handle<T> handle);
}
