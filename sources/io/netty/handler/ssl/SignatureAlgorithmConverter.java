package io.netty.handler.ssl;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/SignatureAlgorithmConverter.class */
final class SignatureAlgorithmConverter {
    private static final Pattern PATTERN = Pattern.compile("(?:(^[a-zA-Z].+)With(.+)Encryption$)|(?:(^[a-zA-Z].+)(?:_with_|-with-|_pkcs1_|_pss_rsae_)(.+$))|(?:(^[a-zA-Z].+)_(.+$))");

    private SignatureAlgorithmConverter() {
    }

    public static String toJavaName(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        if (strGroup != null) {
            StringBuilder sb = new StringBuilder();
            Locale locale = Locale.ROOT;
            return sb.append(strGroup.toUpperCase(locale)).append("with").append(matcher.group(2).toUpperCase(locale)).toString();
        }
        if (matcher.group(3) != null) {
            StringBuilder sb2 = new StringBuilder();
            String strGroup2 = matcher.group(4);
            Locale locale2 = Locale.ROOT;
            return sb2.append(strGroup2.toUpperCase(locale2)).append("with").append(matcher.group(3).toUpperCase(locale2)).toString();
        }
        if (matcher.group(5) == null) {
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        String strGroup3 = matcher.group(6);
        Locale locale3 = Locale.ROOT;
        return sb3.append(strGroup3.toUpperCase(locale3)).append("with").append(matcher.group(5).toUpperCase(locale3)).toString();
    }
}
