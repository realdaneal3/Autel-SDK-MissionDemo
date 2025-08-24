package io.netty.util;

import com.autel.base.proguard.w;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/NetUtil.class */
public final class NetUtil {
    public static final Inet4Address LOCALHOST4;
    public static final Inet6Address LOCALHOST6;
    public static final InetAddress LOCALHOST;
    public static final NetworkInterface LOOPBACK_IF;
    public static final int SOMAXCONN;
    private static final int IPV6_WORD_COUNT = 8;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV4_PREFERRED;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final InternalLogger logger;

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer sysctlGetInt(String str) throws IOException {
        Process processStart = new ProcessBuilder("sysctl", str).start();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            try {
                String line = bufferedReader.readLine();
                if (line.startsWith(str)) {
                    for (int length = line.length() - 1; length > str.length(); length--) {
                        if (!Character.isDigit(line.charAt(length))) {
                            Integer numValueOf = Integer.valueOf(line.substring(length + 1, line.length()));
                            bufferedReader.close();
                            processStart.destroy();
                            return numValueOf;
                        }
                    }
                }
                bufferedReader.close();
                processStart.destroy();
                return null;
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (Throwable th2) {
            if (processStart != null) {
                processStart.destroy();
            }
            throw th2;
        }
    }

    public static boolean isIpV4StackPreferred() {
        return IPV4_PREFERRED;
    }

    public static boolean isIpV6AddressesPreferred() {
        return IPV6_ADDRESSES_PREFERRED;
    }

    public static byte[] createByteArrayFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            return validIpV4ToBytes(str);
        }
        if (!isValidIpV6Address(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int iIndexOf = str.indexOf(37);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return getIPv6ByName(str, true);
    }

    private static int decimalDigit(String str, int i) {
        return str.charAt(i) - '0';
    }

    private static byte ipv4WordToByte(String str, int i, int i2) {
        int iDecimalDigit = decimalDigit(str, i);
        int i3 = i + 1;
        if (i3 == i2) {
            return (byte) iDecimalDigit;
        }
        int iDecimalDigit2 = (iDecimalDigit * 10) + decimalDigit(str, i3);
        int i4 = i3 + 1;
        return i4 == i2 ? (byte) iDecimalDigit2 : (byte) ((iDecimalDigit2 * 10) + decimalDigit(str, i4));
    }

    public static byte[] validIpV4ToBytes(String str) {
        int iIndexOf = str.indexOf(46, 1);
        int iIndexOf2 = str.indexOf(46, iIndexOf + 2);
        int iIndexOf3 = str.indexOf(46, iIndexOf2 + 2);
        return new byte[]{ipv4WordToByte(str, 0, iIndexOf), ipv4WordToByte(str, iIndexOf + 1, iIndexOf2), ipv4WordToByte(str, iIndexOf2 + 1, iIndexOf3), ipv4WordToByte(str, iIndexOf3 + 1, str.length())};
    }

    public static String intToIpAddress(int i) {
        StringBuilder sb = new StringBuilder(15);
        sb.append((i >> 24) & 255);
        sb.append('.');
        sb.append((i >> 16) & 255);
        sb.append('.');
        sb.append((i >> 8) & 255);
        sb.append('.');
        sb.append(i & 255);
        return sb.toString();
    }

    public static String bytesToIpAddress(byte[] bArr) {
        return bytesToIpAddress(bArr, 0, bArr.length);
    }

    public static String bytesToIpAddress(byte[] bArr, int i, int i2) {
        if (i2 == 4) {
            return new StringBuilder(15).append(bArr[i] & 255).append('.').append(bArr[i + 1] & 255).append('.').append(bArr[i + 2] & 255).append('.').append(bArr[i + 3] & 255).toString();
        }
        if (i2 == 16) {
            return toAddressString(bArr, i, false);
        }
        throw new IllegalArgumentException(w.a("length: ", i2, " (expected: 4 or 16)"));
    }

    public static boolean isValidIpV6Address(String str) {
        return isValidIpV6Address((CharSequence) str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a8, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ac, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01b3, code lost:
    
        if ((r8 + 2) == r5) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b8, code lost:
    
        if (r9 <= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01be, code lost:
    
        if (r6 < 8) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c4, code lost:
    
        if (r8 > r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ca, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ce, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019a, code lost:
    
        if (r8 >= 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a0, code lost:
    
        if (r6 != 7) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a5, code lost:
    
        if (r9 <= 0) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isValidIpV6Address(java.lang.CharSequence r4) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.isValidIpV6Address(java.lang.CharSequence):boolean");
    }

    private static boolean isValidIpV4Word(CharSequence charSequence, int i, int i2) {
        char cCharAt;
        char cCharAt2;
        int i3 = i2 - i;
        if (i3 < 1 || i3 > 3 || (cCharAt = charSequence.charAt(i)) < '0') {
            return false;
        }
        if (i3 != 3) {
            return cCharAt <= '9' && (i3 == 1 || isValidNumericChar(charSequence.charAt(i + 1)));
        }
        char cCharAt3 = charSequence.charAt(i + 1);
        return cCharAt3 >= '0' && (cCharAt2 = charSequence.charAt(i + 2)) >= '0' && ((cCharAt <= '1' && cCharAt3 <= '9' && cCharAt2 <= '9') || (cCharAt == '2' && cCharAt3 <= '5' && (cCharAt2 <= '5' || (cCharAt3 < '5' && cCharAt2 <= '9'))));
    }

    private static boolean isValidHexChar(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'F') || (c >= 'a' && c <= 'f');
    }

    private static boolean isValidNumericChar(char c) {
        return c >= '0' && c <= '9';
    }

    private static boolean isValidIPv4MappedChar(char c) {
        return c == 'f' || c == 'F';
    }

    private static boolean isValidIPv4MappedSeparators(byte b, byte b2, boolean z) {
        return b == b2 && (b == 0 || (!z && b2 == -1));
    }

    private static boolean isValidIPv4Mapped(byte[] bArr, int i, int i2, int i3) {
        boolean z = i2 + i3 >= 14;
        return i <= 12 && i >= 2 && (!z || i2 < 12) && isValidIPv4MappedSeparators(bArr[i - 1], bArr[i - 2], z) && PlatformDependent.isZero(bArr, 0, i - 3);
    }

    public static boolean isValidIpV4Address(CharSequence charSequence) {
        return isValidIpV4Address(charSequence, 0, charSequence.length());
    }

    public static boolean isValidIpV4Address(String str) {
        return isValidIpV4Address(str, 0, str.length());
    }

    private static boolean isValidIpV4Address(CharSequence charSequence, int i, int i2) {
        return charSequence instanceof String ? isValidIpV4Address((String) charSequence, i, i2) : charSequence instanceof AsciiString ? isValidIpV4Address((AsciiString) charSequence, i, i2) : isValidIpV4Address0(charSequence, i, i2);
    }

    private static boolean isValidIpV4Address(String str, int i, int i2) {
        int iIndexOf;
        int i3;
        int iIndexOf2;
        int i4;
        int iIndexOf3;
        int i5 = i2 - i;
        return i5 <= 15 && i5 >= 7 && (iIndexOf = str.indexOf(46, i + 1)) > 0 && isValidIpV4Word(str, i, iIndexOf) && (iIndexOf2 = str.indexOf(46, (i3 = iIndexOf + 2))) > 0 && isValidIpV4Word(str, i3 - 1, iIndexOf2) && (iIndexOf3 = str.indexOf(46, (i4 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(str, i4 - 1, iIndexOf3) && isValidIpV4Word(str, iIndexOf3 + 1, i2);
    }

    private static boolean isValidIpV4Address(AsciiString asciiString, int i, int i2) {
        int iIndexOf;
        int i3;
        int iIndexOf2;
        int i4;
        int iIndexOf3;
        int i5 = i2 - i;
        return i5 <= 15 && i5 >= 7 && (iIndexOf = asciiString.indexOf('.', i + 1)) > 0 && isValidIpV4Word(asciiString, i, iIndexOf) && (iIndexOf2 = asciiString.indexOf('.', (i3 = iIndexOf + 2))) > 0 && isValidIpV4Word(asciiString, i3 - 1, iIndexOf2) && (iIndexOf3 = asciiString.indexOf('.', (i4 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(asciiString, i4 - 1, iIndexOf3) && isValidIpV4Word(asciiString, iIndexOf3 + 1, i2);
    }

    private static boolean isValidIpV4Address0(CharSequence charSequence, int i, int i2) {
        int iIndexOf;
        int i3;
        int iIndexOf2;
        int i4;
        int iIndexOf3;
        int i5 = i2 - i;
        return i5 <= 15 && i5 >= 7 && (iIndexOf = AsciiString.indexOf(charSequence, '.', i + 1)) > 0 && isValidIpV4Word(charSequence, i, iIndexOf) && (iIndexOf2 = AsciiString.indexOf(charSequence, '.', (i3 = iIndexOf + 2))) > 0 && isValidIpV4Word(charSequence, i3 - 1, iIndexOf2) && (iIndexOf3 = AsciiString.indexOf(charSequence, '.', (i4 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(charSequence, i4 - 1, iIndexOf3) && isValidIpV4Word(charSequence, iIndexOf3 + 1, i2);
    }

    public static Inet6Address getByName(CharSequence charSequence) {
        return getByName(charSequence, true);
    }

    public static Inet6Address getByName(CharSequence charSequence, boolean z) {
        byte[] iPv6ByName = getIPv6ByName(charSequence, z);
        if (iPv6ByName == null) {
            return null;
        }
        try {
            return Inet6Address.getByAddress((String) null, iPv6ByName, -1);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }

    private static byte[] getIPv6ByName(CharSequence charSequence, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte[] bArr = new byte[16];
        int length = charSequence.length();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int iDecodeHexNibble = 0;
        int i9 = -1;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z2 = false;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt == '.') {
                i12++;
                int i13 = i10 - i9;
                if (i13 > 3 || i9 < 0 || i12 > 3) {
                    return null;
                }
                if ((i11 > 0 && i8 + i7 < 12) || i10 + 1 >= length || i8 >= 16) {
                    return null;
                }
                if (i12 == 1) {
                    if (!z) {
                        return null;
                    }
                    if (i8 != 0 && !isValidIPv4Mapped(bArr, i8, i6, i7)) {
                        return null;
                    }
                    if (i13 == 3 && (!isValidNumericChar(charSequence.charAt(i10 - 1)) || !isValidNumericChar(charSequence.charAt(i10 - 2)) || !isValidNumericChar(charSequence.charAt(i10 - 3)))) {
                        return null;
                    }
                    if (i13 == 2 && (!isValidNumericChar(charSequence.charAt(i10 - 1)) || !isValidNumericChar(charSequence.charAt(i10 - 2)))) {
                        return null;
                    }
                    if (i13 == 1 && !isValidNumericChar(charSequence.charAt(i10 - 1))) {
                        return null;
                    }
                }
                int i14 = iDecodeHexNibble << ((3 - i13) << 2);
                int i15 = (((i14 >> 4) & 15) * 10) + ((i14 & 15) * 100) + ((i14 >> 8) & 15);
                if (i15 < 0 || i15 > 255) {
                    return null;
                }
                bArr[i8] = (byte) i15;
                i9 = -1;
                iDecodeHexNibble = 0;
                i8++;
            } else if (cCharAt == ':') {
                i11++;
                int i16 = i10 - i9;
                if (i16 > 4 || i12 > 0 || i11 > 8 || (i5 = i8 + 1) >= 16) {
                    return null;
                }
                int i17 = iDecodeHexNibble << ((4 - i16) << 2);
                if (i7 > 0) {
                    i7 -= 2;
                }
                bArr[i8] = (byte) (((i17 & 15) << 4) | ((i17 >> 4) & 15));
                i8 = i5 + 1;
                bArr[i5] = (byte) ((((i17 >> 8) & 15) << 4) | ((i17 >> 12) & 15));
                int i18 = i10 + 1;
                if (i18 < length && charSequence.charAt(i18) == ':') {
                    int i19 = i18 + 1;
                    if (i6 != 0) {
                        return null;
                    }
                    if (i19 < length && charSequence.charAt(i19) == ':') {
                        return null;
                    }
                    int i20 = i11 + 1;
                    i11 = i20;
                    z2 = i20 == 2 && i17 == 0;
                    i7 = (16 - i8) - 2;
                    i10 = i18;
                    i6 = i8;
                }
                iDecodeHexNibble = 0;
                i9 = -1;
            } else {
                if (!isValidHexChar(cCharAt)) {
                    return null;
                }
                if (i12 > 0 && !isValidNumericChar(cCharAt)) {
                    return null;
                }
                if (i9 < 0) {
                    i9 = i10;
                } else if (i10 - i9 > 4) {
                    return null;
                }
                iDecodeHexNibble += StringUtil.decodeHexNibble(cCharAt) << ((i10 - i9) << 2);
            }
            i10++;
        }
        boolean z3 = i6 > 0;
        if (i12 <= 0) {
            int i21 = length - 1;
            if ((i9 > 0 && i10 - i9 > 4) || i11 < 2) {
                return null;
            }
            if (!z3 && (i11 + 1 != 8 || charSequence.charAt(0) == ':' || charSequence.charAt(i21) == ':')) {
                return null;
            }
            if (z3) {
                if (i11 > 8) {
                    return null;
                }
                if (i11 == 8) {
                    if (i6 <= 2 && charSequence.charAt(0) != ':') {
                        return null;
                    }
                    if (i6 >= 14 && charSequence.charAt(i21) != ':') {
                        return null;
                    }
                }
            }
            int i22 = i8 + 1;
            if (i22 >= 16) {
                return null;
            }
            if (i9 < 0 && charSequence.charAt(i21 - 1) != ':') {
                return null;
            }
            if (i6 > 2 && charSequence.charAt(0) == ':') {
                return null;
            }
            if (i9 >= 0 && (i2 = i10 - i9) <= 4) {
                iDecodeHexNibble <<= (4 - i2) << 2;
            }
            bArr[i8] = (byte) (((iDecodeHexNibble & 15) << 4) | ((iDecodeHexNibble >> 4) & 15));
            i = i22 + 1;
            bArr[i22] = (byte) ((((iDecodeHexNibble >> 8) & 15) << 4) | ((iDecodeHexNibble >> 12) & 15));
        } else {
            if ((i9 > 0 && i10 - i9 > 3) || i12 != 3 || i8 >= 16) {
                return null;
            }
            if (i11 == 0) {
                i7 = 12;
            } else {
                if (i11 < 2) {
                    return null;
                }
                if (z3 || i11 != 6 || charSequence.charAt(0) == ':') {
                    if (!z3 || i11 >= 8) {
                        return null;
                    }
                    if (charSequence.charAt(0) == ':' && i6 > 2) {
                        return null;
                    }
                }
                i7 -= 2;
            }
            int i23 = iDecodeHexNibble << ((3 - (i10 - i9)) << 2);
            int i24 = (((i23 >> 4) & 15) * 10) + ((i23 & 15) * 100) + ((i23 >> 8) & 15);
            if (i24 < 0 || i24 > 255) {
                return null;
            }
            i = i8 + 1;
            bArr[i8] = (byte) i24;
        }
        int i25 = i + i7;
        if (z2 || i25 >= 16) {
            if (i25 >= 16) {
                i6++;
            }
            while (i < 16) {
                int i26 = 15;
                while (i26 >= i6) {
                    bArr[i26] = bArr[i26 - 1];
                    i26--;
                }
                bArr[i26] = 0;
                i6++;
                i++;
            }
        } else {
            for (int i27 = 0; i27 < i7 && (i4 = (i3 = i27 + i6) + i7) < 16; i27++) {
                bArr[i4] = bArr[i3];
                bArr[i3] = 0;
            }
        }
        if (i12 > 0) {
            bArr[11] = -1;
            bArr[10] = -1;
        }
        return bArr;
    }

    public static String toSocketAddressString(InetSocketAddress inetSocketAddress) {
        StringBuilder sbNewSocketAddressStringBuilder;
        String strValueOf = String.valueOf(inetSocketAddress.getPort());
        if (inetSocketAddress.isUnresolved()) {
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(getHostname(inetSocketAddress), strValueOf, !isValidIpV6Address(r0));
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(toAddressString(address), strValueOf, address instanceof Inet4Address);
        }
        return sbNewSocketAddressStringBuilder.append(':').append(strValueOf).toString();
    }

    public static String toSocketAddressString(String str, int i) {
        String strValueOf = String.valueOf(i);
        return newSocketAddressStringBuilder(str, strValueOf, !isValidIpV6Address(str)).append(':').append(strValueOf).toString();
    }

    private static StringBuilder newSocketAddressStringBuilder(String str, String str2, boolean z) {
        int length = str.length();
        if (z) {
            return new StringBuilder(str2.length() + length + 1).append(str);
        }
        StringBuilder sb = new StringBuilder(str2.length() + length + 3);
        return (length > 1 && str.charAt(0) == '[' && str.charAt(length - 1) == ']') ? sb.append(str) : sb.append('[').append(str).append(']');
    }

    public static String toAddressString(InetAddress inetAddress) {
        return toAddressString(inetAddress, false);
    }

    public static String toAddressString(InetAddress inetAddress, boolean z) {
        if (inetAddress instanceof Inet4Address) {
            return inetAddress.getHostAddress();
        }
        if (inetAddress instanceof Inet6Address) {
            return toAddressString(inetAddress.getAddress(), 0, z);
        }
        throw new IllegalArgumentException("Unhandled type: " + inetAddress);
    }

    private static String toAddressString(byte[] bArr, int i, boolean z) {
        boolean z2;
        int i2;
        int[] iArr = new int[8];
        int i3 = i + 8;
        while (i < i3) {
            int i4 = i << 1;
            iArr[i] = ((bArr[i4] & 255) << 8) | (bArr[i4 + 1] & 255);
            i++;
        }
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        int i8 = 0;
        while (i8 < 8) {
            if (iArr[i8] == 0) {
                if (i5 < 0) {
                    i5 = i8;
                }
            } else if (i5 >= 0) {
                int i9 = i8 - i5;
                if (i9 > i7) {
                    i7 = i9;
                } else {
                    i5 = i6;
                }
                i6 = i5;
                i5 = -1;
            }
            i8++;
        }
        if (i5 < 0 || (i2 = i8 - i5) <= i7) {
            i5 = i6;
        } else {
            i7 = i2;
        }
        if (i7 == 1) {
            i7 = 0;
            i5 = -1;
        }
        int i10 = i5 + i7;
        StringBuilder sb = new StringBuilder(39);
        if (i10 < 0) {
            sb.append(Integer.toHexString(iArr[0]));
            for (int i11 = 1; i11 < 8; i11++) {
                sb.append(':');
                sb.append(Integer.toHexString(iArr[i11]));
            }
        } else {
            if (inRangeEndExclusive(0, i5, i10)) {
                sb.append("::");
                z2 = z && i10 == 5 && iArr[5] == 65535;
            } else {
                sb.append(Integer.toHexString(iArr[0]));
                z2 = false;
            }
            for (int i12 = 1; i12 < 8; i12++) {
                if (!inRangeEndExclusive(i12, i5, i10)) {
                    if (!inRangeEndExclusive(i12 - 1, i5, i10)) {
                        if (!z2 || i12 == 6) {
                            sb.append(':');
                        } else {
                            sb.append('.');
                        }
                    }
                    if (!z2 || i12 <= 5) {
                        sb.append(Integer.toHexString(iArr[i12]));
                    } else {
                        sb.append(iArr[i12] >> 8);
                        sb.append('.');
                        sb.append(iArr[i12] & 255);
                    }
                } else if (!inRangeEndExclusive(i12 - 1, i5, i10)) {
                    sb.append("::");
                }
            }
        }
        return sb.toString();
    }

    public static String getHostname(InetSocketAddress inetSocketAddress) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
    }

    private static boolean inRangeEndExclusive(int i, int i2, int i3) {
        return i >= i2 && i < i3;
    }

    private NetUtil() {
    }

    public static /* synthetic */ InternalLogger access$000() {
        return logger;
    }

    public static /* synthetic */ Integer access$100(String str) {
        return sysctlGetInt(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0199, code lost:
    
        r23 = r0.nextElement();
        r22 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f9  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.net.Inet6Address] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.net.InetAddress] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.net.InetAddress] */
    /* JADX WARN: Type inference failed for: r0v85, types: [java.net.Inet6Address] */
    /* JADX WARN: Type inference failed for: r0v88, types: [java.net.Inet4Address] */
    static {
        /*
            Method dump skipped, instructions count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.m11760clinit():void");
    }
}
