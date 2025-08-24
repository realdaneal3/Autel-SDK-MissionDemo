package io.netty.channel.group;

import io.netty.channel.Channel;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/group/ChannelMatcher.class */
public interface ChannelMatcher {
    boolean matches(Channel channel);
}
