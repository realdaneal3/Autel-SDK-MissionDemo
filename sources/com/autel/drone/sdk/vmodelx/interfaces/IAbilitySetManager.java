package com.autel.drone.sdk.vmodelx.interfaces;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0016\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\bf\u0018��2\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager;", "", "getCameraAbilitySetManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "getRtkManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IRTKManager;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IAbilitySetManager.class */
public interface IAbilitySetManager {
    @NotNull
    ICameraAbilitySetManager getCameraAbilitySetManager();

    @NotNull
    IRTKManager getRtkManager();
}
