package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

@Deprecated
/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/PromiseAggregator.class */
public class PromiseAggregator<V, F extends Future<V>> implements GenericFutureListener<F> {
    private final Promise<?> aggregatePromise;
    private final boolean failPending;
    private Set<Promise<V>> pendingPromises;

    public PromiseAggregator(Promise<Void> promise, boolean z) {
        if (promise == null) {
            throw new NullPointerException("aggregatePromise");
        }
        this.aggregatePromise = promise;
        this.failPending = z;
    }

    public PromiseAggregator(Promise<Void> promise) {
        this(promise, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [io.netty.util.concurrent.PromiseAggregator<V, F extends io.netty.util.concurrent.Future<V>>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.util.concurrent.PromiseAggregator] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    @SafeVarargs
    public final PromiseAggregator<V, F> add(Promise<V>... promiseArr) {
        if (promiseArr == null) {
            throw new NullPointerException("promises");
        }
        if (promiseArr.length == 0) {
            return this;
        }
        PromiseAggregator<V, F> promiseAggregator = this;
        synchronized (promiseAggregator) {
            if (promiseAggregator.pendingPromises == null) {
                this.pendingPromises = new LinkedHashSet(promiseArr.length > 1 ? promiseArr.length : 2);
            }
            for (Promise<V> promise : promiseArr) {
                if (promise != null) {
                    this.pendingPromises.add(promise);
                    promise.addListener((GenericFutureListener) this);
                }
            }
            promiseAggregator = this;
            return promiseAggregator;
        }
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public synchronized void operationComplete(F f) {
        Set<Promise<V>> set = this.pendingPromises;
        if (set != null) {
            set.remove(f);
            if (!f.isSuccess()) {
                Throwable thCause = f.cause();
                this.aggregatePromise.setFailure(thCause);
                if (this.failPending) {
                    Iterator<Promise<V>> it = this.pendingPromises.iterator();
                    while (it.hasNext()) {
                        it.next().setFailure(thCause);
                    }
                    return;
                }
                return;
            }
            if (!this.pendingPromises.isEmpty()) {
                return;
            }
        }
        this.aggregatePromise.setSuccess(null);
    }
}
