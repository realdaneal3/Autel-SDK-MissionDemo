package io.netty.handler.ssl;

import io.netty.handler.ssl.JdkApplicationProtocolNegotiator;
import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/Java9SslEngine.class */
final class Java9SslEngine extends JdkSslEngine {
    public static final /* synthetic */ boolean $assertionsDisabled = !Java9SslEngine.class.desiredAssertionStatus();
    private final JdkApplicationProtocolNegotiator.ProtocolSelectionListener selectionListener;
    private final AlpnSelector alpnSelector;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/Java9SslEngine$AlpnSelector.class */
    public final class AlpnSelector implements BiFunction<SSLEngine, List<String>, String> {
        public static final /* synthetic */ boolean $assertionsDisabled = !Java9SslEngine.class.desiredAssertionStatus();
        private final JdkApplicationProtocolNegotiator.ProtocolSelector selector;
        private boolean called;

        public AlpnSelector(JdkApplicationProtocolNegotiator.ProtocolSelector protocolSelector) {
            this.selector = protocolSelector;
        }

        @Override // java.util.function.BiFunction
        public String apply(SSLEngine sSLEngine, List<String> list) {
            if (!$assertionsDisabled && this.called) {
                throw new AssertionError();
            }
            this.called = true;
            try {
                String strSelect = this.selector.select(list);
                String str = strSelect;
                if (strSelect == null) {
                    str = "";
                }
                return str;
            } catch (Exception unused) {
                return null;
            }
        }

        public void checkUnsupported() {
            if (this.called) {
                return;
            }
            String applicationProtocol = Java9SslEngine.this.getApplicationProtocol();
            if (!$assertionsDisabled && applicationProtocol == null) {
                throw new AssertionError();
            }
            if (applicationProtocol.isEmpty()) {
                this.selector.unsupported();
            }
        }
    }

    public Java9SslEngine(SSLEngine sSLEngine, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, boolean z) throws Throwable {
        super(sSLEngine);
        if (!z) {
            this.selectionListener = jdkApplicationProtocolNegotiator.protocolListenerFactory().newListener(this, jdkApplicationProtocolNegotiator.protocols());
            this.alpnSelector = null;
            Java9SslUtils.setApplicationProtocols(sSLEngine, jdkApplicationProtocolNegotiator.protocols());
        } else {
            this.selectionListener = null;
            AlpnSelector alpnSelector = new AlpnSelector(jdkApplicationProtocolNegotiator.protocolSelectorFactory().newSelector(this, new LinkedHashSet(jdkApplicationProtocolNegotiator.protocols())));
            this.alpnSelector = alpnSelector;
            Java9SslUtils.setHandshakeApplicationProtocolSelector(sSLEngine, alpnSelector);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.handler.ssl.Java9SslEngine$AlpnSelector, java.lang.Throwable] */
    private SSLEngineResult verifyProtocolSelection(SSLEngineResult sSLEngineResult) {
        if (sSLEngineResult.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
            ?? r0 = this.alpnSelector;
            if (r0 == 0) {
                String applicationProtocol = getApplicationProtocol();
                if (!$assertionsDisabled && applicationProtocol == null) {
                    throw new AssertionError();
                }
                if (applicationProtocol.isEmpty()) {
                    this.selectionListener.unsupported();
                } else {
                    this.selectionListener.selected(applicationProtocol);
                }
            } else {
                if (!$assertionsDisabled && this.selectionListener != null) {
                    throw new AssertionError();
                }
                r0.checkUnsupported();
            }
        }
        return sSLEngineResult;
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return verifyProtocolSelection(super.wrap(byteBuffer, byteBuffer2));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer[] byteBufferArr, ByteBuffer byteBuffer) {
        return verifyProtocolSelection(super.wrap(byteBufferArr, byteBuffer));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult wrap(ByteBuffer[] byteBufferArr, int i, int i2, ByteBuffer byteBuffer) {
        return verifyProtocolSelection(super.wrap(byteBufferArr, i, i2, byteBuffer));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return verifyProtocolSelection(super.unwrap(byteBuffer, byteBuffer2));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        return verifyProtocolSelection(super.unwrap(byteBuffer, byteBufferArr));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr, int i, int i2) {
        return verifyProtocolSelection(super.unwrap(byteBuffer, byteBufferArr, i, i2));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine
    public void setNegotiatedApplicationProtocol(String str) {
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, io.netty.handler.ssl.ApplicationProtocolAccessor
    public String getNegotiatedApplicationProtocol() {
        String applicationProtocol = getApplicationProtocol();
        String str = applicationProtocol;
        if (applicationProtocol == null) {
            return str;
        }
        if (str.isEmpty()) {
            str = null;
        }
        return str;
    }

    @Override // javax.net.ssl.SSLEngine
    public String getApplicationProtocol() {
        return Java9SslUtils.getApplicationProtocol(getWrappedEngine());
    }

    @Override // javax.net.ssl.SSLEngine
    public String getHandshakeApplicationProtocol() {
        return Java9SslUtils.getHandshakeApplicationProtocol(getWrappedEngine());
    }

    @Override // javax.net.ssl.SSLEngine
    public void setHandshakeApplicationProtocolSelector(BiFunction<SSLEngine, List<String>, String> biFunction) throws Throwable {
        Java9SslUtils.setHandshakeApplicationProtocolSelector(getWrappedEngine(), biFunction);
    }

    @Override // javax.net.ssl.SSLEngine
    public BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector() {
        return Java9SslUtils.getHandshakeApplicationProtocolSelector(getWrappedEngine());
    }
}
