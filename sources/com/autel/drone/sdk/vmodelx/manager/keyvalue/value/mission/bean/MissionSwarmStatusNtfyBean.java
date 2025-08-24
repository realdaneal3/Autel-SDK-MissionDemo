package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.SwarmMissionTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006'"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmStatusNtfyBean;", "", "missionId", "", "taskPointIndex", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "runTaskType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/SwarmMissionTypeEnum;", "taskStageIndex", "(IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/SwarmMissionTypeEnum;I)V", "getMissionId", "()I", "setMissionId", "(I)V", "getRunTaskType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/SwarmMissionTypeEnum;", "setRunTaskType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/SwarmMissionTypeEnum;)V", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getTaskPointIndex", "setTaskPointIndex", "getTaskStageIndex", "setTaskStageIndex", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmStatusNtfyBean.class */
public final class MissionSwarmStatusNtfyBean {
    private int missionId;
    private int taskPointIndex;

    @NotNull
    private MissionCurrentStateEnum status;

    @NotNull
    private SwarmMissionTypeEnum runTaskType;
    private int taskStageIndex;

    public MissionSwarmStatusNtfyBean(int i, int i2, @NotNull MissionCurrentStateEnum missionCurrentStateEnum, @NotNull SwarmMissionTypeEnum swarmMissionTypeEnum, int i3) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        Intrinsics.checkNotNullParameter(swarmMissionTypeEnum, "runTaskType");
        this.missionId = i;
        this.taskPointIndex = i2;
        this.status = missionCurrentStateEnum;
        this.runTaskType = swarmMissionTypeEnum;
        this.taskStageIndex = i3;
    }

    public /* synthetic */ MissionSwarmStatusNtfyBean(int i, int i2, MissionCurrentStateEnum missionCurrentStateEnum, SwarmMissionTypeEnum swarmMissionTypeEnum, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? MissionCurrentStateEnum.UNKNOWN : missionCurrentStateEnum, (i4 & 8) != 0 ? SwarmMissionTypeEnum.UNKNOWN : swarmMissionTypeEnum, (i4 & 16) != 0 ? 4 : i3);
    }

    public static /* synthetic */ MissionSwarmStatusNtfyBean copy$default(MissionSwarmStatusNtfyBean missionSwarmStatusNtfyBean, int i, int i2, MissionCurrentStateEnum missionCurrentStateEnum, SwarmMissionTypeEnum swarmMissionTypeEnum, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = missionSwarmStatusNtfyBean.missionId;
        }
        if ((i4 & 2) != 0) {
            i2 = missionSwarmStatusNtfyBean.taskPointIndex;
        }
        if ((i4 & 4) != 0) {
            missionCurrentStateEnum = missionSwarmStatusNtfyBean.status;
        }
        if ((i4 & 8) != 0) {
            swarmMissionTypeEnum = missionSwarmStatusNtfyBean.runTaskType;
        }
        if ((i4 & 16) != 0) {
            i3 = missionSwarmStatusNtfyBean.taskStageIndex;
        }
        return missionSwarmStatusNtfyBean.copy(i, i2, missionCurrentStateEnum, swarmMissionTypeEnum, i3);
    }

    public MissionSwarmStatusNtfyBean() {
        this(0, 0, null, null, 0, 31, null);
    }

    public final int getMissionId() {
        return this.missionId;
    }

    public final void setMissionId(int i) {
        this.missionId = i;
    }

    public final int getTaskPointIndex() {
        return this.taskPointIndex;
    }

    public final void setTaskPointIndex(int i) {
        this.taskPointIndex = i;
    }

    @NotNull
    public final MissionCurrentStateEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "<set-?>");
        this.status = missionCurrentStateEnum;
    }

    @NotNull
    public final SwarmMissionTypeEnum getRunTaskType() {
        return this.runTaskType;
    }

    public final void setRunTaskType(@NotNull SwarmMissionTypeEnum swarmMissionTypeEnum) {
        Intrinsics.checkNotNullParameter(swarmMissionTypeEnum, "<set-?>");
        this.runTaskType = swarmMissionTypeEnum;
    }

    public final int getTaskStageIndex() {
        return this.taskStageIndex;
    }

    public final void setTaskStageIndex(int i) {
        this.taskStageIndex = i;
    }

    public final int component1() {
        return this.missionId;
    }

    public final int component2() {
        return this.taskPointIndex;
    }

    @NotNull
    public final MissionCurrentStateEnum component3() {
        return this.status;
    }

    @NotNull
    public final SwarmMissionTypeEnum component4() {
        return this.runTaskType;
    }

    public final int component5() {
        return this.taskStageIndex;
    }

    @NotNull
    public final MissionSwarmStatusNtfyBean copy(int i, int i2, @NotNull MissionCurrentStateEnum missionCurrentStateEnum, @NotNull SwarmMissionTypeEnum swarmMissionTypeEnum, int i3) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        Intrinsics.checkNotNullParameter(swarmMissionTypeEnum, "runTaskType");
        return new MissionSwarmStatusNtfyBean(i, i2, missionCurrentStateEnum, swarmMissionTypeEnum, i3);
    }

    @NotNull
    public String toString() {
        return "MissionSwarmStatusNtfyBean(missionId=" + this.missionId + ", taskPointIndex=" + this.taskPointIndex + ", status=" + this.status + ", runTaskType=" + this.runTaskType + ", taskStageIndex=" + this.taskStageIndex + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.taskStageIndex) + ((this.runTaskType.hashCode() + ((this.status.hashCode() + r0.a(this.taskPointIndex, Integer.hashCode(this.missionId) * 31, 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionSwarmStatusNtfyBean)) {
            return false;
        }
        MissionSwarmStatusNtfyBean missionSwarmStatusNtfyBean = (MissionSwarmStatusNtfyBean) obj;
        return this.missionId == missionSwarmStatusNtfyBean.missionId && this.taskPointIndex == missionSwarmStatusNtfyBean.taskPointIndex && this.status == missionSwarmStatusNtfyBean.status && this.runTaskType == missionSwarmStatusNtfyBean.runTaskType && this.taskStageIndex == missionSwarmStatusNtfyBean.taskStageIndex;
    }
}
