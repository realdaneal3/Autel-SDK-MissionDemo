package io.netty.util.internal;

import com.autel.base.proguard.m0;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.SpscLinkedAtomicQueue;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.AbstractQueue;
import java.util.Deque;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/PlatformDependent.class */
public final class PlatformDependent {
    private static final InternalLogger logger;
    private static final Pattern MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN;
    private static final boolean IS_WINDOWS;
    private static final boolean IS_OSX;
    private static final boolean MAYBE_SUPER_USER;
    private static final boolean CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final boolean DIRECT_BUFFER_PREFERRED;
    private static final long MAX_DIRECT_MEMORY;
    private static final int MPSC_CHUNK_SIZE = 1024;
    private static final int MIN_MAX_MPSC_CAPACITY = 2048;
    private static final int MAX_ALLOWED_MPSC_CAPACITY = 1073741824;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final File TMPDIR;
    private static final int BIT_MODE;
    private static final String NORMALIZED_ARCH;
    private static final String NORMALIZED_OS;
    private static final int ADDRESS_SIZE;
    private static final boolean USE_DIRECT_BUFFER_NO_CLEANER;
    private static final AtomicLong DIRECT_MEMORY_COUNTER;
    private static final long DIRECT_MEMORY_LIMIT;
    private static final ThreadLocalRandomProvider RANDOM_PROVIDER;
    private static final Cleaner CLEANER;
    private static final int UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
    public static final boolean BIG_ENDIAN_NATIVE_ORDER;
    private static final Cleaner NOOP;
    public static final /* synthetic */ boolean $assertionsDisabled = !PlatformDependent.class.desiredAssertionStatus();

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/PlatformDependent$AtomicLongCounter.class */
    public static final class AtomicLongCounter extends AtomicLong implements LongCounter {
        private static final long serialVersionUID = 4074772784610639305L;

        private AtomicLongCounter() {
        }

        @Override // io.netty.util.internal.LongCounter
        public void add(long j) {
            addAndGet(j);
        }

        @Override // io.netty.util.internal.LongCounter
        public void increment() {
            incrementAndGet();
        }

        @Override // io.netty.util.internal.LongCounter
        public void decrement() {
            decrementAndGet();
        }

