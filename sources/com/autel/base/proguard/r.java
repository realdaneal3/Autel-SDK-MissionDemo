package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/r.class */
public final class r {
    public static byte[] a(byte[] bArr, int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 >= bArr.length) {
            i2 = bArr.length;
        }
        int i3 = i2 - i;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return bArr2;
    }

    public static int a(byte b, int i) {
        byte b2;
        byte b3;
        int i2 = -1;
        switch (i) {
            case 0:
                b2 = b;
                b3 = 0;
                break;
            case 1:
                b2 = b;
                b3 = 1;
                break;
            case 2:
                b2 = b;
                b3 = 2;
                break;
            case 3:
                b2 = b;
                b3 = 3;
                break;
            case 4:
                b2 = b;
                b3 = 4;
                break;
            case 5:
                b2 = b;
                b3 = 5;
                break;
            case 6:
                b2 = b;
                b3 = 6;
                break;
            case 7:
                b2 = b;
                b3 = 7;
                break;
            default:
                return i2;
        }
        i2 = (b2 >> b3) & 1;
        return i2;
    }

    public static int a(short s, int i) {
        short s2;
        short s3;
        int i2 = -1;
        switch (i) {
            case 0:
                s2 = s;
                s3 = 0;
                break;
            case 1:
                s2 = s;
                s3 = 1;
                break;
            case 2:
                s2 = s;
                s3 = 2;
                break;
            case 3:
                s2 = s;
                s3 = 3;
                break;
            case 4:
                s2 = s;
                s3 = 4;
                break;
            case 5:
                s2 = s;
                s3 = 5;
                break;
            case 6:
                s2 = s;
                s3 = 6;
                break;
            case 7:
                s2 = s;
                s3 = 7;
                break;
            default:
                return i2;
        }
        i2 = (s2 >> s3) & 1;
        return i2;
    }

    public static int a(int i, int i2) {
        return (i >> i2) & 1;
    }
}
