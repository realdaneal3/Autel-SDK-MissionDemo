package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ROIBean;", "", "enable", "", "roiRegionList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RoiRegionBean;", "(ZLjava/util/List;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getRoiRegionList", "()Ljava/util/List;", "setRoiRegionList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ROIBean.class */
public final class ROIBean {
    private boolean enable;

    @Nullable
    private List<RoiRegionBean> roiRegionList;

    public ROIBean(boolean z, @Nullable List<RoiRegionBean> list) {
        this.enable = z;
        this.roiRegionList = list;
    }

    public /* synthetic */ ROIBean(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : list);
    }

    public static /* synthetic */ ROIBean copy$default(ROIBean rOIBean, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rOIBean.enable;
        }
        if ((i & 2) != 0) {
            list = rOIBean.roiRegionList;
        }
        return rOIBean.copy(z, list);
    }

    public ROIBean() {
        this(false, null, 3, null);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    @Nullable
    public final List<RoiRegionBean> getRoiRegionList() {
        return this.roiRegionList;
    }

    public final void setRoiRegionList(@Nullable List<RoiRegionBean> list) {
        this.roiRegionList = list;
    }

    public final boolean component1() {
        return this.enable;
    }

    @Nullable
    public final List<RoiRegionBean> component2() {
        return this.roiRegionList;
    }

    @NotNull
    public final ROIBean copy(boolean z, @Nullable List<RoiRegionBean> list) {
        return new ROIBean(z, list);
    }

    @NotNull
    public String toString() {
        return "ROIBean(enable=" + this.enable + ", roiRegionList=" + this.roiRegionList + ")";
    }

    public int hashCode() {
        boolean z = this.enable;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        int i = (z2 ? 1 : 0) * 31;
        List<RoiRegionBean> list = this.roiRegionList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ROIBean)) {
            return false;
        }
        ROIBean rOIBean = (ROIBean) obj;
        return this.enable == rOIBean.enable && Intrinsics.areEqual(this.roiRegionList, rOIBean.roiRegionList);
    }
}
