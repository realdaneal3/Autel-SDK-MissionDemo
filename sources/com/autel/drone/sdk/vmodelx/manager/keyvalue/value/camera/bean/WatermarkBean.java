package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018��2\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean;", "", "enableTime", "", "enableCustom", "", "custom", "", "(IZLjava/lang/String;)V", "getCustom", "()Ljava/lang/String;", "setCustom", "(Ljava/lang/String;)V", "getEnableCustom", "()Z", "setEnableCustom", "(Z)V", "getEnableTime", "()I", "setEnableTime", "(I)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WatermarkBean.class */
public final class WatermarkBean {
    private int enableTime;
    private boolean enableCustom;

    @Nullable
    private String custom;

    public WatermarkBean(int i, boolean z, @Nullable String str) {
        this.enableTime = i;
        this.enableCustom = z;
        this.custom = str;
    }

    public /* synthetic */ WatermarkBean(int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ WatermarkBean copy$default(WatermarkBean watermarkBean, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = watermarkBean.enableTime;
        }
        if ((i2 & 2) != 0) {
            z = watermarkBean.enableCustom;
        }
        if ((i2 & 4) != 0) {
            str = watermarkBean.custom;
        }
        return watermarkBean.copy(i, z, str);
    }

    public WatermarkBean() {
        this(0, false, null, 7, null);
    }

    public final int getEnableTime() {
        return this.enableTime;
    }

    public final void setEnableTime(int i) {
        this.enableTime = i;
    }

    public final boolean getEnableCustom() {
        return this.enableCustom;
    }

    public final void setEnableCustom(boolean z) {
        this.enableCustom = z;
    }

    @Nullable
    public final String getCustom() {
        return this.custom;
    }

    public final void setCustom(@Nullable String str) {
        this.custom = str;
    }

    public final int component1() {
        return this.enableTime;
    }

    public final boolean component2() {
        return this.enableCustom;
    }

    @Nullable
    public final String component3() {
        return this.custom;
    }

    @NotNull
    public final WatermarkBean copy(int i, boolean z, @Nullable String str) {
        return new WatermarkBean(i, z, str);
    }

    @NotNull
    public String toString() {
        return "WatermarkBean(enableTime=" + this.enableTime + ", enableCustom=" + this.enableCustom + ", custom=" + this.custom + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.enableTime) * 31;
        boolean z = this.enableCustom;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str = this.custom;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WatermarkBean)) {
            return false;
        }
        WatermarkBean watermarkBean = (WatermarkBean) obj;
        return this.enableTime == watermarkBean.enableTime && this.enableCustom == watermarkBean.enableCustom && Intrinsics.areEqual(this.custom, watermarkBean.custom);
    }
}
