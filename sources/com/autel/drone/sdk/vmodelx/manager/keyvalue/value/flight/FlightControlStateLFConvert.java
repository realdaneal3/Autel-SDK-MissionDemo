package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight;

import android.content.Context;
import autel.protocol.DroneCommandMessageOuterClass;
import com.autel.base.proguard.b0;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/FlightControlStateLFConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;", "Lautel/protocol/DroneCommandMessageOuterClass$DroneSystemStateLFNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/FlightControlStateLFConvert.class */
public final class FlightControlStateLFConvert extends IAutelConverter<DroneSystemStateLFNtfyBean, DroneCommandMessageOuterClass.DroneSystemStateLFNtfy> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DroneSystemStateLFNtfyBean fromJsonStr2(@NotNull String str) {
        return (DroneSystemStateLFNtfyBean) n0.a(str, "str", str, DroneSystemStateLFNtfyBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public DroneSystemStateLFNtfyBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(DroneSystemStateLFNtfyBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DroneSystemStateLFNtfyBean(30.0f, 20, 0.7f, 80.0f, 150.0f, 100.0f, 100, null, true, 0.0d, 50, 640, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(droneSystemStateLFNtfyBean, "bean");
        DroneCommandMessageOuterClass.DroneSystemStateLFNtfy.Builder builderNewBuilder = DroneCommandMessageOuterClass.DroneSystemStateLFNtfy.newBuilder();
        builderNewBuilder.setRemainingFlightTime(droneSystemStateLFNtfyBean.getRemainingFlightTime());
        builderNewBuilder.setBatteryRemainingPower(droneSystemStateLFNtfyBean.getBatteryRemainingPower());
        builderNewBuilder.setBatteryPercentage(droneSystemStateLFNtfyBean.getBatteryPercentage());
        builderNewBuilder.setBatteryTemperature(droneSystemStateLFNtfyBean.getBatteryTemperature() * 10);
        builderNewBuilder.setBatteryVoltage(droneSystemStateLFNtfyBean.getBatteryVoltage() * 1000);
        builderNewBuilder.setBatteryCurrent(droneSystemStateLFNtfyBean.getBatteryCurrent());
        builderNewBuilder.setSatelliteCount(droneSystemStateLFNtfyBean.getSatelliteCount());
        builderNewBuilder.setRemoteIdStatus(droneSystemStateLFNtfyBean.getRemoteIdStatus() ? 1 : 0);
        builderNewBuilder.setGpsStrengthPercentage(droneSystemStateLFNtfyBean.getGpsStrengthPercentage());
        DroneCommandMessageOuterClass.DroneSystemStateLFNtfy droneSystemStateLFNtfyM5305build = builderNewBuilder.m5305build();
        if (droneSystemStateLFNtfyM5305build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneSystemStateLFNtfyM5305build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneSystemStateLFNtfyBean unpack2(@Nullable Any any) {
        DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean;
        DroneCommandMessageOuterClass.DroneSystemStateLFNtfy droneSystemStateLFNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.DroneSystemStateLFNtfy.class);
        if (droneSystemStateLFNtfyUnpackMessage == null) {
            droneSystemStateLFNtfyBean = null;
        } else {
            DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean2 = new DroneSystemStateLFNtfyBean(0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, false, 0.0d, 0, 2047, null);
            droneSystemStateLFNtfyBean2.setRemainingFlightTime(droneSystemStateLFNtfyUnpackMessage.getRemainingFlightTime());
            droneSystemStateLFNtfyBean2.setBatteryRemainingPower(droneSystemStateLFNtfyUnpackMessage.getBatteryRemainingPower());
            droneSystemStateLFNtfyBean2.setBatteryPercentage(droneSystemStateLFNtfyUnpackMessage.getBatteryPercentage());
            droneSystemStateLFNtfyBean2.setBatteryTemperature(droneSystemStateLFNtfyUnpackMessage.getBatteryTemperature() / 10);
            droneSystemStateLFNtfyBean2.setBatteryVoltage(droneSystemStateLFNtfyUnpackMessage.getBatteryVoltage() / 1000);
            droneSystemStateLFNtfyBean2.setBatteryCurrent(droneSystemStateLFNtfyUnpackMessage.getBatteryCurrent());
            droneSystemStateLFNtfyBean2.setSatelliteCount(droneSystemStateLFNtfyUnpackMessage.getSatelliteCount());
            droneSystemStateLFNtfyBean2.setRemoteIdStatus(droneSystemStateLFNtfyUnpackMessage.getRemoteIdStatus() == 1);
            droneSystemStateLFNtfyBean2.setSlamConfidence(droneSystemStateLFNtfyUnpackMessage.getSlamConfidence());
            droneSystemStateLFNtfyBean2.setGpsStrengthPercentage(droneSystemStateLFNtfyUnpackMessage.getGpsStrengthPercentage());
            droneSystemStateLFNtfyBean = droneSystemStateLFNtfyBean2;
        }
        return droneSystemStateLFNtfyBean;
    }
}
