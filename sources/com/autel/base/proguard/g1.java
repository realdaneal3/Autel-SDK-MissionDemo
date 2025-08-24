package com.autel.base.proguard;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/g1.class */
public final class g1 {
    public byte[] a;
    public byte[] b = new byte[1024];
    public byte[] c = new byte[1024];
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public int j;

    public final boolean a() {
        return this.f == 1;
    }

    public final String toString() {
        return p0.a("StreamData info : width == ").append(this.d).append(",height == ").append(this.e).append(",keyframe == ").append(a()).append(",size == ").append(this.h).append(",pts == ").append(this.i).toString();
    }
}
