package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.OtherMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean.OperatorIdBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.RegionEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/OperatorIdConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/OperatorIdBean;", "Lautel/protocol/OtherMessage$OperatorIdInfo;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/OperatorIdConvert.class */
public final class OperatorIdConvert extends IAutelConverter<OperatorIdBean, OtherMessage.OperatorIdInfo> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new OperatorIdBean(RegionEnum.CHINA, "OperatorId"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public OperatorIdBean fromJsonStr2(@NotNull String str) {
        return (OperatorIdBean) n0.a(str, "str", str, OperatorIdBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull OperatorIdBean operatorIdBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(operatorIdBean, "bean");
        OtherMessage.OperatorIdInfo.Builder builderNewBuilder = OtherMessage.OperatorIdInfo.newBuilder();
        builderNewBuilder.setOperatorIdType(operatorIdBean.getOperatorIdType().getValue());
        builderNewBuilder.setOperatorId(operatorIdBean.getOperatorId());
        OtherMessage.OperatorIdInfo operatorIdInfoM8834build = builderNewBuilder.m8834build();
        if (operatorIdInfoM8834build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(operatorIdInfoM8834build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public OperatorIdBean unpack2(@Nullable Any any) {
        OperatorIdBean operatorIdBean;
        OtherMessage.OperatorIdInfo operatorIdInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, OtherMessage.OperatorIdInfo.class);
        if (operatorIdInfoUnpackMessage == null) {
            operatorIdBean = null;
        } else {
            OperatorIdBean operatorIdBean2 = new OperatorIdBean(null, null, 3, null);
            operatorIdBean2.setOperatorIdType(RegionEnum.Companion.findEnum(operatorIdInfoUnpackMessage.getOperatorIdType()));
            operatorIdBean2.setOperatorId(operatorIdInfoUnpackMessage.getOperatorId());
            operatorIdBean = operatorIdBean2;
        }
        return operatorIdBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
