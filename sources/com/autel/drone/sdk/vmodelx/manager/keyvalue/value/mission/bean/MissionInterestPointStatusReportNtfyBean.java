package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionInterestPointEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003JE\u0010'\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStatusReportNtfyBean;", "", "timestamp", "", "missionId", "", "remainDistance", "missionType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;", "percent", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "(JIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getMissionId", "()I", "setMissionId", "(I)V", "getMissionType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;", "setMissionType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionInterestPointEnum;)V", "getPercent", "setPercent", "getRemainDistance", "setRemainDistance", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointStatusReportNtfyBean.class */
public final class MissionInterestPointStatusReportNtfyBean {
    private long timestamp;
    private int missionId;
    private int remainDistance;

    @NotNull
    private MissionInterestPointEnum missionType;
    private int percent;

    @NotNull
    private MissionCurrentStateEnum status;

    public MissionInterestPointStatusReportNtfyBean(long j, int i, int i2, @NotNull MissionInterestPointEnum missionInterestPointEnum, int i3, @NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "missionType");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        this.timestamp = j;
        this.missionId = i;
        this.remainDistance = i2;
        this.missionType = missionInterestPointEnum;
        this.percent = i3;
        this.status = missionCurrentStateEnum;
    }

    public /* synthetic */ MissionInterestPointStatusReportNtfyBean(long j, int i, int i2, MissionInterestPointEnum missionInterestPointEnum, int i3, MissionCurrentStateEnum missionCurrentStateEnum, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? MissionInterestPointEnum.UNKNOWN : missionInterestPointEnum, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? MissionCurrentStateEnum.UNKNOWN : missionCurrentStateEnum);
    }

    public static /* synthetic */ MissionInterestPointStatusReportNtfyBean copy$default(MissionInterestPointStatusReportNtfyBean missionInterestPointStatusReportNtfyBean, long j, int i, int i2, MissionInterestPointEnum missionInterestPointEnum, int i3, MissionCurrentStateEnum missionCurrentStateEnum, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = missionInterestPointStatusReportNtfyBean.timestamp;
        }
        if ((i4 & 2) != 0) {
            i = missionInterestPointStatusReportNtfyBean.missionId;
        }
        if ((i4 & 4) != 0) {
            i2 = missionInterestPointStatusReportNtfyBean.remainDistance;
        }
        if ((i4 & 8) != 0) {
            missionInterestPointEnum = missionInterestPointStatusReportNtfyBean.missionType;
        }
        if ((i4 & 16) != 0) {
            i3 = missionInterestPointStatusReportNtfyBean.percent;
        }
        if ((i4 & 32) != 0) {
            missionCurrentStateEnum = missionInterestPointStatusReportNtfyBean.status;
        }
        return missionInterestPointStatusReportNtfyBean.copy(j, i, i2, missionInterestPointEnum, i3, missionCurrentStateEnum);
    }

    public MissionInterestPointStatusReportNtfyBean() {
        this(0L, 0, 0, null, 0, null, 63, null);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final int getMissionId() {
        return this.missionId;
    }

    public final void setMissionId(int i) {
        this.missionId = i;
    }

    public final int getRemainDistance() {
        return this.remainDistance;
    }

    public final void setRemainDistance(int i) {
        this.remainDistance = i;
    }

    @NotNull
    public final MissionInterestPointEnum getMissionType() {
        return this.missionType;
    }

    public final void setMissionType(@NotNull MissionInterestPointEnum missionInterestPointEnum) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "<set-?>");
        this.missionType = missionInterestPointEnum;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final void setPercent(int i) {
        this.percent = i;
    }

    @NotNull
    public final MissionCurrentStateEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "<set-?>");
        this.status = missionCurrentStateEnum;
    }

    public final long component1() {
        return this.timestamp;
    }

    public final int component2() {
        return this.missionId;
    }

    public final int component3() {
        return this.remainDistance;
    }

    @NotNull
    public final MissionInterestPointEnum component4() {
        return this.missionType;
    }

    public final int component5() {
        return this.percent;
    }

    @NotNull
    public final MissionCurrentStateEnum component6() {
        return this.status;
    }

    @NotNull
    public final MissionInterestPointStatusReportNtfyBean copy(long j, int i, int i2, @NotNull MissionInterestPointEnum missionInterestPointEnum, int i3, @NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionInterestPointEnum, "missionType");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        return new MissionInterestPointStatusReportNtfyBean(j, i, i2, missionInterestPointEnum, i3, missionCurrentStateEnum);
    }

    @NotNull
    public String toString() {
        long j = this.timestamp;
        int i = this.missionId;
        int i2 = this.remainDistance;
        MissionInterestPointEnum missionInterestPointEnum = this.missionType;
        int i3 = this.percent;
        MissionCurrentStateEnum missionCurrentStateEnum = this.status;
        return "MissionInterestPointStatusReportNtfyBean(timestamp=" + j + ", missionId=" + j + ", remainDistance=" + i + ", missionType=" + i2 + ", percent=" + missionInterestPointEnum + ", status=" + i3 + ")";
    }

    public int hashCode() {
        return this.status.hashCode() + r0.a(this.percent, (this.missionType.hashCode() + r0.a(this.remainDistance, r0.a(this.missionId, Long.hashCode(this.timestamp) * 31, 31), 31)) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionInterestPointStatusReportNtfyBean)) {
            return false;
        }
        MissionInterestPointStatusReportNtfyBean missionInterestPointStatusReportNtfyBean = (MissionInterestPointStatusReportNtfyBean) obj;
        return this.timestamp == missionInterestPointStatusReportNtfyBean.timestamp && this.missionId == missionInterestPointStatusReportNtfyBean.missionId && this.remainDistance == missionInterestPointStatusReportNtfyBean.remainDistance && this.missionType == missionInterestPointStatusReportNtfyBean.missionType && this.percent == missionInterestPointStatusReportNtfyBean.percent && this.status == missionInterestPointStatusReportNtfyBean.status;
    }
}
