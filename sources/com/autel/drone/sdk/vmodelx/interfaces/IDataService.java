package com.autel.drone.sdk.vmodelx.interfaces;

import kotlin.Metadata;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n\u0002\b\u0018\bf\u0018��2\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&¨\u0006\u001b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IDataService;", "", "addAeAfStateListen", "", "addAeLockListen", "addCameraStatusListen", "addDroneSystemStatusHFNtfyListen", "addDroneSystemStatusLFNtfyListen", "addDroneWarningListen", "addDroneWorkStatusListen", "addGimbalStateListen", "addPhotoResolutionListen", "addProfessionalParamListen", "addStorageStatusListen", "addVideoResolutionListen", "removeAeAfStateListen", "removeAeLockListen", "removeCameraStatusListen", "removeDroneSystemStatusHFNtfyListen", "removeDroneSystemStatusLFNtfyListen", "removeDroneWarningListen", "removeDroneWorkStatusListen", "removeGimbalStateListen", "removePhotoResolutionListen", "removeProfessionalParamListen", "removeStorageStatusListen", "removeVideoResolutionListen", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IDataService.class */
public interface IDataService {
    void addProfessionalParamListen();

    void removeProfessionalParamListen();

    void addCameraStatusListen();

    void removeCameraStatusListen();

    void addAeAfStateListen();

    void removeAeAfStateListen();

    void addStorageStatusListen();

    void removeStorageStatusListen();

    void addAeLockListen();

    void removeAeLockListen();

    void addPhotoResolutionListen();

    void removePhotoResolutionListen();

    void addVideoResolutionListen();

    void removeVideoResolutionListen();

    void addDroneSystemStatusHFNtfyListen();

    void removeDroneSystemStatusHFNtfyListen();

    void addDroneSystemStatusLFNtfyListen();

    void removeDroneSystemStatusLFNtfyListen();

    void addDroneWorkStatusListen();

    void removeDroneWorkStatusListen();

    void addDroneWarningListen();

    void removeDroneWarningListen();

    void addGimbalStateListen();

    void removeGimbalStateListen();
}
