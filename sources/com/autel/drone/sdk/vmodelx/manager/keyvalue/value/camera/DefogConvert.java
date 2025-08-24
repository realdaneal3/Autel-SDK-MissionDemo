package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import android.content.Context;
import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.b0;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.DefogBean;
import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DefogConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;", "Lautel/protocol/CameraMessage$CameraDehazeInfo;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "fromJsonFile", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/DefogConvert.class */
public final class DefogConvert extends IAutelConverter<DefogBean, CameraMessage.CameraDehazeInfo> implements AutelProguardKeepTag {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new DefogBean(true, DefogEnum.DEFOG_HIGH));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public DefogBean fromJsonStr2(@NotNull String str) {
        return (DefogBean) n0.a(str, "str", str, DefogBean.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public DefogBean fromJsonFile() throws Throwable {
        Context sContext = SDKManager.Companion.get().getSContext();
        String simpleName = Reflection.getOrCreateKotlinClass(DefogBean.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        String strA = b0.a(sContext, simpleName);
        if (strA == null) {
            return null;
        }
        return fromJsonStr2(strA);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull DefogBean defogBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(defogBean, "bean");
        CameraMessage.CameraDehazeInfo.Builder builderNewBuilder = CameraMessage.CameraDehazeInfo.newBuilder();
        builderNewBuilder.setStrength(defogBean.getStrength().getValue());
        builderNewBuilder.setEnable(defogBean.getEnable());
        CameraMessage.CameraDehazeInfo cameraDehazeInfoM1378build = builderNewBuilder.m1378build();
        if (cameraDehazeInfoM1378build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraDehazeInfoM1378build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DefogBean unpack2(@Nullable Any any) {
        DefogBean defogBean;
        CameraMessage.CameraDehazeInfo cameraDehazeInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraDehazeInfo.class);
        if (cameraDehazeInfoUnpackMessage == null) {
            defogBean = null;
        } else {
            DefogBean defogBean2 = new DefogBean(false, null, 3, null);
            defogBean2.setStrength(DefogEnum.Companion.find(cameraDehazeInfoUnpackMessage.getStrength()));
            defogBean2.setEnable(cameraDehazeInfoUnpackMessage.getEnable());
            defogBean = defogBean2;
        }
        return defogBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
