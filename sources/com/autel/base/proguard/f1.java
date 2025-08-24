package com.autel.base.proguard;

import com.autel.drone.sdk.log.SDKLog;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/f1.class */
public final class f1 extends l {
    public String c;

    public f1(s0 s0Var, byte[] bArr) {
        a(s0Var);
        a(bArr);
    }

    public final l a() {
        this.c = new String(this.b, 0, this.a.e - 16);
        SDKLog.d("NWP_DDL", p0.a("body length ： ").append(this.b.length).append(" data : ").append(this.c).toString());
        return this;
    }
}
