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
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.battery.enums.BatteryPowerWarning;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneWarningStateNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.CompassInterferenceLevelEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlTurnOnMotorStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.IMUCalibratoionWarningEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.MainControllerNoflyZoneStatusEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/FlightControlWarningStateConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneWarningStateNtfyBean;", "Lautel/protocol/DroneCommandMessageOuterClass$DroneWarningStateNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/FlightControlWarningStateConvert.class */
public final class FlightControlWarningStateConvert extends IAutelConverter<DroneWarningStateNtfyBean, DroneCommandMessageOuterClass.DroneWarningStateNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DroneWarningStateNtfyBean(BatteryPowerWarning.SERIOUS, true, true, true, FlightControlTurnOnMotorStatusEnum.BARO_LOSS, true, true, true, true, true, IMUCalibratoionWarningEnum.CALCULATING, MainControllerNoflyZoneStatusEnum.FLY_INSIDE, CompassInterferenceLevelEnum.LEVEL2, true, true, true, true, true, true, true, true, 0, 2097152, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DroneWarningStateNtfyBean fromJsonStr2(@NotNull String str) {
        return (DroneWarningStateNtfyBean) n0.a(str, "str", str, DroneWarningStateNtfyBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public DroneWarningStateNtfyBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(DroneWarningStateNtfyBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DroneWarningStateNtfyBean droneWarningStateNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(droneWarningStateNtfyBean, "bean");
        DroneCommandMessageOuterClass.DroneWarningStateNtfy.Builder builderNewBuilder = DroneCommandMessageOuterClass.DroneWarningStateNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(droneWarningStateNtfyBean, builderNewBuilder, droneWarningStateNtfyBean.getClass(), builderNewBuilder.getClass());
        DroneCommandMessageOuterClass.DroneWarningStateNtfy droneWarningStateNtfyM5399build = builderNewBuilder.m5399build();
        if (droneWarningStateNtfyM5399build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneWarningStateNtfyM5399build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneWarningStateNtfyBean unpack2(@Nullable Any any) {
        DroneWarningStateNtfyBean droneWarningStateNtfyBean;
        DroneCommandMessageOuterClass.DroneWarningStateNtfy droneWarningStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, DroneCommandMessageOuterClass.DroneWarningStateNtfy.class);
        if (droneWarningStateNtfyUnpackMessage == null) {
            droneWarningStateNtfyBean = null;
        } else {
            DroneWarningStateNtfyBean droneWarningStateNtfyBean2 = new DroneWarningStateNtfyBean(null, false, false, false, null, false, false, false, false, false, null, null, null, false, false, false, false, false, false, false, false, 0, 4194303, null);
            droneWarningStateNtfyBean2.setLowPowerWarning(BatteryPowerWarning.Companion.findEnum(droneWarningStateNtfyUnpackMessage.getLowPowerWarning()));
            droneWarningStateNtfyBean2.setBatteryOverheated(droneWarningStateNtfyUnpackMessage.getIsBatteryOverheated());
            droneWarningStateNtfyBean2.setBatteryLowTemperature(droneWarningStateNtfyUnpackMessage.getIsBatteryLowTemperature());
            droneWarningStateNtfyBean2.setBatteryVoltageDiff(droneWarningStateNtfyUnpackMessage.getIsBatteryVoltageDiff());
            droneWarningStateNtfyBean2.setTurnOnMotorError(FlightControlTurnOnMotorStatusEnum.Companion.findEnum(droneWarningStateNtfyUnpackMessage.getTurnOnMotorError()));
            droneWarningStateNtfyBean2.setIMUOverheated(droneWarningStateNtfyUnpackMessage.getIsIMUOverheated());
            droneWarningStateNtfyBean2.setStickLimited(droneWarningStateNtfyUnpackMessage.getIsStickLimited());
            droneWarningStateNtfyBean2.setHighWindWarning(droneWarningStateNtfyUnpackMessage.getHighWindWarning());
            droneWarningStateNtfyBean2.setHomePointNotAccurate(droneWarningStateNtfyUnpackMessage.getIsHomePointNotAccurate());
            droneWarningStateNtfyBean2.setOverloadWarning(droneWarningStateNtfyUnpackMessage.getOverloadWarning());
            droneWarningStateNtfyBean2.setImuCalibrationWarn(IMUCalibratoionWarningEnum.Companion.findEnum(droneWarningStateNtfyUnpackMessage.getImuCalibrationWarn()));
            droneWarningStateNtfyBean2.setNoFlyStatus(MainControllerNoflyZoneStatusEnum.Companion.findEnum(droneWarningStateNtfyUnpackMessage.getNoFlyStatus()));
            droneWarningStateNtfyBean2.setCompassInterferenceLevel(CompassInterferenceLevelEnum.Companion.findEnum(droneWarningStateNtfyUnpackMessage.getCompassInterferenceLevel()));
            droneWarningStateNtfyBean2.setReachMaxRange(droneWarningStateNtfyUnpackMessage.getIsReachMaxRange());
            droneWarningStateNtfyBean2.setNearMaxRange(droneWarningStateNtfyUnpackMessage.getIsNearMaxRange());
            droneWarningStateNtfyBean2.setReachMaxHeight(droneWarningStateNtfyUnpackMessage.getIsReachMaxHeight());
            droneWarningStateNtfyBean2.setGPSValid(droneWarningStateNtfyUnpackMessage.getIsGPSValid());
            droneWarningStateNtfyBean2.setCompassValid(droneWarningStateNtfyUnpackMessage.getIsCompassValid());
            droneWarningStateNtfyBean2.setVisionLimitedWhenDark(droneWarningStateNtfyUnpackMessage.getVisionLimitedWhenDark());
            droneWarningStateNtfyBean2.setInsufficientSpaceToPass(droneWarningStateNtfyUnpackMessage.getInsufficientSpaceToPass());
            droneWarningStateNtfyBean2.setFlyToOpenSpace(droneWarningStateNtfyUnpackMessage.getFlyToOpenSpace());
            droneWarningStateNtfyBean = droneWarningStateNtfyBean2;
        }
        return droneWarningStateNtfyBean;
    }
}
