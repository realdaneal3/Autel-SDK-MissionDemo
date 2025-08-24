package io.netty.util.concurrent;

import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/GlobalEventExecutor.class */
public final class GlobalEventExecutor extends AbstractScheduledEventExecutor {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) GlobalEventExecutor.class);
    private static final long SCHEDULE_QUIET_PERIOD_INTERVAL = TimeUnit.SECONDS.toNanos(1);
    public static final GlobalEventExecutor INSTANCE = new GlobalEventExecutor();
    public final BlockingQueue<Runnable> taskQueue;
    public final ScheduledFutureTask<Void> quietPeriodTask;
    public final ThreadFactory threadFactory;
    private final TaskRunner taskRunner;
    private final AtomicBoolean started;
    public volatile Thread thread;
    private final Future<?> terminationFuture;

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/GlobalEventExecutor$TaskRunner.class */
    public final class TaskRunner implements Runnable {
        public static final /* synthetic */ boolean $assertionsDisabled = !GlobalEventExecutor.class.desiredAssertionStatus();

        public TaskRunner() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (true) {
                Runnable runnableTakeTask = GlobalEventExecutor.this.takeTask();
                if (runnableTakeTask != null) {
                    try {
                        runnableTakeTask.run();
                    } catch (Throwable th) {
                        GlobalEventExecutor.logger.warn("Unexpected exception from the global event executor: ", th);
                    }
                    if (runnableTakeTask != GlobalEventExecutor.this.quietPeriodTask) {
                        continue;
                    }
                }
                GlobalEventExecutor globalEventExecutor = GlobalEventExecutor.this;
                PriorityQueue<ScheduledFutureTask<?>> priorityQueue = globalEventExecutor.scheduledTaskQueue;
                if (globalEventExecutor.taskQueue.isEmpty() && (priorityQueue == null || priorityQueue.size() == 1)) {
                    boolean zCompareAndSet = GlobalEventExecutor.this.started.compareAndSet(true, false);
                    if (!$assertionsDisabled && !zCompareAndSet) {
                        throw new AssertionError();
                    }
                    if ((GlobalEventExecutor.this.taskQueue.isEmpty() && (priorityQueue == null || priorityQueue.size() == 1)) || !GlobalEventExecutor.this.started.compareAndSet(false, true)) {
                        return;
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v1 io.netty.util.concurrent.ScheduledFutureTask<java.lang.Void>, still in use, count: 2, list:
          (r6v1 io.netty.util.concurrent.ScheduledFutureTask<java.lang.Void>) from 0x0038: IPUT 
          (r6v1 io.netty.util.concurrent.ScheduledFutureTask<java.lang.Void>)
          (r15v0 'this' io.netty.util.concurrent.GlobalEventExecutor A[IMMUTABLE_TYPE, THIS])
         io.netty.util.concurrent.GlobalEventExecutor.quietPeriodTask io.netty.util.concurrent.ScheduledFutureTask
          (r6v1 io.netty.util.concurrent.ScheduledFutureTask<java.lang.Void>) from 0x007a: INVOKE 
          (r0v1 io.netty.util.internal.PriorityQueue<io.netty.util.concurrent.ScheduledFutureTask<?>>)
          (r6v1 io.netty.util.concurrent.ScheduledFutureTask<java.lang.Void>)
         INTERFACE call: java.util.Queue.add(java.lang.Object):boolean A[MD:(E):boolean (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    private GlobalEventExecutor() {
        /*
            r15 = this;
            r0 = r15
            r1 = r0
            r2 = r0; r3 = r1; 
            r4 = r2; r5 = r3; 
            r6 = r4; r7 = r5; 
            r7.<init>()
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r8 = r7
            r8.<init>()
            r6.taskQueue = r7
            io.netty.util.concurrent.ScheduledFutureTask r6 = new io.netty.util.concurrent.ScheduledFutureTask
            r7 = r6
            r8 = r7
            r16 = r8
            r8 = r15
            io.netty.util.concurrent.GlobalEventExecutor$1 r9 = new io.netty.util.concurrent.GlobalEventExecutor$1
            r10 = r9
            r11 = r15
            r10.<init>()
            r10 = 0
            java.util.concurrent.Callable r9 = java.util.concurrent.Executors.callable(r9, r10)
            r17 = r9
            long r9 = io.netty.util.concurrent.GlobalEventExecutor.SCHEDULE_QUIET_PERIOD_INTERVAL
            r10 = r9; r7 = r5; 
            long r10 = io.netty.util.concurrent.ScheduledFutureTask.deadlineNanos(r10)
            r18 = r10
            long r9 = -r9
            r20 = r9
            r9 = r17
            r10 = r18
            r11 = r20
            r7.<init>(r8, r9, r10, r11)
            r5.quietPeriodTask = r6
            io.netty.util.concurrent.DefaultThreadFactory r5 = new io.netty.util.concurrent.DefaultThreadFactory
            r6 = r5
            java.lang.Class<io.netty.util.concurrent.GlobalEventExecutor> r7 = io.netty.util.concurrent.GlobalEventExecutor.class
            java.lang.String r7 = io.netty.util.concurrent.DefaultThreadFactory.toPoolName(r7)
            r8 = 0
            r9 = 5
            r10 = 0
            r6.<init>(r7, r8, r9, r10)
            r4.threadFactory = r5
            io.netty.util.concurrent.GlobalEventExecutor$TaskRunner r4 = new io.netty.util.concurrent.GlobalEventExecutor$TaskRunner
            r5 = r4
            r6 = r15
            r5.<init>()
            r3.taskRunner = r4
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r4 = r3
            r4.<init>()
            r2.started = r3
            io.netty.util.concurrent.FailedFuture r2 = new io.netty.util.concurrent.FailedFuture
            r3 = r2
            r4 = r15
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            r6 = r5
            r15 = r6
            r5.<init>()
            r5 = r15
            r3.<init>(r4, r5)
            r1.terminationFuture = r2
            io.netty.util.internal.PriorityQueue r0 = r0.scheduledTaskQueue()
            r1 = r16
            boolean r0 = r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.concurrent.GlobalEventExecutor.<init>():void");
    }

    private void fetchFromScheduledTaskQueue() {
        long jNanoTime = AbstractScheduledEventExecutor.nanoTime();
        Runnable runnablePollScheduledTask = pollScheduledTask(jNanoTime);
        while (true) {
            Runnable runnable = runnablePollScheduledTask;
            if (runnable == null) {
                return;
            }
            this.taskQueue.add(runnable);
            runnablePollScheduledTask = pollScheduledTask(jNanoTime);
        }
    }

    private void addTask(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        this.taskQueue.add(runnable);
    }

    private void startThread() {
        if (this.started.compareAndSet(false, true)) {
            final Thread threadNewThread = this.threadFactory.newThread(this.taskRunner);
            AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: io.netty.util.concurrent.GlobalEventExecutor.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedAction
                public Void run() {
                    threadNewThread.setContextClassLoader(null);
                    return null;
                }
            });
            this.thread = threadNewThread;
            threadNewThread.start();
        }
    }

    public Runnable takeTask() throws InterruptedException {
        Runnable runnablePoll;
        BlockingQueue<Runnable> blockingQueue = this.taskQueue;
        do {
            ScheduledFutureTask<?> scheduledFutureTaskPeekScheduledTask = peekScheduledTask();
            if (scheduledFutureTaskPeekScheduledTask == null) {
                Runnable runnableTake = null;
                try {
                    runnableTake = blockingQueue.take();
                } catch (InterruptedException unused) {
                }
                return runnableTake;
            }
            long jDelayNanos = scheduledFutureTaskPeekScheduledTask.delayNanos();
            if (jDelayNanos > 0) {
                try {
                    runnablePoll = blockingQueue.poll(jDelayNanos, TimeUnit.NANOSECONDS);
                } catch (InterruptedException unused2) {
                    return null;
                }
            } else {
                runnablePoll = blockingQueue.poll();
            }
            if (runnablePoll == null) {
                fetchFromScheduledTaskQueue();
                runnablePoll = blockingQueue.poll();
            }
        } while (runnablePoll == null);
        return runnablePoll;
    }

    public int pendingTasks() {
        return this.taskQueue.size();
    }

    @Override // io.netty.util.concurrent.EventExecutor
    public boolean inEventLoop(Thread thread) {
        return thread == this.thread;
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> shutdownGracefully(long j, long j2, TimeUnit timeUnit) {
        return terminationFuture();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> terminationFuture() {
        return this.terminationFuture;
    }

    @Override // io.netty.util.concurrent.AbstractEventExecutor, java.util.concurrent.ExecutorService, io.netty.util.concurrent.EventExecutorGroup
    @Deprecated
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public boolean isShuttingDown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return false;
    }

    public boolean awaitInactivity(long j, TimeUnit timeUnit) throws InterruptedException {
        if (timeUnit == null) {
            throw new NullPointerException("unit");
        }
        Thread thread = this.thread;
        if (thread == null) {
            throw new IllegalStateException("thread was not started");
        }
        thread.join(timeUnit.toMillis(j));
        return !thread.isAlive();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        addTask(runnable);
        if (inEventLoop()) {
            return;
        }
        startThread();
    }
}
