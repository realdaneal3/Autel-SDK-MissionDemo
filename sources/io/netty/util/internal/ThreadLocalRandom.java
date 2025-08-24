package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.Thread;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/ThreadLocalRandom.class */
public final class ThreadLocalRandom extends Random {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ThreadLocalRandom.class);
    private static final AtomicLong seedUniquifier = new AtomicLong();
    private static volatile long initialSeedUniquifier;
    private static final Thread seedGeneratorThread;
    private static final BlockingQueue<Long> seedQueue;
    private static final long seedGeneratorStartTime;
    private static volatile long seedGeneratorEndTime;
    private static final long multiplier = 25214903917L;
    private static final long addend = 11;
    private static final long mask = 281474976710655L;
    private static final long serialVersionUID = -5851777807851030925L;
    private long rnd;
    public boolean initialized;
    private long pad0;
    private long pad1;
    private long pad2;
    private long pad3;
    private long pad4;
    private long pad5;
    private long pad6;
    private long pad7;

    public static void setInitialSeedUniquifier(long j) {
        initialSeedUniquifier = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        r0 = r0.longValue();
        r7 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [long] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Class<io.netty.util.internal.ThreadLocalRandom>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long getInitialSeedUniquifier() {
        /*
            long r0 = io.netty.util.internal.ThreadLocalRandom.initialSeedUniquifier
            r1 = r0; r0 = r0; 
            r6 = r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto Lc
            r0 = r6
            return r0
        Lc:
            java.lang.Class<io.netty.util.internal.ThreadLocalRandom> r0 = io.netty.util.internal.ThreadLocalRandom.class
            r1 = r0
            r6 = r1
            monitor-enter(r0)
            long r0 = io.netty.util.internal.ThreadLocalRandom.initialSeedUniquifier     // Catch: java.lang.Throwable -> Lce
            r1 = r0; r1 = r0;      // Catch: java.lang.Throwable -> Lce
            r7 = r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L1f
            r0 = r7
            r1 = r6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lce
            return r0
        L1f:
            long r0 = io.netty.util.internal.ThreadLocalRandom.seedGeneratorStartTime     // Catch: java.lang.Throwable -> Lce
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lce
            r2 = 3
            long r1 = r1.toNanos(r2)     // Catch: java.lang.Throwable -> Lce
            long r0 = r0 + r1
            r9 = r0
            r0 = 0
            r11 = r0
        L30:
            r0 = r9
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> Lce
            long r0 = r0 - r1
            r1 = r0; r1 = r0; 
            r12 = r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = r0
            r14 = r1
            if (r0 > 0) goto L50
            java.util.concurrent.BlockingQueue<java.lang.Long> r0 = io.netty.util.internal.ThreadLocalRandom.seedQueue     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
        L48:
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            r12 = r0
            goto L60
        L50:
            java.util.concurrent.BlockingQueue<java.lang.Long> r0 = io.netty.util.internal.ThreadLocalRandom.seedQueue     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            r1 = r12
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            java.lang.Object r0 = r0.poll(r1, r2)     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            goto L48
        L60:
            r0 = r12
            if (r0 == 0) goto L6e
            r0 = r12
            long r0 = r0.longValue()     // Catch: java.lang.InterruptedException -> L8c java.lang.Throwable -> Lce
            r7 = r0
            goto L9a
        L6e:
            r0 = r14
            if (r0 > 0) goto L30
            java.lang.Thread r0 = io.netty.util.internal.ThreadLocalRandom.seedGeneratorThread     // Catch: java.lang.Throwable -> Lce
            r0.interrupt()     // Catch: java.lang.Throwable -> Lce
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.ThreadLocalRandom.logger     // Catch: java.lang.Throwable -> Lce
            java.lang.String r1 = "Failed to generate a seed from SecureRandom within {} seconds. Not enough entropy?"
            r2 = 3
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> Lce
            r0.warn(r1, r2)     // Catch: java.lang.Throwable -> Lce
            goto L9a
        L8c:
            r0 = 1
            r11 = r0
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.ThreadLocalRandom.logger     // Catch: java.lang.Throwable -> Lce
            java.lang.String r1 = "Failed to generate a seed from SecureRandom due to an InterruptedException."
            r0.warn(r1)     // Catch: java.lang.Throwable -> Lce
        L9a:
            r0 = r11
            r1 = r7
            r2 = 3627065505421648153(0x3255ecdc33bae119, double:3.253008663204319E-66)
            long r1 = r1 ^ r2
            long r2 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> Lce
            long r2 = java.lang.Long.reverse(r2)     // Catch: java.lang.Throwable -> Lce
            long r1 = r1 ^ r2
            r2 = r1; r2 = r2; 
            r7 = r2
            io.netty.util.internal.ThreadLocalRandom.initialSeedUniquifier = r1     // Catch: java.lang.Throwable -> Lce
            if (r0 == 0) goto Lbc
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lce
            r0.interrupt()     // Catch: java.lang.Throwable -> Lce
            java.lang.Thread r0 = io.netty.util.internal.ThreadLocalRandom.seedGeneratorThread     // Catch: java.lang.Throwable -> Lce
            r0.interrupt()     // Catch: java.lang.Throwable -> Lce
        Lbc:
            long r0 = io.netty.util.internal.ThreadLocalRandom.seedGeneratorEndTime     // Catch: java.lang.Throwable -> Lce
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lca
            long r0 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> Lce
            io.netty.util.internal.ThreadLocalRandom.seedGeneratorEndTime = r0     // Catch: java.lang.Throwable -> Lce
        Lca:
            r0 = r7
            r1 = r6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lce
            return r0
        Lce:
            r1 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lce
            throw r0     // Catch: java.lang.Throwable -> Lce
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.ThreadLocalRandom.getInitialSeedUniquifier():long");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.atomic.AtomicLong, long] */
    private static long newSeed() {
        ?? r0;
        long j;
        long initialSeedUniquifier2;
        do {
            r0 = seedUniquifier;
            j = r0.get();
            initialSeedUniquifier2 = j != 0 ? j : getInitialSeedUniquifier();
        } while (!r0.compareAndSet(j, initialSeedUniquifier2 * 181783497276652981L));
        if (j == 0) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                if (seedGeneratorEndTime != 0) {
                    internalLogger.debug(String.format("-Dio.netty.initialSeedUniquifier: 0x%016x (took %d ms)", Long.valueOf(initialSeedUniquifier2), Long.valueOf(TimeUnit.NANOSECONDS.toMillis(seedGeneratorEndTime - seedGeneratorStartTime))));
                } else {
                    internalLogger.debug(String.format("-Dio.netty.initialSeedUniquifier: 0x%016x", Long.valueOf(initialSeedUniquifier2)));
                }
            }
        }
        return r0 ^ System.nanoTime();
    }

    private static long mix64(long j) {
        long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
        long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
        return j3 ^ (j3 >>> 33);
    }

    public ThreadLocalRandom() {
        super(newSeed());
        this.initialized = true;
    }

    public static ThreadLocalRandom current() {
        return InternalThreadLocalMap.get().random();
    }

    static {
        initialSeedUniquifier = SystemPropertyUtil.getLong("io.netty.initialSeedUniquifier", 0L);
        if (initialSeedUniquifier != 0) {
            seedGeneratorThread = null;
            seedQueue = null;
            seedGeneratorStartTime = 0L;
        } else {
            if (!SystemPropertyUtil.getBoolean("java.util.secureRandomSeed", false)) {
                initialSeedUniquifier = mix64(System.currentTimeMillis()) ^ mix64(System.nanoTime());
                seedGeneratorThread = null;
                seedQueue = null;
                seedGeneratorStartTime = 0L;
                return;
            }
            seedQueue = new LinkedBlockingQueue();
            seedGeneratorStartTime = System.nanoTime();
            Thread thread = new Thread("initialSeedUniquifierGenerator") { // from class: io.netty.util.internal.ThreadLocalRandom.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    byte[] bArrGenerateSeed = new SecureRandom().generateSeed(8);
                    long unused = ThreadLocalRandom.seedGeneratorEndTime = System.nanoTime();
                    ThreadLocalRandom.seedQueue.add(Long.valueOf(((bArrGenerateSeed[0] & 255) << 56) | ((bArrGenerateSeed[1] & 255) << 48) | ((bArrGenerateSeed[2] & 255) << 40) | ((bArrGenerateSeed[3] & 255) << 32) | ((bArrGenerateSeed[4] & 255) << 24) | ((bArrGenerateSeed[5] & 255) << 16) | ((bArrGenerateSeed[6] & 255) << 8) | (bArrGenerateSeed[7] & 255)));
                }
            };
            seedGeneratorThread = thread;
            thread.setDaemon(true);
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.netty.util.internal.ThreadLocalRandom.2
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread2, Throwable th) {
                    ThreadLocalRandom.logger.debug("An exception has been raised by {}", thread2.getName(), th);
                }
            });
            thread.start();
        }
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        if (this.initialized) {
            throw new UnsupportedOperationException();
        }
        this.rnd = (j ^ multiplier) & mask;
    }

    @Override // java.util.Random
    public int next(int i) {
        long j = ((this.rnd * multiplier) + addend) & mask;
        this.rnd = j;
        return (int) (j >>> (48 - i));
    }

    public int nextInt(int i, int i2) {
        if (i < i2) {
            return nextInt(i2 - i) + i;
        }
        throw new IllegalArgumentException();
    }

    public long nextLong(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        long j2 = 0;
        while (j >= 2147483647L) {
            int next = next(2);
            long j3 = j >>> 1;
            if ((next & 2) != 0) {
                j3 = j - j3;
            }
            if ((next & 1) == 0) {
                j2 = (j - j3) + j2;
            }
            j = j3;
        }
        return j2 + nextInt((int) j);
    }

    public long nextLong(long j, long j2) {
        if (j < j2) {
            return nextLong(j2 - j) + j;
        }
        throw new IllegalArgumentException();
    }

    public double nextDouble(double d) {
        if (d > 0.0d) {
            return nextDouble() * d;
        }
        throw new IllegalArgumentException("n must be positive");
    }

    public double nextDouble(double d, double d2) {
        if (d >= d2) {
            throw new IllegalArgumentException();
        }
        return ((d2 - d) * nextDouble()) + d;
    }
}
