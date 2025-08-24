package io.netty.handler.timeout;

import io.netty.channel.ChannelException;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/timeout/TimeoutException.class */
public class TimeoutException extends ChannelException {
    private static final long serialVersionUID = 4673641882869672533L;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
