package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CardStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003Jc\u00100\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u00068"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;", "", "storageType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "sDCardStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "totalSpace", "", "freeSpace", "mMCStatus", "mMCTotalSpace", "mMCFreeSpace", "remainRecordTime", "remainCaptureNum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;JJLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;JJJJ)V", "getFreeSpace", "()J", "setFreeSpace", "(J)V", "getMMCFreeSpace", "setMMCFreeSpace", "getMMCStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;", "setMMCStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CardStatusEnum;)V", "getMMCTotalSpace", "setMMCTotalSpace", "getRemainCaptureNum", "setRemainCaptureNum", "getRemainRecordTime", "setRemainRecordTime", "getSDCardStatus", "setSDCardStatus", "getStorageType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;", "setStorageType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/StorageTypeEnum;)V", "getTotalSpace", "setTotalSpace", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean.class */
public final class StorageStatusInfoBean {

    @NotNull
    private StorageTypeEnum storageType;

    @NotNull
    private CardStatusEnum sDCardStatus;
    private long totalSpace;
    private long freeSpace;

    @NotNull
    private CardStatusEnum mMCStatus;
    private long mMCTotalSpace;
    private long mMCFreeSpace;
    private long remainRecordTime;
    private long remainCaptureNum;

    public StorageStatusInfoBean(@NotNull StorageTypeEnum storageTypeEnum, @NotNull CardStatusEnum cardStatusEnum, long j, long j2, @NotNull CardStatusEnum cardStatusEnum2, long j3, long j4, long j5, long j6) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(cardStatusEnum, "sDCardStatus");
        Intrinsics.checkNotNullParameter(cardStatusEnum2, "mMCStatus");
        this.storageType = storageTypeEnum;
        this.sDCardStatus = cardStatusEnum;
        this.totalSpace = j;
        this.freeSpace = j2;
        this.mMCStatus = cardStatusEnum2;
        this.mMCTotalSpace = j3;
        this.mMCFreeSpace = j4;
        this.remainRecordTime = j5;
        this.remainCaptureNum = j6;
    }

    public /* synthetic */ StorageStatusInfoBean(StorageTypeEnum storageTypeEnum, CardStatusEnum cardStatusEnum, long j, long j2, CardStatusEnum cardStatusEnum2, long j3, long j4, long j5, long j6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? StorageTypeEnum.UNKNOWN : storageTypeEnum, (i & 2) != 0 ? CardStatusEnum.UNKNOWN : cardStatusEnum, (i & 4) != 0 ? 3L : j, (i & 8) != 0 ? 4L : j2, (i & 16) != 0 ? CardStatusEnum.UNKNOWN : cardStatusEnum2, (i & 32) != 0 ? 6L : j3, (i & 64) != 0 ? 7L : j4, (i & 128) != 0 ? 8L : j5, (i & 256) != 0 ? 9L : j6);
    }

    public static /* synthetic */ StorageStatusInfoBean copy$default(StorageStatusInfoBean storageStatusInfoBean, StorageTypeEnum storageTypeEnum, CardStatusEnum cardStatusEnum, long j, long j2, CardStatusEnum cardStatusEnum2, long j3, long j4, long j5, long j6, int i, Object obj) {
        if ((i & 1) != 0) {
            storageTypeEnum = storageStatusInfoBean.storageType;
        }
        if ((i & 2) != 0) {
            cardStatusEnum = storageStatusInfoBean.sDCardStatus;
        }
        if ((i & 4) != 0) {
            j = storageStatusInfoBean.totalSpace;
        }
        if ((i & 8) != 0) {
            j2 = storageStatusInfoBean.freeSpace;
        }
        if ((i & 16) != 0) {
            cardStatusEnum2 = storageStatusInfoBean.mMCStatus;
        }
        if ((i & 32) != 0) {
            j3 = storageStatusInfoBean.mMCTotalSpace;
        }
        if ((i & 64) != 0) {
            j4 = storageStatusInfoBean.mMCFreeSpace;
        }
        if ((i & 128) != 0) {
            j5 = storageStatusInfoBean.remainRecordTime;
        }
        if ((i & 256) != 0) {
            j6 = storageStatusInfoBean.remainCaptureNum;
        }
        return storageStatusInfoBean.copy(storageTypeEnum, cardStatusEnum, j, j2, cardStatusEnum2, j3, j4, j5, j6);
    }

    public StorageStatusInfoBean() {
        this(null, null, 0L, 0L, null, 0L, 0L, 0L, 0L, 511, null);
    }

    @NotNull
    public final StorageTypeEnum getStorageType() {
        return this.storageType;
    }

    public final void setStorageType(@NotNull StorageTypeEnum storageTypeEnum) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "<set-?>");
        this.storageType = storageTypeEnum;
    }

    @NotNull
    public final CardStatusEnum getSDCardStatus() {
        return this.sDCardStatus;
    }

    public final void setSDCardStatus(@NotNull CardStatusEnum cardStatusEnum) {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "<set-?>");
        this.sDCardStatus = cardStatusEnum;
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

    @NotNull
    public final CardStatusEnum getMMCStatus() {
        return this.mMCStatus;
    }

    public final void setMMCStatus(@NotNull CardStatusEnum cardStatusEnum) {
        Intrinsics.checkNotNullParameter(cardStatusEnum, "<set-?>");
        this.mMCStatus = cardStatusEnum;
    }

    public final long getMMCTotalSpace() {
        return this.mMCTotalSpace;
    }

    public final void setMMCTotalSpace(long j) {
        this.mMCTotalSpace = j;
    }

    public final long getMMCFreeSpace() {
        return this.mMCFreeSpace;
    }

    public final void setMMCFreeSpace(long j) {
        this.mMCFreeSpace = j;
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

    @NotNull
    public final StorageTypeEnum component1() {
        return this.storageType;
    }

    @NotNull
    public final CardStatusEnum component2() {
        return this.sDCardStatus;
    }

    public final long component3() {
        return this.totalSpace;
    }

    public final long component4() {
        return this.freeSpace;
    }

    @NotNull
    public final CardStatusEnum component5() {
        return this.mMCStatus;
    }

    public final long component6() {
        return this.mMCTotalSpace;
    }

    public final long component7() {
        return this.mMCFreeSpace;
    }

    public final long component8() {
        return this.remainRecordTime;
    }

    public final long component9() {
        return this.remainCaptureNum;
    }

    @NotNull
    public final StorageStatusInfoBean copy(@NotNull StorageTypeEnum storageTypeEnum, @NotNull CardStatusEnum cardStatusEnum, long j, long j2, @NotNull CardStatusEnum cardStatusEnum2, long j3, long j4, long j5, long j6) {
        Intrinsics.checkNotNullParameter(storageTypeEnum, "storageType");
        Intrinsics.checkNotNullParameter(cardStatusEnum, "sDCardStatus");
        Intrinsics.checkNotNullParameter(cardStatusEnum2, "mMCStatus");
        return new StorageStatusInfoBean(storageTypeEnum, cardStatusEnum, j, j2, cardStatusEnum2, j3, j4, j5, j6);
    }

    @NotNull
    public String toString() {
        StorageTypeEnum storageTypeEnum = this.storageType;
        CardStatusEnum cardStatusEnum = this.sDCardStatus;
        long j = this.totalSpace;
        long j2 = this.freeSpace;
        CardStatusEnum cardStatusEnum2 = this.mMCStatus;
        long j3 = this.mMCTotalSpace;
        long j4 = this.mMCFreeSpace;
        long j5 = this.remainRecordTime;
        long j6 = this.remainCaptureNum;
        return "StorageStatusInfoBean(storageType=" + storageTypeEnum + ", sDCardStatus=" + cardStatusEnum + ", totalSpace=" + j + ", freeSpace=" + storageTypeEnum + ", mMCStatus=" + j2 + ", mMCTotalSpace=" + storageTypeEnum + ", mMCFreeSpace=" + cardStatusEnum2 + ", remainRecordTime=" + j3 + ", remainCaptureNum=" + storageTypeEnum + ")";
    }

    public int hashCode() {
        return Long.hashCode(this.remainCaptureNum) + ((Long.hashCode(this.remainRecordTime) + ((Long.hashCode(this.mMCFreeSpace) + ((Long.hashCode(this.mMCTotalSpace) + ((this.mMCStatus.hashCode() + ((Long.hashCode(this.freeSpace) + ((Long.hashCode(this.totalSpace) + ((this.sDCardStatus.hashCode() + (this.storageType.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageStatusInfoBean)) {
            return false;
        }
        StorageStatusInfoBean storageStatusInfoBean = (StorageStatusInfoBean) obj;
        return this.storageType == storageStatusInfoBean.storageType && this.sDCardStatus == storageStatusInfoBean.sDCardStatus && this.totalSpace == storageStatusInfoBean.totalSpace && this.freeSpace == storageStatusInfoBean.freeSpace && this.mMCStatus == storageStatusInfoBean.mMCStatus && this.mMCTotalSpace == storageStatusInfoBean.mMCTotalSpace && this.mMCFreeSpace == storageStatusInfoBean.mMCFreeSpace && this.remainRecordTime == storageStatusInfoBean.remainRecordTime && this.remainCaptureNum == storageStatusInfoBean.remainCaptureNum;
    }
}
