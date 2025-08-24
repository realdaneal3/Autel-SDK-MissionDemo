package io.netty.util;

@Deprecated
/* loaded from: expose-release.aar:classes.jar:io/netty/util/ResourceLeak.class */
public interface ResourceLeak {
    void record();

    void record(Object obj);

    boolean close();
}
