package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraWorkModeInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraModeConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraWorkModeInfoBean;", "Lautel/protocol/CameraMessage$CameraWorkModeInfo;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraModeConvert.class */
public final class CameraModeConvert extends IAutelConverter<CameraWorkModeInfoBean, CameraMessage.CameraWorkModeInfo> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new CameraWorkModeInfoBean(CameraWorkModeEnum.RECORD, TakePhotoModeEnum.AEB, RecordModeEnum.SLOW_MOTION));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(CameraWork…ordModeEnum.SLOW_MOTION))");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    /* renamed from: fromJsonStr */
    public CameraWorkModeInfoBean fromJsonStr2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object objFromJson = new Gson().fromJson(str, CameraWorkModeInfoBean.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(str, Cam…ModeInfoBean::class.java)");
        return (CameraWorkModeInfoBean) objFromJson;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CameraWorkModeInfoBean cameraWorkModeInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cameraWorkModeInfoBean, "bean");
        CameraMessage.CameraWorkModeInfo.Builder builderNewBuilder = CameraMessage.CameraWorkModeInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(cameraWorkModeInfoBean, builderNewBuilder, cameraWorkModeInfoBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraWorkModeInfo cameraWorkModeInfoM3540build = builderNewBuilder.m3540build();
        if (cameraWorkModeInfoM3540build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraWorkModeInfoM3540build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraWorkModeInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraWorkModeInfoBean cameraWorkModeInfoBean;
        CameraMessage.CameraWorkModeInfo cameraWorkModeInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraWorkModeInfo.class);
        if (cameraWorkModeInfoUnpackMessage == null) {
            cameraWorkModeInfoBean = null;
        } else {
            CameraWorkModeInfoBean cameraWorkModeInfoBean2 = new CameraWorkModeInfoBean(null, null, null, 7, null);
            ReflectUtil.INSTANCE.evaluationFromProto(cameraWorkModeInfoBean2, cameraWorkModeInfoUnpackMessage, CameraWorkModeInfoBean.class, CameraMessage.CameraWorkModeInfo.class);
            cameraWorkModeInfoBean = cameraWorkModeInfoBean2;
        }
        return cameraWorkModeInfoBean;
    }
}
