package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayInputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSsl.class */
public final class OpenSsl {
    private static final InternalLogger logger;
    private static final Throwable UNAVAILABILITY_CAUSE;
    public static final List<String> DEFAULT_CIPHERS;
    public static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_HOSTNAME_VALIDATION;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final boolean TLSV13_SUPPORTED;
    private static final boolean IS_BORINGSSL;
    public static final Set<String> SUPPORTED_PROTOCOLS_SET;
    public static final /* synthetic */ boolean $assertionsDisabled = !OpenSsl.class.desiredAssertionStatus();

    public static X509Certificate selfSignedCertificate() {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(new byte[]{48, -126, 1, -92, 48, -126, 1, 13, -96, 3, 2, 1, 2, 2, 9, 0, -9, 61, 44, 121, -118, -4, -45, -120, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 5, 5, 0, 48, 19, 49, 17, 48, 15, 6, 3, 85, 4, 3, 19, 8, 110, 101, 116, 116, 121, 46, 105, 111, 48, 32, 23, 13, 49, 55, 49, 48, 50, 48, 49, 56, 49, 54, 51, 54, 90, 24, 15, 57, 57, 57, 57, 49, 50, 51, 49, 50, 51, 53, 57, 53, 57, 90, 48, 19, 49, 17, 48, 15, 6, 3, 85, 4, 3, 19, 8, 110, 101, 116, 116, 121, 46, 105, 111, 48, -127, -97, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 1, 5, 0, 3, -127, -115, 0, 48, -127, -119, 2, -127, -127, 0, -116, 37, 122, -53, 28, 46, 13, -90, -14, -33, 111, -108, -41, 59, 90, 124, 113, -112, -66, -17, -102, 44, 13, 7, -33, -28, 24, -79, -126, -76, 40, 111, -126, -103, -102, 34, 11, 45, 16, -38, 63, 24, 80, 24, 76, 88, -93, 96, 11, 38, -19, -64, -11, 87, -49, -52, -65, 24, 36, -22, 53, 8, -42, 14, -121, 114, 6, 17, -82, 10, 92, -91, -127, 81, -12, -75, 105, -10, -106, 91, -38, 111, 50, 57, -97, -125, 109, 42, -87, -1, -19, 80, 78, 49, -97, -4, 23, -2, -103, 122, -107, -43, 4, -31, -21, 90, 39, -9, -106, 34, -101, -116, 31, -94, -84, 80, -6, -78, -33, 87, -90, 31, 103, 100, 56, -103, -5, 11, 2, 3, 1, 0, 1, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 5, 5, 0, 3, -127, -127, 0, 112, 45, -73, 5, 64, 49, 59, 101, 51, 73, -96, 62, 23, -84, 90, -41, -58, 83, -20, -72, 38, 123, -108, -45, 28, 96, -122, -18, 30, 42, 86, 87, -87, -28, 107, 110, 11, -59, 91, 100, 101, -18, 26, -103, -78, -80, -3, 38, 113, 83, -48, -108, 109, 41, -15, 6, 112, 105, 7, -46, -11, -3, -51, 40, -66, -73, -83, -46, -94, -121, -88, 51, -106, -77, 109, 53, -7, 123, 91, 75, -105, -22, 64, 121, -72, -59, -21, -44, 84, 12, 9, 120, 21, -26, 13, 49, -81, -58, -47, 117, -44, -18, -17, 124, 49, -48, 19, 16, -41, 71, -52, -107, 99, -19, -29, 105, -93, -71, -38, -97, Byte.MIN_VALUE, -2, 118, 119, 49, -126, 109, 119}));
    }

    private static boolean doesSupportOcsp() {
        long jMake;
        boolean z = false;
        if (version() >= 268443648) {
            long j = -1;
            try {
                jMake = SSLContext.make(16, 1);
                j = jMake;
                SSLContext.enableOcsp(jMake, false);
                z = true;
            } catch (Exception unused) {
                if (j != -1) {
                }
            } catch (Throwable th) {
                if (j != -1) {
                    SSLContext.free(j);
                }
                throw th;
            }
            if (jMake != -1) {
                SSLContext.free(j);
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable, long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean doesSupportProtocol(int r5, int r6) {
        /*
            r0 = r6
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r0 = r5
            r1 = 2
            long r0 = io.netty.internal.tcnative.SSLContext.make(r0, r1)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1e
            r1 = r0; r0 = r0;      // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1e
            r5 = r1
            r1 = 1
            r7 = r1
            r1 = -1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L1b
            r0 = r5
            int r0 = io.netty.internal.tcnative.SSLContext.free(r0)
        L1b:
            r0 = r7
            return r0
        L1d:
            throw r0
        L1e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSsl.doesSupportProtocol(int, int):boolean");
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str, IS_BORINGSSL);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static boolean supportsHostnameValidation() {
        return SUPPORTS_HOSTNAME_VALIDATION;
    }

    public static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static long memoryAddress(ByteBuf byteBuf) {
        if ($assertionsDisabled || byteBuf.isDirect()) {
            return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.nioBuffer());
        }
        throw new AssertionError();
    }

    private OpenSsl() {
    }

    private static void loadTcNative() {
        String strNormalizedOs = PlatformDependent.normalizedOs();
        String strNormalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(4);
        linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
        if ("linux".equalsIgnoreCase(strNormalizedOs)) {
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_fedora");
        }
        linkedHashSet.add("netty_tcnative_" + strNormalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(SSL.class.getClassLoader(), (String[]) linkedHashSet.toArray(new String[0]));
    }

    private static boolean initializeTcNative(String str) {
        return Library.initialize("provided", str);
    }

    public static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    public static boolean isTlsv13Supported() {
        return TLSV13_SUPPORTED;
    }

    public static boolean isBoringSSL() {
        return IS_BORINGSSL;
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v56 */
    static {
        Throwable th;
        boolean z;
        long jMake;
        long j;
        char c;
        char c2;
        StringBuilder sb;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) OpenSsl.class);
        logger = internalLoggerFactory;
        if (SystemPropertyUtil.getBoolean("io.netty.handler.ssl.noOpenSsl", false)) {
            th = unsupportedOperationException;
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("OpenSSL was explicit disabled with -Dio.netty.handler.ssl.noOpenSsl=true");
            internalLoggerFactory.debug("netty-tcnative explicit disabled; OpenSslEngine will be unavailable.", th);
        } else {
            try {
                Class.forName("io.netty.internal.tcnative.SSL", false, OpenSsl.class.getClassLoader());
                th = null;
            } catch (ClassNotFoundException e) {
                logger.debug("netty-tcnative not in the classpath; OpenSslEngine will be unavailable.");
                th = e;
            }
            if (th == null) {
                try {
                    loadTcNative();
                } catch (Throwable th2) {
                    th = th2;
                    logger.debug("Failed to load netty-tcnative; OpenSslEngine will be unavailable, unless the application has already loaded the symbols by some other means. See http://netty.io/wiki/forked-tomcat-native.html for more information.", th);
                }
                try {
                    String str = SystemPropertyUtil.get("io.netty.handler.ssl.openssl.engine", null);
                    if (str == null) {
                        logger.debug("Initialize netty-tcnative using engine: 'default'");
                    } else {
                        logger.debug("Initialize netty-tcnative using engine: '{}'", str);
                    }
                    initializeTcNative(str);
                    th = null;
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                    logger.debug("Failed to initialize netty-tcnative; OpenSslEngine will be unavailable. See http://netty.io/wiki/forked-tomcat-native.html for more information.", th3);
                }
            }
        }
        Throwable th4 = th;
        UNAVAILABILITY_CAUSE = th4;
        if (th4 != null) {
            DEFAULT_CIPHERS = Collections.emptyList();
            AVAILABLE_OPENSSL_CIPHER_SUITES = Collections.emptySet();
            AVAILABLE_JAVA_CIPHER_SUITES = Collections.emptySet();
            AVAILABLE_CIPHER_SUITES = Collections.emptySet();
            SUPPORTS_KEYMANAGER_FACTORY = false;
            SUPPORTS_HOSTNAME_VALIDATION = false;
            USE_KEYMANAGER_FACTORY = false;
            SUPPORTED_PROTOCOLS_SET = Collections.emptySet();
            SUPPORTS_OCSP = false;
            TLSV13_SUPPORTED = false;
            IS_BORINGSSL = false;
            return;
        }
        logger.debug("netty-tcnative using native library: {}", SSL.versionString());
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet(128);
        boolean z2 = false;
        boolean zBooleanValue = false;
        boolean z3 = false;
        boolean z4 = false;
        ?? VersionString = versionString();
        IS_BORINGSSL = "BoringSSL".equals(VersionString);
        try {
            jMake = SSLContext.make(63, 1);
            j = 0;
        } catch (Exception e2) {
            logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e2);
            z = z4;
        }
        try {
            try {
                sb = new StringBuilder();
                Iterator<String> it = SslUtils.TLSV13_CIPHERS.iterator();
                while (it.hasNext()) {
                    String openSsl = CipherSuiteConverter.toOpenSsl(it.next(), IS_BORINGSSL);
                    if (openSsl != null) {
                        sb.append(openSsl).append(':');
                    }
                }
                c2 = VersionString;
            } catch (Exception unused) {
                c2 = VersionString;
            }
            if (sb.length() == 0) {
                z4 = false;
                c = c2;
            } else {
                sb.setLength(sb.length() - 1);
                VersionString = 1;
                c = 1;
                SSLContext.setCipherSuite(jMake, sb.toString(), true);
                z4 = true;
            }
            SSLContext.setCipherSuite(c, "ALL", false);
            try {
                for (String str2 : SSL.getCiphers(SSL.newSSL(jMake, true))) {
                    if (str2 != null && !str2.isEmpty() && !linkedHashSet.contains(str2) && ((z4 ? 1 : 0) || !SslUtils.isTLSv13Cipher(str2))) {
                        linkedHashSet.add(str2);
                    }
                }
                if (IS_BORINGSSL) {
                    String[] strArr = new String[6];
                    strArr[0] = "TLS_AES_128_GCM_SHA256";
                    strArr[1] = "TLS_AES_256_GCM_SHA384";
                    strArr[2] = "TLS_CHACHA20_POLY1305_SHA256";
                    strArr[3] = "AEAD-AES128-GCM-SHA256";
                    strArr[4] = "AEAD-AES256-GCM-SHA384";
                    strArr[5] = "AEAD-CHACHA20-POLY1305-SHA256";
                    Collections.addAll(linkedHashSet, strArr);
                }
                try {
                    SSL.setHostNameValidation(0L, 0, "netty.io");
                    z3 = true;
                } catch (Throwable unused2) {
                    logger.debug("Hostname Verification not supported.");
                }
                try {
                    long bio = ReferenceCountedOpenSslContext.toBIO(ByteBufAllocator.DEFAULT, selfSignedCertificate());
                    j = bio;
                    SSL.setCertificateChainBio(0L, bio, false);
                    z2 = true;
                    try {
                        zBooleanValue = ((Boolean) AccessController.doPrivileged(new PrivilegedAction<Boolean>() { // from class: io.netty.handler.ssl.OpenSsl.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // java.security.PrivilegedAction
                            public Boolean run() {
                                return Boolean.valueOf(SystemPropertyUtil.getBoolean("io.netty.handler.ssl.openssl.useKeyManagerFactory", true));
                            }
                        })).booleanValue();
                    } catch (Throwable unused3) {
                        logger.debug("Failed to get useKeyManagerFactory system property.");
                    }
                } catch (Throwable unused4) {
                    logger.debug("KeyManagerFactory not supported.");
                }
                long j2 = j;
                SSL.freeSSL(0L);
                if (j2 != 0) {
                    SSL.freeBIO(j);
                }
                Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
                AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(setUnmodifiableSet.size() * 2);
                for (String str3 : setUnmodifiableSet) {
                    if (SslUtils.isTLSv13Cipher(str3)) {
                        linkedHashSet2.add(str3);
                    } else {
                        linkedHashSet2.add(CipherSuiteConverter.toJava(str3, JdkSslContext.PROTOCOL));
                        linkedHashSet2.add(CipherSuiteConverter.toJava(str3, "SSL"));
                    }
                }
                SslUtils.addIfSupported(linkedHashSet2, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                SslUtils.addIfSupported(linkedHashSet2, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet2);
                List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                DEFAULT_CIPHERS = listUnmodifiableList;
                Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(linkedHashSet2);
                AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet2;
                Set<String> set = AVAILABLE_OPENSSL_CIPHER_SUITES;
                LinkedHashSet linkedHashSet3 = new LinkedHashSet(setUnmodifiableSet2.size() + set.size());
                linkedHashSet3.addAll(set);
                linkedHashSet3.addAll(setUnmodifiableSet2);
                AVAILABLE_CIPHER_SUITES = linkedHashSet3;
                SUPPORTS_KEYMANAGER_FACTORY = z2;
                SUPPORTS_HOSTNAME_VALIDATION = z3;
                USE_KEYMANAGER_FACTORY = zBooleanValue;
                LinkedHashSet linkedHashSet4 = new LinkedHashSet(6);
                linkedHashSet4.add(SslUtils.PROTOCOL_SSL_V2_HELLO);
                if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_SSL_V2);
                }
                if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_SSL_V3);
                }
                if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_TLS_V1);
                }
                if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_TLS_V1_1);
                }
                if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_TLS_V1_2);
                }
                if (z && doesSupportProtocol(32, SSL.SSL_OP_NO_TLSv1_3)) {
                    linkedHashSet4.add(SslUtils.PROTOCOL_TLS_V1_3);
                    TLSV13_SUPPORTED = true;
                } else {
                    TLSV13_SUPPORTED = false;
                }
                Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(linkedHashSet4);
                SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet3;
                SUPPORTS_OCSP = doesSupportOcsp();
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet3);
                    internalLogger.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                }
            } catch (Throwable th5) {
                long j3 = j;
                SSL.freeSSL(0L);
                if (j3 != 0) {
                    SSL.freeBIO(j);
                }
                throw th5;
            }
        } finally {
            SSLContext.free(jMake);
        }
    }
}
