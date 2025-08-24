package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.MissionWaypoint;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionSwarmUploadFileNtfyBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionSwarmUploadFileNtfyBeanConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmUploadFileNtfyBean;", "Lautel/protocol/MissionWaypoint$MissionWaypointStatusReportNtfy;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionSwarmUploadFileNtfyBeanConverter.class */
public final class MissionSwarmUploadFileNtfyBeanConverter extends IAutelConverter<MissionSwarmUploadFileNtfyBean, MissionWaypoint.MissionWaypointStatusReportNtfy> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionSwarmUploadFileNtfyBean fromJsonStr2(@NotNull String str) {
        return (MissionSwarmUploadFileNtfyBean) n0.a(str, "str", str, MissionSwarmUploadFileNtfyBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionSwarmUploadFileNtfyBean(1345454, 0, 1));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionSwarmUploadFileNtfyBean missionSwarmUploadFileNtfyBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionSwarmUploadFileNtfyBean, "bean");
        MissionWaypoint.MissionSwarmUploadFileNtfy.Builder builderNewBuilder = MissionWaypoint.MissionSwarmUploadFileNtfy.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionSwarmUploadFileNtfyBean, builderNewBuilder, missionSwarmUploadFileNtfyBean.getClass(), builderNewBuilder.getClass());
        MissionWaypoint.MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfyM6743build = builderNewBuilder.m6743build();
        if (missionSwarmUploadFileNtfyM6743build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(missionSwarmUploadFileNtfyM6743build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionSwarmUploadFileNtfyBean unpack2(@Nullable Any any) {
        MissionSwarmUploadFileNtfyBean missionSwarmUploadFileNtfyBean;
        MissionWaypoint.MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfyUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, MissionWaypoint.MissionSwarmUploadFileNtfy.class);
        if (missionSwarmUploadFileNtfyUnpackMessage == null) {
            missionSwarmUploadFileNtfyBean = null;
        } else {
            MissionSwarmUploadFileNtfyBean missionSwarmUploadFileNtfyBean2 = new MissionSwarmUploadFileNtfyBean(0, 0, 0, 7, null);
            missionSwarmUploadFileNtfyBean2.setMissionId(missionSwarmUploadFileNtfyUnpackMessage.getMissionId());
            missionSwarmUploadFileNtfyBean2.setFileTyp(missionSwarmUploadFileNtfyUnpackMessage.getFileType());
            missionSwarmUploadFileNtfyBean2.setResultCode(missionSwarmUploadFileNtfyUnpackMessage.getResultCode());
            missionSwarmUploadFileNtfyBean = missionSwarmUploadFileNtfyBean2;
        }
        return missionSwarmUploadFileNtfyBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
