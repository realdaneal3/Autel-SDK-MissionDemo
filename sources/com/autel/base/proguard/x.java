package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/x.class */
public final class x {
    public static byte[] a(byte[] bArr, int i) {
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i2 == -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= i - 4) {
                        break;
                    }
                    if (bArr[i5] == 0 && bArr[i5 + 1] == 0 && 1 == bArr[i5 + 2] && ((bArr[i5 + 3] >> 1) & 63) == 32) {
                        int i6 = i5 - 1;
                        i2 = i6;
                        if (bArr[i6] != 0) {
                            i2 = i5;
                        }
                    } else {
                        i5++;
                    }
                }
            }
            if (i3 == -1) {
                int i7 = i2;
                while (true) {
                    if (i7 >= i - 4) {
                        break;
                    }
                    if (bArr[i7] == 0 && bArr[i7 + 1] == 0 && 1 == bArr[i7 + 2] && ((bArr[i7 + 3] >> 1) & 63) == 33) {
                        int i8 = i7 - 1;
                        i3 = i8;
                        if (bArr[i8] != 0) {
                            i3 = i7;
                        }
                    } else {
                        i7++;
                    }
                }
            }
            if (i4 == -1) {
                int i9 = i3;
                while (true) {
                    if (i9 >= i - 4) {
                        break;
                    }
                    if (bArr[i9] == 0 && bArr[i9 + 1] == 0 && 1 == bArr[i9 + 2] && ((bArr[i9 + 3] >> 1) & 63) == 34) {
                        int i10 = i9 - 1;
                        i4 = i10;
                        if (bArr[i10] != 0) {
                            i4 = i9;
                        }
                    } else {
                        i9++;
                    }
                }
            }
            if (i2 != -1 && i3 != -1 && i4 != -1) {
                break;
            }
        }
        if (i2 == -1 || i3 == -1 || i4 == -1) {
            return null;
        }
        int i11 = -1;
        while (true) {
            if (i4 >= i - 4) {
                break;
            }
            if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && 1 == bArr[i4 + 2]) {
                int i12 = i4 - 1;
                i11 = i12;
                if (bArr[i12] != 0) {
                    i11 = i4;
                }
            } else {
                i4++;
            }
        }
        if (i11 == -1 || i11 < i2) {
            return null;
        }
        int i13 = i11 - i2;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i2, bArr2, 0, i13);
        return bArr2;
    }
}
