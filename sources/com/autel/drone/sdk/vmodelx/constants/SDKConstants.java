package com.autel.drone.sdk.vmodelx.constants;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n��¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/constants/SDKConstants;", "", "()V", MmkvConstants.IP, "", "STREAM_CHANNEL_16110", "", "STREAM_CHANNEL_16111", "STREAM_CHANNEL_16112", "STREAM_CHANNEL_16115", "isRemoteControlMode", "", "type", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/constants/SDKConstants.class */
public final class SDKConstants {

    @NotNull
    public static final SDKConstants INSTANCE = new SDKConstants();
    public static final int STREAM_CHANNEL_16110 = 16110;
    public static final int STREAM_CHANNEL_16115 = 16115;
    public static final int STREAM_CHANNEL_16111 = 16111;
    public static final int STREAM_CHANNEL_16112 = 16112;

    @NotNull
    public static final String IP = "127.0.0.1";

    private SDKConstants() {
    }

    public final boolean isRemoteControlMode(int i) {
        return i == ComponentType.REMOTE_CONTROLLER.getValue() || i == ComponentType.Nest.getValue();
    }
}
