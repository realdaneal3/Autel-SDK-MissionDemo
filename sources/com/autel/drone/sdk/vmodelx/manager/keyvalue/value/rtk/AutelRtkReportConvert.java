package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.RtkReportBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKCoordinateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.enums.RTKSignalEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/AutelRtkReportConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/RtkReportBean;", "Lautel/protocol/RtkMessage$RtkReportInfo;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/AutelRtkReportConvert.class */
public final class AutelRtkReportConvert extends IAutelConverter<RtkReportBean, RtkMessage.RtkReportInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public RtkReportBean fromJsonStr2(@NotNull String str) {
        return (RtkReportBean) n0.a(str, "str", str, RtkReportBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull RtkReportBean rtkReportBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(rtkReportBean, "bean");
        RtkMessage.RtkReportInfo.Builder builderNewBuilder = RtkMessage.RtkReportInfo.newBuilder();
        builderNewBuilder.setSolState(rtkReportBean.getSolState());
        builderNewBuilder.setPosType(rtkReportBean.getPosType());
        builderNewBuilder.setLat(rtkReportBean.getLat());
        builderNewBuilder.setLon(rtkReportBean.getLon());
        builderNewBuilder.setHgt(rtkReportBean.getHgt());
        builderNewBuilder.setLatSigma(rtkReportBean.getLatSigma());
        builderNewBuilder.setLonSigma(rtkReportBean.getLonSigma());
        builderNewBuilder.setHgtSigma(rtkReportBean.getHgtSigma());
        builderNewBuilder.setSvCnt(rtkReportBean.getSvCnt());
        builderNewBuilder.setSolnSVs(rtkReportBean.getSolnSVs());
        builderNewBuilder.setGpsCnt(rtkReportBean.getGpsCnt());
        builderNewBuilder.setBeidouCnt(rtkReportBean.getBeidouCnt());
        builderNewBuilder.setGlonassCnt(rtkReportBean.getGlonassCnt());
        builderNewBuilder.setGalileoCnt(rtkReportBean.getGalileoCnt());
        builderNewBuilder.setInPos(rtkReportBean.getInPos());
        builderNewBuilder.setRtkUsed(rtkReportBean.getRtkUsed());
        builderNewBuilder.setFixSta(rtkReportBean.getFixSta());
        builderNewBuilder.setLocationType(rtkReportBean.getLocationType());
        builderNewBuilder.setSignalType(rtkReportBean.getSignalType().getValue());
        builderNewBuilder.setCoordinateSys(rtkReportBean.getCoordinateSys().getValue());
        RtkMessage.RtkReportInfo rtkReportInfoM9412build = builderNewBuilder.m9412build();
        if (rtkReportInfoM9412build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(rtkReportInfoM9412build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public RtkReportBean unpack2(@Nullable Any any) {
        RtkReportBean rtkReportBean;
        RtkMessage.RtkReportInfo rtkReportInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.RtkReportInfo.class);
        if (rtkReportInfoUnpackMessage == null) {
            rtkReportBean = null;
        } else {
            RtkReportBean rtkReportBean2 = new RtkReportBean(0, 0, 0.0d, 0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 1048575, null);
            rtkReportBean2.setLat(rtkReportInfoUnpackMessage.getLat());
            rtkReportBean2.setSolState(rtkReportInfoUnpackMessage.getSolState());
            rtkReportBean2.setPosType(rtkReportInfoUnpackMessage.getPosType());
            rtkReportBean2.setLat(rtkReportInfoUnpackMessage.getLat());
            rtkReportBean2.setLon(rtkReportInfoUnpackMessage.getLon());
            rtkReportBean2.setHgt(rtkReportInfoUnpackMessage.getHgt());
            rtkReportBean2.setLatSigma(rtkReportInfoUnpackMessage.getLatSigma());
            rtkReportBean2.setLonSigma(rtkReportInfoUnpackMessage.getLonSigma());
            rtkReportBean2.setHgtSigma(rtkReportInfoUnpackMessage.getHgtSigma());
            rtkReportBean2.setSvCnt(rtkReportInfoUnpackMessage.getSvCnt());
            rtkReportBean2.setSolnSVs(rtkReportInfoUnpackMessage.getSolnSVs());
            rtkReportBean2.setGpsCnt(rtkReportInfoUnpackMessage.getGpsCnt());
            rtkReportBean2.setBeidouCnt(rtkReportInfoUnpackMessage.getBeidouCnt());
            rtkReportBean2.setGlonassCnt(rtkReportInfoUnpackMessage.getGlonassCnt());
            rtkReportBean2.setGalileoCnt(rtkReportInfoUnpackMessage.getGalileoCnt());
            rtkReportBean2.setInPos(rtkReportInfoUnpackMessage.getInPos());
            rtkReportBean2.setRtkUsed(rtkReportInfoUnpackMessage.getRtkUsed());
            rtkReportBean2.setFixSta(rtkReportInfoUnpackMessage.getFixSta());
            rtkReportBean2.setLocationType(rtkReportInfoUnpackMessage.getLocationType());
            rtkReportBean2.setSignalType(RTKSignalEnum.Companion.findEnum(rtkReportInfoUnpackMessage.getSignalType()));
            rtkReportBean2.setCoordinateSys(RTKCoordinateEnum.Companion.findEnum(rtkReportInfoUnpackMessage.getCoordinateSys()));
            rtkReportBean = rtkReportBean2;
        }
        return rtkReportBean;
    }
}
