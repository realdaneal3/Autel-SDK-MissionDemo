package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.base64.Base64Dialect;
import io.netty.util.NetUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/SslUtils.class */
final class SslUtils {
    public static final Set<String> TLSV13_CIPHERS = Collections.unmodifiableSet(new LinkedHashSet(Arrays.asList("TLS_AES_256_GCM_SHA384", "TLS_CHACHA20_POLY1305_SHA256", "TLS_AES_128_GCM_SHA256", "TLS_AES_128_CCM_8_SHA256", "TLS_AES_128_CCM_SHA256")));
    public static final String PROTOCOL_SSL_V2_HELLO = "SSLv2Hello";
    public static final String PROTOCOL_SSL_V2 = "SSLv2";
    public static final String PROTOCOL_SSL_V3 = "SSLv3";
    public static final String PROTOCOL_TLS_V1 = "TLSv1";
    public static final String PROTOCOL_TLS_V1_1 = "TLSv1.1";
    public static final String PROTOCOL_TLS_V1_2 = "TLSv1.2";
    public static final String PROTOCOL_TLS_V1_3 = "TLSv1.3";
    public static final String INVALID_CIPHER = "SSL_NULL_WITH_NULL_NULL";
    public static final int SSL_CONTENT_TYPE_CHANGE_CIPHER_SPEC = 20;
    public static final int SSL_CONTENT_TYPE_ALERT = 21;
    public static final int SSL_CONTENT_TYPE_HANDSHAKE = 22;
    public static final int SSL_CONTENT_TYPE_APPLICATION_DATA = 23;
    public static final int SSL_CONTENT_TYPE_EXTENSION_HEARTBEAT = 24;
    public static final int SSL_RECORD_HEADER_LENGTH = 5;
    public static final int NOT_ENOUGH_DATA = -1;
    public static final int NOT_ENCRYPTED = -2;
    public static final String[] DEFAULT_CIPHER_SUITES;
    public static final String[] DEFAULT_TLSV13_CIPHER_SUITES;
    public static final String[] TLSV13_CIPHER_SUITES;

    public static void addIfSupported(Set<String> set, List<String> list, String... strArr) {
        for (String str : strArr) {
            if (set.contains(str)) {
                list.add(str);
            }
        }
    }

    public static void useFallbackCiphersIfDefaultIsEmpty(List<String> list, Iterable<String> iterable) {
        if (list.isEmpty()) {
            for (String str : iterable) {
                if (!str.startsWith("SSL_") && !str.contains("_RC4_")) {
                    list.add(str);
                }
            }
        }
    }

    public static void useFallbackCiphersIfDefaultIsEmpty(List<String> list, String... strArr) {
        useFallbackCiphersIfDefaultIsEmpty(list, Arrays.asList(strArr));
    }

