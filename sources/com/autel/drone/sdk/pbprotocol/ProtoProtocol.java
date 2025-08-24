package com.autel.drone.sdk.pbprotocol;

import com.autel.base.proguard.h1;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import com.autel.drone.sdk.pbprotocol.interaction.listener.IProtoConnectListener;
import com.autel.drone.sdk.pbprotocol.interaction.listener.OnProtoMsgReceiveListener;
import com.autel.drone.sdk.pbprotocol.interaction.msg.BaseProtoMsg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��D\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018��2\u00020\u0001B\u001f\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b$\u0010%J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/IProtoConnectListener;", "listener", "", "setConnectListener", "", "msgType", "deviceId", "Lcom/autel/drone/sdk/pbprotocol/interaction/listener/OnProtoMsgReceiveListener;", "addMsgReceiveListener", "removeMsgReceiveListener", "removeAllReceiveListener", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "msg", "sendMsg", "open", "release", "I", "getDeviceId", "()I", "setDeviceId", "(I)V", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "mConfig", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher;", "dispatcher", "Lcom/autel/drone/sdk/pbprotocol/ProtoDispatcher;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/base/proguard/h1;", "getType", "()Lcom/autel/base/proguard/h1;", "setType", "(Lcom/autel/base/proguard/h1;)V", "<init>", "(Lcom/autel/base/proguard/h1;ILcom/autel/drone/sdk/pbprotocol/interaction/config/Config;)V", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoProtocol.class */
public final class ProtoProtocol {

    @NotNull
    private h1 type;
    private int deviceId;

    @NotNull
    private Config mConfig;

    @NotNull
    private ProtoDispatcher dispatcher;

    public ProtoProtocol(@NotNull h1 h1Var, int i, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(h1Var, "type");
        Intrinsics.checkNotNullParameter(config, "mConfig");
        this.type = h1Var;
        this.deviceId = i;
        this.mConfig = config;
        this.dispatcher = new ProtoDispatcher(this.deviceId, this.type, this.mConfig);
    }

    @NotNull
    public final h1 getType() {
        return this.type;
    }

    public final void setType(@NotNull h1 h1Var) {
        Intrinsics.checkNotNullParameter(h1Var, "<set-?>");
        this.type = h1Var;
    }

    public final int getDeviceId() {
        return this.deviceId;
    }

    public final void setDeviceId(int i) {
        this.deviceId = i;
    }

    public final void setConnectListener(@NotNull IProtoConnectListener iProtoConnectListener) {
        Intrinsics.checkNotNullParameter(iProtoConnectListener, "listener");
        this.dispatcher.setConnectionListener(iProtoConnectListener);
    }

    public final void addMsgReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.dispatcher.addProtoMsgReceiveListener(i, i2, onProtoMsgReceiveListener);
    }

    public final void removeMsgReceiveListener(int i, int i2, @NotNull OnProtoMsgReceiveListener onProtoMsgReceiveListener) {
        Intrinsics.checkNotNullParameter(onProtoMsgReceiveListener, "listener");
        this.dispatcher.removeProtoMsgReceiveListener(i, i2, onProtoMsgReceiveListener);
    }

    public final void removeAllReceiveListener() {
        this.dispatcher.removeAllReceiveListener();
    }

    public final void sendMsg(@NotNull BaseProtoMsg baseProtoMsg) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
        this.dispatcher.sendMsg(baseProtoMsg);
    }

    public final void open() {
        this.dispatcher.open();
    }

    public final void release() {
        this.dispatcher.close();
    }
}
