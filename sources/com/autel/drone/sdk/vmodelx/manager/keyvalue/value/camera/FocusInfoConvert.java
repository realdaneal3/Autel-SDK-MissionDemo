package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.FocusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AFLensFocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.FocusModeEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/FocusInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;", "Lautel/protocol/CameraMessage$CameraFocusInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/FocusInfoConvert.class */
public final class FocusInfoConvert extends IAutelConverter<FocusInfoBean, CameraMessage.CameraFocusInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new FocusInfoBean(FocusModeEnum.AF, AFLensFocusModeEnum.SPOT, 3, 4, 4, true, true));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(\n         …e\n            )\n        )");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public FocusInfoBean fromJsonStr2(@NotNull String str) {
        return (FocusInfoBean) n0.a(str, "str", str, FocusInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull FocusInfoBean focusInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(focusInfoBean, "bean");
        CameraMessage.CameraFocusInfo.Builder builderNewBuilder = CameraMessage.CameraFocusInfo.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(focusInfoBean, builderNewBuilder, focusInfoBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraFocusInfo cameraFocusInfoM1660build = builderNewBuilder.m1660build();
        if (cameraFocusInfoM1660build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraFocusInfoM1660build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public FocusInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        FocusInfoBean focusInfoBean;
        CameraMessage.CameraFocusInfo cameraFocusInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraFocusInfo.class);
        if (cameraFocusInfoUnpackMessage == null) {
            focusInfoBean = null;
        } else {
            FocusInfoBean focusInfoBean2 = new FocusInfoBean(null, null, 0, 0, 0, false, false, 127, null);
            ReflectUtil.INSTANCE.evaluationFromProto(focusInfoBean2, cameraFocusInfoUnpackMessage, FocusInfoBean.class, CameraMessage.CameraFocusInfo.class);
            focusInfoBean = focusInfoBean2;
        }
        return focusInfoBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
