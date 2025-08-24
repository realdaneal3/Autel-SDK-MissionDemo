package com.autel.drone.sdk.vmodelx.manager.keyvalue.key;

import com.autel.base.proguard.a;
import com.autel.drone.sdk.pbprotocol.constants.MessageTypeConstant;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelFloatConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelIntToBoolConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.ComponentType;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.VisionWarningConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean.VisionRadarInfoBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��<\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\u0007R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u0004¢\u0006\b\n��\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n��\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n��\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b+\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b-\u0010\u0007R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b3\u0010\u0007R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b5\u0010\u0007R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b7\u0010\u0007R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b9\u0010\u0007R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b;\u0010\u0007R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b=\u0010\u0007R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\b?\u0010\u0007R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bA\u0010\u0007R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bC\u0010\u0007R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bE\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bG\u0010\u0007R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bI\u0010\u0007R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bK\u0010\u0007R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n��\u001a\u0004\bM\u0010\u0007R\u0011\u0010N\u001a\u00020O¢\u0006\b\n��\u001a\u0004\bP\u0010Q¨\u0006R"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/VisionKey;", "", "()V", MessageTypeConstant.BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG, "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", "", "getBOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo;", MessageTypeConstant.BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ, "getBOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ", MessageTypeConstant.FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG, "getFRONT_VISION_ORIGINAL_DATA_RECORD_FLAG", MessageTypeConstant.FRONT_VISION_ORIGINAL_DATA_RECORD_HZ, "getFRONT_VISION_ORIGINAL_DATA_RECORD_HZ", "KeyAutonomyMifWorkStatus", "", "getKeyAutonomyMifWorkStatus", "KeyBottomBrakeDistance", "", "getKeyBottomBrakeDistance", "KeyBottomObstacleAvoidance", "getKeyBottomObstacleAvoidance", "KeyBottomWarningDistance", "getKeyBottomWarningDistance", "KeyHorizontalBrakeDistance", "getKeyHorizontalBrakeDistance", "KeyHorizontalObstacleAvoidance", "getKeyHorizontalObstacleAvoidance", "KeyHorizontalWarningDistance", "getKeyHorizontalWarningDistance", "KeyRadarDetection", "getKeyRadarDetection", "KeyReportEmergency", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRadarInfoBean;", "getKeyReportEmergency", "KeyTopBrakeDistance", "getKeyTopBrakeDistance", "KeyTopObstacleAvoidance", "getKeyTopObstacleAvoidance", "KeyTopWarningDistance", "getKeyTopWarningDistance", MessageTypeConstant.REAR_VISION_ORIGINAL_DATA_RECORD_FLAG, "getREAR_VISION_ORIGINAL_DATA_RECORD_FLAG", MessageTypeConstant.REAR_VISION_ORIGINAL_DATA_RECORD_HZ, "getREAR_VISION_ORIGINAL_DATA_RECORD_HZ", MessageTypeConstant.TOP_VISION_ORIGINAL_DATA_RECORD_FLAG, "getTOP_VISION_ORIGINAL_DATA_RECORD_FLAG", MessageTypeConstant.TOP_VISION_ORIGINAL_DATA_RECORD_HZ, "getTOP_VISION_ORIGINAL_DATA_RECORD_HZ", MessageTypeConstant.VISION_ORIGINAL_DATA_RECORD_CMD, "getVISION_ORIGINAL_DATA_RECORD_CMD", MessageTypeConstant.VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG, "getVISION_PERCEPTION_DATA_BOTTOM_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_BOTTOM_MSG, "getVISION_PERCEPTION_DATA_BOTTOM_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_HEAD_KEY_MSG, "getVISION_PERCEPTION_DATA_HEAD_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_HEAD_MSG, "getVISION_PERCEPTION_DATA_HEAD_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_LEFT_KEY_MSG, "getVISION_PERCEPTION_DATA_LEFT_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_LEFT_MSG, "getVISION_PERCEPTION_DATA_LEFT_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_REAR_KEY_MSG, "getVISION_PERCEPTION_DATA_REAR_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_REAR_MSG, "getVISION_PERCEPTION_DATA_REAR_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_RIGHT_KEY_MSG, "getVISION_PERCEPTION_DATA_RIGHT_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_RIGHT_MSG, "getVISION_PERCEPTION_DATA_RIGHT_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_TOP_KEY_MSG, "getVISION_PERCEPTION_DATA_TOP_KEY_MSG", MessageTypeConstant.VISION_PERCEPTION_DATA_TOP_MSG, "getVISION_PERCEPTION_DATA_TOP_MSG", MessageTypeConstant.VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG, "getVISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG", "component", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "getComponent", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/VisionKey.class */
public final class VisionKey {

