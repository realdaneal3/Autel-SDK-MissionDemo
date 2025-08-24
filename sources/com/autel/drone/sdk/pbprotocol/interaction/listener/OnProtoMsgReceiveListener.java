package com.autel.drone.sdk.pbprotocol.interaction.listener;

import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0016\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "", "onReceive", "", "msg", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener.class */
public interface OnProtoMsgReceiveListener {
    void onReceive(@NotNull BaseProtoMsg baseProtoMsg);
}
