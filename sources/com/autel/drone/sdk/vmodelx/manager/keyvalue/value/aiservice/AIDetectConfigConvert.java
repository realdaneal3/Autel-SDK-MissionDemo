package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice;

import autel.protocol.AITrackMissionMessage;
import com.autel.drone.sdk.vmodelx.extensions.AnyUtil;
import com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean.AIDetectConfigBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.AiDetectSceneTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.AiLensTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import com.google.protobuf.Any;
import com.google.protobuf.UninitializedMessageException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018�� \n2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/AIDetectConfigConvert;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/AIDetectConfigBean;", "Lautel/protocol/AITrackMissionMessage$AIDetectConfig;", "()V", "pack", "Lcom/google/protobuf/Any;", "bean", "unpack", "message", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/AIDetectConfigConvert.class */
public final class AIDetectConfigConvert extends IAutelConverter<AIDetectConfigBean, AITrackMissionMessage.AIDetectConfig> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/AIDetectConfigConvert$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/AIDetectConfigConvert$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AiDetectSceneTypeEnum findEnum(int i) {
            AiDetectSceneTypeEnum[] aiDetectSceneTypeEnumArrValues = AiDetectSceneTypeEnum.values();
            int i2 = 0;
            int length = aiDetectSceneTypeEnumArrValues.length;
            while (i2 < length) {
                AiDetectSceneTypeEnum aiDetectSceneTypeEnum = aiDetectSceneTypeEnumArrValues[i2];
                i2++;
                if (aiDetectSceneTypeEnum.getValue() == i) {
                    return aiDetectSceneTypeEnum;
                }
            }
            return AiDetectSceneTypeEnum.UNRECOGNIZED;
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    public Any pack(@Nullable AIDetectConfigBean aIDetectConfigBean) throws UninitializedMessageException {
        AiDetectSceneTypeEnum sceneType;
        AiLensTypeEnum aiLensTypeEnum;
        List<DetectTargetEnum> targetTypeList;
        AITrackMissionMessage.AIDetectConfig.Builder builderNewBuilder = AITrackMissionMessage.AIDetectConfig.newBuilder();
        if (aIDetectConfigBean != null && (targetTypeList = aIDetectConfigBean.getTargetTypeList()) != null) {
            Iterator<T> it = targetTypeList.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addTargetTypeList(((DetectTargetEnum) it.next()).getValue());
            }
        }
        Integer numValueOf = (aIDetectConfigBean == null || (sceneType = aIDetectConfigBean.getSceneType()) == null) ? null : Integer.valueOf(sceneType.getValue());
        builderNewBuilder.setSceneType(numValueOf == null ? AiDetectSceneTypeEnum.UNRECOGNIZED.getValue() : numValueOf.intValue());
        Integer numValueOf2 = (aIDetectConfigBean == null || (aiLensTypeEnum = aIDetectConfigBean.getAiLensTypeEnum()) == null) ? null : Integer.valueOf(aiLensTypeEnum.getValue());
        builderNewBuilder.setLensType(numValueOf2 == null ? AiLensTypeEnum.Visible.getValue() : numValueOf2.intValue());
        AITrackMissionMessage.AIDetectConfig aIDetectConfigM41build = builderNewBuilder.m41build();
        if (aIDetectConfigM41build == null) {
            return null;
        }
        return AnyUtil.INSTANCE.packMessage(aIDetectConfigM41build);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter
    @Nullable
    /* renamed from: unpack */
    public AIDetectConfigBean unpack2(@Nullable Any any) {
        AIDetectConfigBean aIDetectConfigBean;
        AITrackMissionMessage.AIDetectConfig aIDetectConfigUnpackMessage = any == null ? null : ProtoAnyExtensionKt.unpackMessage(any, AITrackMissionMessage.AIDetectConfig.class);
        if (aIDetectConfigUnpackMessage == null) {
            aIDetectConfigBean = null;
        } else {
            AIDetectConfigBean aIDetectConfigBean2 = new AIDetectConfigBean(null, null, null, 7, null);
            ArrayList arrayList = new ArrayList();
            List<Integer> targetTypeListList = aIDetectConfigUnpackMessage.getTargetTypeListList();
            Intrinsics.checkNotNullExpressionValue(targetTypeListList, "it.targetTypeListList");
            for (Integer num : targetTypeListList) {
                DetectTargetEnum.Companion companion = DetectTargetEnum.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "it1");
                arrayList.add(companion.findEnum(num.intValue()));
            }
            aIDetectConfigBean2.setTargetTypeList(arrayList);
            aIDetectConfigBean2.setSceneType(Companion.findEnum(aIDetectConfigUnpackMessage.getSceneType()));
            aIDetectConfigBean2.setAiLensTypeEnum(AiLensTypeEnum.Companion.findEnum(aIDetectConfigUnpackMessage.getLensType()));
            aIDetectConfigBean = aIDetectConfigBean2;
        }
        return aIDetectConfigBean;
    }
}
