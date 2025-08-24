package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.AIDetectConfigConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.AIDetectConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aitrack.TrackSelectTargetConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aitrack.TrackTargetRectBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\u0007R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0007R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0007R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\u0007R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0007R\u001f\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u0007R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\u0007R\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b!\u0010\u0007R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\u0007R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b%\u0010\u0007R\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b'\u0010\u0007R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b)\u0010\u0007R\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b+\u0010\u0007R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b-\u0010\u0007R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u000201¢\u0006\b\n��\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/AITrackingKey;", "", "()V", "KeyInfraredTrackingDynamicFollow", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Ljava/lang/Void;", "getKeyInfraredTrackingDynamicFollow", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyInfraredTrackingEnter", "getKeyInfraredTrackingEnter", "KeyInfraredTrackingExit", "getKeyInfraredTrackingExit", "KeyInfraredTrackingFreeFollow", "getKeyInfraredTrackingFreeFollow", "KeyInfraredTrackingParallel", "getKeyInfraredTrackingParallel", "KeyInfraredTrackingStop", "getKeyInfraredTrackingStop", "KeyInfraredTrackingTargetRect", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aitrack/TrackTargetRectBean;", "getKeyInfraredTrackingTargetRect", "KeyInfraredTrackingTripod", "getKeyInfraredTrackingTripod", "KeyPanoramaIntelligentDetectEnter", "getKeyPanoramaIntelligentDetectEnter", "KeyPanoramaIntelligentDetectExit", "getKeyPanoramaIntelligentDetectExit", "KeySecurityIntelligentDetectEnter", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/AIDetectConfigBean;", "getKeySecurityIntelligentDetectEnter", "KeySecurityIntelligentDetectExit", "getKeySecurityIntelligentDetectExit", "KeyTrackingDynamicFollow", "getKeyTrackingDynamicFollow", "KeyTrackingEnter", "getKeyTrackingEnter", "KeyTrackingExit", "getKeyTrackingExit", "KeyTrackingFreeFollow", "getKeyTrackingFreeFollow", "KeyTrackingParallel", "getKeyTrackingParallel", "KeyTrackingStop", "getKeyTrackingStop", "KeyTrackingTargetRect", "getKeyTrackingTargetRect", "KeyTrackingTripod", "getKeyTrackingTripod", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/AITrackingKey.class */
public final class AITrackingKey {

    @NotNull
    public static final AITrackingKey INSTANCE = new AITrackingKey();

    @NotNull
    private static final ComponentType component = ComponentType.MISSION;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingExit;

    @NotNull
    private static final AutelActionKeyInfo<TrackTargetRectBean, Void> KeyTrackingTargetRect;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingFreeFollow;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingTripod;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingDynamicFollow;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingParallel;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyTrackingStop;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingExit;

    @NotNull
    private static final AutelActionKeyInfo<TrackTargetRectBean, Void> KeyInfraredTrackingTargetRect;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingFreeFollow;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingTripod;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingDynamicFollow;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingParallel;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyInfraredTrackingStop;

    @NotNull
    private static final AutelActionKeyInfo<AIDetectConfigBean, Void> KeySecurityIntelligentDetectEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySecurityIntelligentDetectExit;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyPanoramaIntelligentDetectEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyPanoramaIntelligentDetectExit;

    private AITrackingKey() {
    }

    static {
        FlightMissionKey flightMissionKey = FlightMissionKey.INSTANCE;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingEnter = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingExit = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<TrackTargetRectBean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_TARGET_RECT_MSG, new TrackSelectTargetConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingTargetRect = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_FREE_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingFreeFollow = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_TRIPOD_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingTripod = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_DYNAMIC_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingDynamicFollow = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_PARALLEL_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingParallel = autelActionKeyInfoCanPerformAction7;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_TRACKING_STOP_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyTrackingStop = autelActionKeyInfoCanPerformAction8;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction9 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction9, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingEnter = autelActionKeyInfoCanPerformAction9;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction10 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction10, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingExit = autelActionKeyInfoCanPerformAction10;
        AutelActionKeyInfo<TrackTargetRectBean, Void> autelActionKeyInfoCanPerformAction11 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_TARGET_RECT_MSG, new TrackSelectTargetConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction11, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingTargetRect = autelActionKeyInfoCanPerformAction11;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction12 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_FREE_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction12, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingFreeFollow = autelActionKeyInfoCanPerformAction12;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction13 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_TRIPOD_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction13, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingTripod = autelActionKeyInfoCanPerformAction13;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction14 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_DYNAMIC_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction14, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingDynamicFollow = autelActionKeyInfoCanPerformAction14;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction15 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_PARALLEL_FOLLOW_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction15, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingParallel = autelActionKeyInfoCanPerformAction15;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction16 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.INTELLIGENT_INFRARED_TRACKING_STOP_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction16, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyInfraredTrackingStop = autelActionKeyInfoCanPerformAction16;
        AutelActionKeyInfo<AIDetectConfigBean, Void> autelActionKeyInfoCanPerformAction17 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.SECURITY_INTELLIGENT_DETECT_ENTER_MSG, new AIDetectConfigConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction17, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySecurityIntelligentDetectEnter = autelActionKeyInfoCanPerformAction17;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction18 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.SECURITY_INTELLIGENT_DETECT_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction18, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySecurityIntelligentDetectExit = autelActionKeyInfoCanPerformAction18;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction19 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.PANORAMA_INTELLIGENT_DETECT_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction19, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyPanoramaIntelligentDetectEnter = autelActionKeyInfoCanPerformAction19;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction20 = new AutelActionKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.PANORAMA_INTELLIGENT_DETECT_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction20, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyPanoramaIntelligentDetectExit = autelActionKeyInfoCanPerformAction20;
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingEnter() {
        return KeyTrackingEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingExit() {
        return KeyTrackingExit;
    }

    @NotNull
    public final AutelActionKeyInfo<TrackTargetRectBean, Void> getKeyTrackingTargetRect() {
        return KeyTrackingTargetRect;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingFreeFollow() {
        return KeyTrackingFreeFollow;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingTripod() {
        return KeyTrackingTripod;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingDynamicFollow() {
        return KeyTrackingDynamicFollow;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingParallel() {
        return KeyTrackingParallel;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyTrackingStop() {
        return KeyTrackingStop;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingEnter() {
        return KeyInfraredTrackingEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingExit() {
        return KeyInfraredTrackingExit;
    }

    @NotNull
    public final AutelActionKeyInfo<TrackTargetRectBean, Void> getKeyInfraredTrackingTargetRect() {
        return KeyInfraredTrackingTargetRect;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingFreeFollow() {
        return KeyInfraredTrackingFreeFollow;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingTripod() {
        return KeyInfraredTrackingTripod;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingDynamicFollow() {
        return KeyInfraredTrackingDynamicFollow;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingParallel() {
        return KeyInfraredTrackingParallel;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyInfraredTrackingStop() {
        return KeyInfraredTrackingStop;
    }

    @NotNull
    public final AutelActionKeyInfo<AIDetectConfigBean, Void> getKeySecurityIntelligentDetectEnter() {
        return KeySecurityIntelligentDetectEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySecurityIntelligentDetectExit() {
        return KeySecurityIntelligentDetectExit;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyPanoramaIntelligentDetectEnter() {
        return KeyPanoramaIntelligentDetectEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyPanoramaIntelligentDetectExit() {
        return KeyPanoramaIntelligentDetectExit;
    }
}
