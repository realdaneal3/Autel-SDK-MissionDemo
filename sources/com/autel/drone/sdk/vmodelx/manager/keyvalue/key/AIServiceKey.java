package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.AIDetectConfigConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.SecurityObjectNotifyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.TrackAreaNotifyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.AIDetectConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.DetectTrackAreaNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.TrackAreaNotifyBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��>\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u0007R\u001f\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n��R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/AIServiceKey;", "", "()V", "KeySecurityDetectTarget", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectTrackAreaNotifyBean;", "getKeySecurityDetectTarget", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyTrackingTargetRect", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/TrackAreaNotifyBean;", "getKeyTrackingTargetRect", "KeyTrackingTargetTypeSet", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/AIDetectConfigBean;", "Ljava/lang/Void;", "getKeyTrackingTargetTypeSet", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "plannerRosBagRecordEnable", "", "getPlannerRosBagRecordEnable", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/AIServiceKey.class */
public final class AIServiceKey {

    @NotNull
    public static final AIServiceKey INSTANCE = new AIServiceKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelKeyInfo<DetectTrackAreaNotifyBean> KeySecurityDetectTarget;

    @NotNull
    private static final AutelKeyInfo<TrackAreaNotifyBean> KeyTrackingTargetRect;

    @NotNull
    private static final AutelActionKeyInfo<AIDetectConfigBean, Void> KeyTrackingTargetTypeSet;

    @NotNull
    private static final AutelKeyInfo<Boolean> plannerRosBagRecordEnable;

    private AIServiceKey() {
    }

    static {
        ComponentType componentType = ComponentType.AI_SERVICE;
        component = componentType;
        AutelKeyInfo<DetectTrackAreaNotifyBean> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.AISERVICE_DETECT_TARGET_RECT_NTFY, new SecurityObjectNotifyConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeySecurityDetectTarget = autelKeyInfoCanListen;
        AutelKeyInfo<TrackAreaNotifyBean> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.AISERVICE_TRACKING_TARGET_RECT_NTFY, new TrackAreaNotifyConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n        co…t()\n    ).canListen(true)");
        KeyTrackingTargetRect = autelKeyInfoCanListen2;
        AutelActionKeyInfo<AIDetectConfigBean, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.AISERVICE_TARGET_TYPE_SET_MSG, new AIDetectConfigConvert(), new AutelEmptyConvert()).canSet(true).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    …e).canPerformAction(true)");
        KeyTrackingTargetTypeSet = autelActionKeyInfoCanPerformAction;
        plannerRosBagRecordEnable = a.a(new AutelKeyInfo(MissionManagerKey.INSTANCE.getComponent().getValue(), MessageTypeConstant.PLANNER_ROS_BAG_RECORD_ENABLE, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n          …canSet(true).canGet(true)");
    }

    @NotNull
    public final AutelKeyInfo<DetectTrackAreaNotifyBean> getKeySecurityDetectTarget() {
        return KeySecurityDetectTarget;
    }

    @NotNull
    public final AutelKeyInfo<TrackAreaNotifyBean> getKeyTrackingTargetRect() {
        return KeyTrackingTargetRect;
    }

    @NotNull
    public final AutelActionKeyInfo<AIDetectConfigBean, Void> getKeyTrackingTargetTypeSet() {
        return KeyTrackingTargetTypeSet;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getPlannerRosBagRecordEnable() {
        return plannerRosBagRecordEnable;
    }
}
