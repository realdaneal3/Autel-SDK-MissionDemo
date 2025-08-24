package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkCommandBean;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkCommandConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkCommandBean;", "Lautel/protocol/RtkMessage$RtkCommand;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkCommandConvert.class */
public final class RtkCommandConvert extends IAutelConverter<RtkCommandBean, RtkMessage.RtkCommand> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RtkCommandBean fromJsonStr(@NotNull String str) {
        return (RtkCommandBean) n0.a(str, "str", str, RtkCommandBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RtkCommandBean rtkCommandBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rtkCommandBean, "bean");
        RtkMessage.RtkCommand.Builder builderNewBuilder = RtkMessage.RtkCommand.newBuilder();
        builderNewBuilder.setRtkSwitch(rtkCommandBean.getRtkSwitch());
        RtkMessage.RtkCommand rtkCommandM9318build = builderNewBuilder.m9318build();
        if (rtkCommandM9318build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rtkCommandM9318build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RtkCommandBean unpack2(@Nullable Any any) {
        RtkCommandBean rtkCommandBean;
        RtkMessage.RtkCommand rtkCommandUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.RtkCommand.class);
        if (rtkCommandUnpackMessage == null) {
            rtkCommandBean = null;
        } else {
            RtkCommandBean rtkCommandBean2 = new RtkCommandBean(false, 1, null);
            rtkCommandBean2.setRtkSwitch(rtkCommandUnpackMessage.getRtkSwitch());
            rtkCommandBean = rtkCommandBean2;
        }
        return rtkCommandBean;
    }
}
