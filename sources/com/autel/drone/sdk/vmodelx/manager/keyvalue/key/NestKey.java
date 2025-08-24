package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.NestConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.NestRTKSwitchConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.FineDropReadyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestAutoCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestAutoCommandFinishBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBackupBatteryStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryDynamicStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryStaticStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestCalibrationOperateBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestControlBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestMotorDriverStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestMotorZeroBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestResetBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestScramControlBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestSignalCalibrateBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestStatusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestSystemConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestSystemInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestSystemSelfCheckBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestTransmitBeatBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestTurnOnoffBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestVirtualPoleStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestWaitTimeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.RcModeSwitchBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkModeCommand;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkStatusNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkSwitch;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestAutoCommandConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestAutoCommandFinishConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestBackupBatteryStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestBatteryDynamicStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestBatteryStaticStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestCalibrationOperateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestChargeControlConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestControlConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestFineDropReadyCommandConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestMotorDriverStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestMotorZeroConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestRTKInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestResetConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestRtkModeCommandConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestScramControlConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestSignalCalibrationConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestStatusInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestSystemConfigConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestSystemInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestSystemSelfCheckConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestTransmitBeatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestTurnOnOffConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestVirtualPoleStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.NestWaitTimeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert.RcSwitchConvert;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0011R\u001f\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\bR\u001f\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\bR\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b!\u0010\bR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\b\n��\u001a\u0004\b#\u0010\u0011R\u001f\u0010$\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b&\u0010\bR\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b)\u0010\u0011R\u001f\u0010*\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b,\u0010\bR\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b/\u0010\u0011R\u001f\u00100\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b2\u0010\bR\u001f\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b5\u0010\bR\u001f\u00106\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b8\u0010\bR\u001f\u00109\u001a\u0010\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b;\u0010\bR\u001f\u0010<\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b>\u0010\bR\u0019\u0010?\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\bA\u0010\u0011R\u001f\u0010B\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bD\u0010\bR\u0019\u0010E\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\bG\u0010\u0011R\u0019\u0010H\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\bJ\u0010\u0011R\u0019\u0010K\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\bM\u0010\u0011R\u001f\u0010N\u001a\u0010\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bP\u0010\bR\u001f\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bS\u0010\bR\u001f\u0010T\u001a\u0010\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bV\u0010\bR\u001f\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bX\u0010\bR\u001f\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\bZ\u0010\bR\u001f\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\b\\\u0010\bR\u0019\u0010]\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e¢\u0006\b\n��\u001a\u0004\b^\u0010\u0011R\u001f\u0010_\u001a\u0010\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020`\u0018\u00010\u0004¢\u0006\b\n��\u001a\u0004\ba\u0010\bR\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n��¨\u0006d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/NestKey;", "", "()V", "KeyNestACControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestControlBean;", "", "getKeyNestACControl", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyNestAutoCommand", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestAutoCommandBean;", "Ljava/lang/Void;", "getKeyNestAutoCommand", "KeyNestAutoCommandFinish", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestAutoCommandFinishBean;", "getKeyNestAutoCommandFinish", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyNestBackupBatteryStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean;", "getKeyNestBackupBatteryStatus", "KeyNestBatteryDynamicStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryDynamicStatusBean;", "getKeyNestBatteryDynamicStatus", "KeyNestBatteryStaticStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryStaticStatusBean;", "getKeyNestBatteryStaticStatus", "KeyNestCabinControl", "getKeyNestCabinControl", "KeyNestCalibrateteOperate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestCalibrationOperateBean;", "getKeyNestCalibrateteOperate", "KeyNestChargeControl", "getKeyNestChargeControl", "KeyNestControlPageHeartBeat", "getKeyNestControlPageHeartBeat", "KeyNestFineDropReadyMsg", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FineDropReadyBean;", "getKeyNestFineDropReadyMsg", "KeyNestMotorDriveStateNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorDriverStatusBean;", "getKeyNestMotorDriveStateNtfy", "KeyNestMotorToZero", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorZeroBean;", "getKeyNestMotorToZero", "KeyNestRTKInfoNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkStatusNotifyBean;", "getKeyNestRTKInfoNtfy", "KeyNestReset", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestResetBean;", "getKeyNestReset", "KeyNestRtkModeMsg", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkModeCommand;", "getKeyNestRtkModeMsg", "KeyNestRtkOnOffMsg", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkSwitch;", "getKeyNestRtkOnOffMsg", "KeyNestScramControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestScramControlBean;", "getKeyNestScramControl", "KeyNestSignalCalibrate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSignalCalibrateBean;", "getKeyNestSignalCalibrate", "KeyNestStatusInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestStatusInfoBean;", "getKeyNestStatusInfo", "KeyNestSystemConfig", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemConfigBean;", "getKeyNestSystemConfig", "KeyNestSystemInfoNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemInfoBean;", "getKeyNestSystemInfoNtfy", "KeyNestSystemSelfCheck", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemSelfCheckBean;", "getKeyNestSystemSelfCheck", "KeyNestTransmitHeartBeat", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTransmitBeatBean;", "getKeyNestTransmitHeartBeat", "KeyNestTurnOnoff", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTurnOnoffBean;", "getKeyNestTurnOnoff", "KeyNestVirturalPoleStateUpload", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestVirtualPoleStatusBean;", "getKeyNestVirturalPoleStateUpload", "KeyNestWaitTimeInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestWaitTimeBean;", "getKeyNestWaitTimeInfo", "KeyNestXRodControl", "getKeyNestXRodControl", "KeyNestYRodControl", "getKeyNestYRodControl", "KeyNestZRodControl", "getKeyNestZRodControl", "KeyNestZRodReadyStatus", "getKeyNestZRodReadyStatus", "KeyRCModeSwitch", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/RcModeSwitchBean;", "getKeyRCModeSwitch", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/NestKey.class */
public final class NestKey {