    @NotNull
    public static final VisionKey INSTANCE = new VisionKey();

    @NotNull
    private static final ComponentType component = ComponentType.VISION;

    @NotNull
    private static final AutelKeyInfo<List<VisionRadarInfoBean>> KeyReportEmergency;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyHorizontalObstacleAvoidance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyHorizontalBrakeDistance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyHorizontalWarningDistance;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyTopObstacleAvoidance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyTopBrakeDistance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyTopWarningDistance;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyBottomObstacleAvoidance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyBottomBrakeDistance;

    @NotNull
    private static final AutelKeyInfo<Float> KeyBottomWarningDistance;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyRadarDetection;

    @NotNull
    private static final AutelKeyInfo<Boolean> KeyAutonomyMifWorkStatus;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_HEAD_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_REAR_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_BOTTOM_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_RIGHT_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_LEFT_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_TOP_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_HEAD_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_REAR_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_RIGHT_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_LEFT_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DATA_TOP_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG;

    @NotNull
    private static final AutelKeyInfo<Integer> FRONT_VISION_ORIGINAL_DATA_RECORD_HZ;

    @NotNull
    private static final AutelKeyInfo<Integer> REAR_VISION_ORIGINAL_DATA_RECORD_HZ;

    @NotNull
    private static final AutelKeyInfo<Integer> TOP_VISION_ORIGINAL_DATA_RECORD_HZ;

    @NotNull
    private static final AutelKeyInfo<Integer> BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ;

    @NotNull
    private static final AutelKeyInfo<Integer> FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG;

    @NotNull
    private static final AutelKeyInfo<Integer> REAR_VISION_ORIGINAL_DATA_RECORD_FLAG;

    @NotNull
    private static final AutelKeyInfo<Integer> TOP_VISION_ORIGINAL_DATA_RECORD_FLAG;

    @NotNull
    private static final AutelKeyInfo<Integer> BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG;

    @NotNull
    private static final AutelKeyInfo<Integer> VISION_ORIGINAL_DATA_RECORD_CMD;

    private VisionKey() {
    }

