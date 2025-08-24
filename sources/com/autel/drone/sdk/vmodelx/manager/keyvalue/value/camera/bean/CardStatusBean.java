package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CardStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J;\u0010\u001d\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020��J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006'"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean;", "", "storageStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "totalSpace", "", "freeSpace", "remainRecordTime", "remainCaptureNum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;JJJJ)V", "getFreeSpace", "()J", "setFreeSpace", "(J)V", "getRemainCaptureNum", "setRemainCaptureNum", "getRemainRecordTime", "setRemainRecordTime", "getStorageStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "setStorageStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;)V", "getTotalSpace", "setTotalSpace", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "isSameValue", "status", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CardStatusBean.class */
public final class CardStatusBean {

    @NotNull
    private CardStatusEnum storageStatus;
    private long totalSpace;
    private long freeSpace;
    private long remainRecordTime;
    private long remainCaptureNum;

    public CardStatusBean(@NotNull CardStatusEnum cardStatusEnum, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "storageStatus");
        this.storageStatus = cardStatusEnum;
        this.totalSpace = j;
        this.freeSpace = j2;
        this.remainRecordTime = j3;
        this.remainCaptureNum = j4;
    }

    public /* synthetic */ CardStatusBean(CardStatusEnum cardStatusEnum, long j, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CardStatusEnum.UNKNOWN : cardStatusEnum, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 0L : j3, (i & 16) != 0 ? 0L : j4);
    }

    public static /* synthetic */ CardStatusBean copy$default(CardStatusBean cardStatusBean, CardStatusEnum cardStatusEnum, long j, long j2, long j3, long j4, int i, Object obj) {
        if ((i & 1) != 0) {
            cardStatusEnum = cardStatusBean.storageStatus;
        }
        if ((i & 2) != 0) {
            j = cardStatusBean.totalSpace;
        }
        if ((i & 4) != 0) {
            j2 = cardStatusBean.freeSpace;
        }
        if ((i & 8) != 0) {
            j3 = cardStatusBean.remainRecordTime;
        }
        if ((i & 16) != 0) {
            j4 = cardStatusBean.remainCaptureNum;
        }
        return cardStatusBean.copy(cardStatusEnum, j, j2, j3, j4);
    }

    public CardStatusBean() {
        this(null, 0L, 0L, 0L, 0L, 31, null);
    }

    @NotNull
    public final CardStatusEnum getStorageStatus() {
        return this.storageStatus;
    }

    public final void setStorageStatus(@NotNull CardStatusEnum cardStatusEnum) {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "<set-?>");
        this.storageStatus = cardStatusEnum;
    }

    public final long getTotalSpace() {
        return this.totalSpace;
    }

    public final void setTotalSpace(long j) {
        this.totalSpace = j;
    }

    public final long getFreeSpace() {
        return this.freeSpace;
    }

    public final void setFreeSpace(long j) {
        this.freeSpace = j;
    }

    public final long getRemainRecordTime() {
        return this.remainRecordTime;
    }

    public final void setRemainRecordTime(long j) {
        this.remainRecordTime = j;
    }

    public final long getRemainCaptureNum() {
        return this.remainCaptureNum;
    }

    public final void setRemainCaptureNum(long j) {
        this.remainCaptureNum = j;
    }

    public final boolean isSameValue(@NotNull CardStatusBean cardStatusBean) {
        Intrinsics.checkNotNullParameter(cardStatusBean, "status");
        return this.storageStatus == cardStatusBean.storageStatus && this.totalSpace == cardStatusBean.totalSpace && this.freeSpace == cardStatusBean.freeSpace && this.remainRecordTime == cardStatusBean.remainRecordTime && this.remainCaptureNum == cardStatusBean.remainCaptureNum;
    }

    @NotNull
    public final CardStatusEnum component1() {
        return this.storageStatus;
    }

    public final long component2() {
        return this.totalSpace;
    }

    public final long component3() {
        return this.freeSpace;
    }

    public final long component4() {
        return this.remainRecordTime;
    }

    public final long component5() {
        return this.remainCaptureNum;
    }

    @NotNull
    public final CardStatusBean copy(@NotNull CardStatusEnum cardStatusEnum, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "storageStatus");
        return new CardStatusBean(cardStatusEnum, j, j2, j3, j4);
    }

    @NotNull
    public String toString() {
        CardStatusEnum cardStatusEnum = this.storageStatus;
        long j = this.totalSpace;
        long j2 = this.freeSpace;
        long j3 = this.remainRecordTime;
        long j4 = this.remainCaptureNum;
        return "CardStatusBean(storageStatus=" + cardStatusEnum + ", totalSpace=" + j + ", freeSpace=" + cardStatusEnum + ", remainRecordTime=" + j2 + ", remainCaptureNum=" + cardStatusEnum + ")";
    }

    public int hashCode() {
        return Long.hashCode(this.remainCaptureNum) + ((Long.hashCode(this.remainRecordTime) + ((Long.hashCode(this.freeSpace) + ((Long.hashCode(this.totalSpace) + (this.storageStatus.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardStatusBean)) {
            return false;
        }
        CardStatusBean cardStatusBean = (CardStatusBean) obj;
        return this.storageStatus == cardStatusBean.storageStatus && this.totalSpace == cardStatusBean.totalSpace && this.freeSpace == cardStatusBean.freeSpace && this.remainRecordTime == cardStatusBean.remainRecordTime && this.remainCaptureNum == cardStatusBean.remainCaptureNum;
    }
}
