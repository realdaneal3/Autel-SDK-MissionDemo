package io.netty.handler.codec.compression;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2DivSufSort.class */
final class Bzip2DivSufSort {
    private static final int STACK_SIZE = 64;
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int SS_BLOCKSIZE = 1024;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE = {-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
    private final int[] SA;
    private final byte[] T;
    private final int n;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2DivSufSort$PartitionResult.class */
    public static class PartitionResult {
        public final int first;
        public final int last;

        public PartitionResult(int i, int i2) {
            this.first = i;
            this.last = i2;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2DivSufSort$StackEntry.class */
    public static class StackEntry {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public StackEntry(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/compression/Bzip2DivSufSort$TRBudget.class */
    public static class TRBudget {
        public int budget;
        public int chance;

        public TRBudget(int i, int i2) {
            this.budget = i;
            this.chance = i2;
        }

        public boolean update(int i, int i2) {
            int i3 = this.budget - i2;
            this.budget = i3;
            if (i3 > 0) {
                return true;
            }
            int i4 = this.chance - 1;
            this.chance = i4;
            if (i4 == 0) {
                return false;
            }
            this.budget = i3 + i;
            return true;
        }
    }

    public Bzip2DivSufSort(byte[] bArr, int[] iArr, int i) {
        this.T = bArr;
        this.SA = iArr;
        this.n = i;
    }

    private static void swapElements(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr2[i2];
        iArr2[i2] = i3;
    }

    private int ssCompare(int i, int i2, int i3) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i4 = iArr[i + 1] + 2;
        int i5 = iArr[i2 + 1] + 2;
        int i6 = i3 + iArr[i];
        int i7 = i3 + iArr[i2];
        while (i6 < i4 && i7 < i5 && bArr[i6] == bArr[i7]) {
            i6++;
            i7++;
        }
        if (i6 >= i4) {
            return i7 < i5 ? -1 : 0;
        }
        if (i7 < i5) {
            return (bArr[i6] & 255) - (bArr[i7] & 255);
        }
        return 1;
    }

    private int ssCompareLast(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i6 = i4 + iArr[i2];
        int i7 = i4 + iArr[i3];
        int i8 = iArr[i3 + 1] + 2;
        while (i6 < i5 && i7 < i8 && bArr[i6] == bArr[i7]) {
            i6++;
            i7++;
        }
        if (i6 < i5) {
            if (i7 < i8) {
                return (bArr[i6] & 255) - (bArr[i7] & 255);
            }
            return 1;
        }
        if (i7 == i8) {
            return 1;
        }
        int i9 = i6 % i5;
        int i10 = iArr[i] + 2;
        while (i9 < i10 && i7 < i8 && bArr[i9] == bArr[i7]) {
            i9++;
            i7++;
        }
        if (i9 >= i10) {
            return i7 < i8 ? -1 : 0;
        }
        if (i7 < i8) {
            return (bArr[i9] & 255) - (bArr[i7] & 255);
        }
        return 1;
    }

    private void ssInsertionSort(int i, int i2, int i3, int i4) {
        int iSsCompare;
        int[] iArr = this.SA;
        for (int i5 = i3 - 2; i2 <= i5; i5--) {
            int i6 = iArr[i5];
            int i7 = i5 + 1;
            do {
                iSsCompare = ssCompare(i + i6, i + iArr[i7], i4);
                if (iSsCompare <= 0) {
                    break;
                }
                do {
                    iArr[i7 - 1] = iArr[i7];
                    int i8 = i7 + 1;
                    i7 = i8;
                    if (i8 >= i3) {
                        break;
                    }
                } while (iArr[i7] < 0);
            } while (i3 > i7);
            if (iSsCompare == 0) {
                iArr[i7] = iArr[i7] ^ (-1);
            }
            iArr[i7 - 1] = i6;
        }
    }

    private void ssFixdown(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i6 = iArr[i3 + i4];
        int i7 = bArr[i + iArr[i2 + i6]] & 255;
        while (true) {
            int i8 = (i4 * 2) + 1;
            int i9 = i8;
            if (i8 >= i5) {
                break;
            }
            int i10 = i9 + 1;
            int i11 = bArr[i + iArr[i2 + iArr[i3 + i9]]] & 255;
            int i12 = i11;
            int i13 = bArr[i + iArr[i2 + iArr[i3 + i10]]] & 255;
            if (i11 < i13) {
                i9 = i10;
                i12 = i13;
            }
            if (i12 <= i7) {
                break;
            }
            iArr[i3 + i4] = iArr[i3 + i9];
            i4 = i9;
        }
        iArr[i3 + i4] = i6;
    }

    private void ssHeapSort(int i, int i2, int i3, int i4) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i5 = i4 % 2;
        if (i5 == 0) {
            int i6 = i4 - 1;
            i4 = i6;
            int i7 = (i6 / 2) + i3;
            int i8 = i3 + i4;
            if ((bArr[i + iArr[i2 + iArr[i7]]] & 255) < (bArr[i + iArr[i2 + iArr[i8]]] & 255)) {
                swapElements(iArr, i8, iArr, i7);
            }
        }
        for (int i9 = (i4 / 2) - 1; i9 >= 0; i9--) {
            ssFixdown(i, i2, i3, i9, i4);
        }
        if (i5 == 0) {
            swapElements(iArr, i3, iArr, i3 + i4);
            ssFixdown(i, i2, i3, 0, i4);
        }
        for (int i10 = i4 - 1; i10 > 0; i10--) {
            int i11 = iArr[i3];
            int i12 = i3 + i10;
            iArr[i3] = iArr[i12];
            ssFixdown(i, i2, i3, 0, i10);
            iArr[i12] = i11;
        }
    }

    private int ssMedian3(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i8 = bArr[i + iArr[i2 + iArr[i3]]] & 255;
        int i9 = i8;
        int i10 = bArr[i + iArr[i2 + iArr[i4]]] & 255;
        int i11 = bArr[i + iArr[i2 + iArr[i5]]] & 255;
        if (i8 > i10) {
            i6 = i4;
            i7 = i10;
        } else {
            i6 = i3;
            i7 = i9;
            i3 = i4;
            i9 = i10;
        }
        return i9 > i11 ? i7 > i11 ? i6 : i5 : i3;
    }

    private int ssMedian5(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i11 = bArr[i + iArr[i2 + iArr[i3]]] & 255;
        int i12 = bArr[i + iArr[i2 + iArr[i4]]] & 255;
        int i13 = i12;
        int i14 = bArr[i + iArr[i2 + iArr[i5]]] & 255;
        int i15 = bArr[i + iArr[i2 + iArr[i6]]] & 255;
        int i16 = bArr[i + iArr[i2 + iArr[i7]]] & 255;
        if (i12 > i14) {
            i8 = i13;
            i9 = i4;
            i4 = i5;
            i13 = i14;
        } else {
            i8 = i14;
            i9 = i5;
        }
        if (i15 > i16) {
            i16 = i15;
            i15 = i16;
        } else {
            i7 = i6;
            i6 = i7;
        }
        if (i13 > i15) {
            int i17 = i16;
            i16 = i8;
            i10 = i9;
            i9 = i6;
            i8 = i17;
        } else {
            int i18 = i15;
            i4 = i7;
            i10 = i6;
            i13 = i18;
        }
        if (i11 > i8) {
            int i19 = i8;
            int i20 = i9;
            i9 = i3;
            i8 = i11;
            i3 = i20;
            i11 = i19;
        }
        if (i11 > i13) {
            i4 = i3;
            i13 = i11;
        } else {
            i10 = i9;
            i16 = i8;
        }
        return i16 > i13 ? i4 : i10;
    }

    private int ssPivot(int i, int i2, int i3, int i4) {
        int i5 = i4 - i3;
        int i6 = (i5 / 2) + i3;
        if (i5 <= 512) {
            if (i5 <= 32) {
                return ssMedian3(i, i2, i3, i6, i4 - 1);
            }
            int i7 = i5 >> 2;
            int i8 = i4 - 1;
            return ssMedian5(i, i2, i3, i3 + i7, i6, i8 - i7, i8);
        }
        int i9 = i5 >> 3;
        int i10 = i3 + i9;
        int i11 = i9 << 1;
        int i12 = i4 - 1;
        return ssMedian3(i, i2, ssMedian3(i, i2, i3, i10, i3 + i11), ssMedian3(i, i2, i6 - i9, i6, i6 + i9), ssMedian3(i, i2, i12 - i11, i12 - i9, i12));
    }

    private static int ssLog(int i) {
        return (i & 65280) != 0 ? LOG_2_TABLE[(i >> 8) & 255] + 8 : LOG_2_TABLE[i & 255];
    }

    private int ssSubstringPartition(int i, int i2, int i3, int i4) {
        int[] iArr = this.SA;
        int i5 = i2 - 1;
        while (true) {
            int i6 = i5 + 1;
            i5 = i6;
            if (i6 >= i3 || iArr[i + iArr[i5]] + i4 < iArr[i + iArr[i5] + 1] + 1) {
                do {
                    i3--;
                    if (i5 >= i3) {
                        break;
                    }
                } while (iArr[i + iArr[i3]] + i4 < iArr[i + iArr[i3] + 1] + 1);
                if (i3 <= i5) {
                    break;
                }
                int i7 = iArr[i3] ^ (-1);
                iArr[i3] = iArr[i5];
                iArr[i5] = i7;
            } else {
                iArr[i5] = iArr[i5] ^ (-1);
            }
        }
        if (i2 < i5) {
            iArr[i2] = iArr[i2] ^ (-1);
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v128 */
    /* JADX WARN: Type inference failed for: r1v21 */
    private void ssMultiKeyIntroSort(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        StackEntry[] stackEntryArr = new StackEntry[64];
        boolean z = false;
        int i7 = 0;
        int iSsLog = ssLog(i3 - i2);
        while (true) {
            int i8 = i3 - i2;
            if (i8 <= 8) {
                if (1 < i8) {
                    ssInsertionSort(i, i2, i3, i4);
                }
                if (i7 == 0) {
                    return;
                }
                int i9 = i7 - 1;
                i7 = i9;
                StackEntry stackEntry = stackEntryArr[i9];
                i2 = stackEntry.a;
                i3 = stackEntry.b;
                i4 = stackEntry.c;
                iSsLog = stackEntry.d;
            } else {
                int i10 = iSsLog;
                iSsLog = i10 - 1;
                if (i10 == 0) {
                    ssHeapSort(i4, i, i2, i8);
                }
                if (iSsLog < 0) {
                    int i11 = i2;
                    boolean z2 = (bArr[i4 + iArr[i + iArr[i11]]] & 255) == true ? 1 : 0;
                    boolean z3 = z;
                    int i12 = i11 + 1;
                    while (i12 < i3) {
                        int i13 = bArr[i4 + iArr[i + iArr[i12]]] & 255;
                        z3 = i13 == true ? 1 : 0;
                        if (i13 != z2) {
                            if (1 < i12 - i2) {
                                break;
                            }
                            i2 = i12;
                            z2 = z3;
                        }
                        i12++;
                        z3 = z3;
                        z2 = z2;
                    }
                    if ((bArr[(i4 + iArr[i + iArr[i2]]) - 1] & 255) < z2) {
                        i2 = ssSubstringPartition(i, i2, i12, i4);
                    }
                    int i14 = i12 - i2;
                    int i15 = i3 - i12;
                    if (i14 <= i15) {
                        if (1 < i14) {
                            stackEntryArr[i7] = new StackEntry(i12, i3, i4, -1);
                            i4++;
                            int iSsLog2 = ssLog(i14);
                            int i16 = i12;
                            z = z3;
                            i7++;
                            iSsLog = iSsLog2;
                            i3 = i16;
                        } else {
                            int i17 = i12;
                            z = z3;
                            iSsLog = -1;
                            i2 = i17;
                        }
                    } else if (1 < i15) {
                        stackEntryArr[i7] = new StackEntry(i2, i12, i4 + 1, ssLog(i14));
                        int i18 = i12;
                        z = z3;
                        i7++;
                        iSsLog = -1;
                        i2 = i18;
                    } else {
                        i4++;
                        int iSsLog3 = ssLog(i14);
                        int i19 = i12;
                        z = z3;
                        iSsLog = iSsLog3;
                        i3 = i19;
                    }
                } else {
                    int iSsPivot = ssPivot(i4, i, i2, i3);
                    int i20 = bArr[i4 + iArr[i + iArr[iSsPivot]]] & 255;
                    swapElements(iArr, i2, iArr, iSsPivot);
                    int i21 = i2 + 1;
                    boolean z4 = z;
                    while (i21 < i3) {
                        int i22 = bArr[i4 + iArr[i + iArr[i21]]] & 255;
                        z4 = i22 == true ? 1 : 0;
                        if (i22 != i20) {
                            break;
                        }
                        i21++;
                        z4 = z4;
                    }
                    if (i21 < i3 && z4 < i20) {
                        i5 = i21;
                        while (true) {
                            int i23 = i21 + 1;
                            i21 = i23;
                            if (i23 >= i3) {
                                break;
                            }
                            int i24 = bArr[i4 + iArr[i + iArr[i21]]] & 255;
                            z4 = i24 == true ? 1 : 0;
                            if (i24 > i20) {
                                break;
                            } else if (z4 == i20) {
                                swapElements(iArr, i21, iArr, i5);
                                i5++;
                            }
                        }
                    } else {
                        i5 = i21;
                    }
                    int i25 = i3 - 1;
                    z = z4;
                    while (i21 < i25) {
                        int i26 = bArr[i4 + iArr[i + iArr[i25]]] & 255;
                        z = i26 == true ? 1 : 0;
                        if (i26 != i20) {
                            break;
                        }
                        i25--;
                        z = z;
                    }
                    if (i21 < i25 && z > i20) {
                        i6 = i25;
                        while (true) {
                            int i27 = i25 - 1;
                            i25 = i27;
                            if (i21 >= i27) {
                                break;
                            }
                            int i28 = bArr[i4 + iArr[i + iArr[i25]]] & 255;
                            z = i28 == true ? 1 : 0;
                            if (i28 < i20) {
                                break;
                            } else if (z == i20) {
                                swapElements(iArr, i25, iArr, i6);
                                i6--;
                            }
                        }
                    } else {
                        i6 = i25;
                    }
                    while (i21 < i25) {
                        swapElements(iArr, i21, iArr, i25);
                        while (true) {
                            int i29 = i21 + 1;
                            i21 = i29;
                            if (i29 >= i25) {
                                break;
                            }
                            int i30 = bArr[i4 + iArr[i + iArr[i21]]] & 255;
                            z = i30 == true ? 1 : 0;
                            if (i30 > i20) {
                                break;
                            } else if (z == i20) {
                                swapElements(iArr, i21, iArr, i5);
                                i5++;
                            }
                        }
                        while (true) {
                            int i31 = i25 - 1;
                            i25 = i31;
                            if (i21 < i31) {
                                int i32 = bArr[i4 + iArr[i + iArr[i25]]] & 255;
                                z = i32 == true ? 1 : 0;
                                if (i32 >= i20) {
                                    if (z == i20) {
                                        swapElements(iArr, i25, iArr, i6);
                                        i6--;
                                    }
                                }
                            }
                        }
                    }
                    if (i5 <= i6) {
                        int i33 = i21 - 1;
                        int i34 = i5 - i2;
                        int i35 = i34;
                        int i36 = i21 - i5;
                        if (i34 > i36) {
                            i35 = i36;
                        }
                        int i37 = i21 - i35;
                        int i38 = i2;
                        while (i35 > 0) {
                            swapElements(iArr, i38, iArr, i37);
                            i35--;
                            i38++;
                            i37++;
                        }
                        int i39 = i6 - i33;
                        int i40 = (i3 - i6) - 1;
                        int i41 = i40;
                        if (i39 <= i40) {
                            i41 = i39;
                        }
                        int i42 = i3 - i41;
                        while (i41 > 0) {
                            swapElements(iArr, i21, iArr, i42);
                            i41--;
                            i21++;
                            i42++;
                        }
                        int i43 = i2 + i36;
                        int i44 = i3 - i39;
                        int iSsSubstringPartition = i20 <= (bArr[(i4 + iArr[i + iArr[i43]]) - 1] & 255) ? i43 : ssSubstringPartition(i, i43, i44, i4);
                        int i45 = i43 - i2;
                        int i46 = i3 - i44;
                        if (i45 <= i46) {
                            int i47 = i44 - iSsSubstringPartition;
                            if (i46 <= i47) {
                                int i48 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(iSsSubstringPartition, i44, i4 + 1, ssLog(i47));
                                i7 = i48 + 1;
                                stackEntryArr[i48] = new StackEntry(i44, i3, i4, iSsLog);
                                i3 = i43;
                            } else if (i45 <= i47) {
                                int i49 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(i44, i3, i4, iSsLog);
                                i7 = i49 + 1;
                                stackEntryArr[i49] = new StackEntry(iSsSubstringPartition, i44, i4 + 1, ssLog(i47));
                                i3 = i43;
                            } else {
                                int i50 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(i44, i3, i4, iSsLog);
                                i7 = i50 + 1;
                                stackEntryArr[i50] = new StackEntry(i2, i43, i4, iSsLog);
                                i4++;
                                iSsLog = ssLog(i47);
                                i2 = iSsSubstringPartition;
                                i3 = i44;
                            }
                        } else {
                            int i51 = i44 - iSsSubstringPartition;
                            if (i45 <= i51) {
                                int i52 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(iSsSubstringPartition, i44, i4 + 1, ssLog(i51));
                                i7 = i52 + 1;
                                stackEntryArr[i52] = new StackEntry(i2, i43, i4, iSsLog);
                                i2 = i44;
                            } else if (i46 <= i51) {
                                int i53 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(i2, i43, i4, iSsLog);
                                i7 = i53 + 1;
                                stackEntryArr[i53] = new StackEntry(iSsSubstringPartition, i44, i4 + 1, ssLog(i51));
                                i2 = i44;
                            } else {
                                int i54 = i7 + 1;
                                stackEntryArr[i7] = new StackEntry(i2, i43, i4, iSsLog);
                                i7 = i54 + 1;
                                stackEntryArr[i54] = new StackEntry(i44, i3, i4, iSsLog);
                                i4++;
                                iSsLog = ssLog(i51);
                                i2 = iSsSubstringPartition;
                                i3 = i44;
                            }
                        }
                    } else {
                        iSsLog++;
                        if ((bArr[(i4 + iArr[i + iArr[i2]]) - 1] & 255) < i20) {
                            int iSsSubstringPartition2 = ssSubstringPartition(i, i2, i3, i4);
                            i2 = iSsSubstringPartition2;
                            iSsLog = ssLog(i3 - iSsSubstringPartition2);
                        }
                        i4++;
                    }
                }
            }
        }
    }

    private static void ssBlockSwap(int[] iArr, int i, int[] iArr2, int i2, int i3) {
        while (i3 > 0) {
            swapElements(iArr, i, iArr2, i2);
            i3--;
            i++;
            i2++;
        }
    }

    private void ssMergeForward(int i, int[] iArr, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr2 = this.SA;
        int i7 = i4 - i3;
        int i8 = (i2 + i7) - 1;
        ssBlockSwap(iArr, i2, iArr2, i3, i7);
        int i9 = iArr2[i3];
        while (true) {
            int iSsCompare = ssCompare(i + iArr[i2], i + iArr2[i4], i6);
            if (iSsCompare < 0) {
                while (true) {
                    int i10 = i3 + 1;
                    iArr2[i3] = iArr[i2];
                    if (i8 <= i2) {
                        iArr[i2] = i9;
                        return;
                    }
                    int i11 = i2;
                    i2++;
                    iArr[i11] = iArr2[i10];
                    if (iArr[i2] >= 0) {
                        i3 = i10;
                        break;
                    }
                    i3 = i10;
                }
            } else if (iSsCompare > 0) {
                while (true) {
                    int i12 = i3 + 1;
                    iArr2[i3] = iArr2[i4];
                    int i13 = i4 + 1;
                    iArr2[i4] = iArr2[i12];
                    if (i5 <= i13) {
                        while (i2 < i8) {
                            int i14 = i12 + 1;
                            iArr2[i12] = iArr[i2];
                            iArr[i2] = iArr2[i14];
                            i12 = i14;
                            i2++;
                        }
                        iArr2[i12] = iArr[i2];
                        iArr[i2] = i9;
                        return;
                    }
                    if (iArr2[i13] >= 0) {
                        i3 = i12;
                        i4 = i13;
                        break;
                    } else {
                        i4 = i13;
                        i3 = i12;
                    }
                }
            } else {
                iArr2[i4] = iArr2[i4] ^ (-1);
                while (true) {
                    int i15 = i3 + 1;
                    iArr2[i3] = iArr[i2];
                    if (i8 <= i2) {
                        iArr[i2] = i9;
                        return;
                    }
                    int i16 = i2;
                    i2++;
                    iArr[i16] = iArr2[i15];
                    if (iArr[i2] >= 0) {
                        while (true) {
                            i3 = i15 + 1;
                            iArr2[i15] = iArr2[i4];
                            int i17 = i4 + 1;
                            iArr2[i4] = iArr2[i3];
                            if (i5 <= i17) {
                                while (i2 < i8) {
                                    int i18 = i3 + 1;
                                    iArr2[i3] = iArr[i2];
                                    iArr[i2] = iArr2[i18];
                                    i3 = i18;
                                    i2++;
                                }
                                iArr2[i3] = iArr[i2];
                                iArr[i2] = i9;
                                return;
                            }
                            if (iArr2[i17] >= 0) {
                                i4 = i17;
                                break;
                            } else {
                                i4 = i17;
                                i15 = i3;
                            }
                        }
                    } else {
                        i3 = i15;
                    }
                }
            }
        }
    }

    private void ssMergeBackward(int i, int[] iArr, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z;
        int i9;
        int[] iArr2 = this.SA;
        int i10 = i5 - i4;
        ssBlockSwap(iArr, i2, iArr2, i4, i10);
        boolean z2 = false;
        int i11 = (i2 + i10) - 1;
        int i12 = i11;
        if (iArr[i11] < 0) {
            z2 = true;
            i7 = i + (iArr[i12] ^ (-1));
        } else {
            i7 = i + iArr[i12];
        }
        int i13 = i4 - 1;
        int i14 = i13;
        if (iArr2[i13] < 0) {
            z = ((z2 ? 1 : 0) | 2) == true ? 1 : 0;
            i8 = i + (iArr2[i14] ^ (-1));
        } else {
            i8 = i + iArr2[i14];
            z = z2;
        }
        int i15 = i5 - 1;
        int i16 = i15;
        int i17 = iArr2[i15];
        while (true) {
            int iSsCompare = ssCompare(i7, i8, i6);
            if (iSsCompare > 0) {
                boolean z3 = z & true;
                z = z;
                if (z3) {
                    do {
                        int i18 = i12;
                        int i19 = i16;
                        i16--;
                        iArr2[i19] = iArr[i12];
                        i12--;
                        iArr[i18] = iArr2[i16];
                    } while (iArr[i12] < 0);
                    z = !z;
                }
                int i20 = i12;
                int i21 = i16 - 1;
                iArr2[i16] = iArr[i12];
                if (i20 <= i2) {
                    iArr[i12] = i17;
                    return;
                }
                int i22 = i12;
                i12--;
                iArr[i22] = iArr2[i21];
                if (iArr[i12] < 0) {
                    z |= true;
                    i16 = i21;
                    i7 = i + (iArr[i12] ^ (-1));
                } else {
                    i16 = i21;
                    i7 = i + iArr[i12];
                }
            } else if (iSsCompare < 0) {
                int i23 = (z ? 1 : 0) & 2;
                z = z;
                if (i23 != 0) {
                    do {
                        int i24 = i14;
                        int i25 = i16;
                        i16--;
                        iArr2[i25] = iArr2[i14];
                        i14--;
                        iArr2[i24] = iArr2[i16];
                    } while (iArr2[i14] < 0);
                    z = ((z ? 1 : 0) ^ 2) == true ? 1 : 0;
                }
                int i26 = i16 - 1;
                iArr2[i16] = iArr2[i14];
                int i27 = i14 - 1;
                iArr2[i14] = iArr2[i26];
                if (i27 < i3) {
                    while (i2 < i12) {
                        int i28 = i26 - 1;
                        iArr2[i26] = iArr[i12];
                        iArr[i12] = iArr2[i28];
                        i26 = i28;
                        i12--;
                    }
                    iArr2[i26] = iArr[i12];
                    iArr[i12] = i17;
                    return;
                }
                if (iArr2[i27] < 0) {
                    z = ((z ? 1 : 0) | 2) == true ? 1 : 0;
                    i14 = i27;
                    i16 = i26;
                    i8 = i + (iArr2[i27] ^ (-1));
                } else {
                    i14 = i27;
                    i16 = i26;
                    i8 = i + iArr2[i27];
                }
            } else {
                boolean z4 = z & true;
                boolean z5 = z;
                if (z4) {
                    do {
                        int i29 = i12;
                        int i30 = i16;
                        i16--;
                        iArr2[i30] = iArr[i12];
                        i12--;
                        iArr[i29] = iArr2[i16];
                    } while (iArr[i12] < 0);
                    z5 = !z;
                }
                int i31 = i12;
                int i32 = i16;
                int i33 = i16 - 1;
                iArr2[i32] = iArr[i12] ^ (-1);
                if (i31 <= i2) {
                    iArr[i12] = i17;
                    return;
                }
                int i34 = i12;
                i12--;
                iArr[i34] = iArr2[i33];
                int i35 = (z5 ? 1 : 0) & 2;
                boolean z6 = z5;
                if (i35 != 0) {
                    do {
                        int i36 = i14;
                        int i37 = i33;
                        i33--;
                        iArr2[i37] = iArr2[i14];
                        i14--;
                        iArr2[i36] = iArr2[i33];
                    } while (iArr2[i14] < 0);
                    z6 = ((z5 ? 1 : 0) ^ 2) == true ? 1 : 0;
                }
                int i38 = i33 - 1;
                iArr2[i33] = iArr2[i14];
                int i39 = i14 - 1;
                iArr2[i14] = iArr2[i38];
                if (i39 < i3) {
                    while (i2 < i12) {
                        int i40 = i38 - 1;
                        iArr2[i38] = iArr[i12];
                        iArr[i12] = iArr2[i40];
                        i38 = i40;
                        i12--;
                    }
                    iArr2[i38] = iArr[i12];
                    iArr[i12] = i17;
                    return;
                }
                if (iArr[i12] < 0) {
                    i9 = i + (iArr[i12] ^ (-1));
                    z = z6 | true;
                } else {
                    i9 = i + iArr[i12];
                    z = z6;
                }
                if (iArr2[i39] < 0) {
                    z = ((z ? 1 : 0) | 2) == true ? 1 : 0;
                    i8 = i + (iArr2[i39] ^ (-1));
                    int i41 = i9;
                    i14 = i39;
                    i16 = i38;
                    i7 = i41;
                } else {
                    i8 = i + iArr2[i39];
                    int i42 = i9;
                    i14 = i39;
                    i16 = i38;
                    i7 = i42;
                }
            }
        }
    }

    private static int getIDX(int i) {
        if (i < 0) {
            i ^= -1;
        }
        return i;
    }

    private void ssMergeCheckEqual(int i, int i2, int i3) {
        int[] iArr = this.SA;
        if (iArr[i3] < 0 || ssCompare(i + getIDX(iArr[i3 - 1]), i + iArr[i3], i2) != 0) {
            return;
        }
        iArr[i3] = iArr[i3] ^ (-1);
    }

    private void ssMerge(int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr2 = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = i4 - i3;
            if (i15 <= i6) {
                if (i2 < i3 && i3 < i4) {
                    ssMergeBackward(i, iArr, i5, i2, i3, i4, i7);
                }
                if ((i13 & 1) != 0) {
                    ssMergeCheckEqual(i, i7, i2);
                }
                if ((i13 & 2) != 0) {
                    ssMergeCheckEqual(i, i7, i4);
                }
                if (i14 == 0) {
                    return;
                }
                int i16 = i14 - 1;
                i14 = i16;
                StackEntry stackEntry = stackEntryArr[i16];
                i2 = stackEntry.a;
                i3 = stackEntry.b;
                i4 = stackEntry.c;
                i13 = stackEntry.d;
            } else {
                int i17 = i3 - i2;
                if (i17 <= i6) {
                    if (i2 < i3) {
                        ssMergeForward(i, iArr, i5, i2, i3, i4, i7);
                    }
                    if ((i13 & 1) != 0) {
                        ssMergeCheckEqual(i, i7, i2);
                    }
                    if ((i13 & 2) != 0) {
                        ssMergeCheckEqual(i, i7, i4);
                    }
                    if (i14 == 0) {
                        return;
                    }
                    int i18 = i14 - 1;
                    i14 = i18;
                    StackEntry stackEntry2 = stackEntryArr[i18];
                    i2 = stackEntry2.a;
                    i3 = stackEntry2.b;
                    i4 = stackEntry2.c;
                    i13 = stackEntry2.d;
                } else {
                    int i19 = 0;
                    int iMin = Math.min(i17, i15);
                    int i20 = iMin;
                    while (true) {
                        int i21 = iMin >> 1;
                        if (i20 <= 0) {
                            break;
                        }
                        if (ssCompare(i + getIDX(iArr2[i3 + i19 + i21]), i + getIDX(iArr2[((i3 - i19) - i21) - 1]), i7) < 0) {
                            int i22 = i21 + 1 + i19;
                            i12 = i21 - ((i20 & 1) ^ 1);
                            i19 = i22;
                        } else {
                            i12 = i21;
                        }
                        i20 = i12;
                        iMin = i20;
                    }
                    if (i19 > 0) {
                        int i23 = i3 - i19;
                        ssBlockSwap(iArr2, i23, iArr2, i3, i19);
                        int i24 = i3 + i19;
                        if (i24 < i4) {
                            if (iArr2[i24] < 0) {
                                i11 = i3;
                                while (iArr2[i11 - 1] < 0) {
                                    i11--;
                                }
                                iArr2[i24] = iArr2[i24] ^ (-1);
                            } else {
                                i11 = i3;
                            }
                            int i25 = i3;
                            while (iArr2[i25] < 0) {
                                i25++;
                            }
                            i8 = 1;
                            int i26 = i11;
                            i9 = i25;
                            i10 = i26;
                        } else {
                            i8 = 0;
                            i9 = i3;
                            i10 = i3;
                        }
                        if (i10 - i2 <= i4 - i9) {
                            int i27 = i14;
                            i14 = i27 + 1;
                            stackEntryArr[i27] = new StackEntry(i9, i24, i4, (i13 & 2) | (i8 & 1));
                            i13 &= 1;
                            i3 = i23;
                            i4 = i10;
                        } else {
                            if (i10 == i3 && i3 == i9) {
                                i8 <<= 1;
                            }
                            int i28 = i14;
                            i14 = i28 + 1;
                            stackEntryArr[i28] = new StackEntry(i2, i23, i10, (i13 & 1) | (i8 & 2));
                            i13 = (i13 & 2) | (i8 & 1);
                            i2 = i9;
                            i3 = i24;
                        }
                    } else {
                        if ((i13 & 1) != 0) {
                            ssMergeCheckEqual(i, i7, i2);
                        }
                        ssMergeCheckEqual(i, i7, i3);
                        if ((i13 & 2) != 0) {
                            ssMergeCheckEqual(i, i7, i4);
                        }
                        if (i14 == 0) {
                            return;
                        }
                        int i29 = i14 - 1;
                        i14 = i29;
                        StackEntry stackEntry3 = stackEntryArr[i29];
                        i2 = stackEntry3.a;
                        i3 = stackEntry3.b;
                        i4 = stackEntry3.c;
                        i13 = stackEntry3.d;
                    }
                }
            }
        }
    }

    private void subStringSort(int i, int i2, int i3, int[] iArr, int i4, int i5, int i6, boolean z, int i7) {
        int i8;
        int i9;
        int[] iArr2;
        int[] iArr3 = this.SA;
        if (z) {
            i2++;
        }
        int i10 = 0;
        int i11 = i2;
        while (true) {
            i8 = i11;
            int i12 = i8 + 1024;
            if (i12 >= i3) {
                break;
            }
            ssMultiKeyIntroSort(i, i8, i12, i6);
            int i13 = i3 - i12;
            int i14 = i13;
            if (i13 <= i5) {
                i14 = i5;
                i9 = i4;
                iArr2 = iArr;
            } else {
                i9 = i12;
                iArr2 = iArr3;
            }
            int i15 = 1024;
            int i16 = i10;
            while (true) {
                int i17 = i16;
                if ((i17 & 1) != 0) {
                    int i18 = i8;
                    int i19 = i18 - i15;
                    ssMerge(i, i19, i8, i18 + i15, iArr2, i9, i14, i6);
                    i15 <<= 1;
                    i16 = i17 >>> 1;
                    i8 = i19;
                }
            }
            i10++;
            i11 = i12;
        }
        ssMultiKeyIntroSort(i, i8, i3, i6);
        int i20 = 1024;
        while (i10 != 0) {
            if ((i10 & 1) != 0) {
                int i21 = i8 - i20;
                ssMerge(i, i21, i8, i3, iArr, i4, i5, i6);
                i8 = i21;
            }
            i20 <<= 1;
            i10 >>= 1;
        }
        if (z) {
            int i22 = iArr3[i2 - 1];
            int i23 = 1;
            while (i2 < i3) {
                if (iArr3[i2] >= 0) {
                    int iSsCompareLast = ssCompareLast(i, i + i22, i + iArr3[i2], i6, i7);
                    i23 = iSsCompareLast;
                    if (iSsCompareLast <= 0) {
                        break;
                    }
                }
                iArr3[i2 - 1] = iArr3[i2];
                i2++;
            }
            if (i23 == 0) {
                iArr3[i2] = iArr3[i2] ^ (-1);
            }
            iArr3[i2 - 1] = i22;
        }
    }

    private int trGetC(int i, int i2, int i3, int i4) {
        int i5 = i2 + i4;
        return i5 < i3 ? this.SA[i5] : this.SA[(((i2 - i) + i4) % (i3 - i)) + i];
    }

    private void trFixdown(int i, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.SA;
        int i7 = iArr[i4 + i5];
        int iTrGetC = trGetC(i, i2, i3, i7);
        while (true) {
            int i8 = (i5 * 2) + 1;
            int i9 = i8;
            if (i8 >= i6) {
                break;
            }
            int i10 = i9 + 1;
            int iTrGetC2 = trGetC(i, i2, i3, iArr[i4 + i9]);
            int i11 = iTrGetC2;
            int iTrGetC3 = trGetC(i, i2, i3, iArr[i4 + i10]);
            if (iTrGetC2 < iTrGetC3) {
                i9 = i10;
                i11 = iTrGetC3;
            }
            if (i11 <= iTrGetC) {
                break;
            }
            iArr[i4 + i5] = iArr[i4 + i9];
            i5 = i9;
        }
        iArr[i4 + i5] = i7;
    }

    private void trHeapSort(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.SA;
        int i6 = i5 % 2;
        if (i6 == 0) {
            int i7 = i5 - 1;
            i5 = i7;
            int i8 = (i7 / 2) + i4;
            int i9 = i4 + i5;
            if (trGetC(i, i2, i3, iArr[i8]) < trGetC(i, i2, i3, iArr[i9])) {
                swapElements(iArr, i9, iArr, i8);
            }
        }
        for (int i10 = (i5 / 2) - 1; i10 >= 0; i10--) {
            trFixdown(i, i2, i3, i4, i10, i5);
        }
        if (i6 == 0) {
            swapElements(iArr, i4, iArr, i4 + i5);
            trFixdown(i, i2, i3, i4, 0, i5);
        }
        for (int i11 = i5 - 1; i11 > 0; i11--) {
            int i12 = iArr[i4];
            int i13 = i4 + i11;
            iArr[i4] = iArr[i13];
            trFixdown(i, i2, i3, i4, 0, i11);
            iArr[i13] = i12;
        }
    }

    private void trInsertionSort(int i, int i2, int i3, int i4, int i5) {
        int iTrGetC;
        int[] iArr = this.SA;
        for (int i6 = i4 + 1; i6 < i5; i6++) {
            int i7 = iArr[i6];
            int i8 = i6 - 1;
            do {
                iTrGetC = trGetC(i, i2, i3, i7) - trGetC(i, i2, i3, iArr[i8]);
                if (iTrGetC >= 0) {
                    break;
                }
                do {
                    iArr[i8 + 1] = iArr[i8];
                    int i9 = i8 - 1;
                    i8 = i9;
                    if (i4 > i9) {
                        break;
                    }
                } while (iArr[i8] < 0);
            } while (i8 >= i4);
            if (iTrGetC == 0) {
                iArr[i8] = iArr[i8] ^ (-1);
            }
            iArr[i8 + 1] = i7;
        }
    }

    private static int trLog(int i) {
        return (i & (-65536)) != 0 ? (i & (-16777216)) != 0 ? LOG_2_TABLE[(i >> 24) & 255] + 24 : LOG_2_TABLE[(i >> 16) & 271] : (i & 65280) != 0 ? LOG_2_TABLE[(i >> 8) & 255] + 8 : LOG_2_TABLE[i & 255];
    }

    private int trMedian3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i, i2, i3, iArr[i4]);
        int i9 = iTrGetC;
        int iTrGetC2 = trGetC(i, i2, i3, iArr[i5]);
        int iTrGetC3 = trGetC(i, i2, i3, iArr[i6]);
        if (iTrGetC > iTrGetC2) {
            i7 = i5;
            i8 = iTrGetC2;
        } else {
            i7 = i4;
            i8 = i9;
            i4 = i5;
            i9 = iTrGetC2;
        }
        return i9 > iTrGetC3 ? i8 > iTrGetC3 ? i7 : i6 : i4;
    }

    private int trMedian5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i, i2, i3, iArr[i4]);
        int iTrGetC2 = trGetC(i, i2, i3, iArr[i5]);
        int i14 = iTrGetC2;
        int iTrGetC3 = trGetC(i, i2, i3, iArr[i6]);
        int iTrGetC4 = trGetC(i, i2, i3, iArr[i7]);
        int iTrGetC5 = trGetC(i, i2, i3, iArr[i8]);
        if (iTrGetC2 > iTrGetC3) {
            i9 = i14;
            i10 = i5;
            i5 = i6;
            i14 = iTrGetC3;
        } else {
            i9 = iTrGetC3;
            i10 = i6;
        }
        if (iTrGetC4 > iTrGetC5) {
            i11 = i8;
            i12 = iTrGetC4;
            iTrGetC4 = iTrGetC5;
        } else {
            i11 = i7;
            i12 = iTrGetC5;
            i7 = i8;
        }
        if (i14 > iTrGetC4) {
            int i15 = i12;
            i12 = i9;
            i13 = i10;
            i10 = i7;
            i9 = i15;
        } else {
            i5 = i11;
            i13 = i7;
            i14 = iTrGetC4;
        }
        if (iTrGetC > i9) {
            int i16 = i9;
            int i17 = i10;
            i10 = i4;
            i9 = iTrGetC;
            i4 = i17;
            iTrGetC = i16;
        }
        if (iTrGetC > i14) {
            i5 = i4;
            i14 = iTrGetC;
        } else {
            i13 = i10;
            i12 = i9;
        }
        return i12 > i14 ? i5 : i13;
    }

