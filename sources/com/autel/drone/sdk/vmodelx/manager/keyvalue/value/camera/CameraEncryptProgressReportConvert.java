package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera;

import autel.protocol.CameraMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraEncryptProgressReportBean;
import com.google.protobuf.Any;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraEncryptProgressReportConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptProgressReportBean;", "Lautel/protocol/CameraMessage$CameraEncryptProgressReportNtfy;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/CameraEncryptProgressReportConvert.class */
public final class CameraEncryptProgressReportConvert extends IAutelConverter<CameraEncryptProgressReportBean, CameraMessage.CameraEncryptProgressReportNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public CameraEncryptProgressReportBean unpack2(@Nullable Any any) {
        CameraEncryptProgressReportBean cameraEncryptProgressReportBean;
        CameraMessage.CameraEncryptProgressReportNtfy cameraEncryptProgressReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, CameraMessage.CameraEncryptProgressReportNtfy.class);
        if (cameraEncryptProgressReportNtfyUnpackMessage == null) {
            cameraEncryptProgressReportBean = null;
        } else {
            CameraMessage.CameraEncryptProgressReportNtfy cameraEncryptProgressReportNtfy = cameraEncryptProgressReportNtfyUnpackMessage;
            cameraEncryptProgressReportBean = new CameraEncryptProgressReportBean(cameraEncryptProgressReportNtfy.getTotalCount(), cameraEncryptProgressReportNtfy.getCompleteCount());
        }
        return cameraEncryptProgressReportBean;
    }
}
