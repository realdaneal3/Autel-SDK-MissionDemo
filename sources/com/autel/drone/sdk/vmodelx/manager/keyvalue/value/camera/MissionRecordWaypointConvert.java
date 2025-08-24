package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.VersionMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.MissionRecordWaypointBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/MissionRecordWaypointConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean;", "Lautel/protocol/CameraMessage$CameraMissionReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/MissionRecordWaypointConvert.class */
public final class MissionRecordWaypointConvert extends IAutelConverter<MissionRecordWaypointBean, CameraMessage.CameraMissionReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionRecordWaypointBean("/hjhjk/ioio", 50.0d, 113.522d, 20.0d, 4.0d, 5.6d, 26.0d, 5, 0.0d, 0.0d, 768, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionRecordWaypointBean fromJsonStr2(@NotNull String str) {
        return (MissionRecordWaypointBean) n0.a(str, "str", str, MissionRecordWaypointBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionRecordWaypointBean missionRecordWaypointBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionRecordWaypointBean, "bean");
        CameraMessage.CameraMissionReportNtfy.Builder builderNewBuilder = CameraMessage.CameraMissionReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionRecordWaypointBean, builderNewBuilder, missionRecordWaypointBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraMissionReportNtfy cameraMissionReportNtfyM2036build = builderNewBuilder.m2036build();
        if (cameraMissionReportNtfyM2036build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraMissionReportNtfyM2036build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionRecordWaypointBean unpack2(@Nullable Any any) {
        MissionRecordWaypointBean missionRecordWaypointBean;
        CameraMessage.CameraMissionReportNtfy cameraMissionReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraMissionReportNtfy.class);
        if (cameraMissionReportNtfyUnpackMessage == null) {
            missionRecordWaypointBean = null;
        } else {
            MissionRecordWaypointBean missionRecordWaypointBean2 = new MissionRecordWaypointBean(null, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0.0d, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
            missionRecordWaypointBean2.setFilePath(cameraMissionReportNtfyUnpackMessage.getFilePath());
            missionRecordWaypointBean2.setLatitude(cameraMissionReportNtfyUnpackMessage.getLatitude());
            missionRecordWaypointBean2.setLongitude(cameraMissionReportNtfyUnpackMessage.getLongitude());
            missionRecordWaypointBean2.setAltitude(cameraMissionReportNtfyUnpackMessage.getAltitude());
            missionRecordWaypointBean2.setHeading(cameraMissionReportNtfyUnpackMessage.getHeading());
            missionRecordWaypointBean2.setCameraPitch(cameraMissionReportNtfyUnpackMessage.getCameraPitch());
            missionRecordWaypointBean2.setCameraYaw(cameraMissionReportNtfyUnpackMessage.getCameraYaw());
            missionRecordWaypointBean2.setZoom(cameraMissionReportNtfyUnpackMessage.getZoom());
            missionRecordWaypointBean2.setCameraRoll(cameraMissionReportNtfyUnpackMessage.getCameraRoll());
            missionRecordWaypointBean2.setHeight(cameraMissionReportNtfyUnpackMessage.getHeight());
            missionRecordWaypointBean = missionRecordWaypointBean2;
        }
        return missionRecordWaypointBean;
    }
}
