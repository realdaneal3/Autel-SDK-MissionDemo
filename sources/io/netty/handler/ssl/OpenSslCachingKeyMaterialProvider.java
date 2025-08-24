package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.net.ssl.X509KeyManager;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslCachingKeyMaterialProvider.class */
final class OpenSslCachingKeyMaterialProvider extends OpenSslKeyMaterialProvider {
    private final ConcurrentMap<String, OpenSslKeyMaterial> cache;

    public OpenSslCachingKeyMaterialProvider(X509KeyManager x509KeyManager, String str) {
        super(x509KeyManager, str);
        this.cache = new ConcurrentHashMap();
    }

    @Override // io.netty.handler.ssl.OpenSslKeyMaterialProvider
    public OpenSslKeyMaterial chooseKeyMaterial(ByteBufAllocator byteBufAllocator, String str) {
        OpenSslKeyMaterial openSslKeyMaterial = this.cache.get(str);
        OpenSslKeyMaterial openSslKeyMaterial2 = openSslKeyMaterial;
        if (openSslKeyMaterial == null) {
            OpenSslKeyMaterial openSslKeyMaterialChooseKeyMaterial = super.chooseKeyMaterial(byteBufAllocator, str);
            openSslKeyMaterial2 = openSslKeyMaterialChooseKeyMaterial;
            if (openSslKeyMaterialChooseKeyMaterial == null) {
                return null;
            }
            OpenSslKeyMaterial openSslKeyMaterialPutIfAbsent = this.cache.putIfAbsent(str, openSslKeyMaterial2);
            if (openSslKeyMaterialPutIfAbsent != null) {
                openSslKeyMaterial2.release();
                openSslKeyMaterial2 = openSslKeyMaterialPutIfAbsent;
            }
        }
        return openSslKeyMaterial2.retain();
    }

    @Override // io.netty.handler.ssl.OpenSslKeyMaterialProvider
    public void destroy() {
        do {
            Iterator<OpenSslKeyMaterial> it = this.cache.values().iterator();
            while (it.hasNext()) {
                it.next().release();
                it.remove();
            }
        } while (!this.cache.isEmpty());
    }
}
