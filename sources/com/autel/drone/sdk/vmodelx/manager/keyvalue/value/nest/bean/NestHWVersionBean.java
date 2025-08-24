package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestHWVersionBean;", "", "moduleID", "", "versionCode", "", "(ILjava/lang/String;)V", "getModuleID", "()I", "setModuleID", "(I)V", "getVersionCode", "()Ljava/lang/String;", "setVersionCode", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestHWVersionBean.class */
public final class NestHWVersionBean {
    private int moduleID;

    @Nullable
    private String versionCode;

    public NestHWVersionBean(int i, @Nullable String str) {
        this.moduleID = i;
        this.versionCode = str;
    }

    public /* synthetic */ NestHWVersionBean(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ NestHWVersionBean copy$default(NestHWVersionBean nestHWVersionBean, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nestHWVersionBean.moduleID;
        }
        if ((i2 & 2) != 0) {
            str = nestHWVersionBean.versionCode;
        }
        return nestHWVersionBean.copy(i, str);
    }

    public NestHWVersionBean() {
        this(0, null, 3, null);
    }

    public final int getModuleID() {
        return this.moduleID;
    }

    public final void setModuleID(int i) {
        this.moduleID = i;
    }

    @Nullable
    public final String getVersionCode() {
        return this.versionCode;
    }

    public final void setVersionCode(@Nullable String str) {
        this.versionCode = str;
    }

    public final int component1() {
        return this.moduleID;
    }

    @Nullable
    public final String component2() {
        return this.versionCode;
    }

    @NotNull
    public final NestHWVersionBean copy(int i, @Nullable String str) {
        return new NestHWVersionBean(i, str);
    }

    @NotNull
    public String toString() {
        return "NestHWVersionBean(moduleID=" + this.moduleID + ", versionCode=" + this.versionCode + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.moduleID) * 31;
        String str = this.versionCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestHWVersionBean)) {
            return false;
        }
        NestHWVersionBean nestHWVersionBean = (NestHWVersionBean) obj;
        return this.moduleID == nestHWVersionBean.moduleID && Intrinsics.areEqual(this.versionCode, nestHWVersionBean.versionCode);
    }
}
