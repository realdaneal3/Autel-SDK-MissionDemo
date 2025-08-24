package io.netty.channel.nio;

import com.autel.base.proguard.m0;
import com.autel.base.proguard.w;
import io.netty.channel.ChannelException;
import io.netty.channel.EventLoopException;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.nio.AbstractNioChannel;
import io.netty.util.IntSupplier;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReflectionUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/nio/NioEventLoop.class */
public final class NioEventLoop extends SingleThreadEventLoop {
    private static final int CLEANUP_INTERVAL = 256;
    private static final int MIN_PREMATURE_SELECTOR_RETURNS = 3;
    private static final int SELECTOR_AUTO_REBUILD_THRESHOLD;
    private final IntSupplier selectNowSupplier;
    private Selector selector;
    private Selector unwrappedSelector;
    private SelectedSelectionKeySet selectedKeys;
    private final SelectorProvider provider;
    private final AtomicBoolean wakenUp;
    private final SelectStrategy selectStrategy;
    private volatile int ioRatio;
    private int cancelledKeys;
    private boolean needsToSelectAgain;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) NioEventLoop.class);
    private static final boolean DISABLE_KEY_SET_OPTIMIZATION = SystemPropertyUtil.getBoolean("io.netty.noKeySetOptimization", false);

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/nio/NioEventLoop$SelectorTuple.class */
    public static final class SelectorTuple {
        public final Selector unwrappedSelector;
        public final Selector selector;

        public SelectorTuple(Selector selector) {
            this.unwrappedSelector = selector;
            this.selector = selector;
        }

        public SelectorTuple(Selector selector, Selector selector2) {
            this.unwrappedSelector = selector;
            this.selector = selector2;
        }
    }

    public NioEventLoop(NioEventLoopGroup nioEventLoopGroup, Executor executor, SelectorProvider selectorProvider, SelectStrategy selectStrategy, RejectedExecutionHandler rejectedExecutionHandler) throws IOException {
        super((EventLoopGroup) nioEventLoopGroup, executor, false, SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS, rejectedExecutionHandler);
        this.selectNowSupplier = new IntSupplier() { // from class: io.netty.channel.nio.NioEventLoop.1
            @Override // io.netty.util.IntSupplier
            public int get() {
                return NioEventLoop.this.selectNow();
            }
        };
        this.wakenUp = new AtomicBoolean();
        this.ioRatio = 50;
        if (selectorProvider == null) {
            throw new NullPointerException("selectorProvider");
        }
        if (selectStrategy == null) {
            throw new NullPointerException("selectStrategy");
        }
        this.provider = selectorProvider;
        SelectorTuple selectorTupleOpenSelector = openSelector();
        this.selector = selectorTupleOpenSelector.selector;
        this.unwrappedSelector = selectorTupleOpenSelector.unwrappedSelector;
        this.selectStrategy = selectStrategy;
    }

    private SelectorTuple openSelector() throws IOException {
        try {
            final AbstractSelector abstractSelectorOpenSelector = this.provider.openSelector();
            if (DISABLE_KEY_SET_OPTIMIZATION) {
                return new SelectorTuple(abstractSelectorOpenSelector);
            }
            Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.channel.nio.NioEventLoop.3
                @Override // java.security.PrivilegedAction
                public Object run() {
                    Object cls = "sun.nio.ch.SelectorImpl";
                    try {
                        cls = Class.forName("sun.nio.ch.SelectorImpl", false, PlatformDependent.getSystemClassLoader());
                        return cls;
                    } catch (Throwable unused) {
                        return cls;
                    }
                }
            });
            if (objDoPrivileged instanceof Class) {
                final Class cls = (Class) objDoPrivileged;
                if (cls.isAssignableFrom(abstractSelectorOpenSelector.getClass())) {
                    final SelectedSelectionKeySet selectedSelectionKeySet = new SelectedSelectionKeySet();
                    Object objDoPrivileged2 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.channel.nio.NioEventLoop.4
                        /* JADX WARN: Not initialized variable reg: 0, insn: 0x0091: RETURN (r0 I:java.lang.Object), block:B:31:0x0091 */
                        /* JADX WARN: Not initialized variable reg: 0, insn: 0x0092: RETURN (r0 I:java.lang.Object), block:B:32:0x0092 */
                        @Override // java.security.PrivilegedAction
                        public Object run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                            Object obj;
                            Object obj2;
                            try {
                                Field declaredField = cls.getDeclaredField("selectedKeys");
                                Field declaredField2 = cls.getDeclaredField("publicSelectedKeys");
                                if (PlatformDependent.javaVersion() >= 9 && PlatformDependent.hasUnsafe()) {
                                    long jObjectFieldOffset = PlatformDependent.objectFieldOffset(declaredField);
                                    long jObjectFieldOffset2 = PlatformDependent.objectFieldOffset(declaredField2);
                                    if (jObjectFieldOffset != -1 && jObjectFieldOffset2 != -1) {
                                        PlatformDependent.putObject(abstractSelectorOpenSelector, jObjectFieldOffset, selectedSelectionKeySet);
                                        PlatformDependent.putObject(abstractSelectorOpenSelector, jObjectFieldOffset2, selectedSelectionKeySet);
                                        return null;
                                    }
                                }
                                Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredField, true);
                                if (thTrySetAccessible != null) {
                                    return thTrySetAccessible;
                                }
                                Throwable thTrySetAccessible2 = ReflectionUtil.trySetAccessible(declaredField2, true);
                                if (thTrySetAccessible2 != null) {
                                    return thTrySetAccessible2;
                                }
                                declaredField.set(abstractSelectorOpenSelector, selectedSelectionKeySet);
                                declaredField2.set(abstractSelectorOpenSelector, selectedSelectionKeySet);
                                return null;
                            } catch (IllegalAccessException unused) {
                                return obj2;
                            } catch (NoSuchFieldException unused2) {
                                return obj;
                            }
                        }
                    });
                    if (!(objDoPrivileged2 instanceof Exception)) {
                        this.selectedKeys = selectedSelectionKeySet;
                        logger.trace("instrumented a special java.util.Set into: {}", abstractSelectorOpenSelector);
                        return new SelectorTuple(abstractSelectorOpenSelector, new SelectedSelectionKeySetSelector(abstractSelectorOpenSelector, selectedSelectionKeySet));
                    }
                    this.selectedKeys = null;
                    logger.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Exception) objDoPrivileged2);
                    return new SelectorTuple(abstractSelectorOpenSelector);
                }
            }
            if (objDoPrivileged instanceof Throwable) {
                logger.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Throwable) objDoPrivileged);
            }
            return new SelectorTuple(abstractSelectorOpenSelector);
        } catch (IOException e) {
            throw new ChannelException("failed to open a new selector", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void register0(SelectableChannel selectableChannel, int i, NioTask<?> nioTask) throws ClosedChannelException {
        try {
            selectableChannel.register(this.unwrappedSelector, i, nioTask);
        } catch (Exception e) {
            throw new EventLoopException("failed to register a channel", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rebuildSelector0() throws ClosedChannelException {
        Selector selector = this.selector;
        if (selector == null) {
            return;
        }
        try {
            SelectorTuple selectorTupleOpenSelector = openSelector();
            int i = 0;
            for (SelectionKey selectionKey : selector.keys()) {
                Object objAttachment = selectionKey.attachment();
                try {
                    if (selectionKey.isValid() && selectionKey.channel().keyFor(selectorTupleOpenSelector.unwrappedSelector) == null) {
                        int iInterestOps = selectionKey.interestOps();
                        selectionKey.cancel();
                        SelectionKey selectionKeyRegister = selectionKey.channel().register(selectorTupleOpenSelector.unwrappedSelector, iInterestOps, objAttachment);
                        if (objAttachment instanceof AbstractNioChannel) {
                            ((AbstractNioChannel) objAttachment).selectionKey = selectionKeyRegister;
                        }
                        i++;
                    }
                } catch (Exception e) {
                    logger.warn("Failed to re-register a Channel to the new Selector.", (Throwable) e);
                    if (objAttachment instanceof AbstractNioChannel) {
                        AbstractNioChannel abstractNioChannel = (AbstractNioChannel) objAttachment;
                        abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
                    } else {
                        invokeChannelUnregistered((NioTask) objAttachment, selectionKey, e);
                    }
                }
            }
            this.selector = selectorTupleOpenSelector.selector;
            this.unwrappedSelector = selectorTupleOpenSelector.unwrappedSelector;
            try {
                selector.close();
            } catch (Throwable th) {
                if (logger.isWarnEnabled()) {
                    logger.warn("Failed to close the old Selector.", th);
                }
            }
            InternalLogger internalLogger = logger;
            if (internalLogger.isInfoEnabled()) {
                internalLogger.info("Migrated " + i + " channel(s) to the new Selector.");
            }
        } catch (Exception e2) {
            logger.warn("Failed to create a new Selector.", (Throwable) e2);
        }
    }

    private static void handleLoopException(Throwable th) throws InterruptedException {
        logger.warn("Unexpected exception in the selector loop.", th);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    private void processSelectedKeys() {
        if (this.selectedKeys != null) {
            processSelectedKeysOptimized();
        } else {
            processSelectedKeysPlain(this.selector.selectedKeys());
        }
    }

    private void processSelectedKeysPlain(Set<SelectionKey> set) {
        Set<SelectionKey> setSelectedKeys;
        if (set.isEmpty()) {
            return;
        }
        do {
            Iterator<SelectionKey> it = set.iterator();
            do {
                SelectionKey next = it.next();
                Object objAttachment = next.attachment();
                it.remove();
                if (objAttachment instanceof AbstractNioChannel) {
                    processSelectedKey(next, (AbstractNioChannel) objAttachment);
                } else {
                    processSelectedKey(next, (NioTask<SelectableChannel>) objAttachment);
                }
                if (!it.hasNext()) {
                    return;
                }
            } while (!this.needsToSelectAgain);
            selectAgain();
            setSelectedKeys = this.selector.selectedKeys();
            set = setSelectedKeys;
        } while (!setSelectedKeys.isEmpty());
    }

    private void processSelectedKeysOptimized() {
        int i = 0;
        while (true) {
            int i2 = i;
            SelectedSelectionKeySet selectedSelectionKeySet = this.selectedKeys;
            if (i2 >= selectedSelectionKeySet.size) {
                return;
            }
            SelectionKey[] selectionKeyArr = selectedSelectionKeySet.keys;
            SelectionKey selectionKey = selectionKeyArr[i];
            selectionKeyArr[i] = null;
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof AbstractNioChannel) {
                processSelectedKey(selectionKey, (AbstractNioChannel) objAttachment);
            } else {
                processSelectedKey(selectionKey, (NioTask<SelectableChannel>) objAttachment);
            }
            if (this.needsToSelectAgain) {
                this.selectedKeys.reset(i + 1);
                selectAgain();
                i = -1;
            }
            i++;
        }
    }

    private void processSelectedKey(SelectionKey selectionKey, AbstractNioChannel abstractNioChannel) {
        AbstractNioChannel.NioUnsafe nioUnsafeUnsafe = abstractNioChannel.unsafe();
        if (!selectionKey.isValid()) {
            try {
                NioEventLoop nioEventLoopEventLoop = abstractNioChannel.eventLoop();
                if (nioEventLoopEventLoop != this || nioEventLoopEventLoop == null) {
                    return;
                }
                nioUnsafeUnsafe.close(nioUnsafeUnsafe.voidPromise());
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            int i = selectionKey.readyOps();
            if ((i & 8) != 0) {
                selectionKey.interestOps(selectionKey.interestOps() & (-9));
                nioUnsafeUnsafe.finishConnect();
            }
            if ((i & 4) != 0) {
                abstractNioChannel.unsafe().forceFlush();
            }
            if ((i & 17) != 0 || i == 0) {
                nioUnsafeUnsafe.read();
            }
        } catch (CancelledKeyException unused2) {
            nioUnsafeUnsafe.close(nioUnsafeUnsafe.voidPromise());
        }
    }

    private static void processSelectedKey(SelectionKey selectionKey, NioTask<SelectableChannel> nioTask) {
        try {
            try {
                nioTask.channelReady(selectionKey.channel(), selectionKey);
                if (selectionKey.isValid()) {
                    return;
                }
                invokeChannelUnregistered(nioTask, selectionKey, null);
            } catch (Exception e) {
                selectionKey.cancel();
                invokeChannelUnregistered(nioTask, selectionKey, e);
            }
        } catch (Throwable th) {
            selectionKey.cancel();
            invokeChannelUnregistered(nioTask, selectionKey, null);
            throw th;
        }
    }

    private void closeAll() {
        selectAgain();
        Set<SelectionKey> setKeys = this.selector.keys();
        ArrayList arrayList = new ArrayList(setKeys.size());
        for (SelectionKey selectionKey : setKeys) {
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof AbstractNioChannel) {
                arrayList.add((AbstractNioChannel) objAttachment);
            } else {
                selectionKey.cancel();
                invokeChannelUnregistered((NioTask) objAttachment, selectionKey, null);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractNioChannel abstractNioChannel = (AbstractNioChannel) it.next();
            abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
        }
    }

    private static void invokeChannelUnregistered(NioTask<SelectableChannel> nioTask, SelectionKey selectionKey, Throwable th) {
        try {
            nioTask.channelUnregistered(selectionKey.channel(), th);
        } catch (Exception e) {
            logger.warn("Unexpected exception while running NioTask.channelUnregistered()", (Throwable) e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r9 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void select(boolean r7) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.nio.NioEventLoop.select(boolean):void");
    }

    private Selector selectRebuildSelector(int i) throws IOException {
        logger.warn("Selector.select() returned prematurely {} times in a row; rebuilding Selector {}.", Integer.valueOf(i), this.selector);
        rebuildSelector();
        Selector selector = this.selector;
        selector.selectNow();
        return selector;
    }

    private void selectAgain() {
        this.needsToSelectAgain = false;
        try {
            this.selector.selectNow();
        } catch (Throwable th) {
            logger.warn("Failed to update SelectionKeys.", th);
        }
    }

    static {
        if (SystemPropertyUtil.get("sun.nio.ch.bugLevel") == null) {
            try {
                AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: io.netty.channel.nio.NioEventLoop.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.security.PrivilegedAction
                    public Void run() {
                        System.setProperty("sun.nio.ch.bugLevel", "");
                        return null;
                    }
                });
            } catch (SecurityException e) {
                logger.debug("Unable to get/set System Property: sun.nio.ch.bugLevel", (Throwable) e);
            }
        }
        int i = SystemPropertyUtil.getInt("io.netty.selectorAutoRebuildThreshold", 512);
        int i2 = i;
        if (i < 3) {
            i2 = 0;
        }
        SELECTOR_AUTO_REBUILD_THRESHOLD = i2;
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("-Dio.netty.noKeySetOptimization: {}", Boolean.valueOf(DISABLE_KEY_SET_OPTIMIZATION));
            internalLogger.debug("-Dio.netty.selectorAutoRebuildThreshold: {}", Integer.valueOf(i2));
        }
    }

    public SelectorProvider selectorProvider() {
        return this.provider;
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    public Queue<Runnable> newTaskQueue(int i) {
        return i == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i);
    }

    public void register(final SelectableChannel selectableChannel, final int i, final NioTask<?> nioTask) throws ClosedChannelException {
        if (selectableChannel == null) {
            throw new NullPointerException("ch");
        }
        if (i == 0) {
            throw new IllegalArgumentException("interestOps must be non-zero.");
        }
        if ((i & (selectableChannel.validOps() ^ (-1))) != 0) {
            throw new IllegalArgumentException(m0.a("invalid interestOps: ", i, "(validOps: ").append(selectableChannel.validOps()).append(')').toString());
        }
        if (nioTask == null) {
            throw new NullPointerException("task");
        }
        if (isShutdown()) {
            throw new IllegalStateException("event loop shut down");
        }
        if (inEventLoop()) {
            register0(selectableChannel, i, nioTask);
            return;
        }
        try {
            submit(new Runnable() { // from class: io.netty.channel.nio.NioEventLoop.5
                @Override // java.lang.Runnable
                public void run() throws ClosedChannelException {
                    NioEventLoop.this.register0(selectableChannel, i, nioTask);
                }
            }).sync2();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    public void setIoRatio(int i) {
        if (i <= 0 || i > 100) {
            throw new IllegalArgumentException(w.a("ioRatio: ", i, " (expected: 0 < ioRatio <= 100)"));
        }
        this.ioRatio = i;
    }

    public void rebuildSelector() {
        if (inEventLoop()) {
            rebuildSelector0();
        } else {
            execute(new Runnable() { // from class: io.netty.channel.nio.NioEventLoop.6
                @Override // java.lang.Runnable
                public void run() throws ClosedChannelException {
                    NioEventLoop.this.rebuildSelector0();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #2 {all -> 0x00a9, blocks: (B:2:0x0000, B:3:0x000a, B:4:0x0014, B:6:0x0033, B:8:0x0049, B:9:0x0051, B:13:0x006b, B:18:0x0078, B:20:0x0081, B:23:0x008e, B:25:0x0096, B:27:0x00a3, B:28:0x00a8, B:16:0x0073, B:17:0x0077, B:31:0x00ad, B:12:0x0066, B:19:0x007e), top: B:43:0x0000, inners: #0, #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0000 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18, types: [io.netty.channel.nio.NioEventLoop, io.netty.util.concurrent.SingleThreadEventExecutor, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.netty.channel.nio.NioEventLoop, java.io.IOException] */
    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.InterruptedException {
        /*
            r7 = this;
        L0:
            r0 = r7
            io.netty.channel.SelectStrategy r0 = r0.selectStrategy     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            r1 = r7
            r2 = r1
            io.netty.util.IntSupplier r2 = r2.selectNowSupplier     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            r8 = r2
            boolean r1 = r1.hasTasks()     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            r2 = r8
            r3 = r1; r1 = r2; r2 = r3;      // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            int r0 = r0.calculateStrategy(r1, r2)     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            switch(r0) {
                case -3: goto L33;
                case -2: goto L0;
                case -1: goto L33;
                default: goto L30;
            }     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
        L30:
            goto L51
        L33:
            r0 = r7
            r1 = r0
            r2 = r1
            java.util.concurrent.atomic.AtomicBoolean r2 = r2.wakenUp     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            r3 = 0
            boolean r2 = r2.getAndSet(r3)     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            r1.select(r2)     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.wakenUp     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            if (r0 == 0) goto L51
            r0 = r7
            java.nio.channels.Selector r0 = r0.selector     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
            java.nio.channels.Selector r0 = r0.wakeup()     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lac
        L51:
            r0 = r7
            r1 = r0
            r2 = r1
            r3 = 0
            r2.cancelledKeys = r3     // Catch: java.lang.Throwable -> La9
            r2 = 0
            r1.needsToSelectAgain = r2     // Catch: java.lang.Throwable -> La9
            int r0 = r0.ioRatio     // Catch: java.lang.Throwable -> La9
            r1 = r0
            r8 = r1
            r1 = 100
            if (r0 != r1) goto L78
            r0 = r7
            r1 = r0
            r1.processSelectedKeys()     // Catch: java.lang.Throwable -> L72
            boolean r0 = r0.runAllTasks()     // Catch: java.lang.Throwable -> L72 java.lang.Throwable -> La9
        L6e:
            goto Lb9
        L72:
            r1 = move-exception
            boolean r1 = r1.runAllTasks()     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> La9
        L78:
            r0 = r7
            r1 = r0
            long r2 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> La9
            r9 = r2
            r1.processSelectedKeys()     // Catch: java.lang.Throwable -> L95
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La9
            r2 = r9
            long r1 = r1 - r2
            r2 = 100
            r3 = r8
            int r2 = r2 - r3
            long r2 = (long) r2
            long r1 = r1 * r2
            r2 = r8
            long r2 = (long) r2
            long r1 = r1 / r2
            boolean r0 = r0.runAllTasks(r1)     // Catch: java.lang.Throwable -> La9
            goto L6e
        L95:
            r1 = move-exception
            long r2 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> La9
            r3 = r9
            long r2 = r2 - r3
            r3 = 100
            r4 = r8
            int r3 = r3 - r4
            long r3 = (long) r3
            long r2 = r2 * r3
            r3 = r8
            long r3 = (long) r3
            long r2 = r2 / r3
            boolean r1 = r1.runAllTasks(r2)     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> La9
        La9:
            goto Lb6
        Lac:
            r1 = move-exception
            r1.rebuildSelector0()     // Catch: java.lang.Throwable -> La9
            handleLoopException(r0)     // Catch: java.lang.Throwable -> La9
            goto L0
        Lb6:
            handleLoopException(r0)     // Catch: java.lang.Throwable -> La9
        Lb9:
            r0 = r7
            boolean r0 = r0.isShuttingDown()     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L0
            r0 = r7
            r1 = r0
            r1.closeAll()     // Catch: java.lang.Throwable -> Lcc
            boolean r0 = r0.confirmShutdown()     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L0
            return
        Lcc:
            handleLoopException(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.nio.NioEventLoop.run():void");
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    public void cleanup() throws IOException {
        try {
            this.selector.close();
        } catch (IOException e) {
            logger.warn("Failed to close a selector.", (Throwable) e);
        }
    }

    public void cancel(SelectionKey selectionKey) {
        selectionKey.cancel();
        int i = this.cancelledKeys + 1;
        this.cancelledKeys = i;
        if (i >= 256) {
            this.cancelledKeys = 0;
            this.needsToSelectAgain = true;
        }
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    public Runnable pollTask() {
        Runnable runnablePollTask = super.pollTask();
        if (this.needsToSelectAgain) {
            selectAgain();
        }
        return runnablePollTask;
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    public void wakeup(boolean z) {
        if (z || !this.wakenUp.compareAndSet(false, true)) {
            return;
        }
        this.selector.wakeup();
    }

    public Selector unwrappedSelector() {
        return this.unwrappedSelector;
    }

    public int selectNow() {
        try {
            return this.selector.selectNow();
        } finally {
            if (this.wakenUp.get()) {
                this.selector.wakeup();
            }
        }
    }
}
