package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemProfileInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemTimeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.SystemTimeInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.RcOperateModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RcOperateModeEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��D\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0004¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\bR\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\bR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\bR\u000e\u0010 \u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n��¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/RemoteControllerKey;", "", "()V", "KeyEnableRemoteUpload", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "", "Ljava/lang/Void;", "getKeyEnableRemoteUpload", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyRCEnterCalibration", "getKeyRCEnterCalibration", "KeyRCExitCalibration", "getKeyRCExitCalibration", "KeyRCRockerControlMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum;", "getKeyRCRockerControlMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyRcDeviceInfo", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "getKeyRcDeviceInfo", "KeyRcQuickMatchChooseConnect", "", "getKeyRcQuickMatchChooseConnect", "KeyRcQuickMatchClearBlacklist", "getKeyRcQuickMatchClearBlacklist", "KeyRcSwitchDroneVideoStream", "getKeyRcSwitchDroneVideoStream", "KeyRcSystemTime", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/SystemTimeInfoBean;", "getKeyRcSystemTime", "componentVal", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/RemoteControllerKey.class */
public final class RemoteControllerKey {

    @NotNull
    public static final RemoteControllerKey INSTANCE = new RemoteControllerKey();
    private static final int componentVal;

    @NotNull
    private static final AutelActionKeyInfo<Void, List<DroneVersionItemBean>> KeyRcDeviceInfo;

    @NotNull
    private static final AutelActionKeyInfo<SystemTimeInfoBean, Void> KeyRcSystemTime;

    @NotNull
    private static final AutelKeyInfo<RcOperateModeEnum> KeyRCRockerControlMode;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyRCEnterCalibration;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyRCExitCalibration;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyEnableRemoteUpload;

    @NotNull
    private static final AutelActionKeyInfo<Integer, Void> KeyRcQuickMatchChooseConnect;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyRcQuickMatchClearBlacklist;

    @NotNull
    private static final AutelActionKeyInfo<Integer, Void> KeyRcSwitchDroneVideoStream;

    private RemoteControllerKey() {
    }

    static {
        int value = ComponentType.REMOTE_CONTROLLER.getValue();
        componentVal = value;
        AutelActionKeyInfo<Void, List<DroneVersionItemBean>> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(value, MessageTypeConstant.RC_QUERY_DEVICE_INFO_MSG, new AutelEmptyConvert(), new SystemProfileInfoConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRcDeviceInfo = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<SystemTimeInfoBean, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_SYSTEM_TIME_MSG, new SystemTimeConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRcSystemTime = autelActionKeyInfoCanPerformAction2;
        KeyRCRockerControlMode = a.a(new AutelKeyInfo(value, MessageTypeConstant.RC_ROCKER_CONTROL_MODE_MSG, new RcOperateModeConvert()), true, true, "AutelKeyInfo(\n        co…canSet(true).canGet(true)");
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_ENTER_CALIBRATION_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRCEnterCalibration = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_EXIT_CALIBRATION_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRCExitCalibration = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_START_HARDWARE_STATE_NTFY_MSG, new AutelIntToBoolConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyEnableRemoteUpload = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Integer, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_QUICK_MATCH_CHOOSE_CONNECT_MSG, new AutelIntConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRcQuickMatchChooseConnect = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_QUICK_MATCH_CLEAR_BLACKLIST_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRcQuickMatchClearBlacklist = autelActionKeyInfoCanPerformAction7;
        AutelActionKeyInfo<Integer, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(value, MessageTypeConstant.RC_SWITCH_DRONE_VIDEO_STREAM_MSG, new AutelIntConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRcSwitchDroneVideoStream = autelActionKeyInfoCanPerformAction8;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, List<DroneVersionItemBean>> getKeyRcDeviceInfo() {
        return KeyRcDeviceInfo;
    }

    @NotNull
    public final AutelActionKeyInfo<SystemTimeInfoBean, Void> getKeyRcSystemTime() {
        return KeyRcSystemTime;
    }

    @NotNull
    public final AutelKeyInfo<RcOperateModeEnum> getKeyRCRockerControlMode() {
        return KeyRCRockerControlMode;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyRCEnterCalibration() {
        return KeyRCEnterCalibration;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyRCExitCalibration() {
        return KeyRCExitCalibration;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyEnableRemoteUpload() {
        return KeyEnableRemoteUpload;
    }

    @NotNull
    public final AutelActionKeyInfo<Integer, Void> getKeyRcQuickMatchChooseConnect() {
        return KeyRcQuickMatchChooseConnect;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyRcQuickMatchClearBlacklist() {
        return KeyRcQuickMatchClearBlacklist;
    }

    @NotNull
    public final AutelActionKeyInfo<Integer, Void> getKeyRcSwitchDroneVideoStream() {
        return KeyRcSwitchDroneVideoStream;
    }
}
