package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TempAlarmBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TempEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TempAlarmConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TempAlarmBean;", "Lautel/protocol/CameraMessage$CameraTempAlarmReportNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TempAlarmConvert.class */
public final class TempAlarmConvert extends IAutelConverter<TempAlarmBean, CameraMessage.CameraTempAlarmReportNtfy> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new TempAlarmBean(TempEnum.COLD, 100, 50, 60, 10, 30, 40));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public TempAlarmBean fromJsonStr2(@NotNull String str) {
        return (TempAlarmBean) n0.a(str, "str", str, TempAlarmBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull TempAlarmBean tempAlarmBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(tempAlarmBean, "bean");
        CameraMessage.CameraTempAlarmReportNtfy.Builder builderNewBuilder = CameraMessage.CameraTempAlarmReportNtfy.newBuilder();
        builderNewBuilder.setStatus(tempAlarmBean.getStatus().getValue());
        builderNewBuilder.setHotTemp(tempAlarmBean.getHotTemp() * 10);
        builderNewBuilder.setHotX(tempAlarmBean.getHotX());
        builderNewBuilder.setHotY(tempAlarmBean.getHotY());
        builderNewBuilder.setColdTemp(tempAlarmBean.getColdTemp() * 10);
        builderNewBuilder.setColdX(tempAlarmBean.getColdX());
        builderNewBuilder.setColdY(tempAlarmBean.getColdY());
        CameraMessage.CameraTempAlarmReportNtfy cameraTempAlarmReportNtfyM2976build = builderNewBuilder.m2976build();
        if (cameraTempAlarmReportNtfyM2976build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraTempAlarmReportNtfyM2976build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public TempAlarmBean unpack2(@Nullable Any any) {
        CameraMessage.CameraTempAlarmReportNtfy cameraTempAlarmReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraTempAlarmReportNtfy.class);
        if (cameraTempAlarmReportNtfyUnpackMessage == null) {
            return null;
        }
        TempAlarmBean tempAlarmBean = new TempAlarmBean(null, 0, 0, 0, 0, 0, 0, 127, null);
        tempAlarmBean.setStatus(TempEnum.Companion.findEnum(cameraTempAlarmReportNtfyUnpackMessage.getStatus()));
        tempAlarmBean.setHotTemp(cameraTempAlarmReportNtfyUnpackMessage.getHotTemp() / 10);
        tempAlarmBean.setHotX(cameraTempAlarmReportNtfyUnpackMessage.getHotX());
        tempAlarmBean.setHotY(cameraTempAlarmReportNtfyUnpackMessage.getHotY());
        tempAlarmBean.setColdTemp(cameraTempAlarmReportNtfyUnpackMessage.getColdTemp() / 10);
        tempAlarmBean.setColdX(cameraTempAlarmReportNtfyUnpackMessage.getColdX());
        tempAlarmBean.setColdY(cameraTempAlarmReportNtfyUnpackMessage.getColdY());
        return tempAlarmBean;
    }
}
