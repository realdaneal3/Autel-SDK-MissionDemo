package io.netty.handler.ssl;

import com.autel.base.proguard.e;
import com.autel.base.proguard.j;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.ssl.ApplicationProtocolConfig;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.Lock;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;
import javax.net.ssl.SSLSessionContext;
import javax.security.cert.X509Certificate;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/ReferenceCountedOpenSslEngine.class */
public class ReferenceCountedOpenSslEngine extends SSLEngine implements ReferenceCounted, ApplicationProtocolAccessor {
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_3 = 5;
    private static final int DEFAULT_HOSTNAME_VALIDATION_FLAGS = 0;
    private long ssl;
    private long networkBIO;
    private HandshakeState handshakeState;
    private boolean receivedShutdown;
    private volatile int destroyed;
    private volatile String applicationProtocol;
    private final ResourceLeakTracker<ReferenceCountedOpenSslEngine> leak;
    private final AbstractReferenceCounted refCnt;
    private volatile ClientAuth clientAuth;
    private volatile Certificate[] localCertificateChain;
    private volatile long lastAccessed;
    private String endPointIdentificationAlgorithm;
    private Object algorithmConstraints;
    private List<String> sniHostNames;
    private volatile Collection<?> matchers;
    private boolean isInboundDone;
    private boolean outboundClosed;
    public final boolean jdkCompatibilityMode;
    private final boolean clientMode;
    public final ByteBufAllocator alloc;
    private final OpenSslEngineMap engineMap;
    private final OpenSslApplicationProtocolNegotiator apn;
    private final OpenSslSession session;
    private final ByteBuffer[] singleSrcBuffer;
    private final ByteBuffer[] singleDstBuffer;
    private final boolean enableOcsp;
    private int maxWrapOverhead;
    private int maxWrapBufferSize;
    public SSLHandshakeException handshakeException;
    public static final /* synthetic */ boolean $assertionsDisabled = !ReferenceCountedOpenSslEngine.class.desiredAssertionStatus();
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ReferenceCountedOpenSslEngine.class);
    private static final SSLException BEGIN_HANDSHAKE_ENGINE_CLOSED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), ReferenceCountedOpenSslEngine.class, "beginHandshake()");
    private static final SSLException HANDSHAKE_ENGINE_CLOSED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), ReferenceCountedOpenSslEngine.class, "handshake()");
    private static final SSLException RENEGOTIATION_UNSUPPORTED = (SSLException) ThrowableUtil.unknownStackTrace(new SSLException("renegotiation unsupported"), ReferenceCountedOpenSslEngine.class, "beginHandshake()");
    private static final ResourceLeakDetector<ReferenceCountedOpenSslEngine> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ReferenceCountedOpenSslEngine.class);
    private static final int[] OPENSSL_OP_NO_PROTOCOLS = {SSL.SSL_OP_NO_SSLv2, SSL.SSL_OP_NO_SSLv3, SSL.SSL_OP_NO_TLSv1, SSL.SSL_OP_NO_TLSv1_1, SSL.SSL_OP_NO_TLSv1_2, SSL.SSL_OP_NO_TLSv1_3};
    public static final int MAX_PLAINTEXT_LENGTH = SSL.SSL_MAX_PLAINTEXT_LENGTH;
    private static final int MAX_RECORD_SIZE = SSL.SSL_MAX_RECORD_LENGTH;
    private static final AtomicIntegerFieldUpdater<ReferenceCountedOpenSslEngine> DESTROYED_UPDATER = AtomicIntegerFieldUpdater.newUpdater(ReferenceCountedOpenSslEngine.class, "destroyed");
    private static final SSLEngineResult NEED_UNWRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
    private static final SSLEngineResult NEED_UNWRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
    private static final SSLEngineResult NEED_WRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
    private static final SSLEngineResult NEED_WRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
    private static final SSLEngineResult CLOSED_NOT_HANDSHAKING = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);

    /* renamed from: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$3, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/ReferenceCountedOpenSslEngine$3.class */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState;
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ClientAuth;
        public static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;

        static {
            int[] iArr = new int[ApplicationProtocolConfig.Protocol.values().length];
            $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol = iArr;
            try {
                iArr[ApplicationProtocolConfig.Protocol.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.ALPN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.NPN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ApplicationProtocolConfig.Protocol.NPN_AND_ALPN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ClientAuth.values().length];
            $SwitchMap$io$netty$handler$ssl$ClientAuth = iArr2;
            try {
                iArr2[ClientAuth.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.REQUIRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ClientAuth[ClientAuth.OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[HandshakeState.values().length];
            $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState = iArr3;
            try {
                iArr3[HandshakeState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.STARTED_IMPLICITLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[HandshakeState.STARTED_EXPLICITLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/ReferenceCountedOpenSslEngine$DefaultOpenSslSession.class */
    public final class DefaultOpenSslSession implements OpenSslSession {
        public static final /* synthetic */ boolean $assertionsDisabled = !ReferenceCountedOpenSslEngine.class.desiredAssertionStatus();
        private final OpenSslSessionContext sessionContext;
        private X509Certificate[] x509PeerCerts;
        private Certificate[] peerCerts;
        private Certificate[] localCerts;
        private String protocol;
        private String cipher;
        private byte[] id;
        private long creationTime;
        private volatile int applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
        private Map<String, Object> values;

        public DefaultOpenSslSession(OpenSslSessionContext openSslSessionContext) {
            this.sessionContext = openSslSessionContext;
        }

        private SSLSessionBindingEvent newSSLSessionBindingEvent(String str) {
            return new SSLSessionBindingEvent(ReferenceCountedOpenSslEngine.this.session, str);
        }

        private void notifyUnbound(Object obj, String str) {
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueUnbound(newSSLSessionBindingEvent(str));
            }
        }

        private void initPeerCerts() {
            byte[][] peerCertChain = SSL.getPeerCertChain(ReferenceCountedOpenSslEngine.this.ssl);
            if (ReferenceCountedOpenSslEngine.this.clientMode) {
                if (ReferenceCountedOpenSslEngine.isEmpty(peerCertChain)) {
                    this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                    this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                    return;
                } else {
                    this.peerCerts = new Certificate[peerCertChain.length];
                    this.x509PeerCerts = new X509Certificate[peerCertChain.length];
                    initCerts(peerCertChain, 0);
                    return;
                }
            }
            byte[] peerCertificate = SSL.getPeerCertificate(ReferenceCountedOpenSslEngine.this.ssl);
            if (ReferenceCountedOpenSslEngine.isEmpty(peerCertificate)) {
                this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
            } else {
                if (ReferenceCountedOpenSslEngine.isEmpty(peerCertChain)) {
                    this.peerCerts = new Certificate[]{new OpenSslX509Certificate(peerCertificate)};
                    this.x509PeerCerts = new X509Certificate[]{new OpenSslJavaxX509Certificate(peerCertificate)};
                    return;
                }
                Certificate[] certificateArr = new Certificate[peerCertChain.length + 1];
                this.peerCerts = certificateArr;
                this.x509PeerCerts = new X509Certificate[peerCertChain.length + 1];
                certificateArr[0] = new OpenSslX509Certificate(peerCertificate);
                this.x509PeerCerts[0] = new OpenSslJavaxX509Certificate(peerCertificate);
                initCerts(peerCertChain, 1);
            }
        }

        private void initCerts(byte[][] bArr, int i) {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                int i3 = i + i2;
                this.peerCerts[i3] = new OpenSslX509Certificate(bArr[i2]);
                this.x509PeerCerts[i3] = new OpenSslJavaxX509Certificate(bArr[i2]);
            }
        }

        private void selectApplicationProtocol() {
            String nextProtoNegotiated;
            ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior = ReferenceCountedOpenSslEngine.this.apn.selectedListenerFailureBehavior();
            List<String> listProtocols = ReferenceCountedOpenSslEngine.this.apn.protocols();
            switch (AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[ReferenceCountedOpenSslEngine.this.apn.protocol().ordinal()]) {
                case 1:
                    return;
                case 2:
                    String alpnSelected = SSL.getAlpnSelected(ReferenceCountedOpenSslEngine.this.ssl);
                    nextProtoNegotiated = alpnSelected;
                    if (alpnSelected == null) {
                        return;
                    }
                    break;
                case 3:
                    String nextProtoNegotiated2 = SSL.getNextProtoNegotiated(ReferenceCountedOpenSslEngine.this.ssl);
                    nextProtoNegotiated = nextProtoNegotiated2;
                    if (nextProtoNegotiated2 == null) {
                        return;
                    }
                    break;
                case 4:
                    String alpnSelected2 = SSL.getAlpnSelected(ReferenceCountedOpenSslEngine.this.ssl);
                    nextProtoNegotiated = alpnSelected2;
                    if (alpnSelected2 == null) {
                        nextProtoNegotiated = SSL.getNextProtoNegotiated(ReferenceCountedOpenSslEngine.this.ssl);
                    }
                    if (nextProtoNegotiated == null) {
                        return;
                    }
                    break;
                default:
                    throw new Error();
            }
            ReferenceCountedOpenSslEngine.this.applicationProtocol = selectApplicationProtocol(listProtocols, selectedListenerFailureBehavior, nextProtoNegotiated);
        }

        private String selectApplicationProtocol(List<String> list, ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior, String str) throws SSLException {
            if (selectedListenerFailureBehavior == ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT) {
                return str;
            }
            int size = list.size();
            if (!$assertionsDisabled && size <= 0) {
                throw new AssertionError();
            }
            if (list.contains(str)) {
                return str;
            }
            if (selectedListenerFailureBehavior == ApplicationProtocolConfig.SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL) {
                return list.get(size - 1);
            }
            throw new SSLException(e.a("unknown protocol ", str));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public byte[] getId() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                byte[] bArr = this.id;
                if (bArr == null) {
                    return EmptyArrays.EMPTY_BYTES;
                }
                return (byte[]) bArr.clone();
            }
        }

        @Override // javax.net.ssl.SSLSession
        public SSLSessionContext getSessionContext() {
            return this.sessionContext;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public long getCreationTime() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (this.creationTime == 0 && !ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                    this.creationTime = SSL.getTime(ReferenceCountedOpenSslEngine.this.ssl) * 1000;
                }
            }
            return this.creationTime;
        }

        @Override // javax.net.ssl.SSLSession
        public long getLastAccessedTime() {
            long j = ReferenceCountedOpenSslEngine.this.lastAccessed;
            long creationTime = j;
            if (j == -1) {
                creationTime = getCreationTime();
            }
            return creationTime;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine$DefaultOpenSslSession] */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v4 */
        @Override // javax.net.ssl.SSLSession
        public void invalidate() {
            ?? r0 = this;
            ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = ReferenceCountedOpenSslEngine.this;
            synchronized (referenceCountedOpenSslEngine) {
                if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                    SSL.setTimeout(ReferenceCountedOpenSslEngine.this.ssl, 0L);
                }
                r0 = referenceCountedOpenSslEngine;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public boolean isValid() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                    return false;
                }
                return System.currentTimeMillis() - (SSL.getTimeout(ReferenceCountedOpenSslEngine.this.ssl) * 1000) < SSL.getTime(ReferenceCountedOpenSslEngine.this.ssl) * 1000;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public void putValue(String str, Object obj) {
            Object objPut;
            HashMap map;
            if (str == null) {
                throw new NullPointerException("name");
            }
            if (obj == null) {
                throw new NullPointerException("value");
            }
            synchronized (this) {
                Map<String, Object> map2 = this.values;
                Map<String, Object> map3 = map2;
                if (map2 == null) {
                    map3 = map;
                    map = new HashMap(2);
                    this.values = map3;
                }
                objPut = map3.put(str, obj);
            }
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueBound(newSSLSessionBindingEvent(str));
            }
            notifyUnbound(objPut, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public Object getValue(String str) {
            if (str == null) {
                throw new NullPointerException("name");
            }
            synchronized (this) {
                Map<String, Object> map = this.values;
                if (map == null) {
                    return null;
                }
                return map.get(str);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public void removeValue(String str) {
            if (str == null) {
                throw new NullPointerException("name");
            }
            synchronized (this) {
                Map<String, Object> map = this.values;
                if (map == null) {
                    return;
                }
                notifyUnbound(map.remove(str), str);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public String[] getValueNames() {
            synchronized (this) {
                Map<String, Object> map = this.values;
                if (map == null || map.isEmpty()) {
                    return EmptyArrays.EMPTY_STRINGS;
                }
                return (String[]) map.keySet().toArray(new String[0]);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.netty.handler.ssl.OpenSslSession
        public void handshakeFinished() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                    throw new SSLException("Already closed");
                }
                this.id = SSL.getSessionId(ReferenceCountedOpenSslEngine.this.ssl);
                ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = ReferenceCountedOpenSslEngine.this;
                this.cipher = referenceCountedOpenSslEngine.toJavaCipherSuite(SSL.getCipherForSSL(referenceCountedOpenSslEngine.ssl));
                this.protocol = SSL.getVersion(ReferenceCountedOpenSslEngine.this.ssl);
                this.localCerts = ReferenceCountedOpenSslEngine.this.localCertificateChain;
                initPeerCerts();
                selectApplicationProtocol();
                ReferenceCountedOpenSslEngine.this.calculateMaxWrapOverhead();
                ReferenceCountedOpenSslEngine.this.handshakeState = HandshakeState.FINISHED;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public Certificate[] getPeerCertificates() {
            Certificate[] certificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (ReferenceCountedOpenSslEngine.isEmpty(this.peerCerts)) {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
                certificateArr = (Certificate[]) this.peerCerts.clone();
            }
            return certificateArr;
        }

        @Override // javax.net.ssl.SSLSession
        public Certificate[] getLocalCertificates() {
            Certificate[] certificateArr = this.localCerts;
            if (certificateArr == null) {
                return null;
            }
            return (Certificate[]) certificateArr.clone();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public X509Certificate[] getPeerCertificateChain() {
            X509Certificate[] x509CertificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (ReferenceCountedOpenSslEngine.isEmpty(this.x509PeerCerts)) {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
                x509CertificateArr = (X509Certificate[]) this.x509PeerCerts.clone();
            }
            return x509CertificateArr;
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getPeerPrincipal() {
            return ((java.security.cert.X509Certificate) getPeerCertificates()[0]).getSubjectX500Principal();
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getLocalPrincipal() {
            Certificate[] certificateArr = this.localCerts;
            if (certificateArr == null || certificateArr.length == 0) {
                return null;
            }
            return ((java.security.cert.X509Certificate) certificateArr[0]).getIssuerX500Principal();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.net.ssl.SSLSession
        public String getCipherSuite() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                String str = this.cipher;
                return str == null ? SslUtils.INVALID_CIPHER : str;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine$DefaultOpenSslSession] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
        @Override // javax.net.ssl.SSLSession
        public String getProtocol() {
            String str = this.protocol;
            String version = str;
            if (str == null) {
                ?? r0 = this;
                ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = ReferenceCountedOpenSslEngine.this;
                synchronized (referenceCountedOpenSslEngine) {
                    version = !ReferenceCountedOpenSslEngine.this.isDestroyed() ? SSL.getVersion(ReferenceCountedOpenSslEngine.this.ssl) : "";
                    r0 = referenceCountedOpenSslEngine;
                }
            }
            return version;
        }

        @Override // javax.net.ssl.SSLSession
        public String getPeerHost() {
            return ReferenceCountedOpenSslEngine.this.getPeerHost();
        }

        @Override // javax.net.ssl.SSLSession
        public int getPeerPort() {
            return ReferenceCountedOpenSslEngine.this.getPeerPort();
        }

        @Override // javax.net.ssl.SSLSession
        public int getPacketBufferSize() {
            return ReferenceCountedOpenSslEngine.this.maxEncryptedPacketLength();
        }

        @Override // javax.net.ssl.SSLSession
        public int getApplicationBufferSize() {
            return this.applicationBufferSize;
        }

        @Override // io.netty.handler.ssl.OpenSslSession
        public void tryExpandApplicationBufferSize(int i) {
            if (i <= ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH || this.applicationBufferSize == ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE) {
                return;
            }
            this.applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/ReferenceCountedOpenSslEngine$HandshakeState.class */
    public enum HandshakeState {
        NOT_STARTED,
        STARTED_IMPLICITLY,
        STARTED_EXPLICITLY,
        FINISHED
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v20, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.handler.ssl.ReferenceCountedOpenSslContext] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String] */
    public ReferenceCountedOpenSslEngine(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, ByteBufAllocator byteBufAllocator, String str, int i, boolean z, boolean z2) {
        super(str, i);
        this.handshakeState = HandshakeState.NOT_STARTED;
        this.refCnt = new AbstractReferenceCounted() { // from class: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.1
            public static final /* synthetic */ boolean $assertionsDisabled = !ReferenceCountedOpenSslEngine.class.desiredAssertionStatus();

            @Override // io.netty.util.ReferenceCounted
            public ReferenceCounted touch(Object obj) {
                if (ReferenceCountedOpenSslEngine.this.leak != null) {
                    ReferenceCountedOpenSslEngine.this.leak.record(obj);
                }
                return ReferenceCountedOpenSslEngine.this;
            }

            @Override // io.netty.util.AbstractReferenceCounted
            public void deallocate() {
                ReferenceCountedOpenSslEngine.this.shutdown();
                if (ReferenceCountedOpenSslEngine.this.leak != null) {
                    boolean zClose = ReferenceCountedOpenSslEngine.this.leak.close(ReferenceCountedOpenSslEngine.this);
                    if (!$assertionsDisabled && !zClose) {
                        throw new AssertionError();
                    }
                }
            }
        };
        ClientAuth clientAuth = ClientAuth.NONE;
        ClientAuth clientAuth2 = clientAuth;
        this.clientAuth = clientAuth;
        this.lastAccessed = -1L;
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        OpenSsl.ensureAvailability();
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        this.apn = (OpenSslApplicationProtocolNegotiator) referenceCountedOpenSslContext.applicationProtocolNegotiator();
        boolean zIsClient = referenceCountedOpenSslContext.isClient();
        this.clientMode = zIsClient;
        if (PlatformDependent.javaVersion() >= 7) {
            this.session = new ExtendedOpenSslSession(new DefaultOpenSslSession(referenceCountedOpenSslContext.sessionContext())) { // from class: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.2
                private String[] peerSupportedSignatureAlgorithms;
                private List requestedServerNames;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2] */
                /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
                @Override // io.netty.handler.ssl.ExtendedOpenSslSession, javax.net.ssl.ExtendedSSLSession
                public List getRequestedServerNames() {
                    AnonymousClass2 anonymousClass2;
                    List sniHostName;
                    if (ReferenceCountedOpenSslEngine.this.clientMode) {
                        return Java8SslUtils.getSniHostNames((List<String>) ReferenceCountedOpenSslEngine.this.sniHostNames);
                    }
                    ?? r0 = this;
                    synchronized (ReferenceCountedOpenSslEngine.this) {
                        if (r0.requestedServerNames == null) {
                            if (ReferenceCountedOpenSslEngine.this.isDestroyed() || SSL.getSniHostname(ReferenceCountedOpenSslEngine.this.ssl) == null) {
                                anonymousClass2 = this;
                                sniHostName = Collections.emptyList();
                            } else {
                                anonymousClass2 = this;
                                sniHostName = Java8SslUtils.getSniHostName(SSL.getSniHostname(ReferenceCountedOpenSslEngine.this.ssl).getBytes(CharsetUtil.UTF_8));
                            }
                            anonymousClass2.requestedServerNames = sniHostName;
                        }
                        r0 = this.requestedServerNames;
                    }
                    return r0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2] */
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String[]] */
                @Override // javax.net.ssl.ExtendedSSLSession
                public String[] getPeerSupportedSignatureAlgorithms() {
                    ?? r0 = this;
                    synchronized (ReferenceCountedOpenSslEngine.this) {
                        if (r0.peerSupportedSignatureAlgorithms == null) {
                            if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                                this.peerSupportedSignatureAlgorithms = EmptyArrays.EMPTY_STRINGS;
                            } else {
                                String[] sigAlgs = SSL.getSigAlgs(ReferenceCountedOpenSslEngine.this.ssl);
                                if (sigAlgs == null) {
                                    this.peerSupportedSignatureAlgorithms = EmptyArrays.EMPTY_STRINGS;
                                } else {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(sigAlgs.length);
                                    for (String str2 : sigAlgs) {
                                        String javaName = SignatureAlgorithmConverter.toJavaName(str2);
                                        if (javaName != null) {
                                            linkedHashSet.add(javaName);
                                        }
                                    }
                                    this.peerSupportedSignatureAlgorithms = (String[]) linkedHashSet.toArray(new String[0]);
                                }
                            }
                        }
                        r0 = (String[]) this.peerSupportedSignatureAlgorithms.clone();
                    }
                    return r0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v10, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2] */
                /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r0v14 */
                @Override // io.netty.handler.ssl.ExtendedOpenSslSession
                public List<byte[]> getStatusResponses() {
                    byte[] ocspResponse = null;
                    if (ReferenceCountedOpenSslEngine.this.enableOcsp && ReferenceCountedOpenSslEngine.this.clientMode) {
                        ?? r0 = this;
                        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = ReferenceCountedOpenSslEngine.this;
                        synchronized (referenceCountedOpenSslEngine) {
                            if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                                ocspResponse = SSL.getOcspResponse(ReferenceCountedOpenSslEngine.this.ssl);
                            }
                            r0 = referenceCountedOpenSslEngine;
                        }
                    }
                    return ocspResponse == null ? Collections.emptyList() : Collections.singletonList(ocspResponse);
                }
            };
        } else {
            this.session = new DefaultOpenSslSession(referenceCountedOpenSslContext.sessionContext());
        }
        ?? r0 = referenceCountedOpenSslContext;
        this.engineMap = referenceCountedOpenSslContext.engineMap;
        boolean z3 = referenceCountedOpenSslContext.enableOcsp;
        this.enableOcsp = z3;
        this.localCertificateChain = referenceCountedOpenSslContext.keyCertChain;
        this.jdkCompatibilityMode = z;
        Lock lock = r0.ctxLock.readLock();
        lock.lock();
        try {
            long j = r0.ctx;
            boolean z4 = !r0.isClient();
            r0 = zIsClient;
            long jNewSSL = SSL.newSSL(j, z4);
            lock.unlock();
            synchronized (this) {
                this.ssl = jNewSSL;
                try {
                    int bioNonApplicationBufferSize = referenceCountedOpenSslContext.getBioNonApplicationBufferSize();
                    this.networkBIO = SSL.bioNewByteBuffer(jNewSSL, bioNonApplicationBufferSize);
                    setClientAuth(r0 == 0 ? referenceCountedOpenSslContext.clientAuth : clientAuth2);
                    String[] strArr = referenceCountedOpenSslContext.protocols;
                    if (strArr != null) {
                        setEnabledProtocols(strArr);
                    }
                    int i2 = bioNonApplicationBufferSize;
                    if (zIsClient) {
                        i2 = bioNonApplicationBufferSize;
                        if (SslUtils.isValidHostNameForSNI(str)) {
                            ?? r3 = str;
                            SSL.setTlsExtHostName(this.ssl, (String) r3);
                            this.sniHostNames = Collections.singletonList(str);
                            i2 = r3;
                        }
                    }
                    if (z3) {
                        SSL.enableOcsp(this.ssl);
                    }
                    if (!z) {
                        long j2 = this.ssl;
                        SSL.setMode(j2, SSL.getMode(j2) | SSL.SSL_MODE_ENABLE_PARTIAL_WRITE);
                    }
                    r0 = this;
                    r0.calculateMaxWrapOverhead();
                } catch (Throwable th) {
                    th.shutdown();
                    PlatformDependent.throwException(r0);
                }
                r0 = z2;
            }
            this.leak = r0 != 0 ? leakDetector.track(this) : null;
        } catch (Throwable th2) {
            th2.unlock();
            throw r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int writePlaintextData(ByteBuffer byteBuffer, int i) {
        int i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            int iWriteToSSL = SSL.writeToSSL(this.ssl, bufferAddress(byteBuffer) + iPosition, i);
            i2 = iWriteToSSL;
            if (iWriteToSSL > 0) {
                byteBuffer.position(iPosition + i2);
            }
        } else {
            ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(i);
            try {
                byteBuffer.limit(iPosition + i);
                byteBufDirectBuffer.setBytes(0, byteBuffer);
                byteBuffer.limit(iLimit);
                int iWriteToSSL2 = SSL.writeToSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), i);
                if (iWriteToSSL2 > 0) {
                    byteBuffer.position(iPosition + iWriteToSSL2);
                } else {
                    byteBuffer.position(iPosition);
                }
                byteBufDirectBuffer.release();
                i2 = iWriteToSSL2;
            } catch (Throwable th) {
                th.release();
                throw this;
            }
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.buffer.ByteBuf, java.lang.Throwable] */
    private ByteBuf writeEncryptedData(ByteBuffer byteBuffer, int i) {
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + iPosition, i, false);
            return null;
        }
        ?? DirectBuffer = this.alloc.directBuffer(i);
        try {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(iPosition + i);
            DirectBuffer.writeBytes(byteBuffer);
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(DirectBuffer), i, false);
            return DirectBuffer;
        } catch (Throwable th) {
            th.release();
            PlatformDependent.throwException(DirectBuffer);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int readPlaintextData(ByteBuffer byteBuffer) {
        int i;
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            int fromSSL = SSL.readFromSSL(this.ssl, bufferAddress(byteBuffer) + iPosition, byteBuffer.limit() - iPosition);
            i = fromSSL;
            if (fromSSL > 0) {
                byteBuffer.position(iPosition + i);
            }
        } else {
            int iLimit = byteBuffer.limit();
            int iMin = Math.min(maxEncryptedPacketLength0(), iLimit - iPosition);
            ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(iMin);
            try {
                int fromSSL2 = SSL.readFromSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), iMin);
                if (fromSSL2 > 0) {
                    byteBuffer.limit(iPosition + fromSSL2);
                    byteBufDirectBuffer.getBytes(byteBufDirectBuffer.readerIndex(), byteBuffer);
                    byteBuffer.limit(iLimit);
                }
                byteBufDirectBuffer.release();
                i = fromSSL2;
            } catch (Throwable th) {
                th.release();
                throw this;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateMaxWrapOverhead() {
        this.maxWrapOverhead = SSL.getMaxWrapOverhead(this.ssl);
        this.maxWrapBufferSize = this.jdkCompatibilityMode ? maxEncryptedPacketLength0() : maxEncryptedPacketLength0() << 4;
    }

    private int sslPending0() {
        if (this.handshakeState != HandshakeState.FINISHED) {
            return 0;
        }
        return SSL.sslPending(this.ssl);
    }

    private boolean isBytesAvailableEnoughForWrap(int i, int i2, int i3) {
        return ((long) i) - (((long) this.maxWrapOverhead) * ((long) i3)) >= ((long) i2);
    }

    private SSLEngineResult newResult(SSLEngineResult.HandshakeStatus handshakeStatus, int i, int i2) {
        return newResult(SSLEngineResult.Status.OK, handshakeStatus, i, i2);
    }

    private SSLEngineResult newResult(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i, int i2) {
        if (!isOutboundDone()) {
            return new SSLEngineResult(status, handshakeStatus, i, i2);
        }
        if (isInboundDone()) {
            handshakeStatus = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
            shutdown();
        }
        return new SSLEngineResult(SSLEngineResult.Status.CLOSED, handshakeStatus, i, i2);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus, int i, int i2) {
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
        SSLEngineResult.HandshakeStatus handshakeStatus3 = handshakeStatus2;
        if (handshakeStatus != handshakeStatus2) {
            handshakeStatus3 = getHandshakeStatus();
        }
        return newResult(mayFinishHandshake(handshakeStatus3), i, i2);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i, int i2) {
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
        SSLEngineResult.HandshakeStatus handshakeStatus3 = handshakeStatus2;
        if (handshakeStatus != handshakeStatus2) {
            handshakeStatus3 = getHandshakeStatus();
        }
        return newResult(status, mayFinishHandshake(handshakeStatus3), i, i2);
    }

    private SSLException shutdownWithError(String str, int i) {
        return shutdownWithError(str, i, SSL.getLastErrorNumber());
    }

    private SSLException shutdownWithError(String str, int i, int i2) {
        String errorString = SSL.getErrorString(i2);
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} failed with {}: OpenSSL error: {} {}", str, Integer.valueOf(i), Integer.valueOf(i2), errorString);
        }
        shutdown();
        return this.handshakeState == HandshakeState.FINISHED ? new SSLException(errorString) : new SSLHandshakeException(errorString);
    }

    private SSLEngineResult sslReadErrorResult(int i, int i2, int i3, int i4) throws SSLException {
        if (SSL.bioLengthNonApplication(this.networkBIO) <= 0) {
            throw shutdownWithError("SSL_read", i, i2);
        }
        if (this.handshakeException == null && this.handshakeState != HandshakeState.FINISHED) {
            this.handshakeException = new SSLHandshakeException(SSL.getErrorString(i2));
        }
        SSL.clearError();
        return new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, i3, i4);
    }

    private void closeAll() throws SSLException {
        this.receivedShutdown = true;
        closeOutbound();
        closeInbound();
    }

    private void rejectRemoteInitiatedRenegotiation() throws SSLHandshakeException {
        if (isDestroyed() || SSL.getHandshakeCount(this.ssl) <= 1 || SslUtils.PROTOCOL_TLS_V1_3.equals(this.session.getProtocol()) || this.handshakeState != HandshakeState.FINISHED) {
            return;
        }
        shutdown();
        throw new SSLHandshakeException("remote-initiated renegotiation not allowed");
    }

    private ByteBuffer[] singleSrcBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleSrcBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private void resetSingleSrcBuffer() {
        this.singleSrcBuffer[0] = null;
    }

    private ByteBuffer[] singleDstBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleDstBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private void resetSingleDstBuffer() {
        this.singleDstBuffer[0] = null;
    }

    private boolean doSSLShutdown() {
        if (SSL.isInInit(this.ssl) != 0) {
            return false;
        }
        int iShutdownSSL = SSL.shutdownSSL(this.ssl);
        if (iShutdownSSL >= 0) {
            return true;
        }
        int error = SSL.getError(this.ssl, iShutdownSSL);
        if (error != SSL.SSL_ERROR_SYSCALL && error != SSL.SSL_ERROR_SSL) {
            SSL.clearError();
            return true;
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            int lastErrorNumber = SSL.getLastErrorNumber();
            internalLogger.debug("SSL_shutdown failed: OpenSSL error: {} {}", Integer.valueOf(lastErrorNumber), SSL.getErrorString(lastErrorNumber));
        }
        shutdown();
        return false;
    }

    private static boolean isProtocolEnabled(int i, int i2, String str) {
        return (i & i2) == 0 && OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str);
    }

    private void checkEngineClosed(SSLException sSLException) throws SSLException {
        if (isDestroyed()) {
            throw sSLException;
        }
    }

    private static SSLEngineResult.HandshakeStatus pendingStatus(int i) {
        return i > 0 ? SSLEngineResult.HandshakeStatus.NEED_WRAP : SSLEngineResult.HandshakeStatus.NEED_UNWRAP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    private SSLEngineResult.HandshakeStatus handshake() throws SSLException {
        if (this.handshakeState == HandshakeState.FINISHED) {
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
        checkEngineClosed(HANDSHAKE_ENGINE_CLOSED);
        SSLHandshakeException sSLHandshakeException = this.handshakeException;
        if (sSLHandshakeException != null) {
            if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
                return SSLEngineResult.HandshakeStatus.NEED_WRAP;
            }
            this.handshakeException = null;
            shutdown();
            throw sSLHandshakeException;
        }
        this.engineMap.add(this);
        if (this.lastAccessed == -1) {
            this.lastAccessed = System.currentTimeMillis();
        }
        int iDoHandshake = SSL.doHandshake(this.ssl);
        if (iDoHandshake > 0) {
            this.session.handshakeFinished();
            this.engineMap.remove(this.ssl);
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
        SSLHandshakeException sSLHandshakeException2 = this.handshakeException;
        if (sSLHandshakeException2 != null) {
            this.handshakeException = null;
            shutdown();
            throw sSLHandshakeException2;
        }
        int error = SSL.getError(this.ssl, iDoHandshake);
        if (error == SSL.SSL_ERROR_WANT_READ || error == SSL.SSL_ERROR_WANT_WRITE) {
            return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
        }
        throw shutdownWithError("SSL_do_handshake", error);
    }

    private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus) {
        return (handshakeStatus != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING || this.handshakeState == HandshakeState.FINISHED) ? handshakeStatus : handshake();
    }

    private SSLEngineResult.HandshakeStatus getHandshakeStatus(int i) {
        return needPendingStatus() ? pendingStatus(i) : SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private boolean needPendingStatus() {
        return (this.handshakeState == HandshakeState.NOT_STARTED || isDestroyed() || (this.handshakeState == HandshakeState.FINISHED && !isInboundDone() && !isOutboundDone())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String toJavaCipherSuite(String str) {
        if (str == null) {
            return null;
        }
        return CipherSuiteConverter.toJava(str, toJavaCipherSuitePrefix(SSL.getVersion(this.ssl)));
    }

    private static String toJavaCipherSuitePrefix(String str) {
        char cCharAt = (str == null || str.isEmpty()) ? (char) 0 : str.charAt(0);
        return cCharAt != 'S' ? cCharAt != 'T' ? "UNKNOWN" : JdkSslContext.PROTOCOL : "SSL";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setClientAuth(ClientAuth clientAuth) {
        if (this.clientMode) {
            return;
        }
        synchronized (this) {
            if (this.clientAuth == clientAuth) {
                return;
            }
            int i = AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ClientAuth[clientAuth.ordinal()];
            if (i == 1) {
                SSL.setVerify(this.ssl, 0, 10);
            } else if (i == 2) {
                SSL.setVerify(this.ssl, 2, 10);
            } else {
                if (i != 3) {
                    throw new Error(clientAuth.toString());
                }
                SSL.setVerify(this.ssl, 1, 10);
            }
            this.clientAuth = clientAuth;
        }
    }

    private static boolean isEndPointVerificationEnabled(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDestroyed() {
        return this.destroyed != 0;
    }

    private static long bufferAddress(ByteBuffer byteBuffer) {
        if ($assertionsDisabled || byteBuffer.isDirect()) {
            return PlatformDependent.hasUnsafe() ? PlatformDependent.directBufferAddress(byteBuffer) : Buffer.address(byteBuffer);
        }
        throw new AssertionError();
    }

    public final void setKeyMaterial(OpenSslKeyMaterial openSslKeyMaterial) {
        SSL.setKeyMaterial(this.ssl, openSslKeyMaterial.certificateChainAddress(), openSslKeyMaterial.privateKeyAddress());
        this.localCertificateChain = openSslKeyMaterial.certificateChain();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOcspResponse(byte[] bArr) {
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        }
        if (this.clientMode) {
            throw new IllegalStateException("Not a server SSLEngine");
        }
        synchronized (this) {
            SSL.setOcspResponse(this.ssl, bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [byte[]] */
    public byte[] getOcspResponse() {
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        }
        if (!this.clientMode) {
            throw new IllegalStateException("Not a client SSLEngine");
        }
        ?? ocspResponse = this;
        synchronized (ocspResponse) {
            ocspResponse = SSL.getOcspResponse(ocspResponse.ssl);
            return ocspResponse;
        }
    }

    @Override // io.netty.util.ReferenceCounted
    public final int refCnt() {
        return this.refCnt.refCnt();
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted retain() {
        this.refCnt.retain();
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted retain(int i) {
        this.refCnt.retain(i);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted touch() {
        this.refCnt.touch();
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final ReferenceCounted touch(Object obj) {
        this.refCnt.touch(obj);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release() {
        return this.refCnt.release();
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release(int i) {
        return this.refCnt.release(i);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLSession getHandshakeSession() {
        int i = AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
        if (i == 1 || i == 2) {
            return null;
        }
        return this.session;
    }

    public final synchronized long sslPointer() {
        return this.ssl;
    }

    public final synchronized void shutdown() {
        if (DESTROYED_UPDATER.compareAndSet(this, 0, 1)) {
            this.engineMap.remove(this.ssl);
            SSL.freeSSL(this.ssl);
            this.networkBIO = 0L;
            this.ssl = 0L;
            this.outboundClosed = true;
            this.isInboundDone = true;
        }
        SSL.clearError();
    }

    public final synchronized int maxWrapOverhead() {
        return this.maxWrapOverhead;
    }

    public final synchronized int maxEncryptedPacketLength() {
        return maxEncryptedPacketLength0();
    }

    public final int maxEncryptedPacketLength0() {
        return this.maxWrapOverhead + MAX_PLAINTEXT_LENGTH;
    }

    public final int calculateMaxLengthForWrap(int i, int i2) {
        return (int) Math.min(this.maxWrapBufferSize, (this.maxWrapOverhead * i2) + i);
    }

    public final synchronized int sslPending() {
        return sslPending0();
    }

    @Override // javax.net.ssl.SSLEngine
    public final SSLEngineResult wrap(ByteBuffer[] byteBufferArr, int i, int i2, ByteBuffer byteBuffer) {
        int i3;
        long j;
        long jMemoryAddress;
        int iWritableBytes;
        int iWritePlaintextData;
        if (byteBufferArr == null) {
            throw new IllegalArgumentException("srcs is null");
        }
        if (byteBuffer == null) {
            throw new IllegalArgumentException("dst is null");
        }
        if (i >= byteBufferArr.length || (i3 = i + i2) > byteBufferArr.length) {
            throw new IndexOutOfBoundsException(j.a("offset: ", i, ", length: ", i2, " (expected: offset <= offset + length <= srcs.length (").append(byteBufferArr.length).append("))").toString());
        }
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        synchronized (this) {
            if (isOutboundDone()) {
                return (isInboundDone() || isDestroyed()) ? CLOSED_NOT_HANDSHAKING : NEED_UNWRAP_CLOSED;
            }
            int i4 = 0;
            ByteBuf byteBuf = null;
            try {
                if (byteBuffer.isDirect()) {
                    j = this.networkBIO;
                    jMemoryAddress = bufferAddress(byteBuffer) + byteBuffer.position();
                    iWritableBytes = byteBuffer.remaining();
                } else {
                    ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(byteBuffer.remaining());
                    byteBuf = byteBufDirectBuffer;
                    j = this.networkBIO;
                    jMemoryAddress = OpenSsl.memoryAddress(byteBufDirectBuffer);
                    iWritableBytes = byteBufDirectBuffer.writableBytes();
                }
                SSL.bioSetByteBuffer(j, jMemoryAddress, iWritableBytes, true);
                int iBioLengthByteBuffer = SSL.bioLengthByteBuffer(this.networkBIO);
                if (this.outboundClosed) {
                    if (!isBytesAvailableEnoughForWrap(byteBuffer.remaining(), 2, 1)) {
                        ByteBuf byteBuf2 = byteBuf;
                        SSLEngineResult sSLEngineResult = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatus(), 0, 0);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf2 == null) {
                            byteBuffer.position(byteBuffer.position() + 0);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf3 = byteBuf;
                            ByteBuf byteBuf4 = byteBuf;
                            byteBuffer.put(byteBuf4.internalNioBuffer(byteBuf4.readerIndex(), 0));
                            byteBuf3.release();
                        }
                        return sSLEngineResult;
                    }
                    int iBioFlushByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                    if (iBioFlushByteBuffer <= 0) {
                        ByteBuf byteBuf5 = byteBuf;
                        SSLEngineResult sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf5 == null) {
                            byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf6 = byteBuf;
                            ByteBuf byteBuf7 = byteBuf;
                            byteBuffer.put(byteBuf7.internalNioBuffer(byteBuf7.readerIndex(), iBioFlushByteBuffer));
                            byteBuf6.release();
                        }
                        return sSLEngineResultNewResultMayFinishHandshake;
                    }
                    if (!doSSLShutdown()) {
                        ByteBuf byteBuf8 = byteBuf;
                        SSLEngineResult sSLEngineResultNewResultMayFinishHandshake2 = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, iBioFlushByteBuffer);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf8 == null) {
                            byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf9 = byteBuf;
                            ByteBuf byteBuf10 = byteBuf;
                            byteBuffer.put(byteBuf10.internalNioBuffer(byteBuf10.readerIndex(), iBioFlushByteBuffer));
                            byteBuf9.release();
                        }
                        return sSLEngineResultNewResultMayFinishHandshake2;
                    }
                    ByteBuf byteBuf11 = byteBuf;
                    int iBioLengthByteBuffer2 = iBioLengthByteBuffer - SSL.bioLengthByteBuffer(this.networkBIO);
                    SSLEngineResult sSLEngineResultNewResultMayFinishHandshake3 = newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, iBioLengthByteBuffer2);
                    SSL.bioClearByteBuffer(this.networkBIO);
                    if (byteBuf11 == null) {
                        byteBuffer.position(byteBuffer.position() + iBioLengthByteBuffer2);
                    } else {
                        if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                            throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                        }
                        ByteBuf byteBuf12 = byteBuf;
                        ByteBuf byteBuf13 = byteBuf;
                        byteBuffer.put(byteBuf13.internalNioBuffer(byteBuf13.readerIndex(), iBioLengthByteBuffer2));
                        byteBuf12.release();
                    }
                    return sSLEngineResultNewResultMayFinishHandshake3;
                }
                SSLEngineResult.HandshakeStatus handshakeStatusHandshake = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
                HandshakeState handshakeState = this.handshakeState;
                if (handshakeState != HandshakeState.FINISHED) {
                    if (handshakeState != HandshakeState.STARTED_EXPLICITLY) {
                        this.handshakeState = HandshakeState.STARTED_IMPLICITLY;
                    }
                    int iBioFlushByteBuffer2 = SSL.bioFlushByteBuffer(this.networkBIO);
                    if (iBioFlushByteBuffer2 > 0 && this.handshakeException != null) {
                        ByteBuf byteBuf14 = byteBuf;
                        SSLEngineResult sSLEngineResultNewResult = newResult(SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, iBioFlushByteBuffer2);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf14 == null) {
                            byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer2);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf15 = byteBuf;
                            ByteBuf byteBuf16 = byteBuf;
                            byteBuffer.put(byteBuf16.internalNioBuffer(byteBuf16.readerIndex(), iBioFlushByteBuffer2));
                            byteBuf15.release();
                        }
                        return sSLEngineResultNewResult;
                    }
                    handshakeStatusHandshake = handshake();
                    int iBioLengthByteBuffer3 = iBioLengthByteBuffer - SSL.bioLengthByteBuffer(this.networkBIO);
                    i4 = iBioLengthByteBuffer3;
                    if (iBioLengthByteBuffer3 > 0) {
                        SSLEngineResult.HandshakeStatus handshakeStatus = SSLEngineResult.HandshakeStatus.FINISHED;
                        SSLEngineResult.HandshakeStatus handshakeStatus2 = handshakeStatus;
                        if (handshakeStatusHandshake != handshakeStatus) {
                            handshakeStatus2 = i4 == iBioLengthByteBuffer ? SSLEngineResult.HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                        }
                        ByteBuf byteBuf17 = byteBuf;
                        SSLEngineResult sSLEngineResultNewResult2 = newResult(mayFinishHandshake(handshakeStatus2), 0, i4);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf17 == null) {
                            byteBuffer.position(byteBuffer.position() + i4);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf18 = byteBuf;
                            ByteBuf byteBuf19 = byteBuf;
                            byteBuffer.put(byteBuf19.internalNioBuffer(byteBuf19.readerIndex(), i4));
                            byteBuf18.release();
                        }
                        return sSLEngineResultNewResult2;
                    }
                    if (handshakeStatusHandshake == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                        SSLEngineResult sSLEngineResult2 = isOutboundDone() ? NEED_UNWRAP_CLOSED : NEED_UNWRAP_OK;
                        ByteBuf byteBuf20 = byteBuf;
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf20 == null) {
                            byteBuffer.position(byteBuffer.position() + i4);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf21 = byteBuf;
                            ByteBuf byteBuf22 = byteBuf;
                            byteBuffer.put(byteBuf22.internalNioBuffer(byteBuf22.readerIndex(), i4));
                            byteBuf21.release();
                        }
                        return sSLEngineResult2;
                    }
                    if (this.outboundClosed) {
                        ByteBuf byteBuf23 = byteBuf;
                        int iBioFlushByteBuffer3 = SSL.bioFlushByteBuffer(this.networkBIO);
                        SSLEngineResult sSLEngineResultNewResultMayFinishHandshake4 = newResultMayFinishHandshake(handshakeStatusHandshake, 0, iBioFlushByteBuffer3);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf23 == null) {
                            byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer3);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf24 = byteBuf;
                            ByteBuf byteBuf25 = byteBuf;
                            byteBuffer.put(byteBuf25.internalNioBuffer(byteBuf25.readerIndex(), iBioFlushByteBuffer3));
                            byteBuf24.release();
                        }
                        return sSLEngineResultNewResultMayFinishHandshake4;
                    }
                }
                if (this.jdkCompatibilityMode) {
                    int i5 = 0;
                    for (int i6 = i; i6 < i3; i6++) {
                        ByteBuffer byteBuffer2 = byteBufferArr[i6];
                        if (byteBuffer2 == null) {
                            throw new IllegalArgumentException("srcs[" + i6 + "] is null");
                        }
                        int i7 = i5;
                        int i8 = MAX_PLAINTEXT_LENGTH;
                        if (i7 != i8) {
                            int iRemaining = i5 + byteBuffer2.remaining();
                            i5 = iRemaining;
                            if (iRemaining > i8 || i5 < 0) {
                                i5 = i8;
                            }
                        }
                    }
                    if (!isBytesAvailableEnoughForWrap(byteBuffer.remaining(), i5, 1)) {
                        ByteBuf byteBuf26 = byteBuf;
                        SSLEngineResult sSLEngineResult3 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatus(), 0, 0);
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf26 == null) {
                            byteBuffer.position(byteBuffer.position() + i4);
                        } else {
                            if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                            }
                            ByteBuf byteBuf27 = byteBuf;
                            ByteBuf byteBuf28 = byteBuf;
                            byteBuffer.put(byteBuf28.internalNioBuffer(byteBuf28.readerIndex(), i4));
                            byteBuf27.release();
                        }
                        return sSLEngineResult3;
                    }
                }
                int i9 = 0;
                int iBioFlushByteBuffer4 = SSL.bioFlushByteBuffer(this.networkBIO);
                while (i < i3) {
                    ByteBuffer byteBuffer3 = byteBufferArr[i];
                    int iRemaining2 = byteBuffer3.remaining();
                    if (iRemaining2 != 0) {
                        if (this.jdkCompatibilityMode) {
                            iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, MAX_PLAINTEXT_LENGTH - i9));
                        } else {
                            int iRemaining3 = (byteBuffer.remaining() - iBioFlushByteBuffer4) - this.maxWrapOverhead;
                            if (iRemaining3 <= 0) {
                                ByteBuf byteBuf29 = byteBuf;
                                SSLEngineResult sSLEngineResult4 = new SSLEngineResult(SSLEngineResult.Status.BUFFER_OVERFLOW, getHandshakeStatus(), i9, iBioFlushByteBuffer4);
                                SSL.bioClearByteBuffer(this.networkBIO);
                                if (byteBuf29 == null) {
                                    byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                                } else {
                                    if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                        throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                    }
                                    ByteBuf byteBuf30 = byteBuf;
                                    ByteBuf byteBuf31 = byteBuf;
                                    byteBuffer.put(byteBuf31.internalNioBuffer(byteBuf31.readerIndex(), iBioFlushByteBuffer4));
                                    byteBuf30.release();
                                }
                                return sSLEngineResult4;
                            }
                            iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, iRemaining3));
                        }
                        int i10 = iWritePlaintextData;
                        if (i10 <= 0) {
                            int error = SSL.getError(this.ssl, i10);
                            if (error != SSL.SSL_ERROR_ZERO_RETURN) {
                                if (error == SSL.SSL_ERROR_WANT_READ) {
                                    ByteBuf byteBuf32 = byteBuf;
                                    SSLEngineResult sSLEngineResultNewResult3 = newResult(SSLEngineResult.HandshakeStatus.NEED_UNWRAP, i9, iBioFlushByteBuffer4);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBuf32 == null) {
                                        byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                                    } else {
                                        if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                            throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                        }
                                        ByteBuf byteBuf33 = byteBuf;
                                        ByteBuf byteBuf34 = byteBuf;
                                        byteBuffer.put(byteBuf34.internalNioBuffer(byteBuf34.readerIndex(), iBioFlushByteBuffer4));
                                        byteBuf33.release();
                                    }
                                    return sSLEngineResultNewResult3;
                                }
                                if (error != SSL.SSL_ERROR_WANT_WRITE) {
                                    throw shutdownWithError("SSL_write", error);
                                }
                                ByteBuf byteBuf35 = byteBuf;
                                SSLEngineResult sSLEngineResultNewResult4 = newResult(SSLEngineResult.Status.BUFFER_OVERFLOW, handshakeStatusHandshake, i9, iBioFlushByteBuffer4);
                                SSL.bioClearByteBuffer(this.networkBIO);
                                if (byteBuf35 == null) {
                                    byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                                } else {
                                    if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                        throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                    }
                                    ByteBuf byteBuf36 = byteBuf;
                                    ByteBuf byteBuf37 = byteBuf;
                                    byteBuffer.put(byteBuf37.internalNioBuffer(byteBuf37.readerIndex(), iBioFlushByteBuffer4));
                                    byteBuf36.release();
                                }
                                return sSLEngineResultNewResult4;
                            }
                            if (this.receivedShutdown) {
                                ByteBuf byteBuf38 = byteBuf;
                                SSLEngineResult sSLEngineResultNewResult5 = newResult(SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, i9, iBioFlushByteBuffer4);
                                SSL.bioClearByteBuffer(this.networkBIO);
                                if (byteBuf38 == null) {
                                    byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                                } else {
                                    if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                        throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                    }
                                    ByteBuf byteBuf39 = byteBuf;
                                    ByteBuf byteBuf40 = byteBuf;
                                    byteBuffer.put(byteBuf40.internalNioBuffer(byteBuf40.readerIndex(), iBioFlushByteBuffer4));
                                    byteBuf39.release();
                                }
                                return sSLEngineResultNewResult5;
                            }
                            SSLEngineResult.HandshakeStatus handshakeStatus3 = handshakeStatusHandshake;
                            closeAll();
                            int iBioLengthByteBuffer4 = (iBioLengthByteBuffer - SSL.bioLengthByteBuffer(this.networkBIO)) + iBioFlushByteBuffer4;
                            SSLEngineResult.HandshakeStatus handshakeStatus4 = SSLEngineResult.HandshakeStatus.FINISHED;
                            SSLEngineResult.HandshakeStatus handshakeStatus5 = handshakeStatus4;
                            if (handshakeStatus3 != handshakeStatus4) {
                                handshakeStatus5 = iBioLengthByteBuffer4 == byteBuffer.remaining() ? SSLEngineResult.HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                            }
                            ByteBuf byteBuf41 = byteBuf;
                            SSLEngineResult sSLEngineResultNewResult6 = newResult(mayFinishHandshake(handshakeStatus5), i9, iBioLengthByteBuffer4);
                            SSL.bioClearByteBuffer(this.networkBIO);
                            if (byteBuf41 == null) {
                                byteBuffer.position(byteBuffer.position() + iBioLengthByteBuffer4);
                            } else {
                                if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                    throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                }
                                ByteBuf byteBuf42 = byteBuf;
                                ByteBuf byteBuf43 = byteBuf;
                                byteBuffer.put(byteBuf43.internalNioBuffer(byteBuf43.readerIndex(), iBioLengthByteBuffer4));
                                byteBuf42.release();
                            }
                            return sSLEngineResultNewResult6;
                        }
                        int i11 = iBioLengthByteBuffer;
                        int i12 = i9 + i10;
                        int iBioLengthByteBuffer5 = SSL.bioLengthByteBuffer(this.networkBIO);
                        iBioFlushByteBuffer4 = (i11 - iBioLengthByteBuffer5) + iBioFlushByteBuffer4;
                        if (this.jdkCompatibilityMode || iBioFlushByteBuffer4 == byteBuffer.remaining()) {
                            ByteBuf byteBuf44 = byteBuf;
                            SSLEngineResult sSLEngineResultNewResultMayFinishHandshake5 = newResultMayFinishHandshake(handshakeStatusHandshake, i12, iBioFlushByteBuffer4);
                            SSL.bioClearByteBuffer(this.networkBIO);
                            if (byteBuf44 == null) {
                                byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                            } else {
                                if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                                    throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                                }
                                ByteBuf byteBuf45 = byteBuf;
                                ByteBuf byteBuf46 = byteBuf;
                                byteBuffer.put(byteBuf46.internalNioBuffer(byteBuf46.readerIndex(), iBioFlushByteBuffer4));
                                byteBuf45.release();
                            }
                            return sSLEngineResultNewResultMayFinishHandshake5;
                        }
                        iBioLengthByteBuffer = iBioLengthByteBuffer5;
                        i9 = i12;
                    }
                    i++;
                }
                ByteBuf byteBuf47 = byteBuf;
                SSLEngineResult sSLEngineResultNewResultMayFinishHandshake6 = newResultMayFinishHandshake(handshakeStatusHandshake, i9, iBioFlushByteBuffer4);
                SSL.bioClearByteBuffer(this.networkBIO);
                if (byteBuf47 == null) {
                    byteBuffer.position(byteBuffer.position() + iBioFlushByteBuffer4);
                } else {
                    if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                        throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + byteBuf);
                    }
                    ByteBuf byteBuf48 = byteBuf;
                    ByteBuf byteBuf49 = byteBuf;
                    byteBuffer.put(byteBuf49.internalNioBuffer(byteBuf49.readerIndex(), iBioFlushByteBuffer4));
                    byteBuf48.release();
                }
                return sSLEngineResultNewResultMayFinishHandshake6;
            } catch (Throwable th) {
                SSL.bioClearByteBuffer(this.networkBIO);
                if (0 == 0) {
                    byteBuffer.position(byteBuffer.position() + 0);
                } else {
                    if (!$assertionsDisabled && byteBuf.readableBytes() > byteBuffer.remaining()) {
                        throw new AssertionError("The destination buffer " + byteBuffer + " didn't have enough remaining space to hold the encrypted content in " + ((Object) null));
                    }
                    byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), 0));
                    byteBuf.release();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x037d, code lost:
    
        if (r21 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0380, code lost:
    
        r21.release();
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer[] r11, int r12, int r13, java.nio.ByteBuffer[] r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap(java.nio.ByteBuffer[], int, int, java.nio.ByteBuffer[], int, int):javax.net.ssl.SSLEngineResult");
    }

    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, ByteBuffer[] byteBufferArr2) {
        return unwrap(byteBufferArr, 0, byteBufferArr.length, byteBufferArr2, 0, byteBufferArr2.length);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, javax.net.ssl.SSLEngineResult] */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr, int i, int i2) {
        ?? Unwrap;
        try {
            Unwrap = unwrap(singleSrcBuffer(byteBuffer), 0, 1, byteBufferArr, i, i2);
            resetSingleSrcBuffer();
            return Unwrap;
        } catch (Throwable th) {
            th.resetSingleSrcBuffer();
            throw Unwrap;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, javax.net.ssl.SSLEngineResult] */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult wrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        ?? Wrap;
        try {
            Wrap = wrap(singleSrcBuffer(byteBuffer), byteBuffer2);
            resetSingleSrcBuffer();
            return Wrap;
        } catch (Throwable th) {
            th.resetSingleSrcBuffer();
            throw Wrap;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, javax.net.ssl.SSLEngineResult] */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        ?? Unwrap;
        try {
            Unwrap = unwrap(singleSrcBuffer(byteBuffer), singleDstBuffer(byteBuffer2));
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
            return Unwrap;
        } catch (Throwable th) {
            th.resetSingleSrcBuffer();
            th.resetSingleDstBuffer();
            throw Unwrap;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, javax.net.ssl.SSLEngineResult] */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        ?? Unwrap;
        try {
            Unwrap = unwrap(singleSrcBuffer(byteBuffer), byteBufferArr);
            resetSingleSrcBuffer();
            return Unwrap;
        } catch (Throwable th) {
            th.resetSingleSrcBuffer();
            throw Unwrap;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final Runnable getDelegatedTask() {
        return null;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeInbound() throws SSLException {
        if (this.isInboundDone) {
            return;
        }
        this.isInboundDone = true;
        if (isOutboundDone()) {
            shutdown();
        }
        if (this.handshakeState != HandshakeState.NOT_STARTED && !this.receivedShutdown) {
            throw new SSLException("Inbound closed before receiving peer's close_notify: possible truncation attack?");
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isInboundDone() {
        return this.isInboundDone;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeOutbound() {
        if (this.outboundClosed) {
            return;
        }
        this.outboundClosed = true;
        if (this.handshakeState == HandshakeState.NOT_STARTED || isDestroyed()) {
            shutdown();
        } else if ((SSL.getShutdown(this.ssl) & SSL.SSL_SENT_SHUTDOWN) != SSL.SSL_SENT_SHUTDOWN) {
            doSSLShutdown();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isOutboundDone() {
        if (this.outboundClosed) {
            long j = this.networkBIO;
            if (j == 0 || SSL.bioLengthNonApplication(j) == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedCipherSuites() {
        return (String[]) OpenSsl.AVAILABLE_CIPHER_SUITES.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine, java.lang.Throwable] */
    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledCipherSuites() {
        ?? r0;
        boolean zAdd;
        synchronized (this) {
            if (isDestroyed()) {
                return EmptyArrays.EMPTY_STRINGS;
            }
            String[] ciphers = SSL.getCiphers(this.ssl);
            if (ciphers == null) {
                return EmptyArrays.EMPTY_STRINGS;
            }
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                r0 = 0;
                int i = 0;
                while (i < ciphers.length) {
                    String javaCipherSuite = toJavaCipherSuite(ciphers[i]);
                    String str = javaCipherSuite;
                    if (javaCipherSuite == null) {
                        str = ciphers[i];
                    }
                    if (OpenSsl.isTlsv13Supported() || !(zAdd = SslUtils.isTLSv13Cipher(str))) {
                        zAdd = arrayList.add(str);
                    }
                    i++;
                    r0 = zAdd;
                }
                r0 = arrayList;
            }
            return (String[]) r0.toArray(new String[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.netty.handler.ssl.ReferenceCountedOpenSslEngine] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledCipherSuites(String[] strArr) {
        ObjectUtil.checkNotNull(strArr, "cipherSuites");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        CipherSuiteConverter.convertToCipherStrings(Arrays.asList(strArr), sb, sb2, OpenSsl.isBoringSSL());
        String string = sb.toString();
        String string2 = sb2.toString();
        if (!OpenSsl.isTlsv13Supported() && !string2.isEmpty()) {
            throw new IllegalArgumentException("TLSv1.3 is not supported by this java version.");
        }
        ?? IsDestroyed = this;
        synchronized (IsDestroyed) {
            IsDestroyed = IsDestroyed.isDestroyed();
            if (IsDestroyed != 0) {
                throw new IllegalStateException("failed to enable cipher suites: " + string);
            }
            try {
                SSL.setCipherSuites(this.ssl, string, false);
                if (OpenSsl.isTlsv13Supported()) {
                    SSL.setCipherSuites(this.ssl, string2, true);
                }
            } catch (Exception e) {
                throw new IllegalStateException("failed to enable cipher suites: " + string, e);
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedProtocols() {
        return (String[]) OpenSsl.SUPPORTED_PROTOCOLS_SET.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledProtocols() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(SslUtils.PROTOCOL_SSL_V2_HELLO);
        synchronized (this) {
            if (isDestroyed()) {
                return (String[]) arrayList.toArray(new String[0]);
            }
            int options = SSL.getOptions(this.ssl);
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1, SslUtils.PROTOCOL_TLS_V1)) {
                arrayList.add(SslUtils.PROTOCOL_TLS_V1);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_1, SslUtils.PROTOCOL_TLS_V1_1)) {
                arrayList.add(SslUtils.PROTOCOL_TLS_V1_1);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_2, SslUtils.PROTOCOL_TLS_V1_2)) {
                arrayList.add(SslUtils.PROTOCOL_TLS_V1_2);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_3, SslUtils.PROTOCOL_TLS_V1_3)) {
                arrayList.add(SslUtils.PROTOCOL_TLS_V1_3);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv2, SslUtils.PROTOCOL_SSL_V2)) {
                arrayList.add(SslUtils.PROTOCOL_SSL_V2);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv3, SslUtils.PROTOCOL_SSL_V3)) {
                arrayList.add(SslUtils.PROTOCOL_SSL_V3);
            }
            return (String[]) arrayList.toArray(new String[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledProtocols(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException();
        }
        int length = OPENSSL_OP_NO_PROTOCOLS.length;
        int i = 0;
        for (String str : strArr) {
            if (!OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str)) {
                throw new IllegalArgumentException("Protocol " + str + " is not supported.");
            }
            if (str.equals(SslUtils.PROTOCOL_SSL_V2)) {
                if (length > 0) {
                    length = 0;
                }
                if (i < 0) {
                    i = 0;
                }
            } else if (str.equals(SslUtils.PROTOCOL_SSL_V3)) {
                if (length > 1) {
                    length = 1;
                }
                if (i < 1) {
                    i = 1;
                }
            } else if (str.equals(SslUtils.PROTOCOL_TLS_V1)) {
                if (length > 2) {
                    length = 2;
                }
                if (i < 2) {
                    i = 2;
                }
            } else if (str.equals(SslUtils.PROTOCOL_TLS_V1_1)) {
                if (length > 3) {
                    length = 3;
                }
                if (i < 3) {
                    i = 3;
                }
            } else if (str.equals(SslUtils.PROTOCOL_TLS_V1_2)) {
                if (length > 4) {
                    length = 4;
                }
                if (i < 4) {
                    i = 4;
                }
            } else if (str.equals(SslUtils.PROTOCOL_TLS_V1_3)) {
                if (length > 5) {
                    length = 5;
                }
                if (i < 5) {
                    i = 5;
                }
            }
        }
        synchronized (this) {
            if (isDestroyed()) {
                throw new IllegalStateException("failed to enable protocols: " + Arrays.asList(strArr));
            }
            SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_SSLv2 | SSL.SSL_OP_NO_SSLv3 | SSL.SSL_OP_NO_TLSv1 | SSL.SSL_OP_NO_TLSv1_1 | SSL.SSL_OP_NO_TLSv1_2 | SSL.SSL_OP_NO_TLSv1_3);
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                i2 |= OPENSSL_OP_NO_PROTOCOLS[i3];
            }
            if (!$assertionsDisabled && i == Integer.MAX_VALUE) {
                throw new AssertionError();
            }
            int i4 = i + 1;
            while (true) {
                int i5 = i4;
                int[] iArr = OPENSSL_OP_NO_PROTOCOLS;
                if (i5 < iArr.length) {
                    i2 |= iArr[i4];
                    i4++;
                } else {
                    SSL.setOptions(this.ssl, i2);
                }
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final SSLSession getSession() {
        return this.session;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void beginHandshake() throws SSLException {
        switch (AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()]) {
            case 1:
                this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
                handshake();
                calculateMaxWrapOverhead();
                return;
            case 2:
                throw RENEGOTIATION_UNSUPPORTED;
            case 3:
                checkEngineClosed(BEGIN_HANDSHAKE_ENGINE_CLOSED);
                this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
                calculateMaxWrapOverhead();
                return;
            case 4:
                return;
            default:
                throw new Error();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult.HandshakeStatus getHandshakeStatus() {
        return needPendingStatus() ? pendingStatus(SSL.bioLengthNonApplication(this.networkBIO)) : SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setUseClientMode(boolean z) {
        if (z != this.clientMode) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getUseClientMode() {
        return this.clientMode;
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setNeedClientAuth(boolean z) {
        setClientAuth(z ? ClientAuth.REQUIRE : ClientAuth.NONE);
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getNeedClientAuth() {
        return this.clientAuth == ClientAuth.REQUIRE;
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setWantClientAuth(boolean z) {
        setClientAuth(z ? ClientAuth.OPTIONAL : ClientAuth.NONE);
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getWantClientAuth() {
        return this.clientAuth == ClientAuth.OPTIONAL;
    }

    public final synchronized void setVerify(int i, int i2) {
        SSL.setVerify(this.ssl, i, i2);
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnableSessionCreation(boolean z) {
        if (z) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getEnableSessionCreation() {
        return false;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLParameters getSSLParameters() {
        SSLParameters sSLParameters = super.getSSLParameters();
        int iJavaVersion = PlatformDependent.javaVersion();
        if (iJavaVersion >= 7) {
            sSLParameters.setEndpointIdentificationAlgorithm(this.endPointIdentificationAlgorithm);
            Java7SslParametersUtils.setAlgorithmConstraints(sSLParameters, this.algorithmConstraints);
            if (iJavaVersion >= 8) {
                List<String> list = this.sniHostNames;
                if (list != null) {
                    Java8SslUtils.setSniHostNames(sSLParameters, list);
                }
                if (!isDestroyed()) {
                    Java8SslUtils.setUseCipherSuitesOrder(sSLParameters, (SSL.getOptions(this.ssl) & SSL.SSL_OP_CIPHER_SERVER_PREFERENCE) != 0);
                }
                Java8SslUtils.setSNIMatchers(sSLParameters, this.matchers);
            }
        }
        return sSLParameters;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void setSSLParameters(SSLParameters sSLParameters) {
        int iJavaVersion = PlatformDependent.javaVersion();
        if (iJavaVersion >= 7) {
            if (sSLParameters.getAlgorithmConstraints() != null) {
                throw new IllegalArgumentException("AlgorithmConstraints are not supported.");
            }
            if (iJavaVersion >= 8) {
                if (!isDestroyed()) {
                    if (this.clientMode) {
                        List<String> sniHostNames = Java8SslUtils.getSniHostNames(sSLParameters);
                        Iterator<String> it = sniHostNames.iterator();
                        while (it.hasNext()) {
                            SSL.setTlsExtHostName(this.ssl, it.next());
                        }
                        this.sniHostNames = sniHostNames;
                    }
                    if (Java8SslUtils.getUseCipherSuitesOrder(sSLParameters)) {
                        SSL.setOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                    } else {
                        SSL.clearOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                    }
                }
                this.matchers = sSLParameters.getSNIMatchers();
            }
            String endpointIdentificationAlgorithm = sSLParameters.getEndpointIdentificationAlgorithm();
            boolean zIsEndPointVerificationEnabled = isEndPointVerificationEnabled(endpointIdentificationAlgorithm);
            if (!isEndPointVerificationEnabled(this.endPointIdentificationAlgorithm) || zIsEndPointVerificationEnabled) {
                String peerHost = zIsEndPointVerificationEnabled ? getPeerHost() : null;
                if (peerHost != null && !peerHost.isEmpty()) {
                    SSL.setHostNameValidation(this.ssl, 0, peerHost);
                }
            } else {
                SSL.setHostNameValidation(this.ssl, 0, (String) null);
            }
            if (this.clientMode && zIsEndPointVerificationEnabled) {
                SSL.setVerify(this.ssl, 2, -1);
            }
            this.endPointIdentificationAlgorithm = endpointIdentificationAlgorithm;
            this.algorithmConstraints = sSLParameters.getAlgorithmConstraints();
        }
        super.setSSLParameters(sSLParameters);
    }

    public final boolean checkSniHostnameMatch(byte[] bArr) {
        return Java8SslUtils.checkSniHostnameMatch(this.matchers, bArr);
    }

    @Override // io.netty.handler.ssl.ApplicationProtocolAccessor
    public String getNegotiatedApplicationProtocol() {
        return this.applicationProtocol;
    }
}
