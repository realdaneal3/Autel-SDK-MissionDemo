package io.netty.handler.ipfilter;

import io.netty.util.internal.SocketUtils;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ipfilter/IpSubnetFilterRule.class */
public final class IpSubnetFilterRule implements IpFilterRule {
    private final IpFilterRule filterRule;

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ipfilter/IpSubnetFilterRule$Ip4SubnetFilterRule.class */
    public static final class Ip4SubnetFilterRule implements IpFilterRule {
        public static final /* synthetic */ boolean $assertionsDisabled = !IpSubnetFilterRule.class.desiredAssertionStatus();
        private final int networkAddress;
        private final int subnetMask;
        private final IpFilterRuleType ruleType;

        private Ip4SubnetFilterRule(Inet4Address inet4Address, int i, IpFilterRuleType ipFilterRuleType) {
            if (i < 0 || i > 32) {
                throw new IllegalArgumentException(String.format("IPv4 requires the subnet prefix to be in range of [0,32]. The prefix was: %d", Integer.valueOf(i)));
            }
            int iPrefixToSubnetMask = prefixToSubnetMask(i);
            this.subnetMask = iPrefixToSubnetMask;
            this.networkAddress = ipToInt(inet4Address) & iPrefixToSubnetMask;
            this.ruleType = ipFilterRuleType;
        }

        private static int ipToInt(Inet4Address inet4Address) {
            byte[] address = inet4Address.getAddress();
            if ($assertionsDisabled || address.length == 4) {
                return ((address[0] & 255) << 24) | ((address[1] & 255) << 16) | ((address[2] & 255) << 8) | (address[3] & 255);
            }
            throw new AssertionError();
        }

        private static int prefixToSubnetMask(int i) {
            return (int) (((-1) << (32 - i)) & (-1));
        }

        @Override // io.netty.handler.ipfilter.IpFilterRule
        public boolean matches(InetSocketAddress inetSocketAddress) {
            InetAddress address = inetSocketAddress.getAddress();
            return (address instanceof Inet4Address) && (ipToInt((Inet4Address) address) & this.subnetMask) == this.networkAddress;
        }

        @Override // io.netty.handler.ipfilter.IpFilterRule
        public IpFilterRuleType ruleType() {
            return this.ruleType;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:io/netty/handler/ipfilter/IpSubnetFilterRule$Ip6SubnetFilterRule.class */
    public static final class Ip6SubnetFilterRule implements IpFilterRule {
        private final BigInteger networkAddress;
        private final BigInteger subnetMask;
        private final IpFilterRuleType ruleType;
        public static final /* synthetic */ boolean $assertionsDisabled = !IpSubnetFilterRule.class.desiredAssertionStatus();
        private static final BigInteger MINUS_ONE = BigInteger.valueOf(-1);

        private Ip6SubnetFilterRule(Inet6Address inet6Address, int i, IpFilterRuleType ipFilterRuleType) {
            if (i < 0 || i > 128) {
                throw new IllegalArgumentException(String.format("IPv6 requires the subnet prefix to be in range of [0,128]. The prefix was: %d", Integer.valueOf(i)));
            }
            BigInteger bigIntegerPrefixToSubnetMask = prefixToSubnetMask(i);
            this.subnetMask = bigIntegerPrefixToSubnetMask;
            this.networkAddress = ipToInt(inet6Address).and(bigIntegerPrefixToSubnetMask);
            this.ruleType = ipFilterRuleType;
        }

        private static BigInteger ipToInt(Inet6Address inet6Address) {
            byte[] address = inet6Address.getAddress();
            if ($assertionsDisabled || address.length == 16) {
                return new BigInteger(address);
            }
            throw new AssertionError();
        }

        private static BigInteger prefixToSubnetMask(int i) {
            return MINUS_ONE.shiftLeft(128 - i);
        }

        @Override // io.netty.handler.ipfilter.IpFilterRule
        public boolean matches(InetSocketAddress inetSocketAddress) {
            InetAddress address = inetSocketAddress.getAddress();
            if (address instanceof Inet6Address) {
                return ipToInt((Inet6Address) address).and(this.subnetMask).equals(this.networkAddress);
            }
            return false;
        }

        @Override // io.netty.handler.ipfilter.IpFilterRule
        public IpFilterRuleType ruleType() {
            return this.ruleType;
        }
    }

    public IpSubnetFilterRule(String str, int i, IpFilterRuleType ipFilterRuleType) {
        try {
            this.filterRule = selectFilterRule(SocketUtils.addressByName(str), i, ipFilterRuleType);
        } catch (UnknownHostException e) {
            throw new IllegalArgumentException("ipAddress", e);
        }
    }

    public IpSubnetFilterRule(InetAddress inetAddress, int i, IpFilterRuleType ipFilterRuleType) {
        this.filterRule = selectFilterRule(inetAddress, i, ipFilterRuleType);
    }

    private static IpFilterRule selectFilterRule(InetAddress inetAddress, int i, IpFilterRuleType ipFilterRuleType) {
        if (inetAddress == null) {
            throw new NullPointerException("ipAddress");
        }
        if (ipFilterRuleType == null) {
            throw new NullPointerException("ruleType");
        }
        if (inetAddress instanceof Inet4Address) {
            return new Ip4SubnetFilterRule((Inet4Address) inetAddress, i, ipFilterRuleType);
        }
        if (inetAddress instanceof Inet6Address) {
            return new Ip6SubnetFilterRule((Inet6Address) inetAddress, i, ipFilterRuleType);
        }
        throw new IllegalArgumentException("Only IPv4 and IPv6 addresses are supported");
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public boolean matches(InetSocketAddress inetSocketAddress) {
        return this.filterRule.matches(inetSocketAddress);
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public IpFilterRuleType ruleType() {
        return this.filterRule.ruleType();
    }
}
