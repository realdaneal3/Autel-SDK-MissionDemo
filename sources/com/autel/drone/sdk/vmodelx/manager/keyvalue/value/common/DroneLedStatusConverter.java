package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common;

import android.content.Context;
import autel.protocol.DroneBaseParamModel;
import autel.protocol.FlightControlMessage;
import com.autel.base.proguard.b0;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean.DroneLedStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedTypeEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneLedStatusConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneLedStatusBean;", "Lautel/protocol/FlightControlMessage$DroneLedStatus;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/DroneLedStatusConverter.class */
public final class DroneLedStatusConverter extends IAutelConverter<DroneLedStatusBean, FlightControlMessage.DroneLedStatus> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DroneLedStatusBean(DroneLedTypeEnum.BOTTOM_LED, DroneLedStatusEnum.AUTO));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DroneLedStatusBean fromJsonStr2(@NotNull String str) {
        return (DroneLedStatusBean) n0.a(str, "str", str, DroneLedStatusBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public DroneLedStatusBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(DroneLedStatusBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DroneLedStatusBean droneLedStatusBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(droneLedStatusBean, "bean");
        FlightControlMessage.DroneLedStatus.Builder builderNewBuilder = FlightControlMessage.DroneLedStatus.newBuilder();
        builderNewBuilder.setLedType(droneLedStatusBean.getLedType().getValue());
        builderNewBuilder.setLedstatus(droneLedStatusBean.getLedStatus().getValue());
        FlightControlMessage.DroneLedStatus droneLedStatusM5918build = builderNewBuilder.m5918build();
        if (droneLedStatusM5918build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(droneLedStatusM5918build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DroneLedStatusBean unpack2(@Nullable Any any) {
        DroneLedStatusBean droneLedStatusBean;
        FlightControlMessage.DroneLedStatus droneLedStatusUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, FlightControlMessage.DroneLedStatus.class);
        if (droneLedStatusUnpackMessage == null) {
            droneLedStatusBean = null;
        } else {
            DroneLedStatusBean droneLedStatusBean2 = new DroneLedStatusBean(null, null, 3, null);
            droneLedStatusBean2.setLedType(DroneLedTypeEnum.Companion.findEnum(droneLedStatusUnpackMessage.getLedType()));
            droneLedStatusBean2.setLedStatus(DroneLedStatusEnum.Companion.findEnum(droneLedStatusUnpackMessage.getLedstatus()));
            droneLedStatusBean = droneLedStatusBean2;
        }
        return droneLedStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
