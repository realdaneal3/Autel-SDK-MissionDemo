package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelFloatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.GimbalHeartBeatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.GimbalOrientationConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.RotateFourAxisParamsConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean.DroneGimbalStateBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean.RotateFourAxisParamsBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums.GimbalOrientationEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��H\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n��\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\rR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\bR\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b!\u0010\bR\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\bR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n��\u001a\u0004\b%\u0010\rR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n��\u001a\u0004\b'\u0010\rR\u000e\u0010(\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n��¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/GimbalKey;", "", "()V", "KeyAngleControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "", "Ljava/lang/Void;", "getKeyAngleControl", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyHeatBeat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;", "getKeyHeatBeat", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyLaserRangingSwitch", "", "getKeyLaserRangingSwitch", "KeyOrientationControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum;", "getKeyOrientationControl", "KeyPitchAngelRange", "getKeyPitchAngelRange", "KeyPitchAngleRange", "", "getKeyPitchAngleRange", "KeyPitchSpeed", "getKeyPitchSpeed", "KeyRollAdjustAngle", "getKeyRollAdjustAngle", "KeyRotateFouraxisAngle", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/RotateFourAxisParamsBean;", "getKeyRotateFouraxisAngle", "KeyStartCalibration", "getKeyStartCalibration", "KeyStartIMUCalibration", "getKeyStartIMUCalibration", "KeyWordMode", "getKeyWordMode", "KeyYawAdjustAngle", "getKeyYawAdjustAngle", "componentVal", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/GimbalKey.class */
public final class GimbalKey {

    @NotNull
    public static final GimbalKey INSTANCE = new GimbalKey();
    private static final int componentVal;

    @NotNull
    private static final AutelKeyInfo<DroneGimbalStateBean> KeyHeatBeat;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyRollAdjustAngle;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyPitchAngleRange;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyYawAdjustAngle;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStartIMUCalibration;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStartCalibration;

    @NotNull
    private static final AutelActionKeyInfo<RotateFourAxisParamsBean, Void> KeyRotateFouraxisAngle;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyWordMode;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyPitchAngelRange;

    @NotNull
    private static final AutelKeyInfo<Integer> KeyPitchSpeed;

    @NotNull
    private static final AutelActionKeyInfo<Float, Void> KeyAngleControl;

    @NotNull
    private static final AutelActionKeyInfo<GimbalOrientationEnum, Void> KeyOrientationControl;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyLaserRangingSwitch;

    private GimbalKey() {
    }

    static {
        int value = ComponentType.GIMBAL.getValue();
        componentVal = value;
        AutelKeyInfo<DroneGimbalStateBean> autelKeyInfoCanListen = new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_HEART_BEAT_MSG, new GimbalHeartBeatConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyHeatBeat = autelKeyInfoCanListen;
        KeyRollAdjustAngle = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_ROLL_ADJUST_ANGLE_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyPitchAngleRange = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_PITCH_ADJUST_ANGLE_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyYawAdjustAngle = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_YAW_ADJUST_ANGLE_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(value, MessageTypeConstant.GIMBAL_START_IMU_CALIBRATION_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStartIMUCalibration = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(value, MessageTypeConstant.GIMBAL_START_CALIBRATION_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStartCalibration = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<RotateFourAxisParamsBean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(value, MessageTypeConstant.GIMBAL_ROTATE_FOURAXIS_ANGLE_MSG, new RotateFourAxisParamsConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRotateFouraxisAngle = autelActionKeyInfoCanPerformAction3;
        KeyWordMode = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_WORK_MODE_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyPitchAngelRange = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_PITCH_ANGLE_RANGE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        KeyPitchSpeed = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_PITCH_SPEED_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        AutelActionKeyInfo<Float, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(value, MessageTypeConstant.GIMBAL_ANGLE_CONTROL_MSG, new AutelFloatConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAngleControl = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<GimbalOrientationEnum, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(value, MessageTypeConstant.GIMBAL_ORIENTATION_CONTROL_MSG, new GimbalOrientationConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyOrientationControl = autelActionKeyInfoCanPerformAction5;
        KeyLaserRangingSwitch = a.a(new AutelKeyInfo(value, MessageTypeConstant.GIMBAL_LASER_RANGING_SWITCH, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
    }

    @NotNull
    public final AutelKeyInfo<DroneGimbalStateBean> getKeyHeatBeat() {
        return KeyHeatBeat;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyRollAdjustAngle() {
        return KeyRollAdjustAngle;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyPitchAngleRange() {
        return KeyPitchAngleRange;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyYawAdjustAngle() {
        return KeyYawAdjustAngle;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStartIMUCalibration() {
        return KeyStartIMUCalibration;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStartCalibration() {
        return KeyStartCalibration;
    }

    @NotNull
    public final AutelActionKeyInfo<RotateFourAxisParamsBean, Void> getKeyRotateFouraxisAngle() {
        return KeyRotateFouraxisAngle;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyWordMode() {
        return KeyWordMode;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyPitchAngelRange() {
        return KeyPitchAngelRange;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getKeyPitchSpeed() {
        return KeyPitchSpeed;
    }

    @NotNull
    public final AutelActionKeyInfo<Float, Void> getKeyAngleControl() {
        return KeyAngleControl;
    }

    @NotNull
    public final AutelActionKeyInfo<GimbalOrientationEnum, Void> getKeyOrientationControl() {
        return KeyOrientationControl;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyLaserRangingSwitch() {
        return KeyLaserRangingSwitch;
    }
}
