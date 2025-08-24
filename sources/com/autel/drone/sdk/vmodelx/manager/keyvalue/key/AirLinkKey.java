package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.d;
import com.autel.drone.sdk.pbprotocol.constants.ALinkConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkBandModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkDynamicAdjustConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkFccCeModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkHighSpeedConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkMatchCostTimeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkMatchingStatusConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkSignalStrengthConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.AirLinkTransmissionModeConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.SplitScreenInfoConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.AirLinkSignalStrengthBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.AirlinkMatchCostTimeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean.GimbalTransmissionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.AirLinkBandModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.AirLinkMatchStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.DynamicAdjustEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.FccCeModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.HighSpeedEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.VideoTransMissionModeEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��z\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0007R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u0007R#\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b!\u0010\u001aR\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b$\u0010\u001aR\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b&\u0010\u001aR\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020#0\u0018¢\u0006\b\n��\u001a\u0004\b(\u0010\u001aR\u001d\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b*\u0010\u001aR\u001d\u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b-\u0010\u001aR\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\b\n��\u001a\u0004\b0\u0010\u001aR\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n��¨\u00063"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/AirLinkKey;", "", "()V", "KeyALinkBandMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkBandModeEnum;", "getKeyALinkBandMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyALinkConnectConfirm", "Ljava/lang/Void;", "getKeyALinkConnectConfirm", "KeyALinkFccCeMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/FccCeModeEnum;", "getKeyALinkFccCeMode", "KeyALinkMatchCostTime", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/AirlinkMatchCostTimeBean;", "getKeyALinkMatchCostTime", "KeyALinkMatchingStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkMatchStatusEnum;", "getKeyALinkMatchingStatus", "KeyALinkSignalStrength", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/AirLinkSignalStrengthBean;", "getKeyALinkSignalStrength", "KeyALinkStartMatching", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "getKeyALinkStartMatching", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyALinkTransmissionMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/VideoTransMissionModeEnum;", "getKeyALinkTransmissionMode", "KeyAirlinkAppSplitScreenInfo", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/GimbalTransmissionBean;", "getKeyAirlinkAppSplitScreenInfo", "KeyAirlinkControlHighSpeed", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum;", "getKeyAirlinkControlHighSpeed", "KeyAirlinkEnterSilenceMode", "getKeyAirlinkEnterSilenceMode", "KeyAirlinkGetHighSpeed", "getKeyAirlinkGetHighSpeed", "KeyAirlinkResetMatchFlag", "getKeyAirlinkResetMatchFlag", "KeyAirlinkSetDebugBandmode", "", "getKeyAirlinkSetDebugBandmode", "KeyAirlinkSetDebugDynamicAdjust", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/DynamicAdjustEnum;", "getKeyAirlinkSetDebugDynamicAdjust", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/AirLinkKey.class */
public final class AirLinkKey {

    @NotNull
    public static final AirLinkKey INSTANCE = new AirLinkKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<AirLinkBandModeEnum> KeyALinkBandMode;

    @NotNull
    private static final AutelKeyInfo<VideoTransMissionModeEnum> KeyALinkTransmissionMode;

    @NotNull
    private static final AutelKeyInfo<FccCeModeEnum> KeyALinkFccCeMode;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyALinkStartMatching;

    @NotNull
    private static final AutelKeyInfo<AirLinkMatchStatusEnum> KeyALinkMatchingStatus;

    @NotNull
    private static final AutelKeyInfo<AirlinkMatchCostTimeBean> KeyALinkMatchCostTime;

    @NotNull
    private static final AutelKeyInfo<AirLinkSignalStrengthBean> KeyALinkSignalStrength;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyAirlinkResetMatchFlag;

    @NotNull
    private static final AutelKeyInfo<Void> KeyALinkConnectConfirm;

    @NotNull
    private static final AutelActionKeyInfo<HighSpeedEnum, Void> KeyAirlinkControlHighSpeed;

    @NotNull
    private static final AutelActionKeyInfo<Void, HighSpeedEnum> KeyAirlinkGetHighSpeed;

    @NotNull
    private static final AutelActionKeyInfo<Integer, Void> KeyAirlinkSetDebugBandmode;

    @NotNull
    private static final AutelActionKeyInfo<DynamicAdjustEnum, Void> KeyAirlinkSetDebugDynamicAdjust;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyAirlinkEnterSilenceMode;

    @NotNull
    private static final AutelActionKeyInfo<List<GimbalTransmissionBean>, Void> KeyAirlinkAppSplitScreenInfo;

    private AirLinkKey() {
    }

