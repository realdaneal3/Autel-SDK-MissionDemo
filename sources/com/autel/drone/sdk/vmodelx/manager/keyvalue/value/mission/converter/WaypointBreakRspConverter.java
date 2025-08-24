package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.MissionWaypoint;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionQueryStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionWaypointBreakRspBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/WaypointBreakRspConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointBreakRspBean;", "Lautel/protocol/MissionWaypoint$MissionWaypointBreakRsp;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/WaypointBreakRspConverter.class */
public final class WaypointBreakRspConverter extends IAutelConverter<MissionWaypointBreakRspBean, MissionWaypoint.MissionWaypointBreakRsp> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionWaypointBreakRspBean fromJsonStr2(@NotNull String str) {
        return (MissionWaypointBreakRspBean) n0.a(str, "str", str, MissionWaypointBreakRspBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionWaypointBreakRspBean(0, 0, 0, 0.0d, 0.0d, 0.0d, null, null, 255, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionWaypointBreakRspBean missionWaypointBreakRspBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionWaypointBreakRspBean, "bean");
        MissionWaypoint.MissionWaypointBreakRsp.Builder builderNewBuilder = MissionWaypoint.MissionWaypointBreakRsp.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionWaypointBreakRspBean, builderNewBuilder, missionWaypointBreakRspBean.getClass(), builderNewBuilder.getClass());
        MissionWaypoint.MissionWaypointBreakRsp missionWaypointBreakRspM6790build = builderNewBuilder.m6790build();
        if (missionWaypointBreakRspM6790build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(missionWaypointBreakRspM6790build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionWaypointBreakRspBean unpack2(@Nullable Any any) {
        MissionWaypointBreakRspBean missionWaypointBreakRspBean;
        MissionWaypoint.MissionWaypointBreakRsp missionWaypointBreakRspUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, MissionWaypoint.MissionWaypointBreakRsp.class);
        if (missionWaypointBreakRspUnpackMessage == null) {
            missionWaypointBreakRspBean = null;
        } else {
            MissionWaypointBreakRspBean missionWaypointBreakRspBean2 = new MissionWaypointBreakRspBean(0, 0, 0, 0.0d, 0.0d, 0.0d, null, null, 255, null);
            missionWaypointBreakRspBean2.setMissionId(missionWaypointBreakRspUnpackMessage.getMissionId());
            missionWaypointBreakRspBean2.setExecuteIndex(missionWaypointBreakRspUnpackMessage.getExecuteIndex());
            missionWaypointBreakRspBean2.setMissionType(missionWaypointBreakRspUnpackMessage.getMissionType());
            missionWaypointBreakRspBean2.setLat(missionWaypointBreakRspUnpackMessage.getLat() / Math.pow(10.0d, 7.0d));
            missionWaypointBreakRspBean2.setLon(missionWaypointBreakRspUnpackMessage.getLon() / Math.pow(10.0d, 7.0d));
            missionWaypointBreakRspBean2.setAlt(missionWaypointBreakRspUnpackMessage.getAlt() / Math.pow(10.0d, 3.0d));
            missionWaypointBreakRspBean2.setStatus(MissionQueryStatusEnum.Companion.findEnum(missionWaypointBreakRspUnpackMessage.getStatus()));
            missionWaypointBreakRspBean2.setExecuteStatus(MissionCurrentStateEnum.Companion.findEnum(missionWaypointBreakRspUnpackMessage.getExecuteStatus()));
            missionWaypointBreakRspBean = missionWaypointBreakRspBean2;
        }
        return missionWaypointBreakRspBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
