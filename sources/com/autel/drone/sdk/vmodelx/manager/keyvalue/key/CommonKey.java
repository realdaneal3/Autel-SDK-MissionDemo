package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelStringConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.CalibrationCommandConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.CalibrationEventConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.CalibrationScheduleConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.CleanNoFlyZoneConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.DeviceTempConnectConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.DroneAllLedStatusConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.DroneEventConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.DroneLedStatusConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.DroneUTCTimeSyncConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.RCBandInfoTypeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.RCHardwareButtonInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.RCHardwareStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.RemoteStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.RockerCalibrationStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemInitDataConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemProfileInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.SystemTimeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.WarningAtomConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.WarningInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationEventBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.CalibrationScheduleBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DeviceTempConnectBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneAllLedStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneLedStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneUTCTimeSyncBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneVersionItemBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.EventInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.RCBandInfoTypeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.RockerCalibrationStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.SystemTimeInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.WarningAtom;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.CleanNoFlyZoneEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.DroneSystemStateHFNtfyConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.FlightControlStateLFConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.FlightControlWarningStateConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.WorkStatusInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateHFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneWarningStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.FlightControlStatusInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.SystemInfoData;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.HardwareButtonInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.RCHardwareStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean.RCStateNtfyBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��â\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\r¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\u0010R\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\r¢\u0006\b\n��\u001a\u0004\b%\u0010\u0010R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\r¢\u0006\b\n��\u001a\u0004\b(\u0010\u0010R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\r¢\u0006\b\n��\u001a\u0004\b+\u0010\u0010R\u001d\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\r¢\u0006\b\n��\u001a\u0004\b/\u0010\u0010R\u001d\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0-0\r¢\u0006\b\n��\u001a\u0004\b1\u0010\u0010R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\r¢\u0006\b\n��\u001a\u0004\b4\u0010\u0010R\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002060\r¢\u0006\b\n��\u001a\u0004\b7\u0010\u0010R#\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0\u0004¢\u0006\b\n��\u001a\u0004\b9\u0010\bR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n��\u001a\u0004\b;\u0010\u0010R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\b\n��\u001a\u0004\b=\u0010\u0010R\u001d\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020?0\u0004¢\u0006\b\n��\u001a\u0004\b@\u0010\bR\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\r¢\u0006\b\n��\u001a\u0004\bC\u0010\u0010R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\r¢\u0006\b\n��\u001a\u0004\bF\u0010\u0010R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\r¢\u0006\b\n��\u001a\u0004\bI\u0010\u0010R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\r¢\u0006\b\n��\u001a\u0004\bL\u0010\u0010R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\r¢\u0006\b\n��\u001a\u0004\bO\u0010\u0010R\u001d\u0010P\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\bR\u0010\bR\u000e\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0002\n��R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\r¢\u0006\b\n��\u001a\u0004\bW\u0010\u0010R\u001d\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020Y0\u0004¢\u0006\b\n��\u001a\u0004\bZ\u0010\b¨\u0006["}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/CommonKey;", "", "()V", "KeyControlLed", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneLedStatusBean;", "Ljava/lang/Void;", "getKeyControlLed", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyDroneCalibrationCommand", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationCommandBean;", "getKeyDroneCalibrationCommand", "KeyDroneCalibrationEventNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationEventBean;", "getKeyDroneCalibrationEventNtfy", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyDroneCalibrationScheduleNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/CalibrationScheduleBean;", "getKeyDroneCalibrationScheduleNtfy", "KeyDroneCleanNoflyZone", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CleanNoFlyZoneEnum;", "getKeyDroneCleanNoflyZone", "KeyDroneControlNightNavigationLed", "", "getKeyDroneControlNightNavigationLed", "KeyDroneEventNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/EventInfoBean;", "getKeyDroneEventNtfy", "KeyDroneRuntimeWarning", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/WarningAtom;", "getKeyDroneRuntimeWarning", "KeyDroneSetCountryCode", "", "getKeyDroneSetCountryCode", "KeyDroneSystemStatusLFNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;", "getKeyDroneSystemStatusLFNtfy", "KeyDroneTempConnectNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DeviceTempConnectBean;", "getKeyDroneTempConnectNtfy", "KeyDroneUtcTimeSyncNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneUTCTimeSyncBean;", "getKeyDroneUtcTimeSyncNtfy", "KeyDroneVersionNtfy", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneVersionItemBean;", "getKeyDroneVersionNtfy", "KeyDroneWarning", "getKeyDroneWarning", "KeyDroneWarningMFNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;", "getKeyDroneWarningMFNtfy", "KeyDroneWorkStatusInfoReport", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;", "getKeyDroneWorkStatusInfoReport", "KeyGetDroneDevicesInfo", "getKeyGetDroneDevicesInfo", "KeyHeartBeatApp", "getKeyHeartBeatApp", "KeyHeartBeatPhone", "getKeyHeartBeatPhone", "KeyQueryLedStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneAllLedStatusBean;", "getKeyQueryLedStatus", "KeyRCBandInfoTypeNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RCBandInfoTypeBean;", "getKeyRCBandInfoTypeNtfy", "KeyRCHardwareInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/HardwareButtonInfoBean;", "getKeyRCHardwareInfo", "KeyRCHardwareState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean;", "getKeyRCHardwareState", "KeyRCRockerCalibrationState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RockerCalibrationStateNtfyBean;", "getKeyRCRockerCalibrationState", "KeyRCState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCStateNtfyBean;", "getKeyRCState", "KeySetSystemDataTime", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/SystemTimeInfoBean;", "getKeySetSystemDataTime", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "keyDroneSystemStatusHFNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;", "getKeyDroneSystemStatusHFNtfy", "keyGetSystemInitData", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;", "getKeyGetSystemInitData", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/CommonKey.class */
public final class CommonKey {

    @NotNull
    public static final CommonKey INSTANCE = new CommonKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<Void> KeyHeartBeatPhone;

    @NotNull
    private static final AutelKeyInfo<Void> KeyHeartBeatApp;

    @NotNull
    private static final AutelActionKeyInfo<SystemTimeInfoBean, Void> KeySetSystemDataTime;

    @NotNull
    private static final AutelActionKeyInfo<Void, SystemInfoData> keyGetSystemInitData;

    @NotNull
    private static final AutelActionKeyInfo<Void, List<DroneVersionItemBean>> KeyGetDroneDevicesInfo;

    @NotNull
    private static final AutelKeyInfo<DroneSystemStateHFNtfyBean> keyDroneSystemStatusHFNtfy;

    @NotNull
    private static final AutelKeyInfo<DroneSystemStateLFNtfyBean> KeyDroneSystemStatusLFNtfy;

    @NotNull
    private static final AutelKeyInfo<FlightControlStatusInfo> KeyDroneWorkStatusInfoReport;

    @NotNull
    private static final AutelKeyInfo<DroneWarningStateNtfyBean> KeyDroneWarningMFNtfy;

    @NotNull
    private static final AutelKeyInfo<RCHardwareStateNtfyBean> KeyRCHardwareState;

    @NotNull
    private static final AutelKeyInfo<HardwareButtonInfoBean> KeyRCHardwareInfo;

    @NotNull
    private static final AutelKeyInfo<RCStateNtfyBean> KeyRCState;

    @NotNull
    private static final AutelKeyInfo<RockerCalibrationStateNtfyBean> KeyRCRockerCalibrationState;

    @NotNull
    private static final AutelActionKeyInfo<DroneLedStatusBean, Void> KeyControlLed;

    @NotNull
    private static final AutelActionKeyInfo<Void, DroneAllLedStatusBean> KeyQueryLedStatus;

    @NotNull
    private static final AutelActionKeyInfo<CalibrationCommandBean, Void> KeyDroneCalibrationCommand;

    @NotNull
    private static final AutelKeyInfo<CalibrationEventBean> KeyDroneCalibrationEventNtfy;

    @NotNull
    private static final AutelKeyInfo<CalibrationScheduleBean> KeyDroneCalibrationScheduleNtfy;

    @NotNull
    private static final AutelActionKeyInfo<Boolean, Void> KeyDroneControlNightNavigationLed;

    @NotNull
    private static final AutelKeyInfo<List<DroneVersionItemBean>> KeyDroneVersionNtfy;

    @NotNull
    private static final AutelKeyInfo<EventInfoBean> KeyDroneEventNtfy;

    @NotNull
    private static final AutelKeyInfo<DeviceTempConnectBean> KeyDroneTempConnectNtfy;

    @NotNull
    private static final AutelKeyInfo<DroneUTCTimeSyncBean> KeyDroneUtcTimeSyncNtfy;

    @NotNull
    private static final AutelActionKeyInfo<String, Void> KeyDroneSetCountryCode;

    @NotNull
    private static final AutelKeyInfo<RCBandInfoTypeBean> KeyRCBandInfoTypeNtfy;

    @NotNull
    private static final AutelActionKeyInfo<CleanNoFlyZoneEnum, Void> KeyDroneCleanNoflyZone;

    @NotNull
    private static final AutelKeyInfo<List<WarningAtom>> KeyDroneWarning;

    @NotNull
    private static final AutelKeyInfo<WarningAtom> KeyDroneRuntimeWarning;

    private CommonKey() {
    }

    static {
        ComponentType componentType = ComponentType.COMMON;
        component = componentType;
        AutelKeyInfo<Void> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.LISTENER_HEARTBEAT_PHONE, new AutelEmptyConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyHeartBeatPhone = autelKeyInfoCanListen;
        AutelKeyInfo<Void> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.LISTENER_HEARTBEAT_APP, new AutelEmptyConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyHeartBeatApp = autelKeyInfoCanListen2;
        AutelActionKeyInfo<SystemTimeInfoBean, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.SET_SYSTEM_DATA_TIME_MSG, new SystemTimeConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetSystemDataTime = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, SystemInfoData> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.GET_SYSTEM_INIT_DATA_MSG, new AutelEmptyConvert(), new SystemInitDataConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(//获取系… ).canPerformAction(true)");
        keyGetSystemInitData = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<Void, List<DroneVersionItemBean>> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.GET_DRONE_DEVICES_INFO_MSG, new AutelEmptyConvert(), new SystemProfileInfoConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyGetDroneDevicesInfo = autelActionKeyInfoCanPerformAction3;
        AutelKeyInfo<DroneSystemStateHFNtfyBean> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_SYSTEM_STATUS_HF_NTFY, new DroneSystemStateHFNtfyConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        keyDroneSystemStatusHFNtfy = autelKeyInfoCanListen3;
        AutelKeyInfo<DroneSystemStateLFNtfyBean> autelKeyInfoCanListen4 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_SYSTEM_STATUS_LF_NTFY, new FlightControlStateLFConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen4, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneSystemStatusLFNtfy = autelKeyInfoCanListen4;
        AutelKeyInfo<FlightControlStatusInfo> autelKeyInfoCanListen5 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_WORK_STATUS_INFO_NTFY, new WorkStatusInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen5, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneWorkStatusInfoReport = autelKeyInfoCanListen5;
        AutelKeyInfo<DroneWarningStateNtfyBean> autelKeyInfoCanListen6 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_WARNING_MF_NTFY, new FlightControlWarningStateConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen6, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneWarningMFNtfy = autelKeyInfoCanListen6;
        ComponentType componentType2 = ComponentType.REMOTE_CONTROLLER;
        AutelKeyInfo<RCHardwareStateNtfyBean> autelKeyInfoCanListen7 = new AutelKeyInfo(componentType2.getValue(), MessageTypeConstant.RC_HARDWARE_STATE_NTFY, new RCHardwareStateConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen7, "AutelKeyInfo(\n        Co…t()\n    ).canListen(true)");
        KeyRCHardwareState = autelKeyInfoCanListen7;
        AutelKeyInfo<HardwareButtonInfoBean> autelKeyInfoCanListen8 = new AutelKeyInfo(componentType2.getValue(), MessageTypeConstant.RC_HARDWARE_BUTTON_INFO_NTFY, new RCHardwareButtonInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen8, "AutelKeyInfo(\n        Co…t()\n    ).canListen(true)");
        KeyRCHardwareInfo = autelKeyInfoCanListen8;
        AutelKeyInfo<RCStateNtfyBean> autelKeyInfoCanListen9 = new AutelKeyInfo(componentType2.getValue(), MessageTypeConstant.RC_STATE_NTFY, new RemoteStateConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen9, "AutelKeyInfo(\n        Co…t()\n    ).canListen(true)");
        KeyRCState = autelKeyInfoCanListen9;
        AutelKeyInfo<RockerCalibrationStateNtfyBean> autelKeyInfoCanListen10 = new AutelKeyInfo(componentType2.getValue(), MessageTypeConstant.RC_ROCKER_CALIBRATION_STATE_NTFY, new RockerCalibrationStateConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen10, "AutelKeyInfo(\n        Co…t()\n    ).canListen(true)");
        KeyRCRockerCalibrationState = autelKeyInfoCanListen10;
        AutelActionKeyInfo<DroneLedStatusBean, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CONTROL_LED_MSG, new DroneLedStatusConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyControlLed = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Void, DroneAllLedStatusBean> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_QUERY_LED_STATUS_MSG, new AutelEmptyConvert(), new DroneAllLedStatusConverter()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyQueryLedStatus = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<CalibrationCommandBean, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CALIBRATION_COMMAND_MSG, new CalibrationCommandConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyDroneCalibrationCommand = autelActionKeyInfoCanPerformAction6;
        AutelKeyInfo<CalibrationEventBean> autelKeyInfoCanListen11 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CALIBRATION_EVENT_NTFY, new CalibrationEventConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen11, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyDroneCalibrationEventNtfy = autelKeyInfoCanListen11;
        AutelKeyInfo<CalibrationScheduleBean> autelKeyInfoCanListen12 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CALIBRATION_SCHEDULE_NTFY, new CalibrationScheduleConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen12, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyDroneCalibrationScheduleNtfy = autelKeyInfoCanListen12;
        AutelActionKeyInfo<Boolean, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CONTROL_NIGHT_NAVIGATION_LED_MSG, new AutelIntToBoolConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyDroneControlNightNavigationLed = autelActionKeyInfoCanPerformAction7;
        AutelKeyInfo<List<DroneVersionItemBean>> autelKeyInfoCanListen13 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_VERSION_NTFY, new SystemProfileInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen13, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyDroneVersionNtfy = autelKeyInfoCanListen13;
        AutelKeyInfo<EventInfoBean> autelKeyInfoCanListen14 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_EVENT_NTFY, new DroneEventConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen14, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneEventNtfy = autelKeyInfoCanListen14;
        AutelKeyInfo<DeviceTempConnectBean> autelKeyInfoCanListen15 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_TEMP_CONNECT_NTFY, new DeviceTempConnectConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen15, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneTempConnectNtfy = autelKeyInfoCanListen15;
        AutelKeyInfo<DroneUTCTimeSyncBean> autelKeyInfoCanListen16 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_UTC_TIME_SYNC_NTFY, new DroneUTCTimeSyncConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen16, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyDroneUtcTimeSyncNtfy = autelKeyInfoCanListen16;
        AutelActionKeyInfo<String, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_SET_COUNTRY_CODE_MSG, new AutelStringConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyDroneSetCountryCode = autelActionKeyInfoCanPerformAction8;
        AutelKeyInfo<RCBandInfoTypeBean> autelKeyInfoCanListen17 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.RC_BAND_INFO_TYPE_NTFY, new RCBandInfoTypeConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen17, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyRCBandInfoTypeNtfy = autelKeyInfoCanListen17;
        AutelActionKeyInfo<CleanNoFlyZoneEnum, Void> autelActionKeyInfoCanPerformAction9 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_CLEAN_NOFLY_ZONE_COMMAND_MSG, new CleanNoFlyZoneConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction9, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyDroneCleanNoflyZone = autelActionKeyInfoCanPerformAction9;
        AutelKeyInfo<List<WarningAtom>> autelKeyInfoCanListen18 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_WARNING_NTFY, new WarningInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen18, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyDroneWarning = autelKeyInfoCanListen18;
        AutelKeyInfo<WarningAtom> autelKeyInfoCanListen19 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_RUNTIME_WARNING_NTFY, new WarningAtomConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen19, "AutelKeyInfo(\n        co…(),\n    ).canListen(true)");
        KeyDroneRuntimeWarning = autelKeyInfoCanListen19;
    }

    @NotNull
    public final AutelKeyInfo<Void> getKeyHeartBeatPhone() {
        return KeyHeartBeatPhone;
    }

    @NotNull
    public final AutelKeyInfo<Void> getKeyHeartBeatApp() {
        return KeyHeartBeatApp;
    }

    @NotNull
    public final AutelActionKeyInfo<SystemTimeInfoBean, Void> getKeySetSystemDataTime() {
        return KeySetSystemDataTime;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, SystemInfoData> getKeyGetSystemInitData() {
        return keyGetSystemInitData;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, List<DroneVersionItemBean>> getKeyGetDroneDevicesInfo() {
        return KeyGetDroneDevicesInfo;
    }

    @NotNull
    public final AutelKeyInfo<DroneSystemStateHFNtfyBean> getKeyDroneSystemStatusHFNtfy() {
        return keyDroneSystemStatusHFNtfy;
    }

    @NotNull
    public final AutelKeyInfo<DroneSystemStateLFNtfyBean> getKeyDroneSystemStatusLFNtfy() {
        return KeyDroneSystemStatusLFNtfy;
    }

    @NotNull
    public final AutelKeyInfo<FlightControlStatusInfo> getKeyDroneWorkStatusInfoReport() {
        return KeyDroneWorkStatusInfoReport;
    }

    @NotNull
    public final AutelKeyInfo<DroneWarningStateNtfyBean> getKeyDroneWarningMFNtfy() {
        return KeyDroneWarningMFNtfy;
    }

    @NotNull
    public final AutelKeyInfo<RCHardwareStateNtfyBean> getKeyRCHardwareState() {
        return KeyRCHardwareState;
    }

    @NotNull
    public final AutelKeyInfo<HardwareButtonInfoBean> getKeyRCHardwareInfo() {
        return KeyRCHardwareInfo;
    }

    @NotNull
    public final AutelKeyInfo<RCStateNtfyBean> getKeyRCState() {
        return KeyRCState;
    }

    @NotNull
    public final AutelKeyInfo<RockerCalibrationStateNtfyBean> getKeyRCRockerCalibrationState() {
        return KeyRCRockerCalibrationState;
    }

    @NotNull
    public final AutelActionKeyInfo<DroneLedStatusBean, Void> getKeyControlLed() {
        return KeyControlLed;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, DroneAllLedStatusBean> getKeyQueryLedStatus() {
        return KeyQueryLedStatus;
    }

    @NotNull
    public final AutelActionKeyInfo<CalibrationCommandBean, Void> getKeyDroneCalibrationCommand() {
        return KeyDroneCalibrationCommand;
    }

    @NotNull
    public final AutelKeyInfo<CalibrationEventBean> getKeyDroneCalibrationEventNtfy() {
        return KeyDroneCalibrationEventNtfy;
    }

    @NotNull
    public final AutelKeyInfo<CalibrationScheduleBean> getKeyDroneCalibrationScheduleNtfy() {
        return KeyDroneCalibrationScheduleNtfy;
    }

    @NotNull
    public final AutelActionKeyInfo<Boolean, Void> getKeyDroneControlNightNavigationLed() {
        return KeyDroneControlNightNavigationLed;
    }

    @NotNull
    public final AutelKeyInfo<List<DroneVersionItemBean>> getKeyDroneVersionNtfy() {
        return KeyDroneVersionNtfy;
    }

    @NotNull
    public final AutelKeyInfo<EventInfoBean> getKeyDroneEventNtfy() {
        return KeyDroneEventNtfy;
    }

    @NotNull
    public final AutelKeyInfo<DeviceTempConnectBean> getKeyDroneTempConnectNtfy() {
        return KeyDroneTempConnectNtfy;
    }

    @NotNull
    public final AutelKeyInfo<DroneUTCTimeSyncBean> getKeyDroneUtcTimeSyncNtfy() {
        return KeyDroneUtcTimeSyncNtfy;
    }

    @NotNull
    public final AutelActionKeyInfo<String, Void> getKeyDroneSetCountryCode() {
        return KeyDroneSetCountryCode;
    }

    @NotNull
    public final AutelKeyInfo<RCBandInfoTypeBean> getKeyRCBandInfoTypeNtfy() {
        return KeyRCBandInfoTypeNtfy;
    }

    @NotNull
    public final AutelActionKeyInfo<CleanNoFlyZoneEnum, Void> getKeyDroneCleanNoflyZone() {
        return KeyDroneCleanNoflyZone;
    }

    @NotNull
    public final AutelKeyInfo<List<WarningAtom>> getKeyDroneWarning() {
        return KeyDroneWarning;
    }

    @NotNull
    public final AutelKeyInfo<WarningAtom> getKeyDroneRuntimeWarning() {
        return KeyDroneRuntimeWarning;
    }
}
