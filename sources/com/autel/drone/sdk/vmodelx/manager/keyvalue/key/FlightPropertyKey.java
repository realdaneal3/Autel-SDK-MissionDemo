package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelFloatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneGpsEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneLostActionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.GearLevelEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.DroneGpsConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.DroneLostActionConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.FlightParamBeginModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.GearLevelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.bean.OperatorModeEnum;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��N\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n��\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001e\u0010\u0007R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b \u0010\u0007R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\"\u0010\u0007R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004¢\u0006\b\n��\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0004¢\u0006\b\n��\u001a\u0004\b(\u0010\u0007R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b*\u0010\u0007R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b,\u0010\u0007R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b.\u0010\u0007R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b0\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b4\u0010\u0007R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b8\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0004¢\u0006\b\n��\u001a\u0004\b;\u0010\u0007R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\b=\u0010\u0007R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b?\u0010\u0007R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\bA\u0010\u0007R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\bC\u0010\u0007R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n��\u001a\u0004\bE\u0010\u0007R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n��¨\u0006H"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightPropertyKey;", "", "()V", "KeyAircraftActivation", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getKeyAircraftActivation", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyAttiMode", "getKeyAttiMode", "KeyAttitudeSensitivity", "", "getKeyAttitudeSensitivity", "KeyBatSeriousLowWarning", "", "getKeyBatSeriousLowWarning", "KeyBatteryLowWarning", "getKeyBatteryLowWarning", "KeyBeginMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flightparam/bean/OperatorModeEnum;", "getKeyBeginMode", "KeyBrakeSensitivity", "getKeyBrakeSensitivity", "KeyBuzzingStatus", "getKeyBuzzingStatus", "KeyCoordinatedTurn", "getKeyCoordinatedTurn", "KeyDescentSpeed", "getKeyDescentSpeed", "KeyFCSEnSuperCap", "getKeyFCSEnSuperCap", "KeyFcsApasModeEn", "getKeyFcsApasModeEn", "KeyFcsEnGpsMode", "getKeyFcsEnGpsMode", "KeyFcsSwitchGpsMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneGpsEnum;", "getKeyFcsSwitchGpsMode", "KeyGearLever", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;", "getKeyGearLever", "KeyLocationStatus", "getKeyLocationStatus", "KeyLowBatLowBack", "getKeyLowBatLowBack", "KeyMaxAscentSpeed", "getKeyMaxAscentSpeed", "KeyMaxHeight", "getKeyMaxHeight", "KeyMaxHorizontalSpeed", "getKeyMaxHorizontalSpeed", "KeyMaxRadius", "getKeyMaxRadius", "KeyMissionManagerBackHeight", "getKeyMissionManagerBackHeight", "KeyPitchSensitivity", "getKeyPitchSensitivity", "KeyRCLostAction", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneLostActionEnum;", "getKeyRCLostAction", "KeyRollSensitivity", "getKeyRollSensitivity", "KeySilentModeStatus", "getKeySilentModeStatus", "KeyThrustSensitivity", "getKeyThrustSensitivity", "KeyYawAngleSensitivity", "getKeyYawAngleSensitivity", "KeyYawTripSensitivity", "getKeyYawTripSensitivity", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightPropertyKey.class */
public final class FlightPropertyKey {

    @NotNull
    public static final FlightPropertyKey INSTANCE = new FlightPropertyKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<OperatorModeEnum> KeyBeginMode;

    @NotNull
    private static final AutelKeyInfo<Float> KeyMaxHeight;

    @NotNull
    private static final AutelKeyInfo<Float> KeyMaxRadius;

    @NotNull
    private static final AutelKeyInfo<Float> KeyMaxHorizontalSpeed;

    @NotNull
    private static final AutelKeyInfo<Float> KeyMaxAscentSpeed;

    @NotNull
    private static final AutelKeyInfo<Float> KeyDescentSpeed;

    @NotNull
    private static final AutelKeyInfo<Float> KeyMissionManagerBackHeight;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyBuzzingStatus;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyAttiMode;

    @NotNull
    private static final AutelKeyInfo<Float> KeyYawAngleSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyPitchSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyRollSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyThrustSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyAttitudeSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyBrakeSensitivity;

    @NotNull
    private static final AutelKeyInfo<Float> KeyYawTripSensitivity;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyBatteryLowWarning;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyBatSeriousLowWarning;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyLowBatLowBack;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyAircraftActivation;

    @NotNull
    private static final AutelKeyInfo<DroneLostActionEnum> KeyRCLostAction;

    @NotNull
    private static final AutelKeyInfo<GearLevelEnum> KeyGearLever;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyCoordinatedTurn;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyLocationStatus;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyFcsApasModeEn;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeySilentModeStatus;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyFCSEnSuperCap;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyFcsEnGpsMode;

