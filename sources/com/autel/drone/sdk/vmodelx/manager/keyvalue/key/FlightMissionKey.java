package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelActionKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointCreatePointMsgBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointCreatePointRspBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointInfoNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointStartMsgBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointStatusReportNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmStatusNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmUploadFileNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointBreakRspBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointGUIDBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointStatusReportNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionInterestPointCreatePointMsgConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionInterestPointCreatePointRspConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionInterestPointInfoNtfyConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionInterestPointStartMsgConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionInterestPointStatusReportNtfyConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionSwarmInfoConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionSwarmStatusNtfyBeanConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.MissionSwarmUploadFileNtfyBeanConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.WaypointBreakRspConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.WaypointGUIDConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter.WaypointStatusReportNtfyConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��|\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n��\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\bR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\bR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\bR\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\bR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017¢\u0006\b\n��\u001a\u0004\b \u0010\u001aR\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b\"\u0010\bR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b$\u0010\bR\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b&\u0010\bR\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b(\u0010\bR\u001d\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0017¢\u0006\b\n��\u001a\u0004\b-\u0010\u001aR\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b/\u0010\bR\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b2\u0010\bR\u001d\u00103\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b4\u0010\bR\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b6\u0010\bR\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b8\u0010\bR\u001d\u00109\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b;\u0010\bR\u001d\u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\b=\u0010\bR\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0017¢\u0006\b\n��\u001a\u0004\b@\u0010\u001aR\u001d\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n��\u001a\u0004\bB\u0010\bR\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u0017¢\u0006\b\n��\u001a\u0004\bE\u0010\u001aR\u0011\u0010F\u001a\u00020G¢\u0006\b\n��\u001a\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightMissionKey;", "", "()V", "KeyBreakRequest", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointGUIDBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean;", "getKeyBreakRequest", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo;", "KeyEnter", "Ljava/lang/Void;", "getKeyEnter", "KeyExit", "getKeyExit", "KeyIPExit", "getKeyIPExit", "KeyIPMCreatePoint", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointMsgBean;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointRspBean;", "getKeyIPMCreatePoint", "KeyIPMEnter", "getKeyIPMEnter", "KeyIPMInfoReport", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointInfoNtfyBean;", "getKeyIPMInfoReport", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "KeyIPMStart", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStartMsgBean;", "getKeyIPMStart", "KeyIPMStatusReport", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStatusReportNtfyBean;", "getKeyIPMStatusReport", "KeyIPMStop", "getKeyIPMStop", "KeyMissionOneClickStop", "getKeyMissionOneClickStop", "KeyPause", "getKeyPause", "KeyResume", "getKeyResume", "KeyStart", "getKeyStart", "KeyStatusReportNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean;", "getKeyStatusReportNtfy", "KeyStop", "getKeyStop", "KeySwarmDoAction", "", "getKeySwarmDoAction", "KeySwarmEnter", "getKeySwarmEnter", "KeySwarmExit", "getKeySwarmExit", "KeySwarmPause", "getKeySwarmPause", "KeySwarmResume", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmInfoBean;", "getKeySwarmResume", "KeySwarmStart", "getKeySwarmStart", "KeySwarmStatusNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmStatusNtfyBean;", "getKeySwarmStatusNtfy", "KeySwarmStop", "getKeySwarmStop", "KeySwarmUploadNtfy", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmUploadFileNtfyBean;", "getKeySwarmUploadNtfy", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/FlightMissionKey.class */
public final class FlightMissionKey {

    @NotNull
    public static final FlightMissionKey INSTANCE = new FlightMissionKey();

    @NotNull
    private static final ComponentType component;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyExit;

    @NotNull
    private static final AutelActionKeyInfo<MissionWaypointGUIDBean, Void> KeyStart;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyPause;

    @NotNull
    private static final AutelActionKeyInfo<MissionWaypointGUIDBean, Void> KeyResume;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyStop;

    @NotNull
    private static final AutelActionKeyInfo<MissionWaypointGUIDBean, MissionWaypointBreakRspBean> KeyBreakRequest;

    @NotNull
    private static final AutelKeyInfo<MissionWaypointStatusReportNtfyBean> KeyStatusReportNtfy;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyIPMEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyIPExit;

    @NotNull
    private static final AutelActionKeyInfo<MissionInterestPointStartMsgBean, Void> KeyIPMStart;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyIPMStop;

    @NotNull
    private static final AutelKeyInfo<MissionInterestPointStatusReportNtfyBean> KeyIPMStatusReport;

    @NotNull
    private static final AutelKeyInfo<MissionInterestPointInfoNtfyBean> KeyIPMInfoReport;

