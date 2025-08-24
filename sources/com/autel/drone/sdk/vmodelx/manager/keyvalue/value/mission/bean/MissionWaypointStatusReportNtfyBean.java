package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionCurrentStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums.MissionTypeEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\u008b\u0001\u0010C\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0005HÖ\u0001J\b\u0010H\u001a\u00020IH\u0016R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017¨\u0006J"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean;", "", "timestamp", "", "missionId", "", "wpSeq", "remainDistance", "missionType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;", "photoNum", "remainTime", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "guid", "actionSeq", "arrived", "speedSet", "percent", "(JIIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;IIIII)V", "getActionSeq", "()I", "setActionSeq", "(I)V", "getArrived", "setArrived", "getGuid", "setGuid", "getMissionId", "setMissionId", "getMissionType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;", "setMissionType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;)V", "getPercent", "setPercent", "getPhotoNum", "setPhotoNum", "getRemainDistance", "setRemainDistance", "getRemainTime", "setRemainTime", "getSpeedSet", "setSpeedSet", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionCurrentStateEnum;)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "getWpSeq", "setWpSeq", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionWaypointStatusReportNtfyBean.class */
public final class MissionWaypointStatusReportNtfyBean {
    private long timestamp;
    private int missionId;
    private int wpSeq;
    private int remainDistance;

    @NotNull
    private MissionTypeEnum missionType;
    private int photoNum;
    private int remainTime;

    @NotNull
    private MissionCurrentStateEnum status;
    private int guid;
    private int actionSeq;
    private int arrived;
    private int speedSet;
    private int percent;

    public MissionWaypointStatusReportNtfyBean(long j, int i, int i2, int i3, @NotNull MissionTypeEnum missionTypeEnum, int i4, int i5, @NotNull MissionCurrentStateEnum missionCurrentStateEnum, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.checkNotNullParameter(missionTypeEnum, "missionType");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        this.timestamp = j;
        this.missionId = i;
        this.wpSeq = i2;
        this.remainDistance = i3;
        this.missionType = missionTypeEnum;
        this.photoNum = i4;
        this.remainTime = i5;
        this.status = missionCurrentStateEnum;
        this.guid = i6;
        this.actionSeq = i7;
        this.arrived = i8;
        this.speedSet = i9;
        this.percent = i10;
    }

    public /* synthetic */ MissionWaypointStatusReportNtfyBean(long j, int i, int i2, int i3, MissionTypeEnum missionTypeEnum, int i4, int i5, MissionCurrentStateEnum missionCurrentStateEnum, int i6, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j, (i11 & 2) != 0 ? 0 : i, (i11 & 4) != 0 ? 0 : i2, (i11 & 8) != 0 ? 0 : i3, (i11 & 16) != 0 ? MissionTypeEnum.UNKNOWN : missionTypeEnum, (i11 & 32) != 0 ? 0 : i4, (i11 & 64) != 0 ? 0 : i5, (i11 & 128) != 0 ? MissionCurrentStateEnum.UNKNOWN : missionCurrentStateEnum, (i11 & 256) != 0 ? 0 : i6, (i11 & 512) != 0 ? 0 : i7, (i11 & 1024) != 0 ? 0 : i8, (i11 & 2048) != 0 ? 0 : i9, (i11 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i10);
    }

    public static /* synthetic */ MissionWaypointStatusReportNtfyBean copy$default(MissionWaypointStatusReportNtfyBean missionWaypointStatusReportNtfyBean, long j, int i, int i2, int i3, MissionTypeEnum missionTypeEnum, int i4, int i5, MissionCurrentStateEnum missionCurrentStateEnum, int i6, int i7, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j = missionWaypointStatusReportNtfyBean.timestamp;
        }
        if ((i11 & 2) != 0) {
            i = missionWaypointStatusReportNtfyBean.missionId;
        }
        if ((i11 & 4) != 0) {
            i2 = missionWaypointStatusReportNtfyBean.wpSeq;
        }
        if ((i11 & 8) != 0) {
            i3 = missionWaypointStatusReportNtfyBean.remainDistance;
        }
        if ((i11 & 16) != 0) {
            missionTypeEnum = missionWaypointStatusReportNtfyBean.missionType;
        }
        if ((i11 & 32) != 0) {
            i4 = missionWaypointStatusReportNtfyBean.photoNum;
        }
        if ((i11 & 64) != 0) {
            i5 = missionWaypointStatusReportNtfyBean.remainTime;
        }
        if ((i11 & 128) != 0) {
            missionCurrentStateEnum = missionWaypointStatusReportNtfyBean.status;
        }
        if ((i11 & 256) != 0) {
            i6 = missionWaypointStatusReportNtfyBean.guid;
        }
        if ((i11 & 512) != 0) {
            i7 = missionWaypointStatusReportNtfyBean.actionSeq;
        }
        if ((i11 & 1024) != 0) {
            i8 = missionWaypointStatusReportNtfyBean.arrived;
        }
        if ((i11 & 2048) != 0) {
            i9 = missionWaypointStatusReportNtfyBean.speedSet;
        }
        if ((i11 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i10 = missionWaypointStatusReportNtfyBean.percent;
        }
        return missionWaypointStatusReportNtfyBean.copy(j, i, i2, i3, missionTypeEnum, i4, i5, missionCurrentStateEnum, i6, i7, i8, i9, i10);
    }

