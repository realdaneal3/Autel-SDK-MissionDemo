package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/CleanerJava6.class */
final class CleanerJava6 implements Cleaner {
    private static final long CLEANER_FIELD_OFFSET;
    private static final Method CLEAN_METHOD;
    private static final Field CLEANER_FIELD;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CleanerJava6.class);

    public static boolean isSupported() {
        return (CLEANER_FIELD_OFFSET == -1 && CLEANER_FIELD == null) ? false : true;
    }

    private static void freeDirectBufferPrivileged(final ByteBuffer byteBuffer) {
        Throwable th = (Throwable) AccessController.doPrivileged(new PrivilegedAction<Throwable>() { // from class: io.netty.util.internal.CleanerJava6.2
            /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
                jadx.core.utils.exceptions.JadxRuntimeException: PHI empty after try-catch fix!
                	at jadx.core.dex.visitors.ssa.SSATransform.fixPhiInTryCatch(SSATransform.java:222)
                	at jadx.core.dex.visitors.ssa.SSATransform.fixLastAssignInTry(SSATransform.java:202)
                	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:58)
                	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:44)
                */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public java.lang.Throwable run() {
                /*
                    r2 = this;
                    r0 = r2
                    java.nio.ByteBuffer r0 = r5     // Catch: java.lang.Throwable -> L9
                    io.netty.util.internal.CleanerJava6.access$000(r0)     // Catch: java.lang.Throwable -> L9
                    r0 = 0
                    return r0
                L9:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.CleanerJava6.AnonymousClass2.run():java.lang.Throwable");
            }
        });
        if (th != null) {
            PlatformDependent0.throwException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void freeDirectBuffer0(ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long j = CLEANER_FIELD_OFFSET;
        Object object = j == -1 ? CLEANER_FIELD.get(byteBuffer) : PlatformDependent0.getObject(byteBuffer, j);
        if (object != null) {
            CLEAN_METHOD.invoke(object, new Object[0]);
        }
    }

    public static /* synthetic */ void access$000(ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        freeDirectBuffer0(byteBuffer);
    }

    static {
        long j;
        Method method;
        Field field;
        Object objDoPrivileged;
        Object object;
        Throwable th = null;
        final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        try {
            objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.CleanerJava6.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    Field declaredField;
                    try {
                        declaredField = byteBufferAllocateDirect.getClass().getDeclaredField("cleaner");
                        if (!PlatformDependent.hasUnsafe()) {
                            declaredField.setAccessible(true);
                        }
                        return declaredField;
                    } catch (Throwable unused) {
                        return declaredField;
                    }
                }
            });
        } catch (Throwable th2) {
            th = th2;
            j = -1;
            method = null;
            field = null;
        }
        if (objDoPrivileged instanceof Throwable) {
            throw ((Throwable) objDoPrivileged);
        }
        field = (Field) objDoPrivileged;
        if (PlatformDependent.hasUnsafe()) {
            long jObjectFieldOffset = PlatformDependent0.objectFieldOffset(field);
            j = jObjectFieldOffset;
            object = PlatformDependent0.getObject(byteBufferAllocateDirect, jObjectFieldOffset);
        } else {
            j = -1;
            object = field.get(byteBufferAllocateDirect);
        }
        Object obj = object;
        Method declaredMethod = obj.getClass().getDeclaredMethod("clean", new Class[0]);
        method = declaredMethod;
        declaredMethod.invoke(obj, new Object[0]);
        if (th == null) {
            logger.debug("java.nio.ByteBuffer.cleaner(): available");
        } else {
            logger.debug("java.nio.ByteBuffer.cleaner(): unavailable", th);
        }
        CLEANER_FIELD = field;
        CLEANER_FIELD_OFFSET = j;
        CLEAN_METHOD = method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.SecurityManager] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.nio.ByteBuffer] */
    @Override // io.netty.util.internal.Cleaner
    public void freeDirectBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            ?? securityManager = System.getSecurityManager();
            if (securityManager != 0) {
                freeDirectBufferPrivileged(byteBuffer);
                return;
            }
            try {
                securityManager = byteBuffer;
                freeDirectBuffer0(securityManager);
            } catch (Throwable unused) {
                PlatformDependent0.throwException(securityManager);
            }
        }
    }
}
