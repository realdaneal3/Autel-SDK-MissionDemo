package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.RemoteControlMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.RCBandInfoTypeBean;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCBandInfoTypeConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RCBandInfoTypeBean;", "Lautel/protocol/RemoteControlMessage$RCBandInfoTypeNtfy;", "()V", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/RCBandInfoTypeConvert.class */
public final class RCBandInfoTypeConvert extends IAutelConverter<RCBandInfoTypeBean, RemoteControlMessage.RCBandInfoTypeNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RCBandInfoTypeBean rCBandInfoTypeBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rCBandInfoTypeBean, "bean");
        RemoteControlMessage.RCBandInfoTypeNtfy.Builder builderNewBuilder = RemoteControlMessage.RCBandInfoTypeNtfy.newBuilder();
        builderNewBuilder.setBandMode(rCBandInfoTypeBean.getBandMode());
        builderNewBuilder.setBandWidth(rCBandInfoTypeBean.getBandWidth());
        builderNewBuilder.setDistrict(rCBandInfoTypeBean.getDistrict());
        builderNewBuilder.setDisableSetBandMode(rCBandInfoTypeBean.getDisableSetBandMode());
        builderNewBuilder.setRCType(rCBandInfoTypeBean.getRCType());
        builderNewBuilder.setModemMode(rCBandInfoTypeBean.getModemMode());
        builderNewBuilder.setFccMode(rCBandInfoTypeBean.getFccMode());
        RemoteControlMessage.RCBandInfoTypeNtfy rCBandInfoTypeNtfyM8940build = builderNewBuilder.m8940build();
        if (rCBandInfoTypeNtfyM8940build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rCBandInfoTypeNtfyM8940build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RCBandInfoTypeBean unpack2(@Nullable Any any) {
        RCBandInfoTypeBean rCBandInfoTypeBean;
        RemoteControlMessage.RCBandInfoTypeNtfy rCBandInfoTypeNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RemoteControlMessage.RCBandInfoTypeNtfy.class);
        if (rCBandInfoTypeNtfyUnpackMessage == null) {
            rCBandInfoTypeBean = null;
        } else {
            RCBandInfoTypeBean rCBandInfoTypeBean2 = new RCBandInfoTypeBean(null, null, 0, 0, 0, 0, 0, 127, null);
            rCBandInfoTypeBean2.setBandMode(rCBandInfoTypeNtfyUnpackMessage.getBandMode());
            rCBandInfoTypeBean2.setBandWidth(rCBandInfoTypeNtfyUnpackMessage.getBandWidth());
            rCBandInfoTypeBean2.setDistrict(rCBandInfoTypeNtfyUnpackMessage.getDistrict());
            rCBandInfoTypeBean2.setDisableSetBandMode(rCBandInfoTypeNtfyUnpackMessage.getDisableSetBandMode());
            rCBandInfoTypeBean2.setRCType(rCBandInfoTypeNtfyUnpackMessage.getRCType());
            rCBandInfoTypeBean2.setModemMode(rCBandInfoTypeNtfyUnpackMessage.getModemMode());
            rCBandInfoTypeBean2.setFccMode(rCBandInfoTypeNtfyUnpackMessage.getFccMode());
            rCBandInfoTypeBean = rCBandInfoTypeBean2;
        }
        return rCBandInfoTypeBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
