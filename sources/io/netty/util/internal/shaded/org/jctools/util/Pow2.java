package io.netty.util.internal.shaded.org.jctools.util;

import com.autel.base.proguard.m;
import com.autel.base.proguard.w;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/shaded/org/jctools/util/Pow2.class */
public final class Pow2 {
    public static final int MAX_POW2 = 1073741824;

    public static int roundToPowerOfTwo(int i) {
        if (i > 1073741824) {
            throw new IllegalArgumentException(w.a("There is no larger power of 2 int for value:", i, " since it exceeds 2^31."));
        }
        if (i >= 0) {
            return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
        }
        throw new IllegalArgumentException(w.a("Given value:", i, ". Expecting value >= 0."));
    }

    public static boolean isPowerOfTwo(int i) {
        return (i & (i - 1)) == 0;
    }

    public static long align(long j, int i) {
        if (!isPowerOfTwo(i)) {
            throw new IllegalArgumentException(m.a("alignment must be a power of 2:", i));
        }
        return (j + (i - 1)) & (r1 ^ (-1));
    }
}
