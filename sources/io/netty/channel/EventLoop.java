package io.netty.channel;

import io.netty.util.concurrent.OrderedEventExecutor;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/EventLoop.class */
public interface EventLoop extends OrderedEventExecutor, EventLoopGroup {
    EventLoopGroup parent();
}