    static {
        ComponentType componentType = ComponentType.ALINK;
        component = componentType;
        KeyALinkBandMode = d.a(new AutelKeyInfo(componentType.getValue(), ALinkConstant.AirLinkBandMode, new AirLinkBandModeConvert()), true, true, "AutelKeyInfo(\n        co…canGet(true).canSet(true)");
        KeyALinkTransmissionMode = d.a(new AutelKeyInfo(componentType.getValue(), ALinkConstant.AirLinkTransmissionMode, new AirLinkTransmissionModeConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        KeyALinkFccCeMode = d.a(new AutelKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_FCC_CE_MODE_MSG, new AirLinkFccCeModeConvert()), true, true, "AutelKeyInfo(\n          …canGet(true).canSet(true)");
        ComponentType componentType2 = ComponentType.REMOTE_CONTROLLER;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType2.getValue(), ALinkConstant.AirLinkStartMatching, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyALinkStartMatching = autelActionKeyInfoCanPerformAction;
        AutelKeyInfo<AirLinkMatchStatusEnum> autelKeyInfoCanListen = new AutelKeyInfo(componentType2.getValue(), ALinkConstant.AirLinkMatchingStatus, new AirLinkMatchingStatusConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyALinkMatchingStatus = autelKeyInfoCanListen;
        AutelKeyInfo<AirlinkMatchCostTimeBean> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType2.getValue(), ALinkConstant.AIRLINK_MATCH_COST_TIME_NTFY, new AirLinkMatchCostTimeConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyALinkMatchCostTime = autelKeyInfoCanListen2;
        AutelKeyInfo<AirLinkSignalStrengthBean> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType2.getValue(), ALinkConstant.AIRLINK_SIGNAL_STRENGTH_NTFY, new AirLinkSignalStrengthConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyALinkSignalStrength = autelKeyInfoCanListen3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AirlinkResetMatchFlag, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkResetMatchFlag = autelActionKeyInfoCanPerformAction2;
        AutelKeyInfo<Void> autelKeyInfoCanListen4 = new AutelKeyInfo(componentType.getValue(), ALinkConstant.ALRLINK_CONNECT_CONFIRM_NTFY, new AutelEmptyConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen4, "AutelKeyInfo(\n          …        ).canListen(true)");
        KeyALinkConnectConfirm = autelKeyInfoCanListen4;
        AutelActionKeyInfo<HighSpeedEnum, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_CONTROL_HIGH_SPEED_MSG, new AirLinkHighSpeedConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkControlHighSpeed = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Void, HighSpeedEnum> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_GET_HIGH_SPEED_MSG, new AutelEmptyConvert(), new AirLinkHighSpeedConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkGetHighSpeed = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Integer, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_SET_DEBUG_BANDMODE_MSG, new AutelIntConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkSetDebugBandmode = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<DynamicAdjustEnum, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_SET_DEBUG_DYNAMIC_ADJUST_MSG, new AirLinkDynamicAdjustConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkSetDebugDynamicAdjust = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_ENTER_SILENCE_MODE_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkEnterSilenceMode = autelActionKeyInfoCanPerformAction7;
        AutelActionKeyInfo<List<GimbalTransmissionBean>, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(componentType.getValue(), ALinkConstant.AIRLINK_APP_SPLIT_SCREEN_INFO_MSG, new SplitScreenInfoConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyAirlinkAppSplitScreenInfo = autelActionKeyInfoCanPerformAction8;
    }

    @NotNull
    public final AutelKeyInfo<AirLinkBandModeEnum> getKeyALinkBandMode() {
        return KeyALinkBandMode;
    }

    @NotNull
    public final AutelKeyInfo<VideoTransMissionModeEnum> getKeyALinkTransmissionMode() {
        return KeyALinkTransmissionMode;
    }

    @NotNull
    public final AutelKeyInfo<FccCeModeEnum> getKeyALinkFccCeMode() {
        return KeyALinkFccCeMode;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyALinkStartMatching() {
        return KeyALinkStartMatching;
    }

    @NotNull
    public final AutelKeyInfo<AirLinkMatchStatusEnum> getKeyALinkMatchingStatus() {
        return KeyALinkMatchingStatus;
    }

    @NotNull
    public final AutelKeyInfo<AirlinkMatchCostTimeBean> getKeyALinkMatchCostTime() {
        return KeyALinkMatchCostTime;
    }

    @NotNull
    public final AutelKeyInfo<AirLinkSignalStrengthBean> getKeyALinkSignalStrength() {
        return KeyALinkSignalStrength;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyAirlinkResetMatchFlag() {
        return KeyAirlinkResetMatchFlag;
    }

    @NotNull
    public final AutelKeyInfo<Void> getKeyALinkConnectConfirm() {
        return KeyALinkConnectConfirm;
    }

    @NotNull
    public final AutelActionKeyInfo<HighSpeedEnum, Void> getKeyAirlinkControlHighSpeed() {
        return KeyAirlinkControlHighSpeed;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, HighSpeedEnum> getKeyAirlinkGetHighSpeed() {
        return KeyAirlinkGetHighSpeed;
    }

    @NotNull
    public final AutelActionKeyInfo<Integer, Void> getKeyAirlinkSetDebugBandmode() {
        return KeyAirlinkSetDebugBandmode;
    }

    @NotNull
    public final AutelActionKeyInfo<DynamicAdjustEnum, Void> getKeyAirlinkSetDebugDynamicAdjust() {
        return KeyAirlinkSetDebugDynamicAdjust;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyAirlinkEnterSilenceMode() {
        return KeyAirlinkEnterSilenceMode;
    }

    @NotNull
    public final AutelActionKeyInfo<List<GimbalTransmissionBean>, Void> getKeyAirlinkAppSplitScreenInfo() {
        return KeyAirlinkAppSplitScreenInfo;
    }
}
