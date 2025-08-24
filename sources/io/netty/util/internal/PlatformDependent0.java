package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/PlatformDependent0.class */
final class PlatformDependent0 {
    private static final InternalLogger logger;
    private static final long ADDRESS_FIELD_OFFSET;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final Constructor<?> DIRECT_BUFFER_CONSTRUCTOR;
    private static final Throwable EXPLICIT_NO_UNSAFE_CAUSE;
    private static final Method ALLOCATE_ARRAY_METHOD;
    private static final int JAVA_VERSION;
    private static final boolean IS_ANDROID;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final Object INTERNAL_UNSAFE;
    private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    public static final Unsafe UNSAFE;
    public static final int HASH_CODE_ASCII_SEED = -1028477387;
    public static final int HASH_CODE_C1 = -862048943;
    public static final int HASH_CODE_C2 = 461845907;
    private static final long UNSAFE_COPY_THRESHOLD = 1048576;
    private static final boolean UNALIGNED;
    public static final /* synthetic */ boolean $assertionsDisabled = !PlatformDependent0.class.desiredAssertionStatus();

    public static boolean isExplicitNoUnsafe() {
        return EXPLICIT_NO_UNSAFE_CAUSE != null;
    }

    private static Throwable explicitNoUnsafeCause0() {
        boolean z = SystemPropertyUtil.getBoolean("io.netty.noUnsafe", false);
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.noUnsafe: {}", Boolean.valueOf(z));
        if (z) {
            internalLogger.debug("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
        }
        String str = SystemPropertyUtil.contains("io.netty.tryUnsafe") ? "io.netty.tryUnsafe" : "org.jboss.netty.tryUnsafe";
        if (SystemPropertyUtil.getBoolean(str, true)) {
            return null;
        }
        String str2 = "sun.misc.Unsafe: unavailable (" + str + ")";
        internalLogger.debug(str2);
        return new UnsupportedOperationException(str2);
    }

    public static boolean isUnaligned() {
        return UNALIGNED;
    }

    public static boolean hasUnsafe() {
        return UNSAFE != null;
    }

    public static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    public static boolean unalignedAccess() {
        return UNALIGNED;
    }

    public static void throwException(Throwable th) {
        UNSAFE.throwException((Throwable) ObjectUtil.checkNotNull(th, "cause"));
    }

    public static boolean hasDirectBufferNoCleanerConstructor() {
        return DIRECT_BUFFER_CONSTRUCTOR != null;
    }

    public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i) {
        return newDirectBuffer(UNSAFE.reallocateMemory(directBufferAddress(byteBuffer), i), i);
    }

    public static ByteBuffer allocateDirectNoCleaner(int i) {
        return newDirectBuffer(UNSAFE.allocateMemory(Math.max(1, i)), i);
    }

    public static boolean hasAllocateArrayMethod() {
        return ALLOCATE_ARRAY_METHOD != null;
    }

    public static byte[] allocateUninitializedArray(int i) {
        try {
            Method method = ALLOCATE_ARRAY_METHOD;
            Object obj = INTERNAL_UNSAFE;
            Object[] objArr = new Object[2];
            objArr[0] = Byte.TYPE;
            objArr[1] = Integer.valueOf(i);
            return (byte[]) method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new Error(e);
        } catch (InvocationTargetException e2) {
            throw new Error(e2);
        }
    }

