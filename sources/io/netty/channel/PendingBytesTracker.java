package io.netty.channel;

import io.netty.channel.MessageSizeEstimator;
import io.netty.util.internal.ObjectUtil;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/PendingBytesTracker.class */
abstract class PendingBytesTracker implements MessageSizeEstimator.Handle {
    private final MessageSizeEstimator.Handle estimatorHandle;

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker.class */
    public static final class ChannelOutboundBufferPendingBytesTracker extends PendingBytesTracker {
        private final ChannelOutboundBuffer buffer;

        public ChannelOutboundBufferPendingBytesTracker(ChannelOutboundBuffer channelOutboundBuffer, MessageSizeEstimator.Handle handle) {
            super(handle);
            this.buffer = channelOutboundBuffer;
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void incrementPendingOutboundBytes(long j) {
            this.buffer.incrementPendingOutboundBytes(j);
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void decrementPendingOutboundBytes(long j) {
            this.buffer.decrementPendingOutboundBytes(j);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker.class */
    public static final class DefaultChannelPipelinePendingBytesTracker extends PendingBytesTracker {
        private final DefaultChannelPipeline pipeline;

        public DefaultChannelPipelinePendingBytesTracker(DefaultChannelPipeline defaultChannelPipeline) {
            super(defaultChannelPipeline.estimatorHandle());
            this.pipeline = defaultChannelPipeline;
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void incrementPendingOutboundBytes(long j) {
            this.pipeline.incrementPendingOutboundBytes(j);
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void decrementPendingOutboundBytes(long j) {
            this.pipeline.decrementPendingOutboundBytes(j);
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/channel/PendingBytesTracker$NoopPendingBytesTracker.class */
    public static final class NoopPendingBytesTracker extends PendingBytesTracker {
        public NoopPendingBytesTracker(MessageSizeEstimator.Handle handle) {
            super(handle);
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void incrementPendingOutboundBytes(long j) {
        }

        @Override // io.netty.channel.PendingBytesTracker
        public void decrementPendingOutboundBytes(long j) {
        }
    }

    private PendingBytesTracker(MessageSizeEstimator.Handle handle) {
        this.estimatorHandle = (MessageSizeEstimator.Handle) ObjectUtil.checkNotNull(handle, "estimatorHandle");
    }

    public static PendingBytesTracker newTracker(Channel channel) {
        PendingBytesTracker channelOutboundBufferPendingBytesTracker;
        if (channel.pipeline() instanceof DefaultChannelPipeline) {
            return new DefaultChannelPipelinePendingBytesTracker((DefaultChannelPipeline) channel.pipeline());
        }
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = channel.unsafe().outboundBuffer();
        MessageSizeEstimator.Handle handleNewHandle = channel.config().getMessageSizeEstimator().newHandle();
        if (channelOutboundBufferOutboundBuffer == null) {
            channelOutboundBufferPendingBytesTracker = noopPendingBytesTracker;
            PendingBytesTracker noopPendingBytesTracker = new NoopPendingBytesTracker(handleNewHandle);
        } else {
            channelOutboundBufferPendingBytesTracker = new ChannelOutboundBufferPendingBytesTracker(channelOutboundBufferOutboundBuffer, handleNewHandle);
        }
        return channelOutboundBufferPendingBytesTracker;
    }

    @Override // io.netty.channel.MessageSizeEstimator.Handle
    public final int size(Object obj) {
        return this.estimatorHandle.size(obj);
    }

    public abstract void incrementPendingOutboundBytes(long j);

    public abstract void decrementPendingOutboundBytes(long j);
}
