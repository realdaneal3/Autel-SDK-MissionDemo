package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/SslCompletionEvent.class */
public abstract class SslCompletionEvent {
    private final Throwable cause;

    public SslCompletionEvent() {
        this.cause = null;
    }

    public SslCompletionEvent(Throwable th) {
        this.cause = (Throwable) ObjectUtil.checkNotNull(th, "cause");
    }

    public final boolean isSuccess() {
        return this.cause == null;
    }

    public final Throwable cause() {
        return this.cause;
    }

    public String toString() {
        Throwable thCause = cause();
        return thCause == null ? getClass().getSimpleName() + "(SUCCESS)" : getClass().getSimpleName() + '(' + thCause + ')';
    }
}
