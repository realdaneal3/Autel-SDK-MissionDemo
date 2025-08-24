package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.ExecutionException;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/PromiseNotifier.class */
public class PromiseNotifier<V, F extends Future<V>> implements GenericFutureListener<F> {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) PromiseNotifier.class);
    private final Promise<? super V>[] promises;
    private final boolean logNotifyFailure;

    @SafeVarargs
    public PromiseNotifier(Promise<? super V>... promiseArr) {
        this(true, promiseArr);
    }

    @SafeVarargs
    public PromiseNotifier(boolean z, Promise<? super V>... promiseArr) {
        ObjectUtil.checkNotNull(promiseArr, "promises");
        for (Promise<? super V> promise : promiseArr) {
            if (promise == null) {
                throw new IllegalArgumentException("promises contains null Promise");
            }
        }
        this.promises = (Promise[]) promiseArr.clone();
        this.logNotifyFailure = z;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(F f) throws ExecutionException, InterruptedException {
        InternalLogger internalLogger = this.logNotifyFailure ? logger : null;
        if (f.isSuccess()) {
            Object obj = f.get();
            for (Promise<? super V> promise : this.promises) {
                PromiseNotificationUtil.trySuccess(promise, obj, internalLogger);
            }
            return;
        }
        if (f.isCancelled()) {
            for (Promise<? super V> promise2 : this.promises) {
                PromiseNotificationUtil.tryCancel(promise2, internalLogger);
            }
            return;
        }
        Throwable thCause = f.cause();
        for (Promise<? super V> promise3 : this.promises) {
            PromiseNotificationUtil.tryFailure(promise3, thCause, internalLogger);
        }
    }
}