    static {
        FlightMissionKey flightMissionKey = FlightMissionKey.INSTANCE;
        AutelKeyInfo<List<VisionRadarInfoBean>> autelKeyInfoCanListen = new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_REPORT_EMERGENCY_MSG, new VisionWarningConvert()).canListen(true);
        Intrinsics.checkNotNullExpressionValue(autelKeyInfoCanListen, "AutelKeyInfo(\n        Fl…t()\n    ).canListen(true)");
        KeyReportEmergency = autelKeyInfoCanListen;
        KeyHorizontalObstacleAvoidance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_HORIZONTAL_OBSTACLE_AVOIDANCE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyHorizontalBrakeDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_HORIZONTAL_BRAKE_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyHorizontalWarningDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_HORIZONTAL_WARNING_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyTopObstacleAvoidance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_TOP_OBSTACLE_AVOIDANCE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyTopBrakeDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_TOP_BRAKE_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyTopWarningDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_TOP_WARNING_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyBottomObstacleAvoidance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyBottomBrakeDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_BOTTOM_BRAKE_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyBottomWarningDistance = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_BOTTOM_WARNING_DISTANCE_MSG, new AutelFloatConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyRadarDetection = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_RADAR_DETECTION_MSG, new AutelBooleanConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        KeyAutonomyMifWorkStatus = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.AUTONOMY_MIF_WORK_STATUS_MSG, new AutelIntToBoolConverter()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_HEAD_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_HEAD_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_REAR_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_REAR_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_BOTTOM_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_BOTTOM_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_RIGHT_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_RIGHT_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_LEFT_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_LEFT_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_TOP_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_TOP_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_HEAD_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_HEAD_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_REAR_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_REAR_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_RIGHT_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_RIGHT_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_LEFT_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_LEFT_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DATA_TOP_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DATA_TOP_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        FRONT_VISION_ORIGINAL_DATA_RECORD_HZ = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.FRONT_VISION_ORIGINAL_DATA_RECORD_HZ, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        REAR_VISION_ORIGINAL_DATA_RECORD_HZ = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.REAR_VISION_ORIGINAL_DATA_RECORD_HZ, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        TOP_VISION_ORIGINAL_DATA_RECORD_HZ = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.TOP_VISION_ORIGINAL_DATA_RECORD_HZ, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        REAR_VISION_ORIGINAL_DATA_RECORD_FLAG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.REAR_VISION_ORIGINAL_DATA_RECORD_FLAG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        TOP_VISION_ORIGINAL_DATA_RECORD_FLAG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.TOP_VISION_ORIGINAL_DATA_RECORD_FLAG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
        VISION_ORIGINAL_DATA_RECORD_CMD = a.a(new AutelKeyInfo(flightMissionKey.getComponent().getValue(), MessageTypeConstant.VISION_ORIGINAL_DATA_RECORD_CMD, new AutelIntConvert()), true, true, "AutelKeyInfo(\n        Fl…canSet(true).canGet(true)");
    }

    @NotNull
    public final ComponentType getComponent() {
        return component;
    }

    @NotNull
    public final AutelKeyInfo<List<VisionRadarInfoBean>> getKeyReportEmergency() {
        return KeyReportEmergency;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyHorizontalObstacleAvoidance() {
        return KeyHorizontalObstacleAvoidance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyHorizontalBrakeDistance() {
        return KeyHorizontalBrakeDistance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyHorizontalWarningDistance() {
        return KeyHorizontalWarningDistance;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyTopObstacleAvoidance() {
        return KeyTopObstacleAvoidance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyTopBrakeDistance() {
        return KeyTopBrakeDistance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyTopWarningDistance() {
        return KeyTopWarningDistance;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyBottomObstacleAvoidance() {
        return KeyBottomObstacleAvoidance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyBottomBrakeDistance() {
        return KeyBottomBrakeDistance;
    }

    @NotNull
    public final AutelKeyInfo<Float> getKeyBottomWarningDistance() {
        return KeyBottomWarningDistance;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyRadarDetection() {
        return KeyRadarDetection;
    }

    @NotNull
    public final AutelKeyInfo<Boolean> getKeyAutonomyMifWorkStatus() {
        return KeyAutonomyMifWorkStatus;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_HEAD_MSG() {
        return VISION_PERCEPTION_DATA_HEAD_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_REAR_MSG() {
        return VISION_PERCEPTION_DATA_REAR_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_BOTTOM_MSG() {
        return VISION_PERCEPTION_DATA_BOTTOM_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_RIGHT_MSG() {
        return VISION_PERCEPTION_DATA_RIGHT_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_LEFT_MSG() {
        return VISION_PERCEPTION_DATA_LEFT_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_TOP_MSG() {
        return VISION_PERCEPTION_DATA_TOP_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_HEAD_KEY_MSG() {
        return VISION_PERCEPTION_DATA_HEAD_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_REAR_KEY_MSG() {
        return VISION_PERCEPTION_DATA_REAR_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_BOTTOM_KEY_MSG() {
        return VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_RIGHT_KEY_MSG() {
        return VISION_PERCEPTION_DATA_RIGHT_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_LEFT_KEY_MSG() {
        return VISION_PERCEPTION_DATA_LEFT_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DATA_TOP_KEY_MSG() {
        return VISION_PERCEPTION_DATA_TOP_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG() {
        return VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getFRONT_VISION_ORIGINAL_DATA_RECORD_HZ() {
        return FRONT_VISION_ORIGINAL_DATA_RECORD_HZ;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getREAR_VISION_ORIGINAL_DATA_RECORD_HZ() {
        return REAR_VISION_ORIGINAL_DATA_RECORD_HZ;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getTOP_VISION_ORIGINAL_DATA_RECORD_HZ() {
        return TOP_VISION_ORIGINAL_DATA_RECORD_HZ;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getBOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ() {
        return BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getFRONT_VISION_ORIGINAL_DATA_RECORD_FLAG() {
        return FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getREAR_VISION_ORIGINAL_DATA_RECORD_FLAG() {
        return REAR_VISION_ORIGINAL_DATA_RECORD_FLAG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getTOP_VISION_ORIGINAL_DATA_RECORD_FLAG() {
        return TOP_VISION_ORIGINAL_DATA_RECORD_FLAG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getBOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG() {
        return BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG;
    }

    @NotNull
    public final AutelKeyInfo<Integer> getVISION_ORIGINAL_DATA_RECORD_CMD() {
        return VISION_ORIGINAL_DATA_RECORD_CMD;
    }
}
