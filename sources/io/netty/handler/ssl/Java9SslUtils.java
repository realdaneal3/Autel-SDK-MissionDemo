package io.netty.handler.ssl;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/Java9SslUtils.class */
final class Java9SslUtils {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) Java9SslUtils.class);
    private static final Method SET_APPLICATION_PROTOCOLS;
    private static final Method GET_APPLICATION_PROTOCOL;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL;
    private static final Method SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;

    private Java9SslUtils() {
    }

    public static boolean supportsAlpn() {
        return GET_APPLICATION_PROTOCOL != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0019: THROW (r0 I:java.lang.Throwable), block:B:7:0x0019 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getApplicationProtocol(javax.net.ssl.SSLEngine r4) throws java.lang.Throwable {
        /*
            java.lang.reflect.Method r0 = io.netty.handler.ssl.Java9SslUtils.GET_APPLICATION_PROTOCOL     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            r1 = r4
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            return r0
        Lf:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r4
            r1.<init>(r2)
            throw r0
        L19:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.Java9SslUtils.getApplicationProtocol(javax.net.ssl.SSLEngine):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0019: THROW (r0 I:java.lang.Throwable), block:B:7:0x0019 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getHandshakeApplicationProtocol(javax.net.ssl.SSLEngine r4) throws java.lang.Throwable {
        /*
            java.lang.reflect.Method r0 = io.netty.handler.ssl.Java9SslUtils.GET_HANDSHAKE_APPLICATION_PROTOCOL     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            r1 = r4
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            return r0
        Lf:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r4
            r1.<init>(r2)
            throw r0
        L19:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.Java9SslUtils.getHandshakeApplicationProtocol(javax.net.ssl.SSLEngine):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        throw r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setApplicationProtocols(javax.net.ssl.SSLEngine r8, java.util.List<java.lang.String> r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r0 = r8
            r1 = r9
            r2 = r8
            javax.net.ssl.SSLParameters r2 = r2.getSSLParameters()
            r8 = r2
            java.lang.String[] r2 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
            java.lang.Object[] r1 = r1.toArray(r2)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r9 = r1
            r1 = r8
            java.lang.reflect.Method r2 = io.netty.handler.ssl.Java9SslUtils.SET_APPLICATION_PROTOCOLS     // Catch: java.lang.Exception -> L2a java.lang.UnsupportedOperationException -> L34
            r3 = r8
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L2a java.lang.UnsupportedOperationException -> L34
            r5 = r4
            r8 = r5
            r5 = 0
            r6 = r9
            r4[r5] = r6     // Catch: java.lang.Exception -> L2a java.lang.UnsupportedOperationException -> L34
            r4 = r8
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch: java.lang.Exception -> L2a java.lang.UnsupportedOperationException -> L34
            r0.setSSLParameters(r1)
            return
        L2a:
            r8 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r8
            r1.<init>(r2)
            throw r0
        L34:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.Java9SslUtils.setApplicationProtocols(javax.net.ssl.SSLEngine, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        throw r0.invoke(r6, r2);
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x001d: THROW (r0 I:java.lang.Throwable), block:B:9:0x001d */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine r6, java.util.function.BiFunction<javax.net.ssl.SSLEngine, java.util.List<java.lang.String>, java.lang.String> r7) throws java.lang.Throwable {
        /*
            java.lang.reflect.Method r0 = io.netty.handler.ssl.Java9SslUtils.SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR     // Catch: java.lang.Exception -> L13 java.lang.UnsupportedOperationException -> L1d
            r1 = r6
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L13 java.lang.UnsupportedOperationException -> L1d
            r3 = r2
            r6 = r3
            r3 = 0
            r4 = r7
            r2[r3] = r4     // Catch: java.lang.Exception -> L13 java.lang.UnsupportedOperationException -> L1d
            r2 = r6
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> L13 java.lang.UnsupportedOperationException -> L1d
            return
        L13:
            r6 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r6
            r1.<init>(r2)
            throw r0
        L1d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.Java9SslUtils.setHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine, java.util.function.BiFunction):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0019: THROW (r0 I:java.lang.Throwable), block:B:7:0x0019 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable, java.util.function.BiFunction, java.util.function.BiFunction<javax.net.ssl.SSLEngine, java.util.List<java.lang.String>, java.lang.String>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.function.BiFunction<javax.net.ssl.SSLEngine, java.util.List<java.lang.String>, java.lang.String> getHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine r4) throws java.lang.Throwable {
        /*
            java.lang.reflect.Method r0 = io.netty.handler.ssl.Java9SslUtils.GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            r1 = r4
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            java.util.function.BiFunction r0 = (java.util.function.BiFunction) r0     // Catch: java.lang.Exception -> Lf java.lang.UnsupportedOperationException -> L19
            return r0
        Lf:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            r2 = r4
            r1.<init>(r2)
            throw r0
        L19:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.Java9SslUtils.getHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine):java.util.function.BiFunction");
    }

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            SSLContext sSLContext = SSLContext.getInstance(JdkSslContext.PROTOCOL);
            sSLContext.init(null, null, null);
            SSLEngine sSLEngineCreateSSLEngine = sSLContext.createSSLEngine();
            Method method6 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.netty.handler.ssl.Java9SslUtils.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedExceptionAction
                public Method run() {
                    return SSLEngine.class.getMethod("getHandshakeApplicationProtocol", new Class[0]);
                }
            });
            method = method6;
            method6.invoke(sSLEngineCreateSSLEngine, new Object[0]);
            Method method7 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.netty.handler.ssl.Java9SslUtils.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedExceptionAction
                public Method run() {
                    return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
                }
            });
            method2 = method7;
            method7.invoke(sSLEngineCreateSSLEngine, new Object[0]);
            Method method8 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.netty.handler.ssl.Java9SslUtils.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedExceptionAction
                public Method run() {
                    return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
                }
            });
            method3 = method8;
            SSLParameters sSLParameters = sSLEngineCreateSSLEngine.getSSLParameters();
            Object[] objArr = new Object[1];
            objArr[0] = EmptyArrays.EMPTY_STRINGS;
            method8.invoke(sSLParameters, objArr);
            Method method9 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.netty.handler.ssl.Java9SslUtils.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedExceptionAction
                public Method run() {
                    return SSLEngine.class.getMethod("setHandshakeApplicationProtocolSelector", BiFunction.class);
                }
            });
            method4 = method9;
            Object[] objArr2 = new Object[1];
            objArr2[0] = new BiFunction<SSLEngine, List<String>, String>() { // from class: io.netty.handler.ssl.Java9SslUtils.5
                @Override // java.util.function.BiFunction
                public String apply(SSLEngine sSLEngine, List<String> list) {
                    return null;
                }
            };
            method9.invoke(sSLEngineCreateSSLEngine, objArr2);
            Method method10 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction<Method>() { // from class: io.netty.handler.ssl.Java9SslUtils.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedExceptionAction
                public Method run() {
                    return SSLEngine.class.getMethod("getHandshakeApplicationProtocolSelector", new Class[0]);
                }
            });
            method5 = method10;
            method10.invoke(sSLEngineCreateSSLEngine, new Object[0]);
        } catch (Throwable th) {
            logger.error("Unable to initialize Java9SslUtils, but the detected javaVersion was: {}", Integer.valueOf(PlatformDependent.javaVersion()), th);
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        GET_HANDSHAKE_APPLICATION_PROTOCOL = method;
        GET_APPLICATION_PROTOCOL = method2;
        SET_APPLICATION_PROTOCOLS = method3;
        SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method4;
        GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method5;
    }
}
