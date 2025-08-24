package io.netty.buffer;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolChunkMetric.class */
public interface PoolChunkMetric {
    int usage();

    int chunkSize();

    int freeBytes();
}
