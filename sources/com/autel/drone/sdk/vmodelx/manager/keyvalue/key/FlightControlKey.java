package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.pbprotocol.constants.NestConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelStringConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.CheckNFZUploadConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.CustomHomeLocationConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.DroneCommonParamSetConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneCommonParamSetBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.HomeLocation;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.NoFlyQzoneBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestWaitTimeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestWaitTimeConvert;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��J\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0012\u0010\u0007R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0007R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0007R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0007R\u001f\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u0007R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\u0007R\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b!\u0010\u0007R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\u0007R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b%\u0010\u0007R\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b'\u0010\u0007R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b)\u0010\u0007R\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b+\u0010\u0007R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b-\u0010\u0007R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n��¨\u00060"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightControlKey;", "", "()V", "KeyCalibrateCompass", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Ljava/lang/Void;", "getKeyCalibrateCompass", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyCalibrateIMU", "getKeyCalibrateIMU", "KeyCancelLowPowerBack", "getKeyCancelLowPowerBack", "KeyCheckNFZUpload", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/NoFlyQzoneBean;", "", "getKeyCheckNFZUpload", "KeyCustomHomeLocation", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/HomeLocation;", "getKeyCustomHomeLocation", "KeyEnableNFZ", "getKeyEnableNFZ", "KeyGetCommonParams", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneCommonParamSetBean;", "getKeyGetCommonParams", "KeyGetMissionGuid", "", "getKeyGetMissionGuid", "KeyNestRetractPaddleControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestWaitTimeBean;", "getKeyNestRetractPaddleControl", "KeySetAttiTakeOff", "getKeySetAttiTakeOff", "KeySetCompassTakeOff", "getKeySetCompassTakeOff", "KeySetHomeLocation", "getKeySetHomeLocation", "KeySetLanding", "getKeySetLanding", "KeySetPortraitMode", "getKeySetPortraitMode", "KeyStartStopAutoBack", "getKeyStartStopAutoBack", "KeyStartStopMotor", "getKeyStartStopMotor", "KeyTakeOffAirCraft", "getKeyTakeOffAirCraft", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightControlKey.class */
public final class FlightControlKey {

    @NotNull
    public static final FlightControlKey INSTANCE = new FlightControlKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCalibrateCompass;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTakeOffAirCraft;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeySetLanding;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyStartStopMotor;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyStartStopAutoBack;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySetHomeLocation;

    @NotNull
    private static final AutelActionKeyInfo<HomeLocation, Void> KeyCustomHomeLocation;

    @NotNull
    private static final AutelActionKeyInfo<NoFlyQzoneBean, Boolean> KeyCheckNFZUpload;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyEnableNFZ;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeySetAttiTakeOff;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCalibrateIMU;

    @NotNull
    private static final AutelActionKeyInfo<Void, String> KeyGetMissionGuid;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyCancelLowPowerBack;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeySetCompassTakeOff;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeySetPortraitMode;

    @NotNull
    private static final AutelActionKeyInfo<Void, DroneCommonParamSetBean> KeyGetCommonParams;

    @Nullable
    private static final AutelActionKeyInfo<Void, NestWaitTimeBean> KeyNestRetractPaddleControl;

    private FlightControlKey() {
    }

    static {
        ComponentType componentType = ComponentType.FLIGHT_CONTROLLER;
        component = componentType;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_CALIBRATE_COMPASS_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCalibrateCompass = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_TAKEOFF_AIRCRAFT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTakeOffAirCraft = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_LANDING_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetLanding = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_START_STOP_MOTOR_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStartStopMotor = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_START_STOP_AUTOBACK_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStartStopAutoBack = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_HOMELOCATION_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetHomeLocation = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<HomeLocation, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_CUSTOM_HOMELOCATION_MSG, new CustomHomeLocationConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCustomHomeLocation = autelActionKeyInfoCanPerformAction7;
        AutelActionKeyInfo<NoFlyQzoneBean, Boolean> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_CHECK_NFZ_UPLOAD_MSG, new CheckNFZUploadConvert(), new AutelBooleanConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCheckNFZUpload = autelActionKeyInfoCanPerformAction8;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction9 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_ENABLE_NFZ_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction9, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyEnableNFZ = autelActionKeyInfoCanPerformAction9;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction10 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_ATTI_TAKEOFF_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction10, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetAttiTakeOff = autelActionKeyInfoCanPerformAction10;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction11 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_CALIBRATE_IMU_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction11, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCalibrateIMU = autelActionKeyInfoCanPerformAction11;
        AutelActionKeyInfo<Void, String> autelActionKeyInfoCanPerformAction12 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_GET_MISSION_GUID_MSG, new AutelEmptyConvert(), new AutelStringConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction12, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyGetMissionGuid = autelActionKeyInfoCanPerformAction12;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction13 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_CANCEL_LOWPOWER_BACK_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction13, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyCancelLowPowerBack = autelActionKeyInfoCanPerformAction13;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction14 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_COMPASS_TAKEOFF_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction14, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetCompassTakeOff = autelActionKeyInfoCanPerformAction14;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction15 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_PORTRAIT_MODE_MSG, new AutelBooleanConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction15, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetPortraitMode = autelActionKeyInfoCanPerformAction15;
        AutelActionKeyInfo<Void, DroneCommonParamSetBean> autelActionKeyInfoCanPerformAction16 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_GET_COMMON_PARAMS_MSG, new AutelEmptyConvert(), new DroneCommonParamSetConverter()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction16, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyGetCommonParams = autelActionKeyInfoCanPerformAction16;
        KeyNestRetractPaddleControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestRetractPaddleControl, new AutelEmptyConvert(), new NestWaitTimeConvert()).canPerformAction(true);
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCalibrateCompass() {
        return KeyCalibrateCompass;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTakeOffAirCraft() {
        return KeyTakeOffAirCraft;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeySetLanding() {
        return KeySetLanding;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyStartStopMotor() {
        return KeyStartStopMotor;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyStartStopAutoBack() {
        return KeyStartStopAutoBack;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySetHomeLocation() {
        return KeySetHomeLocation;
    }

    @NotNull
    public final AutelActionKeyInfo<HomeLocation, Void> getKeyCustomHomeLocation() {
        return KeyCustomHomeLocation;
    }

    @NotNull
    public final AutelActionKeyInfo<NoFlyQzoneBean, Boolean> getKeyCheckNFZUpload() {
        return KeyCheckNFZUpload;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyEnableNFZ() {
        return KeyEnableNFZ;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeySetAttiTakeOff() {
        return KeySetAttiTakeOff;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCalibrateIMU() {
        return KeyCalibrateIMU;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, String> getKeyGetMissionGuid() {
        return KeyGetMissionGuid;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyCancelLowPowerBack() {
        return KeyCancelLowPowerBack;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeySetCompassTakeOff() {
        return KeySetCompassTakeOff;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeySetPortraitMode() {
        return KeySetPortraitMode;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, DroneCommonParamSetBean> getKeyGetCommonParams() {
        return KeyGetCommonParams;
    }

    @Nullable
    public final AutelActionKeyInfo<Void, NestWaitTimeBean> getKeyNestRetractPaddleControl() {
        return KeyNestRetractPaddleControl;
    }
}
