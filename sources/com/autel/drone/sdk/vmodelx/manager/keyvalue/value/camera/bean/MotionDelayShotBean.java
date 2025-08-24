package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.MotionDelayShootEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J;\u0010\u001d\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MotionDelayShotBean;", "", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MotionDelayShootEnum;", "photoTime", "", "totalPhotoTime", "photoNum", "totalPhotoNum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MotionDelayShootEnum;IIII)V", "getPhotoNum", "()I", "setPhotoNum", "(I)V", "getPhotoTime", "setPhotoTime", "getStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MotionDelayShootEnum;", "setStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/MotionDelayShootEnum;)V", "getTotalPhotoNum", "setTotalPhotoNum", "getTotalPhotoTime", "setTotalPhotoTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MotionDelayShotBean.class */
public final class MotionDelayShotBean {

    @NotNull
    private MotionDelayShootEnum status;
    private int photoTime;
    private int totalPhotoTime;
    private int photoNum;
    private int totalPhotoNum;

    public MotionDelayShotBean(@NotNull MotionDelayShootEnum motionDelayShootEnum, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(motionDelayShootEnum, "status");
        this.status = motionDelayShootEnum;
        this.photoTime = i;
        this.totalPhotoTime = i2;
        this.photoNum = i3;
        this.totalPhotoNum = i4;
    }

    public /* synthetic */ MotionDelayShotBean(MotionDelayShootEnum motionDelayShootEnum, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? MotionDelayShootEnum.UNKNOWN : motionDelayShootEnum, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }

    public static /* synthetic */ MotionDelayShotBean copy$default(MotionDelayShotBean motionDelayShotBean, MotionDelayShootEnum motionDelayShootEnum, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            motionDelayShootEnum = motionDelayShotBean.status;
        }
        if ((i5 & 2) != 0) {
            i = motionDelayShotBean.photoTime;
        }
        if ((i5 & 4) != 0) {
            i2 = motionDelayShotBean.totalPhotoTime;
        }
        if ((i5 & 8) != 0) {
            i3 = motionDelayShotBean.photoNum;
        }
        if ((i5 & 16) != 0) {
            i4 = motionDelayShotBean.totalPhotoNum;
        }
        return motionDelayShotBean.copy(motionDelayShootEnum, i, i2, i3, i4);
    }

    public MotionDelayShotBean() {
        this(null, 0, 0, 0, 0, 31, null);
    }

    @NotNull
    public final MotionDelayShootEnum getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull MotionDelayShootEnum motionDelayShootEnum) {
        Intrinsics.checkNotNullParameter(motionDelayShootEnum, "<set-?>");
        this.status = motionDelayShootEnum;
    }

    public final int getPhotoTime() {
        return this.photoTime;
    }

    public final void setPhotoTime(int i) {
        this.photoTime = i;
    }

    public final int getTotalPhotoTime() {
        return this.totalPhotoTime;
    }

    public final void setTotalPhotoTime(int i) {
        this.totalPhotoTime = i;
    }

    public final int getPhotoNum() {
        return this.photoNum;
    }

    public final void setPhotoNum(int i) {
        this.photoNum = i;
    }

    public final int getTotalPhotoNum() {
        return this.totalPhotoNum;
    }

    public final void setTotalPhotoNum(int i) {
        this.totalPhotoNum = i;
    }

    @NotNull
    public final MotionDelayShootEnum component1() {
        return this.status;
    }

    public final int component2() {
        return this.photoTime;
    }

    public final int component3() {
        return this.totalPhotoTime;
    }

    public final int component4() {
        return this.photoNum;
    }

    public final int component5() {
        return this.totalPhotoNum;
    }

    @NotNull
    public final MotionDelayShotBean copy(@NotNull MotionDelayShootEnum motionDelayShootEnum, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(motionDelayShootEnum, "status");
        return new MotionDelayShotBean(motionDelayShootEnum, i, i2, i3, i4);
    }

    @NotNull
    public String toString() {
        return "MotionDelayShotBean(status=" + this.status + ", photoTime=" + this.photoTime + ", totalPhotoTime=" + this.totalPhotoTime + ", photoNum=" + this.photoNum + ", totalPhotoNum=" + this.totalPhotoNum + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.totalPhotoNum) + r0.a(this.photoNum, r0.a(this.totalPhotoTime, r0.a(this.photoTime, this.status.hashCode() * 31, 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionDelayShotBean)) {
            return false;
        }
        MotionDelayShotBean motionDelayShotBean = (MotionDelayShotBean) obj;
        return this.status == motionDelayShotBean.status && this.photoTime == motionDelayShotBean.photoTime && this.totalPhotoTime == motionDelayShotBean.totalPhotoTime && this.photoNum == motionDelayShotBean.photoNum && this.totalPhotoNum == motionDelayShotBean.totalPhotoNum;
    }
}