    @NotNull
    public static final NestKey INSTANCE = new NestKey();

    @NotNull
    private static final ComponentType component;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Void> KeyNestCabinControl;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Void> KeyNestXRodControl;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Void> KeyNestYRodControl;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Void> KeyNestZRodControl;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Void> KeyNestChargeControl;

    @Nullable
    private static final AutelActionKeyInfo<NestResetBean, Void> KeyNestReset;

    @Nullable
    private static final AutelActionKeyInfo<NestCalibrationOperateBean, Void> KeyNestCalibrateteOperate;

    @Nullable
    private static final AutelActionKeyInfo<NestSignalCalibrateBean, Void> KeyNestSignalCalibrate;

    @Nullable
    private static final AutelActionKeyInfo<NestSystemConfigBean, Void> KeyNestSystemConfig;

    @Nullable
    private static final AutelActionKeyInfo<NestTurnOnoffBean, Void> KeyNestTurnOnoff;

    @Nullable
    private static final AutelActionKeyInfo<NestControlBean, Integer> KeyNestACControl;

    @Nullable
    private static final AutelActionKeyInfo<NestScramControlBean, Void> KeyNestScramControl;

    @Nullable
    private static final AutelActionKeyInfo<NestAutoCommandBean, Void> KeyNestAutoCommand;

    @Nullable
    private static final AutelActionKeyInfo<NestMotorZeroBean, Void> KeyNestMotorToZero;

    @Nullable
    private static final AutelActionKeyInfo<NestWaitTimeBean, Void> KeyNestWaitTimeInfo;

    @Nullable
    private static final AutelActionKeyInfo<NestVirtualPoleStatusBean, Void> KeyNestVirturalPoleStateUpload;

    @Nullable
    private static final AutelActionKeyInfo<RcModeSwitchBean, RcModeSwitchBean> KeyRCModeSwitch;

    @NotNull
    private static final AutelKeyInfo<Void> KeyNestControlPageHeartBeat;

