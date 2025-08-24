package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestSystemSelfCheckBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestSystemSelfCheckConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemSelfCheckBean;", "Lautel/protocol/NestMessage$NestCheckStatusNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestSystemSelfCheckConvert.class */
public final class NestSystemSelfCheckConvert extends IAutelConverter<NestSystemSelfCheckBean, NestMessage.NestCheckStatusNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestSystemSelfCheckBean fromJsonStr2(@NotNull String str) {
        return (NestSystemSelfCheckBean) n0.a(str, "str", str, NestSystemSelfCheckBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestSystemSelfCheckBean(0, 0, 0, 7, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestSystemSelfCheckBean nestSystemSelfCheckBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(nestSystemSelfCheckBean, "bean");
        NestMessage.NestCheckStatusNtfy.Builder builderNewBuilder = NestMessage.NestCheckStatusNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(nestSystemSelfCheckBean, builderNewBuilder, nestSystemSelfCheckBean.getClass(), builderNewBuilder.getClass());
        NestMessage.NestCheckStatusNtfy nestCheckStatusNtfyM7658build = builderNewBuilder.m7658build();
        if (nestCheckStatusNtfyM7658build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestCheckStatusNtfyM7658build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestSystemSelfCheckBean unpack2(@Nullable Any any) {
        NestSystemSelfCheckBean nestSystemSelfCheckBean;
        NestMessage.NestCheckStatusNtfy nestCheckStatusNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestCheckStatusNtfy.class);
        if (nestCheckStatusNtfyUnpackMessage == null) {
            nestSystemSelfCheckBean = null;
        } else {
            NestSystemSelfCheckBean nestSystemSelfCheckBean2 = new NestSystemSelfCheckBean(0, 0, 0, 7, null);
            nestSystemSelfCheckBean2.setNest_result(nestCheckStatusNtfyUnpackMessage.getNestResult());
            nestSystemSelfCheckBean2.setFan_result(nestCheckStatusNtfyUnpackMessage.getFanResult());
            nestSystemSelfCheckBean2.setSelf_check(nestCheckStatusNtfyUnpackMessage.getSelfCheck());
            nestSystemSelfCheckBean = nestSystemSelfCheckBean2;
        }
        return nestSystemSelfCheckBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
