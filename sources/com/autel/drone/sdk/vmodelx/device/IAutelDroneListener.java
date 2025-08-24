package com.autel.drone.sdk.vmodelx.device;

import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/device/IAutelDroneListener;", "", "onCameraAbilityFetchListener", "", "fetched", "", "onDroneChangedListener", "connected", "drone", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "onMainServiceValid", "valid", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/IAutelDroneListener.class */
public interface IAutelDroneListener {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/device/IAutelDroneListener$DefaultImpls.class */
    public static final class DefaultImpls {
        public static void onMainServiceValid(@NotNull IAutelDroneListener iAutelDroneListener, boolean z, @NotNull IBaseDevice iBaseDevice) {
            Intrinsics.checkNotNullParameter(iAutelDroneListener, "this");
            Intrinsics.checkNotNullParameter(iBaseDevice, "drone");
        }
    }

    void onDroneChangedListener(boolean z, @NotNull IBaseDevice iBaseDevice);

    void onCameraAbilityFetchListener(boolean z);

    void onMainServiceValid(boolean z, @NotNull IBaseDevice iBaseDevice);
}
