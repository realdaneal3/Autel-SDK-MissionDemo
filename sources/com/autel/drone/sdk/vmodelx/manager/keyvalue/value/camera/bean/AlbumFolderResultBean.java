package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumFolderResultBean;", "", "result", "", "folderList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelAlbumBean;", "(ILjava/util/List;)V", "getFolderList", "()Ljava/util/List;", "setFolderList", "(Ljava/util/List;)V", "getResult", "()I", "setResult", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumFolderResultBean.class */
public final class AlbumFolderResultBean {
    private int result;

    @NotNull
    private List<AutelAlbumBean> folderList;

    public AlbumFolderResultBean(int i, @NotNull List<AutelAlbumBean> list) {
        Intrinsics.checkNotNullParameter(list, "folderList");
        this.result = i;
        this.folderList = list;
    }

    public /* synthetic */ AlbumFolderResultBean(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(i, list);
    }

    public static /* synthetic */ AlbumFolderResultBean copy$default(AlbumFolderResultBean albumFolderResultBean, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = albumFolderResultBean.result;
        }
        if ((i2 & 2) != 0) {
            list = albumFolderResultBean.folderList;
        }
        return albumFolderResultBean.copy(i, list);
    }

    public final int getResult() {
        return this.result;
    }

    public final void setResult(int i) {
        this.result = i;
    }

    @NotNull
    public final List<AutelAlbumBean> getFolderList() {
        return this.folderList;
    }

    public final void setFolderList(@NotNull List<AutelAlbumBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.folderList = list;
    }

    public final int component1() {
        return this.result;
    }

    @NotNull
    public final List<AutelAlbumBean> component2() {
        return this.folderList;
    }

    @NotNull
    public final AlbumFolderResultBean copy(int i, @NotNull List<AutelAlbumBean> list) {
        Intrinsics.checkNotNullParameter(list, "folderList");
        return new AlbumFolderResultBean(i, list);
    }

    @NotNull
    public String toString() {
        return "AlbumFolderResultBean(result=" + this.result + ", folderList=" + this.folderList + ")";
    }

    public int hashCode() {
        return this.folderList.hashCode() + (Integer.hashCode(this.result) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumFolderResultBean)) {
            return false;
        }
        AlbumFolderResultBean albumFolderResultBean = (AlbumFolderResultBean) obj;
        return this.result == albumFolderResultBean.result && Intrinsics.areEqual(this.folderList, albumFolderResultBean.folderList);
    }
}
