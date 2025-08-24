package io.netty.handler.codec.marshalling;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.FastThreadLocal;
import org.jboss.marshalling.MarshallerFactory;
import org.jboss.marshalling.MarshallingConfiguration;
import org.jboss.marshalling.Unmarshaller;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/marshalling/ThreadLocalUnmarshallerProvider.class */
public class ThreadLocalUnmarshallerProvider implements UnmarshallerProvider {
    private final FastThreadLocal<Unmarshaller> unmarshallers = new FastThreadLocal<>();
    private final MarshallerFactory factory;
    private final MarshallingConfiguration config;

    public ThreadLocalUnmarshallerProvider(MarshallerFactory marshallerFactory, MarshallingConfiguration marshallingConfiguration) {
        this.factory = marshallerFactory;
        this.config = marshallingConfiguration;
    }

    @Override // io.netty.handler.codec.marshalling.UnmarshallerProvider
    public Unmarshaller getUnmarshaller(ChannelHandlerContext channelHandlerContext) {
        Unmarshaller unmarshaller = this.unmarshallers.get();
        Unmarshaller unmarshallerCreateUnmarshaller = unmarshaller;
        if (unmarshaller == null) {
            unmarshallerCreateUnmarshaller = this.factory.createUnmarshaller(this.config);
            this.unmarshallers.set(unmarshallerCreateUnmarshaller);
        }
        return unmarshallerCreateUnmarshaller;
    }
}