    public static SSLHandshakeException toSSLHandshakeException(Throwable th) {
        return th instanceof SSLHandshakeException ? (SSLHandshakeException) th : (SSLHandshakeException) new SSLHandshakeException(th.getMessage()).initCause(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[PHI: r6
  0x004d: PHI (r6v7 int) = (r6v0 int), (r6v8 int) binds: [B:9:0x003b, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getEncryptedPacketLength(io.netty.buffer.ByteBuf r4, int r5) {
        /*
            r0 = r4
            r1 = r5
            r2 = 0
            r6 = r2
            short r0 = r0.getUnsignedByte(r1)
            switch(r0) {
                case 20: goto L2d;
                case 21: goto L2d;
                case 22: goto L2d;
                case 23: goto L2d;
                case 24: goto L2d;
                default: goto L28;
            }
        L28:
            r0 = 0
            r7 = r0
            goto L2f
        L2d:
            r0 = 1
            r7 = r0
        L2f:
            r0 = r7
            if (r0 == 0) goto L4f
            r0 = r4
            r1 = r5
            r2 = 1
            int r1 = r1 + r2
            short r0 = r0.getUnsignedByte(r1)
            r1 = 3
            if (r0 != r1) goto L4d
            r0 = r4
            r1 = r5
            r2 = 3
            int r1 = r1 + r2
            int r0 = unsignedShortBE(r0, r1)
            r1 = 5
            int r0 = r0 + r1
            r1 = r0
            r6 = r1
            r1 = 5
            if (r0 > r1) goto L4f
        L4d:
            r0 = 0
            r7 = r0
        L4f:
            r0 = r7
            if (r0 != 0) goto La9
            r0 = r4
            r1 = r5
            short r0 = r0.getUnsignedByte(r1)
            r1 = 128(0x80, float:1.8E-43)
            r0 = r0 & r1
            if (r0 == 0) goto L64
            r0 = 2
            r6 = r0
            goto L66
        L64:
            r0 = 3
            r6 = r0
        L66:
            r0 = r4
            r1 = r5
            r2 = r6
            int r1 = r1 + r2
            r2 = 1
            int r1 = r1 + r2
            short r0 = r0.getUnsignedByte(r1)
            r1 = r0
            r7 = r1
            r1 = 2
            if (r0 == r1) goto L80
            r0 = r7
            r1 = 3
            if (r0 != r1) goto L7d
            goto L80
        L7d:
            r0 = -2
            return r0
        L80:
            r0 = r6
            r1 = 2
            if (r0 != r1) goto L94
            r0 = r4
            r1 = r5
            short r0 = shortBE(r0, r1)
            r1 = 32767(0x7fff, float:4.5916E-41)
            r0 = r0 & r1
            r1 = 2
            int r0 = r0 + r1
            r4 = r0
            goto La0
        L94:
            r0 = r4
            r1 = r5
            short r0 = shortBE(r0, r1)
            r1 = 16383(0x3fff, float:2.2957E-41)
            r0 = r0 & r1
            r1 = 3
            int r0 = r0 + r1
            r4 = r0
        La0:
            r0 = r4
            r1 = r6
            if (r0 > r1) goto La7
            r0 = -1
            return r0
        La7:
            r0 = r4
            r6 = r0
        La9:
            r0 = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.SslUtils.getEncryptedPacketLength(io.netty.buffer.ByteBuf, int):int");
    }

    private static int unsignedShortBE(ByteBuf byteBuf, int i) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.getUnsignedShort(i) : byteBuf.getUnsignedShortLE(i);
    }

    private static short shortBE(ByteBuf byteBuf, int i) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.getShort(i) : byteBuf.getShortLE(i);
    }

    private static short unsignedByte(byte b) {
        return (short) (b & 255);
    }

    private static int unsignedShortBE(ByteBuffer byteBuffer, int i) {
        return shortBE(byteBuffer, i) & 65535;
    }

    private static short shortBE(ByteBuffer byteBuffer, int i) {
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? byteBuffer.getShort(i) : ByteBufUtil.swapShort(byteBuffer.getShort(i));
    }

    public static int getEncryptedPacketLength(ByteBuffer[] byteBufferArr, int i) {
        ByteBuffer byteBuffer = byteBufferArr[i];
        if (byteBuffer.remaining() >= 5) {
            return getEncryptedPacketLength(byteBuffer);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        do {
            int i2 = i;
            i = i2 + 1;
            ByteBuffer byteBufferDuplicate = byteBufferArr[i2].duplicate();
            if (byteBufferDuplicate.remaining() > byteBufferAllocate.remaining()) {
                byteBufferDuplicate.limit(byteBufferAllocate.remaining() + byteBufferDuplicate.position());
            }
            byteBufferAllocate.put(byteBufferDuplicate);
        } while (byteBufferAllocate.hasRemaining());
        byteBufferAllocate.flip();
        return getEncryptedPacketLength(byteBufferAllocate);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058 A[PHI: r5
  0x0058: PHI (r5v7 int) = (r5v0 int), (r5v8 int) binds: [B:9:0x0046, B:11:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int getEncryptedPacketLength(java.nio.ByteBuffer r4) {
        /*
            r0 = r4
            r1 = r0
            r2 = 0
            r5 = r2
            int r1 = r1.position()
            r2 = r1
            r6 = r2
            byte r0 = r0.get(r1)
            short r0 = unsignedByte(r0)
            switch(r0) {
                case 20: goto L35;
                case 21: goto L35;
                case 22: goto L35;
                case 23: goto L35;
                case 24: goto L35;
                default: goto L30;
            }
        L30:
            r0 = 0
            r7 = r0
            goto L37
        L35:
            r0 = 1
            r7 = r0
        L37:
            r0 = r7
            if (r0 == 0) goto L5a
            r0 = r4
            r1 = r6
            r2 = 1
            int r1 = r1 + r2
            byte r0 = r0.get(r1)
            short r0 = unsignedByte(r0)
            r1 = 3
            if (r0 != r1) goto L58
            r0 = r4
            r1 = r6
            r2 = 3
            int r1 = r1 + r2
            int r0 = unsignedShortBE(r0, r1)
            r1 = 5
            int r0 = r0 + r1
            r1 = r0
            r5 = r1
            r1 = 5
            if (r0 > r1) goto L5a
        L58:
            r0 = 0
            r7 = r0
        L5a:
            r0 = r7
            if (r0 != 0) goto Lba
            r0 = r4
            r1 = r6
            byte r0 = r0.get(r1)
            short r0 = unsignedByte(r0)
            r1 = 128(0x80, float:1.8E-43)
            r0 = r0 & r1
            if (r0 == 0) goto L72
            r0 = 2
            r5 = r0
            goto L74
        L72:
            r0 = 3
            r5 = r0
        L74:
            r0 = r4
            r1 = r6
            r2 = r5
            int r1 = r1 + r2
            r2 = 1
            int r1 = r1 + r2
            byte r0 = r0.get(r1)
            short r0 = unsignedByte(r0)
            r1 = r0
            r7 = r1
            r1 = 2
            if (r0 == r1) goto L91
            r0 = r7
            r1 = 3
            if (r0 != r1) goto L8e
            goto L91
        L8e:
            r0 = -2
            return r0
        L91:
            r0 = r5
            r1 = 2
            if (r0 != r1) goto La5
            r0 = r4
            r1 = r6
            short r0 = shortBE(r0, r1)
            r1 = 32767(0x7fff, float:4.5916E-41)
            r0 = r0 & r1
            r1 = 2
            int r0 = r0 + r1
            r4 = r0
            goto Lb1
        La5:
            r0 = r4
            r1 = r6
            short r0 = shortBE(r0, r1)
            r1 = 16383(0x3fff, float:2.2957E-41)
            r0 = r0 & r1
            r1 = 3
            int r0 = r0 + r1
            r4 = r0
        Lb1:
            r0 = r4
            r1 = r5
            if (r0 > r1) goto Lb8
            r0 = -1
            return r0
        Lb8:
            r0 = r4
            r5 = r0
        Lba:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.SslUtils.getEncryptedPacketLength(java.nio.ByteBuffer):int");
    }

    public static void handleHandshakeFailure(ChannelHandlerContext channelHandlerContext, Throwable th, boolean z) {
        channelHandlerContext.flush();
        if (z) {
            channelHandlerContext.fireUserEventTriggered((Object) new SslHandshakeCompletionEvent(th));
        }
        channelHandlerContext.close();
    }

    public static void zeroout(ByteBuf byteBuf) {
        if (byteBuf.isReadOnly()) {
            return;
        }
        byteBuf.setZero(0, byteBuf.capacity());
    }

    public static void zerooutAndRelease(ByteBuf byteBuf) {
        zeroout(byteBuf);
        byteBuf.release();
    }

    public static ByteBuf toBase64(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf) {
        ByteBuf byteBufEncode = Base64.encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), true, Base64Dialect.STANDARD, byteBufAllocator);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufEncode;
    }

    public static boolean isValidHostNameForSNI(String str) {
        return (str == null || str.indexOf(46) <= 0 || str.endsWith(".") || NetUtil.isValidIpV4Address(str) || NetUtil.isValidIpV6Address(str)) ? false : true;
    }

    public static boolean isTLSv13Cipher(String str) {
        return TLSV13_CIPHERS.contains(str);
    }

    private SslUtils() {
    }

    static {
        String[] strArr = {"TLS_AES_128_GCM_SHA256", "TLS_AES_256_GCM_SHA384"};
        TLSV13_CIPHER_SUITES = strArr;
        if (PlatformDependent.javaVersion() >= 11) {
            DEFAULT_TLSV13_CIPHER_SUITES = strArr;
        } else {
            DEFAULT_TLSV13_CIPHER_SUITES = EmptyArrays.EMPTY_STRINGS;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        arrayList.add("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        arrayList.add("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        arrayList.add("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        arrayList.add("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        arrayList.add("TLS_RSA_WITH_AES_128_GCM_SHA256");
        arrayList.add("TLS_RSA_WITH_AES_128_CBC_SHA");
        arrayList.add("TLS_RSA_WITH_AES_256_CBC_SHA");
        for (String str : DEFAULT_TLSV13_CIPHER_SUITES) {
            arrayList.add(str);
        }
        DEFAULT_CIPHER_SUITES = (String[]) arrayList.toArray(new String[0]);
    }
}
