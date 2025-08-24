package io.netty.buffer;

import com.autel.base.proguard.j;
import com.autel.base.proguard.m;
import com.autel.base.proguard.p0;
import io.netty.channel.internal.ChannelUtils;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.Recycler;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/ByteBufUtil.class */
public final class ByteBufUtil {
    private static final InternalLogger logger;
    private static final FastThreadLocal<byte[]> BYTE_ARRAYS;
    private static final byte WRITE_UTF_UNKNOWN = 63;
    private static final int MAX_CHAR_BUFFER_SIZE;
    private static final int THREAD_LOCAL_BUFFER_SIZE;
    private static final int MAX_BYTES_PER_CHAR_UTF8;
    public static final int WRITE_CHUNK_SIZE = 8192;
    public static final ByteBufAllocator DEFAULT_ALLOCATOR;
    public static final int MAX_TL_ARRAY_LEN = 1024;
    private static final ByteProcessor FIND_NON_ASCII;

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/ByteBufUtil$ThreadLocalDirectByteBuf.class */
    public static final class ThreadLocalDirectByteBuf extends UnpooledDirectByteBuf {
        private static final Recycler<ThreadLocalDirectByteBuf> RECYCLER = new Recycler<ThreadLocalDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.Recycler
            public ThreadLocalDirectByteBuf newObject(Recycler.Handle<ThreadLocalDirectByteBuf> handle) {
                return new ThreadLocalDirectByteBuf(handle);
            }
        };
        private final Recycler.Handle<ThreadLocalDirectByteBuf> handle;

        public static ThreadLocalDirectByteBuf newInstance() {
            ThreadLocalDirectByteBuf threadLocalDirectByteBuf = RECYCLER.get();
            threadLocalDirectByteBuf.setRefCnt(1);
            return threadLocalDirectByteBuf;
        }

        private ThreadLocalDirectByteBuf(Recycler.Handle<ThreadLocalDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }

