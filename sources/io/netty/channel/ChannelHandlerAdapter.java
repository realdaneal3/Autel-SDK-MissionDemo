package io.netty.channel;

import com.autel.base.proguard.p0;
import io.netty.channel.ChannelHandler;
import io.netty.util.internal.InternalThreadLocalMap;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelHandlerAdapter.class */
public abstract class ChannelHandlerAdapter implements ChannelHandler {
    public boolean added;

    public void ensureNotSharable() {
        if (isSharable()) {
            throw new IllegalStateException(p0.a("ChannelHandler ").append(getClass().getName()).append(" is not allowed to be shared").toString());
        }
    }

    public boolean isSharable() {
        Class<?> cls = getClass();
        Map<Class<?>, Boolean> mapHandlerSharableCache = InternalThreadLocalMap.get().handlerSharableCache();
        Boolean bool = mapHandlerSharableCache.get(cls);
        Boolean bool2 = bool;
        if (bool == null) {
            Boolean boolValueOf = Boolean.valueOf(cls.isAnnotationPresent(ChannelHandler.Sharable.class));
            bool2 = boolValueOf;
            mapHandlerSharableCache.put(cls, boolValueOf);
        }
        return bool2.booleanValue();
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) {
    }

    @Override // io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        channelHandlerContext.fireExceptionCaught(th);
    }
}