    private int trPivot(int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 - i4;
        int i7 = (i6 / 2) + i4;
        if (i6 <= 512) {
            if (i6 <= 32) {
                return trMedian3(i, i2, i3, i4, i7, i5 - 1);
            }
            int i8 = i6 >> 2;
            int i9 = i5 - 1;
            return trMedian5(i, i2, i3, i4, i4 + i8, i7, i9 - i8, i9);
        }
        int i10 = i6 >> 3;
        int i11 = i4 + i10;
        int i12 = i10 << 1;
        int i13 = i5 - 1;
        return trMedian3(i, i2, i3, trMedian3(i, i2, i3, i4, i11, i4 + i12), trMedian3(i, i2, i3, i7 - i10, i7, i7 + i10), trMedian3(i, i2, i3, i13 - i12, i13 - i10, i13));
    }

    private void lsUpdateGroup(int i, int i2, int i3) {
        int i4;
        int i5;
        int[] iArr = this.SA;
        while (i2 < i3) {
            if (iArr[i2] >= 0) {
                int i6 = i2;
                do {
                    iArr[i + iArr[i6]] = i6;
                    int i7 = i6 + 1;
                    i6 = i7;
                    if (i7 >= i3) {
                        break;
                    }
                } while (iArr[i6] >= 0);
                iArr[i2] = i2 - i6;
                if (i3 <= i6) {
                    return;
                } else {
                    i2 = i6;
                }
            }
            int i8 = i2;
            do {
                iArr[i8] = iArr[i8] ^ (-1);
                i4 = i8 + 1;
                i8 = i4;
            } while (iArr[i4] < 0);
            do {
                iArr[i + iArr[i2]] = i8;
                i5 = i2 + 1;
                i2 = i5;
            } while (i5 <= i8);
            i2 = i8 + 1;
        }
    }

