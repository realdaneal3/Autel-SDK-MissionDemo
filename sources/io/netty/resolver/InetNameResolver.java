package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* loaded from: expose-release.aar:classes.jar:io/netty/resolver/InetNameResolver.class */
public abstract class InetNameResolver extends SimpleNameResolver<InetAddress> {
    private volatile AddressResolver<InetSocketAddress> addressResolver;

    public InetNameResolver(EventExecutor eventExecutor) {
        super(eventExecutor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.netty.resolver.InetNameResolver] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public AddressResolver<InetSocketAddress> asAddressResolver() {
        InetSocketAddressResolver inetSocketAddressResolver;
        AddressResolver<InetSocketAddress> addressResolver = this.addressResolver;
        AddressResolver<InetSocketAddress> addressResolver2 = addressResolver;
        if (addressResolver == null) {
            ?? r0 = this;
            synchronized (r0) {
                AddressResolver<InetSocketAddress> addressResolver3 = r0.addressResolver;
                addressResolver2 = addressResolver3;
                if (addressResolver3 == null) {
                    addressResolver2 = inetSocketAddressResolver;
                    inetSocketAddressResolver = new InetSocketAddressResolver(executor(), this);
                    this.addressResolver = inetSocketAddressResolver;
                }
                r0 = this;
            }
        }
        return addressResolver2;
    }
}
