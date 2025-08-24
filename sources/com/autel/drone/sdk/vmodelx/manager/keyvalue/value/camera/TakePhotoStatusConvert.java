package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.TakePhotoStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TakePhotoStatusEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoStatusConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoStatusBean;", "Lautel/protocol/CameraMessage$CameraTakePhotoReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/TakePhotoStatusConvert.class */
public final class TakePhotoStatusConvert extends IAutelConverter<TakePhotoStatusBean, CameraMessage.CameraTakePhotoReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new TakePhotoStatusBean(TakePhotoModeEnum.SINGLE, TakePhotoStatusEnum.START));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public TakePhotoStatusBean fromJsonStr2(@NotNull String str) {
        return (TakePhotoStatusBean) n0.a(str, "str", str, TakePhotoStatusBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull TakePhotoStatusBean takePhotoStatusBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(takePhotoStatusBean, "bean");
        CameraMessage.CameraTakePhotoReportNtfy.Builder builderNewBuilder = CameraMessage.CameraTakePhotoReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(takePhotoStatusBean, builderNewBuilder, takePhotoStatusBean.getClass(), builderNewBuilder.getClass());
        CameraMessage.CameraTakePhotoReportNtfy cameraTakePhotoReportNtfyM2929build = builderNewBuilder.m2929build();
        if (cameraTakePhotoReportNtfyM2929build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraTakePhotoReportNtfyM2929build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public TakePhotoStatusBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        CameraMessage.CameraTakePhotoReportNtfy cameraTakePhotoReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraTakePhotoReportNtfy.class);
        if (cameraTakePhotoReportNtfyUnpackMessage == null) {
            return null;
        }
        TakePhotoStatusBean takePhotoStatusBean = new TakePhotoStatusBean(null, null, 3, null);
        ReflectUtil.INSTANCE.evaluationFromProto(takePhotoStatusBean, cameraTakePhotoReportNtfyUnpackMessage, TakePhotoStatusBean.class, CameraMessage.CameraTakePhotoReportNtfy.class);
        return takePhotoStatusBean;
    }
}
