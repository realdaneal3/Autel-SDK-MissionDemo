package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ThermalEnhanceBean;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ThermalEnhanceConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalEnhanceBean;", "Lautel/protocol/CameraMessage$CameraIrEnhanceInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ThermalEnhanceConvert.class */
public final class ThermalEnhanceConvert extends IAutelConverter<ThermalEnhanceBean, CameraMessage.CameraIrEnhanceInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new ThermalEnhanceBean(true, 5));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public ThermalEnhanceBean fromJsonStr2(@NotNull String str) {
        return (ThermalEnhanceBean) n0.a(str, "str", str, ThermalEnhanceBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ThermalEnhanceBean thermalEnhanceBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(thermalEnhanceBean, "bean");
        CameraMessage.CameraIrEnhanceInfo.Builder builderNewBuilder = CameraMessage.CameraIrEnhanceInfo.newBuilder();
        builderNewBuilder.setEnable(thermalEnhanceBean.getEnable() ? 1 : 0);
        builderNewBuilder.setStrength(thermalEnhanceBean.getStrength());
        CameraMessage.CameraIrEnhanceInfo cameraIrEnhanceInfoM1754build = builderNewBuilder.m1754build();
        if (cameraIrEnhanceInfoM1754build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraIrEnhanceInfoM1754build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ThermalEnhanceBean unpack2(@Nullable Any any) {
        ThermalEnhanceBean thermalEnhanceBean;
        CameraMessage.CameraIrEnhanceInfo cameraIrEnhanceInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraIrEnhanceInfo.class);
        if (cameraIrEnhanceInfoUnpackMessage == null) {
            thermalEnhanceBean = null;
        } else {
            ThermalEnhanceBean thermalEnhanceBean2 = new ThermalEnhanceBean(false, 0, 3, null);
            thermalEnhanceBean2.setEnable(cameraIrEnhanceInfoUnpackMessage.getEnable() == 1);
            thermalEnhanceBean2.setStrength(cameraIrEnhanceInfoUnpackMessage.getStrength());
            thermalEnhanceBean = thermalEnhanceBean2;
        }
        return thermalEnhanceBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
