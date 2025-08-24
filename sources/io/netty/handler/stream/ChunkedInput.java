package io.netty.handler.stream;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/stream/ChunkedInput.class */
public interface ChunkedInput<B> {
    boolean isEndOfInput();

    void close();

    @Deprecated
    B readChunk(ChannelHandlerContext channelHandlerContext);

    B readChunk(ByteBufAllocator byteBufAllocator);

    long length();

    long progress();
}
