package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/pool/ChannelPoolMap.class */
public interface ChannelPoolMap<K, P extends ChannelPool> {
    P get(K k);

    boolean contains(K k);
}
