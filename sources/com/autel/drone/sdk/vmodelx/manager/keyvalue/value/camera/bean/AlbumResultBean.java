package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumResultBean;", "", "result", "", "totalCnt", "pathlist", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelMediaBean;", "(IILjava/util/List;)V", "getPathlist", "()Ljava/util/List;", "setPathlist", "(Ljava/util/List;)V", "getResult", "()I", "setResult", "(I)V", "getTotalCnt", "setTotalCnt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AlbumResultBean.class */
public final class AlbumResultBean {
    private int result;
    private int totalCnt;

    @NotNull
    private List<AutelMediaBean> pathlist;

    public AlbumResultBean(int i, int i2, @NotNull List<AutelMediaBean> list) {
        Intrinsics.checkNotNullParameter(list, "pathlist");
        this.result = i;
        this.totalCnt = i2;
        this.pathlist = list;
    }

    public /* synthetic */ AlbumResultBean(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 4) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(i, i2, list);
    }

    public static /* synthetic */ AlbumResultBean copy$default(AlbumResultBean albumResultBean, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = albumResultBean.result;
        }
        if ((i3 & 2) != 0) {
            i2 = albumResultBean.totalCnt;
        }
        if ((i3 & 4) != 0) {
            list = albumResultBean.pathlist;
        }
        return albumResultBean.copy(i, i2, list);
    }

    public final int getResult() {
        return this.result;
    }

    public final void setResult(int i) {
        this.result = i;
    }

    public final int getTotalCnt() {
        return this.totalCnt;
    }

    public final void setTotalCnt(int i) {
        this.totalCnt = i;
    }

    @NotNull
    public final List<AutelMediaBean> getPathlist() {
        return this.pathlist;
    }

    public final void setPathlist(@NotNull List<AutelMediaBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pathlist = list;
    }

    public final int component1() {
        return this.result;
    }

    public final int component2() {
        return this.totalCnt;
    }

    @NotNull
    public final List<AutelMediaBean> component3() {
        return this.pathlist;
    }

    @NotNull
    public final AlbumResultBean copy(int i, int i2, @NotNull List<AutelMediaBean> list) {
        Intrinsics.checkNotNullParameter(list, "pathlist");
        return new AlbumResultBean(i, i2, list);
    }

    @NotNull
    public String toString() {
        return "AlbumResultBean(result=" + this.result + ", totalCnt=" + this.totalCnt + ", pathlist=" + this.pathlist + ")";
    }

    public int hashCode() {
        return this.pathlist.hashCode() + r0.a(this.totalCnt, Integer.hashCode(this.result) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumResultBean)) {
            return false;
        }
        AlbumResultBean albumResultBean = (AlbumResultBean) obj;
        return this.result == albumResultBean.result && this.totalCnt == albumResultBean.totalCnt && Intrinsics.areEqual(this.pathlist, albumResultBean.pathlist);
    }
}
