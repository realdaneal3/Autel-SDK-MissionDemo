package com.autel.drone.sdk.pbprotocol.interaction.listener;

import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018�� \t2\u00020\u0001:\u0001\tJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "", "onConnectChanged", "", "status", "", "deviceId", "msg", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener.class */
public interface IProtoConnectListener {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int STATE_DEFAULT = 0;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_DISCONNECT = 3;
    public static final int STATE_OFFLINE = 4;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener$Companion;", "", "()V", "STATE_CONNECTED", "", "STATE_CONNECTING", "STATE_DEFAULT", "STATE_DISCONNECT", "STATE_OFFLINE", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener$Companion.class */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int STATE_DEFAULT = 0;
        public static final int STATE_CONNECTING = 1;
        public static final int STATE_CONNECTED = 2;
        public static final int STATE_DISCONNECT = 3;
        public static final int STATE_OFFLINE = 4;

        private Companion() {
        }
    }

    void onConnectChanged(int i, int i2, @Nullable BaseProtoMsg baseProtoMsg);
}
