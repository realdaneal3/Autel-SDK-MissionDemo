package io.netty.channel.embedded;

import java.net.SocketAddress;

/* loaded from: expose-release.aar:classes.jar:io/netty/channel/embedded/EmbeddedSocketAddress.class */
final class EmbeddedSocketAddress extends SocketAddress {
    private static final long serialVersionUID = 1400788804624980619L;

    public String toString() {
        return "embedded";
    }
}
