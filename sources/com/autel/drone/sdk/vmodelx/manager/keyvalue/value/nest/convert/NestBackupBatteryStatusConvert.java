package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBackupBatteryStatusBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBackupBatteryStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBackupBatteryStatusBean;", "Lautel/protocol/NestMessage$NestBackupBatteryStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBackupBatteryStatusConvert.class */
public final class NestBackupBatteryStatusConvert extends IAutelConverter<NestBackupBatteryStatusBean, NestMessage.NestBackupBatteryStatusNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestBackupBatteryStatusBean fromJsonStr2(@NotNull String str) {
        return (NestBackupBatteryStatusBean) n0.a(str, "str", str, NestBackupBatteryStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestBackupBatteryStatusBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, 262143, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestBackupBatteryStatusBean nestBackupBatteryStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestBackupBatteryStatusBean, "bean");
        NestMessage.NestBackupBatteryStatusNtfy.Builder builderNewBuilder = NestMessage.NestBackupBatteryStatusNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestBackupBatteryStatusBean, builderNewBuilder, nestBackupBatteryStatusBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestBackupBatteryStatusNtfy nestBackupBatteryStatusNtfyM7470build = builderNewBuilder.m7470build();
        if (nestBackupBatteryStatusNtfyM7470build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestBackupBatteryStatusNtfyM7470build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestBackupBatteryStatusBean unpack2(@Nullable Any any) {
        NestBackupBatteryStatusBean nestBackupBatteryStatusBean;
        NestMessage.NestBackupBatteryStatusNtfy nestBackupBatteryStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestBackupBatteryStatusNtfy.class);
        if (nestBackupBatteryStatusNtfyUnpackMessage == null) {
            nestBackupBatteryStatusBean = null;
        } else {
            NestBackupBatteryStatusBean nestBackupBatteryStatusBean2 = new NestBackupBatteryStatusBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, 262143, null);
            nestBackupBatteryStatusBean2.setVoltage(nestBackupBatteryStatusNtfyUnpackMessage.getVoltage());
            nestBackupBatteryStatusBean2.setCurrent(nestBackupBatteryStatusNtfyUnpackMessage.getCurrent());
            nestBackupBatteryStatusBean2.setRemain_cap(nestBackupBatteryStatusNtfyUnpackMessage.getRemainCap());
            nestBackupBatteryStatusBean2.setRsoc(nestBackupBatteryStatusNtfyUnpackMessage.getRsoc());
            nestBackupBatteryStatusBean2.setCell_num(nestBackupBatteryStatusNtfyUnpackMessage.getCellNum());
            nestBackupBatteryStatusBean2.setDesign_cap(nestBackupBatteryStatusNtfyUnpackMessage.getDesignCap());
            nestBackupBatteryStatusBean2.setCycle_cnt(nestBackupBatteryStatusNtfyUnpackMessage.getCycleCnt());
            nestBackupBatteryStatusBean2.setManus_date(nestBackupBatteryStatusNtfyUnpackMessage.getManusDate());
            nestBackupBatteryStatusBean2.setBalance_sta_l(nestBackupBatteryStatusNtfyUnpackMessage.getBalanceStaL());
            nestBackupBatteryStatusBean2.setBalance_sta_h(nestBackupBatteryStatusNtfyUnpackMessage.getBalanceStaH());
            nestBackupBatteryStatusBean2.setProtect_sta(nestBackupBatteryStatusNtfyUnpackMessage.getProtectSta());
            nestBackupBatteryStatusBean2.setSoft_ver(nestBackupBatteryStatusNtfyUnpackMessage.getSoftVer());
            nestBackupBatteryStatusBean2.setFet_sta(nestBackupBatteryStatusNtfyUnpackMessage.getFetSta());
            nestBackupBatteryStatusBean2.setNtc_num(nestBackupBatteryStatusNtfyUnpackMessage.getNtcNum());
            nestBackupBatteryStatusBean2.setTemperature(nestBackupBatteryStatusNtfyUnpackMessage.getTemperatureList());
            nestBackupBatteryStatusBean2.setBat_cell_voltage(nestBackupBatteryStatusNtfyUnpackMessage.getBatCellVoltageList());
            nestBackupBatteryStatusBean = nestBackupBatteryStatusBean2;
        }
        return nestBackupBatteryStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
