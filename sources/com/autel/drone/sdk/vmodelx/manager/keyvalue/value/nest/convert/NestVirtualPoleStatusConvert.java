package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.convert;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.NestMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean.NestVirtualPoleStatusBean;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestVirtualPoleStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestVirtualPoleStatusBean;", "Lautel/protocol/NestMessage$NestVirtualPoleStateNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/convert/NestVirtualPoleStatusConvert.class */
public final class NestVirtualPoleStatusConvert extends IAutelConverter<NestVirtualPoleStatusBean, NestMessage.NestVirtualPoleStateNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestVirtualPoleStatusBean fromJsonStr2(@NotNull String str) {
        return (NestVirtualPoleStatusBean) n0.a(str, "str", str, NestVirtualPoleStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new NestVirtualPoleStatusBean(0, 0, 0, 0, 0, 0, 0, 127, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestVirtualPoleStatusBean nestVirtualPoleStatusBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(nestVirtualPoleStatusBean, "bean");
        NestMessage.NestVirtualPoleStateNtfy.Builder builderNewBuilder = NestMessage.NestVirtualPoleStateNtfy.newBuilder();
        builderNewBuilder.setLeftHorizontalValue(nestVirtualPoleStatusBean.getLeftHorizontalValue());
        builderNewBuilder.setLeftVerticalValue(nestVirtualPoleStatusBean.getLeftVerticalValue());
        builderNewBuilder.setRightHorizontalValue(nestVirtualPoleStatusBean.getRightHorizontalValue());
        builderNewBuilder.setRightVerticalValue(nestVirtualPoleStatusBean.getRightVerticalValue());
        builderNewBuilder.setGimbalPitch(nestVirtualPoleStatusBean.getGimbalPitch());
        builderNewBuilder.setGeneralKey(nestVirtualPoleStatusBean.getGeneralKey());
        builderNewBuilder.setCombinedKey(nestVirtualPoleStatusBean.getCombinedKey());
        NestMessage.NestVirtualPoleStateNtfy nestVirtualPoleStateNtfyM8128build = builderNewBuilder.m8128build();
        if (nestVirtualPoleStateNtfyM8128build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestVirtualPoleStateNtfyM8128build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestVirtualPoleStatusBean unpack2(@Nullable Any any) {
        NestVirtualPoleStatusBean nestVirtualPoleStatusBean;
        NestMessage.NestVirtualPoleStateNtfy nestVirtualPoleStateNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, NestMessage.NestVirtualPoleStateNtfy.class);
        if (nestVirtualPoleStateNtfyUnpackMessage == null) {
            nestVirtualPoleStatusBean = null;
        } else {
            NestVirtualPoleStatusBean nestVirtualPoleStatusBean2 = new NestVirtualPoleStatusBean(0, 0, 0, 0, 0, 0, 0, 127, null);
            nestVirtualPoleStatusBean2.setLeftHorizontalValue(nestVirtualPoleStateNtfyUnpackMessage.getLeftHorizontalValue());
            nestVirtualPoleStatusBean2.setLeftVerticalValue(nestVirtualPoleStateNtfyUnpackMessage.getLeftVerticalValue());
            nestVirtualPoleStatusBean2.setRightHorizontalValue(nestVirtualPoleStateNtfyUnpackMessage.getRightHorizontalValue());
            nestVirtualPoleStatusBean2.setRightVerticalValue(nestVirtualPoleStateNtfyUnpackMessage.getRightVerticalValue());
            nestVirtualPoleStatusBean2.setGimbalPitch(nestVirtualPoleStateNtfyUnpackMessage.getGimbalPitch());
            nestVirtualPoleStatusBean2.setGeneralKey(nestVirtualPoleStateNtfyUnpackMessage.getGeneralKey());
            nestVirtualPoleStatusBean2.setCombinedKey(nestVirtualPoleStateNtfyUnpackMessage.getCombinedKey());
            nestVirtualPoleStatusBean = nestVirtualPoleStatusBean2;
        }
        return nestVirtualPoleStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
