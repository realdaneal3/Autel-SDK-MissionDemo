package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageListBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "ids", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageInfoBean;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;Ljava/util/List;)V", "getIds", "()Ljava/util/List;", "setIds", "(Ljava/util/List;)V", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "setMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraVideoPhotoStorageListBean.class */
public final class CameraVideoPhotoStorageListBean {

    @NotNull
    private CameraWorkModeEnum mode;

    @NotNull
    private List<CameraVideoPhotoStorageInfoBean> ids;

    public CameraVideoPhotoStorageListBean(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull List<CameraVideoPhotoStorageInfoBean> list) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "mode");
        Intrinsics.checkNotNullParameter(list, "ids");
        this.mode = cameraWorkModeEnum;
        this.ids = list;
    }

    public /* synthetic */ CameraVideoPhotoStorageListBean(CameraWorkModeEnum cameraWorkModeEnum, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        cameraWorkModeEnum = (i & 1) != 0 ? CameraWorkModeEnum.UNKNOWN : cameraWorkModeEnum;
        if ((i & 2) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(cameraWorkModeEnum, list);
    }

    public static /* synthetic */ CameraVideoPhotoStorageListBean copy$default(CameraVideoPhotoStorageListBean cameraVideoPhotoStorageListBean, CameraWorkModeEnum cameraWorkModeEnum, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            cameraWorkModeEnum = cameraVideoPhotoStorageListBean.mode;
        }
        if ((i & 2) != 0) {
            list = cameraVideoPhotoStorageListBean.ids;
        }
        return cameraVideoPhotoStorageListBean.copy(cameraWorkModeEnum, list);
    }

    public CameraVideoPhotoStorageListBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final CameraWorkModeEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull CameraWorkModeEnum cameraWorkModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "<set-?>");
        this.mode = cameraWorkModeEnum;
    }

    @NotNull
    public final List<CameraVideoPhotoStorageInfoBean> getIds() {
        return this.ids;
    }

    public final void setIds(@NotNull List<CameraVideoPhotoStorageInfoBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.ids = list;
    }

    @NotNull
    public final CameraWorkModeEnum component1() {
        return this.mode;
    }

    @NotNull
    public final List<CameraVideoPhotoStorageInfoBean> component2() {
        return this.ids;
    }

    @NotNull
    public final CameraVideoPhotoStorageListBean copy(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @NotNull List<CameraVideoPhotoStorageInfoBean> list) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "mode");
        Intrinsics.checkNotNullParameter(list, "ids");
        return new CameraVideoPhotoStorageListBean(cameraWorkModeEnum, list);
    }

    @NotNull
    public String toString() {
        return "CameraVideoPhotoStorageListBean(mode=" + this.mode + ", ids=" + this.ids + ")";
    }

    public int hashCode() {
        return this.ids.hashCode() + (this.mode.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraVideoPhotoStorageListBean)) {
            return false;
        }
        CameraVideoPhotoStorageListBean cameraVideoPhotoStorageListBean = (CameraVideoPhotoStorageListBean) obj;
        return this.mode == cameraVideoPhotoStorageListBean.mode && Intrinsics.areEqual(this.ids, cameraVideoPhotoStorageListBean.ids);
    }
}
