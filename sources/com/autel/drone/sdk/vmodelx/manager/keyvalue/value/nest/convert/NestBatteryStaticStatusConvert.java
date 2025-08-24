package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestBatteryStaticStatusBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBatteryStaticStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestBatteryStaticStatusBean;", "Lautel/protocol/NestMessage$NestBatteryStaticStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestBatteryStaticStatusConvert.class */
public final class NestBatteryStaticStatusConvert extends IAutelConverter<NestBatteryStaticStatusBean, NestMessage.NestBatteryStaticStatusNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestBatteryStaticStatusBean fromJsonStr2(@NotNull String str) {
        return (NestBatteryStaticStatusBean) n0.a(str, "str", str, NestBatteryStaticStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestBatteryStaticStatusBean(0, 0, 0, 0, 0, 0, null, 127, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestBatteryStaticStatusBean nestBatteryStaticStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestBatteryStaticStatusBean, "bean");
        NestMessage.NestBatteryStaticStatusNtfy.Builder builderNewBuilder = NestMessage.NestBatteryStaticStatusNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestBatteryStaticStatusBean, builderNewBuilder, nestBatteryStaticStatusBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestBatteryStaticStatusNtfy nestBatteryStaticStatusNtfyM7517build = builderNewBuilder.m7517build();
        if (nestBatteryStaticStatusNtfyM7517build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestBatteryStaticStatusNtfyM7517build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestBatteryStaticStatusBean unpack2(@Nullable Any any) {
        NestBatteryStaticStatusBean nestBatteryStaticStatusBean;
        NestMessage.NestBatteryStaticStatusNtfy nestBatteryStaticStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestBatteryStaticStatusNtfy.class);
        if (nestBatteryStaticStatusNtfyUnpackMessage == null) {
            nestBatteryStaticStatusBean = null;
        } else {
            NestBatteryStaticStatusBean nestBatteryStaticStatusBean2 = new NestBatteryStaticStatusBean(0, 0, 0, 0, 0, 0, null, 127, null);
            nestBatteryStaticStatusBean2.setApp_ver(nestBatteryStaticStatusNtfyUnpackMessage.getAppVer());
            nestBatteryStaticStatusBean2.setBoot_ver(nestBatteryStaticStatusNtfyUnpackMessage.getBootVer());
            nestBatteryStaticStatusBean2.setHw_ver(nestBatteryStaticStatusNtfyUnpackMessage.getHwVer());
            nestBatteryStaticStatusBean2.setDesign_cap(nestBatteryStaticStatusNtfyUnpackMessage.getDesignCap());
            nestBatteryStaticStatusBean2.setCyc_cnt(nestBatteryStaticStatusNtfyUnpackMessage.getCycCnt());
            nestBatteryStaticStatusBean2.setSoh(nestBatteryStaticStatusNtfyUnpackMessage.getSoh());
            nestBatteryStaticStatusBean2.setSn(nestBatteryStaticStatusNtfyUnpackMessage.getSnList());
            nestBatteryStaticStatusBean = nestBatteryStaticStatusBean2;
        }
        return nestBatteryStaticStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
