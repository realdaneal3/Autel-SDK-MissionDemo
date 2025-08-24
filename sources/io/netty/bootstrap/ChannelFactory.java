package io.netty.bootstrap;

import io.netty.channel.Channel;

@Deprecated
/* loaded from: expose-release.aar:classes.jar:io/netty/bootstrap/ChannelFactory.class */
public interface ChannelFactory<T extends Channel> {
    T newChannel();
}
