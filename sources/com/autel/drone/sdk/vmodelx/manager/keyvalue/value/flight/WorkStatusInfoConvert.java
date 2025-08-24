package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight;

import autel.protocol.DroneCommandMessageOuterClass;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.FlightControlStatusInfo;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.CompassCalibrationStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.EnvironmentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.GearLevelEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.IMUCalibrationStepEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import io.netty.handler.codec.compression.FastLz;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/WorkStatusInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/FlightControlStatusInfo;", "Lautel/protocol/DroneCommandMessageOuterClass$DroneWorkStatusInfoNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/WorkStatusInfoConvert.class */
public final class WorkStatusInfoConvert extends IAutelConverter<FlightControlStatusInfo, DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new FlightControlStatusInfo(1, GearLevelEnum.SMOOTH, true, true, 12.04d, 11.5d, true, true, 4, true, true, CompassCalibrationStatusEnum.STEP2, IMUCalibrationStepEnum.STEP3, 11, 0, null, 32768, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public FlightControlStatusInfo fromJsonStr2(@NotNull String str) {
        return (FlightControlStatusInfo) n0.a(str, "str", str, FlightControlStatusInfo.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull FlightControlStatusInfo flightControlStatusInfo) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(flightControlStatusInfo, "bean");
        DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy.Builder builderNewBuilder = DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(flightControlStatusInfo, builderNewBuilder, flightControlStatusInfo.getClass(), builderNewBuilder.getClass());
        DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfyM5446build = builderNewBuilder.m5446build();
        if (droneWorkStatusInfoNtfyM5446build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneWorkStatusInfoNtfyM5446build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public FlightControlStatusInfo unpack2(@Nullable Any any) {
        FlightControlStatusInfo flightControlStatusInfo;
        DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy.class);
        if (droneWorkStatusInfoNtfyUnpackMessage == null) {
            flightControlStatusInfo = null;
        } else {
            FlightControlStatusInfo flightControlStatusInfo2 = new FlightControlStatusInfo(0, null, false, false, 0.0d, 0.0d, false, false, 0, false, false, null, null, 0, 0, null, FastLz.MAX_CHUNK_LENGTH, null);
            flightControlStatusInfo2.setDroneType(droneWorkStatusInfoNtfyUnpackMessage.getDroneType());
            flightControlStatusInfo2.setDroneGear(GearLevelEnum.Companion.findEnum(droneWorkStatusInfoNtfyUnpackMessage.getDroneGear()));
            flightControlStatusInfo2.setSupportRTK(droneWorkStatusInfoNtfyUnpackMessage.getSupportRTK());
            flightControlStatusInfo2.setHomeInvalid(droneWorkStatusInfoNtfyUnpackMessage.getIsHomeInvalid());
            flightControlStatusInfo2.setHomeLatitude(droneWorkStatusInfoNtfyUnpackMessage.getHomeLatitude());
            flightControlStatusInfo2.setHomeLongitude(droneWorkStatusInfoNtfyUnpackMessage.getHomeLongitude());
            flightControlStatusInfo2.setObstacleAvoidanceEnabled(droneWorkStatusInfoNtfyUnpackMessage.getObstacleAvoidanceEnabled());
            flightControlStatusInfo2.setRadarChartDispalyed(droneWorkStatusInfoNtfyUnpackMessage.getRadarChartDispalyed());
            flightControlStatusInfo2.setVisionledStatus(droneWorkStatusInfoNtfyUnpackMessage.getVisionledStatus());
            flightControlStatusInfo2.setVisionEnableSecureLanding(droneWorkStatusInfoNtfyUnpackMessage.getVisionEnableSecureLanding());
            flightControlStatusInfo2.setVisionEnablePreciseLanding(droneWorkStatusInfoNtfyUnpackMessage.getVisionEnablePreciseLanding());
            flightControlStatusInfo2.setCompassCalibrationStatus(CompassCalibrationStatusEnum.Companion.findEnum(droneWorkStatusInfoNtfyUnpackMessage.getCompassCalibrationStatus()));
            flightControlStatusInfo2.setImuCalibrationStatus(IMUCalibrationStepEnum.Companion.findEnum(droneWorkStatusInfoNtfyUnpackMessage.getImuCalibrationStatus()));
            flightControlStatusInfo2.setNumberOfDischarge(droneWorkStatusInfoNtfyUnpackMessage.getNumberOfDischarge());
            flightControlStatusInfo2.setBatteryNotInPlaceFlag(droneWorkStatusInfoNtfyUnpackMessage.getBatteryNotInPlaceFlag());
            flightControlStatusInfo2.setEnvironmentInfo(EnvironmentEnum.Companion.findEnum(droneWorkStatusInfoNtfyUnpackMessage.getEnvironmentInfo()));
            flightControlStatusInfo2.setBackupHomeValid(droneWorkStatusInfoNtfyUnpackMessage.getIsBackupHomeValid());
            flightControlStatusInfo2.setBackupHomeAlt(droneWorkStatusInfoNtfyUnpackMessage.getBackupHomeAlt());
            flightControlStatusInfo2.setBackupHomeLatitude(droneWorkStatusInfoNtfyUnpackMessage.getBackupHomeLatitude());
            flightControlStatusInfo2.setBackupHomeLongitude(droneWorkStatusInfoNtfyUnpackMessage.getBackupHomeLongitude());
            flightControlStatusInfo = flightControlStatusInfo2;
        }
        return flightControlStatusInfo;
    }
}
