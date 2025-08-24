package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice;

import autel.protocol.AITrackMissionMessage;
import autel.protocol.DroneBaseParamModel;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018��2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001a\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/SecurityDetectTargetTypeSetConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "Lautel/protocol/AITrackMissionMessage$DetectTargetTypeSet;", "()V", "fromJsonStr", "str", "", "getJsonStr", "getParameterMessageType", "Lautel/protocol/DroneBaseParamModel$DroneParameterType;", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/SecurityDetectTargetTypeSetConvert.class */
public final class SecurityDetectTargetTypeSetConvert extends IAutelConverter<List<? extends DetectTargetEnum>, AITrackMissionMessage.DetectTargetTypeSet> {
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public String getJsonStr() {
        return new Gson().toJson(CollectionsKt.mutableListOf(new DetectTargetEnum[]{DetectTargetEnum.SECURITY_SOLDIER, DetectTargetEnum.SECURITY_SMOKE}));
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: fromJsonStr, reason: merged with bridge method [inline-methods] */
    public List<? extends DetectTargetEnum> fromJsonStr2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return (List) new Gson().fromJson(str, new TypeToken<List<? extends DetectTargetEnum>>() { // from class: com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.SecurityDetectTargetTypeSetConvert.fromJsonStr.1
        }.getType());
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@NotNull List<? extends DetectTargetEnum> list) throws UninitializedMessageException {
        Intrinsics.checkNotNullParameter(list, "bean");
        AITrackMissionMessage.DetectTargetTypeSet.Builder builderNewBuilder = AITrackMissionMessage.DetectTargetTypeSet.newBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addTargetTypeList(((DetectTargetEnum) it.next()).getValue());
        }
        AITrackMissionMessage.DetectTargetTypeSet detectTargetTypeSetM186build = builderNewBuilder.m186build();
        if (detectTargetTypeSetM186build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(detectTargetTypeSetM186build);
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public List<? extends DetectTargetEnum> unpack2(@Nullable Any any) {
        ArrayList arrayList;
        AITrackMissionMessage.DetectTargetTypeSet detectTargetTypeSetUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AITrackMissionMessage.DetectTargetTypeSet.class);
        if (detectTargetTypeSetUnpackMessage == null) {
            arrayList = null;
        } else {
            AITrackMissionMessage.DetectTargetTypeSet detectTargetTypeSet = detectTargetTypeSetUnpackMessage;
            arrayList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            List<Integer> targetTypeListList = detectTargetTypeSet.getTargetTypeListList();
            Intrinsics.checkNotNullExpressionValue(targetTypeListList, "it.targetTypeListList");
            for (Integer num : targetTypeListList) {
                DetectTargetEnum.Companion companion = DetectTargetEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "it1");
                arrayList.add(companion.findEnum(num.intValue()));
            }
        }
        return arrayList;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @NotNull
    public DroneBaseParamModel.DroneParameterType getParameterMessageType() {
        return DroneBaseParamModel.DroneParameterType.ANY_DATA;
    }
}
