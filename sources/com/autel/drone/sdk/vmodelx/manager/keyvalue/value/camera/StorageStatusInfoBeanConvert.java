package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.AutelProguardKeepTag;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.StorageStatusInfoBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/StorageStatusInfoBeanConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;", "Lautel/protocol/CameraMessage$CameraStorageInfoReportNtfy;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/AutelProguardKeepTag;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/StorageStatusInfoBeanConvert.class */
public final class StorageStatusInfoBeanConvert extends IAutelConverter<StorageStatusInfoBean, CameraMessage.CameraStorageInfoReportNtfy> implements AutelProguardKeepTag {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public StorageStatusInfoBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        StorageStatusInfoBean storageStatusInfoBean;
        CameraMessage.CameraStorageInfoReportNtfy cameraStorageInfoReportNtfyUnpack = any == null ? null : any.unpack(CameraMessage.CameraStorageInfoReportNtfy.class);
        if (cameraStorageInfoReportNtfyUnpack == null) {
            storageStatusInfoBean = null;
        } else {
            StorageStatusInfoBean storageStatusInfoBean2 = new StorageStatusInfoBean(null, null, 0L, 0L, null, 0L, 0L, 0L, 0L, 511, null);
            ReflectUtil.INSTANCE.evaluationFromProto(storageStatusInfoBean2, cameraStorageInfoReportNtfyUnpack, StorageStatusInfoBean.class, CameraMessage.CameraStorageInfoReportNtfy.class);
            storageStatusInfoBean = storageStatusInfoBean2;
        }
        return storageStatusInfoBean;
    }
}
