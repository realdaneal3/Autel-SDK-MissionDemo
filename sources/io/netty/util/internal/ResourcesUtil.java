package io.netty.util.internal;

import de.tavendo.autobahn.WebSocket;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/ResourcesUtil.class */
public final class ResourcesUtil {
    public static File getFile(Class cls, String str) {
        try {
            return new File(URLDecoder.decode(cls.getResource(str).getFile(), WebSocket.UTF8_ENCODING));
        } catch (UnsupportedEncodingException unused) {
            return new File(cls.getResource(str).getFile());
        }
    }

    private ResourcesUtil() {
    }
}
