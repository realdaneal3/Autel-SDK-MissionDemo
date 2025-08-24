package io.netty.handler.ssl;

import java.util.List;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/CipherSuiteFilter.class */
public interface CipherSuiteFilter {
    String[] filterCipherSuites(Iterable<String> iterable, List<String> list, Set<String> set);
}
