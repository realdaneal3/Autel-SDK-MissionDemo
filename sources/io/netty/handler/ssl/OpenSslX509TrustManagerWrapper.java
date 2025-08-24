package io.netty.handler.ssl;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedAction;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslX509TrustManagerWrapper.class */
final class OpenSslX509TrustManagerWrapper {
    private static final InternalLogger LOGGER;
    private static final TrustManagerWrapper WRAPPER;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslX509TrustManagerWrapper$TrustManagerWrapper.class */
    public interface TrustManagerWrapper {
        X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager);
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper.class */
    public static final class UnsafeTrustManagerWrapper implements TrustManagerWrapper {
        private final long spiOffset;
        private final long tmOffset;

        public UnsafeTrustManagerWrapper(long j, long j2) {
            this.spiOffset = j;
            this.tmOffset = j2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v10, types: [javax.net.ssl.X509TrustManager] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
        @Override // io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.TrustManagerWrapper
        public X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) throws KeyManagementException {
            ?? r0 = x509TrustManager instanceof X509ExtendedTrustManager;
            if (r0 == 0) {
                try {
                    SSLContext sSLContextNewSSLContext = OpenSslX509TrustManagerWrapper.newSSLContext();
                    sSLContextNewSSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                    Object object = PlatformDependent.getObject(sSLContextNewSSLContext, this.spiOffset);
                    if (object != null) {
                        Object object2 = PlatformDependent.getObject(object, this.tmOffset);
                        if (object2 instanceof X509ExtendedTrustManager) {
                            r0 = (X509TrustManager) object2;
                            return r0;
                        }
                    }
                } catch (KeyManagementException unused) {
                    PlatformDependent.throwException(r0);
                } catch (NoSuchAlgorithmException unused2) {
                    PlatformDependent.throwException(r0);
                }
            }
            return x509TrustManager;
        }
    }

    private OpenSslX509TrustManagerWrapper() {
    }

    public static X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
        return WRAPPER.wrapIfNeeded(x509TrustManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SSLContext newSSLContext() {
        return SSLContext.getInstance(JdkSslContext.PROTOCOL);
    }

    static {
        SSLContext sSLContext;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) OpenSslX509TrustManagerWrapper.class);
        LOGGER = internalLoggerFactory;
        TrustManagerWrapper trustManagerWrapper = trustManagerWrapper;
        TrustManagerWrapper trustManagerWrapper2 = new TrustManagerWrapper() { // from class: io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.1
            @Override // io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.TrustManagerWrapper
            public X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
                return x509TrustManager;
            }
        };
        Throwable th = null;
        if (PlatformDependent.getUnsafeUnavailabilityCause() == null) {
            try {
                SSLContext sSLContextNewSSLContext = newSSLContext();
                sSLContext = sSLContextNewSSLContext;
                TrustManager[] trustManagerArr = new TrustManager[1];
                trustManagerArr[0] = new X509TrustManager() { // from class: io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.2
                    @Override // javax.net.ssl.X509TrustManager
                    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public X509Certificate[] getAcceptedIssuers() {
                        return EmptyArrays.EMPTY_X509_CERTIFICATES;
                    }
                };
                sSLContextNewSSLContext.init(null, trustManagerArr, null);
            } catch (Throwable th2) {
                th = th2;
                sSLContext = null;
            }
            if (th != null) {
                LOGGER.debug("Unable to access wrapped TrustManager", th);
            } else {
                final SSLContext sSLContext2 = sSLContext;
                Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.3
                    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0053: RETURN (r0 I:java.lang.Object) A[TRY_LEAVE], block:B:20:0x0053 */
                    @Override // java.security.PrivilegedAction
                    public Object run() throws NoSuchFieldException {
                        Object obj;
                        NoSuchFieldException noSuchFieldException;
                        Class<? super Object> superclass;
                        try {
                            try {
                                long jObjectFieldOffset = PlatformDependent.objectFieldOffset(SSLContext.class.getDeclaredField("contextSpi"));
                                Object object = PlatformDependent.getObject(sSLContext2, jObjectFieldOffset);
                                if (object != null) {
                                    Class<?> cls = object.getClass();
                                    do {
                                        try {
                                            long jObjectFieldOffset2 = PlatformDependent.objectFieldOffset(cls.getDeclaredField("trustManager"));
                                            if (PlatformDependent.getObject(object, jObjectFieldOffset2) instanceof X509ExtendedTrustManager) {
                                                return new UnsafeTrustManagerWrapper(jObjectFieldOffset, jObjectFieldOffset2);
                                            }
                                        } catch (NoSuchFieldException unused) {
                                        }
                                        superclass = cls.getSuperclass();
                                        cls = superclass;
                                    } while (superclass != null);
                                }
                                noSuchFieldException = new NoSuchFieldException();
                                throw noSuchFieldException;
                            } catch (NoSuchFieldException unused2) {
                                return noSuchFieldException;
                            }
                        } catch (SecurityException unused3) {
                            return obj;
                        }
                    }
                });
                if (objDoPrivileged instanceof Throwable) {
                    LOGGER.debug("Unable to access wrapped TrustManager", (Throwable) objDoPrivileged);
                } else {
                    trustManagerWrapper = (TrustManagerWrapper) objDoPrivileged;
                }
            }
        } else {
            internalLoggerFactory.debug("Unable to access wrapped TrustManager", (Throwable) null);
        }
        WRAPPER = trustManagerWrapper;
    }
}