    @Nullable
    private static final AutelKeyInfo<NestStatusInfoBean> KeyNestStatusInfo;

    @Nullable
    private static final AutelKeyInfo<NestBatteryDynamicStatusBean> KeyNestBatteryDynamicStatus;

    @Nullable
    private static final AutelKeyInfo<NestBackupBatteryStatusBean> KeyNestBackupBatteryStatus;

    @Nullable
    private static final AutelKeyInfo<NestSystemSelfCheckBean> KeyNestSystemSelfCheck;

    @Nullable
    private static final AutelKeyInfo<NestAutoCommandFinishBean> KeyNestAutoCommandFinish;

    @Nullable
    private static final AutelKeyInfo<NestTransmitBeatBean> KeyNestTransmitHeartBeat;

    @Nullable
    private static final AutelKeyInfo<Void> KeyNestZRodReadyStatus;

    @Nullable
    private static final AutelKeyInfo<NestBatteryStaticStatusBean> KeyNestBatteryStaticStatus;

    @Nullable
    private static final AutelKeyInfo<NestMotorDriverStatusBean> KeyNestMotorDriveStateNtfy;

    @Nullable
    private static final AutelKeyInfo<NestSystemInfoBean> KeyNestSystemInfoNtfy;

    @Nullable
    private static final AutelKeyInfo<NestRtkStatusNotifyBean> KeyNestRTKInfoNtfy;

    @Nullable
    private static final AutelActionKeyInfo<NestRtkSwitch, Void> KeyNestRtkOnOffMsg;

    @Nullable
    private static final AutelActionKeyInfo<NestRtkModeCommand, Void> KeyNestRtkModeMsg;

    @Nullable
    private static final AutelActionKeyInfo<FineDropReadyBean, Void> KeyNestFineDropReadyMsg;

    private NestKey() {
    }

