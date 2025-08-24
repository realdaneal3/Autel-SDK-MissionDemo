package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean;", "", "width", "", "hight", "(II)V", "getHight", "()I", "setHight", "(I)V", "getWidth", "setWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean.class */
public final class PhotoResolutionBean {
    private int width;
    private int hight;

    public PhotoResolutionBean(int i, int i2) {
        this.width = i;
        this.hight = i2;
    }

    public /* synthetic */ PhotoResolutionBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PhotoResolutionBean copy$default(PhotoResolutionBean photoResolutionBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = photoResolutionBean.width;
        }
        if ((i3 & 2) != 0) {
            i2 = photoResolutionBean.hight;
        }
        return photoResolutionBean.copy(i, i2);
    }

    public PhotoResolutionBean() {
        this(0, 0, 3, null);
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final int getHight() {
        return this.hight;
    }

    public final void setHight(int i) {
        this.hight = i;
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.hight;
    }

    @NotNull
    public final PhotoResolutionBean copy(int i, int i2) {
        return new PhotoResolutionBean(i, i2);
    }

    @NotNull
    public String toString() {
        return "PhotoResolutionBean(width=" + this.width + ", hight=" + this.hight + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.hight) + (Integer.hashCode(this.width) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoResolutionBean)) {
            return false;
        }
        PhotoResolutionBean photoResolutionBean = (PhotoResolutionBean) obj;
        return this.width == photoResolutionBean.width && this.hight == photoResolutionBean.hight;
    }
}
