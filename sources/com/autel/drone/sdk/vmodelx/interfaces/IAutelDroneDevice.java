package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.dronestate.DroneStateMachineBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018��2\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "getAbilitySetManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager;", "getAlbumManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAlbumManager;", "getCameraAbilitySetManger", "Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "getRtkManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "getStateMachine", "Lcom/autel/drone/sdk/vmodelx/dronestate/DroneStateMachineBean;", "getTrackMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ITrackMissionManager;", "getWayPointMissionManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IMissionManager;", "isConnected", "", "setConnectState", "", "connect", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice.class */
public interface IAutelDroneDevice extends IBaseDevice {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice$DefaultImpls.class */
    public static final class DefaultImpls {
        public static boolean isConnected(@NotNull IAutelDroneDevice iAutelDroneDevice) {
            Intrinsics.checkNotNullParameter(iAutelDroneDevice, "this");
            return false;
        }

        public static void setConnectState(@NotNull IAutelDroneDevice iAutelDroneDevice, boolean z) {
            Intrinsics.checkNotNullParameter(iAutelDroneDevice, "this");
        }
    }

    @NotNull
    DroneStateMachineBean getStateMachine();

    @NotNull
    IAlbumManager getAlbumManager();

    @NotNull
    IMissionManager getWayPointMissionManager();

    @NotNull
    ITrackMissionManager getTrackMissionManager();

    @NotNull
    IAbilitySetManager getAbilitySetManager();

    @NotNull
    ICameraAbilitySetManager getCameraAbilitySetManger();

    @NotNull
    IRTKManager getRtkManager();

    boolean isConnected();

    void setConnectState(boolean z);
}
