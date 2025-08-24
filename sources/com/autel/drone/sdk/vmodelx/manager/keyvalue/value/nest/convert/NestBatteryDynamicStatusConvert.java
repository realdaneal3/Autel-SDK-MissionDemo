package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryDynamicStatusBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBatteryDynamicStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryDynamicStatusBean;", "Lautel/protocol/NestMessage$NestBatteryStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBatteryDynamicStatusConvert.class */
public final class NestBatteryDynamicStatusConvert extends IAutelConverter<NestBatteryDynamicStatusBean, NestMessage.NestBatteryStatusNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestBatteryDynamicStatusBean fromJsonStr2(@NotNull String str) {
        return (NestBatteryDynamicStatusBean) n0.a(str, "str", str, NestBatteryDynamicStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestBatteryDynamicStatusBean(0, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 2047, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestBatteryDynamicStatusBean, "bean");
        NestMessage.NestBatteryStatusNtfy.Builder builderNewBuilder = NestMessage.NestBatteryStatusNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestBatteryDynamicStatusBean, builderNewBuilder, nestBatteryDynamicStatusBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestBatteryStatusNtfy nestBatteryStatusNtfyM7564build = builderNewBuilder.m7564build();
        if (nestBatteryStatusNtfyM7564build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestBatteryStatusNtfyM7564build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestBatteryDynamicStatusBean unpack2(@Nullable Any any) {
        NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean;
        NestMessage.NestBatteryStatusNtfy nestBatteryStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestBatteryStatusNtfy.class);
        if (nestBatteryStatusNtfyUnpackMessage == null) {
            nestBatteryDynamicStatusBean = null;
        } else {
            NestBatteryDynamicStatusBean nestBatteryDynamicStatusBean2 = new NestBatteryDynamicStatusBean(0, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 2047, null);
            nestBatteryDynamicStatusBean2.setStatus(nestBatteryStatusNtfyUnpackMessage.getStatus());
            nestBatteryDynamicStatusBean2.setSafe_status(nestBatteryStatusNtfyUnpackMessage.getSafeStatus());
            nestBatteryDynamicStatusBean2.setVoltage(nestBatteryStatusNtfyUnpackMessage.getVoltage());
            nestBatteryDynamicStatusBean2.setCurrent(nestBatteryStatusNtfyUnpackMessage.getCurrent());
            nestBatteryDynamicStatusBean2.setRemain_cap(nestBatteryStatusNtfyUnpackMessage.getRemainCap());
            nestBatteryDynamicStatusBean2.setFull_cap(nestBatteryStatusNtfyUnpackMessage.getFullCap());
            nestBatteryDynamicStatusBean2.setTemperature(nestBatteryStatusNtfyUnpackMessage.getTemperature());
            nestBatteryDynamicStatusBean2.setCell_vol(nestBatteryStatusNtfyUnpackMessage.getCellVolList());
            nestBatteryDynamicStatusBean2.setRsoc(nestBatteryStatusNtfyUnpackMessage.getRsoc());
            nestBatteryDynamicStatusBean2.setCell_num(nestBatteryStatusNtfyUnpackMessage.getCellNum());
            nestBatteryDynamicStatusBean2.setRemain_time(nestBatteryStatusNtfyUnpackMessage.getRemainTime());
            nestBatteryDynamicStatusBean = nestBatteryDynamicStatusBean2;
        }
        return nestBatteryDynamicStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
