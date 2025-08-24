package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509KeyManager;
import javax.security.auth.x500.X500Principal;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslKeyMaterialManager.class */
final class OpenSslKeyMaterialManager {
    public static final String KEY_TYPE_RSA = "RSA";
    public static final String KEY_TYPE_DH_RSA = "DH_RSA";
    public static final String KEY_TYPE_EC = "EC";
    public static final String KEY_TYPE_EC_EC = "EC_EC";
    public static final String KEY_TYPE_EC_RSA = "EC_RSA";
    private static final Map<String, String> KEY_TYPES;
    private final OpenSslKeyMaterialProvider provider;

    public OpenSslKeyMaterialManager(OpenSslKeyMaterialProvider openSslKeyMaterialProvider) {
        this.provider = openSslKeyMaterialProvider;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        throw r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void setKeyMaterial(io.netty.handler.ssl.ReferenceCountedOpenSslEngine r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = r4
            r1 = 0
            r4 = r1
            io.netty.handler.ssl.OpenSslKeyMaterialProvider r0 = r0.provider     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L28 javax.net.ssl.SSLException -> L32
            r1 = r5
            io.netty.buffer.ByteBufAllocator r1 = r1.alloc     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L28 javax.net.ssl.SSLException -> L32
            r2 = r6
            io.netty.handler.ssl.OpenSslKeyMaterial r0 = r0.chooseKeyMaterial(r1, r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L28 javax.net.ssl.SSLException -> L32
            r1 = r0
            r4 = r1
            if (r0 == 0) goto L18
            r0 = r5
            r1 = r4
            r0.setKeyMaterial(r1)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L28 javax.net.ssl.SSLException -> L32
        L18:
            r0 = r4
            if (r0 == 0) goto L23
            r0 = r4
            boolean r0 = r0.release()
        L23:
            return
        L24:
            r5 = move-exception
            goto L33
        L28:
            r5 = move-exception
            javax.net.ssl.SSLException r0 = new javax.net.ssl.SSLException     // Catch: java.lang.Throwable -> L24
            r1 = r0
            r2 = r5
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L24
            throw r0     // Catch: java.lang.Throwable -> L24
        L32:
            throw r0     // Catch: java.lang.Throwable -> L24 java.lang.Throwable -> L24
        L33:
            r0 = r4
            if (r0 == 0) goto L3e
            r0 = r4
            boolean r0 = r0.release()
        L3e:
            r0 = r5
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslKeyMaterialManager.setKeyMaterial(io.netty.handler.ssl.ReferenceCountedOpenSslEngine, java.lang.String):void");
    }

    private String chooseClientAlias(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String[] strArr, X500Principal[] x500PrincipalArr) {
        X509KeyManager x509KeyManagerKeyManager = this.provider.keyManager();
        return x509KeyManagerKeyManager instanceof X509ExtendedKeyManager ? ((X509ExtendedKeyManager) x509KeyManagerKeyManager).chooseEngineClientAlias(strArr, x500PrincipalArr, referenceCountedOpenSslEngine) : x509KeyManagerKeyManager.chooseClientAlias(strArr, x500PrincipalArr, null);
    }

    private String chooseServerAlias(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String str) {
        X509KeyManager x509KeyManagerKeyManager = this.provider.keyManager();
        return x509KeyManagerKeyManager instanceof X509ExtendedKeyManager ? ((X509ExtendedKeyManager) x509KeyManagerKeyManager).chooseEngineServerAlias(str, null, referenceCountedOpenSslEngine) : x509KeyManagerKeyManager.chooseServerAlias(str, null, null);
    }

    static {
        HashMap map = new HashMap();
        KEY_TYPES = map;
        map.put(KEY_TYPE_RSA, KEY_TYPE_RSA);
        map.put("DHE_RSA", KEY_TYPE_RSA);
        map.put("ECDHE_RSA", KEY_TYPE_RSA);
        map.put("ECDHE_ECDSA", KEY_TYPE_EC);
        map.put("ECDH_RSA", KEY_TYPE_EC_RSA);
        map.put("ECDH_ECDSA", KEY_TYPE_EC_EC);
        map.put(KEY_TYPE_DH_RSA, KEY_TYPE_DH_RSA);
    }

    public void setKeyMaterialServerSide(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        String strChooseServerAlias;
        String[] strArrAuthenticationMethods = SSL.authenticationMethods(referenceCountedOpenSslEngine.sslPointer());
        HashSet hashSet = new HashSet(strArrAuthenticationMethods.length);
        for (String str : strArrAuthenticationMethods) {
            String str2 = KEY_TYPES.get(str);
            if (str2 != null && (strChooseServerAlias = chooseServerAlias(referenceCountedOpenSslEngine, str2)) != null && hashSet.add(strChooseServerAlias)) {
                setKeyMaterial(referenceCountedOpenSslEngine, strChooseServerAlias);
            }
        }
    }

    public void setKeyMaterialClientSide(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String[] strArr, X500Principal[] x500PrincipalArr) {
        String strChooseClientAlias = chooseClientAlias(referenceCountedOpenSslEngine, strArr, x500PrincipalArr);
        if (strChooseClientAlias != null) {
            setKeyMaterial(referenceCountedOpenSslEngine, strChooseClientAlias);
        }
    }
}
