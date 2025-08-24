package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestMotorDriverStatusBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestMotorDriverStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestMotorDriverStatusBean;", "Lautel/protocol/NestMessage$NestMotorDriverStateNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestMotorDriverStatusConvert.class */
public final class NestMotorDriverStatusConvert extends IAutelConverter<NestMotorDriverStatusBean, NestMessage.NestMotorDriverStateNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestMotorDriverStatusBean fromJsonStr2(@NotNull String str) {
        return (NestMotorDriverStatusBean) n0.a(str, "str", str, NestMotorDriverStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestMotorDriverStatusBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestMotorDriverStatusBean nestMotorDriverStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestMotorDriverStatusBean, "bean");
        NestMessage.NestMotorDriverStateNtfy.Builder builderNewBuilder = NestMessage.NestMotorDriverStateNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestMotorDriverStatusBean, builderNewBuilder, nestMotorDriverStatusBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestMotorDriverStateNtfy nestMotorDriverStateNtfyM7752build = builderNewBuilder.m7752build();
        if (nestMotorDriverStateNtfyM7752build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestMotorDriverStateNtfyM7752build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestMotorDriverStatusBean unpack2(@Nullable Any any) {
        NestMotorDriverStatusBean nestMotorDriverStatusBean;
        NestMessage.NestMotorDriverStateNtfy nestMotorDriverStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestMotorDriverStateNtfy.class);
        if (nestMotorDriverStateNtfyUnpackMessage == null) {
            nestMotorDriverStatusBean = null;
        } else {
            NestMotorDriverStatusBean nestMotorDriverStatusBean2 = new NestMotorDriverStatusBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null);
            nestMotorDriverStatusBean2.setDoor_status(nestMotorDriverStateNtfyUnpackMessage.getDoorStatus());
            nestMotorDriverStatusBean2.setDoor_angle(nestMotorDriverStateNtfyUnpackMessage.getDoorAngle());
            nestMotorDriverStatusBean2.setDoor_limit_sw_status(nestMotorDriverStateNtfyUnpackMessage.getDoorLimitSwStatus());
            nestMotorDriverStatusBean2.setXbar_status(nestMotorDriverStateNtfyUnpackMessage.getXbarStatus());
            nestMotorDriverStatusBean2.setXbar_angle(nestMotorDriverStateNtfyUnpackMessage.getXbarAngle());
            nestMotorDriverStatusBean2.setXbar_limit_sw_status(nestMotorDriverStateNtfyUnpackMessage.getXbarLimitSwStatus());
            nestMotorDriverStatusBean2.setYbar_status(nestMotorDriverStateNtfyUnpackMessage.getYbarStatus());
            nestMotorDriverStatusBean2.setYbar_angle(nestMotorDriverStateNtfyUnpackMessage.getYbarAngle());
            nestMotorDriverStatusBean2.setYbar_limit_sw_status(nestMotorDriverStateNtfyUnpackMessage.getYbarLimitSwStatus());
            nestMotorDriverStatusBean2.setZbar_status(nestMotorDriverStateNtfyUnpackMessage.getZbarStatus());
            nestMotorDriverStatusBean2.setZbar_angle(nestMotorDriverStateNtfyUnpackMessage.getZbarAngle());
            nestMotorDriverStatusBean2.setZbar_limit_sw_status(nestMotorDriverStateNtfyUnpackMessage.getZbarLimitSwStatus());
            nestMotorDriverStatusBean = nestMotorDriverStatusBean2;
        }
        return nestMotorDriverStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
