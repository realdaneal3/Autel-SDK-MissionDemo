package io.netty.channel.pool;

import io.netty.channel.Channel;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/pool/ChannelPoolHandler.class */
public interface ChannelPoolHandler {
    void channelReleased(Channel channel);

    void channelAcquired(Channel channel);

    void channelCreated(Channel channel);
}
