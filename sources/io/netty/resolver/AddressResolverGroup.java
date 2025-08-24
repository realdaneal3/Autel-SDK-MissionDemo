package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:io/netty/resolver/AddressResolverGroup.class */
public abstract class AddressResolverGroup<T extends SocketAddress> implements Closeable {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AddressResolverGroup.class);
    private final Map<EventExecutor, AddressResolver<T>> resolvers = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [io.netty.util.concurrent.EventExecutorGroup] */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.netty.resolver.AddressResolverGroup] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [io.netty.resolver.AddressResolver] */
    public AddressResolver<T> getResolver(final EventExecutor eventExecutor) {
        AddressResolver<T> addressResolver;
        if (eventExecutor == null) {
            throw new NullPointerException("executor");
        }
        if (eventExecutor.isShuttingDown()) {
            throw new IllegalStateException("executor not accepting a task");
        }
        AddressResolver<T> addressResolver2 = this;
        synchronized (addressResolver2.resolvers) {
            addressResolver2 = addressResolver2.resolvers.get(eventExecutor);
            final AddressResolver<T> addressResolverNewResolver = addressResolver2;
            if (addressResolver2 == 0) {
                try {
                    addressResolver2 = eventExecutor;
                    addressResolverNewResolver = newResolver(eventExecutor);
                    this.resolvers.put(eventExecutor, addressResolverNewResolver);
                    addressResolver2.terminationFuture().addListener(new FutureListener<Object>() { // from class: io.netty.resolver.AddressResolverGroup.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.netty.util.concurrent.GenericFutureListener
                        public void operationComplete(Future<Object> future) {
                            synchronized (AddressResolverGroup.this.resolvers) {
                                AddressResolverGroup.this.resolvers.remove(eventExecutor);
                            }
                            addressResolverNewResolver.close();
                        }
                    });
                } catch (Exception e) {
                    throw new IllegalStateException("failed to create a new resolver", e);
                }
            }
            addressResolver = addressResolverNewResolver;
        }
        return addressResolver;
    }

    public abstract AddressResolver<T> newResolver(EventExecutor eventExecutor);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AddressResolver[] addressResolverArr;
        synchronized (this.resolvers) {
            addressResolverArr = (AddressResolver[]) this.resolvers.values().toArray(new AddressResolver[0]);
            this.resolvers.clear();
        }
        for (AddressResolver addressResolver : addressResolverArr) {
            try {
                addressResolver.close();
            } catch (Throwable th) {
                logger.warn("Failed to close a resolver:", th);
            }
        }
    }
}
