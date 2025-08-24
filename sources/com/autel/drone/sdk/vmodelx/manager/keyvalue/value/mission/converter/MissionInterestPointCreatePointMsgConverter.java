package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.converter;

import autel.protocol.DroneBaseParamModel;
import autel.protocol.MissionWaypoint;
import com.autel.base.proguard.n0;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean.MissionInterestPointCreatePointMsgBean;
import com.autel.drone.sdk.vmodelx.utils.ReflectUtil;
import com.google.gson.Gson;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionInterestPointCreatePointMsgConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointMsgBean;", "Lautel/protocol/MissionWaypoint$MissionInterestPointCreatePointMsg;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/converter/MissionInterestPointCreatePointMsgConverter.class */
public final class MissionInterestPointCreatePointMsgConverter extends IAutelConverter<MissionInterestPointCreatePointMsgBean, MissionWaypoint.MissionInterestPointCreatePointMsg> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr */
    public MissionInterestPointCreatePointMsgBean fromJsonStr2(@NotNull String str) {
        return (MissionInterestPointCreatePointMsgBean) n0.a(str, "str", str, MissionInterestPointCreatePointMsgBean.class);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(new MissionInterestPointCreatePointMsgBean(0.0f, 0.0f, 0.0f, 0.0f, 15, null));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull MissionInterestPointCreatePointMsgBean missionInterestPointCreatePointMsgBean) throws IllegalAccessException, UninitializedMessageException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(missionInterestPointCreatePointMsgBean, "bean");
        MissionWaypoint.MissionInterestPointCreatePointMsg.Builder builderNewBuilder = MissionWaypoint.MissionInterestPointCreatePointMsg.newBuilder();
        ReflectUtil.INSTANCE.evaluationToProto(missionInterestPointCreatePointMsgBean, builderNewBuilder, missionInterestPointCreatePointMsgBean.getClass(), builderNewBuilder.getClass());
        MissionWaypoint.MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsgM6414build = builderNewBuilder.m6414build();
        if (missionInterestPointCreatePointMsgM6414build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(missionInterestPointCreatePointMsgM6414build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public MissionInterestPointCreatePointMsgBean unpack2(@Nullable Any any) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        MissionInterestPointCreatePointMsgBean missionInterestPointCreatePointMsgBean;
        MissionWaypoint.MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsgUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, MissionWaypoint.MissionInterestPointCreatePointMsg.class);
        if (missionInterestPointCreatePointMsgUnpackMessage == null) {
            missionInterestPointCreatePointMsgBean = null;
        } else {
            MissionInterestPointCreatePointMsgBean missionInterestPointCreatePointMsgBean2 = new MissionInterestPointCreatePointMsgBean(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            ReflectUtil.INSTANCE.evaluationFromProto(missionInterestPointCreatePointMsgBean2, missionInterestPointCreatePointMsgUnpackMessage, MissionInterestPointCreatePointMsgBean.class, MissionWaypoint.MissionInterestPointCreatePointMsg.class);
            missionInterestPointCreatePointMsgBean = missionInterestPointCreatePointMsgBean2;
        }
        return missionInterestPointCreatePointMsgBean;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
