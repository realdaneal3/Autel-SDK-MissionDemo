package io.netty.util.internal.logging;

import com.autel.base.proguard.p0;
import java.util.HashSet;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/logging/MessageFormatter.class */
final class MessageFormatter {
    private static final String DELIM_STR = "{}";
    private static final char ESCAPE_CHAR = '\\';

    public static FormattingTuple format(String str, Object obj) {
        return arrayFormat(str, new Object[]{obj});
    }

    public static FormattingTuple format(String str, Object obj, Object obj2) {
        return arrayFormat(str, new Object[]{obj, obj2});
    }

    public static FormattingTuple arrayFormat(String str, Object[] objArr) {
        int i;
        if (objArr == null || objArr.length == 0) {
            return new FormattingTuple(str, null);
        }
        int length = objArr.length - 1;
        Object obj = objArr[length];
        Throwable th = obj instanceof Throwable ? (Throwable) obj : null;
        if (str == null) {
            return new FormattingTuple(null, th);
        }
        int iIndexOf = str.indexOf(DELIM_STR);
        int i2 = iIndexOf;
        if (iIndexOf == -1) {
            return new FormattingTuple(str, th);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z = i2 == 0 || str.charAt(i2 - 1) != ESCAPE_CHAR;
            if (z) {
                sb.append((CharSequence) str, i3, i2);
            } else {
                int i5 = i2;
                sb.append((CharSequence) str, i3, i2 - 1);
                z = i5 >= 2 && str.charAt(i2 - 2) == ESCAPE_CHAR;
            }
            i3 = i2 + 2;
            if (z) {
                deeplyAppendParameter(sb, objArr[i4], null);
                int i6 = i4 + 1;
                i = i6;
                if (i6 <= length) {
                    break;
                    break;
                }
                break;
            }
            sb.append(DELIM_STR);
            i = i4;
            int iIndexOf2 = str.indexOf(DELIM_STR, i3);
            if (iIndexOf2 == -1) {
                break;
            }
            i4 = i;
            i2 = iIndexOf2;
        }
        int i7 = i;
        sb.append((CharSequence) str, i3, str.length());
        String string = sb.toString();
        if (i7 > length) {
            th = null;
        }
        return new FormattingTuple(string, th);
    }

    private static void deeplyAppendParameter(StringBuilder sb, Object obj, Set<Object[]> set) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        if (!cls.isArray()) {
            if (Number.class.isAssignableFrom(cls)) {
                if (cls == Long.class) {
                    sb.append(((Long) obj).longValue());
                    return;
                }
                if (cls == Integer.class || cls == Short.class || cls == Byte.class) {
                    sb.append(((Number) obj).intValue());
                    return;
                } else if (cls == Double.class) {
                    sb.append(((Double) obj).doubleValue());
                    return;
                } else if (cls == Float.class) {
                    sb.append(((Float) obj).floatValue());
                    return;
                }
            }
            safeObjectAppend(sb, obj);
            return;
        }
        sb.append('[');
        if (cls == boolean[].class) {
            booleanArrayAppend(sb, (boolean[]) obj);
        } else if (cls == byte[].class) {
            byteArrayAppend(sb, (byte[]) obj);
        } else if (cls == char[].class) {
            charArrayAppend(sb, (char[]) obj);
        } else if (cls == short[].class) {
            shortArrayAppend(sb, (short[]) obj);
        } else if (cls == int[].class) {
            intArrayAppend(sb, (int[]) obj);
        } else if (cls == long[].class) {
            longArrayAppend(sb, (long[]) obj);
        } else if (cls == float[].class) {
            floatArrayAppend(sb, (float[]) obj);
        } else if (cls == double[].class) {
            doubleArrayAppend(sb, (double[]) obj);
        } else {
            objectArrayAppend(sb, (Object[]) obj, set);
        }
        sb.append(']');
    }

    private static void safeObjectAppend(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            System.err.println(p0.a("SLF4J: Failed toString() invocation on an object of type [").append(obj.getClass().getName()).append(']').toString());
            th.printStackTrace();
            sb.append("[FAILED toString()]");
        }
    }

    private static void objectArrayAppend(StringBuilder sb, Object[] objArr, Set<Object[]> set) {
        if (objArr.length == 0) {
            return;
        }
        if (set == null) {
            set = hashSet;
            HashSet hashSet = new HashSet(objArr.length);
        }
        if (!set.add(objArr)) {
            sb.append("...");
            return;
        }
        deeplyAppendParameter(sb, objArr[0], set);
        for (int i = 1; i < objArr.length; i++) {
            sb.append(", ");
            deeplyAppendParameter(sb, objArr[i], set);
        }
        set.remove(objArr);
    }

    private static void booleanArrayAppend(StringBuilder sb, boolean[] zArr) {
        if (zArr.length == 0) {
            return;
        }
        sb.append(zArr[0]);
        for (int i = 1; i < zArr.length; i++) {
            sb.append(", ");
            sb.append(zArr[i]);
        }
    }

    private static void byteArrayAppend(StringBuilder sb, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        sb.append((int) bArr[0]);
        for (int i = 1; i < bArr.length; i++) {
            sb.append(", ");
            sb.append((int) bArr[i]);
        }
    }

    private static void charArrayAppend(StringBuilder sb, char[] cArr) {
        if (cArr.length == 0) {
            return;
        }
        sb.append(cArr[0]);
        for (int i = 1; i < cArr.length; i++) {
            sb.append(", ");
            sb.append(cArr[i]);
        }
    }

    private static void shortArrayAppend(StringBuilder sb, short[] sArr) {
        if (sArr.length == 0) {
            return;
        }
        sb.append((int) sArr[0]);
        for (int i = 1; i < sArr.length; i++) {
            sb.append(", ");
            sb.append((int) sArr[i]);
        }
    }

    private static void intArrayAppend(StringBuilder sb, int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        sb.append(iArr[0]);
        for (int i = 1; i < iArr.length; i++) {
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }

    private static void longArrayAppend(StringBuilder sb, long[] jArr) {
        if (jArr.length == 0) {
            return;
        }
        sb.append(jArr[0]);
        for (int i = 1; i < jArr.length; i++) {
            sb.append(", ");
            sb.append(jArr[i]);
        }
    }

    private static void floatArrayAppend(StringBuilder sb, float[] fArr) {
        if (fArr.length == 0) {
            return;
        }
        sb.append(fArr[0]);
        for (int i = 1; i < fArr.length; i++) {
            sb.append(", ");
            sb.append(fArr[i]);
        }
    }

    private static void doubleArrayAppend(StringBuilder sb, double[] dArr) {
        if (dArr.length == 0) {
            return;
        }
        sb.append(dArr[0]);
        for (int i = 1; i < dArr.length; i++) {
            sb.append(", ");
            sb.append(dArr[i]);
        }
    }

    private MessageFormatter() {
    }
}
