package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2HuffmanStageEncoder.class */
final class Bzip2HuffmanStageEncoder {
    private static final int HUFFMAN_HIGH_SYMBOL_COST = 15;
    private final Bzip2BitWriter writer;
    private final char[] mtfBlock;
    private final int mtfLength;
    private final int mtfAlphabetSize;
    private final int[] mtfSymbolFrequencies;
    private final int[][] huffmanCodeLengths;
    private final int[][] huffmanMergedCodeSymbols;
    private final byte[] selectors;

    public Bzip2HuffmanStageEncoder(Bzip2BitWriter bzip2BitWriter, char[] cArr, int i, int i2, int[] iArr) {
        this.writer = bzip2BitWriter;
        this.mtfBlock = cArr;
        this.mtfLength = i;
        this.mtfAlphabetSize = i2;
        this.mtfSymbolFrequencies = iArr;
        int iSelectTableCount = selectTableCount(i);
        this.huffmanCodeLengths = new int[iSelectTableCount][i2];
        this.huffmanMergedCodeSymbols = new int[iSelectTableCount][i2];
        this.selectors = new byte[((i + 50) - 1) / 50];
    }

    private static int selectTableCount(int i) {
        if (i >= 2400) {
            return 6;
        }
        if (i >= 1200) {
            return 5;
        }
        if (i >= 600) {
            return 4;
        }
        return i >= 200 ? 3 : 2;
    }

