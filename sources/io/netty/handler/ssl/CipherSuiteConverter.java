package io.netty.handler.ssl;

import com.autel.base.proguard.e;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/CipherSuiteConverter.class */
final class CipherSuiteConverter {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CipherSuiteConverter.class);
    private static final Pattern JAVA_CIPHERSUITE_PATTERN = Pattern.compile("^(?:TLS|SSL)_((?:(?!_WITH_).)+)_WITH_(.*)_(.*)$");
    private static final Pattern OPENSSL_CIPHERSUITE_PATTERN = Pattern.compile("^(?:((?:(?:EXP-)?(?:(?:DHE|EDH|ECDH|ECDHE|SRP|RSA)-(?:DSS|RSA|ECDSA|PSK)|(?:ADH|AECDH|KRB5|PSK|SRP)))|EXP)-)?(.*)-(.*)$");
    private static final Pattern JAVA_AES_CBC_PATTERN = Pattern.compile("^(AES)_([0-9]+)_CBC$");
    private static final Pattern JAVA_AES_PATTERN = Pattern.compile("^(AES)_([0-9]+)_(.*)$");
    private static final Pattern OPENSSL_AES_CBC_PATTERN = Pattern.compile("^(AES)([0-9]+)$");
    private static final Pattern OPENSSL_AES_PATTERN = Pattern.compile("^(AES)([0-9]+)-(.*)$");
    private static final ConcurrentMap<String, String> j2o = PlatformDependent.newConcurrentHashMap();
    private static final ConcurrentMap<String, Map<String, String>> o2j = PlatformDependent.newConcurrentHashMap();
    private static final Map<String, String> j2oTls13;
    private static final Map<String, Map<String, String>> o2jTls13;

    public static void clearCache() {
        j2o.clear();
        o2j.clear();
    }

    public static boolean isJ2OCached(String str, String str2) {
        return str2.equals(j2o.get(str));
    }

    public static boolean isO2JCached(String str, String str2, String str3) {
        Map<String, String> map = o2j.get(str);
        if (map == null) {
            return false;
        }
        return str3.equals(map.get(str2));
    }

    public static String toOpenSsl(String str, boolean z) {
        String str2 = j2o.get(str);
        return str2 != null ? str2 : cacheFromJava(str, z);
    }

    private static String cacheFromJava(String str, boolean z) {
        String str2 = j2oTls13.get(str);
        if (str2 != null) {
            if (z) {
                str = str2;
            }
            return str;
        }
        String openSslUncached = toOpenSslUncached(str, z);
        if (openSslUncached == null) {
            return null;
        }
        j2o.putIfAbsent(str, openSslUncached);
        String strSubstring = str.substring(4);
        HashMap map = new HashMap(4);
        map.put("", strSubstring);
        map.put("SSL", "SSL_" + strSubstring);
        map.put(JdkSslContext.PROTOCOL, "TLS_" + strSubstring);
        o2j.put(openSslUncached, map);
        logger.debug("Cipher suite mapping: {} => {}", str, openSslUncached);
        return openSslUncached;
    }

    public static String toOpenSslUncached(String str, boolean z) {
        String str2 = j2oTls13.get(str);
        if (str2 != null) {
            if (z) {
                str = str2;
            }
            return str;
        }
        Matcher matcher = JAVA_CIPHERSUITE_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String openSslHandshakeAlgo = toOpenSslHandshakeAlgo(matcher.group(1));
        String openSslBulkCipher = toOpenSslBulkCipher(matcher.group(2));
        String openSslHmacAlgo = toOpenSslHmacAlgo(matcher.group(3));
        return openSslHandshakeAlgo.isEmpty() ? openSslBulkCipher + '-' + openSslHmacAlgo : openSslBulkCipher.contains("CHACHA20") ? openSslHandshakeAlgo + '-' + openSslBulkCipher : openSslHandshakeAlgo + '-' + openSslBulkCipher + '-' + openSslHmacAlgo;
    }

    private static String toOpenSslHandshakeAlgo(String str) {
        boolean zEndsWith = str.endsWith("_EXPORT");
        if (zEndsWith) {
            str = str.substring(0, str.length() - 7);
        }
        if (OpenSslKeyMaterialManager.KEY_TYPE_RSA.equals(str)) {
            str = "";
        } else if (str.endsWith("_anon")) {
            String str2 = str;
            str = 'A' + str2.substring(0, str2.length() - 5);
        }
        if (zEndsWith) {
            str = str.isEmpty() ? "EXP" : e.a("EXP-", str);
        }
        return str.replace('_', '-');
    }

    private static String toOpenSslBulkCipher(String str) {
        if (str.startsWith("AES_")) {
            Matcher matcher = JAVA_AES_CBC_PATTERN.matcher(str);
            if (matcher.matches()) {
                return matcher.replaceFirst("$1$2");
            }
            Matcher matcher2 = JAVA_AES_PATTERN.matcher(str);
            if (matcher2.matches()) {
                return matcher2.replaceFirst("$1$2-$3");
            }
        }
        return "3DES_EDE_CBC".equals(str) ? "DES-CBC3" : ("RC4_128".equals(str) || "RC4_40".equals(str)) ? "RC4" : ("DES40_CBC".equals(str) || "DES_CBC_40".equals(str)) ? "DES-CBC" : "RC2_CBC_40".equals(str) ? "RC2-CBC" : str.replace('_', '-');
    }

    private static String toOpenSslHmacAlgo(String str) {
        return str;
    }

    public static String toJava(String str, String str2) {
        Map<String, String> map = o2j.get(str);
        Map<String, String> map2 = map;
        if (map == null) {
            Map<String, String> mapCacheFromOpenSsl = cacheFromOpenSsl(str);
            map2 = mapCacheFromOpenSsl;
            if (mapCacheFromOpenSsl == null) {
                return null;
            }
        }
        String str3 = map2.get(str2);
        String str4 = str3;
        if (str3 == null) {
            String str5 = map2.get("");
            if (str5 == null) {
                return null;
            }
            str4 = str2 + '_' + str5;
        }
        return str4;
    }

    private static Map<String, String> cacheFromOpenSsl(String str) {
        Map<String, String> map = o2jTls13.get(str);
        if (map != null) {
            return map;
        }
        String javaUncached0 = toJavaUncached0(str, false);
        if (javaUncached0 == null) {
            return null;
        }
        String strA = e.a("SSL_", javaUncached0);
        String strA2 = e.a("TLS_", javaUncached0);
        HashMap map2 = new HashMap(4);
        map2.put("", javaUncached0);
        map2.put("SSL", strA);
        map2.put(JdkSslContext.PROTOCOL, strA2);
        o2j.putIfAbsent(str, map2);
        ConcurrentMap<String, String> concurrentMap = j2o;
        concurrentMap.putIfAbsent(strA2, str);
        concurrentMap.putIfAbsent(strA, str);
        InternalLogger internalLogger = logger;
        internalLogger.debug("Cipher suite mapping: {} => {}", strA2, str);
        internalLogger.debug("Cipher suite mapping: {} => {}", strA, str);
        return map2;
    }

    public static String toJavaUncached(String str) {
        return toJavaUncached0(str, true);
    }

    private static String toJavaUncached0(String str, boolean z) {
        boolean z2;
        Map<String, String> map;
        if (z && (map = o2jTls13.get(str)) != null) {
            return map.get(JdkSslContext.PROTOCOL);
        }
        Matcher matcher = OPENSSL_CIPHERSUITE_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        String strSubstring = strGroup;
        if (strGroup == null) {
            strSubstring = "";
            z2 = false;
        } else if (strSubstring.startsWith("EXP-")) {
            strSubstring = strSubstring.substring(4);
            z2 = true;
        } else if ("EXP".equals(strSubstring)) {
            strSubstring = "";
            z2 = true;
        } else {
            z2 = false;
        }
        String javaHandshakeAlgo = toJavaHandshakeAlgo(strSubstring, z2);
        String javaBulkCipher = toJavaBulkCipher(matcher.group(2), z2);
        String strA = javaHandshakeAlgo + "_WITH_" + javaBulkCipher + '_' + toJavaHmacAlgo(matcher.group(3));
        if (javaBulkCipher.contains("CHACHA20")) {
            strA = e.a(strA, "_SHA256");
        }
        return strA;
    }

    private static String toJavaHandshakeAlgo(String str, boolean z) {
        if (str.isEmpty()) {
            str = OpenSslKeyMaterialManager.KEY_TYPE_RSA;
        } else if ("ADH".equals(str)) {
            str = "DH_anon";
        } else if ("AECDH".equals(str)) {
            str = "ECDH_anon";
        }
        String strReplace = str.replace('-', '_');
        return z ? e.a(strReplace, "_EXPORT") : strReplace;
    }

    private static String toJavaBulkCipher(String str, boolean z) {
        if (str.startsWith("AES")) {
            Matcher matcher = OPENSSL_AES_CBC_PATTERN.matcher(str);
            if (matcher.matches()) {
                return matcher.replaceFirst("$1_$2_CBC");
            }
            Matcher matcher2 = OPENSSL_AES_PATTERN.matcher(str);
            if (matcher2.matches()) {
                return matcher2.replaceFirst("$1_$2_$3");
            }
        }
        return "DES-CBC3".equals(str) ? "3DES_EDE_CBC" : "RC4".equals(str) ? z ? "RC4_40" : "RC4_128" : "DES-CBC".equals(str) ? z ? "DES_CBC_40" : "DES_CBC" : "RC2-CBC".equals(str) ? z ? "RC2_CBC_40" : "RC2_CBC" : str.replace('-', '_');
    }

    private static String toJavaHmacAlgo(String str) {
        return str;
    }

    public static void convertToCipherStrings(Iterable<String> iterable, StringBuilder sb, StringBuilder sb2, boolean z) {
        String next;
        Iterator<String> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            String openSsl = toOpenSsl(next, z);
            String str = openSsl;
            if (openSsl == null) {
                str = next;
            }
            if (!OpenSsl.isCipherSuiteAvailable(str)) {
                throw new IllegalArgumentException("unsupported cipher suite: " + next + '(' + str + ')');
            }
            if (SslUtils.isTLSv13Cipher(str) || SslUtils.isTLSv13Cipher(next)) {
                sb2.append(str);
                sb2.append(':');
            } else {
                sb.append(str);
                sb.append(':');
            }
        }
        if (sb.length() == 0 && sb2.length() == 0) {
            throw new IllegalArgumentException("empty cipher suites");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
    }

    private CipherSuiteConverter() {
    }

    static {
        HashMap map = new HashMap();
        map.put("TLS_AES_128_GCM_SHA256", "AEAD-AES128-GCM-SHA256");
        map.put("TLS_AES_256_GCM_SHA384", "AEAD-AES256-GCM-SHA384");
        map.put("TLS_CHACHA20_POLY1305_SHA256", "AEAD-CHACHA20-POLY1305-SHA256");
        j2oTls13 = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("TLS_AES_128_GCM_SHA256", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_AES_128_GCM_SHA256"));
        map2.put("TLS_AES_256_GCM_SHA384", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_AES_256_GCM_SHA384"));
        map2.put("TLS_CHACHA20_POLY1305_SHA256", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_CHACHA20_POLY1305_SHA256"));
        map2.put("AEAD-AES128-GCM-SHA256", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_AES_128_GCM_SHA256"));
        map2.put("AEAD-AES256-GCM-SHA384", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_AES_256_GCM_SHA384"));
        map2.put("AEAD-CHACHA20-POLY1305-SHA256", Collections.singletonMap(JdkSslContext.PROTOCOL, "TLS_CHACHA20_POLY1305_SHA256"));
        o2jTls13 = Collections.unmodifiableMap(map2);
    }
}
