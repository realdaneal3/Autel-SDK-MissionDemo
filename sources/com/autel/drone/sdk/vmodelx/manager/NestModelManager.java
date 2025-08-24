package com.autel.drone.sdk.vmodelx.manager;

import autel.protocol.VersionMessage;
import com.autel.base.proguard.q0;
import com.autel.base.proguard.r;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelRemoteDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IBaseDevice;
import com.autel.drone.sdk.vmodelx.interfaces.IKeyManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.FlightControlKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.NestKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.KeyTools;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.BatteryStandbyStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.BatteryStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.ChargeStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.FineDropReadyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.LedStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.MotorStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.MpuStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestAutoCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestAutoCommandFinishBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBackupBatteryStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryDynamicStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryStaticStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestCalibrationOperateBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestControlBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestMotorDriverStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestMotorInfo;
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
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.PowerStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.RcModeSwitchBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.SystemMode;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.TemperatureStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.WaterStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkModeCommand;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkStatusNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.rtk.NestRtkSwitch;
import com.autel.drone.sdk.vmodelx.nest.entity.AtmosErrorEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.AtmosStatus;
import com.autel.drone.sdk.vmodelx.nest.entity.AutelNestInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.AutoModeEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.BackupBatteryEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.BackupBatteryStatusInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.BatteryDynamicInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.BatteryEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.BatteryStatusInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.ChargeInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.ChargeModeEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.DoorStatusEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.NestDataUtil;
import com.autel.drone.sdk.vmodelx.nest.entity.PowerStatusInfo;
import com.autel.drone.sdk.vmodelx.nest.entity.RodStatusEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.SensorStatus;
import com.autel.drone.sdk.vmodelx.nest.entity.TecErrorEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.TecStatus;
import com.autel.drone.sdk.vmodelx.nest.entity.TempErrorEnum;
import com.autel.drone.sdk.vmodelx.nest.entity.TempStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018�� f2\u00020\u0001:\u0002fgB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0002J\u0006\u0010 \u001a\u00020\u0015J\u001e\u0010!\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120$J\u001e\u0010%\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010(\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010)\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010+\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u0006\u0010,\u001a\u00020\u0015J\u001e\u0010-\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010.2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010/\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u0001002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u0014\u00101\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u0002020$J\u001e\u00101\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u0001022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u00103\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u0001042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u00105\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u0001062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u00107\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u0001082\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u00109\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010:2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010;\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010<\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010=\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J(\u0010>\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0@2\b\u0010A\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010B\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020C0@2\b\u0010D\u001a\u0004\u0018\u00010EH\u0002J\u001c\u0010F\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020G2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020G0$J\u0014\u0010H\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020I0@J\u0014\u0010J\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020K0@J\u0014\u0010L\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0@J\u0014\u0010M\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020N0@J\u000e\u0010O\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020PJ\u0014\u0010Q\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0@J\u0014\u0010R\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020C0@J\u0014\u0010S\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020T0@J\u001c\u0010U\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020V2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u0014\u0010W\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020X0@J\u0014\u0010Y\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020Z0@J\u0014\u0010[\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040@J\u0014\u0010\\\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00020'0@J\u000e\u0010]\u001a\u00020\u00152\u0006\u0010^\u001a\u00020\u0006J\u001c\u0010_\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020`2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J&\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u00122\u0006\u0010c\u001a\u00020\u00122\u0006\u0010d\u001a\u00020\u00122\u0006\u0010e\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n��R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\f¨\u0006h"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager;", "", "()V", "mNestVirtualPoleStatusBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestVirtualPoleStatusBean;", "mStartUploadVirtualPole", "", "motorInfoParse", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorInfo;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "batteryDynamicInfo", "Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryDynamicInfo;", "bean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryDynamicStatusBean;", "convertT", "", "value", "endVirstualPoleStateUpload", "", "findAutoMode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AutoModeEnum;", "state", "findChargeMode", "Lcom/autel/drone/sdk/vmodelx/nest/entity/ChargeModeEnum;", "chargeMode", "getDroneKeyManager", "Lcom/autel/drone/sdk/vmodelx/interfaces/IKeyManager;", "getKeyManager", "getSwitchKeyManager", "initSystemInfoListener", "nestACControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestControlBean;", "callback", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "nestAutoCommand", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestAutoCommandBean;", "Ljava/lang/Void;", "nestCabinControl", "nestCalibrateteOperate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestCalibrationOperateBean;", "nestChargeControl", "nestControlPageHeartBeat", "nestMotorToZero", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorZeroBean;", "nestReset", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestResetBean;", "nestRetractPaddleControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestWaitTimeBean;", "nestScramControl", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestScramControlBean;", "nestSignalCalibrate", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSignalCalibrateBean;", "nestSystemConfig", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemConfigBean;", "nestTurnOnOff", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTurnOnoffBean;", "nestXRodControl", "nestYRodControl", "nestZRodControl", "parseNestBatteryDynamicStatusBean", "listener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "oldBean", "parseNestStatusInfoBean", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AutelNestInfo;", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestStatusInfoBean;", "rcModeSwitch", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/RcModeSwitchBean;", "setNestAutoCommandFinishListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestAutoCommandFinishBean;", "setNestBackupBatteryStatusListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean;", "setNestBatteryDynamicStatusListener", "setNestBatteryStaticStatusListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryStaticStatusBean;", "setNestFineDropReady", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FineDropReadyBean;", "setNestMotorDriverStatusListener", "setNestStatusInfoListener", "setNestSystemRtkInfoListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkStatusNotifyBean;", "setNestSystemRtkMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkModeCommand;", "setNestSystemSelfCheckListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemSelfCheckBean;", "setNestTransmitBeatListener", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestTransmitBeatBean;", "setNestVirtualPoleStatusListener", "setNestZRodReadyStatusListener", "startVirstualPoleStateUpload", "bStart", "switchNestSystemRtk", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/rtk/NestRtkSwitch;", "updateVirstualPoleStateData", "raiseOrDown", "turnLeftOrRightValue", "forwardOrBackwardValue", "goLeftOrRightValue", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/NestModelManager.class */
public final class NestModelManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final CoroutineScope scope;

    @NotNull
    private NestVirtualPoleStatusBean mNestVirtualPoleStatusBean;
    private boolean mStartUploadVirtualPole;

    @NotNull
    private NestMotorInfo motorInfoParse;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager$Companion;", "", "()V", "getInstance", "Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/NestModelManager$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NestModelManager getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/manager/NestModelManager;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/NestModelManager$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final NestModelManager instance = new NestModelManager(null);

        private Holder() {
        }

        @NotNull
        public final NestModelManager getInstance() {
            return instance;
        }
    }

    @Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
    @DebugMetadata(f = "NestModelManager.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.NestModelManager$startVirstualPoleStateUpload$2")
    /* renamed from: com.autel.drone.sdk.vmodelx.manager.NestModelManager$startVirstualPoleStateUpload$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/NestModelManager$startVirstualPoleStateUpload$2.class */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestVirturalPoleStateUpload());
            Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestVirturalPoleStateUpload)");
            IKeyManager keyManager = NestModelManager.this.getKeyManager();
            if (keyManager != null) {
                keyManager.setFrequencyReport(actionKeyCreateKey, NestModelManager.this.mNestVirtualPoleStatusBean);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NestModelManager.this.new AnonymousClass2(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private NestModelManager() {
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.mNestVirtualPoleStatusBean = new NestVirtualPoleStatusBean(0, 0, 0, 0, 0, 0, 0, 127, null);
        DeviceManager.Companion.getDeviceManager().createSwitchModeDevice();
        this.motorInfoParse = new NestMotorInfo(null, 0, false, null, 0, false, null, 0, false, null, 0, false, 0, 0, 0, 0, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, -1, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IKeyManager getKeyManager() {
        IAutelRemoteDevice firstRemoteDevice = DeviceManager.Companion.getDeviceManager().getFirstRemoteDevice();
        if (firstRemoteDevice == null) {
            return null;
        }
        return firstRemoteDevice.getKeyManager();
    }

    private final IKeyManager getSwitchKeyManager() {
        IBaseDevice switchModeDevice = DeviceManager.Companion.getDeviceManager().getSwitchModeDevice();
        if (switchModeDevice == null) {
            return null;
        }
        return switchModeDevice.getKeyManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseNestStatusInfoBean(CommonCallbacks.KeyListener<AutelNestInfo> keyListener, NestStatusInfoBean nestStatusInfoBean) {
        PowerStatus power;
        AutelNestInfo autelNestInfo = new AutelNestInfo(null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        PowerStatusInfo powerStatusInfo = new PowerStatusInfo(null, null, null, null, null, null, null, null, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
        Short shValueOf = (nestStatusInfoBean == null || (power = nestStatusInfoBean.getPower()) == null) ? null : Short.valueOf((short) power.getErr_code());
        Intrinsics.checkNotNull(shValueOf);
        short sShortValue = shValueOf.shortValue();
        int iA = r.a(sShortValue, 0);
        int iA2 = r.a(sShortValue, 1);
        NestDataUtil.Companion companion = NestDataUtil.Companion;
        powerStatusInfo.setMotorBoardError(Boolean.valueOf(companion.getInstance().isError(iA)));
        powerStatusInfo.setImageTransPowerError(Boolean.valueOf(companion.getInstance().isError(iA2)));
        PowerStatus power2 = nestStatusInfoBean.getPower();
        Intrinsics.checkNotNull(power2);
        byte status = (byte) power2.getStatus();
        powerStatusInfo.setUpsPower(Boolean.valueOf(companion.getInstance().isError(r.a(status, 0))));
        powerStatusInfo.getAirPowerA();
        companion.getInstance().isError(r.a(status, 1));
        powerStatusInfo.getMotorPower();
        companion.getInstance().isError(r.a(status, 2));
        powerStatusInfo.getImageTransPower();
        companion.getInstance().isError(r.a(status, 3));
        powerStatusInfo.getFanPowerA();
        companion.getInstance().isError(r.a(status, 4));
        powerStatusInfo.getFanPowerB();
        companion.getInstance().isError(r.a(status, 5));
        powerStatusInfo.getFanPowerC();
        companion.getInstance().isError(r.a(status, 6));
        powerStatusInfo.getAirPowerB();
        companion.getInstance().isError(r.a(status, 7));
        autelNestInfo.setPowerStatusInfo(powerStatusInfo);
        BatteryStatusInfo batteryStatusInfo = new BatteryStatusInfo(null, null, null, null, 15, null);
        NestDataUtil companion2 = companion.getInstance();
        BatteryStatus uav = nestStatusInfoBean.getUav();
        Integer numValueOf = uav == null ? null : Integer.valueOf(uav.getErr_code());
        Intrinsics.checkNotNull(numValueOf);
        batteryStatusInfo.setCommunicationFail(Boolean.valueOf(companion2.isError(numValueOf.intValue())));
        BatteryStatus uav2 = nestStatusInfoBean.getUav();
        Integer numValueOf2 = uav2 == null ? null : Integer.valueOf(uav2.getPos_status());
        Intrinsics.checkNotNull(numValueOf2);
        batteryStatusInfo.setBatPosState(Boolean.valueOf(numValueOf2.intValue() == 1));
        BatteryStatus uav3 = nestStatusInfoBean.getUav();
        batteryStatusInfo.setBatPowerState(Boolean.valueOf(uav3 != null && uav3.getPower_status() == 1));
        BatteryEnum.Companion companion3 = BatteryEnum.Companion;
        BatteryStatus uav4 = nestStatusInfoBean.getUav();
        Integer numValueOf3 = uav4 == null ? null : Integer.valueOf(uav4.getCharge_status());
        Intrinsics.checkNotNull(numValueOf3);
        batteryStatusInfo.setBatChargingSta(companion3.findEnum(numValueOf3.intValue()));
        autelNestInfo.setBatteryStatusInfo(batteryStatusInfo);
        ChargeInfo chargeInfo = new ChargeInfo();
        ChargeStatus chg0 = nestStatusInfoBean.getChg0();
        Short shValueOf2 = chg0 == null ? null : Short.valueOf((short) chg0.getErr_code());
        Intrinsics.checkNotNull(shValueOf2);
        short sShortValue2 = shValueOf2.shortValue();
        chargeInfo.setChargeErrorA(companion.getInstance().isError(sShortValue2));
        chargeInfo.setChargeOpeningPos(companion.getInstance().isError(r.a(sShortValue2, 7)));
        chargeInfo.setI2CError(companion.getInstance().isError(r.a(sShortValue2, 0)));
        chargeInfo.setInitFail(companion.getInstance().isError(r.a(sShortValue2, 1)));
        ChargeStatus chg02 = nestStatusInfoBean.getChg0();
        Short shValueOf3 = chg02 == null ? null : Short.valueOf((short) chg02.getStatus());
        Intrinsics.checkNotNull(shValueOf3);
        shValueOf3.shortValue();
        ChargeStatus chg03 = nestStatusInfoBean.getChg0();
        Integer numValueOf4 = chg03 == null ? null : Integer.valueOf(chg03.getIbus_limit());
        Intrinsics.checkNotNull(numValueOf4);
        chargeInfo.setBusLimit(numValueOf4.intValue());
        ChargeStatus chg04 = nestStatusInfoBean.getChg0();
        Integer numValueOf5 = chg04 == null ? null : Integer.valueOf(chg04.getIbat_limit());
        Intrinsics.checkNotNull(numValueOf5);
        chargeInfo.setBatLimit(numValueOf5.intValue());
        ChargeStatus chg05 = nestStatusInfoBean.getChg0();
        Integer numValueOf6 = chg05 == null ? null : Integer.valueOf(chg05.getVbus());
        Intrinsics.checkNotNull(numValueOf6);
        chargeInfo.setvBus(numValueOf6.intValue());
        ChargeStatus chg06 = nestStatusInfoBean.getChg0();
        Integer numValueOf7 = chg06 == null ? null : Integer.valueOf(chg06.getVbat());
        Intrinsics.checkNotNull(numValueOf7);
        chargeInfo.setvBat(numValueOf7.intValue());
        ChargeStatus chg07 = nestStatusInfoBean.getChg0();
        Integer numValueOf8 = chg07 == null ? null : Integer.valueOf(chg07.getIbus());
        Intrinsics.checkNotNull(numValueOf8);
        chargeInfo.setiBus(numValueOf8.intValue());
        ChargeStatus chg08 = nestStatusInfoBean.getChg0();
        Integer numValueOf9 = chg08 == null ? null : Integer.valueOf(chg08.getIbat());
        Intrinsics.checkNotNull(numValueOf9);
        chargeInfo.setiBat(numValueOf9.intValue());
        autelNestInfo.setChargeInfoA(chargeInfo);
        ChargeInfo chargeInfo2 = new ChargeInfo();
        ChargeStatus chg1 = nestStatusInfoBean.getChg1();
        Short shValueOf4 = chg1 == null ? null : Short.valueOf((short) chg1.getErr_code());
        Intrinsics.checkNotNull(shValueOf4);
        short sShortValue3 = shValueOf4.shortValue();
        chargeInfo.setChargeErrorB(companion.getInstance().isError(sShortValue3));
        chargeInfo2.setChargeOpeningPos(companion.getInstance().isError(r.a(sShortValue3, 7)));
        chargeInfo2.setI2CError(companion.getInstance().isError(r.a(sShortValue3, 0)));
        chargeInfo2.setInitFail(companion.getInstance().isError(r.a(sShortValue3, 1)));
        ChargeStatus chg12 = nestStatusInfoBean.getChg1();
        Short shValueOf5 = chg12 == null ? null : Short.valueOf((short) chg12.getStatus());
        Intrinsics.checkNotNull(shValueOf5);
        shValueOf5.shortValue();
        ChargeStatus chg13 = nestStatusInfoBean.getChg1();
        Integer numValueOf10 = chg13 == null ? null : Integer.valueOf(chg13.getIbus_limit());
        Intrinsics.checkNotNull(numValueOf10);
        chargeInfo2.setBusLimit(numValueOf10.intValue());
        ChargeStatus chg14 = nestStatusInfoBean.getChg1();
        Integer numValueOf11 = chg14 == null ? null : Integer.valueOf(chg14.getIbat_limit());
        Intrinsics.checkNotNull(numValueOf11);
        chargeInfo2.setBatLimit(numValueOf11.intValue());
        ChargeStatus chg15 = nestStatusInfoBean.getChg1();
        Integer numValueOf12 = chg15 == null ? null : Integer.valueOf(chg15.getVbus());
        Intrinsics.checkNotNull(numValueOf12);
        chargeInfo2.setvBus(numValueOf12.intValue());
        ChargeStatus chg16 = nestStatusInfoBean.getChg1();
        Integer numValueOf13 = chg16 == null ? null : Integer.valueOf(chg16.getVbus());
        Intrinsics.checkNotNull(numValueOf13);
        chargeInfo2.setvBat(numValueOf13.intValue());
        ChargeStatus chg17 = nestStatusInfoBean.getChg1();
        Integer numValueOf14 = chg17 == null ? null : Integer.valueOf(chg17.getVbus());
        Intrinsics.checkNotNull(numValueOf14);
        chargeInfo2.setiBus(numValueOf14.intValue());
        ChargeStatus chg18 = nestStatusInfoBean.getChg1();
        Integer numValueOf15 = chg18 == null ? null : Integer.valueOf(chg18.getVbus());
        Intrinsics.checkNotNull(numValueOf15);
        chargeInfo2.setiBat(numValueOf15.intValue());
        autelNestInfo.setChargeInfoB(chargeInfo2);
        BackupBatteryStatusInfo backupBatteryStatusInfo = new BackupBatteryStatusInfo();
        BackupBatteryEnum.Companion companion4 = BackupBatteryEnum.Companion;
        BatteryStandbyStatus bat_stby = nestStatusInfoBean.getBat_stby();
        Integer numValueOf16 = bat_stby == null ? null : Integer.valueOf(bat_stby.getErr_code());
        Intrinsics.checkNotNull(numValueOf16);
        backupBatteryStatusInfo.setBackupBatteryState(companion4.findEnum(numValueOf16.intValue()));
        autelNestInfo.setBackupBatteryStatus(backupBatteryStatusInfo);
        MotorStatus motor = nestStatusInfoBean.getMotor();
        Short shValueOf6 = motor == null ? null : Short.valueOf((short) motor.getErr_code());
        Intrinsics.checkNotNull(shValueOf6);
        short sShortValue4 = shValueOf6.shortValue();
        autelNestInfo.setMotorPowerWarning(Boolean.valueOf(companion.getInstance().isError(r.a(sShortValue4, 1))));
        autelNestInfo.setZBarLeftFrontWarning(Boolean.valueOf(companion.getInstance().isError(r.a(sShortValue4, 3))));
        autelNestInfo.setZBarLeftBackWarning(Boolean.valueOf(companion.getInstance().isError(r.a(sShortValue4, 4))));
        autelNestInfo.setZBarRightFrontWarning(Boolean.valueOf(companion.getInstance().isError(r.a(sShortValue4, 5))));
        autelNestInfo.setZBarRightBackWarning(Boolean.valueOf(companion.getInstance().isError(r.a(sShortValue4, 6))));
        autelNestInfo.setMotorCode(sShortValue4);
        TempStatus tempStatus = new TempStatus();
        TempErrorEnum.Companion companion5 = TempErrorEnum.Companion;
        TemperatureStatus temp0 = nestStatusInfoBean.getTemp0();
        Integer numValueOf17 = temp0 == null ? null : Integer.valueOf(temp0.getErr_code());
        Intrinsics.checkNotNull(numValueOf17);
        tempStatus.setErrCode(companion5.findEnum(numValueOf17.intValue()));
        TemperatureStatus temp02 = nestStatusInfoBean.getTemp0();
        Integer numValueOf18 = temp02 == null ? null : Integer.valueOf(temp02.getTemperature());
        Intrinsics.checkNotNull(numValueOf18);
        tempStatus.setTemp(numValueOf18.intValue());
        TemperatureStatus temp03 = nestStatusInfoBean.getTemp0();
        Integer numValueOf19 = temp03 == null ? null : Integer.valueOf(temp03.getHumidity());
        Intrinsics.checkNotNull(numValueOf19);
        tempStatus.setHumididy(numValueOf19.intValue());
        TemperatureStatus temp04 = nestStatusInfoBean.getTemp0();
        Integer numValueOf20 = temp04 == null ? null : Integer.valueOf(temp04.getSurface_temperature());
        Intrinsics.checkNotNull(numValueOf20);
        tempStatus.setSurfaceTemp(numValueOf20.intValue());
        autelNestInfo.setInTempStatus(tempStatus);
        TempStatus tempStatus2 = new TempStatus();
        TemperatureStatus temp1 = nestStatusInfoBean.getTemp1();
        Integer numValueOf21 = temp1 == null ? null : Integer.valueOf(temp1.getErr_code());
        Intrinsics.checkNotNull(numValueOf21);
        tempStatus2.setErrCode(companion5.findEnum(numValueOf21.intValue()));
        TemperatureStatus temp12 = nestStatusInfoBean.getTemp1();
        Integer numValueOf22 = temp12 == null ? null : Integer.valueOf(temp12.getTemperature());
        Intrinsics.checkNotNull(numValueOf22);
        tempStatus2.setTemp(numValueOf22.intValue());
        TemperatureStatus temp13 = nestStatusInfoBean.getTemp1();
        Integer numValueOf23 = temp13 == null ? null : Integer.valueOf(temp13.getHumidity());
        Intrinsics.checkNotNull(numValueOf23);
        tempStatus2.setHumididy(numValueOf23.intValue());
        TemperatureStatus temp14 = nestStatusInfoBean.getTemp1();
        Integer numValueOf24 = temp14 == null ? null : Integer.valueOf(temp14.getSurface_temperature());
        Intrinsics.checkNotNull(numValueOf24);
        tempStatus2.setSurfaceTemp(numValueOf24.intValue());
        autelNestInfo.setOutTempStatus(tempStatus2);
        AtmosStatus atmosStatus = new AtmosStatus();
        AtmosErrorEnum.Companion companion6 = AtmosErrorEnum.Companion;
        com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.AtmosStatus atmos = nestStatusInfoBean.getAtmos();
        Integer numValueOf25 = atmos == null ? null : Integer.valueOf(atmos.getErr_code());
        Intrinsics.checkNotNull(numValueOf25);
        atmosStatus.setErrCode(companion6.findEnum(numValueOf25.intValue()));
        Float fValueOf = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getPressure());
        Intrinsics.checkNotNull(fValueOf);
        atmosStatus.setPressure(fValueOf.floatValue());
        Float fValueOf2 = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getTemperature());
        Intrinsics.checkNotNull(fValueOf2);
        atmosStatus.setTemp(fValueOf2.floatValue());
        Float fValueOf3 = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getHumidity());
        Intrinsics.checkNotNull(fValueOf3);
        atmosStatus.setHumidity(fValueOf3.floatValue());
        Float fValueOf4 = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getWind_speed());
        Intrinsics.checkNotNull(fValueOf4);
        atmosStatus.setWindSpeed(fValueOf4.floatValue());
        Float fValueOf5 = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getWind_dir());
        Intrinsics.checkNotNull(fValueOf5);
        atmosStatus.setWindDir(fValueOf5.floatValue());
        Float fValueOf6 = nestStatusInfoBean.getAtmos() == null ? null : Float.valueOf(r0.getRainfall());
        Intrinsics.checkNotNull(fValueOf6);
        atmosStatus.setRainfall(fValueOf6.floatValue());
        autelNestInfo.setAtmosStatus(atmosStatus);
        SensorStatus sensorStatus = new SensorStatus(null, null, 3, null);
        NestDataUtil companion7 = companion.getInstance();
        MpuStatus mpu = nestStatusInfoBean.getMpu();
        Integer numValueOf26 = mpu == null ? null : Integer.valueOf(mpu.getErr_code());
        Intrinsics.checkNotNull(numValueOf26);
        sensorStatus.setCommunicationFail(Boolean.valueOf(companion7.isError(numValueOf26.intValue())));
        NestDataUtil companion8 = companion.getInstance();
        MpuStatus mpu2 = nestStatusInfoBean.getMpu();
        Integer numValueOf27 = mpu2 == null ? null : Integer.valueOf(mpu2.getAlarm_flag());
        Intrinsics.checkNotNull(numValueOf27);
        sensorStatus.setAlarmFlag(Boolean.valueOf(companion8.isError(numValueOf27.intValue())));
        autelNestInfo.setMpuStatus(sensorStatus);
        SensorStatus sensorStatus2 = new SensorStatus(null, null, 3, null);
        NestDataUtil companion9 = companion.getInstance();
        WaterStatus water = nestStatusInfoBean.getWater();
        Integer numValueOf28 = water == null ? null : Integer.valueOf(water.getErr_code());
        Intrinsics.checkNotNull(numValueOf28);
        sensorStatus2.setCommunicationFail(Boolean.valueOf(companion9.isError(numValueOf28.intValue())));
        NestDataUtil companion10 = companion.getInstance();
        WaterStatus water2 = nestStatusInfoBean.getWater();
        Integer numValueOf29 = water2 == null ? null : Integer.valueOf(water2.getAlarm_flag());
        Intrinsics.checkNotNull(numValueOf29);
        sensorStatus2.setAlarmFlag(Boolean.valueOf(companion10.isError(numValueOf29.intValue())));
        autelNestInfo.setWaterStatus(sensorStatus2);
        TecStatus tecStatus = new TecStatus();
        com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.TecStatus tec = nestStatusInfoBean.getTec();
        if (tec != null) {
            int err_code = tec.getErr_code();
            tecStatus.setErrCode(TecErrorEnum.Companion.findEnum(err_code));
            tecStatus.setAcStatusA(companion.getInstance().isOpen(r.a(err_code, 8)));
            tecStatus.setAcStatusB(companion.getInstance().isOpen(r.a(err_code, 9)));
            tecStatus.setAcWarningA(companion.getInstance().isError(r.a(err_code, 10)));
            tecStatus.setAcWarningB(companion.getInstance().isError(r.a(err_code, 11)));
            autelNestInfo.setTecStatus(tecStatus);
            Unit unit = Unit.INSTANCE;
        }
        NestDataUtil companion11 = companion.getInstance();
        LedStatus led = nestStatusInfoBean.getLed();
        Integer numValueOf30 = led == null ? null : Integer.valueOf(led.getLand_led());
        Intrinsics.checkNotNull(numValueOf30);
        autelNestInfo.setLedStatus(Boolean.valueOf(companion11.isOpen(numValueOf30.intValue())));
        SystemMode sys_mode = nestStatusInfoBean.getSys_mode();
        Integer numValueOf31 = sys_mode == null ? null : Integer.valueOf(sys_mode.getAuto_mode());
        Intrinsics.checkNotNull(numValueOf31);
        autelNestInfo.setAutoMode(findAutoMode(numValueOf31.intValue()));
        Unit unit2 = Unit.INSTANCE;
        SystemMode sys_mode2 = nestStatusInfoBean.getSys_mode();
        Integer numValueOf32 = sys_mode2 == null ? null : Integer.valueOf(sys_mode2.getChg_mode());
        Intrinsics.checkNotNull(numValueOf32);
        autelNestInfo.setChargeMode(findChargeMode(numValueOf32.intValue()));
        Unit unit3 = Unit.INSTANCE;
        keyListener.onValueChange(autelNestInfo, autelNestInfo);
    }

    private final AutoModeEnum findAutoMode(int i) {
        AutoModeEnum[] autoModeEnumArrValues = AutoModeEnum.values();
        int i2 = 0;
        int length = autoModeEnumArrValues.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = i2;
                int i4 = i3 + 1;
                if (autoModeEnumArrValues[i3].getState() == i) {
                    return autoModeEnumArrValues[i2];
                }
                if (i4 > length) {
                    break;
                }
                i2 = i4;
            }
        }
        return AutoModeEnum.NORMAL;
    }

    private final ChargeModeEnum findChargeMode(int i) {
        ChargeModeEnum[] chargeModeEnumArrValues = ChargeModeEnum.values();
        int i2 = 0;
        int length = chargeModeEnumArrValues.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = i2;
                int i4 = i3 + 1;
                if (chargeModeEnumArrValues[i3].getState() == i) {
                    return chargeModeEnumArrValues[i2];
                }
                if (i4 > length) {
                    break;
                }
                i2 = i4;
            }
        }
        return ChargeModeEnum.INIT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseNestBatteryDynamicStatusBean(CommonCallbacks.KeyListener<BatteryDynamicInfo> keyListener, NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean, NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean2) {
        keyListener.onValueChange(nestBatteryDynamicStatusBean == null ? null : batteryDynamicInfo(nestBatteryDynamicStatusBean), batteryDynamicInfo(nestBatteryDynamicStatusBean2));
    }

    private final BatteryDynamicInfo batteryDynamicInfo(NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean) {
        BatteryDynamicInfo batteryDynamicInfo = new BatteryDynamicInfo();
        Integer numValueOf = nestBatteryDynamicStatusBean == null ? null : Integer.valueOf(nestBatteryDynamicStatusBean.getStatus());
        Intrinsics.checkNotNull(numValueOf);
        batteryDynamicInfo.setStatus(numValueOf.intValue());
        batteryDynamicInfo.setSafeStatus(nestBatteryDynamicStatusBean.getSafe_status());
        batteryDynamicInfo.setVoltage(nestBatteryDynamicStatusBean.getVoltage());
        batteryDynamicInfo.setCurrent(nestBatteryDynamicStatusBean.getCurrent());
        batteryDynamicInfo.setRemainCap(nestBatteryDynamicStatusBean.getRemain_cap());
        batteryDynamicInfo.setFullCap(nestBatteryDynamicStatusBean.getFull_cap());
        batteryDynamicInfo.setTemperature(nestBatteryDynamicStatusBean.getTemperature());
        batteryDynamicInfo.setRsoc(nestBatteryDynamicStatusBean.getRsoc());
        batteryDynamicInfo.setCellNum(nestBatteryDynamicStatusBean.getCell_num());
        batteryDynamicInfo.setRemainTime(nestBatteryDynamicStatusBean.getRemain_time());
        return batteryDynamicInfo;
    }

    public /* synthetic */ NestModelManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final CoroutineScope getScope() {
        return this.scope;
    }

    @Nullable
    public final IKeyManager getDroneKeyManager() {
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getDeviceManager().getFirstDroneDevice();
        if (firstDroneDevice == null) {
            return null;
        }
        return firstDroneDevice.getKeyManager();
    }

    public final int convertT(int i) {
        return ((i * 1330) / 200) + 1024;
    }

    public final void updateVirstualPoleStateData(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && i3 != 0 && i4 != 0) {
            q0.a aVar = q0.a.a;
            q0.a.b.getClass();
        }
        this.mNestVirtualPoleStatusBean.setRightHorizontalValue(convertT(i4));
        this.mNestVirtualPoleStatusBean.setRightVerticalValue(convertT(i3));
        this.mNestVirtualPoleStatusBean.setLeftHorizontalValue(convertT(i2));
        this.mNestVirtualPoleStatusBean.setLeftVerticalValue(convertT(i));
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestVirturalPoleStateUpload());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestVirturalPoleStateUpload)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.setFrequencyReport(actionKeyCreateKey, this.mNestVirtualPoleStatusBean);
    }

    public final void startVirstualPoleStateUpload(boolean z) {
        this.mStartUploadVirtualPole = z;
        BuildersKt.launch$default(this.scope, new NestModelManager$startVirstualPoleStateUpload$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null);
    }

    public final void endVirstualPoleStateUpload() {
        this.mStartUploadVirtualPole = false;
    }

    public final void nestCabinControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestCabinControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestCabinControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestXRodControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestXRodControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestXRodControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestYRodControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestYRodControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestYRodControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestZRodControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestZRodControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestZRodControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestChargeControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestChargeControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestChargeControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestReset(@Nullable NestResetBean nestResetBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestReset());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestReset)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestResetBean, completionCallbackWithParam);
    }

    public final void nestCalibrateteOperate(@Nullable NestCalibrationOperateBean nestCalibrationOperateBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestCalibrateteOperate());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestCalibrateteOperate)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestCalibrationOperateBean, completionCallbackWithParam);
    }

    public final void nestSignalCalibrate(@Nullable NestSignalCalibrateBean nestSignalCalibrateBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestSignalCalibrate());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestSignalCalibrate)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestSignalCalibrateBean, completionCallbackWithParam);
    }

    public final void nestSystemConfig(@Nullable NestSystemConfigBean nestSystemConfigBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestSystemConfig());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestSystemConfig)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestSystemConfigBean, completionCallbackWithParam);
    }

    public final void nestTurnOnOff(@Nullable NestTurnOnoffBean nestTurnOnoffBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestTurnOnoff());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestTurnOnoff)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestTurnOnoffBean, completionCallbackWithParam);
    }

    public final void nestACControl(@Nullable NestControlBean nestControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Integer> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestACControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestACControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction2(actionKeyCreateKey, nestControlBean, completionCallbackWithParam);
    }

    public final void nestScramControl(@Nullable NestScramControlBean nestScramControlBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestScramControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestScramControl)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestScramControlBean, completionCallbackWithParam);
    }

    public final void nestAutoCommand(@Nullable NestAutoCommandBean nestAutoCommandBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestAutoCommand());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestAutoCommand)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestAutoCommandBean, completionCallbackWithParam);
    }

    public final void nestMotorToZero(@Nullable NestMotorZeroBean nestMotorZeroBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestMotorToZero());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestMotorToZero)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestMotorZeroBean, completionCallbackWithParam);
    }

    public final void setNestVirtualPoleStatusListener(@NotNull CommonCallbacks.KeyListener<NestVirtualPoleStatusBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestVirturalPoleStateUpload());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestVirturalPoleStateUpload)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(actionKeyCreateKey, keyListener);
    }

    public final void nestRetractPaddleControl(@NotNull CommonCallbacks.CompletionCallbackWithParam<NestWaitTimeBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) FlightControlKey.INSTANCE.getKeyNestRetractPaddleControl());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(FlightControlK…NestRetractPaddleControl)");
        IAutelDroneDevice firstDroneDevice = DeviceManager.Companion.getDeviceManager().getFirstDroneDevice();
        IKeyManager keyManager = firstDroneDevice == null ? null : firstDroneDevice.getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, null, completionCallbackWithParam);
    }

    public final void nestRetractPaddleControl(@Nullable NestWaitTimeBean nestWaitTimeBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestWaitTimeInfo());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestWaitTimeInfo)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestWaitTimeBean, completionCallbackWithParam);
    }

    public final void rcModeSwitch(@NotNull RcModeSwitchBean rcModeSwitchBean, @NotNull CommonCallbacks.CompletionCallbackWithParam<RcModeSwitchBean> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(rcModeSwitchBean, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        SDKLog.d("TAG", "rcModeSwitch" + rcModeSwitchBean);
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyRCModeSwitch());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyRCModeSwitch)");
        IKeyManager switchKeyManager = getSwitchKeyManager();
        if (switchKeyManager == null) {
            return;
        }
        switchKeyManager.performAction(actionKeyCreateKey, rcModeSwitchBean, completionCallbackWithParam);
    }

    public final void nestControlPageHeartBeat() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestControlPageHeartBeat());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestControlPageHeartBeat)");
        IKeyManager switchKeyManager = getSwitchKeyManager();
        if (switchKeyManager == null) {
            return;
        }
        switchKeyManager.setFrequencyReport(autelKeyCreateKey, null);
    }

    public final void setNestStatusInfoListener(@NotNull final CommonCallbacks.KeyListener<AutelNestInfo> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestStatusInfo());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestStatusInfo)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<NestStatusInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.NestModelManager.setNestStatusInfoListener.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable NestStatusInfoBean nestStatusInfoBean, @NotNull NestStatusInfoBean nestStatusInfoBean2) {
                Intrinsics.checkNotNullParameter(nestStatusInfoBean2, "newValue");
                NestModelManager.this.parseNestStatusInfoBean(keyListener, nestStatusInfoBean2);
            }
        });
    }

    public final void setNestBatteryDynamicStatusListener(@NotNull final CommonCallbacks.KeyListener<BatteryDynamicInfo> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestBatteryDynamicStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestBatteryDynamicStatus)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<NestBatteryDynamicStatusBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.NestModelManager.setNestBatteryDynamicStatusListener.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean, @NotNull NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean2) {
                Intrinsics.checkNotNullParameter(nestBatteryDynamicStatusBean2, "bean");
                NestModelManager.this.parseNestBatteryDynamicStatusBean(keyListener, nestBatteryDynamicStatusBean, nestBatteryDynamicStatusBean2);
            }
        });
    }

    public final void setNestBackupBatteryStatusListener(@NotNull CommonCallbacks.KeyListener<NestBackupBatteryStatusBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestBackupBatteryStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestBackupBatteryStatus)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestSystemSelfCheckListener(@NotNull CommonCallbacks.KeyListener<NestSystemSelfCheckBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestSystemSelfCheck());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestSystemSelfCheck)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestAutoCommandFinishListener(@NotNull CommonCallbacks.KeyListener<NestAutoCommandFinishBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestAutoCommandFinish());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestAutoCommandFinish)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestTransmitBeatListener(@NotNull CommonCallbacks.KeyListener<NestTransmitBeatBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestTransmitHeartBeat());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestTransmitHeartBeat)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestZRodReadyStatusListener(@NotNull CommonCallbacks.KeyListener<Void> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestZRodReadyStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestZRodReadyStatus)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestBatteryStaticStatusListener(@NotNull CommonCallbacks.KeyListener<NestBatteryStaticStatusBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestBatteryStaticStatus());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestBatteryStaticStatus)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void initSystemInfoListener() {
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestSystemInfoNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestSystemInfoNtfy)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<NestSystemInfoBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.NestModelManager.initSystemInfoListener.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable NestSystemInfoBean nestSystemInfoBean, @NotNull NestSystemInfoBean nestSystemInfoBean2) {
                Intrinsics.checkNotNullParameter(nestSystemInfoBean2, "newValue");
                SDKLog.d("initSystemInfoListener", "SystemInfoListener:" + nestSystemInfoBean2);
            }
        });
    }

    public final void setNestSystemRtkInfoListener(@NotNull CommonCallbacks.KeyListener<NestRtkStatusNotifyBean> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestRTKInfoNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestRTKInfoNtfy)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, keyListener);
    }

    public final void setNestSystemRtkMode(@NotNull NestRtkModeCommand nestRtkModeCommand, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(nestRtkModeCommand, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestRtkModeMsg());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestRtkModeMsg)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestRtkModeCommand, completionCallbackWithParam);
    }

    public final void setNestFineDropReady(@NotNull FineDropReadyBean fineDropReadyBean) {
        Intrinsics.checkNotNullParameter(fineDropReadyBean, "bean");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestFineDropReadyMsg());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestFineDropReadyMsg)");
        IKeyManager droneKeyManager = getDroneKeyManager();
        if (droneKeyManager == null) {
            return;
        }
        droneKeyManager.performAction(actionKeyCreateKey, fineDropReadyBean, null);
    }

    public final void switchNestSystemRtk(@NotNull NestRtkSwitch nestRtkSwitch, @NotNull CommonCallbacks.CompletionCallbackWithParam<Void> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(nestRtkSwitch, "bean");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        AutelKey.ActionKey actionKeyCreateKey = KeyTools.createKey((AutelActionKeyInfo) NestKey.INSTANCE.getKeyNestRtkOnOffMsg());
        Intrinsics.checkNotNullExpressionValue(actionKeyCreateKey, "createKey(NestKey.KeyNestRtkOnOffMsg)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.performAction(actionKeyCreateKey, nestRtkSwitch, completionCallbackWithParam);
    }

    public final void setNestMotorDriverStatusListener(@NotNull final CommonCallbacks.KeyListener<NestMotorInfo> keyListener) {
        Intrinsics.checkNotNullParameter(keyListener, "listener");
        AutelKey autelKeyCreateKey = KeyTools.createKey(NestKey.INSTANCE.getKeyNestMotorDriveStateNtfy());
        Intrinsics.checkNotNullExpressionValue(autelKeyCreateKey, "createKey(NestKey.KeyNestMotorDriveStateNtfy)");
        IKeyManager keyManager = getKeyManager();
        if (keyManager == null) {
            return;
        }
        keyManager.listen(autelKeyCreateKey, new CommonCallbacks.KeyListener<NestMotorDriverStatusBean>() { // from class: com.autel.drone.sdk.vmodelx.manager.NestModelManager.setNestMotorDriverStatusListener.1
            @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks.KeyListener
            public void onValueChange(@Nullable NestMotorDriverStatusBean nestMotorDriverStatusBean, @NotNull NestMotorDriverStatusBean nestMotorDriverStatusBean2) {
                Intrinsics.checkNotNullParameter(nestMotorDriverStatusBean2, "newValue");
                NestMotorInfo nestMotorInfo = this.motorInfoParse;
                byte door_status = (byte) nestMotorDriverStatusBean2.getDoor_status();
                nestMotorInfo.setCabinStatus(DoorStatusEnum.Companion.findEnum((byte) (door_status & 7)));
                nestMotorInfo.setDoorPause(r.a(door_status, 3) == 1);
                nestMotorInfo.setCabinScram(r.a(door_status, 4) == 1);
                nestMotorInfo.setCabinStall(r.a(door_status, 5) == 1);
                nestMotorInfo.setCabinDefault(r.a(door_status, 7) == 1);
                nestMotorInfo.setCabinAngle(nestMotorDriverStatusBean2.getDoor_angle());
                nestMotorInfo.setCabinLimitCode(nestMotorDriverStatusBean2.getDoor_limit_sw_status());
                nestMotorInfo.setCabinLimit(nestMotorDriverStatusBean2.getDoor_limit_sw_status() == 1);
                byte xbar_status = (byte) nestMotorDriverStatusBean2.getXbar_status();
                byte b = (byte) (xbar_status & 7);
                RodStatusEnum.Companion companion = RodStatusEnum.Companion;
                nestMotorInfo.setXBarStatus(companion.findEnum(b));
                nestMotorInfo.setXBarAngle(nestMotorDriverStatusBean2.getXbar_angle());
                nestMotorInfo.setXBarLimitCode(nestMotorDriverStatusBean2.getXbar_limit_sw_status());
                nestMotorInfo.setXBarLimit(nestMotorDriverStatusBean2.getXbar_limit_sw_status() == 1);
                nestMotorInfo.setXBarPause(r.a(xbar_status, 3) == 1);
                nestMotorInfo.setXBarScram(r.a(xbar_status, 4) == 1);
                nestMotorInfo.setXBarStall(r.a(xbar_status, 5) == 1);
                nestMotorInfo.setXBarDefault(r.a(xbar_status, 7) == 1);
                byte ybar_status = (byte) nestMotorDriverStatusBean2.getYbar_status();
                nestMotorInfo.setYBarStatus(companion.findEnum((byte) (ybar_status & 7)));
                nestMotorInfo.setYBarAngle(nestMotorDriverStatusBean2.getYbar_angle());
                nestMotorInfo.setYBarLimitCode(nestMotorDriverStatusBean2.getYbar_limit_sw_status());
                nestMotorInfo.setYBarLimit(nestMotorDriverStatusBean2.getYbar_limit_sw_status() == 1);
                nestMotorInfo.setYBarPause(r.a(ybar_status, 3) == 1);
                nestMotorInfo.setYBarScram(r.a(ybar_status, 4) == 1);
                nestMotorInfo.setYBarStall(r.a(ybar_status, 5) == 1);
                nestMotorInfo.setYBarDefault(r.a(ybar_status, 7) == 1);
                byte zbar_status = (byte) nestMotorDriverStatusBean2.getZbar_status();
                nestMotorInfo.setZBarStatus(companion.findEnum((byte) (zbar_status & 7)));
                nestMotorInfo.setZBarAngle(nestMotorDriverStatusBean2.getZbar_angle());
                nestMotorInfo.setZBarLimitCode(nestMotorDriverStatusBean2.getZbar_limit_sw_status());
                nestMotorInfo.setZBarLimit(nestMotorDriverStatusBean2.getZbar_limit_sw_status() == 1);
                nestMotorInfo.setZBarPause(r.a(zbar_status, 3) == 1);
                nestMotorInfo.setZBarScram(r.a(zbar_status, 4) == 1);
                nestMotorInfo.setZBarStall(r.a(zbar_status, 5) == 1);
                nestMotorInfo.setZBarDefault(r.a(zbar_status, 7) == 1);
                keyListener.onValueChange(this.motorInfoParse, this.motorInfoParse);
            }
        });
    }
}
