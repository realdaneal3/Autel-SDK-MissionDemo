package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.GimbalMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean.DroneGimbalStateBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums.GimbalMotorStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums.GimbalWorkModeEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/GimbalHeartBeatConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;", "Lautel/protocol/GimbalMessage$DroneGimbalState;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/GimbalHeartBeatConvert.class */
public final class GimbalHeartBeatConvert extends IAutelConverter<DroneGimbalStateBean, GimbalMessage.DroneGimbalState> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DroneGimbalStateBean(false, null, false, null, false, false, false, 0.0f, 0.0f, false, false, false, 0, 0, 16383, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DroneGimbalStateBean fromJsonStr2(@NotNull String str) {
        return (DroneGimbalStateBean) n0.a(str, "str", str, DroneGimbalStateBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DroneGimbalStateBean droneGimbalStateBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(droneGimbalStateBean, "bean");
        GimbalMessage.DroneGimbalState.Builder builderNewBuilder = GimbalMessage.DroneGimbalState.newBuilder();
        builderNewBuilder.setIsAttitudeValid(droneGimbalStateBean.isAttitudeValid());
        builderNewBuilder.setWorkModeValue(droneGimbalStateBean.getWorkMode().getValue());
        builderNewBuilder.setIsCalibrating(droneGimbalStateBean.isCalibrating());
        builderNewBuilder.setMotorStatusValue(droneGimbalStateBean.getMotorStatus().getValue());
        builderNewBuilder.setIsRollReachMax(droneGimbalStateBean.isRollReachMax());
        builderNewBuilder.setIsOverheat(droneGimbalStateBean.isOverheat());
        builderNewBuilder.setIsIMUNeedCalibrate(droneGimbalStateBean.isIMUNeedCalibrate());
        builderNewBuilder.setRotateAngle(droneGimbalStateBean.getRotateAngle());
        builderNewBuilder.setRotateAngleRange(droneGimbalStateBean.getRotateAngleRange());
        builderNewBuilder.setIsHardwareFail(droneGimbalStateBean.isHardwareFail());
        builderNewBuilder.setIsSleepForNoAttitude(droneGimbalStateBean.isSleepForNoAttitude());
        builderNewBuilder.setIsSleepForRollReachMax(droneGimbalStateBean.isSleepForRollReachMax());
        builderNewBuilder.setGimbalCalibrateStatus(droneGimbalStateBean.getGimbalCalibrateStatus());
        builderNewBuilder.setGimbalCalibratePercent(droneGimbalStateBean.getGimbalCalibratePercent());
        GimbalMessage.DroneGimbalState droneGimbalStateM6113build = builderNewBuilder.m6113build();
        if (droneGimbalStateM6113build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneGimbalStateM6113build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneGimbalStateBean unpack2(@Nullable Any any) {
        DroneGimbalStateBean droneGimbalStateBean;
        GimbalMessage.DroneGimbalState droneGimbalStateUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, GimbalMessage.DroneGimbalState.class);
        if (droneGimbalStateUnpackMessage == null) {
            droneGimbalStateBean = null;
        } else {
            DroneGimbalStateBean droneGimbalStateBean2 = new DroneGimbalStateBean(false, null, false, null, false, false, false, 0.0f, 0.0f, false, false, false, 0, 0, 16383, null);
            droneGimbalStateBean2.setAttitudeValid(droneGimbalStateUnpackMessage.getIsAttitudeValid());
            droneGimbalStateBean2.setWorkMode(GimbalWorkModeEnum.Companion.findEnum(droneGimbalStateUnpackMessage.getWorkModeValue()));
            droneGimbalStateBean2.setCalibrating(droneGimbalStateUnpackMessage.getIsCalibrating());
            droneGimbalStateBean2.setMotorStatus(GimbalMotorStatus.Companion.findEnum(droneGimbalStateUnpackMessage.getMotorStatusValue()));
            droneGimbalStateBean2.setRollReachMax(droneGimbalStateUnpackMessage.getIsRollReachMax());
            droneGimbalStateBean2.setOverheat(droneGimbalStateUnpackMessage.getIsOverheat());
            droneGimbalStateBean2.setIMUNeedCalibrate(droneGimbalStateUnpackMessage.getIsIMUNeedCalibrate());
            droneGimbalStateBean2.setRotateAngle(droneGimbalStateUnpackMessage.getRotateAngle());
            droneGimbalStateBean2.setRotateAngleRange(droneGimbalStateUnpackMessage.getRotateAngleRange());
            droneGimbalStateBean2.setHardwareFail(droneGimbalStateUnpackMessage.getIsHardwareFail());
            droneGimbalStateBean2.setSleepForNoAttitude(droneGimbalStateUnpackMessage.getIsSleepForNoAttitude());
            droneGimbalStateBean2.setSleepForRollReachMax(droneGimbalStateUnpackMessage.getIsSleepForRollReachMax());
            droneGimbalStateBean2.setGimbalCalibrateStatus(droneGimbalStateUnpackMessage.getGimbalCalibrateStatus());
            droneGimbalStateBean2.setGimbalCalibratePercent(droneGimbalStateUnpackMessage.getGimbalCalibratePercent());
            droneGimbalStateBean = droneGimbalStateBean2;
        }
        return droneGimbalStateBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
