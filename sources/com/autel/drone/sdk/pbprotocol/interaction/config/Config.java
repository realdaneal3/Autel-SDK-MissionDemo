package com.autel.drone.sdk.pbprotocol.interaction.config;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.constants.MmkvConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018�� #2\u00020\u0001:\u0001#B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J;\u0010\u001d\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "", "protocol", "", "ip", "port", "", "sendPort", "packetSize", "(Ljava/lang/String;Ljava/lang/String;III)V", "getIp", "()Ljava/lang/String;", "setIp", "(Ljava/lang/String;)V", "getPacketSize", "()I", "setPacketSize", "(I)V", "getPort", "setPort", "getProtocol", "setProtocol", "getSendPort", "setSendPort", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/config/Config.class */
public final class Config {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int PACKAGE_SIZE_DEFAULT = 8192;

    @NotNull
    public static final String PROTOCOL_UDP = "UDP";

    @NotNull
    public static final String IP = "127.0.0.1";
    public static final int REMOTE_PORT = 18180;
    public static final int REMOTE_SEND_PORT = 18170;
    public static final int DRONE_PORT = 18120;
    public static final int DRONE_SEND_PORT = 18110;
    public static final int SWITCH_MODE_SEND_PORT = 18150;
    public static final int SWITCH_MODE_PORT = 18151;

    @NotNull
    public static final String RemoterUpgradeIP = "127.0.0.1";
    public static final int UPGRADE_REMOTE_PORT = 18122;
    public static final int UPGRADE_DRONE_PORT = 18121;
    public static final int UPGRADE_DRONE_SEND_PORT = 17011;
    public static final int UPGRADE_REMOTE_SEND_PORT = 17010;

    @NotNull
    public static final String DroneUpgradeIP = "127.0.0.1";

    @NotNull
    private String protocol;

    @NotNull
    private String ip;
    private int port;
    private int sendPort;
    private int packetSize;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0014"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config$Companion;", "", "()V", "DRONE_PORT", "", "DRONE_SEND_PORT", "DroneUpgradeIP", "", MmkvConstants.IP, "PACKAGE_SIZE_DEFAULT", "PROTOCOL_UDP", "REMOTE_PORT", "REMOTE_SEND_PORT", "RemoterUpgradeIP", "SWITCH_MODE_PORT", "SWITCH_MODE_SEND_PORT", "UPGRADE_DRONE_PORT", "UPGRADE_DRONE_SEND_PORT", "UPGRADE_REMOTE_PORT", "UPGRADE_REMOTE_SEND_PORT", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/config/Config$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Config(@NotNull String str, @NotNull String str2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "protocol");
        Intrinsics.checkNotNullParameter(str2, "ip");
        this.protocol = str;
        this.ip = str2;
        this.port = i;
        this.sendPort = i2;
        this.packetSize = i3;
    }

    public static /* synthetic */ Config copy$default(Config config, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = config.protocol;
        }
        if ((i4 & 2) != 0) {
            str2 = config.ip;
        }
        if ((i4 & 4) != 0) {
            i = config.port;
        }
        if ((i4 & 8) != 0) {
            i2 = config.sendPort;
        }
        if ((i4 & 16) != 0) {
            i3 = config.packetSize;
        }
        return config.copy(str, str2, i, i2, i3);
    }

    @NotNull
    public final String getProtocol() {
        return this.protocol;
    }

    public final void setProtocol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.protocol = str;
    }

    @NotNull
    public final String getIp() {
        return this.ip;
    }

    public final void setIp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ip = str;
    }

    public final int getPort() {
        return this.port;
    }

    public final void setPort(int i) {
        this.port = i;
    }

    public final int getSendPort() {
        return this.sendPort;
    }

    public final void setSendPort(int i) {
        this.sendPort = i;
    }

    public final int getPacketSize() {
        return this.packetSize;
    }

    public final void setPacketSize(int i) {
        this.packetSize = i;
    }

    @NotNull
    public final String component1() {
        return this.protocol;
    }

    @NotNull
    public final String component2() {
        return this.ip;
    }

    public final int component3() {
        return this.port;
    }

    public final int component4() {
        return this.sendPort;
    }

    public final int component5() {
        return this.packetSize;
    }

    @NotNull
    public final Config copy(@NotNull String str, @NotNull String str2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "protocol");
        Intrinsics.checkNotNullParameter(str2, "ip");
        return new Config(str, str2, i, i2, i3);
    }

    @NotNull
    public String toString() {
        return "Config(protocol=" + this.protocol + ", ip=" + this.ip + ", port=" + this.port + ", sendPort=" + this.sendPort + ", packetSize=" + this.packetSize + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.packetSize) + r0.a(this.sendPort, r0.a(this.port, (this.ip.hashCode() + (this.protocol.hashCode() * 31)) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return Intrinsics.areEqual(this.protocol, config.protocol) && Intrinsics.areEqual(this.ip, config.ip) && this.port == config.port && this.sendPort == config.sendPort && this.packetSize == config.packetSize;
    }
}
