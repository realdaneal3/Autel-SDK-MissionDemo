package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.AiDetectSceneTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.AiLensTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J/\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/AIDetectConfigBean;", "", "sceneType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;", "targetTypeList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "aiLensTypeEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiLensTypeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;Ljava/util/List;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiLensTypeEnum;)V", "getAiLensTypeEnum", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiLensTypeEnum;", "setAiLensTypeEnum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiLensTypeEnum;)V", "getSceneType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;", "setSceneType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/AiDetectSceneTypeEnum;)V", "getTargetTypeList", "()Ljava/util/List;", "setTargetTypeList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/AIDetectConfigBean.class */
public final class AIDetectConfigBean {

    @NotNull
    private AiDetectSceneTypeEnum sceneType;

    @Nullable
    private List<? extends DetectTargetEnum> targetTypeList;

    @NotNull
    private AiLensTypeEnum aiLensTypeEnum;

    public AIDetectConfigBean(@NotNull AiDetectSceneTypeEnum aiDetectSceneTypeEnum, @Nullable List<? extends DetectTargetEnum> list, @NotNull AiLensTypeEnum aiLensTypeEnum) {
        Intrinsics.checkNotNullParameter(aiDetectSceneTypeEnum, "sceneType");
        Intrinsics.checkNotNullParameter(aiLensTypeEnum, "aiLensTypeEnum");
        this.sceneType = aiDetectSceneTypeEnum;
        this.targetTypeList = list;
        this.aiLensTypeEnum = aiLensTypeEnum;
    }

    public /* synthetic */ AIDetectConfigBean(AiDetectSceneTypeEnum aiDetectSceneTypeEnum, List list, AiLensTypeEnum aiLensTypeEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AiDetectSceneTypeEnum.UNRECOGNIZED : aiDetectSceneTypeEnum, (i & 2) != 0 ? null : list, (i & 4) != 0 ? AiLensTypeEnum.Visible : aiLensTypeEnum);
    }

    public static /* synthetic */ AIDetectConfigBean copy$default(AIDetectConfigBean aIDetectConfigBean, AiDetectSceneTypeEnum aiDetectSceneTypeEnum, List list, AiLensTypeEnum aiLensTypeEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            aiDetectSceneTypeEnum = aIDetectConfigBean.sceneType;
        }
        if ((i & 2) != 0) {
            list = aIDetectConfigBean.targetTypeList;
        }
        if ((i & 4) != 0) {
            aiLensTypeEnum = aIDetectConfigBean.aiLensTypeEnum;
        }
        return aIDetectConfigBean.copy(aiDetectSceneTypeEnum, list, aiLensTypeEnum);
    }

    public AIDetectConfigBean() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final AiDetectSceneTypeEnum getSceneType() {
        return this.sceneType;
    }

    public final void setSceneType(@NotNull AiDetectSceneTypeEnum aiDetectSceneTypeEnum) {
        Intrinsics.checkNotNullParameter(aiDetectSceneTypeEnum, "<set-?>");
        this.sceneType = aiDetectSceneTypeEnum;
    }

    @Nullable
    public final List<DetectTargetEnum> getTargetTypeList() {
        return this.targetTypeList;
    }

    public final void setTargetTypeList(@Nullable List<? extends DetectTargetEnum> list) {
        this.targetTypeList = list;
    }

    @NotNull
    public final AiLensTypeEnum getAiLensTypeEnum() {
        return this.aiLensTypeEnum;
    }

    public final void setAiLensTypeEnum(@NotNull AiLensTypeEnum aiLensTypeEnum) {
        Intrinsics.checkNotNullParameter(aiLensTypeEnum, "<set-?>");
        this.aiLensTypeEnum = aiLensTypeEnum;
    }

    @NotNull
    public final AiDetectSceneTypeEnum component1() {
        return this.sceneType;
    }

    @Nullable
    public final List<DetectTargetEnum> component2() {
        return this.targetTypeList;
    }

    @NotNull
    public final AiLensTypeEnum component3() {
        return this.aiLensTypeEnum;
    }

    @NotNull
    public final AIDetectConfigBean copy(@NotNull AiDetectSceneTypeEnum aiDetectSceneTypeEnum, @Nullable List<? extends DetectTargetEnum> list, @NotNull AiLensTypeEnum aiLensTypeEnum) {
        Intrinsics.checkNotNullParameter(aiDetectSceneTypeEnum, "sceneType");
        Intrinsics.checkNotNullParameter(aiLensTypeEnum, "aiLensTypeEnum");
        return new AIDetectConfigBean(aiDetectSceneTypeEnum, list, aiLensTypeEnum);
    }

    @NotNull
    public String toString() {
        return "AIDetectConfigBean(sceneType=" + this.sceneType + ", targetTypeList=" + this.targetTypeList + ", aiLensTypeEnum=" + this.aiLensTypeEnum + ")";
    }

    public int hashCode() {
        int iHashCode = this.sceneType.hashCode() * 31;
        List<? extends DetectTargetEnum> list = this.targetTypeList;
        return this.aiLensTypeEnum.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIDetectConfigBean)) {
            return false;
        }
        AIDetectConfigBean aIDetectConfigBean = (AIDetectConfigBean) obj;
        return this.sceneType == aIDetectConfigBean.sceneType && Intrinsics.areEqual(this.targetTypeList, aIDetectConfigBean.targetTypeList) && this.aiLensTypeEnum == aIDetectConfigBean.aiLensTypeEnum;
    }
}
