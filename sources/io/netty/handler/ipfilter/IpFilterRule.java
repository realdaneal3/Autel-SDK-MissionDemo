package io.netty.handler.ipfilter;

import java.net.InetSocketAddress;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ipfilter/IpFilterRule.class */
public interface IpFilterRule {
    boolean matches(InetSocketAddress inetSocketAddress);

    IpFilterRuleType ruleType();
}
