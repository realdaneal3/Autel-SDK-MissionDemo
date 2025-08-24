package com.autel.drone.sdk.vmodelx.device;

import com.autel.base.proguard.h1;
import com.autel.drone.sdk.pbprotocol.ProtoProtocol;
import com.autel.drone.sdk.pbprotocol.interaction.config.Config;
import com.autel.drone.sdk.vmodelx.dronestate.DroneStateMachineBean;
import com.autel.drone.sdk.vmodelx.interfaces.IAbilitySetManager;
import com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.interfaces.IMissionManager;
import com.autel.drone.sdk.vmodelx.interfaces.IRTKManager;
import com.autel.drone.sdk.vmodelx.interfaces.IStatesCacheManager;
import com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager;
import com.autel.drone.sdk.vmodelx.manager.AbilitySetManager;
import com.autel.drone.sdk.vmodelx.manager.AlbumManager;
import com.autel.drone.sdk.vmodelx.manager.KeyManager;
import com.autel.drone.sdk.vmodelx.manager.StatesCacheManager;
import com.autel.drone.sdk.vmodelx.manager.TrackMissionManager;
import com.autel.drone.sdk.vmodelx.manager.WaypointMissionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 1, d1 = {"��f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b7\u00108J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016R\u0017\u0010!\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/device/ModelXDevice;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "Lcom/autel/base/proguard/h1;", "type", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "getKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "getStatesCacheManager", "", "deviceNumber", "Lcom/autel/drone/sdk/vmodelx/dronestate/DroneStateMachineBean;", "getStateMachine", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "getAlbumManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IMissionManager;", "getWayPointMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager;", "getTrackMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager;", "getAbilitySetManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "getCameraAbilitySetManger", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "getRtkManager", "Lcom/autel/drone/sdk/pbprotocol/interaction/config/Config;", "getConfig", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "getProtoProtocol", "", "isConnected", "connect", "", "setConnectState", "id", "I", "getId", "()I", "isConnect", "Z", "protoProtocol", "Lcom/autel/drone/sdk/pbprotocol/ProtoProtocol;", "keyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "albumManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "waypointMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IMissionManager;", "trackMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager;", "abilitySetManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager;", "statesCacheManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IStatesCacheManager;", "machineBean", "Lcom/autel/drone/sdk/vmodelx/dronestate/DroneStateMachineBean;", "<init>", "(I)V", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/ModelXDevice.class */
public final class ModelXDevice implements IAutelDroneDevice {
    private final int id;
    private boolean isConnect;

    @Nullable
    private ProtoProtocol protoProtocol;

    @Nullable
    private IKeyManager keyManager;

    @Nullable
    private IAlbumManager albumManager;

    @Nullable
    private IMissionManager waypointMissionManager;

    @Nullable
    private ITrackMissionManager trackMissionManager;

    @Nullable
    private IAbilitySetManager abilitySetManager;

    @Nullable
    private IStatesCacheManager statesCacheManager;

    @NotNull
    private final DroneStateMachineBean machineBean;

    public ModelXDevice(int i) {
        this.id = i;
        this.machineBean = new DroneStateMachineBean(i, null, null, null, null, null, null, null, null, 510, null);
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public h1 type() {
        return h1.DEV_DRONE;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public IKeyManager getKeyManager() {
        if (this.keyManager == null) {
            this.keyManager = new KeyManager(getProtoProtocol(), getStatesCacheManager());
        }
        IKeyManager iKeyManager = this.keyManager;
        if (iKeyManager != null) {
            return iKeyManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IKeyManager");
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

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public DroneStateMachineBean getStateMachine() {
        return this.machineBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public IAlbumManager getAlbumManager() {
        if (this.albumManager == null) {
            this.albumManager = new AlbumManager();
        }
        IAlbumManager iAlbumManager = this.albumManager;
        if (iAlbumManager != null) {
            return iAlbumManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IAlbumManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public IMissionManager getWayPointMissionManager() {
        if (this.waypointMissionManager == null) {
            this.waypointMissionManager = new WaypointMissionManager(getKeyManager());
        }
        IMissionManager iMissionManager = this.waypointMissionManager;
        if (iMissionManager != null) {
            return iMissionManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IMissionManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public ITrackMissionManager getTrackMissionManager() {
        if (this.trackMissionManager == null) {
            this.trackMissionManager = new TrackMissionManager(getKeyManager());
        }
        ITrackMissionManager iTrackMissionManager = this.trackMissionManager;
        if (iTrackMissionManager != null) {
            return iTrackMissionManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.ITrackMissionManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public IAbilitySetManager getAbilitySetManager() {
        if (this.abilitySetManager == null) {
            this.abilitySetManager = new AbilitySetManager();
        }
        IAbilitySetManager iAbilitySetManager = this.abilitySetManager;
        if (iAbilitySetManager != null) {
            return iAbilitySetManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IAbilitySetManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public ICameraAbilitySetManager getCameraAbilitySetManger() {
        return getAbilitySetManager().getCameraAbilitySetManager();
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    @NotNull
    public IRTKManager getRtkManager() {
        return getAbilitySetManager().getRtkManager();
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice
    @NotNull
    public Config getConfig() {
        return new Config(Config.PROTOCOL_UDP, "127.0.0.1", Config.DRONE_PORT, Config.DRONE_SEND_PORT, 8192);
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

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    public boolean isConnected() {
        return this.isConnect;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice
    public void setConnectState(boolean z) {
        this.isConnect = z;
    }
}
