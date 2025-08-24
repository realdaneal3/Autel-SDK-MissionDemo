package io.netty.channel;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelHandler.class */
public interface ChannelHandler {

    @Target({ElementType.TYPE})
    @Inherited
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelHandler$Sharable.class */
    public @interface Sharable {
    }

    void handlerAdded(ChannelHandlerContext channelHandlerContext);

    void handlerRemoved(ChannelHandlerContext channelHandlerContext);

    @Deprecated
    void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th);
}
