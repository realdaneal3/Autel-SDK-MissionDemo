package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoFileInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/PhotoFileInfoConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoFileInfoBean;", "Lautel/protocol/CameraMessage$CameraTakePhotoFileReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/PhotoFileInfoConvert.class */
public final class PhotoFileInfoConvert extends IAutelConverter<PhotoFileInfoBean, CameraMessage.CameraTakePhotoFileReportNtfy> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new PhotoFileInfoBean(CameraWorkModeEnum.RECORD, "aa", "ss", 14541212L, 1552L, 2, new PhotoResolutionBean(100, 120)));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public PhotoFileInfoBean fromJsonStr2(@NotNull String str) {
        return (PhotoFileInfoBean) n0.a(str, "str", str, PhotoFileInfoBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull PhotoFileInfoBean photoFileInfoBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(photoFileInfoBean, "bean");
        CameraMessage.CameraTakePhotoFileReportNtfy.Builder builderNewBuilder = CameraMessage.CameraTakePhotoFileReportNtfy.newBuilder();
        ReflectUtil reflectUtil = ReflectUtil.INSTANCE;
        reflectUtil.evaluationToProto(photoFileInfoBean, builderNewBuilder, photoFileInfoBean.getClass(), builderNewBuilder.getClass());
        PhotoResolutionBean photoResolution = photoFileInfoBean.getPhotoResolution();
        if (photoResolution != null) {
            CameraMessage.CameraPhotoResolutionInfo.Builder builderNewBuilder2 = CameraMessage.CameraPhotoResolutionInfo.newBuilder();
            reflectUtil.evaluationToProto(photoResolution, builderNewBuilder2, PhotoResolutionBean.class, builderNewBuilder2.getClass());
            builderNewBuilder.setPhotoResolution(builderNewBuilder2.m2177build());
        }
        CameraMessage.CameraTakePhotoFileReportNtfy cameraTakePhotoFileReportNtfyM2882build = builderNewBuilder.m2882build();
        if (cameraTakePhotoFileReportNtfyM2882build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraTakePhotoFileReportNtfyM2882build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public PhotoFileInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        PhotoFileInfoBean photoFileInfoBean;
        CameraMessage.CameraTakePhotoFileReportNtfy cameraTakePhotoFileReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraTakePhotoFileReportNtfy.class);
        if (cameraTakePhotoFileReportNtfyUnpackMessage == null) {
            photoFileInfoBean = null;
        } else {
            PhotoFileInfoBean photoFileInfoBean2 = new PhotoFileInfoBean(null, null, null, 0L, 0L, 0, null, 127, null);
            ReflectUtil reflectUtil = ReflectUtil.INSTANCE;
            reflectUtil.evaluationFromProto(photoFileInfoBean2, cameraTakePhotoFileReportNtfyUnpackMessage, PhotoFileInfoBean.class, CameraMessage.CameraTakePhotoFileReportNtfy.class);
            CameraMessage.CameraPhotoResolutionInfo photoResolution = cameraTakePhotoFileReportNtfyUnpackMessage.getPhotoResolution();
            if (photoResolution != null) {
                PhotoResolutionBean photoResolutionBean = new PhotoResolutionBean(0, 0, 3, null);
                reflectUtil.evaluationFromProto(photoResolutionBean, photoResolution, PhotoResolutionBean.class, CameraMessage.CameraPhotoResolutionInfo.class);
                photoFileInfoBean2.setPhotoResolution(photoResolutionBean);
            }
            photoFileInfoBean = photoFileInfoBean2;
        }
        return photoFileInfoBean;
    }
}
