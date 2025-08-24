package io.netty.handler.codec.base64;

import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/base64/Base64.class */
public final class Base64 {
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte EQUALS_SIGN = 61;
    private static final byte NEW_LINE = 10;
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte EQUALS_SIGN_ENC = -1;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/base64/Base64$Decoder.class */
    public static final class Decoder implements ByteProcessor {
        private final byte[] b4;
        private int b4Posn;
        private byte sbiCrop;
        private byte sbiDecode;
        private byte[] decodabet;
        private int outBuffPosn;
        private ByteBuf dest;

        private Decoder() {
            this.b4 = new byte[4];
        }

        private static int decode4to3(byte[] bArr, ByteBuf byteBuf, int i, byte[] bArr2) {
            int i2;
            int i3;
            byte b = bArr[0];
            byte b2 = bArr[1];
            byte b3 = bArr[2];
            if (b3 == Base64.EQUALS_SIGN) {
                try {
                    byteBuf.setByte(i, ((bArr2[b] & 255) << 2) | ((bArr2[b2] & 255) >>> 4));
                    return 1;
                } catch (IndexOutOfBoundsException unused) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            byte b4 = bArr[3];
            if (b4 == Base64.EQUALS_SIGN) {
                byte b5 = bArr2[b2];
                try {
                    if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                        i3 = ((((bArr2[b] & 63) << 2) | ((b5 & 240) >> 4)) << 8) | ((b5 & 15) << 4) | ((bArr2[b3] & 252) >>> 2);
                    } else {
                        i3 = ((bArr2[b] & 63) << 2) | ((b5 & 240) >> 4) | ((((b5 & 15) << 4) | ((bArr2[b3] & 252) >>> 2)) << 8);
                    }
                    byteBuf.setShort(i, i3);
                    return 2;
                } catch (IndexOutOfBoundsException unused2) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            try {
                if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                    i2 = ((bArr2[b] & 63) << 18) | ((bArr2[b2] & 255) << 12) | ((bArr2[b3] & 255) << 6) | (bArr2[b4] & 255);
                } else {
                    byte b6 = bArr2[b2];
                    byte b7 = bArr2[b3];
                    i2 = ((bArr2[b] & 63) << 2) | ((b6 & 15) << 12) | ((b6 & 240) >>> 4) | ((b7 & 3) << 22) | ((b7 & 252) << 6) | ((bArr2[b4] & 255) << 16);
                }
                byteBuf.setMedium(i, i2);
                return 3;
            } catch (IndexOutOfBoundsException unused3) {
                throw new IllegalArgumentException("not encoded in Base64");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.codec.base64.Base64$Decoder] */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.buffer.ByteBuf] */
        public ByteBuf decode(ByteBuf byteBuf, int i, int i2, ByteBufAllocator byteBufAllocator, Base64Dialect base64Dialect) {
            ?? Slice = this;
            this.dest = byteBufAllocator.buffer(Base64.decodedBufferSize(i2)).order(byteBuf.order());
            this.decodabet = Base64.decodabet(base64Dialect);
            try {
                byteBuf.forEachByte(i, i2, this);
                Slice = Slice.dest.slice(0, this.outBuffPosn);
                return Slice;
            } catch (Throwable th) {
                th.dest.release();
                PlatformDependent.throwException(Slice);
                return null;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b) {
            byte b2 = (byte) (b & Byte.MAX_VALUE);
            this.sbiCrop = b2;
            byte[] bArr = this.decodabet;
            byte b3 = bArr[b2];
            this.sbiDecode = b3;
            if (b3 < Base64.WHITE_SPACE_ENC) {
                throw new IllegalArgumentException(p0.a("invalid bad Base64 input character: ").append((int) ((short) (b & 255))).append(" (decimal)").toString());
            }
            if (b3 < -1) {
                return true;
            }
            byte[] bArr2 = this.b4;
            int i = this.b4Posn;
            int i2 = i + 1;
            this.b4Posn = i2;
            bArr2[i] = b2;
            if (i2 <= 3) {
                return true;
            }
            int i3 = this.outBuffPosn;
            this.outBuffPosn = i3 + decode4to3(bArr2, this.dest, i3, bArr);
            this.b4Posn = 0;
            return this.sbiCrop != Base64.EQUALS_SIGN;
        }
    }

