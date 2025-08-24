package com.autel.drone.sdk.vmodelx.interfaces;

import com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport;
import com.autel.drone.sdk.vmodelx.module.camera.bean.Gimbal;
import com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��T\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\bf\u0018��2\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH&J\u001f\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\tH&J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0003H&¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "", "getCameraSupport", "Lcom/autel/drone/sdk/vmodelx/module/camera/ICameraSupport;", "getGimbals", "", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;", "", "gimbalTypes", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/GimbalTypeEnum;", "getLenId", "lensType", "type", "", "(Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;Ljava/lang/String;)Ljava/lang/Integer;", "getLensList", "", "hasWideAngle", "", "gimbalDeviceType", "iniTargetGimbal", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/Gimbal$XLCommon;", "initGimbals", "", "gimbals", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/Gimbal;", "", "setCameraSupport", "cameraSupport", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager.class */
public interface ICameraAbilitySetManager {
    void setCameraSupport(@NotNull ICameraSupport iCameraSupport);

    @Nullable
    ICameraSupport getCameraSupport();

    void initGimbals(@NotNull Gimbal gimbal, @NotNull List<GimbalTypeEnum> list);

    @NotNull
    Map<LensTypeEnum, Integer> getGimbals(@NotNull GimbalTypeEnum gimbalTypeEnum);

    @Nullable
    Gimbal.XLCommon iniTargetGimbal(@NotNull GimbalTypeEnum gimbalTypeEnum);

    @Nullable
    List<LensTypeEnum> getLensList(@NotNull GimbalTypeEnum gimbalTypeEnum);

    @Nullable
    Integer getLenId(@NotNull LensTypeEnum lensTypeEnum, @NotNull String str);

    boolean hasWideAngle(@NotNull String str);
}
