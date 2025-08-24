package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkRtcmDataBean;
import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/AutelRtkRtcmDataConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkRtcmDataBean;", "Lautel/protocol/RtkMessage$RtkRtcmData;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/AutelRtkRtcmDataConvert.class */
public final class AutelRtkRtcmDataConvert extends IAutelConverter<RtkRtcmDataBean, RtkMessage.RtkRtcmData> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public RtkRtcmDataBean fromJsonStr(@NotNull String str) {
        return (RtkRtcmDataBean) n0.a(str, "str", str, RtkRtcmDataBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RtkRtcmDataBean rtkRtcmDataBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rtkRtcmDataBean, "bean");
        RtkMessage.RtkRtcmData.Builder builderNewBuilder = RtkMessage.RtkRtcmData.newBuilder();
        builderNewBuilder.setRtcmData(rtkRtcmDataBean.getRtcmData());
        builderNewBuilder.setRtcmPackageCnt(rtkRtcmDataBean.getRtcmPackageCnt());
        builderNewBuilder.setRtcmSource(rtkRtcmDataBean.getRtcmSource());
        builderNewBuilder.setRtcmPackageIdx(rtkRtcmDataBean.getRtcmPackageIdx());
        builderNewBuilder.setRtcmPackageSerial(rtkRtcmDataBean.getRtcmPackageSerial());
        RtkMessage.RtkRtcmData rtkRtcmDataM9459build = builderNewBuilder.m9459build();
        if (rtkRtcmDataM9459build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rtkRtcmDataM9459build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RtkRtcmDataBean unpack2(@Nullable Any any) {
        RtkRtcmDataBean rtkRtcmDataBean;
        RtkMessage.RtkRtcmData rtkRtcmDataUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.RtkRtcmData.class);
        if (rtkRtcmDataUnpackMessage == null) {
            rtkRtcmDataBean = null;
        } else {
            RtkRtcmDataBean rtkRtcmDataBean2 = new RtkRtcmDataBean(0, 0, 0, 0, null, 31, null);
            ByteString rtcmData = rtkRtcmDataUnpackMessage.getRtcmData();
            Intrinsics.checkNotNullExpressionValue(rtcmData, "it.rtcmData");
            rtkRtcmDataBean2.setRtcmData(rtcmData);
            rtkRtcmDataBean2.setRtcmPackageSerial(rtkRtcmDataUnpackMessage.getRtcmPackageSerial());
            rtkRtcmDataBean2.setRtcmPackageCnt(rtkRtcmDataUnpackMessage.getRtcmPackageCnt());
            rtkRtcmDataBean2.setRtcmSource(rtkRtcmDataUnpackMessage.getRtcmSource());
            rtkRtcmDataBean2.setRtcmPackageIdx(rtkRtcmDataUnpackMessage.getRtcmPackageIdx());
            rtkRtcmDataBean = rtkRtcmDataBean2;
        }
        return rtkRtcmDataBean;
    }
}
