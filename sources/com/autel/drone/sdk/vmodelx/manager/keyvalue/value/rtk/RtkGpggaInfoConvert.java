package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkGpggaInfoBean;
import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkGpggaInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkGpggaInfoBean;", "Lautel/protocol/RtkMessage$RtkGpggaInfo;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/RtkGpggaInfoConvert.class */
public final class RtkGpggaInfoConvert extends IAutelConverter<RtkGpggaInfoBean, RtkMessage.RtkGpggaInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RtkGpggaInfoBean fromJsonStr(@NotNull String str) {
        return (RtkGpggaInfoBean) n0.a(str, "str", str, RtkGpggaInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RtkGpggaInfoBean rtkGpggaInfoBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rtkGpggaInfoBean, "bean");
        RtkMessage.RtkGpggaInfo.Builder builderNewBuilder = RtkMessage.RtkGpggaInfo.newBuilder();
        builderNewBuilder.setGpggaPackageCnt(rtkGpggaInfoBean.getGpggaPackageCnt());
        builderNewBuilder.setGpggaPackageIdx(rtkGpggaInfoBean.getGpggaPackageIdxval());
        builderNewBuilder.setGpggaData(rtkGpggaInfoBean.getGpggaData());
        RtkMessage.RtkGpggaInfo rtkGpggaInfoM9365build = builderNewBuilder.m9365build();
        if (rtkGpggaInfoM9365build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rtkGpggaInfoM9365build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RtkGpggaInfoBean unpack2(@Nullable Any any) {
        RtkGpggaInfoBean rtkGpggaInfoBean;
        RtkMessage.RtkGpggaInfo rtkGpggaInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.RtkGpggaInfo.class);
        if (rtkGpggaInfoUnpackMessage == null) {
            rtkGpggaInfoBean = null;
        } else {
            RtkGpggaInfoBean rtkGpggaInfoBean2 = new RtkGpggaInfoBean(0, 0, null, 7, null);
            ByteString gpggaData = rtkGpggaInfoUnpackMessage.getGpggaData();
            Intrinsics.checkNotNullExpressionValue(gpggaData, "it.gpggaData");
            rtkGpggaInfoBean2.setGpggaData(gpggaData);
            rtkGpggaInfoBean2.setGpggaPackageIdxval(rtkGpggaInfoUnpackMessage.getGpggaPackageIdx());
            rtkGpggaInfoBean2.setGpggaPackageCnt(rtkGpggaInfoUnpackMessage.getGpggaPackageCnt());
            rtkGpggaInfoBean = rtkGpggaInfoBean2;
        }
        return rtkGpggaInfoBean;
    }
}