    private void lsIntroSort(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int[] iArr = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int iTrGetC = 0;
        int i8 = 0;
        int iTrLog = trLog(i5 - i4);
        while (true) {
            int i9 = i5 - i4;
            if (i9 <= 8) {
                if (1 < i9) {
                    trInsertionSort(i, i2, i3, i4, i5);
                    lsUpdateGroup(i, i4, i5);
                } else if (i9 == 1) {
                    iArr[i4] = -1;
                }
                if (i8 == 0) {
                    return;
                }
                int i10 = i8 - 1;
                i8 = i10;
                StackEntry stackEntry = stackEntryArr[i10];
                i4 = stackEntry.a;
                i5 = stackEntry.b;
                iTrLog = stackEntry.c;
            } else {
                int i11 = iTrLog;
                iTrLog = i11 - 1;
                if (i11 == 0) {
                    trHeapSort(i, i2, i3, i4, i9);
                    int i12 = i5 - 1;
                    while (i4 < i12) {
                        iTrGetC = trGetC(i, i2, i3, iArr[i12]);
                        i12--;
                        while (i4 <= i12 && trGetC(i, i2, i3, iArr[i12]) == iTrGetC) {
                            iArr[i12] = iArr[i12] ^ (-1);
                            i12--;
                        }
                    }
                    int i13 = i8;
                    lsUpdateGroup(i, i4, i5);
                    if (i13 == 0) {
                        return;
                    }
                    int i14 = i8 - 1;
                    i8 = i14;
                    StackEntry stackEntry2 = stackEntryArr[i14];
                    i4 = stackEntry2.a;
                    i5 = stackEntry2.b;
                    iTrLog = stackEntry2.c;
                } else {
                    swapElements(iArr, i4, iArr, trPivot(i, i2, i3, i4, i5));
                    int iTrGetC2 = trGetC(i, i2, i3, iArr[i4]);
                    int i15 = i4 + 1;
                    while (i15 < i5) {
                        int iTrGetC3 = trGetC(i, i2, i3, iArr[i15]);
                        iTrGetC = iTrGetC3;
                        if (iTrGetC3 != iTrGetC2) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i15 < i5 && iTrGetC < iTrGetC2) {
                        i6 = i15;
                        while (true) {
                            int i16 = i15 + 1;
                            i15 = i16;
                            if (i16 >= i5) {
                                break;
                            }
                            int iTrGetC4 = trGetC(i, i2, i3, iArr[i15]);
                            iTrGetC = iTrGetC4;
                            if (iTrGetC4 > iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i15, iArr, i6);
                                i6++;
                            }
                        }
                    } else {
                        i6 = i15;
                    }
                    int i17 = i5 - 1;
                    while (i15 < i17) {
                        int iTrGetC5 = trGetC(i, i2, i3, iArr[i17]);
                        iTrGetC = iTrGetC5;
                        if (iTrGetC5 != iTrGetC2) {
                            break;
                        } else {
                            i17--;
                        }
                    }
                    if (i15 < i17 && iTrGetC > iTrGetC2) {
                        i7 = i17;
                        while (true) {
                            int i18 = i17 - 1;
                            i17 = i18;
                            if (i15 >= i18) {
                                break;
                            }
                            int iTrGetC6 = trGetC(i, i2, i3, iArr[i17]);
                            iTrGetC = iTrGetC6;
                            if (iTrGetC6 < iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i17, iArr, i7);
                                i7--;
                            }
                        }
                    } else {
                        i7 = i17;
                    }
                    while (i15 < i17) {
                        swapElements(iArr, i15, iArr, i17);
                        while (true) {
                            int i19 = i15 + 1;
                            i15 = i19;
                            if (i19 >= i17) {
                                break;
                            }
                            int iTrGetC7 = trGetC(i, i2, i3, iArr[i15]);
                            iTrGetC = iTrGetC7;
                            if (iTrGetC7 > iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i15, iArr, i6);
                                i6++;
                            }
                        }
                        while (true) {
                            int i20 = i17 - 1;
                            i17 = i20;
                            if (i15 < i20) {
                                int iTrGetC8 = trGetC(i, i2, i3, iArr[i17]);
                                iTrGetC = iTrGetC8;
                                if (iTrGetC8 >= iTrGetC2) {
                                    if (iTrGetC == iTrGetC2) {
                                        swapElements(iArr, i17, iArr, i7);
                                        i7--;
                                    }
                                }
                            }
                        }
                    }
                    if (i6 <= i7) {
                        int i21 = i15 - 1;
                        int i22 = i6 - i4;
                        int i23 = i22;
                        int i24 = i15 - i6;
                        if (i22 > i24) {
                            i23 = i24;
                        }
                        int i25 = i15 - i23;
                        int i26 = i4;
                        while (i23 > 0) {
                            swapElements(iArr, i26, iArr, i25);
                            i23--;
                            i26++;
                            i25++;
                        }
                        int i27 = i7 - i21;
                        int i28 = (i5 - i7) - 1;
                        int i29 = i28;
                        if (i27 <= i28) {
                            i29 = i27;
                        }
                        int i30 = i5 - i29;
                        while (i29 > 0) {
                            swapElements(iArr, i15, iArr, i30);
                            i29--;
                            i15++;
                            i30++;
                        }
                        int i31 = i4 + i24;
                        int i32 = i5 - i27;
                        int i33 = i31 - 1;
                        for (int i34 = i4; i34 < i31; i34++) {
                            iArr[i + iArr[i34]] = i33;
                        }
                        if (i32 < i5) {
                            int i35 = i32 - 1;
                            for (int i36 = i31; i36 < i32; i36++) {
                                iArr[i + iArr[i36]] = i35;
                            }
                        }
                        if (i32 - i31 == 1) {
                            iArr[i31] = -1;
                        }
                        if (i31 - i4 <= i5 - i32) {
                            if (i4 < i31) {
                                stackEntryArr[i8] = new StackEntry(i32, i5, iTrLog, 0);
                                i8++;
                                i5 = i31;
                            } else {
                                i4 = i32;
                            }
                        } else if (i32 < i5) {
                            stackEntryArr[i8] = new StackEntry(i4, i31, iTrLog, 0);
                            i8++;
                            i4 = i32;
                        } else {
                            i5 = i31;
                        }
                    } else {
                        if (i8 == 0) {
                            return;
                        }
                        int i37 = i8 - 1;
                        i8 = i37;
                        StackEntry stackEntry3 = stackEntryArr[i37];
                        i4 = stackEntry3.a;
                        i5 = stackEntry3.b;
                        iTrLog = stackEntry3.c;
                    }
                }
            }
        }
    }

    private void lsSort(int i, int i2, int i3) {
        int i4 = i;
        int[] iArr = this.SA;
        int i5 = i3;
        while (true) {
            int i6 = i4 + i5;
            if ((-i2) >= iArr[0]) {
                return;
            }
            int i7 = 0;
            int i8 = 0;
            do {
                int i9 = iArr[i7];
                if (i9 < 0) {
                    i7 -= i9;
                    i8 += i9;
                } else {
                    if (i8 != 0) {
                        iArr[i7 + i8] = i8;
                        i8 = 0;
                    }
                    int i10 = iArr[i + i9] + 1;
                    lsIntroSort(i, i6, i + i2, i7, i10);
                    i7 = i10;
                }
            } while (i7 < i2);
            if (i8 != 0) {
                iArr[i7 + i8] = i8;
            }
            int i11 = i6 - i;
            if (i2 < i11) {
                int i12 = 0;
                do {
                    int i13 = iArr[i12];
                    if (i13 < 0) {
                        i12 -= i13;
                    } else {
                        int i14 = iArr[i + i13] + 1;
                        while (i12 < i14) {
                            iArr[i + iArr[i12]] = i12;
                            i12++;
                        }
                        i12 = i14;
                    }
                } while (i12 < i2);
                return;
            }
            i4 = i6;
            i5 = i11;
        }
    }

    private PartitionResult trPartition(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int iTrGetC;
        int iTrGetC2;
        int iTrGetC3;
        int[] iArr = this.SA;
        int i9 = 0;
        int i10 = i4;
        while (i10 < i5) {
            int iTrGetC4 = trGetC(i, i2, i3, iArr[i10]);
            i9 = iTrGetC4;
            if (iTrGetC4 != i6) {
                break;
            }
            i10++;
        }
        if (i10 < i5 && i9 < i6) {
            i7 = i10;
            while (true) {
                int i11 = i10 + 1;
                i10 = i11;
                if (i11 >= i5) {
                    break;
                }
                int iTrGetC5 = trGetC(i, i2, i3, iArr[i10]);
                i9 = iTrGetC5;
                if (iTrGetC5 > i6) {
                    break;
                }
                if (i9 == i6) {
                    swapElements(iArr, i10, iArr, i7);
                    i7++;
                }
            }
        } else {
            i7 = i10;
        }
        int i12 = i5 - 1;
        while (i10 < i12) {
            int iTrGetC6 = trGetC(i, i2, i3, iArr[i12]);
            i9 = iTrGetC6;
            if (iTrGetC6 != i6) {
                break;
            }
            i12--;
        }
        if (i10 >= i12 || i9 <= i6) {
            i8 = i12;
        } else {
            i8 = i12;
            while (true) {
                int i13 = i12 - 1;
                i12 = i13;
                if (i10 >= i13 || (iTrGetC3 = trGetC(i, i2, i3, iArr[i12])) < i6) {
                    break;
                }
                if (iTrGetC3 == i6) {
                    swapElements(iArr, i12, iArr, i8);
                    i8--;
                }
            }
        }
        while (i10 < i12) {
            swapElements(iArr, i10, iArr, i12);
            while (true) {
                int i14 = i10 + 1;
                i10 = i14;
                if (i14 >= i12 || (iTrGetC2 = trGetC(i, i2, i3, iArr[i10])) > i6) {
                    break;
                }
                if (iTrGetC2 == i6) {
                    swapElements(iArr, i10, iArr, i7);
                    i7++;
                }
            }
            while (true) {
                int i15 = i12 - 1;
                i12 = i15;
                if (i10 >= i15 || (iTrGetC = trGetC(i, i2, i3, iArr[i12])) < i6) {
                    break;
                }
                if (iTrGetC == i6) {
                    swapElements(iArr, i12, iArr, i8);
                    i8--;
                }
            }
        }
        if (i7 <= i8) {
            int i16 = i10 - 1;
            int i17 = i7 - i4;
            int i18 = i17;
            int i19 = i10 - i7;
            if (i17 > i19) {
                i18 = i19;
            }
            int i20 = i10 - i18;
            int i21 = i4;
            while (i18 > 0) {
                swapElements(iArr, i21, iArr, i20);
                i18--;
                i21++;
                i20++;
            }
            int i22 = i8 - i16;
            int i23 = (i5 - i8) - 1;
            int i24 = i23;
            if (i22 <= i23) {
                i24 = i22;
            }
            int i25 = i5 - i24;
            while (i24 > 0) {
                swapElements(iArr, i10, iArr, i25);
                i24--;
                i10++;
                i25++;
            }
            i4 += i19;
            i5 -= i22;
        }
        return new PartitionResult(i4, i5);
    }

    private void trCopy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.SA;
        int i8 = i5 - 1;
        int i9 = i4 - 1;
        while (i3 <= i9) {
            int i10 = iArr[i3] - i7;
            int i11 = i10;
            if (i10 < 0) {
                i11 = (i2 - i) + i11;
            }
            int i12 = i + i11;
            if (iArr[i12] == i8) {
                int i13 = i9 + 1;
                i9 = i13;
                iArr[i13] = i11;
                iArr[i12] = i9;
            }
            i3++;
        }
        int i14 = i6 - 1;
        int i15 = i9 + 1;
        while (i15 < i5) {
            int i16 = iArr[i14] - i7;
            int i17 = i16;
            if (i16 < 0) {
                i17 = (i2 - i) + i17;
            }
            int i18 = i + i17;
            if (iArr[i18] == i8) {
                int i19 = i5 - 1;
                i5 = i19;
                iArr[i19] = i17;
                iArr[i18] = i5;
            }
            i14--;
        }
    }

    private void trIntroSort(int i, int i2, int i3, int i4, int i5, TRBudget tRBudget, int i6) {
        int i7;
        int i8;
        int i9;
        int[] iArr = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int iTrGetC = 0;
        int i10 = 0;
        int iTrLog = trLog(i5 - i4);
        while (true) {
            if (iTrLog >= 0) {
                int i11 = i5 - i4;
                if (i11 > 8) {
                    int i12 = iTrLog;
                    iTrLog = i12 - 1;
                    if (i12 != 0) {
                        swapElements(iArr, i4, iArr, trPivot(i, i2, i3, i4, i5));
                        int iTrGetC2 = trGetC(i, i2, i3, iArr[i4]);
                        int i13 = i4 + 1;
                        while (i13 < i5) {
                            int iTrGetC3 = trGetC(i, i2, i3, iArr[i13]);
                            iTrGetC = iTrGetC3;
                            if (iTrGetC3 != iTrGetC2) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        if (i13 < i5 && iTrGetC < iTrGetC2) {
                            i8 = i13;
                            while (true) {
                                int i14 = i13 + 1;
                                i13 = i14;
                                if (i14 >= i5) {
                                    break;
                                }
                                int iTrGetC4 = trGetC(i, i2, i3, iArr[i13]);
                                iTrGetC = iTrGetC4;
                                if (iTrGetC4 > iTrGetC2) {
                                    break;
                                } else if (iTrGetC == iTrGetC2) {
                                    swapElements(iArr, i13, iArr, i8);
                                    i8++;
                                }
                            }
                        } else {
                            i8 = i13;
                        }
                        int i15 = i5 - 1;
                        while (i13 < i15) {
                            int iTrGetC5 = trGetC(i, i2, i3, iArr[i15]);
                            iTrGetC = iTrGetC5;
                            if (iTrGetC5 != iTrGetC2) {
                                break;
                            } else {
                                i15--;
                            }
                        }
                        if (i13 < i15 && iTrGetC > iTrGetC2) {
                            i9 = i15;
                            while (true) {
                                int i16 = i15 - 1;
                                i15 = i16;
                                if (i13 >= i16) {
                                    break;
                                }
                                int iTrGetC6 = trGetC(i, i2, i3, iArr[i15]);
                                iTrGetC = iTrGetC6;
                                if (iTrGetC6 < iTrGetC2) {
                                    break;
                                } else if (iTrGetC == iTrGetC2) {
                                    swapElements(iArr, i15, iArr, i9);
                                    i9--;
                                }
                            }
                        } else {
                            i9 = i15;
                        }
                        while (i13 < i15) {
                            swapElements(iArr, i13, iArr, i15);
                            while (true) {
                                int i17 = i13 + 1;
                                i13 = i17;
                                if (i17 >= i15) {
                                    break;
                                }
                                int iTrGetC7 = trGetC(i, i2, i3, iArr[i13]);
                                iTrGetC = iTrGetC7;
                                if (iTrGetC7 > iTrGetC2) {
                                    break;
                                } else if (iTrGetC == iTrGetC2) {
                                    swapElements(iArr, i13, iArr, i8);
                                    i8++;
                                }
                            }
                            while (true) {
                                int i18 = i15 - 1;
                                i15 = i18;
                                if (i13 < i18) {
                                    int iTrGetC8 = trGetC(i, i2, i3, iArr[i15]);
                                    iTrGetC = iTrGetC8;
                                    if (iTrGetC8 >= iTrGetC2) {
                                        if (iTrGetC == iTrGetC2) {
                                            swapElements(iArr, i15, iArr, i9);
                                            i9--;
                                        }
                                    }
                                }
                            }
                        }
                        if (i8 <= i9) {
                            int i19 = i13 - 1;
                            int i20 = i8 - i4;
                            int i21 = i20;
                            int i22 = i13 - i8;
                            if (i20 > i22) {
                                i21 = i22;
                            }
                            int i23 = i13 - i21;
                            int i24 = i4;
                            while (i21 > 0) {
                                swapElements(iArr, i24, iArr, i23);
                                i21--;
                                i24++;
                                i23++;
                            }
                            int i25 = i9 - i19;
                            int i26 = (i5 - i9) - 1;
                            int i27 = i26;
                            if (i25 <= i26) {
                                i27 = i25;
                            }
                            int i28 = i5 - i27;
                            while (i27 > 0) {
                                swapElements(iArr, i13, iArr, i28);
                                i27--;
                                i13++;
                                i28++;
                            }
                            int i29 = i4 + i22;
                            int i30 = i5 - i25;
                            int iTrLog2 = iArr[i + iArr[i29]] != iTrGetC2 ? trLog(i30 - i29) : -1;
                            int i31 = i29 - 1;
                            for (int i32 = i4; i32 < i29; i32++) {
                                iArr[i + iArr[i32]] = i31;
                            }
                            if (i30 < i5) {
                                int i33 = i30 - 1;
                                for (int i34 = i29; i34 < i30; i34++) {
                                    iArr[i + iArr[i34]] = i33;
                                }
                            }
                            int i35 = i29 - i4;
                            int i36 = i5 - i30;
                            if (i35 <= i36) {
                                int i37 = i30 - i29;
                                if (i36 <= i37) {
                                    if (1 < i35) {
                                        int i38 = i10;
                                        int i39 = i38 + 1;
                                        stackEntryArr[i38] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i10 = i39 + 1;
                                        stackEntryArr[i39] = new StackEntry(i2, i30, i5, iTrLog);
                                        i5 = i29;
                                    } else if (1 < i36) {
                                        int i40 = i10;
                                        i10 = i40 + 1;
                                        stackEntryArr[i40] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i4 = i30;
                                    } else if (1 < i37) {
                                        i2++;
                                        i4 = i29;
                                        i5 = i30;
                                        iTrLog = iTrLog2;
                                    } else {
                                        if (i10 == 0) {
                                            return;
                                        }
                                        int i41 = i10 - 1;
                                        i10 = i41;
                                        StackEntry stackEntry = stackEntryArr[i41];
                                        i2 = stackEntry.a;
                                        i4 = stackEntry.b;
                                        i5 = stackEntry.c;
                                        iTrLog = stackEntry.d;
                                    }
                                } else if (i35 <= i37) {
                                    if (1 < i35) {
                                        int i42 = i10;
                                        int i43 = i42 + 1;
                                        stackEntryArr[i42] = new StackEntry(i2, i30, i5, iTrLog);
                                        i10 = i43 + 1;
                                        stackEntryArr[i43] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i5 = i29;
                                    } else if (1 < i37) {
                                        stackEntryArr[i10] = new StackEntry(i2, i30, i5, iTrLog);
                                        i2++;
                                        i10++;
                                        i4 = i29;
                                        i5 = i30;
                                        iTrLog = iTrLog2;
                                    } else {
                                        i4 = i30;
                                    }
                                } else if (1 < i37) {
                                    int i44 = i10 + 1;
                                    stackEntryArr[i10] = new StackEntry(i2, i30, i5, iTrLog);
                                    i10 = i44 + 1;
                                    stackEntryArr[i44] = new StackEntry(i2, i4, i29, iTrLog);
                                    i2++;
                                    i4 = i29;
                                    i5 = i30;
                                    iTrLog = iTrLog2;
                                } else {
                                    stackEntryArr[i10] = new StackEntry(i2, i30, i5, iTrLog);
                                    i10++;
                                    i5 = i29;
                                }
                            } else {
                                int i45 = i30 - i29;
                                if (i35 <= i45) {
                                    if (1 < i36) {
                                        int i46 = i10;
                                        int i47 = i46 + 1;
                                        stackEntryArr[i46] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i10 = i47 + 1;
                                        stackEntryArr[i47] = new StackEntry(i2, i4, i29, iTrLog);
                                        i4 = i30;
                                    } else if (1 < i35) {
                                        int i48 = i10;
                                        i10 = i48 + 1;
                                        stackEntryArr[i48] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i5 = i29;
                                    } else if (1 < i45) {
                                        i2++;
                                        i4 = i29;
                                        i5 = i30;
                                        iTrLog = iTrLog2;
                                    } else {
                                        stackEntryArr[i10] = new StackEntry(i2, i4, i5, iTrLog);
                                        i10++;
                                    }
                                } else if (i36 <= i45) {
                                    if (1 < i36) {
                                        int i49 = i10;
                                        int i50 = i49 + 1;
                                        stackEntryArr[i49] = new StackEntry(i2, i4, i29, iTrLog);
                                        i10 = i50 + 1;
                                        stackEntryArr[i50] = new StackEntry(i2 + 1, i29, i30, iTrLog2);
                                        i4 = i30;
                                    } else if (1 < i45) {
                                        stackEntryArr[i10] = new StackEntry(i2, i4, i29, iTrLog);
                                        i2++;
                                        i10++;
                                        i4 = i29;
                                        i5 = i30;
                                        iTrLog = iTrLog2;
                                    } else {
                                        i5 = i29;
                                    }
                                } else if (1 < i45) {
                                    int i51 = i10 + 1;
                                    stackEntryArr[i10] = new StackEntry(i2, i4, i29, iTrLog);
                                    i10 = i51 + 1;
                                    stackEntryArr[i51] = new StackEntry(i2, i30, i5, iTrLog);
                                    i2++;
                                    i4 = i29;
                                    i5 = i30;
                                    iTrLog = iTrLog2;
                                } else {
                                    stackEntryArr[i10] = new StackEntry(i2, i4, i29, iTrLog);
                                    i10++;
                                    i4 = i30;
                                }
                            }
                        } else {
                            if (!tRBudget.update(i6, i11)) {
                                break;
                            }
                            iTrLog++;
                            i2++;
                        }
                    } else {
                        if (!tRBudget.update(i6, i11)) {
                            break;
                        }
                        trHeapSort(i, i2, i3, i4, i11);
                        int i52 = i5 - 1;
                        while (i4 < i52) {
                            iTrGetC = trGetC(i, i2, i3, iArr[i52]);
                            i52--;
                            while (i4 <= i52) {
                                if (trGetC(i, i2, i3, iArr[i52]) == iTrGetC) {
                                    iArr[i52] = iArr[i52] ^ (-1);
                                    i52--;
                                }
                            }
                        }
                        iTrLog = -3;
                    }
                } else {
                    if (!tRBudget.update(i6, i11)) {
                        break;
                    }
                    trInsertionSort(i, i2, i3, i4, i5);
                    iTrLog = -3;
                }
            } else if (iTrLog == -1) {
                if (!tRBudget.update(i6, i5 - i4)) {
                    break;
                }
                int i53 = i4;
                int i54 = i2 - 1;
                PartitionResult partitionResultTrPartition = trPartition(i, i54, i3, i4, i5, i5 - 1);
                int i55 = partitionResultTrPartition.first;
                int i56 = partitionResultTrPartition.last;
                if (i53 < i55 || i56 < i5) {
                    if (i55 < i5) {
                        int i57 = i55 - 1;
                        for (int i58 = i4; i58 < i55; i58++) {
                            iArr[i + iArr[i58]] = i57;
                        }
                    }
                    if (i56 < i5) {
                        int i59 = i56 - 1;
                        for (int i60 = i55; i60 < i56; i60++) {
                            iArr[i + iArr[i60]] = i59;
                        }
                    }
                    int i61 = i10 + 1;
                    stackEntryArr[i10] = new StackEntry(0, i55, i56, 0);
                    i10 = i61 + 1;
                    stackEntryArr[i61] = new StackEntry(i54, i4, i5, -2);
                    int i62 = i55 - i4;
                    int i63 = i5 - i56;
                    if (i62 <= i63) {
                        if (1 < i62) {
                            stackEntryArr[i10] = new StackEntry(i2, i56, i5, trLog(i63));
                            i10++;
                            iTrLog = trLog(i62);
                            i5 = i55;
                        } else if (1 < i63) {
                            iTrLog = trLog(i63);
                            i4 = i56;
                        } else {
                            if (i10 == 0) {
                                return;
                            }
                            int i64 = i10 - 1;
                            StackEntry stackEntry2 = stackEntryArr[i64];
                            int i65 = stackEntry2.a;
                            int i66 = stackEntry2.b;
                            int i67 = stackEntry2.c;
                            iTrLog = stackEntry2.d;
                            i10 = i64;
                            i5 = i67;
                            i4 = i66;
                            i2 = i65;
                        }
                    } else if (1 < i63) {
                        stackEntryArr[i10] = new StackEntry(i2, i4, i55, trLog(i62));
                        i10++;
                        iTrLog = trLog(i63);
                        i4 = i56;
                    } else if (1 < i62) {
                        iTrLog = trLog(i62);
                        i5 = i55;
                    } else {
                        if (i10 == 0) {
                            return;
                        }
                        int i68 = i10 - 1;
                        StackEntry stackEntry3 = stackEntryArr[i68];
                        int i69 = stackEntry3.a;
                        int i70 = stackEntry3.b;
                        int i71 = stackEntry3.c;
                        iTrLog = stackEntry3.d;
                        i10 = i68;
                        i5 = i71;
                        i4 = i70;
                        i2 = i69;
                    }
                } else {
                    while (i4 < i5) {
                        iArr[i + iArr[i4]] = i4;
                        i4++;
                    }
                    if (i10 == 0) {
                        return;
                    }
                    int i72 = i10 - 1;
                    StackEntry stackEntry4 = stackEntryArr[i72];
                    int i73 = stackEntry4.a;
                    int i74 = stackEntry4.b;
                    int i75 = stackEntry4.c;
                    iTrLog = stackEntry4.d;
                    i10 = i72;
                    i5 = i75;
                    i4 = i74;
                    i2 = i73;
                }
            } else if (iTrLog == -2) {
                int i76 = i10 - 1;
                trCopy(i, i3, i4, stackEntryArr[i76].b, stackEntryArr[i76].c, i5, i2 - i);
                if (i76 == 0) {
                    return;
                }
                int i77 = i76 - 1;
                i10 = i77;
                StackEntry stackEntry5 = stackEntryArr[i77];
                i2 = stackEntry5.a;
                i4 = stackEntry5.b;
                i5 = stackEntry5.c;
                iTrLog = stackEntry5.d;
            } else {
                if (iArr[i4] >= 0) {
                    do {
                        iArr[i + iArr[i4]] = i4;
                        int i78 = i4 + 1;
                        i4 = i78;
                        if (i78 >= i5) {
                            break;
                        }
                    } while (iArr[i4] >= 0);
                }
                if (i4 < i5) {
                    int i79 = i4;
                    do {
                        iArr[i79] = iArr[i79] ^ (-1);
                        i7 = i79 + 1;
                        i79 = i7;
                    } while (iArr[i7] < 0);
                    int iTrLog3 = iArr[i + iArr[i79]] != iArr[i2 + iArr[i79]] ? trLog((i79 - i4) + 1) : -1;
                    int i80 = i79 + 1;
                    if (i80 < i5) {
                        int i81 = i80 - 1;
                        for (int i82 = i4; i82 < i80; i82++) {
                            iArr[i + iArr[i82]] = i81;
                        }
                    }
                    int i83 = i5 - i80;
                    if (i80 - i4 <= i83) {
                        stackEntryArr[i10] = new StackEntry(i2, i80, i5, -3);
                        i2++;
                        i10++;
                        i5 = i80;
                        iTrLog = iTrLog3;
                    } else if (1 < i83) {
                        int i84 = i10;
                        i10 = i84 + 1;
                        stackEntryArr[i84] = new StackEntry(i2 + 1, i4, i80, iTrLog3);
                        i4 = i80;
                        iTrLog = -3;
                    } else {
                        i2++;
                        i5 = i80;
                        iTrLog = iTrLog3;
                    }
                } else {
                    if (i10 == 0) {
                        return;
                    }
                    int i85 = i10 - 1;
                    i10 = i85;
                    StackEntry stackEntry6 = stackEntryArr[i85];
                    i2 = stackEntry6.a;
                    i4 = stackEntry6.b;
                    i5 = stackEntry6.c;
                    iTrLog = stackEntry6.d;
                }
            }
        }
        for (int i86 = 0; i86 < i10; i86++) {
            if (stackEntryArr[i86].d == -3) {
                lsUpdateGroup(i, stackEntryArr[i86].b, stackEntryArr[i86].c);
            }
        }
    }

    private void trSort(int i, int i2, int i3) {
        int[] iArr = this.SA;
        int i4 = 0;
        if ((-i2) < iArr[0]) {
            TRBudget tRBudget = new TRBudget(i2, ((trLog(i2) * 2) / 3) + 1);
            do {
                int i5 = iArr[i4];
                if (i5 < 0) {
                    i4 -= i5;
                } else {
                    int i6 = iArr[i + i5] + 1;
                    if (1 < i6 - i4) {
                        trIntroSort(i, i + i3, i + i2, i4, i6, tRBudget, i2);
                        if (tRBudget.chance == 0) {
                            if (i4 > 0) {
                                iArr[0] = -i4;
                            }
                            lsSort(i, i2, i3);
                            return;
                        }
                    }
                    i4 = i6;
                }
            } while (i4 < i2);
        }
    }

    private static int BUCKET_B(int i, int i2) {
        return (i2 << 8) | i;
    }

    private static int BUCKET_BSTAR(int i, int i2) {
        return (i << 8) | i2;
    }

    private int sortTypeBstar(int[] iArr, int[] iArr2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte[] bArr = this.T;
        int[] iArr3 = this.SA;
        int i12 = this.n;
        int[] iArr4 = new int[256];
        int i13 = 1;
        boolean z = true;
        while (true) {
            if (i13 >= i12) {
                break;
            }
            int i14 = i13 - 1;
            if (bArr[i14] == bArr[i13]) {
                i13++;
            } else if ((bArr[i14] & 255) > (bArr[i13] & 255)) {
                z = false;
            }
        }
        int i15 = i12 - 1;
        int i16 = i15;
        int i17 = bArr[i15] & 255;
        int i18 = bArr[0] & 255;
        if (i17 < i18 || (bArr[i16] == bArr[0] && z)) {
            if (z) {
                int iBUCKET_B = BUCKET_B(i17, i18);
                iArr2[iBUCKET_B] = iArr2[iBUCKET_B] + 1;
                i = i12;
            } else {
                int iBUCKET_BSTAR = BUCKET_BSTAR(i17, i18);
                iArr2[iBUCKET_BSTAR] = iArr2[iBUCKET_BSTAR] + 1;
                int i19 = i12 - 1;
                i = i19;
                iArr3[i19] = i16;
            }
            i2 = i16 - 1;
            while (i2 >= 0 && (i3 = bArr[i2] & 255) <= (i4 = bArr[i2 + 1] & 255)) {
                int iBUCKET_B2 = BUCKET_B(i3, i4);
                iArr2[iBUCKET_B2] = iArr2[iBUCKET_B2] + 1;
                i2--;
            }
        } else {
            i = i12;
            i2 = i16;
        }
        while (i2 >= 0) {
            do {
                int i20 = bArr[i2] & 255;
                iArr[i20] = iArr[i20] + 1;
                int i21 = i2 - 1;
                i2 = i21;
                if (i21 < 0) {
                    break;
                }
            } while ((bArr[i2] & 255) >= (bArr[i2 + 1] & 255));
            if (i2 >= 0) {
                int iBUCKET_BSTAR2 = BUCKET_BSTAR(bArr[i2] & 255, bArr[i2 + 1] & 255);
                iArr2[iBUCKET_BSTAR2] = iArr2[iBUCKET_BSTAR2] + 1;
                int i22 = i - 1;
                i = i22;
                iArr3[i22] = i2;
                while (true) {
                    i2--;
                    if (i2 < 0 || (i10 = bArr[i2] & 255) > (i11 = bArr[i2 + 1] & 255)) {
                        break;
                    }
                    int iBUCKET_B3 = BUCKET_B(i10, i11);
                    iArr2[iBUCKET_B3] = iArr2[iBUCKET_B3] + 1;
                }
            }
        }
        int i23 = i12 - i;
        if (i23 == 0) {
            for (int i24 = 0; i24 < i12; i24++) {
                int i25 = i24;
                iArr3[i25] = i25;
            }
            return 0;
        }
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        while (i26 < 256) {
            int i29 = i27 + iArr[i26];
            int i30 = i26;
            iArr[i26] = i27 + i28;
            i27 = i29 + iArr2[BUCKET_B(i30, i30)];
            int i31 = i26 + 1;
            int i32 = i31;
            while (i32 < 256) {
                int i33 = i28 + iArr2[BUCKET_BSTAR(i26, i32)];
                iArr2[(i26 << 8) | i32] = i33;
                int i34 = i27 + iArr2[BUCKET_B(i26, i32)];
                i32++;
                i28 = i33;
                i27 = i34;
            }
            i26 = i31;
        }
        int i35 = i12 - i23;
        for (int i36 = i23 - 2; i36 >= 0; i36--) {
            int i37 = iArr3[i35 + i36];
            int iBUCKET_BSTAR3 = BUCKET_BSTAR(bArr[i37] & 255, bArr[i37 + 1] & 255);
            int i38 = iArr2[iBUCKET_BSTAR3] - 1;
            iArr2[iBUCKET_BSTAR3] = i38;
            iArr3[i38] = i36;
        }
        int i39 = iArr3[(i35 + i23) - 1];
        int iBUCKET_BSTAR4 = BUCKET_BSTAR(bArr[i39] & 255, bArr[i39 + 1] & 255);
        int i40 = iArr2[iBUCKET_BSTAR4] - 1;
        iArr2[iBUCKET_BSTAR4] = i40;
        int i41 = i23 - 1;
        iArr3[i40] = i41;
        int i42 = i12 - (i23 * 2);
        if (i42 <= 256) {
            i6 = 0;
            i5 = 256;
        } else {
            i5 = i42;
            i6 = i23;
            iArr4 = iArr3;
        }
        int i43 = 255;
        int i44 = i23;
        while (i44 > 0) {
            int i45 = 255;
            while (i43 < i45) {
                int i46 = iArr2[BUCKET_BSTAR(i43, i45)];
                if (1 < i44 - i46) {
                    subStringSort(i35, i46, i44, iArr4, i6, i5, 2, iArr3[i46] == i41, i12);
                }
                i45--;
                i44 = i46;
            }
            i43--;
        }
        int i47 = i41;
        while (true) {
            int i48 = i47;
            if (i48 < 0) {
                break;
            }
            if (iArr3[i48] >= 0) {
                int i49 = i48;
                do {
                    iArr3[i23 + iArr3[i49]] = i49;
                    int i50 = i49 - 1;
                    i49 = i50;
                    if (i50 < 0) {
                        break;
                    }
                } while (iArr3[i49] >= 0);
                iArr3[i49 + 1] = i49 - i48;
                if (i49 <= 0) {
                    break;
                }
                i48 = i49;
            }
            int i51 = i48;
            do {
                int i52 = iArr3[i51] ^ (-1);
                iArr3[i51] = i52;
                iArr3[i23 + i52] = i48;
                i9 = i51 - 1;
                i51 = i9;
            } while (iArr3[i9] < 0);
            iArr3[i23 + iArr3[i51]] = i48;
            i47 = i51 - 1;
        }
        trSort(i23, i23, 1);
        if ((bArr[i16] & 255) < (bArr[0] & 255) || (bArr[i16] == bArr[0] && z)) {
            if (z) {
                i7 = i23;
            } else {
                int i53 = i23 - 1;
                i7 = i53;
                iArr3[iArr3[i23 + i53]] = i16;
            }
            i8 = i16 - 1;
            while (i8 >= 0 && (bArr[i8] & 255) <= (bArr[i8 + 1] & 255)) {
                i8--;
            }
        } else {
            i7 = i23;
            i8 = i16;
        }
        while (i8 >= 0) {
            do {
                i8--;
                if (i8 < 0) {
                    break;
                }
            } while ((bArr[i8] & 255) >= (bArr[i8 + 1] & 255));
            if (i8 >= 0) {
                int i54 = i7 - 1;
                i7 = i54;
                iArr3[iArr3[i23 + i54]] = i8;
                do {
                    i8--;
                    if (i8 >= 0) {
                    }
                } while ((bArr[i8] & 255) <= (bArr[i8 + 1] & 255));
            }
        }
        for (int i55 = 255; i55 >= 0; i55--) {
            for (int i56 = 255; i55 < i56; i56--) {
                int i57 = i16 - iArr2[BUCKET_B(i55, i56)];
                iArr2[BUCKET_B(i55, i56)] = i16 + 1;
                int i58 = iArr2[BUCKET_BSTAR(i55, i56)];
                while (true) {
                    i16 = i57;
                    if (i58 <= i41) {
                        iArr3[i16] = iArr3[i41];
                        i57 = i16 - 1;
                        i41--;
                    }
                }
            }
            int i59 = i55;
            int i60 = i55;
            int i61 = i55;
            int i62 = i16 - iArr2[BUCKET_B(i61, i61)];
            iArr2[BUCKET_B(i60, i60)] = i16 + 1;
            if (i59 < 255) {
                int i63 = i55;
                iArr2[BUCKET_BSTAR(i63, i63 + 1)] = i62 + 1;
            }
            i16 = iArr[i55];
        }
        return i23;
    }

    private int constructBWT(int[] iArr, int[] iArr2) {
        byte[] bArr = this.T;
        int[] iArr3 = this.SA;
        int i = this.n;
        int i2 = 0;
        int i3 = 0;
        int i4 = -1;
        int i5 = 254;
        while (i5 >= 0) {
            int i6 = i5;
            int i7 = i6 + 1;
            int i8 = iArr2[BUCKET_BSTAR(i6, i7)];
            int i9 = 0;
            int i10 = -1;
            for (int i11 = iArr[i7]; i8 <= i11; i11--) {
                int i12 = iArr3[i11];
                if (i12 >= 0) {
                    int i13 = i12 - 1;
                    int i14 = i13;
                    if (i13 < 0) {
                        i14 = i - 1;
                    }
                    int i15 = bArr[i14] & 255;
                    if (i15 <= i5) {
                        int i16 = i14;
                        iArr3[i11] = i12 ^ (-1);
                        if (i16 > 0 && (bArr[i14 - 1] & 255) > i15) {
                            i14 ^= -1;
                        }
                        if (i10 == i15) {
                            int i17 = i9 - 1;
                            i9 = i17;
                            iArr3[i17] = i14;
                        } else {
                            if (i10 >= 0) {
                                iArr2[BUCKET_B(i10, i5)] = i9;
                            }
                            int i18 = iArr2[BUCKET_B(i15, i5)] - 1;
                            i9 = i18;
                            iArr3[i18] = i14;
                            i10 = i15;
                        }
                    }
                } else {
                    iArr3[i11] = i12 ^ (-1);
                }
            }
            i5--;
            i3 = i10;
            i2 = i9;
        }
        for (int i19 = 0; i19 < i; i19++) {
            int i20 = iArr3[i19];
            int i21 = i20;
            if (i20 >= 0) {
                int i22 = i21 - 1;
                int i23 = i22;
                if (i22 < 0) {
                    i23 = i - 1;
                }
                int i24 = bArr[i23] & 255;
                if (i24 >= (bArr[i23 + 1] & 255)) {
                    if (i23 > 0 && (bArr[i23 - 1] & 255) < i24) {
                        i23 ^= -1;
                    }
                    if (i24 == i3) {
                        int i25 = i2 + 1;
                        i2 = i25;
                        iArr3[i25] = i23;
                    } else {
                        if (i3 != -1) {
                            iArr[i3] = i2;
                        }
                        int i26 = iArr[i24] + 1;
                        i2 = i26;
                        iArr3[i26] = i23;
                        i3 = i24;
                    }
                }
            } else {
                i21 ^= -1;
            }
            if (i21 == 0) {
                iArr3[i19] = bArr[i - 1];
                i4 = i19;
            } else {
                iArr3[i19] = bArr[i21 - 1];
            }
        }
        return i4;
    }

    public int bwt() {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i = this.n;
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[65536];
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            iArr[0] = bArr[0];
            return 0;
        }
        if (sortTypeBstar(iArr2, iArr3) > 0) {
            return constructBWT(iArr2, iArr3);
        }
        return 0;
    }
}
