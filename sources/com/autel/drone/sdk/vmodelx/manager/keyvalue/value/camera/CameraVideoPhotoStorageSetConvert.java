package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraVideoPhotoStorageInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraVideoPhotoStorageListBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraVideoPhotoStorageSetConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageListBean;", "Lautel/protocol/CameraMessage$CameraVideoPhotoStorageList;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraVideoPhotoStorageSetConvert.class */
public final class CameraVideoPhotoStorageSetConvert extends IAutelConverter<CameraVideoPhotoStorageListBean, CameraMessage.CameraVideoPhotoStorageList> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new CameraVideoPhotoStorageListBean(CameraWorkModeEnum.PHOTO, CollectionsKt.mutableListOf(new CameraVideoPhotoStorageInfoBean[]{new CameraVideoPhotoStorageInfoBean(0, true)})));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public CameraVideoPhotoStorageListBean fromJsonStr2(@NotNull String str) {
        return (CameraVideoPhotoStorageListBean) n0.a(str, "str", str, CameraVideoPhotoStorageListBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull CameraVideoPhotoStorageListBean cameraVideoPhotoStorageListBean) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(cameraVideoPhotoStorageListBean, "bean");
        CameraMessage.CameraVideoPhotoStorageList.Builder builderNewBuilder = CameraMessage.CameraVideoPhotoStorageList.newBuilder();
        builderNewBuilder.setMode(cameraVideoPhotoStorageListBean.getMode().getValue());
        for (CameraVideoPhotoStorageInfoBean cameraVideoPhotoStorageInfoBean : cameraVideoPhotoStorageListBean.getIds()) {
            CameraMessage.CameraVideoPhotoStorageInfo.Builder builderNewBuilder2 = CameraMessage.CameraVideoPhotoStorageInfo.newBuilder();
            builderNewBuilder2.setId(cameraVideoPhotoStorageInfoBean.getId());
            builderNewBuilder2.setEnable(cameraVideoPhotoStorageInfoBean.getEnable() ? 1 : 0);
            builderNewBuilder.addList(builderNewBuilder2.m3211build());
        }
        CameraMessage.CameraVideoPhotoStorageList cameraVideoPhotoStorageListM3258build = builderNewBuilder.m3258build();
        if (cameraVideoPhotoStorageListM3258build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(cameraVideoPhotoStorageListM3258build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraVideoPhotoStorageListBean unpack2(@Nullable Any any) {
        CameraVideoPhotoStorageListBean cameraVideoPhotoStorageListBean;
        CameraMessage.CameraVideoPhotoStorageList cameraVideoPhotoStorageListUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraVideoPhotoStorageList.class);
        if (cameraVideoPhotoStorageListUnpackMessage == null) {
            cameraVideoPhotoStorageListBean = null;
        } else {
            ArrayList arrayList = new ArrayList();
            List<CameraMessage.CameraVideoPhotoStorageInfo> listList = cameraVideoPhotoStorageListUnpackMessage.getListList();
            Intrinsics.checkNotNullExpressionValue(listList, "it.listList");
            for (CameraMessage.CameraVideoPhotoStorageInfo cameraVideoPhotoStorageInfo : listList) {
                arrayList.add(new CameraVideoPhotoStorageInfoBean(cameraVideoPhotoStorageInfo.getId(), cameraVideoPhotoStorageInfo.getEnable() == 1));
            }
            cameraVideoPhotoStorageListBean = new CameraVideoPhotoStorageListBean(CameraWorkModeEnum.Companion.findEnum(cameraVideoPhotoStorageListUnpackMessage.getMode()), arrayList);
        }
        return cameraVideoPhotoStorageListBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
