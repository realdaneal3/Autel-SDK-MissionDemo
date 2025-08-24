package io.netty.util.internal;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/LongCounter.class */
public interface LongCounter {
    void add(long j);

    void increment();

    void decrement();

    long value();
}
