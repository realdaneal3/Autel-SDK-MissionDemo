package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeExecuteReqBean;", "", "force", "", "filename", "", "(ZLjava/lang/String;)V", "getFilename", "()Ljava/lang/String;", "setFilename", "(Ljava/lang/String;)V", "getForce", "()Z", "setForce", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeExecuteReqBean.class */
public final class UpgradeExecuteReqBean {
    private boolean force;

    @NotNull
    private String filename;

    public UpgradeExecuteReqBean(boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "filename");
        this.force = z;
        this.filename = str;
    }

    public /* synthetic */ UpgradeExecuteReqBean(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ UpgradeExecuteReqBean copy$default(UpgradeExecuteReqBean upgradeExecuteReqBean, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = upgradeExecuteReqBean.force;
        }
        if ((i & 2) != 0) {
            str = upgradeExecuteReqBean.filename;
        }
        return upgradeExecuteReqBean.copy(z, str);
    }

    public UpgradeExecuteReqBean() {
        this(false, null, 3, null);
    }

    public final boolean getForce() {
        return this.force;
    }

    public final void setForce(boolean z) {
        this.force = z;
    }

    @NotNull
    public final String getFilename() {
        return this.filename;
    }

    public final void setFilename(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filename = str;
    }

    public final boolean component1() {
        return this.force;
    }

    @NotNull
    public final String component2() {
        return this.filename;
    }

    @NotNull
    public final UpgradeExecuteReqBean copy(boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "filename");
        return new UpgradeExecuteReqBean(z, str);
    }

    @NotNull
    public String toString() {
        return "UpgradeExecuteReqBean(force=" + this.force + ", filename=" + this.filename + ")";
    }

    public int hashCode() {
        boolean z = this.force;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return this.filename.hashCode() + ((z2 ? 1 : 0) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeExecuteReqBean)) {
            return false;
        }
        UpgradeExecuteReqBean upgradeExecuteReqBean = (UpgradeExecuteReqBean) obj;
        return this.force == upgradeExecuteReqBean.force && Intrinsics.areEqual(this.filename, upgradeExecuteReqBean.filename);
    }
}
