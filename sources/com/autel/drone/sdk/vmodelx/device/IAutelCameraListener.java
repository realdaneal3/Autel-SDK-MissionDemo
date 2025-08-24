package com.autel.drone.sdk.vmodelx.device;

import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\bf\u0018��2\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/device/IAutelCameraListener;", "", "onCameraChangedListener", "", "connected", "", "cameraId", "", "drone", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/IAutelCameraListener.class */
public interface IAutelCameraListener {
    void onCameraChangedListener(boolean z, int i, @NotNull IBaseDevice iBaseDevice);
}
