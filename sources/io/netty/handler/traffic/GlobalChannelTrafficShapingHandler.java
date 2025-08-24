package io.netty.handler.traffic;

import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import io.netty.util.Attribute;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@ChannelHandler.Sharable
/* loaded from: expose-release.aar:classes.jar:io/netty/handler/traffic/GlobalChannelTrafficShapingHandler.class */
public class GlobalChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) GlobalChannelTrafficShapingHandler.class);
    private static final float DEFAULT_DEVIATION = 0.1f;
    private static final float MAX_DEVIATION = 0.4f;
    private static final float DEFAULT_SLOWDOWN = 0.4f;
    private static final float DEFAULT_ACCELERATION = -0.1f;
    public final ConcurrentMap<Integer, PerChannel> channelQueues;
    private final AtomicLong queuesSize;
    private final AtomicLong cumulativeWrittenBytes;
    private final AtomicLong cumulativeReadBytes;
    public volatile long maxGlobalWriteSize;
    private volatile long writeChannelLimit;
    private volatile long readChannelLimit;
    private volatile float maxDeviation;
    private volatile float accelerationFactor;
    private volatile float slowDownFactor;
    private volatile boolean readDeviationActive;
    private volatile boolean writeDeviationActive;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/traffic/GlobalChannelTrafficShapingHandler$PerChannel.class */
    public static final class PerChannel {
        public ArrayDeque<ToSend> messagesQueue;
        public TrafficCounter channelTrafficCounter;
        public long queueSize;
        public long lastWriteTimestamp;
        public long lastReadTimestamp;
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/traffic/GlobalChannelTrafficShapingHandler$ToSend.class */
    public static final class ToSend {
        public final long relativeTimeAction;
        public final Object toSend;
        public final ChannelPromise promise;
        public final long size;

        private ToSend(long j, Object obj, long j2, ChannelPromise channelPromise) {
            this.relativeTimeAction = j;
            this.toSend = obj;
            this.size = j2;
            this.promise = channelPromise;
        }
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j, long j2, long j3, long j4, long j5, long j6) {
        super(j, j2, j5, j6);
        this.channelQueues = PlatformDependent.newConcurrentHashMap();
        this.queuesSize = new AtomicLong();
        this.cumulativeWrittenBytes = new AtomicLong();
        this.cumulativeReadBytes = new AtomicLong();
        this.maxGlobalWriteSize = 419430400L;
        createGlobalTrafficCounter(scheduledExecutorService);
        this.writeChannelLimit = j3;
        this.readChannelLimit = j4;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CheckCode
        jadx.core.utils.exceptions.JadxRuntimeException: Incorrect negative register number in instruction: 0x0044: INVOKE 
          (r-1 I:io.netty.handler.traffic.GlobalChannelTrafficShapingHandler)
          (r0 I:java.util.concurrent.ScheduledExecutorService)
         VIRTUAL call: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.createGlobalTrafficCounter(java.util.concurrent.ScheduledExecutorService):void
        	at jadx.core.dex.visitors.CheckCode.checkInstructions(CheckCode.java:76)
        	at jadx.core.dex.visitors.CheckCode.visit(CheckCode.java:33)
        */
    public GlobalChannelTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService r22, long r23, long r25, long r27, long r29, long r31) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r21
            r3 = r29
            r4 = r21
            r5 = r27
            r6 = r21
            r7 = r6
            r8 = r7; r0 = r0; 
            r9 = r7; r10 = r8; 
            r11 = r23
            r12 = r25
            r13 = r31
            r10.<init>(r11, r12, r13)
            java.util.concurrent.ConcurrentMap r10 = io.netty.util.internal.PlatformDependent.newConcurrentHashMap()
            r9.channelQueues = r10
            java.util.concurrent.atomic.AtomicLong r9 = new java.util.concurrent.atomic.AtomicLong
            r10 = r9
            r10.<init>()
            r8.queuesSize = r9
            java.util.concurrent.atomic.AtomicLong r8 = new java.util.concurrent.atomic.AtomicLong
            r9 = r8
            r9.<init>()
            r7.cumulativeWrittenBytes = r8
            java.util.concurrent.atomic.AtomicLong r7 = new java.util.concurrent.atomic.AtomicLong
            r8 = r7
            r8.<init>()
            r6.cumulativeReadBytes = r7
            r6 = 419430400(0x19000000, double:2.072261515E-315)
            r5.maxGlobalWriteSize = r6
            r3.writeChannelLimit = r4
            r1.readChannelLimit = r2
            r-1.createGlobalTrafficCounter(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.<init>(java.util.concurrent.ScheduledExecutorService, long, long, long, long, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CheckCode
        jadx.core.utils.exceptions.JadxRuntimeException: Incorrect negative register number in instruction: 0x0042: INVOKE 
          (r-1 I:io.netty.handler.traffic.GlobalChannelTrafficShapingHandler)
          (r0 I:java.util.concurrent.ScheduledExecutorService)
         VIRTUAL call: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.createGlobalTrafficCounter(java.util.concurrent.ScheduledExecutorService):void
        	at jadx.core.dex.visitors.CheckCode.checkInstructions(CheckCode.java:76)
        	at jadx.core.dex.visitors.CheckCode.visit(CheckCode.java:33)
        */
    public GlobalChannelTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService r20, long r21, long r23, long r25, long r27) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r19
            r3 = r27
            r4 = r19
            r5 = r25
            r6 = r19
            r7 = r6
            r8 = r7; r0 = r0; 
            r9 = r7; r10 = r8; 
            r11 = r21
            r12 = r23
            r10.<init>(r11, r12)
            java.util.concurrent.ConcurrentMap r10 = io.netty.util.internal.PlatformDependent.newConcurrentHashMap()
            r9.channelQueues = r10
            java.util.concurrent.atomic.AtomicLong r9 = new java.util.concurrent.atomic.AtomicLong
            r10 = r9
            r10.<init>()
            r8.queuesSize = r9
            java.util.concurrent.atomic.AtomicLong r8 = new java.util.concurrent.atomic.AtomicLong
            r9 = r8
            r9.<init>()
            r7.cumulativeWrittenBytes = r8
            java.util.concurrent.atomic.AtomicLong r7 = new java.util.concurrent.atomic.AtomicLong
            r8 = r7
            r8.<init>()
            r6.cumulativeReadBytes = r7
            r6 = 419430400(0x19000000, double:2.072261515E-315)
            r5.maxGlobalWriteSize = r6
            r3.writeChannelLimit = r4
            r1.readChannelLimit = r2
            r-1.createGlobalTrafficCounter(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.<init>(java.util.concurrent.ScheduledExecutorService, long, long, long, long):void");
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j) {
        super(j);
        this.channelQueues = PlatformDependent.newConcurrentHashMap();
        this.queuesSize = new AtomicLong();
        this.cumulativeWrittenBytes = new AtomicLong();
        this.cumulativeReadBytes = new AtomicLong();
        this.maxGlobalWriteSize = 419430400L;
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService) {
        this.channelQueues = PlatformDependent.newConcurrentHashMap();
        this.queuesSize = new AtomicLong();
        this.cumulativeWrittenBytes = new AtomicLong();
        this.cumulativeReadBytes = new AtomicLong();
        this.maxGlobalWriteSize = 419430400L;
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    private void computeDeviationCumulativeBytes() {
        long j = 0;
        long j2 = 0;
        long j3 = Long.MAX_VALUE;
        long j4 = Long.MAX_VALUE;
        for (PerChannel perChannel : this.channelQueues.values()) {
            long j5 = j;
            long jCumulativeWrittenBytes = perChannel.channelTrafficCounter.cumulativeWrittenBytes();
            if (j5 < jCumulativeWrittenBytes) {
                j = jCumulativeWrittenBytes;
            }
            if (j3 > jCumulativeWrittenBytes) {
                j3 = jCumulativeWrittenBytes;
            }
            long j6 = j2;
            long jCumulativeReadBytes = perChannel.channelTrafficCounter.cumulativeReadBytes();
            if (j6 < j6) {
                j2 = jCumulativeReadBytes;
            }
            if (j4 > jCumulativeReadBytes) {
                j4 = jCumulativeReadBytes;
            }
        }
        boolean z = this.channelQueues.size() > 1;
        boolean z2 = z;
        this.readDeviationActive = z && j4 < j2 / 2;
        this.writeDeviationActive = z2 && j3 < j / 2;
        this.cumulativeWrittenBytes.set(j);
        this.cumulativeReadBytes.set(j2);
    }

    private long computeBalancedWait(float f, float f2, long j) {
        float f3;
        if (f2 == 0.0f) {
            return j;
        }
        float f4 = f / f2;
        if (f4 <= this.maxDeviation) {
            f3 = this.accelerationFactor;
        } else {
            if (f4 < 1.0f - this.maxDeviation) {
                return j;
            }
            f3 = this.slowDownFactor;
            if (j < 10) {
                j = 10;
            }
        }
        return (long) (j * f3);
    }

    private PerChannel getOrSetPerChannel(ChannelHandlerContext channelHandlerContext) {
        Integer numValueOf = Integer.valueOf(channelHandlerContext.channel().hashCode());
        PerChannel perChannel = this.channelQueues.get(numValueOf);
        PerChannel perChannel2 = perChannel;
        if (perChannel == null) {
            perChannel2 = perChannel;
            PerChannel perChannel3 = new PerChannel();
            perChannel3.messagesQueue = new ArrayDeque<>();
            perChannel3.channelTrafficCounter = new TrafficCounter(this, null, p0.a("ChannelTC").append(channelHandlerContext.channel().hashCode()).toString(), this.checkInterval);
            perChannel3.queueSize = 0L;
            long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
            perChannel3.lastReadTimestamp = jMilliSecondFromNano;
            perChannel3.lastWriteTimestamp = jMilliSecondFromNano;
            this.channelQueues.put(numValueOf, perChannel2);
        }
        return perChannel2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void sendAllValid(ChannelHandlerContext channelHandlerContext, PerChannel perChannel, long j) {
        synchronized (perChannel) {
            ToSend toSendPollFirst = perChannel.messagesQueue.pollFirst();
            while (true) {
                ToSend toSend = toSendPollFirst;
                if (toSend != null) {
                    if (toSend.relativeTimeAction > j) {
                        perChannel.messagesQueue.addFirst(toSend);
                        break;
                    }
                    long j2 = toSend.size;
                    this.trafficCounter.bytesRealWriteFlowControl(j2);
                    perChannel.channelTrafficCounter.bytesRealWriteFlowControl(j2);
                    perChannel.queueSize -= j2;
                    this.queuesSize.addAndGet(-j2);
                    channelHandlerContext.write(toSend.toSend, toSend.promise);
                    perChannel.lastWriteTimestamp = j;
                    toSendPollFirst = perChannel.messagesQueue.pollFirst();
                } else {
                    break;
                }
            }
            if (perChannel.messagesQueue.isEmpty()) {
                releaseWriteSuspended(channelHandlerContext);
            }
        }
        channelHandlerContext.flush();
    }

    public void createGlobalTrafficCounter(ScheduledExecutorService scheduledExecutorService) {
        setMaxDeviation(DEFAULT_DEVIATION, 0.4f, DEFAULT_ACCELERATION);
        if (scheduledExecutorService == null) {
            throw new IllegalArgumentException("Executor must not be null");
        }
        GlobalChannelTrafficCounter globalChannelTrafficCounter = new GlobalChannelTrafficCounter(this, scheduledExecutorService, "GlobalChannelTC", this.checkInterval);
        setTrafficCounter(globalChannelTrafficCounter);
        globalChannelTrafficCounter.start();
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public int userDefinedWritabilityIndex() {
        return 3;
    }

    public float maxDeviation() {
        return this.maxDeviation;
    }

    public float accelerationFactor() {
        return this.accelerationFactor;
    }

    public float slowDownFactor() {
        return this.slowDownFactor;
    }

    public void setMaxDeviation(float f, float f2, float f3) {
        if (f > 0.4f) {
            throw new IllegalArgumentException("maxDeviation must be <= 0.4");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("slowDownFactor must be >= 0");
        }
        if (f3 > 0.0f) {
            throw new IllegalArgumentException("accelerationFactor must be <= 0");
        }
        this.maxDeviation = f;
        this.accelerationFactor = f3 + 1.0f;
        this.slowDownFactor = f2 + 1.0f;
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public void doAccounting(TrafficCounter trafficCounter) {
        computeDeviationCumulativeBytes();
        super.doAccounting(trafficCounter);
    }

    public long getMaxGlobalWriteSize() {
        return this.maxGlobalWriteSize;
    }

    public void setMaxGlobalWriteSize(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxGlobalWriteSize must be positive");
        }
        this.maxGlobalWriteSize = j;
    }

    public long queuesSize() {
        return this.queuesSize.get();
    }

    public void configureChannel(long j, long j2) {
        this.writeChannelLimit = j;
        this.readChannelLimit = j2;
        long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
        Iterator<PerChannel> it = this.channelQueues.values().iterator();
        while (it.hasNext()) {
            it.next().channelTrafficCounter.resetAccounting(jMilliSecondFromNano);
        }
    }

    public long getWriteChannelLimit() {
        return this.writeChannelLimit;
    }

    public void setWriteChannelLimit(long j) {
        this.writeChannelLimit = j;
        long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
        Iterator<PerChannel> it = this.channelQueues.values().iterator();
        while (it.hasNext()) {
            it.next().channelTrafficCounter.resetAccounting(jMilliSecondFromNano);
        }
    }

    public long getReadChannelLimit() {
        return this.readChannelLimit;
    }

    public void setReadChannelLimit(long j) {
        this.readChannelLimit = j;
        long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
        Iterator<PerChannel> it = this.channelQueues.values().iterator();
        while (it.hasNext()) {
            it.next().channelTrafficCounter.resetAccounting(jMilliSecondFromNano);
        }
    }

    public final void release() {
        this.trafficCounter.stop();
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
        getOrSetPerChannel(channelHandlerContext);
        this.trafficCounter.resetCumulativeTime();
        super.handlerAdded(channelHandlerContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.netty.channel.Channel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) {
        this.trafficCounter.resetCumulativeTime();
        Channel channel = channelHandlerContext.channel();
        PerChannel perChannelRemove = this.channelQueues.remove(Integer.valueOf(channel.hashCode()));
        if (perChannelRemove != null) {
            ?? r0 = channel;
            synchronized (perChannelRemove) {
                if (r0.isActive()) {
                    Iterator<ToSend> it = perChannelRemove.messagesQueue.iterator();
                    while (it.hasNext()) {
                        ToSend next = it.next();
                        long jCalculateSize = calculateSize(next.toSend);
                        this.trafficCounter.bytesRealWriteFlowControl(jCalculateSize);
                        perChannelRemove.channelTrafficCounter.bytesRealWriteFlowControl(jCalculateSize);
                        perChannelRemove.queueSize -= jCalculateSize;
                        this.queuesSize.addAndGet(-jCalculateSize);
                        channelHandlerContext.write(next.toSend, next.promise);
                    }
                } else {
                    this.queuesSize.addAndGet(-perChannelRemove.queueSize);
                    Iterator<ToSend> it2 = perChannelRemove.messagesQueue.iterator();
                    while (it2.hasNext()) {
                        Object obj = it2.next().toSend;
                        if (obj instanceof ByteBuf) {
                            ((ByteBuf) obj).release();
                        }
                    }
                }
                r0 = perChannelRemove;
                r0.messagesQueue.clear();
            }
        }
        releaseWriteSuspended(channelHandlerContext);
        releaseReadSuspended(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        long jCalculateSize = calculateSize(obj);
        long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
        if (jCalculateSize > 0) {
            long timeToWait = this.trafficCounter.readTimeToWait(jCalculateSize, getReadLimit(), this.maxTime, jMilliSecondFromNano);
            PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
            long timeToWait2 = 0;
            if (perChannel != null) {
                TrafficCounter trafficCounter = perChannel.channelTrafficCounter;
                long j = this.readChannelLimit;
                timeToWait2 = trafficCounter.readTimeToWait(jCalculateSize, j, this.maxTime, jMilliSecondFromNano);
                if (this.readDeviationActive) {
                    long jCumulativeReadBytes = perChannel.channelTrafficCounter.cumulativeReadBytes();
                    long j2 = this.cumulativeReadBytes.get();
                    if (j <= 0) {
                        jCumulativeReadBytes = 0;
                    }
                    if (j2 < jCumulativeReadBytes) {
                        j2 = jCumulativeReadBytes;
                    }
                    timeToWait2 = computeBalancedWait(jCumulativeReadBytes, j2, timeToWait2);
                }
            }
            if (timeToWait2 >= timeToWait) {
                timeToWait = timeToWait2;
            }
            long jCheckWaitReadTime = checkWaitReadTime(channelHandlerContext, timeToWait, jMilliSecondFromNano);
            if (jCheckWaitReadTime >= 10) {
                Channel channel = channelHandlerContext.channel();
                ChannelConfig channelConfigConfig = channel.config();
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Read Suspend: " + jCheckWaitReadTime + ':' + channelConfigConfig.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext));
                }
                if (channelConfigConfig.isAutoRead() && AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext)) {
                    channelConfigConfig.setAutoRead(false);
                    channel.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(Boolean.TRUE);
                    Attribute attributeAttr = channel.attr(AbstractTrafficShapingHandler.REOPEN_TASK);
                    Runnable runnable = (Runnable) attributeAttr.get();
                    Runnable runnable2 = runnable;
                    if (runnable == null) {
                        runnable2 = reopenReadTimerTask;
                        AbstractTrafficShapingHandler.ReopenReadTimerTask reopenReadTimerTask = new AbstractTrafficShapingHandler.ReopenReadTimerTask(channelHandlerContext);
                        attributeAttr.set(runnable2);
                    }
                    channelHandlerContext.executor().schedule(runnable2, jCheckWaitReadTime, TimeUnit.MILLISECONDS);
                    if (internalLogger.isDebugEnabled()) {
                        internalLogger.debug(p0.a("Suspend final status => ").append(channelConfigConfig.isAutoRead()).append(':').append(AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext)).append(" will reopened at: ").append(jCheckWaitReadTime).toString());
                    }
                }
            }
        }
        informReadOperation(channelHandlerContext, jMilliSecondFromNano);
        channelHandlerContext.fireChannelRead(obj);
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public long checkWaitReadTime(ChannelHandlerContext channelHandlerContext, long j, long j2) {
        PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
        if (perChannel != null && j > this.maxTime && (j2 + j) - perChannel.lastReadTimestamp > this.maxTime) {
            j = this.maxTime;
        }
        return j;
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public void informReadOperation(ChannelHandlerContext channelHandlerContext, long j) {
        PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
        if (perChannel != null) {
            perChannel.lastReadTimestamp = j;
        }
    }

    public long maximumCumulativeWrittenBytes() {
        return this.cumulativeWrittenBytes.get();
    }

    public long maximumCumulativeReadBytes() {
        return this.cumulativeReadBytes.get();
    }

    public Collection<TrafficCounter> channelTrafficCounters() {
        return new AbstractCollection<TrafficCounter>() { // from class: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator<TrafficCounter> iterator() {
                return new Iterator<TrafficCounter>() { // from class: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.1.1
                    public final Iterator<PerChannel> iter;

                    {
                        this.iter = GlobalChannelTrafficShapingHandler.this.channelQueues.values().iterator();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.iter.hasNext();
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.Iterator
                    public TrafficCounter next() {
                        return this.iter.next().channelTrafficCounter;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return GlobalChannelTrafficShapingHandler.this.channelQueues.size();
            }
        };
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler, io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        long jCalculateSize = calculateSize(obj);
        long jMilliSecondFromNano = TrafficCounter.milliSecondFromNano();
        if (jCalculateSize > 0) {
            long jWriteTimeToWait = this.trafficCounter.writeTimeToWait(jCalculateSize, getWriteLimit(), this.maxTime, jMilliSecondFromNano);
            PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
            long jWriteTimeToWait2 = 0;
            if (perChannel != null) {
                TrafficCounter trafficCounter = perChannel.channelTrafficCounter;
                long j = this.writeChannelLimit;
                jWriteTimeToWait2 = trafficCounter.writeTimeToWait(jCalculateSize, j, this.maxTime, jMilliSecondFromNano);
                if (this.writeDeviationActive) {
                    long jCumulativeWrittenBytes = perChannel.channelTrafficCounter.cumulativeWrittenBytes();
                    long j2 = this.cumulativeWrittenBytes.get();
                    if (j <= 0) {
                        jCumulativeWrittenBytes = 0;
                    }
                    if (j2 < jCumulativeWrittenBytes) {
                        j2 = jCumulativeWrittenBytes;
                    }
                    jWriteTimeToWait2 = computeBalancedWait(jCumulativeWrittenBytes, j2, jWriteTimeToWait2);
                }
            }
            if (jWriteTimeToWait2 >= jWriteTimeToWait) {
                jWriteTimeToWait = jWriteTimeToWait2;
            }
            if (jWriteTimeToWait >= 10) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Write suspend: " + jWriteTimeToWait + ':' + channelHandlerContext.channel().config().isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext));
                }
                submitWrite(channelHandlerContext, obj, jCalculateSize, jWriteTimeToWait, jMilliSecondFromNano, channelPromise);
                return;
            }
        }
        submitWrite(channelHandlerContext, obj, jCalculateSize, 0L, jMilliSecondFromNano, channelPromise);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [int, java.lang.Throwable] */
    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public void submitWrite(final ChannelHandlerContext channelHandlerContext, Object obj, long j, long j2, long j3, ChannelPromise channelPromise) {
        ToSend toSend;
        boolean z;
        PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
        PerChannel orSetPerChannel = perChannel;
        if (perChannel == null) {
            orSetPerChannel = getOrSetPerChannel(channelHandlerContext);
        }
        boolean z2 = false;
        synchronized (orSetPerChannel) {
            if (j2 == 0) {
                if (orSetPerChannel.messagesQueue.isEmpty()) {
                    PerChannel perChannel2 = orSetPerChannel;
                    this.trafficCounter.bytesRealWriteFlowControl(j);
                    orSetPerChannel.channelTrafficCounter.bytesRealWriteFlowControl(j);
                    channelHandlerContext.write(obj, channelPromise);
                    perChannel2.lastWriteTimestamp = j3;
                    return;
                }
            }
            if (j2 > this.maxTime) {
                if ((j3 + j2) - orSetPerChannel.lastWriteTimestamp > this.maxTime) {
                    j2 = this.maxTime;
                }
            }
            long j4 = j2;
            PerChannel perChannel3 = orSetPerChannel;
            PerChannel perChannel4 = orSetPerChannel;
            toSend = new ToSend(j2 + j3, obj, j, channelPromise);
            perChannel4.messagesQueue.addLast(toSend);
            perChannel4.queueSize += j;
            this.queuesSize.addAndGet(j);
            checkWriteSuspend(channelHandlerContext, j4, perChannel3.queueSize);
            if (this.queuesSize.get() > this.maxGlobalWriteSize) {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            setUserDefinedWritability(channelHandlerContext, false);
        }
        final long j5 = toSend.relativeTimeAction;
        final PerChannel perChannel5 = orSetPerChannel;
        channelHandlerContext.executor().schedule(new Runnable() { // from class: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.2
            @Override // java.lang.Runnable
            public void run() {
                GlobalChannelTrafficShapingHandler.this.sendAllValid(channelHandlerContext, perChannel5, j5);
            }
        }, j2, TimeUnit.MILLISECONDS);
    }

    @Override // io.netty.handler.traffic.AbstractTrafficShapingHandler
    public String toString() {
        return new StringBuilder(340).append(super.toString()).append(" Write Channel Limit: ").append(this.writeChannelLimit).append(" Read Channel Limit: ").append(this.readChannelLimit).toString();
    }
}
