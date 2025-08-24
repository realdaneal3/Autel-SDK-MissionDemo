package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import java.security.KeyStore;
import java.security.Provider;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.TrustManagerFactorySpi;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/util/SimpleTrustManagerFactory.class */
public abstract class SimpleTrustManagerFactory extends TrustManagerFactory {
    private static final Provider PROVIDER = new Provider("", 0.0d, "") { // from class: io.netty.handler.ssl.util.SimpleTrustManagerFactory.1
        private static final long serialVersionUID = -2680540247105807895L;
    };
    private static final FastThreadLocal<SimpleTrustManagerFactorySpi> CURRENT_SPI = new FastThreadLocal<SimpleTrustManagerFactorySpi>() { // from class: io.netty.handler.ssl.util.SimpleTrustManagerFactory.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.concurrent.FastThreadLocal
        public SimpleTrustManagerFactorySpi initialValue() {
            return new SimpleTrustManagerFactorySpi();
        }
    };

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/util/SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi.class */
    public static final class SimpleTrustManagerFactorySpi extends TrustManagerFactorySpi {
        private SimpleTrustManagerFactory parent;
        private volatile TrustManager[] trustManagers;

        public void init(SimpleTrustManagerFactory simpleTrustManagerFactory) {
            this.parent = simpleTrustManagerFactory;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw r0;
         */
        /* JADX WARN: Not initialized variable reg: 0, insn: 0x0013: THROW (r0 I:java.lang.Throwable), block:B:7:0x0013 */
        /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.handler.ssl.util.SimpleTrustManagerFactory, java.lang.Throwable] */
        @Override // javax.net.ssl.TrustManagerFactorySpi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void engineInit(java.security.KeyStore r5) throws java.lang.Throwable {
            /*
                r4 = this;
                r0 = r4
                io.netty.handler.ssl.util.SimpleTrustManagerFactory r0 = r0.parent     // Catch: java.lang.Exception -> L9 java.security.KeyStoreException -> L13
                r1 = r5
                r0.engineInit(r1)     // Catch: java.lang.Exception -> L9 java.security.KeyStoreException -> L13
                return
            L9:
                r4 = move-exception
                java.security.KeyStoreException r0 = new java.security.KeyStoreException
                r1 = r0
                r2 = r4
                r1.<init>(r2)
                throw r0
            L13:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.util.SimpleTrustManagerFactory.SimpleTrustManagerFactorySpi.engineInit(java.security.KeyStore):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw r0;
         */
        /* JADX WARN: Not initialized variable reg: 0, insn: 0x0013: THROW (r0 I:java.lang.Throwable), block:B:7:0x0013 */
        /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.handler.ssl.util.SimpleTrustManagerFactory, java.lang.Throwable] */
        @Override // javax.net.ssl.TrustManagerFactorySpi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void engineInit(javax.net.ssl.ManagerFactoryParameters r5) throws java.lang.Throwable {
            /*
                r4 = this;
                r0 = r4
                io.netty.handler.ssl.util.SimpleTrustManagerFactory r0 = r0.parent     // Catch: java.lang.Exception -> L9 java.security.InvalidAlgorithmParameterException -> L13
                r1 = r5
                r0.engineInit(r1)     // Catch: java.lang.Exception -> L9 java.security.InvalidAlgorithmParameterException -> L13
                return
            L9:
                r4 = move-exception
                java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
                r1 = r0
                r2 = r4
                r1.<init>(r2)
                throw r0
            L13:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.util.SimpleTrustManagerFactory.SimpleTrustManagerFactorySpi.engineInit(javax.net.ssl.ManagerFactoryParameters):void");
        }

        @Override // javax.net.ssl.TrustManagerFactorySpi
        public TrustManager[] engineGetTrustManagers() {
            TrustManager[] trustManagerArr = this.trustManagers;
            TrustManager[] trustManagerArrEngineGetTrustManagers = trustManagerArr;
            if (trustManagerArr == null) {
                trustManagerArrEngineGetTrustManagers = this.parent.engineGetTrustManagers();
                if (PlatformDependent.javaVersion() >= 7) {
                    for (int i = 0; i < trustManagerArrEngineGetTrustManagers.length; i++) {
                        TrustManager trustManager = trustManagerArrEngineGetTrustManagers[i];
                        if ((trustManager instanceof X509TrustManager) && !(trustManager instanceof X509ExtendedTrustManager)) {
                            trustManagerArrEngineGetTrustManagers[i] = new X509TrustManagerWrapper((X509TrustManager) trustManager);
                        }
                    }
                }
                this.trustManagers = trustManagerArrEngineGetTrustManagers;
            }
            return (TrustManager[]) trustManagerArrEngineGetTrustManagers.clone();
        }
    }

    public SimpleTrustManagerFactory() {
        this("");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SimpleTrustManagerFactory(String str) {
        FastThreadLocal<SimpleTrustManagerFactorySpi> fastThreadLocal = CURRENT_SPI;
        super(fastThreadLocal.get(), PROVIDER, str);
        fastThreadLocal.get().init(this);
        fastThreadLocal.remove();
        if (str == null) {
            throw new NullPointerException("name");
        }
    }

    public abstract void engineInit(KeyStore keyStore);

    public abstract void engineInit(ManagerFactoryParameters managerFactoryParameters);

    public abstract TrustManager[] engineGetTrustManagers();
}
