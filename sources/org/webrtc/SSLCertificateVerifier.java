package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/SSLCertificateVerifier.class */
public interface SSLCertificateVerifier {
    @CalledByNative
    boolean verify(byte[] bArr);
}
