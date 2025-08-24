package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk;

import autel.protocol.RtkMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.rtk.bean.NestRtkStatusInfo;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/NestRtkStatusInfoConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/bean/NestRtkStatusInfo;", "Lautel/protocol/RtkMessage$NestRtkStatusNotify;", "()V", "fromJsonStr", "str", "", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/rtk/NestRtkStatusInfoConverter.class */
public final class NestRtkStatusInfoConverter extends IAutelConverter<NestRtkStatusInfo, RtkMessage.NestRtkStatusNotify> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public NestRtkStatusInfo fromJsonStr2(@NotNull String str) {
        return (NestRtkStatusInfo) n0.a(str, "str", str, NestRtkStatusInfo.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull NestRtkStatusInfo nestRtkStatusInfo) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(nestRtkStatusInfo, "bean");
        RtkMessage.NestRtkStatusNotify.Builder builderNewBuilder = RtkMessage.NestRtkStatusNotify.newBuilder();
        builderNewBuilder.setFixStatus(nestRtkStatusInfo.getFixStatus());
        builderNewBuilder.setLatitude(nestRtkStatusInfo.getLatitude());
        builderNewBuilder.setLongitude(nestRtkStatusInfo.getLongitudeval());
        builderNewBuilder.setAltitude(nestRtkStatusInfo.getAltitudeval());
        builderNewBuilder.setSetAltitude(nestRtkStatusInfo.getSetAltitudeval());
        builderNewBuilder.setSetLongitude(nestRtkStatusInfo.getSetLongitudeval());
        builderNewBuilder.setSetAltitude(nestRtkStatusInfo.getSetAltitudeval());
        builderNewBuilder.setWorkMode(nestRtkStatusInfo.getWorkMode());
        builderNewBuilder.setRtcmIsValid(nestRtkStatusInfo.getRtcmIsValidval());
        builderNewBuilder.setRtcmSwitch(nestRtkStatusInfo.getRtcmSwitch());
        builderNewBuilder.setRtkDebug(nestRtkStatusInfo.getRtkDebug());
        RtkMessage.NestRtkStatusNotify nestRtkStatusNotifyM9271build = builderNewBuilder.m9271build();
        if (nestRtkStatusNotifyM9271build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(nestRtkStatusNotifyM9271build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public NestRtkStatusInfo unpack2(@Nullable Any any) {
        NestRtkStatusInfo nestRtkStatusInfo;
        RtkMessage.NestRtkStatusNotify nestRtkStatusNotifyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, RtkMessage.NestRtkStatusNotify.class);
        if (nestRtkStatusNotifyUnpackMessage == null) {
            nestRtkStatusInfo = null;
        } else {
            NestRtkStatusInfo nestRtkStatusInfo2 = new NestRtkStatusInfo(0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, false, false, false, 2047, null);
            nestRtkStatusInfo2.setFixStatus(nestRtkStatusNotifyUnpackMessage.getFixStatus());
            nestRtkStatusInfo2.setLatitude(nestRtkStatusNotifyUnpackMessage.getLatitude());
            nestRtkStatusInfo2.setLongitudeval(nestRtkStatusNotifyUnpackMessage.getLongitude());
            nestRtkStatusInfo2.setAltitudeval(nestRtkStatusNotifyUnpackMessage.getAltitude());
            nestRtkStatusInfo2.setSetAltitudeval(nestRtkStatusNotifyUnpackMessage.getSetAltitude());
            nestRtkStatusInfo2.setSetLongitudeval(nestRtkStatusNotifyUnpackMessage.getSetLongitude());
            nestRtkStatusInfo2.setSetAltitudeval(nestRtkStatusNotifyUnpackMessage.getSetAltitude());
            nestRtkStatusInfo2.setWorkMode(nestRtkStatusNotifyUnpackMessage.getWorkMode());
            nestRtkStatusInfo2.setRtcmIsValidval(nestRtkStatusNotifyUnpackMessage.getRtcmIsValid());
            nestRtkStatusInfo2.setRtcmSwitch(nestRtkStatusNotifyUnpackMessage.getRtcmSwitch());
            nestRtkStatusInfo2.setRtkDebug(nestRtkStatusNotifyUnpackMessage.getRtkDebug());
            nestRtkStatusInfo = nestRtkStatusInfo2;
        }
        return nestRtkStatusInfo;
    }
}
