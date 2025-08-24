package io.netty.util;

import com.autel.base.proguard.m;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/IllegalReferenceCountException.class */
public class IllegalReferenceCountException extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    public IllegalReferenceCountException() {
    }

    public IllegalReferenceCountException(int i) {
        this(m.a("refCnt: ", i));
    }

    public IllegalReferenceCountException(String str) {
        super(str);
    }

    public IllegalReferenceCountException(String str, Throwable th) {
        super(str, th);
    }

    public IllegalReferenceCountException(Throwable th) {
        super(th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalReferenceCountException(int i, int i2) {
        String string;
        StringBuilder sbA = m0.a("refCnt: ", i, ", ");
        if (i2 > 0) {
            string = m.a("increment: ", i2);
        } else {
            string = p0.a("decrement: ").append(-i2).toString();
        }
        this(sbA.append(string).toString());
    }
}
