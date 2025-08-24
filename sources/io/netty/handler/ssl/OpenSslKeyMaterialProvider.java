package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.SSL;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509KeyManager;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslKeyMaterialProvider.class */
class OpenSslKeyMaterialProvider {
    private final X509KeyManager keyManager;
    private final String password;

    public OpenSslKeyMaterialProvider(X509KeyManager x509KeyManager, String str) {
        this.keyManager = x509KeyManager;
        this.password = str;
    }

    public X509KeyManager keyManager() {
        return this.keyManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [io.netty.handler.ssl.OpenSslKeyMaterial] */
    public OpenSslKeyMaterial chooseKeyMaterial(ByteBufAllocator byteBufAllocator, String str) {
        DefaultOpenSslKeyMaterial defaultOpenSslKeyMaterial;
        DefaultOpenSslKeyMaterial keyMaterial;
        X509Certificate[] certificateChain = this.keyManager.getCertificateChain(str);
        if (certificateChain == null || certificateChain.length == 0) {
            return null;
        }
        PrivateKey privateKey = this.keyManager.getPrivateKey(str);
        PemEncoded pem = PemX509Certificate.toPEM(byteBufAllocator, true, certificateChain);
        long bio = 0;
        try {
            long bio2 = ReferenceCountedOpenSslContext.toBIO(byteBufAllocator, pem.retain());
            long x509Chain = SSL.parseX509Chain(bio2);
            if (privateKey instanceof OpenSslPrivateKey) {
                keyMaterial = ((OpenSslPrivateKey) privateKey).toKeyMaterial(x509Chain, certificateChain);
            } else {
                bio = ReferenceCountedOpenSslContext.toBIO(byteBufAllocator, privateKey);
                long privateKey2 = privateKey == null ? 0L : SSL.parsePrivateKey(bio, this.password);
                keyMaterial = defaultOpenSslKeyMaterial;
                defaultOpenSslKeyMaterial = new DefaultOpenSslKeyMaterial(x509Chain, privateKey2, certificateChain);
            }
            DefaultOpenSslKeyMaterial defaultOpenSslKeyMaterial2 = keyMaterial;
            SSL.freeBIO(bio2);
            SSL.freeBIO(bio);
            pem.release();
            return defaultOpenSslKeyMaterial2;
        } catch (Throwable th) {
            SSL.freeBIO(0L);
            SSL.freeBIO(0L);
            if (0 != 0) {
                SSL.freeX509Chain(0L);
            }
            if (0 != 0) {
                SSL.freePrivateKey(0L);
            }
            pem.release();
            throw th;
        }
    }

    public void destroy() {
    }
}
