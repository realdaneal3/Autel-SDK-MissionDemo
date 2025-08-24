package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice;

import autel.protocol.AITrackMissionMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.DetectObjectInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.DetectTrackAreaNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/SecurityObjectNotifyConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectTrackAreaNotifyBean;", "Lautel/protocol/AITrackMissionMessage$DetectAreaInfo;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/SecurityObjectNotifyConvert.class */
public final class SecurityObjectNotifyConvert extends IAutelConverter<DetectTrackAreaNotifyBean, AITrackMissionMessage.DetectAreaInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public DetectTrackAreaNotifyBean unpack2(@Nullable Any any) {
        DetectTrackAreaNotifyBean detectTrackAreaNotifyBean;
        AITrackMissionMessage.DetectAreaInfo detectAreaInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AITrackMissionMessage.DetectAreaInfo.class);
        if (detectAreaInfoUnpackMessage == null) {
            detectTrackAreaNotifyBean = null;
        } else {
            DetectTrackAreaNotifyBean detectTrackAreaNotifyBean2 = new DetectTrackAreaNotifyBean(0, 0, 0, null, 15, null);
            detectTrackAreaNotifyBean2.setResolutionWidth(detectAreaInfoUnpackMessage.getResolutionWidth());
            detectTrackAreaNotifyBean2.setResolutionHeight(detectAreaInfoUnpackMessage.getResolutionHeight());
            detectTrackAreaNotifyBean2.setObjNum(detectAreaInfoUnpackMessage.getObjNum());
            List<AITrackMissionMessage.DetectObjectInfo> infoListList = detectAreaInfoUnpackMessage.getInfoListList();
            if (infoListList != null) {
                ArrayList arrayList = new ArrayList();
                for (AITrackMissionMessage.DetectObjectInfo detectObjectInfo : infoListList) {
                    DetectObjectInfoBean detectObjectInfoBean = new DetectObjectInfoBean(0.0f, 0.0f, 0.0f, 0.0f, null, 0, 63, null);
                    detectObjectInfoBean.setStartX((float) (detectObjectInfo.getStartX() / Math.pow(10.0d, 4.0d)));
                    detectObjectInfoBean.setStartY((float) (detectObjectInfo.getStartY() / Math.pow(10.0d, 4.0d)));
                    detectObjectInfoBean.setWidth((float) (detectObjectInfo.getWidth() / Math.pow(10.0d, 4.0d)));
                    detectObjectInfoBean.setHeight((float) (detectObjectInfo.getHeight() / Math.pow(10.0d, 4.0d)));
                    detectObjectInfoBean.setType(DetectTargetEnum.Companion.findEnum(detectObjectInfo.getType()));
                    detectObjectInfoBean.setStatus(detectObjectInfo.getStatus());
                    arrayList.add(detectObjectInfoBean);
                }
                detectTrackAreaNotifyBean2.setInfoList(arrayList);
            }
            detectTrackAreaNotifyBean = detectTrackAreaNotifyBean2;
        }
        return detectTrackAreaNotifyBean;
    }
}
