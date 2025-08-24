package io.netty.util;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/ResourceLeakTracker.class */
public interface ResourceLeakTracker<T> {
    void record();

    void record(Object obj);

    boolean close(T t);
}
