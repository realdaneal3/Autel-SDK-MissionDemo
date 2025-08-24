package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeCheckBean;", "", "MD5", "", "filename", "(Ljava/lang/String;Ljava/lang/String;)V", "getMD5", "()Ljava/lang/String;", "setMD5", "(Ljava/lang/String;)V", "getFilename", "setFilename", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeCheckBean.class */
public final class UpgradeCheckBean {

    @NotNull
    private String MD5;

    @NotNull
    private String filename;

    public UpgradeCheckBean(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "MD5");
        Intrinsics.checkNotNullParameter(str2, "filename");
        this.MD5 = str;
        this.filename = str2;
    }

    public /* synthetic */ UpgradeCheckBean(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ UpgradeCheckBean copy$default(UpgradeCheckBean upgradeCheckBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upgradeCheckBean.MD5;
        }
        if ((i & 2) != 0) {
            str2 = upgradeCheckBean.filename;
        }
        return upgradeCheckBean.copy(str, str2);
    }

    public UpgradeCheckBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final String getMD5() {
        return this.MD5;
    }

    public final void setMD5(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.MD5 = str;
    }

    @NotNull
    public final String getFilename() {
        return this.filename;
    }

    public final void setFilename(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filename = str;
    }

    @NotNull
    public final String component1() {
        return this.MD5;
    }

    @NotNull
    public final String component2() {
        return this.filename;
    }

    @NotNull
    public final UpgradeCheckBean copy(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "MD5");
        Intrinsics.checkNotNullParameter(str2, "filename");
        return new UpgradeCheckBean(str, str2);
    }

    @NotNull
    public String toString() {
        return "UpgradeCheckBean(MD5=" + this.MD5 + ", filename=" + this.filename + ")";
    }

    public int hashCode() {
        return this.filename.hashCode() + (this.MD5.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeCheckBean)) {
            return false;
        }
        UpgradeCheckBean upgradeCheckBean = (UpgradeCheckBean) obj;
        return Intrinsics.areEqual(this.MD5, upgradeCheckBean.MD5) && Intrinsics.areEqual(this.filename, upgradeCheckBean.filename);
    }
}