    private static byte[] alphabet(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.alphabet;
        }
        throw new NullPointerException("dialect");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] decodabet(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.decodabet;
        }
        throw new NullPointerException("dialect");
    }

    private static boolean breakLines(Base64Dialect base64Dialect) {
        if (base64Dialect != null) {
            return base64Dialect.breakLinesByDefault;
        }
        throw new NullPointerException("dialect");
    }

    public static ByteBuf encode(ByteBuf byteBuf) {
        return encode(byteBuf, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        return encode(byteBuf, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z) {
        return encode(byteBuf, z, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z, Base64Dialect base64Dialect) {
        if (byteBuf == null) {
            throw new NullPointerException("src");
        }
        ByteBuf byteBufEncode = encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), z, base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufEncode;
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i, int i2) {
        return encode(byteBuf, i, i2, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i, int i2, Base64Dialect base64Dialect) {
        return encode(byteBuf, i, i2, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i, int i2, boolean z) {
        return encode(byteBuf, i, i2, z, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i, int i2, boolean z, Base64Dialect base64Dialect) {
        return encode(byteBuf, i, i2, z, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i, int i2, boolean z, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        if (byteBuf == null) {
            throw new NullPointerException("src");
        }
        if (base64Dialect == null) {
            throw new NullPointerException("dialect");
        }
        ByteBuf byteBufOrder = byteBufAllocator.buffer(encodedBufferSize(i2, z)).order(byteBuf.order());
        byte[] bArrAlphabet = alphabet(base64Dialect);
        int i3 = 0;
        int i4 = 0;
        int i5 = i2 - 2;
        int i6 = 0;
        while (i3 < i5) {
            encode3to4(byteBuf, i3 + i, 3, byteBufOrder, i4, bArrAlphabet);
            i6 += 4;
            if (z && i6 == MAX_LINE_LENGTH) {
                byteBufOrder.setByte(i4 + 4, 10);
                i4++;
                i6 = 0;
            }
            i3 += 3;
            i4 += 4;
        }
        if (i3 < i2) {
            encode3to4(byteBuf, i3 + i, i2 - i3, byteBufOrder, i4, bArrAlphabet);
            i4 += 4;
        }
        if (i4 > 1 && byteBufOrder.getByte(i4 - 1) == 10) {
            i4--;
        }
        return byteBufOrder.slice(0, i4);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    private static void encode3to4(ByteBuf byteBuf, int i, int i2, ByteBuf byteBuf2, int i3, byte[] bArr) {
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            encode3to4BigEndian(i2 != 1 ? i2 != 2 ? i2 <= 0 ? 0 : toIntBE(byteBuf.getMedium(i)) : toIntBE(byteBuf.getShort(i)) : toInt(byteBuf.getByte(i)), i2, byteBuf2, i3, bArr);
        } else {
            encode3to4LittleEndian(i2 != 1 ? i2 != 2 ? i2 <= 0 ? 0 : toIntLE(byteBuf.getMedium(i)) : toIntLE(byteBuf.getShort(i)) : toInt(byteBuf.getByte(i)), i2, byteBuf2, i3, bArr);
        }
    }

    public static int encodedBufferSize(int i, boolean z) {
        long j = (((i << 2) / 3) + 3) & (-4);
        if (z) {
            j = ((z ? 1L : 0L) / 76) + j;
        }
        if (j < 2147483647L) {
            return (int) j;
        }
        return Integer.MAX_VALUE;
    }

    private static int toInt(byte b) {
        return (b & 255) << 16;
    }

    private static int toIntBE(short s) {
        return ((s & 65280) << 8) | ((s & 255) << 8);
    }

    private static int toIntLE(short s) {
        return ((s & 255) << 16) | (s & 65280);
    }

    private static int toIntBE(int i) {
        return (i & 16711680) | (i & 65280) | (i & 255);
    }

    private static int toIntLE(int i) {
        return ((i & 255) << 16) | (i & 65280) | ((i & 16711680) >>> 16);
    }

    private static void encode3to4BigEndian(int i, int i2, ByteBuf byteBuf, int i3, byte[] bArr) {
        if (i2 == 1) {
            byteBuf.setInt(i3, (bArr[i >>> 18] << 24) | (bArr[(i >>> 12) & 63] << 16) | 15616 | EQUALS_SIGN);
        } else if (i2 == 2) {
            byteBuf.setInt(i3, (bArr[i >>> 18] << 24) | (bArr[(i >>> 12) & 63] << 16) | (bArr[(i >>> 6) & 63] << 8) | EQUALS_SIGN);
        } else {
            if (i2 != 3) {
                return;
            }
            byteBuf.setInt(i3, (bArr[i >>> 18] << 24) | (bArr[(i >>> 12) & 63] << 16) | (bArr[(i >>> 6) & 63] << 8) | bArr[i & 63]);
        }
    }

    private static void encode3to4LittleEndian(int i, int i2, ByteBuf byteBuf, int i3, byte[] bArr) {
        if (i2 == 1) {
            byteBuf.setInt(i3, bArr[i >>> 18] | (bArr[(i >>> 12) & 63] << 8) | 3997696 | 1023410176);
        } else if (i2 == 2) {
            byteBuf.setInt(i3, bArr[i >>> 18] | (bArr[(i >>> 12) & 63] << 8) | (bArr[(i >>> 6) & 63] << 16) | 1023410176);
        } else {
            if (i2 != 3) {
                return;
            }
            byteBuf.setInt(i3, bArr[i >>> 18] | (bArr[(i >>> 12) & 63] << 8) | (bArr[(i >>> 6) & 63] << 16) | (bArr[i & 63] << 24));
        }
    }

    public static ByteBuf decode(ByteBuf byteBuf) {
        return decode(byteBuf, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        if (byteBuf == null) {
            throw new NullPointerException("src");
        }
        ByteBuf byteBufDecode = decode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufDecode;
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i, int i2) {
        return decode(byteBuf, i, i2, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i, int i2, Base64Dialect base64Dialect) {
        return decode(byteBuf, i, i2, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i, int i2, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        if (byteBuf == null) {
            throw new NullPointerException("src");
        }
        if (base64Dialect != null) {
            return new Decoder().decode(byteBuf, i, i2, byteBufAllocator, base64Dialect);
        }
        throw new NullPointerException("dialect");
    }

    public static int decodedBufferSize(int i) {
        return i - (i >>> 2);
    }

    private Base64() {
    }
}
