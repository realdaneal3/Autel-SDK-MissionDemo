package io.netty.handler.ssl;

import javax.net.ssl.SSLSession;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslSession.class */
interface OpenSslSession extends SSLSession {
    void handshakeFinished();

    void tryExpandApplicationBufferSize(int i);
}
