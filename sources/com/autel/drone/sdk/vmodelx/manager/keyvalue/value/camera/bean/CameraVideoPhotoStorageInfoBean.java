package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageInfoBean;", "", "id", "", "enable", "", "(IZ)V", "getEnable", "()Z", "setEnable", "(Z)V", "getId", "()I", "setId", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageInfoBean.class */
public final class CameraVideoPhotoStorageInfoBean {
    private int id;
    private boolean enable;

    public CameraVideoPhotoStorageInfoBean(int i, boolean z) {
        this.id = i;
        this.enable = z;
    }

    public /* synthetic */ CameraVideoPhotoStorageInfoBean(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z);
    }

    public static /* synthetic */ CameraVideoPhotoStorageInfoBean copy$default(CameraVideoPhotoStorageInfoBean cameraVideoPhotoStorageInfoBean, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cameraVideoPhotoStorageInfoBean.id;
        }
        if ((i2 & 2) != 0) {
            z = cameraVideoPhotoStorageInfoBean.enable;
        }
        return cameraVideoPhotoStorageInfoBean.copy(i, z);
    }

    public CameraVideoPhotoStorageInfoBean() {
        this(0, false, 3, null);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final int component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.enable;
    }

    @NotNull
    public final CameraVideoPhotoStorageInfoBean copy(int i, boolean z) {
        return new CameraVideoPhotoStorageInfoBean(i, z);
    }

    @NotNull
    public String toString() {
        return "CameraVideoPhotoStorageInfoBean(id=" + this.id + ", enable=" + this.enable + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        boolean z = this.enable;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        return iHashCode + i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraVideoPhotoStorageInfoBean)) {
            return false;
        }
        CameraVideoPhotoStorageInfoBean cameraVideoPhotoStorageInfoBean = (CameraVideoPhotoStorageInfoBean) obj;
        return this.id == cameraVideoPhotoStorageInfoBean.id && this.enable == cameraVideoPhotoStorageInfoBean.enable;
    }
}
