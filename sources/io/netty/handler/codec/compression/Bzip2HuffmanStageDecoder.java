package io.netty.handler.codec.compression;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2HuffmanStageDecoder.class */
final class Bzip2HuffmanStageDecoder {
    private final Bzip2BitReader reader;
    public byte[] selectors;
    private final int[] minimumLengths;
    private final int[][] codeBases;
    private final int[][] codeLimits;
    private final int[][] codeSymbols;
    private int currentTable;
    public final int totalTables;
    public final int alphabetSize;
    public int currentSelector;
    public final byte[][] tableCodeLengths;
    public int currentGroup;
    public int currentAlpha;
    public boolean modifyLength;
    private int groupIndex = -1;
    private int groupPosition = -1;
    public final Bzip2MoveToFrontTable tableMTF = new Bzip2MoveToFrontTable();
    public int currentLength = -1;

    public Bzip2HuffmanStageDecoder(Bzip2BitReader bzip2BitReader, int i, int i2) {
        this.reader = bzip2BitReader;
        this.totalTables = i;
        this.alphabetSize = i2;
        this.minimumLengths = new int[i];
        this.codeBases = new int[i][25];
        this.codeLimits = new int[i][24];
        this.codeSymbols = new int[i][Bzip2Constants.HUFFMAN_MAX_ALPHABET_SIZE];
        this.tableCodeLengths = new byte[i][Bzip2Constants.HUFFMAN_MAX_ALPHABET_SIZE];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    /* JADX WARN: Type inference failed for: r17v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22, types: [int] */
    /* JADX WARN: Type inference failed for: r1v36, types: [int] */
    public void createHuffmanDecodingTables() {
        int i = this.alphabetSize;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            byte[][] bArr = this.tableCodeLengths;
            if (i3 >= bArr.length) {
                this.currentTable = this.selectors[0];
                return;
            }
            int[] iArr = this.codeBases[i2];
            int[] iArr2 = this.codeLimits[i2];
            int[] iArr3 = this.codeSymbols[i2];
            byte[] bArr2 = bArr[i2];
            byte bMin = 23;
            byte bMax = 0;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr2[i4];
                bMax = Math.max((int) b, (int) bMax);
                bMin = Math.min((int) b, (int) bMin);
            }
            this.minimumLengths[i2] = bMin;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = bArr2[i5] + 1;
                iArr[i6] = iArr[i6] + 1;
            }
            int i7 = iArr[0];
            for (int i8 = 1; i8 < 25; i8++) {
                int i9 = i7 + iArr[i8];
                i7 = i9;
                iArr[i8] = i9;
            }
            int i10 = 0;
            byte b2 = bMin;
            while (true) {
                byte b3 = b2;
                if (b3 > bMax) {
                    break;
                }
                ?? r1 = b3 + 1;
                int i11 = (iArr[r1] - iArr[b3]) + i10;
                iArr[b3] = i10 - iArr[b3];
                iArr2[b3] = i11 - 1;
                i10 = i11 << 1;
                b2 = r1;
            }
            int i12 = 0;
            for (byte b4 = bMin; b4 <= bMax; b4++) {
                for (int i13 = 0; i13 < i; i13++) {
                    if (bArr2[i13] == b4) {
                        iArr3[i12] = i13;
                        i12++;
                    }
                }
            }
            i2++;
        }
    }

    public int nextSymbol() {
        int i = this.groupPosition + 1;
        this.groupPosition = i;
        if (i % 50 == 0) {
            int i2 = this.groupIndex + 1;
            this.groupIndex = i2;
            byte[] bArr = this.selectors;
            if (i2 == bArr.length) {
                throw new DecompressionException("error decoding block");
            }
            this.currentTable = bArr[i2] & 255;
        }
        Bzip2BitReader bzip2BitReader = this.reader;
        int i3 = this.currentTable;
        int[] iArr = this.codeLimits[i3];
        int[] iArr2 = this.codeBases[i3];
        int[] iArr3 = this.codeSymbols[i3];
        int i4 = this.minimumLengths[i3];
        int bits = bzip2BitReader.readBits(i4);
        for (int i5 = i4; i5 <= 23; i5++) {
            if (bits <= iArr[i5]) {
                return iArr3[bits - iArr2[i5]];
            }
            bits = (bits << 1) | bzip2BitReader.readBits(1);
        }
        throw new DecompressionException("a valid code was not recognised");
    }
}
