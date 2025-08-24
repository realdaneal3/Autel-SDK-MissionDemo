package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice;

import autel.protocol.AITrackMissionMessage;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.ObjectInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.TrackAreaNotifyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import com.google.protobuf.Any;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/TrackAreaNotifyConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/TrackAreaNotifyBean;", "Lautel/protocol/AITrackMissionMessage$TrackAreaInfo;", "()V", "unpack", "message", "Lcom/google/protobuf/Any;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/TrackAreaNotifyConvert.class */
public final class TrackAreaNotifyConvert extends IAutelConverter<TrackAreaNotifyBean, AITrackMissionMessage.TrackAreaInfo> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public TrackAreaNotifyBean unpack2(@Nullable Any any) {
        TrackAreaNotifyBean trackAreaNotifyBean;
        AITrackMissionMessage.TrackAreaInfo trackAreaInfoUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AITrackMissionMessage.TrackAreaInfo.class);
        if (trackAreaInfoUnpackMessage == null) {
            trackAreaNotifyBean = null;
        } else {
            TrackAreaNotifyBean trackAreaNotifyBean2 = new TrackAreaNotifyBean(0L, 0, 0, 0, 0, null, 63, null);
            trackAreaNotifyBean2.setTimestamp(trackAreaInfoUnpackMessage.getTimestamp());
            trackAreaNotifyBean2.setResolutionWidth(trackAreaInfoUnpackMessage.getResolutionWidth());
            trackAreaNotifyBean2.setResolutionHeight(trackAreaInfoUnpackMessage.getResolutionHeight());
            trackAreaNotifyBean2.setObjNum(trackAreaInfoUnpackMessage.getObjNum());
            List<AITrackMissionMessage.ObjectInfo> infoListList = trackAreaInfoUnpackMessage.getInfoListList();
            if (infoListList != null) {
                ArrayList arrayList = new ArrayList();
                for (AITrackMissionMessage.ObjectInfo objectInfo : infoListList) {
                    ObjectInfoBean objectInfoBean = new ObjectInfoBean(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, null, 16383, null);
                    objectInfoBean.setStartX(objectInfo.getStartX());
                    objectInfoBean.setStartY(objectInfo.getStartY());
                    objectInfoBean.setWidth(objectInfo.getWidth());
                    objectInfoBean.setHeight(objectInfo.getHeight());
                    objectInfoBean.setType(DetectTargetEnum.Companion.findEnum(objectInfo.getType()));
                    objectInfoBean.setConfidence(objectInfo.getConfidence());
                    objectInfoBean.setObjectId(objectInfo.getObjectId());
                    objectInfoBean.setStatus(objectInfo.getStatus());
                    objectInfoBean.setTruncation(objectInfo.getTruncation());
                    objectInfoBean.setOcclusion(objectInfo.getOcclusion());
                    objectInfoBean.setPose(objectInfo.getPose());
                    objectInfoBean.setAge(objectInfo.getAge());
                    objectInfoBean.setInfo(objectInfo.getInfo());
                    arrayList.add(objectInfoBean);
                }
                trackAreaNotifyBean2.setInfoList(arrayList);
            }
            trackAreaNotifyBean = trackAreaNotifyBean2;
        }
        return trackAreaNotifyBean;
    }
}
