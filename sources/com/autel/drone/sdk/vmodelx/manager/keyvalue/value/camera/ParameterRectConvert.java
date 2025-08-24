package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CommonMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ParameterRectBean;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ParameterRectConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ParameterRectBean;", "Lautel/protocol/CommonMessage$parameterRect;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ParameterRectConvert.class */
public final class ParameterRectConvert extends IAutelConverter<ParameterRectBean, CommonMessage.parameterRect> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new ParameterRectBean(50, 50, 25, 25));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(ParameterRectBean(50, 50, 25, 25))");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public ParameterRectBean fromJsonStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object objFromJson = new Gson().fromJson(str, ParameterRectBean.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(str, Par…eterRectBean::class.java)");
        return (ParameterRectBean) objFromJson;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ParameterRectBean parameterRectBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(parameterRectBean, "bean");
        CommonMessage.parameterRect.Builder builderNewBuilder = CommonMessage.parameterRect.newBuilder();
        builderNewBuilder.setX(parameterRectBean.getX());
        builderNewBuilder.setY(parameterRectBean.getY());
        builderNewBuilder.setW(parameterRectBean.getW());
        builderNewBuilder.setH(parameterRectBean.getH());
        CommonMessage.parameterRect parameterrectM4064build = builderNewBuilder.m4064build();
        if (parameterrectM4064build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(parameterrectM4064build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ParameterRectBean unpack2(@Nullable Any any) {
        ParameterRectBean parameterRectBean;
        CommonMessage.parameterRect parameterrectUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CommonMessage.parameterRect.class);
        if (parameterrectUnpackMessage == null) {
            parameterRectBean = null;
        } else {
            CommonMessage.parameterRect parameterrect = parameterrectUnpackMessage;
            parameterRectBean = new ParameterRectBean(parameterrect.getX(), parameterrect.getY(), parameterrect.getW(), parameterrect.getH());
        }
        return parameterRectBean;
    }
}
