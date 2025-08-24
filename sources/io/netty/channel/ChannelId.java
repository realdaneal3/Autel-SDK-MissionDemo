package io.netty.channel;

import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/ChannelId.class */
public interface ChannelId extends Serializable, Comparable<ChannelId> {
    String asShortText();

    String asLongText();
}