    public static ByteBuffer newDirectBuffer(long j, int i) {
        ObjectUtil.checkPositiveOrZero(i, "capacity");
        try {
            Constructor<?> constructor = DIRECT_BUFFER_CONSTRUCTOR;
            Object[] objArr = new Object[2];
            objArr[0] = Long.valueOf(j);
            objArr[1] = Integer.valueOf(i);
            return (ByteBuffer) constructor.newInstance(objArr);
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw th;
            }
            throw new Error(th);
        }
    }

    public static long directBufferAddress(ByteBuffer byteBuffer) {
        return getLong(byteBuffer, ADDRESS_FIELD_OFFSET);
    }

    public static long byteArrayBaseOffset() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    public static Object getObject(Object obj, long j) {
        return UNSAFE.getObject(obj, j);
    }

    public static int getInt(Object obj, long j) {
        return UNSAFE.getInt(obj, j);
    }

    private static long getLong(Object obj, long j) {
        return UNSAFE.getLong(obj, j);
    }

    public static long objectFieldOffset(Field field) {
        return UNSAFE.objectFieldOffset(field);
    }

    public static byte getByte(long j) {
        return UNSAFE.getByte(j);
    }

    public static short getShort(long j) {
        return UNSAFE.getShort(j);
    }

    public static int getInt(long j) {
        return UNSAFE.getInt(j);
    }

    public static long getLong(long j) {
        return UNSAFE.getLong(j);
    }

    public static byte getByte(byte[] bArr, int i) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + i);
    }

    public static short getShort(byte[] bArr, int i) {
        return UNSAFE.getShort(bArr, BYTE_ARRAY_BASE_OFFSET + i);
    }

    public static int getInt(byte[] bArr, int i) {
        return UNSAFE.getInt(bArr, BYTE_ARRAY_BASE_OFFSET + i);
    }

    public static long getLong(byte[] bArr, int i) {
        return UNSAFE.getLong(bArr, BYTE_ARRAY_BASE_OFFSET + i);
    }

    public static void putByte(long j, byte b) {
        UNSAFE.putByte(j, b);
    }

    public static void putShort(long j, short s) {
        UNSAFE.putShort(j, s);
    }

    public static void putInt(long j, int i) {
        UNSAFE.putInt(j, i);
    }

    public static void putLong(long j, long j2) {
        UNSAFE.putLong(j, j2);
    }

    public static void putByte(byte[] bArr, int i, byte b) {
        UNSAFE.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + i, b);
    }

    public static void putShort(byte[] bArr, int i, short s) {
        UNSAFE.putShort(bArr, BYTE_ARRAY_BASE_OFFSET + i, s);
    }

    public static void putInt(byte[] bArr, int i, int i2) {
        UNSAFE.putInt(bArr, BYTE_ARRAY_BASE_OFFSET + i, i2);
    }

    public static void putLong(byte[] bArr, int i, long j) {
        UNSAFE.putLong(bArr, BYTE_ARRAY_BASE_OFFSET + i, j);
    }

    public static void putObject(Object obj, long j, Object obj2) {
        UNSAFE.putObject(obj, j, obj2);
    }

    public static void copyMemory(long j, long j2, long j3) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(j, j2, j3);
        } else {
            UNSAFE.copyMemory(j, j2, j3);
        }
    }

    private static void copyMemoryWithSafePointPolling(long j, long j2, long j3) {
        while (j3 > 0) {
            long j4 = j2;
            long j5 = j3;
            long jMin = Math.min(j5, UNSAFE_COPY_THRESHOLD);
            UNSAFE.copyMemory(j, j2, j4);
            j2 = j4 + j4;
            j = j4 + j4;
            j3 = j5 - jMin;
        }
    }

    public static void copyMemory(Object obj, long j, Object obj2, long j2, long j3) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(obj, j, obj2, j2, j3);
        } else {
            UNSAFE.copyMemory(obj, j, obj2, j2, j3);
        }
    }

    private static void copyMemoryWithSafePointPolling(Object obj, long j, Object obj2, long j2, long j3) {
        while (j3 > 0) {
            long j4 = j2;
            long j5 = j3;
            long jMin = Math.min(j5, UNSAFE_COPY_THRESHOLD);
            UNSAFE.copyMemory(obj, j, obj2, j2, j4);
            j2 = j4 + j4;
            j = j4 + j4;
            j3 = j5 - jMin;
        }
    }

    public static void setMemory(long j, long j2, byte b) {
        UNSAFE.setMemory(j, j2, b);
    }

    public static void setMemory(Object obj, long j, long j2, byte b) {
        UNSAFE.setMemory(obj, j, j2, b);
    }

    public static boolean equals(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (i3 <= 0) {
            return true;
        }
        long j = BYTE_ARRAY_BASE_OFFSET;
        long j2 = j + i;
        long j3 = j + i2;
        int i4 = i3 & 7;
        int i5 = i4;
        long j4 = j2 + i4;
        long j5 = (j3 - 8) + j3;
        long j6 = (j3 - 8) + i3;
        while (true) {
            long j7 = j6;
            if (j5 < j4) {
                if (i5 >= 4) {
                    i5 -= 4;
                    Unsafe unsafe = UNSAFE;
                    long j8 = i5;
                    if (unsafe.getInt(unsafe, j2 + j8) != unsafe.getInt(bArr2, j3 + j8)) {
                        return false;
                    }
                }
                if (i5 < 2) {
                    return bArr[i] == bArr2[i2];
                }
                Unsafe unsafe2 = UNSAFE;
                return unsafe2.getChar(bArr, j2) == unsafe2.getChar(bArr2, j3) && (i5 == 2 || bArr[i + 2] == bArr2[i2 + 2]);
            }
            Unsafe unsafe3 = UNSAFE;
            if (unsafe3.getLong(bArr, j5) != unsafe3.getLong(bArr2, j7)) {
                return false;
            }
            j5 -= 8;
            j6 = j7 - 8;
        }
    }

    public static int equalsConstantTime(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        long j = 0;
        long j2 = BYTE_ARRAY_BASE_OFFSET;
        long j3 = j2 + i;
        long j4 = j2 + i2;
        int i4 = i3 & 7;
        long j5 = j3 + i4;
        long j6 = (j4 - 8) + j4;
        long j7 = (j4 - 8) + i3;
        while (true) {
            long j8 = j7;
            if (j6 < j5) {
                break;
            }
            Unsafe unsafe = UNSAFE;
            j |= unsafe.getLong(bArr, j6) ^ unsafe.getLong(bArr2, j8);
            j6 -= 8;
            j7 = j8 - 8;
        }
        switch (i4) {
            case 1:
                Unsafe unsafe2 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe2.getByte(bArr, j3) ^ unsafe2.getByte(bArr2, j4)), 0L);
            case 2:
                Unsafe unsafe3 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe3.getChar(bArr, j3) ^ unsafe3.getChar(bArr2, j4)), 0L);
            case 3:
                Unsafe unsafe4 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe4.getChar(bArr, j3 + 1) ^ unsafe4.getChar(bArr2, j4 + 1)) | (unsafe4.getByte(bArr, j3) ^ unsafe4.getByte(bArr2, j4)), 0L);
            case 4:
                Unsafe unsafe5 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe5.getInt(bArr, j3) ^ unsafe5.getInt(bArr2, j4)), 0L);
            case 5:
                Unsafe unsafe6 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe6.getInt(bArr, j3 + 1) ^ unsafe6.getInt(bArr2, j4 + 1)) | (unsafe6.getByte(bArr, j3) ^ unsafe6.getByte(bArr2, j4)), 0L);
            case 6:
                Unsafe unsafe7 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe7.getInt(bArr, j3 + 2) ^ unsafe7.getInt(bArr2, j4 + 2)) | (unsafe7.getChar(bArr, j3) ^ unsafe7.getChar(bArr2, j4)), 0L);
            case 7:
                Unsafe unsafe8 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(j | (unsafe8.getInt(bArr, j3 + 3) ^ unsafe8.getInt(bArr2, j4 + 3)) | (unsafe8.getChar(bArr, j3 + 1) ^ unsafe8.getChar(bArr2, j4 + 1)) | (unsafe8.getByte(bArr, j3) ^ unsafe8.getByte(bArr2, j4)), 0L);
            default:
                return ConstantTimeUtils.equalsConstantTime(j, 0L);
        }
    }

    public static boolean isZero(byte[] bArr, int i, int i2) {
        if (i2 <= 0) {
            return true;
        }
        long j = BYTE_ARRAY_BASE_OFFSET + i;
        int i3 = i2 & 7;
        int i4 = i3;
        long j2 = j + i3;
        long j3 = (j - 8) + i2;
        while (true) {
            long j4 = j3;
            if (j4 < j2) {
                if (i4 >= 4) {
                    i4 -= 4;
                    if (UNSAFE.getInt(bArr, j + i4) != 0) {
                        return false;
                    }
                }
                return i4 >= 2 ? UNSAFE.getChar(bArr, j) == 0 && (i4 == 2 || bArr[i + 2] == 0) : bArr[i] == 0;
            }
            if (UNSAFE.getLong(bArr, j4) != 0) {
                return false;
            }
            j3 = j4 - 8;
        }
    }

    public static int hashCodeAscii(byte[] bArr, int i, int i2) {
        int iHashCodeAsciiCompute = -1028477387;
        long j = BYTE_ARRAY_BASE_OFFSET + i;
        int i3 = i2 & 7;
        long j2 = j + i3;
        long j3 = (j - 8) + i2;
        while (true) {
            long j4 = j3;
            if (j4 < j2) {
                break;
            }
            iHashCodeAsciiCompute = hashCodeAsciiCompute(UNSAFE.getLong(bArr, j4), iHashCodeAsciiCompute);
            j3 = j4 - 8;
        }
        switch (i3) {
            case 1:
                return (iHashCodeAsciiCompute * HASH_CODE_C1) + hashCodeAsciiSanitize(UNSAFE.getByte(bArr, j));
            case 2:
                return (iHashCodeAsciiCompute * HASH_CODE_C1) + hashCodeAsciiSanitize(UNSAFE.getShort(bArr, j));
            case 3:
                int i4 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe = UNSAFE;
                return ((i4 + hashCodeAsciiSanitize(unsafe.getByte(bArr, j))) * HASH_CODE_C2) + hashCodeAsciiSanitize(unsafe.getShort(bArr, j + 1));
            case 4:
                return (iHashCodeAsciiCompute * HASH_CODE_C1) + hashCodeAsciiSanitize(UNSAFE.getInt(bArr, j));
            case 5:
                int i5 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe2 = UNSAFE;
                return ((i5 + hashCodeAsciiSanitize(unsafe2.getByte(bArr, j))) * HASH_CODE_C2) + hashCodeAsciiSanitize(unsafe2.getInt(bArr, j + 1));
            case 6:
                int i6 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe3 = UNSAFE;
                return ((i6 + hashCodeAsciiSanitize(unsafe3.getShort(bArr, j))) * HASH_CODE_C2) + hashCodeAsciiSanitize(unsafe3.getInt(bArr, j + 2));
            case 7:
                int i7 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe4 = UNSAFE;
                return ((((i7 + hashCodeAsciiSanitize(unsafe4.getByte(bArr, j))) * HASH_CODE_C2) + hashCodeAsciiSanitize(unsafe4.getShort(bArr, j + 1))) * HASH_CODE_C1) + hashCodeAsciiSanitize(unsafe4.getInt(bArr, j + 3));
            default:
                return iHashCodeAsciiCompute;
        }
    }

    public static int hashCodeAsciiCompute(long j, int i) {
        return (hashCodeAsciiSanitize((int) j) * HASH_CODE_C2) + (i * HASH_CODE_C1) + ((int) ((j & 2242545357458243584L) >>> 32));
    }

    public static int hashCodeAsciiSanitize(int i) {
        return i & 522133279;
    }

    public static int hashCodeAsciiSanitize(short s) {
        return s & 7967;
    }

    public static int hashCodeAsciiSanitize(byte b) {
        return b & 31;
    }

    public static ClassLoader getClassLoader(final Class<?> cls) {
        return System.getSecurityManager() == null ? cls.getClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return cls.getClassLoader();
            }
        });
    }

    public static ClassLoader getContextClassLoader() {
        return System.getSecurityManager() == null ? Thread.currentThread().getContextClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return Thread.currentThread().getContextClassLoader();
            }
        });
    }

    public static ClassLoader getSystemClassLoader() {
        return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return ClassLoader.getSystemClassLoader();
            }
        });
    }

    public static int addressSize() {
        return UNSAFE.addressSize();
    }

    public static long allocateMemory(long j) {
        return UNSAFE.allocateMemory(j);
    }

    public static void freeMemory(long j) {
        UNSAFE.freeMemory(j);
    }

    public static long reallocateMemory(long j, long j2) {
        return UNSAFE.reallocateMemory(j, j2);
    }

    public static boolean isAndroid() {
        return IS_ANDROID;
    }

    private static boolean isAndroid0() {
        boolean zEquals = "Dalvik".equals(SystemPropertyUtil.get("java.vm.name"));
        if (zEquals) {
            logger.debug("Platform: Android");
        }
        return zEquals;
    }

    private static boolean explicitTryReflectionSetAccessible0() {
        return SystemPropertyUtil.getBoolean("io.netty.tryReflectionSetAccessible", javaVersion() < 9);
    }

    public static boolean isExplicitTryReflectionSetAccessible() {
        return IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    }

    public static int javaVersion() {
        return JAVA_VERSION;
    }

    private static int javaVersion0() {
        int iMajorVersionFromJavaSpecificationVersion = isAndroid0() ? 6 : majorVersionFromJavaSpecificationVersion();
        int i = iMajorVersionFromJavaSpecificationVersion;
        logger.debug("Java version: {}", Integer.valueOf(iMajorVersionFromJavaSpecificationVersion));
        return i;
    }

    public static int majorVersionFromJavaSpecificationVersion() {
        return majorVersion(SystemPropertyUtil.get("java.specification.version", "1.6"));
    }

    public static int majorVersion(String str) {
        String[] strArrSplit = str.split("\\.");
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = Integer.parseInt(strArrSplit[i]);
        }
        if (iArr[0] != 1) {
            return iArr[0];
        }
        if ($assertionsDisabled || iArr[1] >= 6) {
            return iArr[1];
        }
        throw new AssertionError();
    }

    private PlatformDependent0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0303  */
    static {
        /*
            Method dump skipped, instructions count: 844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent0.m11814clinit():void");
    }
}
