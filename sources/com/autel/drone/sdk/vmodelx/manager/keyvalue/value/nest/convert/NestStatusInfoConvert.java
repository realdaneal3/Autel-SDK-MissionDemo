package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.AtmosStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.BatteryStandbyStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.BatteryStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.ChargeStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.FanStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.LedStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.MotorStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.MpuStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestStatusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.PowerStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.SystemMode;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.TecStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.TemperatureStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.WaterStatus;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestStatusInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestStatusInfoBean;", "Lautel/protocol/NestMessage$NestStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestStatusInfoConvert.class */
public final class NestStatusInfoConvert extends IAutelConverter<NestStatusInfoBean, NestMessage.NestStatusNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestStatusInfoBean fromJsonStr2(@NotNull String str) {
        return (NestStatusInfoBean) n0.a(str, "str", str, NestStatusInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestStatusInfoBean(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestStatusInfoBean nestStatusInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestStatusInfoBean, "bean");
        NestMessage.NestStatusNtfy.Builder builderNewBuilder = NestMessage.NestStatusNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestStatusInfoBean, builderNewBuilder, nestStatusInfoBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestStatusNtfy nestStatusNtfyM7940build = builderNewBuilder.m7940build();
        if (nestStatusNtfyM7940build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestStatusNtfyM7940build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestStatusInfoBean unpack2(@Nullable Any any) {
        NestStatusInfoBean nestStatusInfoBean;
        NestMessage.NestStatusNtfy nestStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestStatusNtfy.class);
        if (nestStatusNtfyUnpackMessage == null) {
            nestStatusInfoBean = null;
        } else {
            NestStatusInfoBean nestStatusInfoBean2 = new NestStatusInfoBean(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
            nestStatusInfoBean2.setPower(new PowerStatus(nestStatusNtfyUnpackMessage.getPower().getErrCode(), nestStatusNtfyUnpackMessage.getPower().getStatus()));
            NestMessage.NestStatusNtfy nestStatusNtfy = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setUav(new BatteryStatus(nestStatusNtfyUnpackMessage.getUav().getErrCode(), nestStatusNtfy.getUav().getPowerStatus(), nestStatusNtfy.getUav().getPosStatus(), nestStatusNtfy.getUav().getChargeStatus()));
            NestMessage.NestStatusNtfy nestStatusNtfy2 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setChg0(new ChargeStatus(nestStatusNtfyUnpackMessage.getChg0().getErrCode(), nestStatusNtfy2.getChg0().getStatus(), nestStatusNtfy2.getChg0().getIbusLimit(), nestStatusNtfy2.getChg0().getIbatLimit(), nestStatusNtfy2.getChg0().getVbus(), nestStatusNtfy2.getChg0().getVbat(), nestStatusNtfy2.getChg0().getIbus(), nestStatusNtfy2.getChg0().getIbat()));
            NestMessage.NestStatusNtfy nestStatusNtfy3 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setChg1(new ChargeStatus(nestStatusNtfyUnpackMessage.getChg1().getErrCode(), nestStatusNtfy3.getChg1().getStatus(), nestStatusNtfy3.getChg1().getIbusLimit(), nestStatusNtfy3.getChg1().getIbatLimit(), nestStatusNtfy3.getChg1().getVbus(), nestStatusNtfy3.getChg1().getVbat(), nestStatusNtfy3.getChg1().getIbus(), nestStatusNtfy3.getChg1().getIbat()));
            nestStatusInfoBean2.setBat_stby(new BatteryStandbyStatus(nestStatusNtfyUnpackMessage.getBatStby().getErrCode()));
            nestStatusInfoBean2.setMotor(new MotorStatus(nestStatusNtfyUnpackMessage.getMotor().getErrCode()));
            NestMessage.NestStatusNtfy nestStatusNtfy4 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setTemp0(new TemperatureStatus(nestStatusNtfyUnpackMessage.getTemp0().getErrCode(), nestStatusNtfy4.getTemp0().getTemperature(), nestStatusNtfy4.getTemp0().getHumidity(), nestStatusNtfy4.getTemp0().getSurfaceTemperature()));
            NestMessage.NestStatusNtfy nestStatusNtfy5 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setTemp1(new TemperatureStatus(nestStatusNtfyUnpackMessage.getTemp1().getErrCode(), nestStatusNtfy5.getTemp1().getTemperature(), nestStatusNtfy5.getTemp1().getHumidity(), nestStatusNtfy5.getTemp1().getSurfaceTemperature()));
            NestMessage.NestStatusNtfy nestStatusNtfy6 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setAtmos(new AtmosStatus(nestStatusNtfyUnpackMessage.getAtmos().getErrCode(), nestStatusNtfy6.getAtmos().getPressure(), nestStatusNtfy6.getAtmos().getTemperature(), nestStatusNtfy6.getAtmos().getHumidity(), nestStatusNtfy6.getAtmos().getWindSpeed(), nestStatusNtfy6.getAtmos().getWindDir(), nestStatusNtfy6.getAtmos().getRainfall()));
            nestStatusInfoBean2.setMpu(new MpuStatus(nestStatusNtfyUnpackMessage.getMpu().getErrCode(), nestStatusNtfyUnpackMessage.getMpu().getAlarmFlag()));
            nestStatusInfoBean2.setWater(new WaterStatus(nestStatusNtfyUnpackMessage.getWater().getErrCode(), nestStatusNtfyUnpackMessage.getWater().getAlarmFlag()));
            NestMessage.NestStatusNtfy nestStatusNtfy7 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setTec(new TecStatus(nestStatusNtfyUnpackMessage.getTec().getErrCode(), nestStatusNtfy7.getTec().getAlertCode(), nestStatusNtfy7.getTec().getWorkSta(), nestStatusNtfy7.getTec().getIfanSta(), nestStatusNtfy7.getTec().getEfanSta(), nestStatusNtfy7.getTec().getCmpSta(), nestStatusNtfy7.getTec().getIwTemp(), nestStatusNtfy7.getTec().getPumpSta(), nestStatusNtfy7.getTec().getExtTemp(), nestStatusNtfy7.getTec().getCdsTemp(), nestStatusNtfy7.getTec().getEvatTemp(), nestStatusNtfy7.getTec().getIfanRpm(), nestStatusNtfy7.getTec().getEfanRpm(), nestStatusNtfy7.getTec().getAcInVol(), nestStatusNtfy7.getTec().getDcInVol(), nestStatusNtfy7.getTec().getAcCurrent(), nestStatusNtfy7.getTec().getDevRuntime(), nestStatusNtfy7.getTec().getCmpRuntime(), nestStatusNtfy7.getTec().getIfanRuntime(), nestStatusNtfy7.getTec().getCmpRunCnt(), nestStatusNtfy7.getTec().getDcCurrent(), nestStatusNtfy7.getTec().getDcWatt(), nestStatusNtfy7.getTec().getAcWatt(), nestStatusNtfy7.getTec().getSrfgrtCap(), nestStatusNtfy7.getTec().getTec1BaseCurrent(), nestStatusNtfy7.getTec().getTec1Current(), nestStatusNtfy7.getTec().getTec2BaseCurrent(), nestStatusNtfy7.getTec().getTec2Current(), nestStatusNtfy7.getTec().getDuty()));
            nestStatusInfoBean2.setLed(new LedStatus(nestStatusNtfyUnpackMessage.getLed().getLandLed()));
            nestStatusInfoBean2.setSys_mode(new SystemMode(nestStatusNtfyUnpackMessage.getSysMode().getAutoMode(), nestStatusNtfyUnpackMessage.getSysMode().getChgMode()));
            NestMessage.NestStatusNtfy nestStatusNtfy8 = nestStatusNtfyUnpackMessage;
            nestStatusInfoBean2.setFan_status(new FanStatus(nestStatusNtfyUnpackMessage.getFanStatus().getErrorCode(), nestStatusNtfy8.getFanStatus().getFan1234RpmPercent(), nestStatusNtfy8.getFanStatus().getFan56RpmPercent(), nestStatusNtfy8.getFanStatus().getFan78RpmPercent(), nestStatusNtfy8.getFanStatus().getRpmList()));
            nestStatusInfoBean = nestStatusInfoBean2;
        }
        return nestStatusInfoBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
