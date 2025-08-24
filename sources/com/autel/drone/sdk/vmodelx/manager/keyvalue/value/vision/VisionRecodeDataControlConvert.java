package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.VisionMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean.VisionRecodeDataControlBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/VisionRecodeDataControlConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRecodeDataControlBean;", "Lautel/protocol/VisionMessage$VisionRecodeDataControl;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/VisionRecodeDataControlConvert.class */
public final class VisionRecodeDataControlConvert extends IAutelConverter<VisionRecodeDataControlBean, VisionMessage.VisionRecodeDataControl> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new VisionRecodeDataControlBean(0, 0));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public VisionRecodeDataControlBean fromJsonStr2(@NotNull String str) {
        return (VisionRecodeDataControlBean) n0.a(str, "str", str, VisionRecodeDataControlBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull VisionRecodeDataControlBean visionRecodeDataControlBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(visionRecodeDataControlBean, "bean");
        VisionMessage.VisionRecodeDataControl.Builder builderNewBuilder = VisionMessage.VisionRecodeDataControl.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(visionRecodeDataControlBean, builderNewBuilder, visionRecodeDataControlBean.getClass(), builderNewBuilder.getClass());
        VisionMessage.VisionRecodeDataControl visionRecodeDataControlM11007build = builderNewBuilder.m11007build();
        if (visionRecodeDataControlM11007build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(visionRecodeDataControlM11007build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public VisionRecodeDataControlBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        VisionRecodeDataControlBean visionRecodeDataControlBean;
        VisionMessage.VisionRecodeDataControl visionRecodeDataControlUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, VisionMessage.VisionRecodeDataControl.class);
        if (visionRecodeDataControlUnpackMessage == null) {
            visionRecodeDataControlBean = null;
        } else {
            VisionRecodeDataControlBean visionRecodeDataControlBean2 = new VisionRecodeDataControlBean(0, 0, 3, null);
            ReflectUtil.INSTANCE.evaluationFromProto(visionRecodeDataControlBean2, visionRecodeDataControlUnpackMessage, VisionRecodeDataControlBean.class, VisionMessage.VisionRecodeDataControl.class);
            visionRecodeDataControlBean = visionRecodeDataControlBean2;
        }
        return visionRecodeDataControlBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