    @NotNull
    private static final AutelActionKeyInfo<MissionInterestPointCreatePointMsgBean, MissionInterestPointCreatePointRspBean> KeyIPMCreatePoint;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeyMissionOneClickStop;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySwarmEnter;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySwarmExit;

    @NotNull
    private static final AutelActionKeyInfo<MissionSwarmInfoBean, Void> KeySwarmStart;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySwarmPause;

    @NotNull
    private static final AutelActionKeyInfo<MissionSwarmInfoBean, Void> KeySwarmResume;

    @NotNull
    private static final AutelActionKeyInfo<Void, Void> KeySwarmStop;

    @NotNull
    private static final AutelActionKeyInfo<Integer, Void> KeySwarmDoAction;

    @NotNull
    private static final AutelKeyInfo<MissionSwarmStatusNtfyBean> KeySwarmStatusNtfy;

    @NotNull
    private static final AutelKeyInfo<MissionSwarmUploadFileNtfyBean> KeySwarmUploadNtfy;

    private FlightMissionKey() {
    }

    static {
        ComponentType componentType = ComponentType.MISSION;
        component = componentType;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyEnter = autelActionKeyInfoCanPerformAction;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction2 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction2, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyExit = autelActionKeyInfoCanPerformAction2;
        AutelActionKeyInfo<MissionWaypointGUIDBean, Void> autelActionKeyInfoCanPerformAction3 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_START_MSG, new WaypointGUIDConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction3, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStart = autelActionKeyInfoCanPerformAction3;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction4 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_PAUSE_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction4, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyPause = autelActionKeyInfoCanPerformAction4;
        AutelActionKeyInfo<MissionWaypointGUIDBean, Void> autelActionKeyInfoCanPerformAction5 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_CONTINUE_MSG, new WaypointGUIDConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction5, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyResume = autelActionKeyInfoCanPerformAction5;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction6 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_STOP_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction6, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyStop = autelActionKeyInfoCanPerformAction6;
        AutelActionKeyInfo<MissionWaypointGUIDBean, MissionWaypointBreakRspBean> autelActionKeyInfoCanPerformAction7 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_BREAK_REQUEST_MSG, new WaypointGUIDConverter(), new WaypointBreakRspConverter()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction7, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyBreakRequest = autelActionKeyInfoCanPerformAction7;
        AutelKeyInfo<MissionWaypointStatusReportNtfyBean> autelKeyInfoCanListen = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_WAYPOINT_STATUS_REPORT_NTFY, new WaypointStatusReportNtfyConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        KeyStatusReportNtfy = autelKeyInfoCanListen;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction8 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction8, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyIPMEnter = autelActionKeyInfoCanPerformAction8;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction9 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction9, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyIPExit = autelActionKeyInfoCanPerformAction9;
        AutelActionKeyInfo<MissionInterestPointStartMsgBean, Void> autelActionKeyInfoCanPerformAction10 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_START_MSG, new MissionInterestPointStartMsgConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction10, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyIPMStart = autelActionKeyInfoCanPerformAction10;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction11 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_STOP_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction11, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyIPMStop = autelActionKeyInfoCanPerformAction11;
        AutelKeyInfo<MissionInterestPointStatusReportNtfyBean> autelKeyInfoCanListen2 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_STATUS_REPORT_NTFY, new MissionInterestPointStatusReportNtfyConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen2, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        KeyIPMStatusReport = autelKeyInfoCanListen2;
        AutelKeyInfo<MissionInterestPointInfoNtfyBean> autelKeyInfoCanListen3 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_CREAT_POINT_RESULT_NTFY, new MissionInterestPointInfoNtfyConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen3, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        KeyIPMInfoReport = autelKeyInfoCanListen3;
        AutelActionKeyInfo<MissionInterestPointCreatePointMsgBean, MissionInterestPointCreatePointRspBean> autelActionKeyInfoCanPerformAction12 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_INTEREST_POINT_CREAT_POINT_MSG, new MissionInterestPointCreatePointMsgConverter(), new MissionInterestPointCreatePointRspConverter()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction12, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyIPMCreatePoint = autelActionKeyInfoCanPerformAction12;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction13 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_ONE_CLICK_STOP, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction13, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeyMissionOneClickStop = autelActionKeyInfoCanPerformAction13;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction14 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_ENTER_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction14, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmEnter = autelActionKeyInfoCanPerformAction14;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction15 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_EXIT_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction15, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmExit = autelActionKeyInfoCanPerformAction15;
        AutelActionKeyInfo<MissionSwarmInfoBean, Void> autelActionKeyInfoCanPerformAction16 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_START_MSG, new MissionSwarmInfoConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction16, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmStart = autelActionKeyInfoCanPerformAction16;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction17 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_PAUSE_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction17, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmPause = autelActionKeyInfoCanPerformAction17;
        AutelActionKeyInfo<MissionSwarmInfoBean, Void> autelActionKeyInfoCanPerformAction18 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_CONTINUE_MSG, new MissionSwarmInfoConverter(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction18, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmResume = autelActionKeyInfoCanPerformAction18;
        AutelActionKeyInfo<Void, Void> autelActionKeyInfoCanPerformAction19 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_STOP_MSG, new AutelEmptyConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction19, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmStop = autelActionKeyInfoCanPerformAction19;
        AutelActionKeyInfo<Integer, Void> autelActionKeyInfoCanPerformAction20 = new AutelActionKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_ACTION_MSG, new AutelIntConvert(), new AutelEmptyConvert()).canPerformAction(true);
        Intrinsics.checkNotNullExpressionValue(autelActionKeyInfoCanPerformAction20, "AutelActionKeyInfo(\n    … ).canPerformAction(true)");
        KeySwarmDoAction = autelActionKeyInfoCanPerformAction20;
        AutelKeyInfo<MissionSwarmStatusNtfyBean> autelKeyInfoCanListen4 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_STATUS_NTFY, new MissionSwarmStatusNtfyBeanConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen4, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        KeySwarmStatusNtfy = autelKeyInfoCanListen4;
        AutelKeyInfo<MissionSwarmUploadFileNtfyBean> autelKeyInfoCanListen5 = new AutelKeyInfo(componentType.getValue(), MessageTypeConstant.MISSION_SWARM_FILE_UPLOAD_NTFY, new MissionSwarmUploadFileNtfyBeanConverter()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen5, "AutelKeyInfo(\n        co…r()\n    ).canListen(true)");
        KeySwarmUploadNtfy = autelKeyInfoCanListen5;
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyEnter() {
        return KeyEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyExit() {
        return KeyExit;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionWaypointGUIDBean, Void> getKeyStart() {
        return KeyStart;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyPause() {
        return KeyPause;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionWaypointGUIDBean, Void> getKeyResume() {
        return KeyResume;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyStop() {
        return KeyStop;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionWaypointGUIDBean, MissionWaypointBreakRspBean> getKeyBreakRequest() {
        return KeyBreakRequest;
    }

    @NotNull
    public final AutelKeyInfo<MissionWaypointStatusReportNtfyBean> getKeyStatusReportNtfy() {
        return KeyStatusReportNtfy;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyIPMEnter() {
        return KeyIPMEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyIPExit() {
        return KeyIPExit;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionInterestPointStartMsgBean, Void> getKeyIPMStart() {
        return KeyIPMStart;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyIPMStop() {
        return KeyIPMStop;
    }

    @NotNull
    public final AutelKeyInfo<MissionInterestPointStatusReportNtfyBean> getKeyIPMStatusReport() {
        return KeyIPMStatusReport;
    }

    @NotNull
    public final AutelKeyInfo<MissionInterestPointInfoNtfyBean> getKeyIPMInfoReport() {
        return KeyIPMInfoReport;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionInterestPointCreatePointMsgBean, MissionInterestPointCreatePointRspBean> getKeyIPMCreatePoint() {
        return KeyIPMCreatePoint;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeyMissionOneClickStop() {
        return KeyMissionOneClickStop;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySwarmEnter() {
        return KeySwarmEnter;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySwarmExit() {
        return KeySwarmExit;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionSwarmInfoBean, Void> getKeySwarmStart() {
        return KeySwarmStart;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySwarmPause() {
        return KeySwarmPause;
    }

    @NotNull
    public final AutelActionKeyInfo<MissionSwarmInfoBean, Void> getKeySwarmResume() {
        return KeySwarmResume;
    }

    @NotNull
    public final AutelActionKeyInfo<Void, Void> getKeySwarmStop() {
        return KeySwarmStop;
    }

    @NotNull
    public final AutelActionKeyInfo<Integer, Void> getKeySwarmDoAction() {
        return KeySwarmDoAction;
    }

    @NotNull
    public final AutelKeyInfo<MissionSwarmStatusNtfyBean> getKeySwarmStatusNtfy() {
        return KeySwarmStatusNtfy;
    }

    @NotNull
    public final AutelKeyInfo<MissionSwarmUploadFileNtfyBean> getKeySwarmUploadNtfy() {
        return KeySwarmUploadNtfy;
    }
}
