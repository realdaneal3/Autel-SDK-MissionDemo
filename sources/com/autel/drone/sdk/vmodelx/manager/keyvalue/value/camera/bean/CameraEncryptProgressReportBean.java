package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptProgressReportBean;", "", "totalCount", "", "completeCount", "(II)V", "getCompleteCount", "()I", "setCompleteCount", "(I)V", "getTotalCount", "setTotalCount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraEncryptProgressReportBean.class */
public final class CameraEncryptProgressReportBean {
    private int totalCount;
    private int completeCount;

    public CameraEncryptProgressReportBean(int i, int i2) {
        this.totalCount = i;
        this.completeCount = i2;
    }

    public /* synthetic */ CameraEncryptProgressReportBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ CameraEncryptProgressReportBean copy$default(CameraEncryptProgressReportBean cameraEncryptProgressReportBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = cameraEncryptProgressReportBean.totalCount;
        }
        if ((i3 & 2) != 0) {
            i2 = cameraEncryptProgressReportBean.completeCount;
        }
        return cameraEncryptProgressReportBean.copy(i, i2);
    }

    public CameraEncryptProgressReportBean() {
        this(0, 0, 3, null);
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final void setTotalCount(int i) {
        this.totalCount = i;
    }

    public final int getCompleteCount() {
        return this.completeCount;
    }

    public final void setCompleteCount(int i) {
        this.completeCount = i;
    }

    public final int component1() {
        return this.totalCount;
    }

    public final int component2() {
        return this.completeCount;
    }

    @NotNull
    public final CameraEncryptProgressReportBean copy(int i, int i2) {
        return new CameraEncryptProgressReportBean(i, i2);
    }

    @NotNull
    public String toString() {
        return "CameraEncryptProgressReportBean(totalCount=" + this.totalCount + ", completeCount=" + this.completeCount + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.completeCount) + (Integer.hashCode(this.totalCount) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraEncryptProgressReportBean)) {
            return false;
        }
        CameraEncryptProgressReportBean cameraEncryptProgressReportBean = (CameraEncryptProgressReportBean) obj;
        return this.totalCount == cameraEncryptProgressReportBean.totalCount && this.completeCount == cameraEncryptProgressReportBean.completeCount;
    }
}
