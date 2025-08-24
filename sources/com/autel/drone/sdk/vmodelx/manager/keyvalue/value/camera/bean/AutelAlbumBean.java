package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import android.text.TextUtils;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018��2\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u001d\u001a\u00020\u0005J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelAlbumBean;", "", "index", "", "name", "", "thumbnail", "count", "(ILjava/lang/String;Ljava/lang/String;I)V", "getCount", "()I", "setCount", "(I)V", "getIndex", "setIndex", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getThumbnail", "setThumbnail", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getThumbnailPath", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelAlbumBean.class */
public final class AutelAlbumBean {
    private int index;

    @NotNull
    private String name;

    @NotNull
    private String thumbnail;
    private int count;

    public AutelAlbumBean(int i, @NotNull String str, @NotNull String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "thumbnail");
        this.index = i;
        this.name = str;
        this.thumbnail = str2;
        this.count = i2;
    }

    public static /* synthetic */ AutelAlbumBean copy$default(AutelAlbumBean autelAlbumBean, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = autelAlbumBean.index;
        }
        if ((i3 & 2) != 0) {
            str = autelAlbumBean.name;
        }
        if ((i3 & 4) != 0) {
            str2 = autelAlbumBean.thumbnail;
        }
        if ((i3 & 8) != 0) {
            i2 = autelAlbumBean.count;
        }
        return autelAlbumBean.copy(i, str, str2, i2);
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final void setThumbnail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbnail = str;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    @NotNull
    public final String getThumbnailPath() {
        return !TextUtils.isEmpty(this.thumbnail) ? FileConstants.ALBUM_BASE_IP + this.thumbnail : this.thumbnail;
    }

    public final int component1() {
        return this.index;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.thumbnail;
    }

    public final int component4() {
        return this.count;
    }

    @NotNull
    public final AutelAlbumBean copy(int i, @NotNull String str, @NotNull String str2, int i2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "thumbnail");
        return new AutelAlbumBean(i, str, str2, i2);
    }

    @NotNull
    public String toString() {
        return "AutelAlbumBean(index=" + this.index + ", name=" + this.name + ", thumbnail=" + this.thumbnail + ", count=" + this.count + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.count) + ((this.thumbnail.hashCode() + ((this.name.hashCode() + (Integer.hashCode(this.index) * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutelAlbumBean)) {
            return false;
        }
        AutelAlbumBean autelAlbumBean = (AutelAlbumBean) obj;
        return this.index == autelAlbumBean.index && Intrinsics.areEqual(this.name, autelAlbumBean.name) && Intrinsics.areEqual(this.thumbnail, autelAlbumBean.thumbnail) && this.count == autelAlbumBean.count;
    }
}
