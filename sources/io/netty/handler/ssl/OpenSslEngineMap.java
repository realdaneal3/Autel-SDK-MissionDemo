package io.netty.handler.ssl;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslEngineMap.class */
interface OpenSslEngineMap {
    ReferenceCountedOpenSslEngine remove(long j);

    void add(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine);

    ReferenceCountedOpenSslEngine get(long j);
}
