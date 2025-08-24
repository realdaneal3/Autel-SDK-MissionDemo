package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.OtherMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean.RIDSetSelfIDBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.RidSelfIdEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/RidSetSelfIdConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/RIDSetSelfIDBean;", "Lautel/protocol/OtherMessage$RIDSetSelfID;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/RidSetSelfIdConvert.class */
public final class RidSetSelfIdConvert extends IAutelConverter<RIDSetSelfIDBean, OtherMessage.RIDSetSelfID> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new RIDSetSelfIDBean(RidSelfIdEnum.EXT_STATUS_DESC, "selfIDMsg"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RIDSetSelfIDBean fromJsonStr2(@NotNull String str) {
        RIDSetSelfIDBean rIDSetSelfIDBean;
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            RIDSetSelfIDBean rIDSetSelfIDBean2 = (RIDSetSelfIDBean) new Gson().fromJson(str, RIDSetSelfIDBean.class);
            rIDSetSelfIDBean = rIDSetSelfIDBean2;
            if (rIDSetSelfIDBean2.getSelfIDMsgType() == null) {
                rIDSetSelfIDBean.setSelfIDMsgType(RidSelfIdEnum.TXT_DESC);
            }
        } catch (Exception unused) {
            rIDSetSelfIDBean = rIDSetSelfIDBean;
            RIDSetSelfIDBean rIDSetSelfIDBean3 = new RIDSetSelfIDBean(null, null, 3, null);
        }
        return rIDSetSelfIDBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RIDSetSelfIDBean rIDSetSelfIDBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rIDSetSelfIDBean, "bean");
        OtherMessage.RIDSetSelfID.Builder builderNewBuilder = OtherMessage.RIDSetSelfID.newBuilder();
        builderNewBuilder.setSelfIDMsgType(rIDSetSelfIDBean.getSelfIDMsgType().getValue());
        builderNewBuilder.setSelfIDMsg(rIDSetSelfIDBean.getSelfIDMsg());
        OtherMessage.RIDSetSelfID rIDSetSelfIDM8883build = builderNewBuilder.m8883build();
        if (rIDSetSelfIDM8883build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rIDSetSelfIDM8883build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RIDSetSelfIDBean unpack2(@Nullable Any any) {
        RIDSetSelfIDBean rIDSetSelfIDBean;
        OtherMessage.RIDSetSelfID rIDSetSelfIDUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, OtherMessage.RIDSetSelfID.class);
        if (rIDSetSelfIDUnpackMessage == null) {
            rIDSetSelfIDBean = null;
        } else {
            RIDSetSelfIDBean rIDSetSelfIDBean2 = new RIDSetSelfIDBean(null, null, 3, null);
            rIDSetSelfIDBean2.setSelfIDMsgType(RidSelfIdEnum.Companion.findEnum(rIDSetSelfIDUnpackMessage.getSelfIDMsgType()));
            rIDSetSelfIDBean2.setSelfIDMsg(rIDSetSelfIDUnpackMessage.getSelfIDMsg());
            rIDSetSelfIDBean = rIDSetSelfIDBean2;
        }
        return rIDSetSelfIDBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
