package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/CleanerJava9.class */
final class CleanerJava9 implements Cleaner {
    private static final InternalLogger logger;
    private static final Method INVOKE_CLEANER;

    public static boolean isSupported() {
        return INVOKE_CLEANER != null;
    }

    private static void freeDirectBufferPrivileged(final ByteBuffer byteBuffer) {
        Exception exc = (Exception) AccessController.doPrivileged(new PrivilegedAction<Exception>() { // from class: io.netty.util.internal.CleanerJava9.2
            /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
                jadx.core.utils.exceptions.JadxRuntimeException: PHI empty after try-catch fix!
                	at jadx.core.dex.visitors.ssa.SSATransform.fixPhiInTryCatch(SSATransform.java:222)
                	at jadx.core.dex.visitors.ssa.SSATransform.fixLastAssignInTry(SSATransform.java:202)
                	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:58)
                	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
                */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public java.lang.Exception run() {
                /*
                    r7 = this;
                    java.lang.reflect.Method r0 = io.netty.util.internal.CleanerJava9.access$000()     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    sun.misc.Unsafe r1 = io.netty.util.internal.PlatformDependent0.UNSAFE     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    r2 = 1
                    java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    r3 = r2
                    r4 = r7
                    r5 = 0
                    r7 = r5
                    java.nio.ByteBuffer r4 = r5     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    r5 = r7
                    r6 = r4; r4 = r5; r5 = r6;      // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    r3[r4] = r5     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.IllegalAccessException -> L1a java.lang.reflect.InvocationTargetException -> L1b
                    r0 = 0
                    return r0
                L1a:
                    return r0
                L1b:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.CleanerJava9.AnonymousClass2.run():java.lang.Exception");
            }
        });
        if (exc != null) {
            PlatformDependent0.throwException(exc);
        }
    }

    public static /* synthetic */ Method access$000() {
        return INVOKE_CLEANER;
    }

    static {
        Method method;
        Throwable th;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) CleanerJava9.class);
        logger = internalLoggerFactory;
        if (PlatformDependent0.hasUnsafe()) {
            final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.CleanerJava9.1
                @Override // java.security.PrivilegedAction
                public Object run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                    Method declaredMethod;
                    try {
                        Unsafe unsafe = PlatformDependent0.UNSAFE;
                        Class<?> cls = unsafe.getClass();
                        Class<?>[] clsArr = new Class[1];
                        clsArr[0] = ByteBuffer.class;
                        declaredMethod = cls.getDeclaredMethod("invokeCleaner", clsArr);
                        Object[] objArr = new Object[1];
                        objArr[0] = byteBufferAllocateDirect;
                        declaredMethod.invoke(unsafe, objArr);
                        return declaredMethod;
                    } catch (IllegalAccessException unused) {
                        return declaredMethod;
                    } catch (NoSuchMethodException unused2) {
                        return declaredMethod;
                    } catch (InvocationTargetException unused3) {
                        return declaredMethod;
                    }
                }
            });
            if (objDoPrivileged instanceof Throwable) {
                method = null;
                th = (Throwable) objDoPrivileged;
            } else {
                method = (Method) objDoPrivileged;
                th = null;
            }
        } else {
            method = null;
            th = unsupportedOperationException;
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("sun.misc.Unsafe unavailable");
        }
        if (th == null) {
            internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): available");
        } else {
            internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): unavailable", th);
        }
        INVOKE_CLEANER = method;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.SecurityManager, java.lang.Throwable] */
    @Override // io.netty.util.internal.Cleaner
    public void freeDirectBuffer(ByteBuffer byteBuffer) {
        ?? securityManager = System.getSecurityManager();
        if (securityManager != 0) {
            freeDirectBufferPrivileged(byteBuffer);
            return;
        }
        try {
            INVOKE_CLEANER.invoke(PlatformDependent0.UNSAFE, byteBuffer);
        } catch (Throwable unused) {
            PlatformDependent0.throwException(securityManager);
        }
    }
}