        @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        public void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.class */
    public static final class ThreadLocalUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
        private static final Recycler<ThreadLocalUnsafeDirectByteBuf> RECYCLER = new Recycler<ThreadLocalUnsafeDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalUnsafeDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.Recycler
            public ThreadLocalUnsafeDirectByteBuf newObject(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
                return new ThreadLocalUnsafeDirectByteBuf(handle);
            }
        };
        private final Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle;

        public static ThreadLocalUnsafeDirectByteBuf newInstance() {
            ThreadLocalUnsafeDirectByteBuf threadLocalUnsafeDirectByteBuf = RECYCLER.get();
            threadLocalUnsafeDirectByteBuf.setRefCnt(1);
            return threadLocalUnsafeDirectByteBuf;
        }

        private ThreadLocalUnsafeDirectByteBuf(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }

        @Override // io.netty.buffer.UnpooledUnsafeDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        public void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }
    }

    public static byte[] threadLocalTempArray(int i) {
        return i <= 1024 ? BYTE_ARRAYS.get() : PlatformDependent.allocateUninitializedArray(i);
    }

    public static String hexDump(ByteBuf byteBuf) {
        return hexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static String hexDump(ByteBuf byteBuf, int i, int i2) {
        return HexUtil.hexDump(byteBuf, i, i2);
    }

    public static String hexDump(byte[] bArr) {
        return hexDump(bArr, 0, bArr.length);
    }

    public static String hexDump(byte[] bArr, int i, int i2) {
        return HexUtil.hexDump(bArr, i, i2);
    }

    public static byte decodeHexByte(CharSequence charSequence, int i) {
        return StringUtil.decodeHexByte(charSequence, i);
    }

    public static byte[] decodeHexDump(CharSequence charSequence) {
        return StringUtil.decodeHexDump(charSequence, 0, charSequence.length());
    }

    public static byte[] decodeHexDump(CharSequence charSequence, int i, int i2) {
        return StringUtil.decodeHexDump(charSequence, i, i2);
    }

    public static boolean ensureWritableSuccess(int i) {
        return i == 0 || i == 2;
    }

    public static int hashCode(ByteBuf byteBuf) {
        int i = byteBuf.readableBytes();
        int i2 = i >>> 2;
        int iSwapInt = 1;
        int i3 = byteBuf.readerIndex();
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            while (i2 > 0) {
                iSwapInt = byteBuf.getInt(i3) + (iSwapInt * 31);
                i3 += 4;
                i2--;
            }
        } else {
            while (i2 > 0) {
                iSwapInt = swapInt(byteBuf.getInt(i3)) + (iSwapInt * 31);
                i3 += 4;
                i2--;
            }
        }
        for (int i4 = i & 3; i4 > 0; i4--) {
            int i5 = i3;
            i3++;
            iSwapInt = byteBuf.getByte(i5) + (iSwapInt * 31);
        }
        if (iSwapInt == 0) {
            iSwapInt = 1;
        }
        return iSwapInt;
    }

    public static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i = (byteBuf2.readableBytes() - byteBuf.readableBytes()) + 1;
        for (int i2 = 0; i2 < i; i2++) {
            if (equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex() + i2, byteBuf.readableBytes())) {
                return byteBuf2.readerIndex() + i2;
            }
        }
        return -1;
    }

    public static boolean equals(ByteBuf byteBuf, int i, ByteBuf byteBuf2, int i2, int i3) {
        if (i < 0 || i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("All indexes and lengths must be non-negative");
        }
        if (byteBuf.writerIndex() - i3 < i || byteBuf2.writerIndex() - i3 < i2) {
            return false;
        }
        int i4 = i3 >>> 3;
        if (byteBuf.order() == byteBuf2.order()) {
            while (i4 > 0) {
                if (byteBuf.getLong(i) != byteBuf2.getLong(i2)) {
                    return false;
                }
                i += 8;
                i2 += 8;
                i4--;
            }
        } else {
            while (i4 > 0) {
                if (byteBuf.getLong(i) != swapLong(byteBuf2.getLong(i2))) {
                    return false;
                }
                i += 8;
                i2 += 8;
                i4--;
            }
        }
        for (int i5 = i3 & 7; i5 > 0; i5--) {
            if (byteBuf.getByte(i) != byteBuf2.getByte(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static boolean equals(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i = byteBuf.readableBytes();
        if (i != byteBuf2.readableBytes()) {
            return false;
        }
        return equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex(), i);
    }

    public static int compare(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i = byteBuf.readableBytes();
        int i2 = byteBuf2.readableBytes();
        int iMin = Math.min(i, i2);
        int i3 = iMin >>> 2;
        int i4 = iMin & 3;
        int i5 = byteBuf.readerIndex();
        int i6 = byteBuf2.readerIndex();
        if (i3 > 0) {
            boolean z = byteBuf.order() == ByteOrder.BIG_ENDIAN;
            int i7 = i3 << 2;
            long jCompareUintBigEndian = byteBuf.order() == byteBuf2.order() ? z ? compareUintBigEndian(byteBuf, byteBuf2, i5, i6, i7) : compareUintLittleEndian(byteBuf, byteBuf2, i5, i6, i7) : z ? compareUintBigEndianA(byteBuf, byteBuf2, i5, i6, i7) : compareUintBigEndianB(byteBuf, byteBuf2, i5, i6, i7);
            if (jCompareUintBigEndian != 0) {
                return (int) Math.min(2147483647L, Math.max(-2147483648L, jCompareUintBigEndian));
            }
            i5 += i7;
            i6 += i7;
        }
        int i8 = i5 + i4;
        while (i5 < i8) {
            int unsignedByte = byteBuf.getUnsignedByte(i5) - byteBuf2.getUnsignedByte(i6);
            if (unsignedByte != 0) {
                return unsignedByte;
            }
            i5++;
            i6++;
        }
        return i - i2;
    }

    private static long compareUintBigEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i, int i2, int i3) {
        int i4 = i + i3;
        while (i < i4) {
            long unsignedInt = byteBuf.getUnsignedInt(i) - byteBuf2.getUnsignedInt(i2);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i += 4;
            i2 += 4;
        }
        return 0L;
    }

    private static long compareUintLittleEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i, int i2, int i3) {
        int i4 = i + i3;
        while (i < i4) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i) - byteBuf2.getUnsignedIntLE(i2);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i += 4;
            i2 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianA(ByteBuf byteBuf, ByteBuf byteBuf2, int i, int i2, int i3) {
        int i4 = i + i3;
        while (i < i4) {
            long unsignedInt = byteBuf.getUnsignedInt(i) - byteBuf2.getUnsignedIntLE(i2);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i += 4;
            i2 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianB(ByteBuf byteBuf, ByteBuf byteBuf2, int i, int i2, int i3) {
        int i4 = i + i3;
        while (i < i4) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i) - byteBuf2.getUnsignedInt(i2);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i += 4;
            i2 += 4;
        }
        return 0L;
    }

    public static int indexOf(ByteBuf byteBuf, int i, int i2, byte b) {
        return i <= i2 ? firstIndexOf(byteBuf, i, i2, b) : lastIndexOf(byteBuf, i, i2, b);
    }

    public static short swapShort(short s) {
        return Short.reverseBytes(s);
    }

    public static int swapMedium(int i) {
        int i2 = ((i << 16) & 16711680) | (i & 65280) | ((i >>> 16) & 255);
        int i3 = i2;
        if ((i2 & 8388608) != 0) {
            i3 |= -16777216;
        }
        return i3;
    }

    public static int swapInt(int i) {
        return Integer.reverseBytes(i);
    }

    public static long swapLong(long j) {
        return Long.reverseBytes(j);
    }

    public static ByteBuf writeShortBE(ByteBuf byteBuf, int i) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeShort(i) : byteBuf.writeShortLE(i);
    }

    public static ByteBuf setShortBE(ByteBuf byteBuf, int i, int i2) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.setShort(i, i2) : byteBuf.setShortLE(i, i2);
    }

    public static ByteBuf writeMediumBE(ByteBuf byteBuf, int i) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeMedium(i) : byteBuf.writeMediumLE(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.netty.buffer.ByteBuf, java.lang.Throwable] */
    public static ByteBuf readBytes(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, int i) {
        ?? Buffer = byteBufAllocator.buffer(i);
        try {
            byteBuf.readBytes((ByteBuf) Buffer);
            return Buffer;
        } catch (Throwable th) {
            th.release();
            throw Buffer;
        }
    }

    private static int firstIndexOf(ByteBuf byteBuf, int i, int i2, byte b) {
        int iMax = Math.max(i, 0);
        if (iMax >= i2 || byteBuf.capacity() == 0) {
            return -1;
        }
        return byteBuf.forEachByte(iMax, i2 - iMax, new ByteProcessor.IndexOfProcessor(b));
    }

    private static int lastIndexOf(ByteBuf byteBuf, int i, int i2, byte b) {
        int iCapacity = byteBuf.capacity();
        int iMin = Math.min(i, iCapacity);
        if (iMin < 0 || iCapacity == 0) {
            return -1;
        }
        return byteBuf.forEachByteDesc(i2, iMin - i2, new ByteProcessor.IndexOfProcessor(b));
    }

    public static ByteBuf writeUtf8(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(utf8MaxBytes(charSequence));
        writeUtf8(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    public static int writeUtf8(ByteBuf byteBuf, CharSequence charSequence) {
        return reserveAndWriteUtf8(byteBuf, charSequence, utf8MaxBytes(charSequence));
    }

    public static int reserveAndWriteUtf8(ByteBuf byteBuf, CharSequence charSequence, int i) {
        while (true) {
            if (!(byteBuf instanceof WrappedCompositeByteBuf)) {
                if (byteBuf instanceof AbstractByteBuf) {
                    AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
                    abstractByteBuf.ensureWritable0(i);
                    int iWriteUtf8 = writeUtf8(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, charSequence.length());
                    abstractByteBuf.writerIndex += iWriteUtf8;
                    return iWriteUtf8;
                }
                if (!(byteBuf instanceof WrappedByteBuf)) {
                    byte[] bytes = charSequence.toString().getBytes(CharsetUtil.UTF_8);
                    byteBuf.writeBytes(bytes);
                    return bytes.length;
                }
            }
            byteBuf = byteBuf.unwrap();
        }
    }

    public static int writeUtf8(AbstractByteBuf abstractByteBuf, int i, CharSequence charSequence, int i2) {
        int i3;
        int iWriteUtf8Surrogate;
        int i4 = 0;
        int i5 = i;
        while (true) {
            i3 = i5;
            if (i4 >= i2) {
                break;
            }
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt < 128) {
                iWriteUtf8Surrogate = i3 + 1;
                abstractByteBuf._setByte(i3, (byte) cCharAt);
            } else if (cCharAt < 2048) {
                int i6 = i3 + 1;
                abstractByteBuf._setByte(i3, (byte) ((cCharAt >> 6) | 192));
                iWriteUtf8Surrogate = i6 + 1;
                abstractByteBuf._setByte(i6, (byte) ((cCharAt & WRITE_UTF_UNKNOWN) | 128));
            } else if (!StringUtil.isSurrogate(cCharAt)) {
                int i7 = i3 + 1;
                abstractByteBuf._setByte(i3, (byte) ((cCharAt >> '\f') | 224));
                int i8 = i7 + 1;
                abstractByteBuf._setByte(i7, (byte) (((cCharAt >> 6) & WRITE_UTF_UNKNOWN) | 128));
                abstractByteBuf._setByte(i8, (byte) ((cCharAt & WRITE_UTF_UNKNOWN) | 128));
                iWriteUtf8Surrogate = i8 + 1;
            } else if (Character.isHighSurrogate(cCharAt)) {
                int i9 = i4 + 1;
                i4 = i9;
                try {
                    iWriteUtf8Surrogate = writeUtf8Surrogate(abstractByteBuf, i3, cCharAt, charSequence.charAt(i9));
                } catch (IndexOutOfBoundsException unused) {
                    abstractByteBuf._setByte(i3, WRITE_UTF_UNKNOWN);
                    i3++;
                }
            } else {
                iWriteUtf8Surrogate = i3 + 1;
                abstractByteBuf._setByte(i3, WRITE_UTF_UNKNOWN);
            }
            i4++;
            i5 = iWriteUtf8Surrogate;
        }
        return i3 - i;
    }

    private static int writeUtf8Surrogate(AbstractByteBuf abstractByteBuf, int i, char c, char c2) {
        if (!Character.isLowSurrogate(c2)) {
            int i2 = i + 1;
            abstractByteBuf._setByte(i, WRITE_UTF_UNKNOWN);
            int i3 = i2 + 1;
            if (Character.isHighSurrogate(c2)) {
                c2 = WRITE_UTF_UNKNOWN;
            }
            abstractByteBuf._setByte(i2, c2);
            return i3;
        }
        int codePoint = Character.toCodePoint(c, c2);
        int i4 = i + 1;
        abstractByteBuf._setByte(i, (byte) ((codePoint >> 18) | 240));
        int i5 = i4 + 1;
        abstractByteBuf._setByte(i4, (byte) (((codePoint >> 12) & WRITE_UTF_UNKNOWN) | 128));
        int i6 = i5 + 1;
        abstractByteBuf._setByte(i5, (byte) (((codePoint >> 6) & WRITE_UTF_UNKNOWN) | 128));
        int i7 = i6 + 1;
        abstractByteBuf._setByte(i6, (byte) ((codePoint & WRITE_UTF_UNKNOWN) | 128));
        return i7;
    }

    public static int utf8MaxBytes(int i) {
        return i * MAX_BYTES_PER_CHAR_UTF8;
    }

    public static int utf8MaxBytes(CharSequence charSequence) {
        return utf8MaxBytes(charSequence.length());
    }

    public static int utf8Bytes(CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            return charSequence.length();
        }
        int length = charSequence.length();
        int iUtf8Bytes = 0;
        while (iUtf8Bytes < length && charSequence.charAt(iUtf8Bytes) < 128) {
            iUtf8Bytes++;
        }
        if (iUtf8Bytes < length) {
            iUtf8Bytes += utf8Bytes(charSequence, iUtf8Bytes, length);
        }
        return iUtf8Bytes;
    }

    private static int utf8Bytes(CharSequence charSequence, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i3 = ((127 - cCharAt) >>> 31) + 1 + i3;
            } else if (!StringUtil.isSurrogate(cCharAt)) {
                i3 += 3;
            } else if (Character.isHighSurrogate(cCharAt)) {
                int i4 = i + 1;
                i = i4;
                try {
                    i3 = !Character.isLowSurrogate(charSequence.charAt(i4)) ? i3 + 2 : i3 + 4;
                } catch (IndexOutOfBoundsException unused) {
                    i3++;
                }
            } else {
                i3++;
            }
            i++;
        }
        return i3;
    }

    public static ByteBuf writeAscii(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(charSequence.length());
        writeAscii(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    public static int writeAscii(ByteBuf byteBuf, CharSequence charSequence) {
        int length = charSequence.length();
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            byteBuf.writeBytes(asciiString.array(), asciiString.arrayOffset(), length);
            return length;
        }
        while (true) {
            if (!(byteBuf instanceof WrappedCompositeByteBuf)) {
                if (byteBuf instanceof AbstractByteBuf) {
                    AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
                    abstractByteBuf.ensureWritable0(length);
                    int iWriteAscii = writeAscii(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, length);
                    abstractByteBuf.writerIndex += iWriteAscii;
                    return iWriteAscii;
                }
                if (!(byteBuf instanceof WrappedByteBuf)) {
                    byte[] bytes = charSequence.toString().getBytes(CharsetUtil.US_ASCII);
                    byteBuf.writeBytes(bytes);
                    return bytes.length;
                }
            }
            byteBuf = byteBuf.unwrap();
        }
    }

    public static int writeAscii(AbstractByteBuf abstractByteBuf, int i, CharSequence charSequence, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i;
            i++;
            abstractByteBuf._setByte(i4, AsciiString.c2b(charSequence.charAt(i3)));
        }
        return i2;
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, 0);
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset, int i) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, i);
    }

    public static ByteBuf encodeString0(ByteBufAllocator byteBufAllocator, boolean z, CharBuffer charBuffer, Charset charset, int i) {
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        int iRemaining = ((int) (charBuffer.remaining() * charsetEncoderEncoder.maxBytesPerChar())) + i;
        ByteBuf byteBufHeapBuffer = z ? byteBufAllocator.heapBuffer(iRemaining) : byteBufAllocator.buffer(iRemaining);
        try {
            try {
                ByteBuf byteBuf = byteBufHeapBuffer;
                ByteBuffer byteBufferInternalNioBuffer = byteBuf.internalNioBuffer(byteBuf.readerIndex(), iRemaining);
                int iPosition = byteBufferInternalNioBuffer.position();
                CoderResult coderResultEncode = charsetEncoderEncoder.encode(charBuffer, byteBufferInternalNioBuffer, true);
                if (!coderResultEncode.isUnderflow()) {
                    coderResultEncode.throwException();
                }
                CoderResult coderResultFlush = charsetEncoderEncoder.flush(byteBufferInternalNioBuffer);
                if (!coderResultFlush.isUnderflow()) {
                    coderResultFlush.throwException();
                }
                ByteBuf byteBuf2 = byteBufHeapBuffer;
                byteBuf2.writerIndex((byteBuf2.writerIndex() + byteBufferInternalNioBuffer.position()) - iPosition);
                return byteBuf2;
            } catch (CharacterCodingException e) {
                throw new IllegalStateException(e);
            }
        } catch (Throwable th) {
            byteBufHeapBuffer.release();
            throw th;
        }
    }

    public static String decodeString(ByteBuf byteBuf, int i, int i2, Charset charset) {
        byte[] bArrThreadLocalTempArray;
        int iArrayOffset;
        if (i2 == 0) {
            return "";
        }
        if (byteBuf.hasArray()) {
            bArrThreadLocalTempArray = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i;
        } else {
            bArrThreadLocalTempArray = threadLocalTempArray(i2);
            byteBuf.getBytes(i, bArrThreadLocalTempArray, 0, i2);
            iArrayOffset = 0;
        }
        return CharsetUtil.US_ASCII.equals(charset) ? new String(bArrThreadLocalTempArray, 0, iArrayOffset, i2) : new String(bArrThreadLocalTempArray, iArrayOffset, i2, charset);
    }

    public static ByteBuf threadLocalDirectBuffer() {
        if (THREAD_LOCAL_BUFFER_SIZE <= 0) {
            return null;
        }
        return PlatformDependent.hasUnsafe() ? ThreadLocalUnsafeDirectByteBuf.newInstance() : ThreadLocalDirectByteBuf.newInstance();
    }

    public static byte[] getBytes(ByteBuf byteBuf) {
        return getBytes(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i, int i2) {
        return getBytes(byteBuf, i, i2, true);
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i, int i2, boolean z) {
        int iCapacity = byteBuf.capacity();
        if (MathUtil.isOutOfBounds(i, i2, iCapacity)) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= start + length(", i2, ") <= buf.capacity(").append(iCapacity).append(')').toString());
        }
        if (!byteBuf.hasArray()) {
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i2);
            byteBuf.getBytes(i, bArrAllocateUninitializedArray);
            return bArrAllocateUninitializedArray;
        }
        if (!z && i == 0 && i2 == iCapacity) {
            return byteBuf.array();
        }
        int iArrayOffset = byteBuf.arrayOffset() + i;
        return Arrays.copyOfRange(byteBuf.array(), iArrayOffset, iArrayOffset + i2);
    }

    public static void copy(AsciiString asciiString, ByteBuf byteBuf) {
        copy(asciiString, 0, byteBuf, asciiString.length());
    }

    public static void copy(AsciiString asciiString, int i, ByteBuf byteBuf, int i2) {
        if (MathUtil.isOutOfBounds(i, i2, asciiString.length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= srcIdx(", i, ") <= srcIdx + length(", i2, ") <= srcLen(").append(asciiString.length()).append(')').toString());
        }
        ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).writeBytes(asciiString.array(), asciiString.arrayOffset() + i, i2);
    }

    public static String prettyHexDump(ByteBuf byteBuf) {
        return prettyHexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static String prettyHexDump(ByteBuf byteBuf, int i, int i2) {
        return HexUtil.prettyHexDump(byteBuf, i, i2);
    }

    public static void appendPrettyHexDump(StringBuilder sb, ByteBuf byteBuf) {
        appendPrettyHexDump(sb, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static void appendPrettyHexDump(StringBuilder sb, ByteBuf byteBuf, int i, int i2) {
        HexUtil.appendPrettyHexDump(sb, byteBuf, i, i2);
    }

    public static boolean isText(ByteBuf byteBuf, Charset charset) {
        return isText(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), charset);
    }

    public static boolean isText(ByteBuf byteBuf, int i, int i2, Charset charset) throws CharacterCodingException {
        ObjectUtil.checkNotNull(byteBuf, "buf");
        ObjectUtil.checkNotNull(charset, "charset");
        int i3 = byteBuf.readableBytes() + byteBuf.readerIndex();
        if (i < 0 || i2 < 0 || i > i3 - i2) {
            throw new IndexOutOfBoundsException("index: " + i + " length: " + i2);
        }
        if (charset.equals(CharsetUtil.UTF_8)) {
            return isUtf8(byteBuf, i, i2);
        }
        if (charset.equals(CharsetUtil.US_ASCII)) {
            return isAscii(byteBuf, i, i2);
        }
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CharsetDecoder charsetDecoderDecoder = CharsetUtil.decoder(charset, codingErrorAction, codingErrorAction);
        try {
            if (byteBuf.nioBufferCount() == 1) {
                charsetDecoderDecoder.decode(byteBuf.nioBuffer(i, i2));
                return true;
            }
            ByteBuf byteBufHeapBuffer = byteBuf.alloc().heapBuffer(i2);
            try {
                byteBufHeapBuffer.writeBytes(byteBuf, i, i2);
                charsetDecoderDecoder.decode(byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), i2));
                return true;
            } finally {
                byteBufHeapBuffer.release();
            }
        } catch (CharacterCodingException unused) {
            return false;
        }
    }

    private static boolean isAscii(ByteBuf byteBuf, int i, int i2) {
        return byteBuf.forEachByte(i, i2, FIND_NON_ASCII) == -1;
    }

    private static boolean isUtf8(ByteBuf byteBuf, int i, int i2) {
        int i3;
        int i4 = i + i2;
        while (i < i4) {
            int i5 = i;
            i = i5 + 1;
            byte b = byteBuf.getByte(i5);
            if ((b & 128) != 0) {
                if ((b & 224) == 192) {
                    if (i >= i4) {
                        return false;
                    }
                    i++;
                    if ((byteBuf.getByte(i) & 192) != 128 || (b & 255) < 194) {
                        return false;
                    }
                } else if ((b & 240) == 224) {
                    if (i > i4 - 2) {
                        return false;
                    }
                    int i6 = i + 1;
                    byte b2 = byteBuf.getByte(i);
                    i = i6 + 1;
                    byte b3 = byteBuf.getByte(i6);
                    if ((b2 & 192) != 128 || (b3 & 192) != 128) {
                        return false;
                    }
                    int i7 = b & 15;
                    if (i7 == 0 && (b2 & 255) < 160) {
                        return false;
                    }
                    if (i7 == 13 && (b2 & 255) > 159) {
                        return false;
                    }
                } else {
                    if ((b & 248) != 240 || i > i4 - 3) {
                        return false;
                    }
                    int i8 = i + 1;
                    byte b4 = byteBuf.getByte(i);
                    int i9 = i8 + 1;
                    byte b5 = byteBuf.getByte(i8);
                    i = i9 + 1;
                    byte b6 = byteBuf.getByte(i9);
                    if ((b4 & 192) != 128 || (b5 & 192) != 128 || (b6 & 192) != 128 || (i3 = b & 255) > 244) {
                        return false;
                    }
                    if (i3 == 240 && (b4 & 255) < 144) {
                        return false;
                    }
                    if (i3 == 244 && (b4 & 255) > 143) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted, java.lang.Throwable] */
    public static void readBytes(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i, int i2, OutputStream outputStream) throws IOException {
        if (byteBuffer.hasArray()) {
            outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
            return;
        }
        int iMin = Math.min(i2, 8192);
        byteBuffer.clear().position(i);
        if (i2 <= 1024 || !byteBufAllocator.isDirectBufferPooled()) {
            getBytes(byteBuffer, threadLocalTempArray(iMin), 0, iMin, outputStream, i2);
            return;
        }
        ?? HeapBuffer = byteBufAllocator.heapBuffer(iMin);
        try {
            getBytes(byteBuffer, HeapBuffer.array(), HeapBuffer.arrayOffset(), iMin, outputStream, i2);
            HeapBuffer.release();
        } catch (Throwable th) {
            th.release();
            throw HeapBuffer;
        }
    }

    private static void getBytes(ByteBuffer byteBuffer, byte[] bArr, int i, int i2, OutputStream outputStream, int i3) throws IOException {
        int i4;
        do {
            int iMin = Math.min(i2, i3);
            byteBuffer.get(bArr, i, iMin);
            outputStream.write(bArr, i, iMin);
            i4 = i3 - iMin;
            i3 = i4;
        } while (i4 > 0);
    }

    private ByteBufUtil() {
    }

    static {
        ByteBufAllocator byteBufAllocator;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) ByteBufUtil.class);
        logger = internalLoggerFactory;
        BYTE_ARRAYS = new FastThreadLocal<byte[]>() { // from class: io.netty.buffer.ByteBufUtil.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.concurrent.FastThreadLocal
            public byte[] initialValue() {
                return PlatformDependent.allocateUninitializedArray(1024);
            }
        };
        MAX_BYTES_PER_CHAR_UTF8 = (int) CharsetUtil.encoder(CharsetUtil.UTF_8).maxBytesPerChar();
        String strTrim = SystemPropertyUtil.get("io.netty.allocator.type", PlatformDependent.isAndroid() ? "unpooled" : "pooled").toLowerCase(Locale.US).trim();
        if ("unpooled".equals(strTrim)) {
            byteBufAllocator = UnpooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else if ("pooled".equals(strTrim)) {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: pooled (unknown: {})", strTrim);
        }
        DEFAULT_ALLOCATOR = byteBufAllocator;
        int i = SystemPropertyUtil.getInt("io.netty.threadLocalDirectBufferSize", 0);
        THREAD_LOCAL_BUFFER_SIZE = i;
        internalLoggerFactory.debug("-Dio.netty.threadLocalDirectBufferSize: {}", Integer.valueOf(i));
        int i2 = SystemPropertyUtil.getInt("io.netty.maxThreadLocalCharBufferSize", 16384);
        MAX_CHAR_BUFFER_SIZE = i2;
        internalLoggerFactory.debug("-Dio.netty.maxThreadLocalCharBufferSize: {}", Integer.valueOf(i2));
        FIND_NON_ASCII = new ByteProcessor() { // from class: io.netty.buffer.ByteBufUtil.2
            @Override // io.netty.util.ByteProcessor
            public boolean process(byte b) {
                return b >= 0;
            }
        };
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/buffer/ByteBufUtil$HexUtil.class */
    public static final class HexUtil {
        private static final char[] BYTE2CHAR = new char[256];
        private static final char[] HEXDUMP_TABLE = new char[1024];
        private static final String[] HEXPADDING = new String[16];
        private static final String[] HEXDUMP_ROWPREFIXES = new String[ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD];
        private static final String[] BYTE2HEX = new String[256];
        private static final String[] BYTEPADDING = new String[16];

        private HexUtil() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(ByteBuf byteBuf, int i, int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException(m.a("length: ", i2));
            }
            if (i2 == 0) {
                return "";
            }
            int i3 = i + i2;
            char[] cArr = new char[i2 << 1];
            int i4 = 0;
            while (i < i3) {
                System.arraycopy(HEXDUMP_TABLE, byteBuf.getUnsignedByte(i) << 1, cArr, i4, 2);
                i++;
                i4 += 2;
            }
            return new String(cArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String prettyHexDump(ByteBuf byteBuf, int i, int i2) {
            if (i2 == 0) {
                return "";
            }
            StringBuilder sb = new StringBuilder(((i2 / 16) + (i2 % 15 == 0 ? 0 : 1) + 4) * 80);
            appendPrettyHexDump(sb, byteBuf, i, i2);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void appendPrettyHexDump(StringBuilder sb, ByteBuf byteBuf, int i, int i2) {
            if (MathUtil.isOutOfBounds(i, i2, byteBuf.capacity())) {
                throw new IndexOutOfBoundsException(j.a("expected: 0 <= offset(", i, ") <= offset + length(", i2, ") <= buf.capacity(").append(byteBuf.capacity()).append(')').toString());
            }
            if (i2 == 0) {
                return;
            }
            StringBuilder sbA = p0.a("         +-------------------------------------------------+");
            String str = StringUtil.NEWLINE;
            sb.append(sbA.append(str).append("         |  0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f |").append(str).append("+--------+-------------------------------------------------+----------------+").toString());
            int i3 = i2 >>> 4;
            int i4 = i2 & 15;
            for (int i5 = 0; i5 < i3; i5++) {
                int i6 = i5;
                int i7 = (i6 << 4) + i;
                int i8 = i7;
                appendHexDumpRowPrefix(sb, i6, i7);
                int i9 = i8 + 16;
                for (int i10 = i8; i10 < i9; i10++) {
                    sb.append(BYTE2HEX[byteBuf.getUnsignedByte(i10)]);
                }
                sb.append(" |");
                while (i8 < i9) {
                    sb.append(BYTE2CHAR[byteBuf.getUnsignedByte(i8)]);
                    i8++;
                }
                sb.append('|');
            }
            if (i4 != 0) {
                int i11 = (i3 << 4) + i;
                int i12 = i11;
                appendHexDumpRowPrefix(sb, i3, i12);
                int i13 = i11 + i4;
                for (int i14 = i12; i14 < i13; i14++) {
                    sb.append(BYTE2HEX[byteBuf.getUnsignedByte(i14)]);
                }
                sb.append(HEXPADDING[i4]);
                sb.append(" |");
                while (i12 < i13) {
                    sb.append(BYTE2CHAR[byteBuf.getUnsignedByte(i12)]);
                    i12++;
                }
                sb.append(BYTEPADDING[i4]);
                sb.append('|');
            }
            sb.append(StringUtil.NEWLINE + "+--------+-------------------------------------------------+----------------+");
        }

        private static void appendHexDumpRowPrefix(StringBuilder sb, int i, int i2) {
            String[] strArr = HEXDUMP_ROWPREFIXES;
            if (i < strArr.length) {
                sb.append(strArr[i]);
                return;
            }
            sb.append(StringUtil.NEWLINE);
            sb.append(Long.toHexString((i2 & 4294967295L) | 4294967296L));
            sb.setCharAt(sb.length() - 9, '|');
            sb.append('|');
        }

        static {
            char[] charArray = "0123456789abcdef".toCharArray();
            for (int i = 0; i < 256; i++) {
                char[] cArr = HEXDUMP_TABLE;
                int i2 = i;
                int i3 = i2 << 1;
                cArr[i3] = charArray[(i2 >>> 4) & 15];
                cArr[i3 + 1] = charArray[i & 15];
            }
            int i4 = 0;
            while (true) {
                int i5 = i4;
                String[] strArr = HEXPADDING;
                if (i5 >= strArr.length) {
                    break;
                }
                int length = strArr.length - i4;
                StringBuilder sb = new StringBuilder(length * 3);
                for (int i6 = 0; i6 < length; i6++) {
                    sb.append("   ");
                }
                HEXPADDING[i4] = sb.toString();
                i4++;
            }
            int i7 = 0;
            while (true) {
                int i8 = i7;
                String[] strArr2 = HEXDUMP_ROWPREFIXES;
                if (i8 >= strArr2.length) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(StringUtil.NEWLINE);
                sb2.append(Long.toHexString(((i7 << 4) & 4294967295L) | 4294967296L));
                sb2.setCharAt(sb2.length() - 9, '|');
                sb2.append('|');
                strArr2[i7] = sb2.toString();
                i7++;
            }
            int i9 = 0;
            while (true) {
                int i10 = i9;
                String[] strArr3 = BYTE2HEX;
                if (i10 >= strArr3.length) {
                    break;
                }
                strArr3[i9] = ' ' + StringUtil.byteToHexStringPadded(i9);
                i9++;
            }
            int i11 = 0;
            while (true) {
                int i12 = i11;
                String[] strArr4 = BYTEPADDING;
                if (i12 >= strArr4.length) {
                    break;
                }
                int length2 = strArr4.length - i11;
                StringBuilder sb3 = new StringBuilder(length2);
                for (int i13 = 0; i13 < length2; i13++) {
                    sb3.append(' ');
                }
                BYTEPADDING[i11] = sb3.toString();
                i11++;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14;
                char[] cArr2 = BYTE2CHAR;
                if (i15 >= cArr2.length) {
                    return;
                }
                if (i14 <= 31 || i14 >= 127) {
                    cArr2[i14] = '.';
                } else {
                    cArr2[i14] = (char) i14;
                }
                i14++;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(byte[] bArr, int i, int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException(m.a("length: ", i2));
            }
            if (i2 == 0) {
                return "";
            }
            int i3 = i + i2;
            char[] cArr = new char[i2 << 1];
            int i4 = 0;
            while (i < i3) {
                System.arraycopy(HEXDUMP_TABLE, (bArr[i] & 255) << 1, cArr, i4, 2);
                i++;
                i4 += 2;
            }
            return new String(cArr);
        }
    }

    public static void copy(AsciiString asciiString, int i, ByteBuf byteBuf, int i2, int i3) {
        if (MathUtil.isOutOfBounds(i, i3, asciiString.length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= srcIdx(", i, ") <= srcIdx + length(", i3, ") <= srcLen(").append(asciiString.length()).append(')').toString());
        }
        ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).setBytes(i2, asciiString.array(), asciiString.arrayOffset() + i, i3);
    }
}
