package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/SingleThreadEventExecutor.class */
public abstract class SingleThreadEventExecutor extends AbstractScheduledEventExecutor implements OrderedEventExecutor {
    private static final int ST_NOT_STARTED = 1;
    private static final int ST_STARTED = 2;
    private static final int ST_SHUTTING_DOWN = 3;
    private static final int ST_SHUTDOWN = 4;
    private static final int ST_TERMINATED = 5;
    private final Queue<Runnable> taskQueue;
    private volatile Thread thread;
    private volatile ThreadProperties threadProperties;
    private final Executor executor;
    private volatile boolean interrupted;
    private final Semaphore threadLock;
    private final Set<Runnable> shutdownHooks;
    private final boolean addTaskWakesUp;
    private final int maxPendingTasks;
    private final RejectedExecutionHandler rejectedExecutionHandler;
    private long lastExecutionTime;
    private volatile int state;
    private volatile long gracefulShutdownQuietPeriod;
    private volatile long gracefulShutdownTimeout;
    private long gracefulShutdownStartTime;
    private final Promise<?> terminationFuture;
    public static final /* synthetic */ boolean $assertionsDisabled = !SingleThreadEventExecutor.class.desiredAssertionStatus();
    public static final int DEFAULT_MAX_PENDING_EXECUTOR_TASKS = Math.max(16, SystemPropertyUtil.getInt("io.netty.eventexecutor.maxPendingTasks", Integer.MAX_VALUE));
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) SingleThreadEventExecutor.class);
    private static final Runnable WAKEUP_TASK = new Runnable() { // from class: io.netty.util.concurrent.SingleThreadEventExecutor.1
        @Override // java.lang.Runnable
        public void run() {
        }
    };
    private static final Runnable NOOP_TASK = new Runnable() { // from class: io.netty.util.concurrent.SingleThreadEventExecutor.2
        @Override // java.lang.Runnable
        public void run() {
        }
    };
    private static final AtomicIntegerFieldUpdater<SingleThreadEventExecutor> STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(SingleThreadEventExecutor.class, "state");
    private static final AtomicReferenceFieldUpdater<SingleThreadEventExecutor, ThreadProperties> PROPERTIES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(SingleThreadEventExecutor.class, ThreadProperties.class, "threadProperties");
    private static final long SCHEDULE_PURGE_INTERVAL = TimeUnit.SECONDS.toNanos(1);

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/SingleThreadEventExecutor$DefaultThreadProperties.class */
    public static final class DefaultThreadProperties implements ThreadProperties {
        private final Thread t;

        public DefaultThreadProperties(Thread thread) {
            this.t = thread;
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public Thread.State state() {
            return this.t.getState();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public int priority() {
            return this.t.getPriority();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public boolean isInterrupted() {
            return this.t.isInterrupted();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public boolean isDaemon() {
            return this.t.isDaemon();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public String name() {
            return this.t.getName();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public long id() {
            return this.t.getId();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public StackTraceElement[] stackTrace() {
            return this.t.getStackTrace();
        }

        @Override // io.netty.util.concurrent.ThreadProperties
        public boolean isAlive() {
            return this.t.isAlive();
        }
    }

    public SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, ThreadFactory threadFactory, boolean z) {
        this(eventExecutorGroup, new ThreadPerTaskExecutor(threadFactory), z);
    }

    public SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, ThreadFactory threadFactory, boolean z, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        this(eventExecutorGroup, new ThreadPerTaskExecutor(threadFactory), z, i, rejectedExecutionHandler);
    }

    public SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, Executor executor, boolean z) {
        this(eventExecutorGroup, executor, z, DEFAULT_MAX_PENDING_EXECUTOR_TASKS, RejectedExecutionHandlers.reject());
    }

    public SingleThreadEventExecutor(EventExecutorGroup eventExecutorGroup, Executor executor, boolean z, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        super(eventExecutorGroup);
        this.threadLock = new Semaphore(0);
        this.shutdownHooks = new LinkedHashSet();
        this.state = 1;
        this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
        this.addTaskWakesUp = z;
        int iMax = Math.max(16, i);
        this.maxPendingTasks = iMax;
        this.executor = (Executor) ObjectUtil.checkNotNull(executor, "executor");
        this.taskQueue = newTaskQueue(iMax);
        this.rejectedExecutionHandler = (RejectedExecutionHandler) ObjectUtil.checkNotNull(rejectedExecutionHandler, "rejectedHandler");
    }

    public static Runnable pollTaskFrom(Queue<Runnable> queue) {
        Runnable runnablePoll;
        do {
            runnablePoll = queue.poll();
        } while (runnablePoll == WAKEUP_TASK);
        return runnablePoll;
    }

    private boolean fetchFromScheduledTaskQueue() {
        long jNanoTime = AbstractScheduledEventExecutor.nanoTime();
        Runnable runnablePollScheduledTask = pollScheduledTask(jNanoTime);
        while (true) {
            Runnable runnable = runnablePollScheduledTask;
            if (runnable == null) {
                return true;
            }
            if (!this.taskQueue.offer(runnable)) {
                scheduledTaskQueue().add((ScheduledFutureTask) runnable);
                return false;
            }
            runnablePollScheduledTask = pollScheduledTask(jNanoTime);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Runnable, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [io.netty.util.internal.logging.InternalLogger, java.lang.Throwable] */
    private boolean runShutdownHooks() {
        boolean z = false;
        while (!this.shutdownHooks.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.shutdownHooks);
            this.shutdownHooks.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((Runnable) it.next()).run();
                } finally {
                    z = true;
                }
                z = true;
            }
        }
        if (z) {
            this.lastExecutionTime = ScheduledFutureTask.nanoTime();
        }
        return z;
    }

    private void throwIfInEventLoop(String str) {
        if (inEventLoop()) {
            throw new RejectedExecutionException("Calling " + str + " from within the EventLoop is not allowed");
        }
    }

    public static void reject() {
        throw new RejectedExecutionException("event executor terminated");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.netty.util.concurrent.SingleThreadEventExecutor] */
    private void startThread() {
        ?? CompareAndSet;
        if (this.state != 1 || (CompareAndSet = STATE_UPDATER.compareAndSet(this, 1, 2)) == 0) {
            return;
        }
        try {
            CompareAndSet = this;
            CompareAndSet.doStartThread();
        } catch (Throwable unused) {
            STATE_UPDATER.set(this, 1);
            PlatformDependent.throwException(CompareAndSet);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.netty.util.concurrent.SingleThreadEventExecutor] */
    private boolean ensureThreadStarted(int i) {
        ?? r0 = i;
        if (r0 != 1) {
            return false;
        }
        try {
            r0 = this;
            r0.doStartThread();
            return false;
        } catch (Throwable th) {
            STATE_UPDATER.set(this, 5);
            this.terminationFuture.tryFailure(th);
            if (r0 instanceof Exception) {
                return true;
            }
            PlatformDependent.throwException(th);
            return true;
        }
    }

    private void doStartThread() {
        if (!$assertionsDisabled && this.thread != null) {
            throw new AssertionError();
        }
        this.executor.execute(new Runnable() { // from class: io.netty.util.concurrent.SingleThreadEventExecutor.5
            /* JADX WARN: Code restructure failed: missing block: B:107:0x047e, code lost:
            
                r7 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:108:0x047f, code lost:
            
                io.netty.util.concurrent.FastThreadLocal.removeAll();
                io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER.set(r6.this$0, 5);
                r6.this$0.threadLock.release();
             */
            /* JADX WARN: Code restructure failed: missing block: B:109:0x04a3, code lost:
            
                if (r6.this$0.taskQueue.isEmpty() == false) goto L110;
             */
            /* JADX WARN: Code restructure failed: missing block: B:112:0x04b1, code lost:
            
                io.netty.util.concurrent.SingleThreadEventExecutor.logger.warn(com.autel.base.proguard.p0.a("An event executor terminated with non-empty task queue (").append(r6.this$0.taskQueue.size()).append(')').toString());
             */
            /* JADX WARN: Code restructure failed: missing block: B:113:0x04d5, code lost:
            
                r6.this$0.terminationFuture.setSuccess(false);
             */
            /* JADX WARN: Code restructure failed: missing block: B:114:0x04e4, code lost:
            
                throw r7;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00f5, code lost:
            
                r7 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x015b, code lost:
            
                throw r7;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x02ae, code lost:
            
                r7 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x02af, code lost:
            
                io.netty.util.concurrent.FastThreadLocal.removeAll();
                io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER.set(r6.this$0, 5);
                r6.this$0.threadLock.release();
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:0x02d3, code lost:
            
                if (r6.this$0.taskQueue.isEmpty() == false) goto L70;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x02e1, code lost:
            
                io.netty.util.concurrent.SingleThreadEventExecutor.logger.warn(com.autel.base.proguard.p0.a("An event executor terminated with non-empty task queue (").append(r6.this$0.taskQueue.size()).append(')').toString());
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x0305, code lost:
            
                r6.this$0.terminationFuture.setSuccess(false);
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0314, code lost:
            
                throw r7;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 1466
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.AnonymousClass5.run():void");
            }
        });
    }

    @Deprecated
    public Queue<Runnable> newTaskQueue() {
        return newTaskQueue(this.maxPendingTasks);
    }

    public Queue<Runnable> newTaskQueue(int i) {
        return new LinkedBlockingQueue(i);
    }

    public void interruptThread() {
        Thread thread = this.thread;
        if (thread == null) {
            this.interrupted = true;
        } else {
            thread.interrupt();
        }
    }

    public Runnable pollTask() {
        if ($assertionsDisabled || inEventLoop()) {
            return pollTaskFrom(this.taskQueue);
        }
        throw new AssertionError();
    }

    public Runnable takeTask() {
        Runnable runnable;
        if (!$assertionsDisabled && !inEventLoop()) {
            throw new AssertionError();
        }
        Queue<Runnable> queue = this.taskQueue;
        if (!(queue instanceof BlockingQueue)) {
            throw new UnsupportedOperationException();
        }
        BlockingQueue blockingQueue = (BlockingQueue) queue;
        do {
            ScheduledFutureTask<?> scheduledFutureTaskPeekScheduledTask = peekScheduledTask();
            if (scheduledFutureTaskPeekScheduledTask == null) {
                Runnable runnable2 = null;
                try {
                    Runnable runnable3 = (Runnable) blockingQueue.take();
                    runnable2 = runnable3;
                    if (runnable3 == WAKEUP_TASK) {
                        runnable2 = null;
                    }
                } catch (InterruptedException unused) {
                }
                return runnable2;
            }
            long jDelayNanos = scheduledFutureTaskPeekScheduledTask.delayNanos();
            runnable = null;
            if (jDelayNanos > 0) {
                try {
                    runnable = (Runnable) blockingQueue.poll(jDelayNanos, TimeUnit.NANOSECONDS);
                } catch (InterruptedException unused2) {
                    return null;
                }
            }
            if (runnable == null) {
                fetchFromScheduledTaskQueue();
                runnable = (Runnable) blockingQueue.poll();
            }
        } while (runnable == null);
        return runnable;
    }

    public Runnable peekTask() {
        if ($assertionsDisabled || inEventLoop()) {
            return this.taskQueue.peek();
        }
        throw new AssertionError();
    }

    public boolean hasTasks() {
        if ($assertionsDisabled || inEventLoop()) {
            return !this.taskQueue.isEmpty();
        }
        throw new AssertionError();
    }

    public int pendingTasks() {
        return this.taskQueue.size();
    }

    public void addTask(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        if (offerTask(runnable)) {
            return;
        }
        reject(runnable);
    }

    public final boolean offerTask(Runnable runnable) {
        if (isShutdown()) {
            reject();
        }
        return this.taskQueue.offer(runnable);
    }

    public boolean removeTask(Runnable runnable) {
        if (runnable != null) {
            return this.taskQueue.remove(runnable);
        }
        throw new NullPointerException("task");
    }

    public boolean runAllTasks() {
        boolean zFetchFromScheduledTaskQueue;
        if (!$assertionsDisabled && !inEventLoop()) {
            throw new AssertionError();
        }
        boolean z = false;
        do {
            zFetchFromScheduledTaskQueue = fetchFromScheduledTaskQueue();
            if (runAllTasksFrom(this.taskQueue)) {
                z = true;
            }
        } while (!zFetchFromScheduledTaskQueue);
        if (z) {
            this.lastExecutionTime = ScheduledFutureTask.nanoTime();
        }
        boolean z2 = z;
        afterRunningAllTasks();
        return z2;
    }

    public final boolean runAllTasksFrom(Queue<Runnable> queue) {
        Runnable runnablePollTaskFrom;
        Runnable runnablePollTaskFrom2 = pollTaskFrom(queue);
        Runnable runnable = runnablePollTaskFrom2;
        if (runnablePollTaskFrom2 == null) {
            return false;
        }
        do {
            AbstractEventExecutor.safeExecute(runnable);
            runnablePollTaskFrom = pollTaskFrom(queue);
            runnable = runnablePollTaskFrom;
        } while (runnablePollTaskFrom != null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean runAllTasks(long r6) {
        /*
            r5 = this;
            r0 = r5
            r1 = r0
            boolean r1 = r1.fetchFromScheduledTaskQueue()
            java.lang.Runnable r0 = r0.pollTask()
            r1 = r0
            r8 = r1
            if (r0 != 0) goto L14
            r0 = r5
            r0.afterRunningAllTasks()
            r0 = 0
            return r0
        L14:
            long r0 = io.netty.util.concurrent.ScheduledFutureTask.nanoTime()
            r1 = r6
            long r0 = r0 + r1
            r6 = r0
            r0 = 0
            r9 = r0
        L1d:
            r0 = r9
            r1 = r8
            io.netty.util.concurrent.AbstractEventExecutor.safeExecute(r1)
            r1 = 1
            long r0 = r0 + r1
            r1 = r0; r1 = r0; 
            r9 = r1
            r1 = 63
            long r0 = r0 & r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L3f
            long r0 = io.netty.util.concurrent.ScheduledFutureTask.nanoTime()
            r1 = r0; r1 = r0; 
            r11 = r1
            r1 = r6
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L3f
            goto L4d
        L3f:
            r0 = r5
            java.lang.Runnable r0 = r0.pollTask()
            r1 = r0
            r8 = r1
            if (r0 != 0) goto L1d
            long r0 = io.netty.util.concurrent.ScheduledFutureTask.nanoTime()
            r11 = r0
        L4d:
            r0 = r5
            r1 = r0
            r1.afterRunningAllTasks()
            r1 = r11
            r0.lastExecutionTime = r1
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(long):boolean");
    }

    public void afterRunningAllTasks() {
    }

    public long delayNanos(long j) {
        ScheduledFutureTask<?> scheduledFutureTaskPeekScheduledTask = peekScheduledTask();
        return scheduledFutureTaskPeekScheduledTask == null ? SCHEDULE_PURGE_INTERVAL : scheduledFutureTaskPeekScheduledTask.delayNanos(j);
    }

    public long deadlineNanos() {
        ScheduledFutureTask<?> scheduledFutureTaskPeekScheduledTask = peekScheduledTask();
        return scheduledFutureTaskPeekScheduledTask == null ? AbstractScheduledEventExecutor.nanoTime() + SCHEDULE_PURGE_INTERVAL : scheduledFutureTaskPeekScheduledTask.deadlineNanos();
    }

    public void updateLastExecutionTime() {
        this.lastExecutionTime = ScheduledFutureTask.nanoTime();
    }

    public abstract void run();

    public void cleanup() {
    }

    public void wakeup(boolean z) {
        if (!z || this.state == 3) {
            this.taskQueue.offer(WAKEUP_TASK);
        }
    }

    @Override // io.netty.util.concurrent.EventExecutor
    public boolean inEventLoop(Thread thread) {
        return thread == this.thread;
    }

    public void addShutdownHook(final Runnable runnable) {
        if (inEventLoop()) {
            this.shutdownHooks.add(runnable);
        } else {
            execute(new Runnable() { // from class: io.netty.util.concurrent.SingleThreadEventExecutor.3
                @Override // java.lang.Runnable
                public void run() {
                    SingleThreadEventExecutor.this.shutdownHooks.add(runnable);
                }
            });
        }
    }

    public void removeShutdownHook(final Runnable runnable) {
        if (inEventLoop()) {
            this.shutdownHooks.remove(runnable);
        } else {
            execute(new Runnable() { // from class: io.netty.util.concurrent.SingleThreadEventExecutor.4
                @Override // java.lang.Runnable
                public void run() {
                    SingleThreadEventExecutor.this.shutdownHooks.remove(runnable);
                }
            });
        }
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> shutdownGracefully(long j, long j2, TimeUnit timeUnit) {
        int i;
        if (j < 0) {
            throw new IllegalArgumentException("quietPeriod: " + j + " (expected >= 0)");
        }
        if (j2 < j) {
            throw new IllegalArgumentException("timeout: " + j2 + " (expected >= quietPeriod (" + j + "))");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit");
        }
        if (isShuttingDown()) {
            return terminationFuture();
        }
        boolean zInEventLoop = inEventLoop();
        while (!isShuttingDown()) {
            boolean z = true;
            int i2 = this.state;
            if (zInEventLoop || i2 == 1 || i2 == 2) {
                i = 3;
            } else {
                z = false;
                i = i2;
            }
            if (STATE_UPDATER.compareAndSet(this, i2, i)) {
                this.gracefulShutdownQuietPeriod = timeUnit.toNanos(j);
                this.gracefulShutdownTimeout = timeUnit.toNanos(j2);
                if (ensureThreadStarted(i2)) {
                    return this.terminationFuture;
                }
                if (z) {
                    wakeup(zInEventLoop);
                }
                return terminationFuture();
            }
        }
        return terminationFuture();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }

    @Override // io.netty.util.concurrent.AbstractEventExecutor, java.util.concurrent.ExecutorService, io.netty.util.concurrent.EventExecutorGroup
    @Deprecated
    public void shutdown() {
        int i;
        if (isShutdown()) {
            return;
        }
        boolean zInEventLoop = inEventLoop();
        while (!isShuttingDown()) {
            boolean z = true;
            int i2 = this.state;
            if (zInEventLoop || i2 == 1 || i2 == 2 || i2 == 3) {
                i = 4;
            } else {
                z = false;
                i = i2;
            }
            if (STATE_UPDATER.compareAndSet(this, i2, i)) {
                if (!ensureThreadStarted(i2) && z) {
                    wakeup(zInEventLoop);
                    return;
                }
                return;
            }
        }
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public boolean isShuttingDown() {
        return this.state >= 3;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.state >= 4;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.state == 5;
    }

    public boolean confirmShutdown() throws InterruptedException {
        if (!isShuttingDown()) {
            return false;
        }
        if (!inEventLoop()) {
            throw new IllegalStateException("must be invoked from an event loop");
        }
        cancelScheduledTasks();
        if (this.gracefulShutdownStartTime == 0) {
            this.gracefulShutdownStartTime = ScheduledFutureTask.nanoTime();
        }
        if (runAllTasks() || runShutdownHooks()) {
            if (isShutdown() || this.gracefulShutdownQuietPeriod == 0) {
                return true;
            }
            wakeup(true);
            return false;
        }
        long jNanoTime = ScheduledFutureTask.nanoTime();
        if (isShutdown() || jNanoTime - this.gracefulShutdownStartTime > this.gracefulShutdownTimeout || jNanoTime - this.lastExecutionTime > this.gracefulShutdownQuietPeriod) {
            return true;
        }
        wakeup(true);
        try {
            Thread.sleep(100L);
            return false;
        } catch (InterruptedException unused) {
            return false;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit");
        }
        if (inEventLoop()) {
            throw new IllegalStateException("cannot await termination of the current thread");
        }
        if (this.threadLock.tryAcquire(j, timeUnit)) {
            this.threadLock.release();
        }
        return isTerminated();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        boolean zInEventLoop = inEventLoop();
        addTask(runnable);
        if (!zInEventLoop) {
            startThread();
            if (isShutdown()) {
                boolean zRemoveTask = false;
                try {
                    zRemoveTask = removeTask(runnable);
                } catch (UnsupportedOperationException unused) {
                }
                if (zRemoveTask) {
                    reject();
                }
            }
        }
        if (this.addTaskWakesUp || !wakesUpForTask(runnable)) {
            return;
        }
        wakeup(zInEventLoop);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        throwIfInEventLoop("invokeAny");
        return (T) super.invokeAny(collection);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        throwIfInEventLoop("invokeAny");
        return (T) super.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        throwIfInEventLoop("invokeAll");
        return super.invokeAll(collection);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        throwIfInEventLoop("invokeAll");
        return super.invokeAll(collection, j, timeUnit);
    }

    public final ThreadProperties threadProperties() {
        ThreadProperties threadProperties = this.threadProperties;
        ThreadProperties threadProperties2 = threadProperties;
        if (threadProperties == null) {
            Thread thread = this.thread;
            Thread thread2 = thread;
            if (thread == null) {
                boolean z = $assertionsDisabled;
                if (!z && inEventLoop()) {
                    throw new AssertionError();
                }
                submit(NOOP_TASK).syncUninterruptibly();
                thread2 = this.thread;
                if (!z && thread2 == null) {
                    throw new AssertionError();
                }
            }
            DefaultThreadProperties defaultThreadProperties = new DefaultThreadProperties(thread2);
            threadProperties2 = !PROPERTIES_UPDATER.compareAndSet(this, null, defaultThreadProperties) ? this.threadProperties : defaultThreadProperties;
        }
        return threadProperties2;
    }

    public boolean wakesUpForTask(Runnable runnable) {
        return true;
    }

    public final void reject(Runnable runnable) {
        this.rejectedExecutionHandler.rejected(runnable, this);
    }
}
