package io.netty.util.internal;

import java.lang.reflect.AccessibleObject;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/ReflectionUtil.class */
public final class ReflectionUtil {
    private ReflectionUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static Throwable trySetAccessible(AccessibleObject accessibleObject, boolean z) throws SecurityException {
        boolean z2 = z;
        ?? r0 = z2;
        if (z2) {
            boolean zIsExplicitTryReflectionSetAccessible = PlatformDependent0.isExplicitTryReflectionSetAccessible();
            r0 = zIsExplicitTryReflectionSetAccessible;
            if (!zIsExplicitTryReflectionSetAccessible) {
                return new UnsupportedOperationException("Reflective setAccessible(true) disabled");
            }
        }
        try {
            accessibleObject.setAccessible(true);
            return null;
        } catch (SecurityException unused) {
            return r0;
        } catch (RuntimeException unused2) {
            return handleInaccessibleObjectException(r0);
        }
    }

    private static RuntimeException handleInaccessibleObjectException(RuntimeException runtimeException) {
        if ("java.lang.reflect.InaccessibleObjectException".equals(runtimeException.getClass().getName())) {
            return runtimeException;
        }
        throw runtimeException;
    }
}
