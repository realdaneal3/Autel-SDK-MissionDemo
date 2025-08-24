package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.RTKAuthInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.RTKAuthInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.RTKCoordinateConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flightparam.RTKSignalConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.AutelRtkReportConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.AutelRtkRtcmDataConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.NestRtkStatusInfoConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.RtkCommandConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.RtkGpggaInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.RtkWorkModeCommandConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.NestRtkStatusInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkGpggaInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkRtcmDataBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkWorkModeCommandBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKCoordinateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKSignalEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��n\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n��\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\rR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\n¢\u0006\b\n��\u001a\u0004\b\"\u0010\rR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b$\u0010\bR\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n��R\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b)\u0010\b¨\u0006*"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/RtkPropertKey;", "", "()V", "KeyGetRTKAuthInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Ljava/lang/Void;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/RTKAuthInfo;", "getKeyGetRTKAuthInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyRTKBaseStationInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/NestRtkStatusInfo;", "getKeyRTKBaseStationInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyRTKBaseStationMessageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkCommandBean;", "getKeyRTKBaseStationMessageType", "KeyRTKCoordinateSystem", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKCoordinateEnum;", "getKeyRTKCoordinateSystem", "KeyRTKGppgaInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkGpggaInfoBean;", "getKeyRTKGppgaInfo", "KeyRTKLocationEnable", "", "getKeyRTKLocationEnable", "KeyRTKRtcmSent", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkRtcmDataBean;", "getKeyRTKRtcmSent", "KeyRTKSignalType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/enums/RTKSignalEnum;", "getKeyRTKSignalType", "KeyRtkReportInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean;", "getKeyRtkReportInfo", "KeySetRTKAuthInfo", "getKeySetRTKAuthInfo", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "keyBaseStationMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkWorkModeCommandBean;", "getKeyBaseStationMode", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/RtkPropertKey.class */
public final class RtkPropertKey {

    @NotNull
    public static final RtkPropertKey INSTANCE = new RtkPropertKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelActionKeyInfo<Void, RTKAuthInfo> KeyGetRTKAuthInfo;

    @NotNull
    private static final AutelActionKeyInfo<RTKAuthInfo, Void> KeySetRTKAuthInfo;

    @NotNull
    private static final AutelKeyInfo<RtkReportBean> KeyRtkReportInfo;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyRTKLocationEnable;

    @NotNull
    private static final AutelKeyInfo<RTKSignalEnum> KeyRTKSignalType;

    @NotNull
    private static final AutelKeyInfo<RTKCoordinateEnum> KeyRTKCoordinateSystem;

    @NotNull
    private static final AutelKeyInfo<NestRtkStatusInfo> KeyRTKBaseStationInfo;

    @NotNull
    private static final AutelActionKeyInfo<RtkCommandBean, Void> KeyRTKBaseStationMessageType;

    @NotNull
    private static final AutelActionKeyInfo<RtkRtcmDataBean, Void> KeyRTKRtcmSent;

    @NotNull
    private static final AutelActionKeyInfo<RtkWorkModeCommandBean, Void> keyBaseStationMode;

    @NotNull
    private static final AutelKeyInfo<RtkGpggaInfoBean> KeyRTKGppgaInfo;

    private RtkPropertKey() {
    }

    static {
        ComponentType componentType = ComponentType.RtkProxy;
        component = componentType;
        AutelActionKeyInfo<Void, RTKAuthInfo> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_GET_RTK_AUTH_INFO_MSG, new AutelEmptyConvert(), new RTKAuthInfoConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyGetRTKAuthInfo = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<RTKAuthInfo, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_SET_RTK_AUTH_INFO_MSG, new RTKAuthInfoConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySetRTKAuthInfo = autelActionKeyInfoCanPerformAction2;
        AutelKeyInfo<RtkReportBean> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_RTK_DRONE_RTK_INFO_NTFY, new AutelRtkReportConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyRtkReportInfo = autelKeyInfoCanListen;
        KeyRTKLocationEnable = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_RTK_LOCATION_ENABLE_MSG, new AutelBooleanConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyRTKSignalType = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_RTK_SIGNAl_TYPE_MSG, new RTKSignalConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyRTKCoordinateSystem = d.a(new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.FCS_RTK_COORDINATE_SYSTEM_MSG, new RTKCoordinateConverter()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        AutelKeyInfo<NestRtkStatusInfo> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.RTK_BASE_STATION_INFO_NTFY, new NestRtkStatusInfoConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyRTKBaseStationInfo = autelKeyInfoCanListen2;
        AutelActionKeyInfo<RtkCommandBean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.RTK_BASE_STATION_ON_OFF_MSG, new RtkCommandConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRTKBaseStationMessageType = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<RtkRtcmDataBean, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.RTK_BASE_STATION_RTCM_DATA_NTFY, new AutelRtkRtcmDataConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyRTKRtcmSent = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<RtkWorkModeCommandBean, Void> autelActionKeyInfoCanSet = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.RTK_BASE_STATION_MODE_MSG, new RtkWorkModeCommandConverter(), new AutelEmptyConvert()).canGet(true).canSet(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanSet, "AutelActionKeyInfo(\n    …canGet(true).canSet(true)");
        keyBaseStationMode = autelActionKeyInfoCanSet;
        AutelKeyInfo<RtkGpggaInfoBean> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.DRONE_RTK_GPGGA_INFO_NTFY, new RtkGpggaInfoConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyRTKGppgaInfo = autelKeyInfoCanListen3;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, RTKAuthInfo> getKeyGetRTKAuthInfo() {
        return KeyGetRTKAuthInfo;
    }

    @NotNull
    public final AutelActionKeyInfo<RTKAuthInfo, Void> getKeySetRTKAuthInfo() {
        return KeySetRTKAuthInfo;
    }

    @NotNull
    public final AutelKeyInfo<RtkReportBean> getKeyRtkReportInfo() {
        return KeyRtkReportInfo;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyRTKLocationEnable() {
        return KeyRTKLocationEnable;
    }

    @NotNull
    public final AutelKeyInfo<RTKSignalEnum> getKeyRTKSignalType() {
        return KeyRTKSignalType;
    }

    @NotNull
    public final AutelKeyInfo<RTKCoordinateEnum> getKeyRTKCoordinateSystem() {
        return KeyRTKCoordinateSystem;
    }

    @NotNull
    public final AutelKeyInfo<NestRtkStatusInfo> getKeyRTKBaseStationInfo() {
        return KeyRTKBaseStationInfo;
    }

    @NotNull
    public final AutelActionKeyInfo<RtkCommandBean, Void> getKeyRTKBaseStationMessageType() {
        return KeyRTKBaseStationMessageType;
    }

    @NotNull
    public final AutelActionKeyInfo<RtkRtcmDataBean, Void> getKeyRTKRtcmSent() {
        return KeyRTKRtcmSent;
    }

    @NotNull
    public final AutelActionKeyInfo<RtkWorkModeCommandBean, Void> getKeyBaseStationMode() {
        return keyBaseStationMode;
    }

    @NotNull
    public final AutelKeyInfo<RtkGpggaInfoBean> getKeyRTKGppgaInfo() {
        return KeyRTKGppgaInfo;
    }
}
