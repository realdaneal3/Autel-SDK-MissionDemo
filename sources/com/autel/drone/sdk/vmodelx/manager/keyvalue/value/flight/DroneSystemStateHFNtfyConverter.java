package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight;

import autel.protocol.DroneCommandMessageOuterClass;
import autel.protocol.FlightControlMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneAttitudeBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateHFNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlMainModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.TrackWorkStateEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/DroneSystemStateHFNtfyConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateHFNtfyBean;", "Lautel/protocol/DroneCommandMessageOuterClass$DroneSystemStateHFNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/DroneSystemStateHFNtfyConverter.class */
public final class DroneSystemStateHFNtfyConverter extends IAutelConverter<DroneSystemStateHFNtfyBean, DroneCommandMessageOuterClass.DroneSystemStateHFNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DroneSystemStateHFNtfyBean(22.5d, 114.001d, 20.0f, 0.0f, 10.0f, 10.0f, 10.0f, new DroneAttitudeBean(5.0f, 6.0f, 7.0f), new DroneAttitudeBean(5.0f, 6.0f, 7.0f), 10.0f, 14.0f, 8, true, 0.0d, null, null, null, null, null, false, 1040392, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DroneSystemStateHFNtfyBean fromJsonStr2(@NotNull String str) {
        return (DroneSystemStateHFNtfyBean) n0.a(str, "str", str, DroneSystemStateHFNtfyBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(droneSystemStateHFNtfyBean, "bean");
        DroneCommandMessageOuterClass.DroneSystemStateHFNtfy.Builder builderNewBuilder = DroneCommandMessageOuterClass.DroneSystemStateHFNtfy.newBuilder();
        builderNewBuilder.setDroneLatitude(droneSystemStateHFNtfyBean.getDroneLatitude());
        builderNewBuilder.setDroneLongitude(droneSystemStateHFNtfyBean.getDroneLongitude());
        builderNewBuilder.setAltitude(droneSystemStateHFNtfyBean.getAltitude());
        builderNewBuilder.setAltitudeMSL(droneSystemStateHFNtfyBean.getAltitudeMSL());
        builderNewBuilder.setVelocityX(droneSystemStateHFNtfyBean.getVelocityX());
        builderNewBuilder.setVelocityY(droneSystemStateHFNtfyBean.getVelocityY());
        builderNewBuilder.setVelocityZ(droneSystemStateHFNtfyBean.getVelocityZ());
        builderNewBuilder.setDistance(droneSystemStateHFNtfyBean.getDistance());
        builderNewBuilder.setUltrasoundAltitude(droneSystemStateHFNtfyBean.getUltrasoundAltitude());
        builderNewBuilder.setLaserDistance(droneSystemStateHFNtfyBean.getLaserDistance());
        builderNewBuilder.setLaserDistanceIsValid(droneSystemStateHFNtfyBean.getLaserDistanceIsValid() ? 1 : 0);
        DroneAttitudeBean droneAttitude = droneSystemStateHFNtfyBean.getDroneAttitude();
        if (droneAttitude != null) {
            FlightControlMessage.DroneAttitude.Builder builderNewBuilder2 = FlightControlMessage.DroneAttitude.newBuilder();
            ReflectUtil.INSTANCE.evaluationToProto(droneAttitude, builderNewBuilder2, DroneAttitudeBean.class, builderNewBuilder2.getClass());
            builderNewBuilder.setDroneAttitude(builderNewBuilder2.m5824build());
        }
        DroneAttitudeBean gimbalAttitude = droneSystemStateHFNtfyBean.getGimbalAttitude();
        if (gimbalAttitude != null) {
            FlightControlMessage.DroneAttitude.Builder builderNewBuilder3 = FlightControlMessage.DroneAttitude.newBuilder();
            ReflectUtil.INSTANCE.evaluationToProto(gimbalAttitude, builderNewBuilder3, DroneAttitudeBean.class, builderNewBuilder3.getClass());
            builderNewBuilder.setGimbalAttitude(builderNewBuilder3.m5824build());
        }
        DroneCommandMessageOuterClass.DroneSystemStateHFNtfy droneSystemStateHFNtfyM5258build = builderNewBuilder.m5258build();
        if (droneSystemStateHFNtfyM5258build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneSystemStateHFNtfyM5258build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneSystemStateHFNtfyBean unpack2(@Nullable Any any) {
        DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean;
        DroneCommandMessageOuterClass.DroneSystemStateHFNtfy droneSystemStateHFNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.DroneSystemStateHFNtfy.class);
        if (droneSystemStateHFNtfyUnpackMessage == null) {
            droneSystemStateHFNtfyBean = null;
        } else {
            DroneSystemStateHFNtfyBean droneSystemStateHFNtfyBean2 = new DroneSystemStateHFNtfyBean(0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0, false, 0.0d, null, null, null, null, null, false, 1048575, null);
            droneSystemStateHFNtfyBean2.setDroneLatitude(droneSystemStateHFNtfyUnpackMessage.getDroneLatitude());
            droneSystemStateHFNtfyBean2.setDroneLongitude(droneSystemStateHFNtfyUnpackMessage.getDroneLongitude());
            droneSystemStateHFNtfyBean2.setAltitude(droneSystemStateHFNtfyUnpackMessage.getAltitude());
            droneSystemStateHFNtfyBean2.setAltitudeMSL(droneSystemStateHFNtfyUnpackMessage.getAltitudeMSL());
            droneSystemStateHFNtfyBean2.setVelocityX(droneSystemStateHFNtfyUnpackMessage.getVelocityX());
            droneSystemStateHFNtfyBean2.setVelocityY(droneSystemStateHFNtfyUnpackMessage.getVelocityY());
            droneSystemStateHFNtfyBean2.setVelocityZ(droneSystemStateHFNtfyUnpackMessage.getVelocityZ());
            droneSystemStateHFNtfyBean2.setDistance(droneSystemStateHFNtfyUnpackMessage.getDistance());
            droneSystemStateHFNtfyBean2.setUltrasoundAltitude(droneSystemStateHFNtfyUnpackMessage.getUltrasoundAltitude());
            droneSystemStateHFNtfyBean2.setLaserDistance(droneSystemStateHFNtfyUnpackMessage.getLaserDistance());
            droneSystemStateHFNtfyBean2.setLaserDistanceIsValid(droneSystemStateHFNtfyUnpackMessage.getLaserDistanceIsValid() == 1);
            droneSystemStateHFNtfyBean2.setRadarHight(droneSystemStateHFNtfyUnpackMessage.getRadarHight());
            droneSystemStateHFNtfyBean2.setFlightMode(DroneFlightModeEnum.Companion.findEnum(droneSystemStateHFNtfyUnpackMessage.getFlightMode()));
            droneSystemStateHFNtfyBean2.setMainMode(FlightControlMainModeEnum.Companion.findEnum(droneSystemStateHFNtfyUnpackMessage.getMainMode()));
            droneSystemStateHFNtfyBean2.setDroneWorkMode(DroneWorkModeEnum.Companion.findEnum(droneSystemStateHFNtfyUnpackMessage.getDroneWorkMode()));
            droneSystemStateHFNtfyBean2.setDroneWorkStatus(DroneWorkStateEnum.Companion.findEnum(droneSystemStateHFNtfyUnpackMessage.getDroneWorkStatus()));
            droneSystemStateHFNtfyBean2.setTrackWorkStatus(TrackWorkStateEnum.Companion.findEnum(droneSystemStateHFNtfyUnpackMessage.getTrackWorkStatus()));
            droneSystemStateHFNtfyBean2.setGpsOpen(droneSystemStateHFNtfyUnpackMessage.getIsGpsInterfaceOpen() == 1);
            FlightControlMessage.DroneAttitude droneAttitude = droneSystemStateHFNtfyUnpackMessage.getDroneAttitude();
            if (droneAttitude != null) {
                droneSystemStateHFNtfyBean2.setDroneAttitude(new DroneAttitudeBean(droneAttitude.getPitch(), droneAttitude.getRoll(), droneAttitude.getYaw()));
            }
            FlightControlMessage.DroneAttitude gimbalAttitude = droneSystemStateHFNtfyUnpackMessage.getGimbalAttitude();
            if (gimbalAttitude != null) {
                droneSystemStateHFNtfyBean2.setGimbalAttitude(new DroneAttitudeBean(gimbalAttitude.getPitch(), gimbalAttitude.getRoll(), gimbalAttitude.getYaw()));
            }
            droneSystemStateHFNtfyBean = droneSystemStateHFNtfyBean2;
        }
        return droneSystemStateHFNtfyBean;
    }
}
