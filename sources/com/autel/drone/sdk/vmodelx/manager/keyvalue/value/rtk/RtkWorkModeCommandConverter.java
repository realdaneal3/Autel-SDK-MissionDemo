package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkWorkModeCommandBean;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkWorkModeCommandConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkWorkModeCommandBean;", "Lautel/protocol/RtkMessage$RtkWorkModeCommand;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkWorkModeCommandConverter.class */
public final class RtkWorkModeCommandConverter extends IAutelConverter<RtkWorkModeCommandBean, RtkMessage.RtkWorkModeCommand> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RtkWorkModeCommandBean fromJsonStr(@NotNull String str) {
        return (RtkWorkModeCommandBean) n0.a(str, "str", str, RtkWorkModeCommandBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RtkWorkModeCommandBean rtkWorkModeCommandBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rtkWorkModeCommandBean, "bean");
        RtkMessage.RtkWorkModeCommand.Builder builderNewBuilder = RtkMessage.RtkWorkModeCommand.newBuilder();
        builderNewBuilder.setLatitude(rtkWorkModeCommandBean.getLatitude());
        builderNewBuilder.setLongitude(rtkWorkModeCommandBean.getLongitude());
        builderNewBuilder.setAltitude(rtkWorkModeCommandBean.getAltitude());
        builderNewBuilder.setWorkMode(rtkWorkModeCommandBean.getWorkMode());
        RtkMessage.RtkWorkModeCommand rtkWorkModeCommandM9506build = builderNewBuilder.m9506build();
        if (rtkWorkModeCommandM9506build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rtkWorkModeCommandM9506build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RtkWorkModeCommandBean unpack2(@Nullable Any any) {
        RtkWorkModeCommandBean rtkWorkModeCommandBean;
        RtkMessage.RtkWorkModeCommand rtkWorkModeCommandUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.RtkWorkModeCommand.class);
        if (rtkWorkModeCommandUnpackMessage == null) {
            rtkWorkModeCommandBean = null;
        } else {
            RtkWorkModeCommandBean rtkWorkModeCommandBean2 = new RtkWorkModeCommandBean(0, 0.0d, 0.0d, 0.0d, 15, null);
            rtkWorkModeCommandBean2.setLatitude(rtkWorkModeCommandUnpackMessage.getLatitude());
            rtkWorkModeCommandBean2.setLongitude(rtkWorkModeCommandUnpackMessage.getLongitude());
            rtkWorkModeCommandBean2.setWorkMode(rtkWorkModeCommandUnpackMessage.getWorkMode());
            rtkWorkModeCommandBean2.setAltitude(rtkWorkModeCommandUnpackMessage.getAltitude());
            rtkWorkModeCommandBean = rtkWorkModeCommandBean2;
        }
        return rtkWorkModeCommandBean;
    }
}
