package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DelayShotStatusBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DelayShotStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DelayShotStatusBean;", "Lautel/protocol/CameraMessage$CameraDelayShootReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DelayShotStatusConvert.class */
public final class DelayShotStatusConvert extends IAutelConverter<DelayShotStatusBean, CameraMessage.CameraDelayShootReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DelayShotStatusBean(10, 9, 8));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DelayShotStatusBean fromJsonStr2(@NotNull String str) {
        return (DelayShotStatusBean) n0.a(str, "str", str, DelayShotStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DelayShotStatusBean delayShotStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(delayShotStatusBean, "bean");
        CameraMessage.CameraDelayShootReportNtfy.Builder builderNewBuilder = CameraMessage.CameraDelayShootReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(delayShotStatusBean, builderNewBuilder, delayShotStatusBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraDelayShootReportNtfy cameraDelayShootReportNtfyM1425build = builderNewBuilder.m1425build();
        if (cameraDelayShootReportNtfyM1425build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraDelayShootReportNtfyM1425build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DelayShotStatusBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        DelayShotStatusBean delayShotStatusBean;
        CameraMessage.CameraDelayShootReportNtfy cameraDelayShootReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraDelayShootReportNtfy.class);
        if (cameraDelayShootReportNtfyUnpackMessage == null) {
            delayShotStatusBean = null;
        } else {
            DelayShotStatusBean delayShotStatusBean2 = new DelayShotStatusBean(0, 0, 0, 7, null);
            ReflectUtil.INSTANCE.evaluationFromProto(delayShotStatusBean2, cameraDelayShootReportNtfyUnpackMessage, DelayShotStatusBean.class, CameraMessage.CameraDelayShootReportNtfy.class);
            delayShotStatusBean = delayShotStatusBean2;
        }
        return delayShotStatusBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