    @NotNull
    private static final AutelKeyInfo<DroneGpsEnum> KeyFcsSwitchGpsMode;

    private FlightPropertyKey() {
    }

    static {
        ComponentType componentType = ComponentType.FLIGHT_PARAMS;
        component = componentType;
        KeyBeginMode = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_BEGIN_MODE_MSG, new FlightParamBeginModeConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyMaxHeight = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_MAX_HEIGHT_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyMaxRadius = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_MAX_RADIUS_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyMaxHorizontalSpeed = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_MAX_HORIZONTAL_SPEED_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyMaxAscentSpeed = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_MAX_ASCENT_SPEED_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyDescentSpeed = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_MAX_DESCENT_SPEED_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyMissionManagerBackHeight = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSIONMANAGER_BACK_HEIGHT_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        co…canGet(true).canSet(true)");
        KeyBuzzingStatus = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_BUZZING_STATUS_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyAttiMode = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_ATTI_MODE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyYawAngleSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_YAW_ANGLE_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyPitchSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_PITCH_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyRollSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_ROLL_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyThrustSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_THRUST_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyAttitudeSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_ATTITUDE_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyBrakeSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_BRAKE_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyYawTripSensitivity = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_YAW_TRIP_SENSITIVITY_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyBatteryLowWarning = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSIONMANAGER_BATTERY_LOW_WARNING_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyBatSeriousLowWarning = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSIONMANAGER_BAT_SERIOUS_LOW_WARNING_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyLowBatLowBack = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSIONMANAGER_LOW_BAT_LOW_BACK_MSG, new AutelBooleanConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyAircraftActivation = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_AIRCRAFT_ACTIVATION_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyRCLostAction = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_RC_LOST_ACTION_MSG, new DroneLostActionConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyGearLever = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_GEAR_LEVEL_MSG, new GearLevelConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyCoordinatedTurn = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_COORDINATED_TURN_MSG, new AutelBooleanConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyLocationStatus = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_VISION_LOCATION_STATUS_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyFcsApasModeEn = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_APAS_MODE_EN, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeySilentModeStatus = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SILENT_MODE_STATUS_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyFCSEnSuperCap = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_EN_SUPER_CAP_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyFcsEnGpsMode = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_EN_GPS_MODE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyFcsSwitchGpsMode = a.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SWITCH_GPS_MODE, new DroneGpsConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
    }

    @NotNull
    public final AutelKeyInfo<OperatorModeEnum> getKeyBeginMode() {
        return KeyBeginMode;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyMaxHeight() {
        return KeyMaxHeight;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyMaxRadius() {
        return KeyMaxRadius;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyMaxHorizontalSpeed() {
        return KeyMaxHorizontalSpeed;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyMaxAscentSpeed() {
        return KeyMaxAscentSpeed;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyDescentSpeed() {
        return KeyDescentSpeed;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyMissionManagerBackHeight() {
        return KeyMissionManagerBackHeight;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyBuzzingStatus() {
        return KeyBuzzingStatus;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyAttiMode() {
        return KeyAttiMode;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyYawAngleSensitivity() {
        return KeyYawAngleSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyPitchSensitivity() {
        return KeyPitchSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyRollSensitivity() {
        return KeyRollSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyThrustSensitivity() {
        return KeyThrustSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyAttitudeSensitivity() {
        return KeyAttitudeSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyBrakeSensitivity() {
        return KeyBrakeSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyYawTripSensitivity() {
        return KeyYawTripSensitivity;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyBatteryLowWarning() {
        return KeyBatteryLowWarning;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyBatSeriousLowWarning() {
        return KeyBatSeriousLowWarning;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyLowBatLowBack() {
        return KeyLowBatLowBack;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyAircraftActivation() {
        return KeyAircraftActivation;
    }

    @NotNull
    public final AutelKeyInfo<DroneLostActionEnum> getKeyRCLostAction() {
        return KeyRCLostAction;
    }

    @NotNull
    public final AutelKeyInfo<GearLevelEnum> getKeyGearLever() {
        return KeyGearLever;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyCoordinatedTurn() {
        return KeyCoordinatedTurn;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyLocationStatus() {
        return KeyLocationStatus;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyFcsApasModeEn() {
        return KeyFcsApasModeEn;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeySilentModeStatus() {
        return KeySilentModeStatus;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyFCSEnSuperCap() {
        return KeyFCSEnSuperCap;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyFcsEnGpsMode() {
        return KeyFcsEnGpsMode;
    }

    @NotNull
    public final AutelKeyInfo<DroneGpsEnum> getKeyFcsSwitchGpsMode() {
        return KeyFcsSwitchGpsMode;
    }
}