    private static void generateHuffmanCodeLengths(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = (iArr[i2] << 9) | i2;
        }
        Arrays.sort(iArr3);
        for (int i3 = 0; i3 < i; i3++) {
            iArr4[i3] = iArr3[i3] >>> 9;
        }
        Bzip2HuffmanAllocator.allocateHuffmanCodeLengths(iArr4, 20);
        for (int i4 = 0; i4 < i; i4++) {
            iArr2[iArr3[i4] & 511] = iArr4[i4];
        }
    }

    private void generateHuffmanOptimisationSeeds() {
        int i;
        int[][] iArr = this.huffmanCodeLengths;
        int[] iArr2 = this.mtfSymbolFrequencies;
        int i2 = this.mtfAlphabetSize;
        int length = iArr.length;
        int i3 = this.mtfLength;
        int i4 = -1;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = length - i5;
            int i7 = i3 / i6;
            int i8 = i4 + 1;
            int i9 = 0;
            while (true) {
                i = i9;
                if (i >= i7 || i4 >= i2 - 1) {
                    break;
                }
                int i10 = i4 + 1;
                i4 = i10;
                i9 = i + iArr2[i10];
            }
            if (i4 > i8 && i5 != 0 && i5 != length - 1 && (i6 & 1) == 0) {
                int i11 = i4;
                i4 = i11 - 1;
                i -= iArr2[i11];
            }
            int[] iArr3 = iArr[i5];
            for (int i12 = 0; i12 < i2; i12++) {
                if (i12 < i8 || i12 > i4) {
                    iArr3[i12] = 15;
                }
            }
            i3 -= i;
        }
    }

    private void optimiseSelectorsAndHuffmanTables(boolean z) {
        char[] cArr = this.mtfBlock;
        byte[] bArr = this.selectors;
        int[][] iArr = this.huffmanCodeLengths;
        int i = this.mtfLength;
        int i2 = this.mtfAlphabetSize;
        int length = iArr.length;
        int[][] iArr2 = new int[length][i2];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= i) {
                break;
            }
            int iMin = Math.min(i5 + 50, i) - 1;
            short[] sArr = new short[length];
            for (int i6 = i5; i6 <= iMin; i6++) {
                char c = cArr[i6];
                for (int i7 = 0; i7 < length; i7++) {
                    sArr[i7] = (short) (sArr[i7] + iArr[i7][c]);
                }
            }
            byte b = 0;
            short s = sArr[0];
            byte b2 = 1;
            while (true) {
                byte b3 = b2;
                if (b3 >= length) {
                    break;
                }
                short s2 = sArr[b3];
                if (s2 < s) {
                    s = s2;
                    b = b3;
                }
                b2 = (byte) (b3 + 1);
            }
            int[] iArr3 = iArr2[b];
            while (i5 <= iMin) {
                char c2 = cArr[i5];
                iArr3[c2] = iArr3[c2] + 1;
                i5++;
            }
            if (z) {
                bArr[i3] = b;
                i3++;
            }
            i4 = iMin + 1;
        }
        for (int i8 = 0; i8 < length; i8++) {
            generateHuffmanCodeLengths(i2, iArr2[i8], iArr[i8]);
        }
    }

    private void assignHuffmanCodeSymbols() {
        int[][] iArr = this.huffmanMergedCodeSymbols;
        int[][] iArr2 = this.huffmanCodeLengths;
        int i = this.mtfAlphabetSize;
        int length = iArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int[] iArr3 = iArr2[i2];
            int i3 = 32;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = iArr3[i5];
                if (i6 > i4) {
                    i4 = i6;
                }
                if (i6 < i3) {
                    i3 = i6;
                }
            }
            int i7 = 0;
            while (i3 <= i4) {
                for (int i8 = 0; i8 < i; i8++) {
                    if ((iArr2[i2][i8] & 255) == i3) {
                        iArr[i2][i8] = (i3 << 24) | i7;
                        i7++;
                    }
                }
                i7 <<= 1;
                i3++;
            }
        }
    }

    private void writeSelectorsAndHuffmanTables(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        byte[] bArr = this.selectors;
        int length = bArr.length;
        int[][] iArr = this.huffmanCodeLengths;
        int length2 = iArr.length;
        int i = this.mtfAlphabetSize;
        bzip2BitWriter.writeBits(byteBuf, 3, length2);
        bzip2BitWriter.writeBits(byteBuf, 15, length);
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = new Bzip2MoveToFrontTable();
        for (byte b : bArr) {
            bzip2BitWriter.writeUnary(byteBuf, bzip2MoveToFrontTable.valueToFront(b));
        }
        for (int[] iArr2 : iArr) {
            int i2 = iArr2[0];
            int i3 = i2;
            bzip2BitWriter.writeBits(byteBuf, 5, i2);
            int i4 = 0;
            while (i4 < i) {
                int i5 = i3;
                int i6 = iArr2[i4];
                int i7 = i5 < i6 ? 2 : 3;
                int iAbs = Math.abs(i6 - i3);
                while (true) {
                    int i8 = iAbs;
                    iAbs = i8 - 1;
                    if (i8 > 0) {
                        bzip2BitWriter.writeBits(byteBuf, 2, i7);
                    }
                }
                bzip2BitWriter.writeBoolean(byteBuf, false);
                i4++;
                i3 = i6;
            }
        }
    }

    private void writeBlockData(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        int[][] iArr = this.huffmanMergedCodeSymbols;
        byte[] bArr = this.selectors;
        char[] cArr = this.mtfBlock;
        int i = this.mtfLength;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            int i4 = i2;
            int iMin = Math.min(i3 + 50, i) - 1;
            i2++;
            int[] iArr2 = iArr[bArr[i4]];
            while (i3 <= iMin) {
                int i5 = i3;
                i3 = i5 + 1;
                int i6 = iArr2[cArr[i5]];
                bzip2BitWriter.writeBits(byteBuf, i6 >>> 24, i6);
            }
        }
    }

    public void encode(ByteBuf byteBuf) {
        generateHuffmanOptimisationSeeds();
        int i = 3;
        while (i >= 0) {
            optimiseSelectorsAndHuffmanTables(i == 0);
            i--;
        }
        assignHuffmanCodeSymbols();
        writeSelectorsAndHuffmanTables(byteBuf);
        writeBlockData(byteBuf);
    }
}
