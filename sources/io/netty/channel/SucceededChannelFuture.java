package io.netty.channel;

import io.netty.util.concurrent.EventExecutor;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/SucceededChannelFuture.class */
final class SucceededChannelFuture extends CompleteChannelFuture {
    public SucceededChannelFuture(Channel channel, EventExecutor eventExecutor) {
        super(channel, eventExecutor);
    }

    @Override // io.netty.util.concurrent.Future
    public Throwable cause() {
        return null;
    }

    @Override // io.netty.util.concurrent.Future
    public boolean isSuccess() {
        return true;
    }
}
