package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraEncryptSetBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraEncryptEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraEncryptSetConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptSetBean;", "Lautel/protocol/CameraMessage$CameraEncryptSetInfo;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraEncryptSetConvert.class */
public final class CameraEncryptSetConvert extends IAutelConverter<CameraEncryptSetBean, CameraMessage.CameraEncryptSetInfo> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public String getJsonStr() {
        String json = new Gson().toJson(new CameraEncryptSetBean(CameraEncryptEnum.ALL, "1234567890abcdef1234567890abcdef"));
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(CameraEncr…abcdef1234567890abcdef\"))");
        return json;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    /* renamed from: fromJsonStr */
    public CameraEncryptSetBean fromJsonStr2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object objFromJson = new Gson().fromJson(str, CameraEncryptSetBean.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(str,Came…cryptSetBean::class.java)");
        return (CameraEncryptSetBean) objFromJson;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CameraEncryptSetBean cameraEncryptSetBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(cameraEncryptSetBean, "bean");
        CameraMessage.CameraEncryptSetInfo cameraEncryptSetInfoM1613build = CameraMessage.CameraEncryptSetInfo.newBuilder().setKey(cameraEncryptSetBean.getKey()).setMode(cameraEncryptSetBean.getMode().getValue()).m1613build();
        if (cameraEncryptSetInfoM1613build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraEncryptSetInfoM1613build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraEncryptSetBean unpack2(@Nullable Any any) {
        CameraEncryptSetBean cameraEncryptSetBean;
        CameraMessage.CameraEncryptSetInfo cameraEncryptSetInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraEncryptSetInfo.class);
        if (cameraEncryptSetInfoUnpackMessage == null) {
            cameraEncryptSetBean = null;
        } else {
            CameraEncryptEnum cameraEncryptEnumFindEnum = CameraEncryptEnum.Companion.findEnum(cameraEncryptSetInfoUnpackMessage.getMode());
            String key = cameraEncryptSetInfoUnpackMessage.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            cameraEncryptSetBean = new CameraEncryptSetBean(cameraEncryptEnumFindEnum, key);
        }
        return cameraEncryptSetBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