    static {
        ComponentType componentType = ComponentType.REMOTE_CONTROLLER;
        component = componentType;
        KeyNestCabinControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestCabinControl, new NestControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestXRodControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestXRodControl, new NestControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestYRodControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestYRodControl, new NestControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestZRodControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestZRodControl, new NestControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestChargeControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestChargeControl, new NestChargeControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestReset = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestReset, new NestResetConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestCalibrateteOperate = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestCalibrationOperation, new NestCalibrationOperateConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestSignalCalibrate = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestSingleCalibration, new NestSignalCalibrationConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestSystemConfig = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestSystemConfig, new NestSystemConfigConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestTurnOnoff = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestTurnOnOff, new NestTurnOnOffConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestACControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestACControl, new NestControlConvert(), new AutelIntConvert()).canPerformAction(true);
        KeyNestScramControl = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestScramControl, new NestScramControlConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestAutoCommand = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestAutoCommand, new NestAutoCommandConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestMotorToZero = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestMotorToZero, new NestMotorZeroConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestWaitTimeInfo = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestReturnWaitTimeInfo, new NestWaitTimeConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestVirturalPoleStateUpload = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NestVirtualPoleStatusUpload, new NestVirtualPoleStatusConvert(), new AutelEmptyConvert()).setFrequencyReport(true);
        KeyRCModeSwitch = new AutelActionKeyInfo(componentType.getValue(), NestConstant.RC_MODE_SWITCH_MSG, new RcSwitchConvert(), new RcSwitchConvert()).canPerformAction(true);
        AutelKeyInfo<Void> frequencyReport = new AutelKeyInfo(componentType.getValue(), NestConstant.NEST_CONTROL_PAGE_HEARTBEAT_MSG, new AutelEmptyConvert()).setFrequencyReport(true);
        Intrinsics.checkNotNullExpressionValue(frequencyReport, "AutelKeyInfo(\n        co….setFrequencyReport(true)");
        KeyNestControlPageHeartBeat = frequencyReport;
        KeyNestStatusInfo = new AutelKeyInfo(componentType.getValue(), NestConstant.NestStatusInfo, new NestStatusInfoConvert()).canListen(true);
        KeyNestBatteryDynamicStatus = new AutelKeyInfo(componentType.getValue(), NestConstant.NestBatteryDynamicStatusInfo, new NestBatteryDynamicStatusConvert()).canListen(true);
        KeyNestBackupBatteryStatus = new AutelKeyInfo(componentType.getValue(), NestConstant.NestBackupBatteryStatus, new NestBackupBatteryStatusConvert()).canListen(true);
        KeyNestSystemSelfCheck = new AutelKeyInfo(componentType.getValue(), NestConstant.NestSystemSelfCheck, new NestSystemSelfCheckConvert()).canListen(true);
        KeyNestAutoCommandFinish = new AutelKeyInfo(componentType.getValue(), NestConstant.NestAutoCommandFinish, new NestAutoCommandFinishConvert()).canListen(true);
        KeyNestTransmitHeartBeat = new AutelKeyInfo(componentType.getValue(), NestConstant.NestTransmitHeartBeat, new NestTransmitBeatConvert()).canListen(true);
        KeyNestZRodReadyStatus = new AutelKeyInfo(componentType.getValue(), NestConstant.NestZrodReadyStatus, new AutelEmptyConvert()).canListen(true);
        KeyNestBatteryStaticStatus = new AutelKeyInfo(componentType.getValue(), NestConstant.NestBatteryStaticStatus, new NestBatteryStaticStatusConvert()).canListen(true);
        KeyNestMotorDriveStateNtfy = new AutelKeyInfo(componentType.getValue(), NestConstant.NestMotorDriverStateNtfy, new NestMotorDriverStatusConvert()).canListen(true);
        KeyNestSystemInfoNtfy = new AutelKeyInfo(componentType.getValue(), NestConstant.NEST_SYSTEM_INFO_NTFY, new NestSystemInfoConvert()).canListen(true);
        KeyNestRTKInfoNtfy = new AutelKeyInfo(componentType.getValue(), NestConstant.RTK_BASE_STATION_INFO_NTFY, new NestRTKInfoConvert()).canListen(true);
        KeyNestRtkOnOffMsg = new AutelActionKeyInfo(componentType.getValue(), NestConstant.RTK_BASE_STATION_ON_OFF_MSG, new NestRTKSwitchConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestRtkModeMsg = new AutelActionKeyInfo(componentType.getValue(), NestConstant.RTK_BASE_STATION_MODE_MSG, new NestRtkModeCommandConvert(), new AutelEmptyConvert()).canPerformAction(true);
        KeyNestFineDropReadyMsg = new AutelActionKeyInfo(componentType.getValue(), NestConstant.NEST_STATUS_INFO_NOTIFY_TO_DRONE, new NestFineDropReadyCommandConvert(), new AutelEmptyConvert()).canPerformAction(true);
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Void> getKeyNestCabinControl() {
        return KeyNestCabinControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Void> getKeyNestXRodControl() {
        return KeyNestXRodControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Void> getKeyNestYRodControl() {
        return KeyNestYRodControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Void> getKeyNestZRodControl() {
        return KeyNestZRodControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Void> getKeyNestChargeControl() {
        return KeyNestChargeControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestResetBean, Void> getKeyNestReset() {
        return KeyNestReset;
    }

    @Nullable
    public final AutelActionKeyInfo<NestCalibrationOperateBean, Void> getKeyNestCalibrateteOperate() {
        return KeyNestCalibrateteOperate;
    }

    @Nullable
    public final AutelActionKeyInfo<NestSignalCalibrateBean, Void> getKeyNestSignalCalibrate() {
        return KeyNestSignalCalibrate;
    }

    @Nullable
    public final AutelActionKeyInfo<NestSystemConfigBean, Void> getKeyNestSystemConfig() {
        return KeyNestSystemConfig;
    }

    @Nullable
    public final AutelActionKeyInfo<NestTurnOnoffBean, Void> getKeyNestTurnOnoff() {
        return KeyNestTurnOnoff;
    }

    @Nullable
    public final AutelActionKeyInfo<NestControlBean, Integer> getKeyNestACControl() {
        return KeyNestACControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestScramControlBean, Void> getKeyNestScramControl() {
        return KeyNestScramControl;
    }

    @Nullable
    public final AutelActionKeyInfo<NestAutoCommandBean, Void> getKeyNestAutoCommand() {
        return KeyNestAutoCommand;
    }

    @Nullable
    public final AutelActionKeyInfo<NestMotorZeroBean, Void> getKeyNestMotorToZero() {
        return KeyNestMotorToZero;
    }

    @Nullable
    public final AutelActionKeyInfo<NestWaitTimeBean, Void> getKeyNestWaitTimeInfo() {
        return KeyNestWaitTimeInfo;
    }

    @Nullable
    public final AutelActionKeyInfo<NestVirtualPoleStatusBean, Void> getKeyNestVirturalPoleStateUpload() {
        return KeyNestVirturalPoleStateUpload;
    }

    @Nullable
    public final AutelActionKeyInfo<RcModeSwitchBean, RcModeSwitchBean> getKeyRCModeSwitch() {
        return KeyRCModeSwitch;
    }

    @NotNull
    public final AutelKeyInfo<Void> getKeyNestControlPageHeartBeat() {
        return KeyNestControlPageHeartBeat;
    }

    @Nullable
    public final AutelKeyInfo<NestStatusInfoBean> getKeyNestStatusInfo() {
        return KeyNestStatusInfo;
    }

    @Nullable
    public final AutelKeyInfo<NestBatteryDynamicStatusBean> getKeyNestBatteryDynamicStatus() {
        return KeyNestBatteryDynamicStatus;
    }

    @Nullable
    public final AutelKeyInfo<NestBackupBatteryStatusBean> getKeyNestBackupBatteryStatus() {
        return KeyNestBackupBatteryStatus;
    }

    @Nullable
    public final AutelKeyInfo<NestSystemSelfCheckBean> getKeyNestSystemSelfCheck() {
        return KeyNestSystemSelfCheck;
    }

    @Nullable
    public final AutelKeyInfo<NestAutoCommandFinishBean> getKeyNestAutoCommandFinish() {
        return KeyNestAutoCommandFinish;
    }

    @Nullable
    public final AutelKeyInfo<NestTransmitBeatBean> getKeyNestTransmitHeartBeat() {
        return KeyNestTransmitHeartBeat;
    }

    @Nullable
    public final AutelKeyInfo<Void> getKeyNestZRodReadyStatus() {
        return KeyNestZRodReadyStatus;
    }

    @Nullable
    public final AutelKeyInfo<NestBatteryStaticStatusBean> getKeyNestBatteryStaticStatus() {
        return KeyNestBatteryStaticStatus;
    }

    @Nullable
    public final AutelKeyInfo<NestMotorDriverStatusBean> getKeyNestMotorDriveStateNtfy() {
        return KeyNestMotorDriveStateNtfy;
    }

    @Nullable
    public final AutelKeyInfo<NestSystemInfoBean> getKeyNestSystemInfoNtfy() {
        return KeyNestSystemInfoNtfy;
    }

    @Nullable
    public final AutelKeyInfo<NestRtkStatusNotifyBean> getKeyNestRTKInfoNtfy() {
        return KeyNestRTKInfoNtfy;
    }

    @Nullable
    public final AutelActionKeyInfo<NestRtkSwitch, Void> getKeyNestRtkOnOffMsg() {
        return KeyNestRtkOnOffMsg;
    }

    @Nullable
    public final AutelActionKeyInfo<NestRtkModeCommand, Void> getKeyNestRtkModeMsg() {
        return KeyNestRtkModeMsg;
    }

    @Nullable
    public final AutelActionKeyInfo<FineDropReadyBean, Void> getKeyNestFineDropReadyMsg() {
        return KeyNestFineDropReadyMsg;
    }
}
