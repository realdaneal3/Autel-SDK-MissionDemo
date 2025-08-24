package io.netty.handler.codec.compression;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2MTFAndRLE2StageEncoder.class */
final class Bzip2MTFAndRLE2StageEncoder {
    private final int[] bwtBlock;
    private final int bwtLength;
    private final boolean[] bwtValuesPresent;
    private final char[] mtfBlock;
    private int mtfLength;
    private final int[] mtfSymbolFrequencies = new int[Bzip2Constants.HUFFMAN_MAX_ALPHABET_SIZE];
    private int alphabetSize;

    public Bzip2MTFAndRLE2StageEncoder(int[] iArr, int i, boolean[] zArr) {
        this.bwtBlock = iArr;
        this.bwtLength = i;
        this.bwtValuesPresent = zArr;
        this.mtfBlock = new char[i + 1];
    }

    public void encode() {
        int i = this.bwtLength;
        boolean[] zArr = this.bwtValuesPresent;
        int[] iArr = this.bwtBlock;
        char[] cArr = this.mtfBlock;
        int[] iArr2 = this.mtfSymbolFrequencies;
        byte[] bArr = new byte[256];
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = new Bzip2MoveToFrontTable();
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (zArr[i3]) {
                int i4 = i2;
                i2 = i4 + 1;
                bArr[i3] = (byte) i4;
            }
        }
        int i5 = i2 + 1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            int iValueToFront = bzip2MoveToFrontTable.valueToFront(bArr[iArr[i10] & 255]);
            if (iValueToFront == 0) {
                i7++;
            } else {
                if (i7 > 0) {
                    int i11 = i7 - 1;
                    while (true) {
                        if ((i11 & 1) == 0) {
                            cArr[i6] = 0;
                            i8++;
                            i6++;
                        } else {
                            cArr[i6] = 1;
                            i9++;
                            i6++;
                        }
                        if (i11 <= 1) {
                            break;
                        } else {
                            i11 = (i11 - 2) >>> 1;
                        }
                    }
                    i7 = 0;
                }
                int i12 = i6;
                i6 = i12 + 1;
                int i13 = iValueToFront + 1;
                cArr[i12] = (char) i13;
                iArr2[i13] = iArr2[i13] + 1;
            }
        }
        if (i7 > 0) {
            int i14 = i7 - 1;
            while (true) {
                int i15 = i14;
                if ((i15 & 1) == 0) {
                    cArr[i6] = 0;
                    i8++;
                    i6++;
                } else {
                    cArr[i6] = 1;
                    i9++;
                    i6++;
                }
                if (i15 <= 1) {
                    break;
                } else {
                    i14 = (i15 - 2) >>> 1;
                }
            }
        }
        cArr[i6] = (char) i5;
        iArr2[i5] = iArr2[i5] + 1;
        iArr2[0] = iArr2[0] + i8;
        iArr2[1] = iArr2[1] + i9;
        this.mtfLength = i6 + 1;
        this.alphabetSize = i5 + 1;
    }

    public char[] mtfBlock() {
        return this.mtfBlock;
    }

    public int mtfLength() {
        return this.mtfLength;
    }

    public int mtfAlphabetSize() {
        return this.alphabetSize;
    }

    public int[] mtfSymbolFrequencies() {
        return this.mtfSymbolFrequencies;
    }
}
