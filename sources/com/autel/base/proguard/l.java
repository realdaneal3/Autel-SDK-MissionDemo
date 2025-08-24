package com.autel.base.proguard;

import com.google.gson.Gson;
import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/l.class */
public abstract class l implements Serializable {
    public s0 a;
    public byte[] b;

    public l() {
        new Gson();
        s0 s0Var = new s0();
        this.a = s0Var;
        s0Var.f = (short) 4096;
        s0Var.g = (short) 2048;
    }

    public final void a(s0 s0Var) {
        this.a = s0Var;
    }

    public final void a(byte[] bArr) {
        this.b = bArr;
    }

    public final String toString() {
        if (this.a == null) {
            return "";
        }
        StringBuilder sbAppend = new StringBuilder().append(this.a.toString());
        byte[] bArr = this.b;
        return sbAppend.append(bArr == null ? "" : new String(bArr)).toString();
    }
}
