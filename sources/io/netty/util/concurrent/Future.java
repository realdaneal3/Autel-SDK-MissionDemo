package io.netty.util.concurrent;

import java.util.concurrent.TimeUnit;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/Future.class */
public interface Future<V> extends java.util.concurrent.Future<V> {
    boolean isSuccess();

    boolean isCancellable();

    Throwable cause();

    Future<V> addListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    Future<V> addListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    Future<V> removeListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    Future<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    Future<V> sync();

    Future<V> syncUninterruptibly();

    Future<V> await();

    Future<V> awaitUninterruptibly();

    boolean await(long j, TimeUnit timeUnit);

    boolean await(long j);

    boolean awaitUninterruptibly(long j, TimeUnit timeUnit);

    boolean awaitUninterruptibly(long j);

    V getNow();

    boolean cancel(boolean z);
}
