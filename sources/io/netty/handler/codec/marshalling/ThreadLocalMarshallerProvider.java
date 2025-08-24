package io.netty.handler.codec.marshalling;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.FastThreadLocal;
import org.jboss.marshalling.Marshaller;
import org.jboss.marshalling.MarshallerFactory;
import org.jboss.marshalling.MarshallingConfiguration;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/marshalling/ThreadLocalMarshallerProvider.class */
public class ThreadLocalMarshallerProvider implements MarshallerProvider {
    private final FastThreadLocal<Marshaller> marshallers = new FastThreadLocal<>();
    private final MarshallerFactory factory;
    private final MarshallingConfiguration config;

    public ThreadLocalMarshallerProvider(MarshallerFactory marshallerFactory, MarshallingConfiguration marshallingConfiguration) {
        this.factory = marshallerFactory;
        this.config = marshallingConfiguration;
    }

    @Override // io.netty.handler.codec.marshalling.MarshallerProvider
    public Marshaller getMarshaller(ChannelHandlerContext channelHandlerContext) {
        Marshaller marshaller = this.marshallers.get();
        Marshaller marshallerCreateMarshaller = marshaller;
        if (marshaller == null) {
            marshallerCreateMarshaller = this.factory.createMarshaller(this.config);
            this.marshallers.set(marshallerCreateMarshaller);
        }
        return marshallerCreateMarshaller;
    }
}
