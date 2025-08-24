package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.MissionWaypoint;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointStatusReportNtfyBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionInterestPointEnum;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionInterestPointStatusReportNtfyConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStatusReportNtfyBean;", "Lautel/protocol/MissionWaypoint$MissionInterestPointStatusReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionInterestPointStatusReportNtfyConverter.class */
public final class MissionInterestPointStatusReportNtfyConverter extends IAutelConverter<MissionInterestPointStatusReportNtfyBean, MissionWaypoint.MissionInterestPointStatusReportNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionInterestPointStatusReportNtfyBean fromJsonStr2(@NotNull String str) {
        return (MissionInterestPointStatusReportNtfyBean) n0.a(str, "str", str, MissionInterestPointStatusReportNtfyBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionInterestPointStatusReportNtfyBean(0L, 0, 0, null, 0, null, 63, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionInterestPointStatusReportNtfyBean missionInterestPointStatusReportNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionInterestPointStatusReportNtfyBean, "bean");
        MissionWaypoint.MissionInterestPointStatusReportNtfy.Builder builderNewBuilder = MissionWaypoint.MissionInterestPointStatusReportNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionInterestPointStatusReportNtfyBean, builderNewBuilder, missionInterestPointStatusReportNtfyBean.getClass(), builderNewBuilder.getClass());
        MissionWaypoint.MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfyM6602build = builderNewBuilder.m6602build();
        if (missionInterestPointStatusReportNtfyM6602build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(missionInterestPointStatusReportNtfyM6602build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionInterestPointStatusReportNtfyBean unpack2(@Nullable Any any) {
        MissionInterestPointStatusReportNtfyBean missionInterestPointStatusReportNtfyBean;
        MissionWaypoint.MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, MissionWaypoint.MissionInterestPointStatusReportNtfy.class);
        if (missionInterestPointStatusReportNtfyUnpackMessage == null) {
            missionInterestPointStatusReportNtfyBean = null;
        } else {
            MissionInterestPointStatusReportNtfyBean missionInterestPointStatusReportNtfyBean2 = new MissionInterestPointStatusReportNtfyBean(0L, 0, 0, null, 0, null, 63, null);
            missionInterestPointStatusReportNtfyBean2.setTimestamp(missionInterestPointStatusReportNtfyUnpackMessage.getTimestamp());
            missionInterestPointStatusReportNtfyBean2.setMissionId(missionInterestPointStatusReportNtfyUnpackMessage.getMissionId());
            missionInterestPointStatusReportNtfyBean2.setRemainDistance(missionInterestPointStatusReportNtfyUnpackMessage.getRemainDistance());
            missionInterestPointStatusReportNtfyBean2.setMissionType(MissionInterestPointEnum.Companion.findEnum(missionInterestPointStatusReportNtfyUnpackMessage.getMissionType()));
            missionInterestPointStatusReportNtfyBean2.setPercent(missionInterestPointStatusReportNtfyUnpackMessage.getPercent());
            missionInterestPointStatusReportNtfyBean2.setStatus(MissionCurrentStateEnum.Companion.findEnum(missionInterestPointStatusReportNtfyUnpackMessage.getStatus()));
            missionInterestPointStatusReportNtfyBean = missionInterestPointStatusReportNtfyBean2;
        }
        return missionInterestPointStatusReportNtfyBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
