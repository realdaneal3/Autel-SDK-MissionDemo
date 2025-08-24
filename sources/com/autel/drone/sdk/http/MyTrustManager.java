package com.autel.drone.sdk.http;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/MyTrustManager.class */
public class MyTrustManager implements X509TrustManager {
    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
