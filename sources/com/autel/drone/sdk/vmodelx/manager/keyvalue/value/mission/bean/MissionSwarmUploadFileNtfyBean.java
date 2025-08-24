package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmUploadFileNtfyBean;", "", "missionId", "", "fileTyp", "resultCode", "(III)V", "getFileTyp", "()I", "setFileTyp", "(I)V", "getMissionId", "setMissionId", "getResultCode", "setResultCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionSwarmUploadFileNtfyBean.class */
public final class MissionSwarmUploadFileNtfyBean {
    private int missionId;
    private int fileTyp;
    private int resultCode;

    public MissionSwarmUploadFileNtfyBean(int i, int i2, int i3) {
        this.missionId = i;
        this.fileTyp = i2;
        this.resultCode = i3;
    }

    public /* synthetic */ MissionSwarmUploadFileNtfyBean(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ MissionSwarmUploadFileNtfyBean copy$default(MissionSwarmUploadFileNtfyBean missionSwarmUploadFileNtfyBean, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = missionSwarmUploadFileNtfyBean.missionId;
        }
        if ((i4 & 2) != 0) {
            i2 = missionSwarmUploadFileNtfyBean.fileTyp;
        }
        if ((i4 & 4) != 0) {
            i3 = missionSwarmUploadFileNtfyBean.resultCode;
        }
        return missionSwarmUploadFileNtfyBean.copy(i, i2, i3);
    }

    public MissionSwarmUploadFileNtfyBean() {
        this(0, 0, 0, 7, null);
    }

    public final int getMissionId() {
        return this.missionId;
    }

    public final void setMissionId(int i) {
        this.missionId = i;
    }

    public final int getFileTyp() {
        return this.fileTyp;
    }

    public final void setFileTyp(int i) {
        this.fileTyp = i;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final void setResultCode(int i) {
        this.resultCode = i;
    }

    public final int component1() {
        return this.missionId;
    }

    public final int component2() {
        return this.fileTyp;
    }

    public final int component3() {
        return this.resultCode;
    }

    @NotNull
    public final MissionSwarmUploadFileNtfyBean copy(int i, int i2, int i3) {
        return new MissionSwarmUploadFileNtfyBean(i, i2, i3);
    }

    @NotNull
    public String toString() {
        return "MissionSwarmUploadFileNtfyBean(missionId=" + this.missionId + ", fileTyp=" + this.fileTyp + ", resultCode=" + this.resultCode + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.resultCode) + r0.a(this.fileTyp, Integer.hashCode(this.missionId) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionSwarmUploadFileNtfyBean)) {
            return false;
        }
        MissionSwarmUploadFileNtfyBean missionSwarmUploadFileNtfyBean = (MissionSwarmUploadFileNtfyBean) obj;
        return this.missionId == missionSwarmUploadFileNtfyBean.missionId && this.fileTyp == missionSwarmUploadFileNtfyBean.fileTyp && this.resultCode == missionSwarmUploadFileNtfyBean.resultCode;
    }
}