        @Override // io.netty.util.internal.LongCounter
        public long value() {
            return get();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/PlatformDependent$Mpsc.class */
    public static final class Mpsc {
        private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

        private Mpsc() {
        }

        public static <T> Queue<T> newMpscQueue(int i) {
            AbstractQueue abstractQueue;
            int iMax = Math.max(Math.min(i, 1073741824), PlatformDependent.MIN_MAX_MPSC_CAPACITY);
            if (USE_MPSC_CHUNKED_ARRAY_QUEUE) {
                abstractQueue = mpscChunkedArrayQueue;
                AbstractQueue mpscChunkedArrayQueue = new MpscChunkedArrayQueue(1024, iMax);
            } else {
                abstractQueue = mpscGrowableAtomicArrayQueue;
                AbstractQueue mpscGrowableAtomicArrayQueue = new MpscGrowableAtomicArrayQueue(1024, iMax);
            }
            return abstractQueue;
        }

        public static <T> Queue<T> newMpscQueue() {
            AbstractQueue abstractQueue;
            if (USE_MPSC_CHUNKED_ARRAY_QUEUE) {
                abstractQueue = mpscUnboundedArrayQueue;
                AbstractQueue mpscUnboundedArrayQueue = new MpscUnboundedArrayQueue(1024);
            } else {
                abstractQueue = mpscUnboundedAtomicArrayQueue;
                AbstractQueue mpscUnboundedAtomicArrayQueue = new MpscUnboundedAtomicArrayQueue(1024);
            }
            return abstractQueue;
        }

        static {
            Object objDoPrivileged = null;
            if (PlatformDependent.hasUnsafe()) {
                objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent.Mpsc.1
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        return UnsafeAccess.UNSAFE;
                    }
                });
            }
            if (objDoPrivileged == null) {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
                USE_MPSC_CHUNKED_ARRAY_QUEUE = false;
            } else {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: available");
                USE_MPSC_CHUNKED_ARRAY_QUEUE = true;
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/PlatformDependent$ThreadLocalRandomProvider.class */
    public interface ThreadLocalRandomProvider {
        Random current();
    }

    public static boolean hasDirectBufferNoCleanerConstructor() {
        return PlatformDependent0.hasDirectBufferNoCleanerConstructor();
    }

    public static byte[] allocateUninitializedArray(int i) {
        int i2 = UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
        return (i2 < 0 || i2 > i) ? new byte[i] : PlatformDependent0.allocateUninitializedArray(i);
    }

    public static boolean isAndroid() {
        return PlatformDependent0.isAndroid();
    }

    public static boolean isWindows() {
        return IS_WINDOWS;
    }

    public static boolean isOsx() {
        return IS_OSX;
    }

    public static boolean maybeSuperUser() {
        return MAYBE_SUPER_USER;
    }

    public static int javaVersion() {
        return PlatformDependent0.javaVersion();
    }

    public static boolean canEnableTcpNoDelayByDefault() {
        return CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    }

    public static boolean hasUnsafe() {
        return UNSAFE_UNAVAILABILITY_CAUSE == null;
    }

    public static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    public static boolean isUnaligned() {
        return PlatformDependent0.isUnaligned();
    }

    public static boolean directBufferPreferred() {
        return DIRECT_BUFFER_PREFERRED;
    }

    public static long maxDirectMemory() {
        return DIRECT_MEMORY_LIMIT;
    }

    public static File tmpdir() {
        return TMPDIR;
    }

    public static int bitMode() {
        return BIT_MODE;
    }

    public static int addressSize() {
        return ADDRESS_SIZE;
    }

    public static long allocateMemory(long j) {
        return PlatformDependent0.allocateMemory(j);
    }

    public static void freeMemory(long j) {
        PlatformDependent0.freeMemory(j);
    }

    public static long reallocateMemory(long j, long j2) {
        return PlatformDependent0.reallocateMemory(j, j2);
    }

    public static void throwException(Throwable th) {
        if (hasUnsafe()) {
            PlatformDependent0.throwException(th);
        } else {
            throwException0(th);
        }
    }

    private static <E extends Throwable> void throwException0(Throwable th) throws Throwable {
        throw th;
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap() {
        return new ConcurrentHashMap();
    }

    public static LongCounter newLongCounter() {
        return javaVersion() >= 8 ? new LongAdderCounter() : new AtomicLongCounter();
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i) {
        return new ConcurrentHashMap(i);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i, float f) {
        return new ConcurrentHashMap(i, f);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i, float f, int i2) {
        return new ConcurrentHashMap(i, f, i2);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(Map<? extends K, ? extends V> map) {
        return new ConcurrentHashMap(map);
    }

    public static void freeDirectBuffer(ByteBuffer byteBuffer) {
        CLEANER.freeDirectBuffer(byteBuffer);
    }

    public static long directBufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent0.directBufferAddress(byteBuffer);
    }

    public static ByteBuffer directBuffer(long j, int i) {
        if (PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
            return PlatformDependent0.newDirectBuffer(j, i);
        }
        throw new UnsupportedOperationException("sun.misc.Unsafe or java.nio.DirectByteBuffer.<init>(long, int) not available");
    }

    public static Object getObject(Object obj, long j) {
        return PlatformDependent0.getObject(obj, j);
    }

    public static int getInt(Object obj, long j) {
        return PlatformDependent0.getInt(obj, j);
    }

    public static byte getByte(long j) {
        return PlatformDependent0.getByte(j);
    }

    public static short getShort(long j) {
        return PlatformDependent0.getShort(j);
    }

    public static int getInt(long j) {
        return PlatformDependent0.getInt(j);
    }

    public static long getLong(long j) {
        return PlatformDependent0.getLong(j);
    }

    public static byte getByte(byte[] bArr, int i) {
        return PlatformDependent0.getByte(bArr, i);
    }

    public static short getShort(byte[] bArr, int i) {
        return PlatformDependent0.getShort(bArr, i);
    }

    public static int getInt(byte[] bArr, int i) {
        return PlatformDependent0.getInt(bArr, i);
    }

    public static long getLong(byte[] bArr, int i) {
        return PlatformDependent0.getLong(bArr, i);
    }

    private static long getLongSafe(byte[] bArr, int i) {
        return BIG_ENDIAN_NATIVE_ORDER ? (bArr[i] << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8) | (bArr[i + 7] & 255) : (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | (bArr[i + 7] << 56);
    }

    private static int getIntSafe(byte[] bArr, int i) {
        return BIG_ENDIAN_NATIVE_ORDER ? (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255) : (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | (bArr[i + 3] << 24);
    }

    private static short getShortSafe(byte[] bArr, int i) {
        return BIG_ENDIAN_NATIVE_ORDER ? (short) ((bArr[i] << 8) | (bArr[i + 1] & 255)) : (short) ((bArr[i] & 255) | (bArr[i + 1] << 8));
    }

    private static int hashCodeAsciiCompute(CharSequence charSequence, int i, int i2) {
        if (BIG_ENDIAN_NATIVE_ORDER) {
            return (hashCodeAsciiSanitizeInt(charSequence, i + 4) * PlatformDependent0.HASH_CODE_C2) + (i2 * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeInt(charSequence, i);
        }
        return (hashCodeAsciiSanitizeInt(charSequence, i) * PlatformDependent0.HASH_CODE_C2) + (i2 * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeInt(charSequence, i + 4);
    }

    private static int hashCodeAsciiSanitizeInt(CharSequence charSequence, int i) {
        return BIG_ENDIAN_NATIVE_ORDER ? (charSequence.charAt(i + 3) & 31) | ((charSequence.charAt(i + 2) & 31) << 8) | ((charSequence.charAt(i + 1) & 31) << 16) | ((charSequence.charAt(i) & 31) << 24) : ((charSequence.charAt(i + 3) & 31) << 24) | ((charSequence.charAt(i + 2) & 31) << 16) | ((charSequence.charAt(i + 1) & 31) << 8) | (charSequence.charAt(i) & 31);
    }

    private static int hashCodeAsciiSanitizeShort(CharSequence charSequence, int i) {
        return BIG_ENDIAN_NATIVE_ORDER ? (charSequence.charAt(i + 1) & 31) | ((charSequence.charAt(i) & 31) << 8) : ((charSequence.charAt(i + 1) & 31) << 8) | (charSequence.charAt(i) & 31);
    }

    private static int hashCodeAsciiSanitizeByte(char c) {
        return c & 31;
    }

    public static void putByte(long j, byte b) {
        PlatformDependent0.putByte(j, b);
    }

    public static void putShort(long j, short s) {
        PlatformDependent0.putShort(j, s);
    }

    public static void putInt(long j, int i) {
        PlatformDependent0.putInt(j, i);
    }

    public static void putLong(long j, long j2) {
        PlatformDependent0.putLong(j, j2);
    }

    public static void putByte(byte[] bArr, int i, byte b) {
        PlatformDependent0.putByte(bArr, i, b);
    }

    public static void putShort(byte[] bArr, int i, short s) {
        PlatformDependent0.putShort(bArr, i, s);
    }

    public static void putInt(byte[] bArr, int i, int i2) {
        PlatformDependent0.putInt(bArr, i, i2);
    }

    public static void putLong(byte[] bArr, int i, long j) {
        PlatformDependent0.putLong(bArr, i, j);
    }

    public static void putObject(Object obj, long j, Object obj2) {
        PlatformDependent0.putObject(obj, j, obj2);
    }

    public static long objectFieldOffset(Field field) {
        return PlatformDependent0.objectFieldOffset(field);
    }

    public static void copyMemory(long j, long j2, long j3) {
        PlatformDependent0.copyMemory(j, j2, j3);
    }

    public static void copyMemory(byte[] bArr, int i, long j, long j2) {
        PlatformDependent0.copyMemory(bArr, BYTE_ARRAY_BASE_OFFSET + i, null, j, j2);
    }

    public static void copyMemory(long j, byte[] bArr, int i, long j2) {
        PlatformDependent0.copyMemory(null, j, bArr, BYTE_ARRAY_BASE_OFFSET + i, j2);
    }

    public static void setMemory(byte[] bArr, int i, long j, byte b) {
        PlatformDependent0.setMemory(bArr, BYTE_ARRAY_BASE_OFFSET + i, j, b);
    }

    public static void setMemory(long j, long j2, byte b) {
        PlatformDependent0.setMemory(j, j2, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.nio.ByteBuffer] */
    public static ByteBuffer allocateDirectNoCleaner(int i) {
        if (!$assertionsDisabled && !USE_DIRECT_BUFFER_NO_CLEANER) {
            throw new AssertionError();
        }
        ?? AllocateDirectNoCleaner = i;
        incrementMemoryCounter(AllocateDirectNoCleaner);
        try {
            AllocateDirectNoCleaner = PlatformDependent0.allocateDirectNoCleaner(AllocateDirectNoCleaner);
            return AllocateDirectNoCleaner;
        } catch (Throwable th) {
            decrementMemoryCounter(th);
            throwException(AllocateDirectNoCleaner);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.nio.ByteBuffer] */
    public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i) {
        if (!$assertionsDisabled && !USE_DIRECT_BUFFER_NO_CLEANER) {
            throw new AssertionError();
        }
        ?? ReallocateDirectNoCleaner = byteBuffer;
        incrementMemoryCounter(i - byteBuffer.capacity());
        try {
            ReallocateDirectNoCleaner = PlatformDependent0.reallocateDirectNoCleaner(ReallocateDirectNoCleaner, i);
            return ReallocateDirectNoCleaner;
        } catch (Throwable th) {
            decrementMemoryCounter(th);
            throwException(ReallocateDirectNoCleaner);
            return null;
        }
    }

    public static void freeDirectNoCleaner(ByteBuffer byteBuffer) {
        if (!$assertionsDisabled && !USE_DIRECT_BUFFER_NO_CLEANER) {
            throw new AssertionError();
        }
        int iCapacity = byteBuffer.capacity();
        PlatformDependent0.freeMemory(PlatformDependent0.directBufferAddress(byteBuffer));
        decrementMemoryCounter(iCapacity);
    }

    private static void incrementMemoryCounter(int i) {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            long j = i;
            long jAddAndGet = atomicLong.addAndGet(j);
            long j2 = DIRECT_MEMORY_LIMIT;
            if (jAddAndGet <= j2) {
                return;
            }
            atomicLong.addAndGet(-i);
            throw new OutOfDirectMemoryError(m0.a("failed to allocate ", i, " byte(s) of direct memory (used: ").append(jAddAndGet - j).append(", max: ").append(j2).append(')').toString());
        }
    }

    private static void decrementMemoryCounter(int i) {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            long jAddAndGet = atomicLong.addAndGet(-i);
            if (!$assertionsDisabled && jAddAndGet < 0) {
                throw new AssertionError();
            }
        }
    }

    public static boolean useDirectBufferNoCleaner() {
        return USE_DIRECT_BUFFER_NO_CLEANER;
    }

    public static boolean equals(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.equals(bArr, i, bArr2, i2, i3) : equalsSafe(bArr, i, bArr2, i2, i3);
    }

    public static boolean isZero(byte[] bArr, int i, int i2) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.isZero(bArr, i, i2) : isZeroSafe(bArr, i, i2);
    }

    public static int equalsConstantTime(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.equalsConstantTime(bArr, i, bArr2, i2, i3) : ConstantTimeUtils.equalsConstantTime(bArr, i, bArr2, i2, i3);
    }

    public static int hashCodeAscii(byte[] bArr, int i, int i2) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.hashCodeAscii(bArr, i, i2) : hashCodeAsciiSafe(bArr, i, i2);
    }

    public static int hashCodeAscii(CharSequence charSequence) {
        int iHashCodeAsciiCompute = -1028477387;
        int length = charSequence.length() & 7;
        switch (charSequence.length()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387);
                break;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 16, hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387));
                break;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 24, hashCodeAsciiCompute(charSequence, charSequence.length() - 16, hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387)));
                break;
            default:
                for (int length2 = charSequence.length() - 8; length2 >= length; length2 -= 8) {
                    iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, length2, iHashCodeAsciiCompute);
                }
                break;
        }
        switch (length) {
            case 1:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeByte(charSequence.charAt(0));
            case 2:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeShort(charSequence, 0);
            case 3:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * PlatformDependent0.HASH_CODE_C2) + hashCodeAsciiSanitizeShort(charSequence, 1);
            case 4:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeInt(charSequence, 0);
            case 5:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * PlatformDependent0.HASH_CODE_C2) + hashCodeAsciiSanitizeInt(charSequence, 1);
            case 6:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeShort(charSequence, 0)) * PlatformDependent0.HASH_CODE_C2) + hashCodeAsciiSanitizeInt(charSequence, 2);
            case 7:
                return (((((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * PlatformDependent0.HASH_CODE_C2) + hashCodeAsciiSanitizeShort(charSequence, 1)) * PlatformDependent0.HASH_CODE_C1) + hashCodeAsciiSanitizeInt(charSequence, 3);
            default:
                return iHashCodeAsciiCompute;
        }
    }

    public static <T> Queue<T> newMpscQueue() {
        return Mpsc.newMpscQueue();
    }

    public static <T> Queue<T> newMpscQueue(int i) {
        return Mpsc.newMpscQueue(i);
    }

    public static <T> Queue<T> newSpscQueue() {
        AbstractQueue abstractQueue;
        if (hasUnsafe()) {
            abstractQueue = spscLinkedQueue;
            AbstractQueue spscLinkedQueue = new SpscLinkedQueue();
        } else {
            abstractQueue = spscLinkedAtomicQueue;
            AbstractQueue spscLinkedAtomicQueue = new SpscLinkedAtomicQueue();
        }
        return abstractQueue;
    }

    public static <T> Queue<T> newFixedMpscQueue(int i) {
        AbstractQueue abstractQueue;
        if (hasUnsafe()) {
            abstractQueue = mpscArrayQueue;
            AbstractQueue mpscArrayQueue = new MpscArrayQueue(i);
        } else {
            abstractQueue = mpscAtomicArrayQueue;
            AbstractQueue mpscAtomicArrayQueue = new MpscAtomicArrayQueue(i);
        }
        return abstractQueue;
    }

    public static ClassLoader getClassLoader(Class<?> cls) {
        return PlatformDependent0.getClassLoader(cls);
    }

    public static ClassLoader getContextClassLoader() {
        return PlatformDependent0.getContextClassLoader();
    }

    public static ClassLoader getSystemClassLoader() {
        return PlatformDependent0.getSystemClassLoader();
    }

    public static <C> Deque<C> newConcurrentDeque() {
        return javaVersion() < 7 ? new LinkedBlockingDeque() : new ConcurrentLinkedDeque();
    }

    public static Random threadLocalRandom() {
        return RANDOM_PROVIDER.current();
    }

    private static boolean isWindows0() {
        boolean zContains = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).contains("win");
        if (zContains) {
            logger.debug("Platform: Windows");
        }
        return zContains;
    }

    private static boolean isOsx0() {
        String strReplaceAll = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
        boolean z = strReplaceAll.startsWith("macosx") || strReplaceAll.startsWith("osx");
        if (z) {
            logger.debug("Platform: MacOS");
        }
        return z;
    }

    private static boolean maybeSuperUser0() {
        String str = SystemPropertyUtil.get("user.name");
        return isWindows() ? "Administrator".equals(str) : "root".equals(str) || "toor".equals(str);
    }

    private static Throwable unsafeUnavailabilityCause0() {
        if (isAndroid()) {
            logger.debug("sun.misc.Unsafe: unavailable (Android)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (Android)");
        }
        Throwable unsafeUnavailabilityCause = PlatformDependent0.getUnsafeUnavailabilityCause();
        if (unsafeUnavailabilityCause != null) {
            return unsafeUnavailabilityCause;
        }
        try {
            boolean zHasUnsafe = PlatformDependent0.hasUnsafe();
            logger.debug("sun.misc.Unsafe: {}", zHasUnsafe ? "available" : "unavailable");
            return zHasUnsafe ? null : PlatformDependent0.getUnsafeUnavailabilityCause();
        } catch (Throwable th) {
            logger.trace("Could not determine if Unsafe is available", th);
            return new UnsupportedOperationException("Could not determine if Unsafe is available", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        r5 = java.lang.Long.parseLong(r0.group(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c7, code lost:
    
        r0 = r0.group(2).charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d3, code lost:
    
        if (r0 == 'G') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d9, code lost:
    
        if (r0 == 'K') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        if (r0 == 'M') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e5, code lost:
    
        if (r0 == 'g') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00eb, code lost:
    
        if (r0 == 'k') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
    
        if (r0 == 'm') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
    
        r5 = r5 * 1048576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0100, code lost:
    
        r5 = r5 * 1024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0109, code lost:
    
        r5 = r5 * 1073741824;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long maxDirectMemory0() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.maxDirectMemory0():long");
    }

    private static File tmpdir0() {
        File file;
        File directory;
        try {
            directory = toDirectory(SystemPropertyUtil.get("io.netty.tmpdir"));
        } catch (Throwable unused) {
        }
        if (directory != null) {
            logger.debug("-Dio.netty.tmpdir: {}", directory);
            return directory;
        }
        File directory2 = toDirectory(SystemPropertyUtil.get("java.io.tmpdir"));
        if (directory2 != null) {
            logger.debug("-Dio.netty.tmpdir: {} (java.io.tmpdir)", directory2);
            return directory2;
        }
        if (isWindows()) {
            File directory3 = toDirectory(System.getenv("TEMP"));
            if (directory3 != null) {
                logger.debug("-Dio.netty.tmpdir: {} (%TEMP%)", directory3);
                return directory3;
            }
            String str = System.getenv("USERPROFILE");
            if (str != null) {
                File directory4 = toDirectory(str + "\\AppData\\Local\\Temp");
                if (directory4 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\AppData\\Local\\Temp)", directory4);
                    return directory4;
                }
                File directory5 = toDirectory(str + "\\Local Settings\\Temp");
                if (directory5 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\Local Settings\\Temp)", directory5);
                    return directory5;
                }
            }
        } else {
            File directory6 = toDirectory(System.getenv("TMPDIR"));
            if (directory6 != null) {
                logger.debug("-Dio.netty.tmpdir: {} ($TMPDIR)", directory6);
                return directory6;
            }
        }
        if (isWindows()) {
            file = file;
            File file2 = new File("C:\\Windows\\Temp");
        } else {
            file = file;
            File file3 = new File("/tmp");
        }
        File file4 = file;
        logger.warn("Failed to get the temporary directory; falling back to: {}", file);
        return file4;
    }

    private static File toDirectory(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        file.mkdirs();
        if (!file.isDirectory()) {
            return null;
        }
        try {
            return file.getAbsoluteFile();
        } catch (Exception unused) {
            return file;
        }
    }

    private static int bitMode0() {
        int i = SystemPropertyUtil.getInt("io.netty.bitMode", 0);
        if (i > 0) {
            logger.debug("-Dio.netty.bitMode: {}", Integer.valueOf(i));
            return i;
        }
        int i2 = SystemPropertyUtil.getInt("sun.arch.data.model", 0);
        if (i2 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (sun.arch.data.model)", Integer.valueOf(i2));
            return i2;
        }
        int i3 = SystemPropertyUtil.getInt("com.ibm.vm.bitmode", 0);
        int i4 = i3;
        if (i3 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (com.ibm.vm.bitmode)", Integer.valueOf(i4));
            return i4;
        }
        String str = SystemPropertyUtil.get("os.arch", "");
        Locale locale = Locale.US;
        String strTrim = str.toLowerCase(locale).trim();
        if ("amd64".equals(strTrim) || "x86_64".equals(strTrim)) {
            i4 = 64;
        } else if ("i386".equals(strTrim) || "i486".equals(strTrim) || "i586".equals(strTrim) || "i686".equals(strTrim)) {
            i4 = 32;
        }
        if (i4 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (os.arch: {})", Integer.valueOf(i4), strTrim);
        }
        Matcher matcher = Pattern.compile("([1-9][0-9]+)-?bit").matcher(SystemPropertyUtil.get("java.vm.name", "").toLowerCase(locale));
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 64;
    }

    private static int addressSize0() {
        if (hasUnsafe()) {
            return PlatformDependent0.addressSize();
        }
        return -1;
    }

    private static long byteArrayBaseOffset0() {
        if (hasUnsafe()) {
            return PlatformDependent0.byteArrayBaseOffset();
        }
        return -1L;
    }

    private static boolean equalsSafe(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    private static boolean isZeroSafe(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        while (i < i3) {
            if (bArr[i] != 0) {
                return false;
            }
            i++;
        }
        return true;
    }

    public static int hashCodeAsciiSafe(byte[] bArr, int i, int i2) {
        int iHashCodeAsciiCompute = -1028477387;
        int i3 = i2 & 7;
        int i4 = i + i3;
        for (int i5 = (i - 8) + i2; i5 >= i4; i5 -= 8) {
            iHashCodeAsciiCompute = PlatformDependent0.hashCodeAsciiCompute(getLongSafe(bArr, i5), iHashCodeAsciiCompute);
        }
        switch (i3) {
            case 1:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i]);
            case 2:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i));
            case 3:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i])) * PlatformDependent0.HASH_CODE_C2) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i + 1));
            case 4:
                return (iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i));
            case 5:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i])) * PlatformDependent0.HASH_CODE_C2) + PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i + 1));
            case 6:
                return (((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i))) * PlatformDependent0.HASH_CODE_C2) + PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i + 2));
            case 7:
                return (((((iHashCodeAsciiCompute * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i])) * PlatformDependent0.HASH_CODE_C2) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i + 1))) * PlatformDependent0.HASH_CODE_C1) + PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i + 3));
            default:
                return iHashCodeAsciiCompute;
        }
    }

    public static String normalizedArch() {
        return NORMALIZED_ARCH;
    }

    public static String normalizedOs() {
        return NORMALIZED_OS;
    }

    private static String normalize(String str) {
        return str.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }

    private static String normalizeArch(String str) {
        String strNormalize = normalize(str);
        return strNormalize.matches("^(x8664|amd64|ia32e|em64t|x64)$") ? "x86_64" : strNormalize.matches("^(x8632|x86|i[3-6]86|ia32|x32)$") ? "x86_32" : strNormalize.matches("^(ia64|itanium64)$") ? "itanium_64" : strNormalize.matches("^(sparc|sparc32)$") ? "sparc_32" : strNormalize.matches("^(sparcv9|sparc64)$") ? "sparc_64" : strNormalize.matches("^(arm|arm32)$") ? "arm_32" : "aarch64".equals(strNormalize) ? "aarch_64" : strNormalize.matches("^(ppc|ppc32)$") ? "ppc_32" : "ppc64".equals(strNormalize) ? "ppc_64" : "ppc64le".equals(strNormalize) ? "ppcle_64" : "s390".equals(strNormalize) ? "s390_32" : "s390x".equals(strNormalize) ? "s390_64" : "unknown";
    }

    private static String normalizeOs(String str) {
        String strNormalize = normalize(str);
        return strNormalize.startsWith("aix") ? "aix" : strNormalize.startsWith("hpux") ? "hpux" : (!strNormalize.startsWith("os400") || (strNormalize.length() > 5 && Character.isDigit(strNormalize.charAt(5)))) ? strNormalize.startsWith("linux") ? "linux" : (strNormalize.startsWith("macosx") || strNormalize.startsWith("osx")) ? "osx" : strNormalize.startsWith("freebsd") ? "freebsd" : strNormalize.startsWith("openbsd") ? "openbsd" : strNormalize.startsWith("netbsd") ? "netbsd" : (strNormalize.startsWith("solaris") || strNormalize.startsWith("sunos")) ? "sunos" : strNormalize.startsWith("windows") ? "windows" : "unknown" : "os400";
    }

    private PlatformDependent() {
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0191  */
    static {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.m11812clinit():void");
    }
}
