package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.VersionMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DeviceInfoBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DeviceInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DeviceInfoBean;", "Lautel/protocol/CameraMessage$CameraDeviceInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DeviceInfoConvert.class */
public final class DeviceInfoConvert extends IAutelConverter<DeviceInfoBean, CameraMessage.CameraDeviceInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DeviceInfoBean(10, "deviceType", "deviceModel", 1, "manufacturer", "firmwareVersion", "serial", "hardwareId", "lensModel", "softVersion"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DeviceInfoBean fromJsonStr2(@NotNull String str) {
        return (DeviceInfoBean) n0.a(str, "str", str, DeviceInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DeviceInfoBean deviceInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(deviceInfoBean, "bean");
        CameraMessage.CameraDeviceInfo.Builder builderNewBuilder = CameraMessage.CameraDeviceInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(deviceInfoBean, builderNewBuilder, deviceInfoBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraDeviceInfo cameraDeviceInfoM1472build = builderNewBuilder.m1472build();
        if (cameraDeviceInfoM1472build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraDeviceInfoM1472build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DeviceInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        DeviceInfoBean deviceInfoBean;
        CameraMessage.CameraDeviceInfo cameraDeviceInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraDeviceInfo.class);
        if (cameraDeviceInfoUnpackMessage == null) {
            deviceInfoBean = null;
        } else {
            DeviceInfoBean deviceInfoBean2 = new DeviceInfoBean(0, null, null, 0, null, null, null, null, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
            ReflectUtil.INSTANCE.evaluationFromProto(deviceInfoBean2, cameraDeviceInfoUnpackMessage, DeviceInfoBean.class, CameraMessage.CameraDeviceInfo.class);
            deviceInfoBean = deviceInfoBean2;
        }
        return deviceInfoBean;
    }
}
