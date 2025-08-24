package com.autel.drone.sdk.vmodelx.device;

import com.autel.base.proguard.h1;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager;
import com.autel.drone.sdk.vmodelx.manager.KeyManager;
import com.autel.drone.sdk.vmodelx.manager.StatesCacheManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/device/RemoteUpgradeDevice;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "getKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "getStatesCacheManager", "", "deviceNumber", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "getConfig", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "getProtoProtocol", "id", "I", "getId", "()I", "protoProtocol", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "statesCacheManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "<init>", "(I)V", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/RemoteUpgradeDevice.class */
public final class RemoteUpgradeDevice implements IBaseDevice {
    private final int id;

    @Nullable
    private ProtoProtocol protoProtocol;

    @Nullable
    private IKeyManager keyManager;

    @Nullable
    private IStatesCacheManager statesCacheManager;

    public RemoteUpgradeDevice(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public h1 type() {
        return h1.DEV_REMOTER;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public IKeyManager getKeyManager() {
        if (this.keyManager == null) {
            this.keyManager = new KeyManager(getProtoProtocol(), getStatesCacheManager());
        }
        IKeyManager iKeyManager = this.keyManager;
        Intrinsics.checkNotNull(iKeyManager);
        return iKeyManager;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public IStatesCacheManager getStatesCacheManager() {
        if (this.statesCacheManager == null) {
            this.statesCacheManager = new StatesCacheManager();
        }
        IStatesCacheManager iStatesCacheManager = this.statesCacheManager;
        if (iStatesCacheManager != null) {
            return iStatesCacheManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    public int deviceNumber() {
        return this.id;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public Config getConfig() {
        return new Config(Config.PROTOCOL_UDP, "127.0.0.1", Config.UPGRADE_REMOTE_PORT, Config.UPGRADE_REMOTE_SEND_PORT, 8192);
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public ProtoProtocol getProtoProtocol() {
        if (this.protoProtocol == null) {
            this.protoProtocol = new ProtoProtocol(type(), deviceNumber(), getConfig());
        }
        ProtoProtocol protoProtocol = this.protoProtocol;
        Intrinsics.checkNotNull(protoProtocol);
        return protoProtocol;
    }
}
