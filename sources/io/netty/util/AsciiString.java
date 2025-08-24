package io.netty.util;

import com.autel.base.proguard.j;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.w;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/AsciiString.class */
public final class AsciiString implements CharSequence, Comparable<CharSequence> {
    private static final char MAX_CHAR_VALUE = 255;
    public static final int INDEX_NOT_FOUND = -1;
    private final byte[] value;
    private final int offset;
    private final int length;
    private int hash;
    private String string;
    public static final AsciiString EMPTY_STRING = cached("");
    public static final HashingStrategy<CharSequence> CASE_INSENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.1
        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }

        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, charSequence2);
        }
    };
    public static final HashingStrategy<CharSequence> CASE_SENSITIVE_HASHER = new HashingStrategy<CharSequence>() { // from class: io.netty.util.AsciiString.2
        @Override // io.netty.util.HashingStrategy
        public int hashCode(CharSequence charSequence) {
            return AsciiString.hashCode(charSequence);
        }

        @Override // io.netty.util.HashingStrategy
        public boolean equals(CharSequence charSequence, CharSequence charSequence2) {
            return AsciiString.contentEquals(charSequence, charSequence2);
        }
    };

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator.class */
    public static final class AsciiCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        public static final AsciiCaseInsensitiveCharEqualityComparator INSTANCE = new AsciiCaseInsensitiveCharEqualityComparator();

        private AsciiCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c2) {
            return AsciiString.equalsIgnoreCase(c, c2);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/AsciiString$CharEqualityComparator.class */
    public interface CharEqualityComparator {
        boolean equals(char c, char c2);
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/AsciiString$DefaultCharEqualityComparator.class */
    public static final class DefaultCharEqualityComparator implements CharEqualityComparator {
        public static final DefaultCharEqualityComparator INSTANCE = new DefaultCharEqualityComparator();

        private DefaultCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c2) {
            return c == c2;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/AsciiString$GeneralCaseInsensitiveCharEqualityComparator.class */
    public static final class GeneralCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
        public static final GeneralCaseInsensitiveCharEqualityComparator INSTANCE = new GeneralCaseInsensitiveCharEqualityComparator();

        private GeneralCaseInsensitiveCharEqualityComparator() {
        }

        @Override // io.netty.util.AsciiString.CharEqualityComparator
        public boolean equals(char c, char c2) {
            return Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
        }
    }

    public AsciiString(byte[] bArr) {
        this(bArr, true);
    }

    public AsciiString(byte[] bArr, boolean z) {
        this(bArr, 0, bArr.length, z);
    }

    public AsciiString(ByteBuffer byteBuffer) {
        this(byteBuffer, true);
    }

    public AsciiString(ByteBuffer byteBuffer, boolean z) {
        this(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), z);
    }

    public AsciiString(char[] cArr) {
        this(cArr, 0, cArr.length);
    }

    public AsciiString(char[] cArr, Charset charset) {
        this(cArr, charset, 0, cArr.length);
    }

    public AsciiString(char[] cArr, Charset charset, int i, int i2) {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i2));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }

    public AsciiString(CharSequence charSequence) {
        this(charSequence, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, int i, int i2) {
        if (MathUtil.isOutOfBounds(i, i2, charSequence.length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= start + length(", i2, ") <= value.length(").append(charSequence.length()).append(')').toString());
        }
        this.value = PlatformDependent.allocateUninitializedArray(i2);
        int i3 = 0;
        while (i3 < i2) {
            this.value[i3] = c2b(charSequence.charAt(i));
            i3++;
            i++;
        }
        this.offset = 0;
        this.length = i2;
    }

    public AsciiString(CharSequence charSequence, Charset charset) {
        this(charSequence, charset, 0, charSequence.length());
    }

    public AsciiString(CharSequence charSequence, Charset charset, int i, int i2) {
        CharBuffer charBufferWrap = CharBuffer.wrap(charSequence, i, i + i2);
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (charsetEncoderEncoder.maxBytesPerChar() * i2));
        charsetEncoderEncoder.encode(charBufferWrap, byteBufferAllocate, true);
        int iArrayOffset = byteBufferAllocate.arrayOffset();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferAllocate.array(), iArrayOffset, byteBufferAllocate.position() + iArrayOffset);
        this.value = bArrCopyOfRange;
        this.offset = 0;
        this.length = bArrCopyOfRange.length;
    }

    private int forEachByte0(int i, int i2, ByteProcessor byteProcessor) {
        int i3 = this.offset;
        int i4 = i3 + i + i2;
        for (int i5 = i3 + i; i5 < i4; i5++) {
            if (!byteProcessor.process(this.value[i5])) {
                return i5 - this.offset;
            }
        }
        return -1;
    }

    private int forEachByteDesc0(int i, int i2, ByteProcessor byteProcessor) {
        int i3 = this.offset;
        int i4 = i3 + i;
        for (int i5 = ((i3 + i) + i2) - 1; i5 >= i4; i5--) {
            if (!byteProcessor.process(this.value[i5])) {
                return i5 - this.offset;
            }
        }
        return -1;
    }

    public static CharSequence trim(CharSequence charSequence) {
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).trim();
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).trim();
        }
        int i = 0;
        int length = charSequence.length() - 1;
        while (i <= length && charSequence.charAt(i) <= ' ') {
            i++;
        }
        int i2 = length;
        while (i2 >= i && charSequence.charAt(i2) <= ' ') {
            i2--;
        }
        return (i == 0 && i2 == length) ? charSequence : charSequence.subSequence(i, i2);
    }

    private int parseInt(int i, int i2, int i3, boolean z) {
        int i4 = Integer.MIN_VALUE / i3;
        int i5 = 0;
        int i6 = i;
        while (i6 < i2) {
            int i7 = i6;
            i6++;
            int iDigit = Character.digit((char) (this.value[i7 + this.offset] & 255), i3);
            if (iDigit == -1) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
            if (i4 > i5) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
            int i8 = (i5 * i3) - iDigit;
            if (i8 > i5) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
            i5 = i8;
        }
        if (!z) {
            int i9 = -i5;
            i5 = i9;
            if (i9 < 0) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
        }
        return i5;
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 5, insn: MOVE (r4 I:??) = (r5 I:??), block:B:20:0x0093 */
    private long parseLong(int r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.AsciiString.parseLong(int, int, int, boolean):long");
    }

    public static AsciiString of(CharSequence charSequence) {
        return charSequence.getClass() == AsciiString.class ? (AsciiString) charSequence : new AsciiString(charSequence);
    }

    public static AsciiString cached(String str) {
        AsciiString asciiString = new AsciiString(str);
        asciiString.string = str;
        return asciiString;
    }

    public static int hashCode(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.getClass() == AsciiString.class ? charSequence.hashCode() : PlatformDependent.hashCodeAscii(charSequence);
    }

    public static boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, DefaultCharEqualityComparator.INSTANCE);
    }

    public static boolean containsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, AsciiCaseInsensitiveCharEqualityComparator.INSTANCE);
    }

    public static boolean contentEqualsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).contentEqualsIgnoreCase(charSequence2);
        }
        if (charSequence2.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence2).contentEqualsIgnoreCase(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < charSequence.length(); i++) {
            if (!equalsIgnoreCase(charSequence.charAt(i), charSequence2.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsContentEqualsIgnoreCase(Collection<CharSequence> collection, CharSequence charSequence) {
        Iterator<CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            if (contentEqualsIgnoreCase(charSequence, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsAllContentEqualsIgnoreCase(Collection<CharSequence> collection, Collection<CharSequence> collection2) {
        Iterator<CharSequence> it = collection2.iterator();
        while (it.hasNext()) {
            if (!containsContentEqualsIgnoreCase(collection, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean contentEquals(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence).contentEquals(charSequence2);
        }
        if (charSequence2.getClass() == AsciiString.class) {
            return ((AsciiString) charSequence2).contentEquals(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < charSequence.length(); i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static AsciiString[] toAsciiStringArray(String[] strArr) {
        AsciiString[] asciiStringArr = new AsciiString[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            asciiStringArr[i] = new AsciiString(strArr[i]);
        }
        return asciiStringArr;
    }

    private static boolean contains(CharSequence charSequence, CharSequence charSequence2, CharEqualityComparator charEqualityComparator) {
        if (charSequence == null || charSequence2 == null || charSequence.length() < charSequence2.length()) {
            return false;
        }
        if (charSequence2.length() == 0) {
            return true;
        }
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (charEqualityComparator.equals(charSequence2.charAt(i), charSequence.charAt(i2))) {
                int i3 = i + 1;
                i = i3;
                if (i3 == charSequence2.length()) {
                    return true;
                }
            } else {
                if (charSequence.length() - i2 < charSequence2.length()) {
                    return false;
                }
                i = 0;
            }
        }
        return false;
    }

    private static boolean regionMatchesCharSequences(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, CharEqualityComparator charEqualityComparator) {
        if (i < 0 || i3 > charSequence.length() - i || i2 < 0 || i3 > charSequence2.length() - i2) {
            return false;
        }
        int i4 = i + i3;
        while (i < i4) {
            int i5 = i2;
            int i6 = i;
            i = i6 + 1;
            i2++;
            if (!charEqualityComparator.equals(charSequence.charAt(i6), charSequence2.charAt(i5))) {
                return false;
            }
        }
        return true;
    }

    public static boolean regionMatches(CharSequence charSequence, boolean z, int i, CharSequence charSequence2, int i2, int i3) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(z, i, (String) charSequence2, i2, i3);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z, i, charSequence2, i2, i3);
        }
        return regionMatchesCharSequences(charSequence, i, charSequence2, i2, i3, z ? GeneralCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    public static boolean regionMatchesAscii(CharSequence charSequence, boolean z, int i, CharSequence charSequence2, int i2, int i3) {
        if (charSequence == null || charSequence2 == null) {
            return false;
        }
        if (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(false, i, (String) charSequence2, i2, i3);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).regionMatches(z, i, charSequence2, i2, i3);
        }
        return regionMatchesCharSequences(charSequence, i, charSequence2, i2, i3, z ? AsciiCaseInsensitiveCharEqualityComparator.INSTANCE : DefaultCharEqualityComparator.INSTANCE);
    }

    public static int indexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2, int i) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        int i2 = i;
        int length = charSequence2.length();
        int length2 = (charSequence.length() - length) + 1;
        if (i2 > length2) {
            return -1;
        }
        if (length == 0) {
            return i;
        }
        while (i < length2) {
            if (regionMatches(charSequence, true, i, charSequence2, 0, length)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int indexOfIgnoreCaseAscii(CharSequence charSequence, CharSequence charSequence2, int i) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        int i2 = i;
        int length = charSequence2.length();
        int length2 = (charSequence.length() - length) + 1;
        if (i2 > length2) {
            return -1;
        }
        if (length == 0) {
            return i;
        }
        while (i < length2) {
            if (regionMatchesAscii(charSequence, true, i, charSequence2, 0, length)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int indexOf(CharSequence charSequence, char c, int i) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c, i);
        }
        if (charSequence instanceof AsciiString) {
            return ((AsciiString) charSequence).indexOf(c, i);
        }
        if (charSequence == null) {
            return -1;
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        while (i < length) {
            if (charSequence.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static boolean equalsIgnoreCase(byte b, byte b2) {
        return b == b2 || toLowerCase(b) == toLowerCase(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsIgnoreCase(char c, char c2) {
        return c == c2 || toLowerCase(c) == toLowerCase(c2);
    }

    private static byte toLowerCase(byte b) {
        if (isUpperCase(b)) {
            b = (byte) (b + 32);
        }
        return b;
    }

    private static char toLowerCase(char c) {
        if (isUpperCase(c)) {
            c = (char) (c + ' ');
        }
        return c;
    }

    private static byte toUpperCase(byte b) {
        if (isLowerCase(b)) {
            b = (byte) (b - 32);
        }
        return b;
    }

    private static boolean isLowerCase(byte b) {
        return b >= 97 && b <= 122;
    }

    public static boolean isUpperCase(byte b) {
        return b >= 65 && b <= 90;
    }

    public static boolean isUpperCase(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static byte c2b(char c) {
        if (c > 255) {
            c = '?';
        }
        return (byte) c;
    }

    private static byte c2b0(char c) {
        return (byte) c;
    }

    public static char b2c(byte b) {
        return (char) (b & 255);
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        return forEachByte0(0, length(), byteProcessor);
    }

    public int forEachByte(int i, int i2, ByteProcessor byteProcessor) {
        if (MathUtil.isOutOfBounds(i, i2, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= index(", i, ") <= start + length(", i2, ") <= length(").append(length()).append(')').toString());
        }
        return forEachByte0(i, i2, byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        return forEachByteDesc0(0, length(), byteProcessor);
    }

    public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) {
        if (MathUtil.isOutOfBounds(i, i2, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= index(", i, ") <= start + length(", i2, ") <= length(").append(length()).append(')').toString());
        }
        return forEachByteDesc0(i, i2, byteProcessor);
    }

    public byte byteAt(int i) {
        if (i < 0 || i >= this.length) {
            throw new IndexOutOfBoundsException(m0.a("index: ", i, " must be in the range [0,").append(this.length).append(")").toString());
        }
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getByte(this.value, i + this.offset) : this.value[i + this.offset];
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    public void arrayChanged() {
        this.string = null;
        this.hash = 0;
    }

    public byte[] array() {
        return this.value;
    }

    public int arrayOffset() {
        return this.offset;
    }

    public boolean isEntireArrayUsed() {
        return this.offset == 0 && this.length == this.value.length;
    }

    public byte[] toByteArray() {
        return toByteArray(0, length());
    }

    public byte[] toByteArray(int i, int i2) {
        byte[] bArr = this.value;
        int i3 = this.offset;
        return Arrays.copyOfRange(bArr, i + i3, i2 + i3);
    }

    public void copy(int i, byte[] bArr, int i2, int i3) {
        if (MathUtil.isOutOfBounds(i, i3, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= srcIdx(", i, ") <= srcIdx + length(", i3, ") <= srcLen(").append(length()).append(')').toString());
        }
        System.arraycopy(this.value, i + this.offset, ObjectUtil.checkNotNull(bArr, "dst"), i2, i3);
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return b2c(byteAt(i));
    }

    public boolean contains(CharSequence charSequence) {
        return indexOf(charSequence) >= 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(CharSequence charSequence) {
        if (this == charSequence) {
            return 0;
        }
        int length = length();
        int length2 = charSequence.length();
        int iMin = Math.min(length, length2);
        int i = 0;
        int iArrayOffset = arrayOffset();
        while (i < iMin) {
            int iB2c = b2c(this.value[iArrayOffset]) - charSequence.charAt(i);
            if (iB2c != 0) {
                return iB2c;
            }
            i++;
            iArrayOffset++;
        }
        return length - length2;
    }

    public AsciiString concat(CharSequence charSequence) {
        int length = length();
        int length2 = charSequence.length();
        if (length2 == 0) {
            return this;
        }
        if (charSequence.getClass() == AsciiString.class) {
            AsciiString asciiString = (AsciiString) charSequence;
            if (isEmpty()) {
                return asciiString;
            }
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length + length2);
            System.arraycopy(this.value, arrayOffset(), bArrAllocateUninitializedArray, 0, length);
            System.arraycopy(asciiString.value, asciiString.arrayOffset(), bArrAllocateUninitializedArray, length, length2);
            return new AsciiString(bArrAllocateUninitializedArray, false);
        }
        if (isEmpty()) {
            return new AsciiString(charSequence);
        }
        byte[] bArrAllocateUninitializedArray2 = PlatformDependent.allocateUninitializedArray(length + length2);
        System.arraycopy(this.value, arrayOffset(), bArrAllocateUninitializedArray2, 0, length);
        int i = 0;
        while (length < bArrAllocateUninitializedArray2.length) {
            bArrAllocateUninitializedArray2[length] = c2b(charSequence.charAt(i));
            length++;
            i++;
        }
        return new AsciiString(bArrAllocateUninitializedArray2, false);
    }

    public boolean endsWith(CharSequence charSequence) {
        int length = charSequence.length();
        return regionMatches(length() - length, charSequence, 0, length);
    }

    public boolean contentEqualsIgnoreCase(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (charSequence.getClass() != AsciiString.class) {
            int iArrayOffset = arrayOffset();
            int i = 0;
            while (iArrayOffset < length()) {
                if (!equalsIgnoreCase(b2c(this.value[iArrayOffset]), charSequence.charAt(i))) {
                    return false;
                }
                iArrayOffset++;
                i++;
            }
            return true;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        int iArrayOffset2 = arrayOffset();
        int iArrayOffset3 = asciiString.arrayOffset();
        while (iArrayOffset2 < length()) {
            if (!equalsIgnoreCase(this.value[iArrayOffset2], asciiString.value[iArrayOffset3])) {
                return false;
            }
            iArrayOffset2++;
            iArrayOffset3++;
        }
        return true;
    }

    public char[] toCharArray() {
        return toCharArray(0, length());
    }

    public char[] toCharArray(int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 0) {
            return EmptyArrays.EMPTY_CHARS;
        }
        if (MathUtil.isOutOfBounds(i, i3, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= srcIdx + length(", i3, ") <= srcLen(").append(length()).append(')').toString());
        }
        char[] cArr = new char[i3];
        int i4 = 0;
        int iArrayOffset = arrayOffset() + i;
        while (i4 < i3) {
            cArr[i4] = b2c(this.value[iArrayOffset]);
            i4++;
            iArrayOffset++;
        }
        return cArr;
    }

    public AsciiString subSequence(int i) {
        return subSequence(i, length());
    }

    @Override // java.lang.CharSequence
    public AsciiString subSequence(int i, int i2) {
        return subSequence(i, i2, true);
    }

    public AsciiString subSequence(int i, int i2, boolean z) {
        int i3 = i2 - i;
        if (MathUtil.isOutOfBounds(i, i3, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= end (", i2, ") <= length(").append(length()).append(')').toString());
        }
        return (i == 0 && i2 == length()) ? this : i2 == i ? EMPTY_STRING : new AsciiString(this.value, i + this.offset, i3, z);
    }

    public int indexOf(CharSequence charSequence) {
        return indexOf(charSequence, 0);
    }

    public int indexOf(CharSequence charSequence, int i) {
        char cCharAt;
        int i2;
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        if (length <= 0) {
            int i3 = i;
            int i4 = this.length;
            if (i3 >= i4) {
                i = i4;
            }
            return i;
        }
        if (length > this.length - i || (cCharAt = charSequence.charAt(0)) > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        int i5 = this.offset;
        int i6 = (i5 + this.length) - length;
        for (int i7 = i + i5; i7 <= i6; i7++) {
            if (this.value[i7] == bC2b0) {
                int i8 = 0;
                int i9 = i7;
                do {
                    int i10 = i8 + 1;
                    i8 = i10;
                    if (i10 >= length) {
                        break;
                    }
                    i2 = i9 + 1;
                    i9 = i2;
                } while (b2c(this.value[i2]) == charSequence.charAt(i8));
                if (i8 == length) {
                    return i7 - this.offset;
                }
            }
        }
        return -1;
    }

    public int indexOf(char c, int i) {
        if (c > 255) {
            return -1;
        }
        if (i < 0) {
            i = 0;
        }
        byte bC2b0 = c2b0(c);
        int i2 = this.offset;
        int i3 = i2 + this.length;
        for (int i4 = i + i2; i4 < i3; i4++) {
            if (this.value[i4] == bC2b0) {
                return i4 - this.offset;
            }
        }
        return -1;
    }

    public int lastIndexOf(CharSequence charSequence) {
        return lastIndexOf(charSequence, length());
    }

    public int lastIndexOf(CharSequence charSequence, int i) {
        char cCharAt;
        int i2;
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        if (length <= 0) {
            int i3 = i;
            int i4 = this.length;
            if (i3 >= i4) {
                i = i4;
            }
            return i;
        }
        if (length > this.length - i || (cCharAt = charSequence.charAt(0)) > 255) {
            return -1;
        }
        byte bC2b0 = c2b0(cCharAt);
        int i5 = this.offset;
        int i6 = i5 + i;
        for (int i7 = (i5 + this.length) - length; i7 >= i6; i7--) {
            if (this.value[i7] == bC2b0) {
                int i8 = 0;
                int i9 = i7;
                do {
                    int i10 = i8 + 1;
                    i8 = i10;
                    if (i10 >= length) {
                        break;
                    }
                    i2 = i9 + 1;
                    i9 = i2;
                } while (b2c(this.value[i2]) == charSequence.charAt(i8));
                if (i8 == length) {
                    return i7 - this.offset;
                }
            }
        }
        return -1;
    }

    public boolean regionMatches(int i, CharSequence charSequence, int i2, int i3) {
        if (charSequence == null) {
            throw new NullPointerException("string");
        }
        if (i2 < 0 || charSequence.length() - i2 < i3) {
            return false;
        }
        int length = length();
        if (i < 0 || length - i < i3) {
            return false;
        }
        if (i3 <= 0) {
            return true;
        }
        int i4 = i2 + i3;
        int iArrayOffset = arrayOffset() + i;
        while (i2 < i4) {
            if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i2)) {
                return false;
            }
            i2++;
            iArrayOffset++;
        }
        return true;
    }

    public boolean regionMatches(boolean z, int i, CharSequence charSequence, int i2, int i3) {
        if (!z) {
            return regionMatches(i, charSequence, i2, i3);
        }
        if (charSequence == null) {
            throw new NullPointerException("string");
        }
        int length = length();
        if (i < 0 || i3 > length - i || i2 < 0 || i3 > charSequence.length() - i2) {
            return false;
        }
        int iArrayOffset = arrayOffset() + i;
        int i4 = iArrayOffset;
        int i5 = iArrayOffset + i3;
        while (i4 < i5) {
            int i6 = i4;
            i4 = i6 + 1;
            int i7 = i2;
            i2 = i7 + 1;
            if (!equalsIgnoreCase(b2c(this.value[i6]), charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public AsciiString replace(char c, char c2) {
        if (c > 255) {
            return this;
        }
        byte bC2b0 = c2b0(c);
        byte bC2b = c2b(c2);
        int i = this.offset;
        int i2 = i;
        int i3 = i + this.length;
        while (i2 < i3) {
            if (this.value[i2] == bC2b0) {
                byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
                byte[] bArr = this.value;
                int i4 = this.offset;
                System.arraycopy(bArr, i4, bArrAllocateUninitializedArray, 0, i2 - i4);
                bArrAllocateUninitializedArray[i2 - this.offset] = bC2b;
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        return new AsciiString(bArrAllocateUninitializedArray, false);
                    }
                    byte b = this.value[i2];
                    byte b2 = b;
                    int i5 = i2 - this.offset;
                    if (b == bC2b0) {
                        b2 = bC2b;
                    }
                    bArrAllocateUninitializedArray[i5] = b2;
                }
            } else {
                i2++;
            }
        }
        return this;
    }

    public boolean startsWith(CharSequence charSequence) {
        return startsWith(charSequence, 0);
    }

    public boolean startsWith(CharSequence charSequence, int i) {
        return regionMatches(i, charSequence, 0, charSequence.length());
    }

    public AsciiString toLowerCase() {
        boolean z = true;
        int iArrayOffset = arrayOffset() + length();
        int iArrayOffset2 = arrayOffset();
        while (true) {
            if (iArrayOffset2 < iArrayOffset) {
                byte b = this.value[iArrayOffset2];
                if (b >= 65 && b <= 90) {
                    z = false;
                    break;
                }
                iArrayOffset2++;
            } else {
                break;
            }
        }
        if (z) {
            return this;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
        int i = 0;
        int iArrayOffset3 = arrayOffset();
        while (i < bArrAllocateUninitializedArray.length) {
            bArrAllocateUninitializedArray[i] = toLowerCase(this.value[iArrayOffset3]);
            i++;
            iArrayOffset3++;
        }
        return new AsciiString(bArrAllocateUninitializedArray, false);
    }

    public AsciiString toUpperCase() {
        boolean z = true;
        int iArrayOffset = arrayOffset() + length();
        int iArrayOffset2 = arrayOffset();
        while (true) {
            if (iArrayOffset2 < iArrayOffset) {
                byte b = this.value[iArrayOffset2];
                if (b >= 97 && b <= 122) {
                    z = false;
                    break;
                }
                iArrayOffset2++;
            } else {
                break;
            }
        }
        if (z) {
            return this;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length());
        int i = 0;
        int iArrayOffset3 = arrayOffset();
        while (i < bArrAllocateUninitializedArray.length) {
            bArrAllocateUninitializedArray[i] = toUpperCase(this.value[iArrayOffset3]);
            i++;
            iArrayOffset3++;
        }
        return new AsciiString(bArrAllocateUninitializedArray, false);
    }

    public AsciiString trim() {
        int iArrayOffset = arrayOffset();
        int length = (length() + arrayOffset()) - 1;
        while (iArrayOffset <= length && this.value[iArrayOffset] <= 32) {
            iArrayOffset++;
        }
        int i = length;
        while (i >= iArrayOffset && this.value[i] <= 32) {
            i--;
        }
        if (iArrayOffset == 0 && i == length) {
            return this;
        }
        return new AsciiString(this.value, iArrayOffset, (i - iArrayOffset) + 1, false);
    }

    public boolean contentEquals(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (charSequence.getClass() == AsciiString.class) {
            return equals(charSequence);
        }
        int iArrayOffset = arrayOffset();
        for (int i = 0; i < charSequence.length(); i++) {
            if (b2c(this.value[iArrayOffset]) != charSequence.charAt(i)) {
                return false;
            }
            iArrayOffset++;
        }
        return true;
    }

    public boolean matches(String str) {
        return Pattern.matches(str, this);
    }

    public AsciiString[] split(String str, int i) {
        return toAsciiStringArray(Pattern.compile(str).split(this, i));
    }

    public AsciiString[] split(char c) {
        ArrayList arrayList = InternalThreadLocalMap.get().arrayList();
        int length = length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (charAt(i2) == c) {
                if (i == i2) {
                    arrayList.add(EMPTY_STRING);
                } else {
                    arrayList.add(new AsciiString(this.value, arrayOffset() + i, i2 - i, false));
                }
                i = i2 + 1;
            }
        }
        if (i == 0) {
            arrayList.add(this);
        } else if (i != length) {
            arrayList.add(new AsciiString(this.value, arrayOffset() + i, length - i, false));
        } else {
            for (int size = arrayList.size() - 1; size >= 0 && ((AsciiString) arrayList.get(size)).isEmpty(); size--) {
                arrayList.remove(size);
            }
        }
        return (AsciiString[]) arrayList.toArray(new AsciiString[0]);
    }

    public int hashCode() {
        int i = this.hash;
        int i2 = i;
        if (i == 0) {
            int iHashCodeAscii = PlatformDependent.hashCodeAscii(this.value, this.offset, this.length);
            i2 = iHashCodeAscii;
            this.hash = iHashCodeAscii;
        }
        return i2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != AsciiString.class) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        AsciiString asciiString = (AsciiString) obj;
        return length() == asciiString.length() && hashCode() == asciiString.hashCode() && PlatformDependent.equals(array(), arrayOffset(), asciiString.array(), asciiString.arrayOffset(), length());
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.string;
        String str2 = str;
        if (str == null) {
            String string = toString(0);
            str2 = string;
            this.string = string;
        }
        return str2;
    }

    public String toString(int i) {
        return toString(i, length());
    }

    public String toString(int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 0) {
            return "";
        }
        if (MathUtil.isOutOfBounds(i, i3, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= srcIdx + length(", i3, ") <= srcLen(").append(length()).append(')').toString());
        }
        return new String(this.value, 0, i + this.offset, i3);
    }

    public boolean parseBoolean() {
        return this.length >= 1 && this.value[this.offset] != 0;
    }

    public char parseChar() {
        return parseChar(0);
    }

    public char parseChar(int i) {
        if (i + 1 >= length()) {
            throw new IndexOutOfBoundsException(w.a("2 bytes required to convert to character. index ", i, " would go out of bounds."));
        }
        int i2 = i + this.offset;
        return (char) ((b2c(this.value[i2]) << '\b') | b2c(this.value[i2 + 1]));
    }

    public short parseShort() {
        return parseShort(0, length(), 10);
    }

    public short parseShort(int i) {
        return parseShort(0, length(), i);
    }

    public short parseShort(int i, int i2) {
        return parseShort(i, i2, 10);
    }

    public short parseShort(int i, int i2, int i3) {
        int i4 = parseInt(i, i2, i3);
        short s = (short) i4;
        if (s == i4) {
            return s;
        }
        throw new NumberFormatException(subSequence(i, i2, false).toString());
    }

    public int parseInt() {
        return parseInt(0, length(), 10);
    }

    public int parseInt(int i) {
        return parseInt(0, length(), i);
    }

    public int parseInt(int i, int i2) {
        return parseInt(i, i2, 10);
    }

    public int parseInt(int i, int i2, int i3) {
        if (i3 < 2 || i3 > 36) {
            throw new NumberFormatException();
        }
        if (i == i2) {
            throw new NumberFormatException();
        }
        boolean z = byteAt(i) == 45;
        if (z) {
            int i4 = i + 1;
            if (i4 == i2) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
            i = i4;
        }
        return parseInt(i, i2, i3, z);
    }

    public long parseLong() {
        return parseLong(0, length(), 10);
    }

    public long parseLong(int i) {
        return parseLong(0, length(), i);
    }

    public long parseLong(int i, int i2) {
        return parseLong(i, i2, 10);
    }

    public long parseLong(int i, int i2, int i3) {
        if (i3 < 2 || i3 > 36) {
            throw new NumberFormatException();
        }
        if (i == i2) {
            throw new NumberFormatException();
        }
        boolean z = byteAt(i) == 45;
        if (z) {
            int i4 = i + 1;
            if (i4 == i2) {
                throw new NumberFormatException(subSequence(i, i2, false).toString());
            }
            i = i4;
        }
        return parseLong(i, i2, i3, z);
    }

    public float parseFloat() {
        return parseFloat(0, length());
    }

    public float parseFloat(int i, int i2) {
        return Float.parseFloat(toString(i, i2));
    }

    public double parseDouble() {
        return parseDouble(0, length());
    }

    public double parseDouble(int i, int i2) {
        return Double.parseDouble(toString(i, i2));
    }

    public AsciiString(ByteBuffer byteBuffer, int i, int i2, boolean z) {
        if (MathUtil.isOutOfBounds(i, i2, byteBuffer.capacity())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= start + length(", i2, ") <= value.capacity(").append(byteBuffer.capacity()).append(')').toString());
        }
        if (!byteBuffer.hasArray()) {
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i2);
            this.value = bArrAllocateUninitializedArray;
            int iPosition = byteBuffer.position();
            byteBuffer.get(bArrAllocateUninitializedArray, 0, i2);
            byteBuffer.position(iPosition);
            this.offset = 0;
        } else if (z) {
            int iArrayOffset = byteBuffer.arrayOffset() + i;
            this.value = Arrays.copyOfRange(byteBuffer.array(), iArrayOffset, iArrayOffset + i2);
            this.offset = 0;
        } else {
            this.value = byteBuffer.array();
            this.offset = i;
        }
        this.length = i2;
    }

    public void copy(int i, char[] cArr, int i2, int i3) {
        if (cArr == null) {
            throw new NullPointerException("dst");
        }
        if (MathUtil.isOutOfBounds(i, i3, length())) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= srcIdx(", i, ") <= srcIdx + length(", i3, ") <= srcLen(").append(length()).append(')').toString());
        }
        int i4 = i2 + i3;
        int iArrayOffset = arrayOffset() + i;
        while (i2 < i4) {
            cArr[i2] = b2c(this.value[iArrayOffset]);
            i2++;
            iArrayOffset++;
        }
    }

    public AsciiString(byte[] bArr, int i, int i2, boolean z) {
        if (z) {
            this.value = Arrays.copyOfRange(bArr, i, i + i2);
            this.offset = 0;
        } else {
            if (MathUtil.isOutOfBounds(i, i2, bArr.length)) {
                throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= start + length(", i2, ") <= value.length(").append(bArr.length).append(')').toString());
            }
            this.value = bArr;
            this.offset = i;
        }
        this.length = i2;
    }

    public AsciiString(char[] cArr, int i, int i2) {
        if (MathUtil.isOutOfBounds(i, i2, cArr.length)) {
            throw new IndexOutOfBoundsException(j.a("expected: 0 <= start(", i, ") <= start + length(", i2, ") <= value.length(").append(cArr.length).append(')').toString());
        }
        this.value = PlatformDependent.allocateUninitializedArray(i2);
        int i3 = 0;
        while (i3 < i2) {
            this.value[i3] = c2b(cArr[i]);
            i3++;
            i++;
        }
        this.offset = 0;
        this.length = i2;
    }
}
