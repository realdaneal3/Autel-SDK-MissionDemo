package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.MissionWaypoint;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointStatusReportNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionTypeEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/WaypointStatusReportNtfyConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean;", "Lautel/protocol/MissionWaypoint$MissionWaypointStatusReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/WaypointStatusReportNtfyConverter.class */
public final class WaypointStatusReportNtfyConverter extends IAutelConverter<MissionWaypointStatusReportNtfyBean, MissionWaypoint.MissionWaypointStatusReportNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionWaypointStatusReportNtfyBean fromJsonStr2(@NotNull String str) {
        return (MissionWaypointStatusReportNtfyBean) n0.a(str, "str", str, MissionWaypointStatusReportNtfyBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionWaypointStatusReportNtfyBean(1345454L, 10, 10, 10, MissionTypeEnum.DELAYSUR, 5, 7, MissionCurrentStateEnum.FINISH, 2, 3, 3, 3, 3));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionWaypointStatusReportNtfyBean missionWaypointStatusReportNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionWaypointStatusReportNtfyBean, "bean");
        MissionWaypoint.MissionWaypointStatusReportNtfy.Builder builderNewBuilder = MissionWaypoint.MissionWaypointStatusReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionWaypointStatusReportNtfyBean, builderNewBuilder, missionWaypointStatusReportNtfyBean.getClass(), builderNewBuilder.getClass());
        MissionWaypoint.MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfyM6884build = builderNewBuilder.m6884build();
        if (missionWaypointStatusReportNtfyM6884build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(missionWaypointStatusReportNtfyM6884build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionWaypointStatusReportNtfyBean unpack2(@Nullable Any any) {
        MissionWaypointStatusReportNtfyBean missionWaypointStatusReportNtfyBean;
        MissionWaypoint.MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, MissionWaypoint.MissionWaypointStatusReportNtfy.class);
        if (missionWaypointStatusReportNtfyUnpackMessage == null) {
            missionWaypointStatusReportNtfyBean = null;
        } else {
            MissionWaypointStatusReportNtfyBean missionWaypointStatusReportNtfyBean2 = new MissionWaypointStatusReportNtfyBean(0L, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 8191, null);
            missionWaypointStatusReportNtfyBean2.setTimestamp(missionWaypointStatusReportNtfyUnpackMessage.getTimestamp());
            missionWaypointStatusReportNtfyBean2.setMissionId(missionWaypointStatusReportNtfyUnpackMessage.getMissionId());
            missionWaypointStatusReportNtfyBean2.setWpSeq(missionWaypointStatusReportNtfyUnpackMessage.getWpSeq());
            missionWaypointStatusReportNtfyBean2.setRemainDistance(missionWaypointStatusReportNtfyUnpackMessage.getRemainDistance());
            missionWaypointStatusReportNtfyBean2.setMissionType(MissionTypeEnum.Companion.findEnum(missionWaypointStatusReportNtfyUnpackMessage.getMissionType()));
            missionWaypointStatusReportNtfyBean2.setPhotoNum(missionWaypointStatusReportNtfyUnpackMessage.getPhotoNum());
            missionWaypointStatusReportNtfyBean2.setRemainTime(missionWaypointStatusReportNtfyUnpackMessage.getRemainTime());
            missionWaypointStatusReportNtfyBean2.setStatus(MissionCurrentStateEnum.Companion.findEnum(missionWaypointStatusReportNtfyUnpackMessage.getStatus()));
            missionWaypointStatusReportNtfyBean2.setGuid(missionWaypointStatusReportNtfyUnpackMessage.getGuid());
            missionWaypointStatusReportNtfyBean2.setActionSeq(missionWaypointStatusReportNtfyUnpackMessage.getActionSeq());
            missionWaypointStatusReportNtfyBean2.setArrived(missionWaypointStatusReportNtfyUnpackMessage.getArrived());
            missionWaypointStatusReportNtfyBean2.setSpeedSet(missionWaypointStatusReportNtfyUnpackMessage.getSpeedSet());
            missionWaypointStatusReportNtfyBean2.setPercent(missionWaypointStatusReportNtfyUnpackMessage.getPercent());
            missionWaypointStatusReportNtfyBean = missionWaypointStatusReportNtfyBean2;
        }
        return missionWaypointStatusReportNtfyBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
