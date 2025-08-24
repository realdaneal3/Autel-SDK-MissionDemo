package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/t0.class */
public final class t0 {
    public byte[] a = new byte[8192];

    public final s0 a() {
        s0 s0Var = new s0();
        byte[] bArr = this.a;
        s0Var.a = bArr[0];
        s0Var.b = bArr[1];
        s0Var.c = bArr[2];
        s0Var.d = bArr[3];
        s0Var.e = (short) (((bArr[4] & 255) << 8) | (bArr[5] & 255));
        s0Var.f = (short) (((bArr[6] & 255) << 8) | (bArr[7] & 255));
        s0Var.g = (short) (((bArr[8] & 255) << 8) | (bArr[9] & 255));
        s0Var.h = (short) (((bArr[10] & 255) << 8) | (bArr[11] & 255));
        s0Var.i = (short) (((bArr[12] & 255) << 8) | (bArr[13] & 255));
        s0Var.j = (short) (((bArr[14] & 255) << 8) | (bArr[15] & 255));
        return s0Var;
    }
}
