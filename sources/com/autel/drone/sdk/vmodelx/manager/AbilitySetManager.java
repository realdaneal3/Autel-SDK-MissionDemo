package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.interfaces.IAbilitySetManager;
import com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager;
import com.autel.drone.sdk.vmodelx.interfaces.IRTKManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n��¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/AbilitySetManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager;", "()V", "_rtkManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "cameraAbilitySetManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "getCameraAbilitySetManager", "getRtkManager", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/AbilitySetManager.class */
public final class AbilitySetManager implements IAbilitySetManager {

    @Nullable
    private ICameraAbilitySetManager cameraAbilitySetManager;

    @Nullable
    private IRTKManager _rtkManager;

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAbilitySetManager
    @NotNull
    public ICameraAbilitySetManager getCameraAbilitySetManager() {
        if (this.cameraAbilitySetManager == null) {
            this.cameraAbilitySetManager = new CameraAbilitySetManager();
        }
        ICameraAbilitySetManager iCameraAbilitySetManager = this.cameraAbilitySetManager;
        if (iCameraAbilitySetManager != null) {
            return iCameraAbilitySetManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.IAbilitySetManager
    @NotNull
    public IRTKManager getRtkManager() {
        if (this._rtkManager == null) {
            this._rtkManager = new RTKManager();
        }
        IRTKManager iRTKManager = this._rtkManager;
        if (iRTKManager != null) {
            return iRTKManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.autel.drone.sdk.vmodelx.interfaces.IRTKManager");
    }
}