    public MissionWaypointStatusReportNtfyBean() {
        this(0L, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 8191, null);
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

    public final int getWpSeq() {
        return this.wpSeq;
    }

    public final void setWpSeq(int i) {
        this.wpSeq = i;
    }

    public final int getRemainDistance() {
        return this.remainDistance;
    }

    public final void setRemainDistance(int i) {
        this.remainDistance = i;
    }

    @NotNull
    public final MissionTypeEnum getMissionType() {
        return this.missionType;
    }

    public final void setMissionType(@NotNull MissionTypeEnum missionTypeEnum) {
        Intrinsics.checkNotNullParameter(missionTypeEnum, "<set-?>");
        this.missionType = missionTypeEnum;
    }

    public final int getPhotoNum() {
        return this.photoNum;
    }

    public final void setPhotoNum(int i) {
        this.photoNum = i;
    }

    public final int getRemainTime() {
        return this.remainTime;
    }

    public final void setRemainTime(int i) {
        this.remainTime = i;
    }

    @NotNull
    public final MissionCurrentStateEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MissionCurrentStateEnum missionCurrentStateEnum) {
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "<set-?>");
        this.status = missionCurrentStateEnum;
    }

    public final int getGuid() {
        return this.guid;
    }

    public final void setGuid(int i) {
        this.guid = i;
    }

    public final int getActionSeq() {
        return this.actionSeq;
    }

    public final void setActionSeq(int i) {
        this.actionSeq = i;
    }

    public final int getArrived() {
        return this.arrived;
    }

    public final void setArrived(int i) {
        this.arrived = i;
    }

    public final int getSpeedSet() {
        return this.speedSet;
    }

    public final void setSpeedSet(int i) {
        this.speedSet = i;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final void setPercent(int i) {
        this.percent = i;
    }

    @NotNull
    public String toString() {
        long j = this.timestamp;
        int i = this.missionId;
        int i2 = this.wpSeq;
        int i3 = this.remainDistance;
        MissionTypeEnum missionTypeEnum = this.missionType;
        int i4 = this.photoNum;
        int i5 = this.remainTime;
        MissionCurrentStateEnum missionCurrentStateEnum = this.status;
        int i6 = this.guid;
        int i7 = this.percent;
        return "MissionWaypointStatusReportNtfyBean(timestamp=" + j + ", missionId=" + j + ", wpSeq=" + i + ", remainDistance=" + i2 + ", missionType=" + i3 + ", photoNum=" + missionTypeEnum + ", remainTime=" + i4 + ", status=" + i5 + ", guid=" + missionCurrentStateEnum + ", percent=" + i6 + ")";
    }

    public final long component1() {
        return this.timestamp;
    }

    public final int component2() {
        return this.missionId;
    }

    public final int component3() {
        return this.wpSeq;
    }

    public final int component4() {
        return this.remainDistance;
    }

    @NotNull
    public final MissionTypeEnum component5() {
        return this.missionType;
    }

    public final int component6() {
        return this.photoNum;
    }

    public final int component7() {
        return this.remainTime;
    }

    @NotNull
    public final MissionCurrentStateEnum component8() {
        return this.status;
    }

    public final int component9() {
        return this.guid;
    }

    public final int component10() {
        return this.actionSeq;
    }

    public final int component11() {
        return this.arrived;
    }

    public final int component12() {
        return this.speedSet;
    }

    public final int component13() {
        return this.percent;
    }

    @NotNull
    public final MissionWaypointStatusReportNtfyBean copy(long j, int i, int i2, int i3, @NotNull MissionTypeEnum missionTypeEnum, int i4, int i5, @NotNull MissionCurrentStateEnum missionCurrentStateEnum, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.checkNotNullParameter(missionTypeEnum, "missionType");
        Intrinsics.checkNotNullParameter(missionCurrentStateEnum, "status");
        return new MissionWaypointStatusReportNtfyBean(j, i, i2, i3, missionTypeEnum, i4, i5, missionCurrentStateEnum, i6, i7, i8, i9, i10);
    }

    public int hashCode() {
        return Integer.hashCode(this.percent) + r0.a(this.speedSet, r0.a(this.arrived, r0.a(this.actionSeq, r0.a(this.guid, (this.status.hashCode() + r0.a(this.remainTime, r0.a(this.photoNum, (this.missionType.hashCode() + r0.a(this.remainDistance, r0.a(this.wpSeq, r0.a(this.missionId, Long.hashCode(this.timestamp) * 31, 31), 31), 31)) * 31, 31), 31)) * 31, 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionWaypointStatusReportNtfyBean)) {
            return false;
        }
        MissionWaypointStatusReportNtfyBean missionWaypointStatusReportNtfyBean = (MissionWaypointStatusReportNtfyBean) obj;
        return this.timestamp == missionWaypointStatusReportNtfyBean.timestamp && this.missionId == missionWaypointStatusReportNtfyBean.missionId && this.wpSeq == missionWaypointStatusReportNtfyBean.wpSeq && this.remainDistance == missionWaypointStatusReportNtfyBean.remainDistance && this.missionType == missionWaypointStatusReportNtfyBean.missionType && this.photoNum == missionWaypointStatusReportNtfyBean.photoNum && this.remainTime == missionWaypointStatusReportNtfyBean.remainTime && this.status == missionWaypointStatusReportNtfyBean.status && this.guid == missionWaypointStatusReportNtfyBean.guid && this.actionSeq == missionWaypointStatusReportNtfyBean.actionSeq && this.arrived == missionWaypointStatusReportNtfyBean.arrived && this.speedSet == missionWaypointStatusReportNtfyBean.speedSet && this.percent == missionWaypointStatusReportNtfyBean.percent;
    }
}
