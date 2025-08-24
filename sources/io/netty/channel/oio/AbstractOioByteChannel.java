package io.netty.channel.oio;

import com.autel.base.proguard.p0;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.util.internal.StringUtil;
import java.io.IOException;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/oio/AbstractOioByteChannel.class */
public abstract class AbstractOioByteChannel extends AbstractOioChannel {
    private static final ChannelMetadata METADATA = new ChannelMetadata(false);
    private static final String EXPECTED_TYPES = p0.a(" (expected: ").append(StringUtil.simpleClassName((Class<?>) ByteBuf.class)).append(", ").append(StringUtil.simpleClassName((Class<?>) FileRegion.class)).append(')').toString();

    public AbstractOioByteChannel(Channel channel) {
        super(channel);
    }

    private void closeOnRead(ChannelPipeline channelPipeline) {
        if (isOpen()) {
            if (Boolean.TRUE.equals(config().getOption(ChannelOption.ALLOW_HALF_CLOSURE))) {
                shutdownInput();
                channelPipeline.fireUserEventTriggered((Object) ChannelInputShutdownEvent.INSTANCE);
            } else {
                unsafe().close(unsafe().voidPromise());
            }
            channelPipeline.fireUserEventTriggered((Object) ChannelInputShutdownReadComplete.INSTANCE);
        }
    }

    private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z, RecvByteBufAllocator.Handle handle) {
        if (byteBuf != null) {
            if (byteBuf.isReadable()) {
                this.readPending = false;
                channelPipeline.fireChannelRead((Object) byteBuf);
            } else {
                byteBuf.release();
            }
        }
        handle.readComplete();
        channelPipeline.fireChannelReadComplete();
        channelPipeline.fireExceptionCaught(th);
        if (z || (th instanceof IOException)) {
            closeOnRead(channelPipeline);
        }
    }

    @Override // io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    public abstract boolean isInputShutdown();

    public abstract ChannelFuture shutdownInput();

    @Override // io.netty.channel.oio.AbstractOioChannel
    public void doRead() {
        ChannelConfig channelConfigConfig = config();
        if (isInputShutdown() || !this.readPending) {
            return;
        }
        this.readPending = false;
        ChannelPipeline channelPipelinePipeline = pipeline();
        ByteBufAllocator allocator = channelConfigConfig.getAllocator();
        RecvByteBufAllocator.Handle handleRecvBufAllocHandle = unsafe().recvBufAllocHandle();
        handleRecvBufAllocHandle.reset(channelConfigConfig);
        ByteBuf byteBufAllocate = null;
        boolean z = false;
        boolean z2 = false;
        try {
            byteBufAllocate = handleRecvBufAllocHandle.allocate(allocator);
            while (true) {
                handleRecvBufAllocHandle.lastBytesRead(doReadBytes(byteBufAllocate));
                if (handleRecvBufAllocHandle.lastBytesRead() > 0) {
                    z2 = true;
                    int iAvailable = available();
                    if (iAvailable <= 0) {
                        break;
                    }
                    if (!byteBufAllocate.isWritable()) {
                        int iCapacity = byteBufAllocate.capacity();
                        int iMaxCapacity = byteBufAllocate.maxCapacity();
                        if (iCapacity == iMaxCapacity) {
                            handleRecvBufAllocHandle.incMessagesRead(1);
                            this.readPending = false;
                            channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                            byteBufAllocate = handleRecvBufAllocHandle.allocate(allocator);
                        } else if (byteBufAllocate.writerIndex() + iAvailable > iMaxCapacity) {
                            byteBufAllocate.capacity(iMaxCapacity);
                        } else {
                            byteBufAllocate.ensureWritable(iAvailable);
                        }
                    }
                    if (!handleRecvBufAllocHandle.continueReading()) {
                        break;
                    }
                } else if (!byteBufAllocate.isReadable()) {
                    byteBufAllocate.release();
                    byteBufAllocate = null;
                    z = handleRecvBufAllocHandle.lastBytesRead() < 0;
                    if (z) {
                        this.readPending = false;
                    }
                }
            }
            if (byteBufAllocate != null) {
                if (byteBufAllocate.isReadable()) {
                    this.readPending = false;
                    channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                } else {
                    byteBufAllocate.release();
                }
                byteBufAllocate = null;
            }
            if (z2) {
                handleRecvBufAllocHandle.readComplete();
                channelPipelinePipeline.fireChannelReadComplete();
            }
            if (z) {
                closeOnRead(channelPipelinePipeline);
            }
        } catch (Throwable th) {
            try {
                handleReadException(channelPipelinePipeline, byteBufAllocate, th, z, handleRecvBufAllocHandle);
                if (!this.readPending && !channelConfigConfig.isAutoRead() && (z2 || !isActive())) {
                }
            } finally {
                if (this.readPending || channelConfigConfig.isAutoRead() || (!z2 && isActive())) {
                    read();
                }
            }
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) {
        while (true) {
            Object objCurrent = channelOutboundBuffer.current();
            if (objCurrent == null) {
                return;
            }
            if (objCurrent instanceof ByteBuf) {
                ByteBuf byteBuf = (ByteBuf) objCurrent;
                int i = byteBuf.readableBytes();
                while (i > 0) {
                    int i2 = i;
                    doWriteBytes(byteBuf);
                    i = byteBuf.readableBytes();
                    channelOutboundBuffer.progress(i2 - r2);
                }
                channelOutboundBuffer.remove();
            } else if (objCurrent instanceof FileRegion) {
                FileRegion fileRegion = (FileRegion) objCurrent;
                long jTransferred = fileRegion.transferred();
                doWriteFileRegion(fileRegion);
                channelOutboundBuffer.progress(fileRegion.transferred() - jTransferred);
                channelOutboundBuffer.remove();
            } else {
                channelOutboundBuffer.remove(new UnsupportedOperationException(p0.a("unsupported message type: ").append(StringUtil.simpleClassName(objCurrent)).toString()));
            }
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public final Object filterOutboundMessage(Object obj) {
        if ((obj instanceof ByteBuf) || (obj instanceof FileRegion)) {
            return obj;
        }
        throw new UnsupportedOperationException(p0.a("unsupported message type: ").append(StringUtil.simpleClassName(obj)).append(EXPECTED_TYPES).toString());
    }

    public abstract int available();

    public abstract int doReadBytes(ByteBuf byteBuf);

    public abstract void doWriteBytes(ByteBuf byteBuf);

    public abstract void doWriteFileRegion(FileRegion fileRegion);
}
