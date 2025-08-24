package io.netty.handler.codec.compression;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/FastLz.class */
final class FastLz {
    private static final int MAX_DISTANCE = 8191;
    private static final int MAX_FARDISTANCE = 73725;
    private static final int HASH_LOG = 13;
    private static final int HASH_SIZE = 8192;
    private static final int HASH_MASK = 8191;
    private static final int MAX_COPY = 32;
    private static final int MAX_LEN = 264;
    private static final int MIN_RECOMENDED_LENGTH_FOR_LEVEL_2 = 65536;
    public static final int MAGIC_NUMBER = 4607066;
    public static final byte BLOCK_TYPE_NON_COMPRESSED = 0;
    public static final byte BLOCK_TYPE_COMPRESSED = 1;
    public static final byte BLOCK_WITHOUT_CHECKSUM = 0;
    public static final byte BLOCK_WITH_CHECKSUM = 16;
    public static final int OPTIONS_OFFSET = 3;
    public static final int CHECKSUM_OFFSET = 4;
    public static final int MAX_CHUNK_LENGTH = 65535;
    public static final int MIN_LENGTH_TO_COMPRESSION = 32;
    public static final int LEVEL_AUTO = 0;
    public static final int LEVEL_1 = 1;
    public static final int LEVEL_2 = 2;

    public static int calculateOutputBufferLength(int i) {
        return Math.max((int) (i * 1.06d), 66);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0176  */
    /* JADX WARN: Type inference failed for: r1v149, types: [int, long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int compress(byte[] r17, int r18, int r19, byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 1834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.FastLz.compress(byte[], int, int, byte[], int, int):int");
    }

    public static int decompress(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8 = (bArr[i] >> 5) + 1;
        if (i8 != 1 && i8 != 2) {
            throw new DecompressionException(String.format("invalid level: %d (expected: %d or %d)", Integer.valueOf(i8), 1, 2));
        }
        int i9 = 0;
        int i10 = 1;
        long j = bArr[i + 0] & 31;
        boolean z = true;
        do {
            int i11 = i5;
            long j2 = i11 >> 5;
            long j3 = (j & 31) << 8;
            if (i11 >= 32) {
                long j4 = j2 - 1;
                long j5 = j4;
                long j6 = i9;
                int i12 = (int) (j4 - j3);
                if (j4 == 6) {
                    if (i8 == 1) {
                        i10++;
                        j5 += bArr[i + r4] & 255;
                    } else {
                        do {
                            int i13 = i10;
                            i10 = i13 + 1;
                            i7 = bArr[i + i13] & 255;
                            j5 += i7;
                        } while (i7 == 255);
                    }
                }
                if (i8 == 1) {
                    int i14 = i10;
                    i10 = i14 + 1;
                    i6 = i12 - (bArr[i + i14] & 255);
                } else {
                    int i15 = i10;
                    i10 = i15 + 1;
                    int i16 = bArr[i + i15] & 255;
                    int i17 = i12 - i16;
                    if (i16 == 255 && j3 == 7936) {
                        long j7 = (bArr[i + i10] & 255) << 8;
                        i10 = i10 + 1 + 1;
                        i6 = (int) ((j6 - (j7 + (bArr[i + r5] & 255))) - 8191);
                    } else {
                        i6 = i17;
                    }
                }
                if (j6 + j5 + 3 > i4 || i6 - 1 < 0) {
                    return 0;
                }
                if (i10 < i2) {
                    int i18 = i10;
                    i10 = i18 + 1;
                    j = bArr[i + i18] & 255;
                    z = z;
                } else {
                    z = false;
                }
                if (i6 == i9) {
                    int i19 = i9;
                    byte b = bArr2[(i3 + i6) - 1];
                    int i20 = i9 + 1;
                    bArr2[i3 + i19] = b == true ? 1 : 0;
                    int i21 = i20 + 1;
                    bArr2[i3 + i20] = b == true ? 1 : 0;
                    int i22 = i21 + 1;
                    i9 = i22;
                    bArr2[i3 + i21] = b == true ? 1 : 0;
                    i5 = i22;
                    while (j5 != 0) {
                        int i23 = i9;
                        i9 = i23 + 1;
                        int i24 = i3 + i23;
                        byte b2 = b == true ? 1 : 0;
                        bArr2[i24] = b2;
                        j5--;
                        i5 = b2;
                    }
                } else {
                    int i25 = i9;
                    int i26 = i6 - 1;
                    int i27 = i9 + 1;
                    int i28 = i3 + i25;
                    int i29 = i26 + 1;
                    bArr2[i28] = bArr2[i3 + i26] == true ? 1 : 0;
                    int i30 = i27 + 1;
                    int i31 = i29 + 1;
                    bArr2[i3 + i27] = bArr2[i3 + i29] == true ? 1 : 0;
                    i9 = i30 + 1;
                    int i32 = i31 + 1;
                    byte b3 = bArr2[i3 + i31] == true ? 1 : 0;
                    bArr2[i3 + i30] = b3;
                    i5 = b3;
                    while (j5 != 0) {
                        int i33 = i32;
                        int i34 = i9;
                        i9 = i34 + 1;
                        i32++;
                        byte b4 = bArr2[i3 + i33] == true ? 1 : 0;
                        bArr2[i3 + i34] = b4;
                        j5--;
                        i5 = b4;
                    }
                }
            } else {
                long j8 = j + 1;
                if (i9 + j8 > i4 || i10 + j8 > i2) {
                    return 0;
                }
                long j9 = j8;
                int i35 = i10;
                int i36 = i9;
                i9 = i36 + 1;
                i10++;
                byte b5 = bArr[i + i35];
                bArr2[i3 + i36] = b5;
                i5 = b5;
                while (true) {
                    j = j9 - 1;
                    if (j == 0) {
                        break;
                    }
                    j9 = j;
                    int i37 = i10;
                    int i38 = i9;
                    i9 = i38 + 1;
                    i10++;
                    byte b6 = bArr[i + i37];
                    bArr2[i3 + i38] = b6;
                    i5 = b6;
                }
                z = i10 < i2;
                if (z) {
                    int i39 = i10;
                    i5 = i39 + 1;
                    i10 = i5;
                    j = bArr[i + i39] & 255;
                }
            }
        } while (z);
        return i9;
    }

    private static int hashFunction(byte[] bArr, int i) {
        int u16 = readU16(bArr, i);
        return (u16 ^ (readU16(bArr, i + 1) ^ (u16 >> 3))) & 8191;
    }

    private static int readU16(byte[] bArr, int i) {
        int i2 = i + 1;
        return i2 >= bArr.length ? bArr[i] & 255 : ((bArr[i2] & 255) << 8) | (bArr[i] & 255);
    }

    private FastLz() {
    }
}
