package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.VersionMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.InfraredCameraTempInfoBean;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/InfraredCameraTempInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/InfraredCameraTempInfoBean;", "Lautel/protocol/CameraMessage$CameraThermalTempReportNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/InfraredCameraTempInfoConvert.class */
public final class InfraredCameraTempInfoConvert extends IAutelConverter<InfraredCameraTempInfoBean, CameraMessage.CameraThermalTempReportNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new InfraredCameraTempInfoBean(10, 80, 90, 50, 60, 1, 1, 2, 3, 2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public InfraredCameraTempInfoBean fromJsonStr2(@NotNull String str) {
        return (InfraredCameraTempInfoBean) n0.a(str, "str", str, InfraredCameraTempInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull InfraredCameraTempInfoBean infraredCameraTempInfoBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(infraredCameraTempInfoBean, "bean");
        CameraMessage.CameraThermalTempReportNtfy.Builder builderNewBuilder = CameraMessage.CameraThermalTempReportNtfy.newBuilder();
        builderNewBuilder.setAverageTemp(infraredCameraTempInfoBean.getAverageTemp());
        builderNewBuilder.setCenterTemp(infraredCameraTempInfoBean.getCenterTemp());
        builderNewBuilder.setHotTemp(infraredCameraTempInfoBean.getHotTemp());
        builderNewBuilder.setColdTemp(infraredCameraTempInfoBean.getColdTemp());
        builderNewBuilder.setTouchTemp(infraredCameraTempInfoBean.getTouchTemp());
        builderNewBuilder.setHotX(infraredCameraTempInfoBean.getHotX());
        builderNewBuilder.setHotY(infraredCameraTempInfoBean.getHotY());
        builderNewBuilder.setColdX(infraredCameraTempInfoBean.getColdX());
        builderNewBuilder.setColdY(infraredCameraTempInfoBean.getColdY());
        builderNewBuilder.setZoomValue(infraredCameraTempInfoBean.getZoomValue());
        CameraMessage.CameraThermalTempReportNtfy cameraThermalTempReportNtfyM3023build = builderNewBuilder.m3023build();
        if (cameraThermalTempReportNtfyM3023build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraThermalTempReportNtfyM3023build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public InfraredCameraTempInfoBean unpack2(@Nullable Any any) {
        InfraredCameraTempInfoBean infraredCameraTempInfoBean;
        CameraMessage.CameraThermalTempReportNtfy cameraThermalTempReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraThermalTempReportNtfy.class);
        if (cameraThermalTempReportNtfyUnpackMessage == null) {
            infraredCameraTempInfoBean = null;
        } else {
            InfraredCameraTempInfoBean infraredCameraTempInfoBean2 = new InfraredCameraTempInfoBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
            infraredCameraTempInfoBean2.setAverageTemp(cameraThermalTempReportNtfyUnpackMessage.getAverageTemp());
            infraredCameraTempInfoBean2.setCenterTemp(cameraThermalTempReportNtfyUnpackMessage.getCenterTemp());
            infraredCameraTempInfoBean2.setHotTemp(cameraThermalTempReportNtfyUnpackMessage.getHotTemp());
            infraredCameraTempInfoBean2.setColdTemp(cameraThermalTempReportNtfyUnpackMessage.getColdTemp());
            infraredCameraTempInfoBean2.setTouchTemp(cameraThermalTempReportNtfyUnpackMessage.getTouchTemp());
            infraredCameraTempInfoBean2.setHotX(cameraThermalTempReportNtfyUnpackMessage.getHotX());
            infraredCameraTempInfoBean2.setHotY(cameraThermalTempReportNtfyUnpackMessage.getHotY());
            infraredCameraTempInfoBean2.setColdX(cameraThermalTempReportNtfyUnpackMessage.getColdX());
            infraredCameraTempInfoBean2.setColdY(cameraThermalTempReportNtfyUnpackMessage.getColdY());
            infraredCameraTempInfoBean2.setZoomValue(cameraThermalTempReportNtfyUnpackMessage.getZoomValue());
            infraredCameraTempInfoBean = infraredCameraTempInfoBean2;
        }
        return infraredCameraTempInfoBean;
    }
}
