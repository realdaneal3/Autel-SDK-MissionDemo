package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ShutterSpeedBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ShutterSpeedConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ShutterSpeedBean;", "Lautel/protocol/CameraMessage$CameraShutterSpeedInfo;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/ShutterSpeedConvert.class */
public final class ShutterSpeedConvert extends IAutelConverter<ShutterSpeedBean, CameraMessage.CameraShutterSpeedInfo> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new ShutterSpeedBean(3, 4));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(ShutterSpeedBean(3, 4))");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    /* renamed from: fromJsonStr */
    public ShutterSpeedBean fromJsonStr2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object objFromJson = new Gson().fromJson(str, ShutterSpeedBean.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(str, ShutterSpeedBean::class.java)");
        return (ShutterSpeedBean) objFromJson;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull ShutterSpeedBean shutterSpeedBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(shutterSpeedBean, "bean");
        CameraMessage.CameraShutterSpeedInfo.Builder builderNewBuilder = CameraMessage.CameraShutterSpeedInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(shutterSpeedBean, builderNewBuilder, shutterSpeedBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraShutterSpeedInfo cameraShutterSpeedInfoM2647build = builderNewBuilder.m2647build();
        if (cameraShutterSpeedInfoM2647build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraShutterSpeedInfoM2647build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public ShutterSpeedBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        ShutterSpeedBean shutterSpeedBean;
        CameraMessage.CameraShutterSpeedInfo cameraShutterSpeedInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraShutterSpeedInfo.class);
        if (cameraShutterSpeedInfoUnpackMessage == null) {
            shutterSpeedBean = null;
        } else {
            ShutterSpeedBean shutterSpeedBean2 = new ShutterSpeedBean(0, 0, 3, null);
            ReflectUtil.INSTANCE.evaluationFromProto(shutterSpeedBean2, cameraShutterSpeedInfoUnpackMessage, ShutterSpeedBean.class, CameraMessage.CameraShutterSpeedInfo.class);
            shutterSpeedBean = shutterSpeedBean2;
        }
        return shutterSpeedBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
