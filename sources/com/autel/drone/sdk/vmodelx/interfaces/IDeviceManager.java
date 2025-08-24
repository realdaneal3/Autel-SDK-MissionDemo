package com.autel.drone.sdk.vmodelx.interfaces;

import android.content.Context;
import com.autel.drone.sdk.vmodelx.device.IAutelCameraListener;
import com.autel.drone.sdk.vmodelx.device.IAutelDroneListener;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\\\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018��2\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0016H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&J\n\u0010\u001d\u001a\u0004\u0018\u00010\bH&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001cH&J\n\u0010\u001f\u001a\u0004\u0018\u00010\rH&J\n\u0010 \u001a\u0004\u0018\u00010\u0010H&J\n\u0010!\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0016H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H&J\u0012\u0010$\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0016H&J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&J\n\u0010'\u001a\u0004\u0018\u00010\u001cH&J\u001a\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,H&J\b\u0010-\u001a\u00020,H&J\b\u0010.\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH&J\b\u00101\u001a\u00020\u0003H&¨\u00062"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/IDeviceManager;", "", "addCameraListener", "", "listener", "Lcom/autel/drone/sdk/vmodelx/device/IAutelCameraListener;", "addDroneDevice", "device", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelDroneDevice;", "addDroneListener", "Lcom/autel/drone/sdk/vmodelx/device/IAutelDroneListener;", "addNestDevice", "nest", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelNestDevice;", "addRemoteDevice", "remote", "Lcom/autel/drone/sdk/vmodelx/interfaces/IAutelRemoteDevice;", "createDroneUpgradeDevice", "createRemoterUpgradeDevice", "createSwitchModeDevice", "getConnectedDeviceIds", "", "", "getDroneDeviceById", "deviceId", "getDroneDevices", "getDroneUpgradeDevices", "", "Lcom/autel/drone/sdk/vmodelx/interfaces/IBaseDevice;", "getFirstDroneDevice", "getFirstDroneUpgradeDevice", "getFirstNestDevice", "getFirstRemoteDevice", "getFirstRemoteUpgradeDevice", "getNestDeviceById", "getNestDevices", "getRemoteDeviceById", "getRemoteDevices", "getRemoteUpgradeDevices", "getSwitchModeDevice", "init", "ctx", "Landroid/content/Context;", "isPad", "", "isConnected", "mockOneTestDevice", "removeCameraListener", "removeDroneListener", "removeMockOneTestDevice", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IDeviceManager.class */
public interface IDeviceManager {

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/IDeviceManager$DefaultImpls.class */
    public static final class DefaultImpls {
        public static /* synthetic */ void init$default(IDeviceManager iDeviceManager, Context context, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            iDeviceManager.init(context, z);
        }
    }

    void init(@NotNull Context context, boolean z);

    @NotNull
    List<IAutelDroneDevice> getDroneDevices();

    @NotNull
    List<IAutelRemoteDevice> getRemoteDevices();

    @NotNull
    List<IAutelNestDevice> getNestDevices();

    void addDroneDevice(@NotNull IAutelDroneDevice iAutelDroneDevice);

    void addRemoteDevice(@NotNull IAutelRemoteDevice iAutelRemoteDevice);

    void addNestDevice(@NotNull IAutelNestDevice iAutelNestDevice);

    @Nullable
    IAutelDroneDevice getDroneDeviceById(int i);

    @Nullable
    IAutelRemoteDevice getRemoteDeviceById(int i);

    @Nullable
    IAutelNestDevice getNestDeviceById(int i);

    @Nullable
    IAutelDroneDevice getFirstDroneDevice();

    @Nullable
    IAutelRemoteDevice getFirstRemoteDevice();

    @Nullable
    IBaseDevice getFirstRemoteUpgradeDevice();

    @Nullable
    IBaseDevice getFirstDroneUpgradeDevice();

    @Nullable
    IBaseDevice getSwitchModeDevice();

    @Nullable
    IAutelNestDevice getFirstNestDevice();

    void addDroneListener(@NotNull IAutelDroneListener iAutelDroneListener);

    void removeDroneListener(@NotNull IAutelDroneListener iAutelDroneListener);

    void mockOneTestDevice();

    void removeMockOneTestDevice();

    @NotNull
    List<Integer> getConnectedDeviceIds();

    boolean isConnected();

    void createRemoterUpgradeDevice();

    void createSwitchModeDevice();

    void createDroneUpgradeDevice();

    @NotNull
    List<IBaseDevice> getRemoteUpgradeDevices();

    @NotNull
    List<IBaseDevice> getDroneUpgradeDevices();

    void addCameraListener(@NotNull IAutelCameraListener iAutelCameraListener);

    void removeCameraListener(@NotNull IAutelCameraListener iAutelCameraListener);
}
