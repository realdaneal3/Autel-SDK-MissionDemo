package io.netty.util.internal;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/MathUtil.class */
public final class MathUtil {
    public static final /* synthetic */ boolean $assertionsDisabled = !MathUtil.class.desiredAssertionStatus();

    private MathUtil() {
    }

    public static int findNextPositivePowerOfTwo(int i) {
        if ($assertionsDisabled || (i > Integer.MIN_VALUE && i < 1073741824)) {
            return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
        }
        throw new AssertionError();
    }

    public static int safeFindNextPositivePowerOfTwo(int i) {
        if (i <= 0) {
            return 1;
        }
        return i >= 1073741824 ? Pow2.MAX_POW2 : findNextPositivePowerOfTwo(i);
    }

    public static boolean isOutOfBounds(int i, int i2, int i3) {
        int i4 = i + i2;
        return (((i | i2) | i4) | (i3 - i4)) < 0;
    }

    public static int compare(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public static int compare(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }
}
