package io.netty.buffer;

import com.autel.base.proguard.m;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/UnsafeByteBufUtil.class */
final class UnsafeByteBufUtil {
    private static final byte ZERO = 0;
    public static final /* synthetic */ boolean $assertionsDisabled = !UnsafeByteBufUtil.class.desiredAssertionStatus();
    private static final boolean UNALIGNED = PlatformDependent.isUnaligned();

    public static byte getByte(long j) {
        return PlatformDependent.getByte(j);
    }

    public static short getShort(long j) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j) << 8) | (PlatformDependent.getByte(j + 1) & 255));
        }
        short sReverseBytes = PlatformDependent.getShort(j);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        return sReverseBytes;
    }

    public static short getShortLE(long j) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j) & 255) | (PlatformDependent.getByte(j + 1) << 8));
        }
        short sReverseBytes = PlatformDependent.getShort(j);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        return sReverseBytes;
    }

    public static int getUnsignedMedium(long j) {
        if (UNALIGNED) {
            return ((PlatformDependent.getByte(j) & 255) << 16) | ((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? PlatformDependent.getShort(j + 1) : Short.reverseBytes(PlatformDependent.getShort(j + 1))) & 65535);
        }
        return ((PlatformDependent.getByte(j) & 255) << 16) | ((PlatformDependent.getByte(j + 1) & 255) << 8) | (PlatformDependent.getByte(j + 2) & 255);
    }

    public static int getUnsignedMediumLE(long j) {
        if (UNALIGNED) {
            return (PlatformDependent.getByte(j) & 255) | (((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(PlatformDependent.getShort(j + 1)) : PlatformDependent.getShort(j + 1)) & 65535) << 8);
        }
        return (PlatformDependent.getByte(j) & 255) | ((PlatformDependent.getByte(j + 1) & 255) << 8) | ((PlatformDependent.getByte(j + 2) & 255) << 16);
    }

    public static int getInt(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j) << 24) | ((PlatformDependent.getByte(j + 1) & 255) << 16) | ((PlatformDependent.getByte(j + 2) & 255) << 8) | (PlatformDependent.getByte(j + 3) & 255);
        }
        int iReverseBytes = PlatformDependent.getInt(j);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        return iReverseBytes;
    }

    public static int getIntLE(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j) & 255) | ((PlatformDependent.getByte(j + 1) & 255) << 8) | ((PlatformDependent.getByte(j + 2) & 255) << 16) | (PlatformDependent.getByte(j + 3) << 24);
        }
        int iReverseBytes = PlatformDependent.getInt(j);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        return iReverseBytes;
    }

    public static long getLong(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j) << 56) | ((PlatformDependent.getByte(j + 1) & 255) << 48) | ((PlatformDependent.getByte(j + 2) & 255) << 40) | ((PlatformDependent.getByte(j + 3) & 255) << 32) | ((PlatformDependent.getByte(j + 4) & 255) << 24) | ((PlatformDependent.getByte(j + 5) & 255) << 16) | ((PlatformDependent.getByte(j + 6) & 255) << 8) | (PlatformDependent.getByte(j + 7) & 255);
        }
        long jReverseBytes = PlatformDependent.getLong(j);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return jReverseBytes;
    }

    public static long getLongLE(long j) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j) & 255) | ((PlatformDependent.getByte(j + 1) & 255) << 8) | ((PlatformDependent.getByte(j + 2) & 255) << 16) | ((PlatformDependent.getByte(j + 3) & 255) << 24) | ((PlatformDependent.getByte(j + 4) & 255) << 32) | ((PlatformDependent.getByte(j + 5) & 255) << 40) | ((PlatformDependent.getByte(j + 6) & 255) << 48) | (PlatformDependent.getByte(j + 7) << 56);
        }
        long jReverseBytes = PlatformDependent.getLong(j);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return jReverseBytes;
    }

    public static void setByte(long j, int i) {
        PlatformDependent.putByte(j, (byte) i);
    }

    public static void setShort(long j, int i) {
        if (UNALIGNED) {
            PlatformDependent.putShort(j, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? (short) i : Short.reverseBytes((short) i));
        } else {
            PlatformDependent.putByte(j, (byte) (i >>> 8));
            PlatformDependent.putByte(j + 1, (byte) i);
        }
    }

    public static void setShortLE(long j, int i) {
        if (UNALIGNED) {
            PlatformDependent.putShort(j, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i) : (short) i);
        } else {
            PlatformDependent.putByte(j, (byte) i);
            PlatformDependent.putByte(j + 1, (byte) (i >>> 8));
        }
    }

    public static void setMedium(long j, int i) {
        PlatformDependent.putByte(j, (byte) (i >>> 16));
        if (UNALIGNED) {
            PlatformDependent.putShort(j + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? (short) i : Short.reverseBytes((short) i));
        } else {
            PlatformDependent.putByte(j + 1, (byte) (i >>> 8));
            PlatformDependent.putByte(j + 2, (byte) i);
        }
    }

    public static void setMediumLE(long j, int i) {
        PlatformDependent.putByte(j, (byte) i);
        if (UNALIGNED) {
            PlatformDependent.putShort(j + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) (i >>> 8)) : (short) (i >>> 8));
        } else {
            PlatformDependent.putByte(j + 1, (byte) (i >>> 8));
            PlatformDependent.putByte(j + 2, (byte) (i >>> 16));
        }
    }

    public static void setInt(long j, int i) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i = Integer.reverseBytes(i);
            }
            PlatformDependent.putInt(j, i);
        } else {
            PlatformDependent.putByte(j, (byte) (i >>> 24));
            PlatformDependent.putByte(j + 1, (byte) (i >>> 16));
            PlatformDependent.putByte(j + 2, (byte) (i >>> 8));
            PlatformDependent.putByte(j + 3, (byte) i);
        }
    }

    public static void setIntLE(long j, int i) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i = Integer.reverseBytes(i);
            }
            PlatformDependent.putInt(j, i);
        } else {
            PlatformDependent.putByte(j, (byte) i);
            PlatformDependent.putByte(j + 1, (byte) (i >>> 8));
            PlatformDependent.putByte(j + 2, (byte) (i >>> 16));
            PlatformDependent.putByte(j + 3, (byte) (i >>> 24));
        }
    }

    public static void setLong(long j, long j2) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j2 = Long.reverseBytes(j2);
            }
            PlatformDependent.putLong(j, j2);
            return;
        }
        PlatformDependent.putByte(j, (byte) (j2 >>> 56));
        PlatformDependent.putByte(j + 1, (byte) (j2 >>> 48));
        PlatformDependent.putByte(j + 2, (byte) (j2 >>> 40));
        PlatformDependent.putByte(j + 3, (byte) (j2 >>> 32));
        PlatformDependent.putByte(j + 4, (byte) (j2 >>> 24));
        PlatformDependent.putByte(j + 5, (byte) (j2 >>> 16));
        PlatformDependent.putByte(j + 6, (byte) (j2 >>> 8));
        PlatformDependent.putByte(j + 7, (byte) j2);
    }

    public static void setLongLE(long j, long j2) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j2 = Long.reverseBytes(j2);
            }
            PlatformDependent.putLong(j, j2);
            return;
        }
        PlatformDependent.putByte(j, (byte) j2);
        PlatformDependent.putByte(j + 1, (byte) (j2 >>> 8));
        PlatformDependent.putByte(j + 2, (byte) (j2 >>> 16));
        PlatformDependent.putByte(j + 3, (byte) (j2 >>> 24));
        PlatformDependent.putByte(j + 4, (byte) (j2 >>> 32));
        PlatformDependent.putByte(j + 5, (byte) (j2 >>> 40));
        PlatformDependent.putByte(j + 6, (byte) (j2 >>> 48));
        PlatformDependent.putByte(j + 7, (byte) (j2 >>> 56));
    }

    public static byte getByte(byte[] bArr, int i) {
        return PlatformDependent.getByte(bArr, i);
    }

    public static short getShort(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(bArr, i) << 8) | (PlatformDependent.getByte(bArr, i + 1) & 255));
        }
        short sReverseBytes = PlatformDependent.getShort(bArr, i);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        return sReverseBytes;
    }

    public static short getShortLE(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(bArr, i) & 255) | (PlatformDependent.getByte(bArr, i + 1) << 8));
        }
        short sReverseBytes = PlatformDependent.getShort(bArr, i);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        return sReverseBytes;
    }

    public static int getUnsignedMedium(byte[] bArr, int i) {
        if (UNALIGNED) {
            return ((PlatformDependent.getByte(bArr, i) & 255) << 16) | ((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? PlatformDependent.getShort(bArr, i + 1) : Short.reverseBytes(PlatformDependent.getShort(bArr, i + 1))) & 65535);
        }
        return ((PlatformDependent.getByte(bArr, i) & 255) << 16) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 8) | (PlatformDependent.getByte(bArr, i + 2) & 255);
    }

    public static int getUnsignedMediumLE(byte[] bArr, int i) {
        if (UNALIGNED) {
            return (PlatformDependent.getByte(bArr, i) & 255) | (((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(PlatformDependent.getShort(bArr, i + 1)) : PlatformDependent.getShort(bArr, i + 1)) & 65535) << 8);
        }
        return (PlatformDependent.getByte(bArr, i) & 255) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i + 2) & 255) << 16);
    }

    public static int getInt(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(bArr, i) << 24) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 16) | ((PlatformDependent.getByte(bArr, i + 2) & 255) << 8) | (PlatformDependent.getByte(bArr, i + 3) & 255);
        }
        int iReverseBytes = PlatformDependent.getInt(bArr, i);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        return iReverseBytes;
    }

    public static int getIntLE(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(bArr, i) & 255) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i + 2) & 255) << 16) | (PlatformDependent.getByte(bArr, i + 3) << 24);
        }
        int iReverseBytes = PlatformDependent.getInt(bArr, i);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        return iReverseBytes;
    }

    public static long getLong(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(bArr, i) << 56) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 48) | ((PlatformDependent.getByte(bArr, i + 2) & 255) << 40) | ((PlatformDependent.getByte(bArr, i + 3) & 255) << 32) | ((PlatformDependent.getByte(bArr, i + 4) & 255) << 24) | ((PlatformDependent.getByte(bArr, i + 5) & 255) << 16) | ((PlatformDependent.getByte(bArr, i + 6) & 255) << 8) | (PlatformDependent.getByte(bArr, i + 7) & 255);
        }
        long jReverseBytes = PlatformDependent.getLong(bArr, i);
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return jReverseBytes;
    }

    public static long getLongLE(byte[] bArr, int i) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(bArr, i) & 255) | ((PlatformDependent.getByte(bArr, i + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i + 2) & 255) << 16) | ((PlatformDependent.getByte(bArr, i + 3) & 255) << 24) | ((PlatformDependent.getByte(bArr, i + 4) & 255) << 32) | ((PlatformDependent.getByte(bArr, i + 5) & 255) << 40) | ((PlatformDependent.getByte(bArr, i + 6) & 255) << 48) | (PlatformDependent.getByte(bArr, i + 7) << 56);
        }
        long jReverseBytes = PlatformDependent.getLong(bArr, i);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return jReverseBytes;
    }

    public static void setByte(byte[] bArr, int i, int i2) {
        PlatformDependent.putByte(bArr, i, (byte) i2);
    }

    public static void setShort(byte[] bArr, int i, int i2) {
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? (short) i2 : Short.reverseBytes((short) i2));
        } else {
            PlatformDependent.putByte(bArr, i, (byte) (i2 >>> 8));
            PlatformDependent.putByte(bArr, i + 1, (byte) i2);
        }
    }

    public static void setShortLE(byte[] bArr, int i, int i2) {
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i2) : (short) i2);
        } else {
            PlatformDependent.putByte(bArr, i, (byte) i2);
            PlatformDependent.putByte(bArr, i + 1, (byte) (i2 >>> 8));
        }
    }

    public static void setMedium(byte[] bArr, int i, int i2) {
        PlatformDependent.putByte(bArr, i, (byte) (i2 >>> 16));
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? (short) i2 : Short.reverseBytes((short) i2));
        } else {
            PlatformDependent.putByte(bArr, i + 1, (byte) (i2 >>> 8));
            PlatformDependent.putByte(bArr, i + 2, (byte) i2);
        }
    }

    public static void setMediumLE(byte[] bArr, int i, int i2) {
        PlatformDependent.putByte(bArr, i, (byte) i2);
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) (i2 >>> 8)) : (short) (i2 >>> 8));
        } else {
            PlatformDependent.putByte(bArr, i + 1, (byte) (i2 >>> 8));
            PlatformDependent.putByte(bArr, i + 2, (byte) (i2 >>> 16));
        }
    }

    public static void setInt(byte[] bArr, int i, int i2) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i2 = Integer.reverseBytes(i2);
            }
            PlatformDependent.putInt(bArr, i, i2);
        } else {
            PlatformDependent.putByte(bArr, i, (byte) (i2 >>> 24));
            PlatformDependent.putByte(bArr, i + 1, (byte) (i2 >>> 16));
            PlatformDependent.putByte(bArr, i + 2, (byte) (i2 >>> 8));
            PlatformDependent.putByte(bArr, i + 3, (byte) i2);
        }
    }

    public static void setIntLE(byte[] bArr, int i, int i2) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i2 = Integer.reverseBytes(i2);
            }
            PlatformDependent.putInt(bArr, i, i2);
        } else {
            PlatformDependent.putByte(bArr, i, (byte) i2);
            PlatformDependent.putByte(bArr, i + 1, (byte) (i2 >>> 8));
            PlatformDependent.putByte(bArr, i + 2, (byte) (i2 >>> 16));
            PlatformDependent.putByte(bArr, i + 3, (byte) (i2 >>> 24));
        }
    }

    public static void setLong(byte[] bArr, int i, long j) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j = Long.reverseBytes(j);
            }
            PlatformDependent.putLong(bArr, i, j);
            return;
        }
        PlatformDependent.putByte(bArr, i, (byte) (j >>> 56));
        PlatformDependent.putByte(bArr, i + 1, (byte) (j >>> 48));
        PlatformDependent.putByte(bArr, i + 2, (byte) (j >>> 40));
        PlatformDependent.putByte(bArr, i + 3, (byte) (j >>> 32));
        PlatformDependent.putByte(bArr, i + 4, (byte) (j >>> 24));
        PlatformDependent.putByte(bArr, i + 5, (byte) (j >>> 16));
        PlatformDependent.putByte(bArr, i + 6, (byte) (j >>> 8));
        PlatformDependent.putByte(bArr, i + 7, (byte) j);
    }

    public static void setLongLE(byte[] bArr, int i, long j) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j = Long.reverseBytes(j);
            }
            PlatformDependent.putLong(bArr, i, j);
            return;
        }
        PlatformDependent.putByte(bArr, i, (byte) j);
        PlatformDependent.putByte(bArr, i + 1, (byte) (j >>> 8));
        PlatformDependent.putByte(bArr, i + 2, (byte) (j >>> 16));
        PlatformDependent.putByte(bArr, i + 3, (byte) (j >>> 24));
        PlatformDependent.putByte(bArr, i + 4, (byte) (j >>> 32));
        PlatformDependent.putByte(bArr, i + 5, (byte) (j >>> 40));
        PlatformDependent.putByte(bArr, i + 6, (byte) (j >>> 48));
        PlatformDependent.putByte(bArr, i + 7, (byte) (j >>> 56));
    }

    public static void setZero(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return;
        }
        PlatformDependent.setMemory(bArr, i, i2, (byte) 0);
    }

    public static ByteBuf copy(AbstractByteBuf abstractByteBuf, long j, int i, int i2) {
        abstractByteBuf.checkIndex(i, i2);
        ByteBuf byteBufDirectBuffer = abstractByteBuf.alloc().directBuffer(i2, abstractByteBuf.maxCapacity());
        if (i2 != 0) {
            if (byteBufDirectBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(j, byteBufDirectBuffer.memoryAddress(), i2);
                byteBufDirectBuffer.setIndex(0, i2);
            } else {
                byteBufDirectBuffer.writeBytes(abstractByteBuf, i, i2);
            }
        }
        return byteBufDirectBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [byte[]] */
    public static int setBytes(AbstractByteBuf abstractByteBuf, long j, int i, InputStream inputStream, int i2) {
        ?? r0 = inputStream;
        abstractByteBuf.checkIndex(i, i2);
        ByteBuf byteBufHeapBuffer = abstractByteBuf.alloc().heapBuffer(i2);
        try {
            byte[] bArrArray = byteBufHeapBuffer.array();
            int iArrayOffset = byteBufHeapBuffer.arrayOffset();
            int i3 = r0.read(bArrArray, iArrayOffset, i2);
            if (i3 > 0) {
                r0 = bArrArray;
                PlatformDependent.copyMemory((byte[]) r0, iArrayOffset, j, i3);
            }
            byteBufHeapBuffer.release();
            return i3;
        } catch (Throwable th) {
            th.release();
            throw r0;
        }
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i, ByteBuf byteBuf, int i2, int i3) {
        abstractByteBuf.checkIndex(i, i3);
        ObjectUtil.checkNotNull(byteBuf, "dst");
        if (MathUtil.isOutOfBounds(i2, i3, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException(m.a("dstIndex: ", i2));
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(j, byteBuf.memoryAddress() + i2, i3);
        } else if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(j, byteBuf.array(), byteBuf.arrayOffset() + i2, i3);
        } else {
            byteBuf.setBytes(i2, abstractByteBuf, i, i3);
        }
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i, ByteBuffer byteBuffer) {
        abstractByteBuf.checkIndex(i, byteBuffer.remaining());
        if (byteBuffer.remaining() == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            if (byteBuffer.isReadOnly()) {
                throw new ReadOnlyBufferException();
            }
            PlatformDependent.copyMemory(j, PlatformDependent.directBufferAddress(byteBuffer) + byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
            return;
        }
        if (!byteBuffer.hasArray()) {
            byteBuffer.put(abstractByteBuf.nioBuffer());
            return;
        }
        PlatformDependent.copyMemory(j, byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i, ByteBuf byteBuf, int i2, int i3) {
        abstractByteBuf.checkIndex(i, i3);
        ObjectUtil.checkNotNull(byteBuf, "src");
        if (MathUtil.isOutOfBounds(i2, i3, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException(m.a("srcIndex: ", i2));
        }
        if (i3 != 0) {
            if (byteBuf.hasMemoryAddress()) {
                PlatformDependent.copyMemory(byteBuf.memoryAddress() + i2, j, i3);
            } else if (byteBuf.hasArray()) {
                PlatformDependent.copyMemory(byteBuf.array(), byteBuf.arrayOffset() + i2, j, i3);
            } else {
                byteBuf.getBytes(i2, abstractByteBuf, i, i3);
            }
        }
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i, byte[] bArr, int i2, int i3) {
        abstractByteBuf.checkIndex(i, i3);
        if (i3 != 0) {
            PlatformDependent.copyMemory(bArr, i2, j, i3);
        }
    }

    public static void setBytes(AbstractByteBuf abstractByteBuf, long j, int i, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            abstractByteBuf.checkIndex(i, iRemaining);
            PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + byteBuffer.position(), j, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            if (byteBuffer.hasArray()) {
                abstractByteBuf.checkIndex(i, iRemaining);
                PlatformDependent.copyMemory(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), j, iRemaining);
                byteBuffer.position(byteBuffer.position() + iRemaining);
                return;
            }
            if (iRemaining < 8) {
                setSingleBytes(abstractByteBuf, j, i, byteBuffer, iRemaining);
            } else {
                if (!$assertionsDisabled && abstractByteBuf.nioBufferCount() != 1) {
                    throw new AssertionError();
                }
                abstractByteBuf.internalNioBuffer(i, iRemaining).put(byteBuffer);
            }
        }
    }

    private static void setSingleBytes(AbstractByteBuf abstractByteBuf, long j, int i, ByteBuffer byteBuffer, int i2) {
        abstractByteBuf.checkIndex(i, i2);
        int iLimit = byteBuffer.limit();
        for (int iPosition = byteBuffer.position(); iPosition < iLimit; iPosition++) {
            long j2 = j;
            PlatformDependent.putByte(j2, byteBuffer.get(iPosition));
            j = j2 + 1;
        }
        byteBuffer.position(iLimit);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted, java.lang.Throwable] */
    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i, OutputStream outputStream, int i2) {
        abstractByteBuf.checkIndex(i, i2);
        if (i2 != 0) {
            int iMin = Math.min(i2, 8192);
            if (iMin <= 1024 || !abstractByteBuf.alloc().isDirectBufferPooled()) {
                getBytes(j, ByteBufUtil.threadLocalTempArray(iMin), 0, iMin, outputStream, i2);
                return;
            }
            ?? HeapBuffer = abstractByteBuf.alloc().heapBuffer(iMin);
            try {
                getBytes(j, HeapBuffer.array(), HeapBuffer.arrayOffset(), iMin, outputStream, i2);
                HeapBuffer.release();
            } catch (Throwable th) {
                th.release();
                throw HeapBuffer;
            }
        }
    }

    private static void getBytes(long j, byte[] bArr, int i, int i2, OutputStream outputStream, int i3) throws IOException {
        int i4;
        do {
            int iMin = Math.min(i2, i3);
            long j2 = iMin;
            PlatformDependent.copyMemory(j, bArr, i, j2);
            outputStream.write(bArr, i, iMin);
            i4 = i3 - iMin;
            i3 = i4;
            j += j2;
        } while (i4 > 0);
    }

    public static void setZero(long j, int i) {
        if (i == 0) {
            return;
        }
        PlatformDependent.setMemory(j, i, (byte) 0);
    }

    public static UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, int i, int i2) {
        return PlatformDependent.useDirectBufferNoCleaner() ? new UnpooledUnsafeNoCleanerDirectByteBuf(byteBufAllocator, i, i2) : new UnpooledUnsafeDirectByteBuf(byteBufAllocator, i, i2);
    }

    private UnsafeByteBufUtil() {
    }

    public static void getBytes(AbstractByteBuf abstractByteBuf, long j, int i, byte[] bArr, int i2, int i3) {
        abstractByteBuf.checkIndex(i, i3);
        ObjectUtil.checkNotNull(bArr, "dst");
        if (MathUtil.isOutOfBounds(i2, i3, bArr.length)) {
            throw new IndexOutOfBoundsException(m.a("dstIndex: ", i2));
        }
        if (i3 != 0) {
            PlatformDependent.copyMemory(j, bArr, i2, i3);
        }
    }
}
