package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.module.camera.bean.DefogEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean;", "", "enable", "", "strength", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;", "(ZLcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getStrength", "()Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;", "setStrength", "(Lcom/autel/drone/sdk/vmodelx/module/camera/bean/DefogEnum;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/DefogBean.class */
public final class DefogBean {
    private boolean enable;

    @NotNull
    private DefogEnum strength;

    public DefogBean(boolean z, @NotNull DefogEnum defogEnum) {
        Intrinsics.checkNotNullParameter(defogEnum, "strength");
        this.enable = z;
        this.strength = defogEnum;
    }

    public /* synthetic */ DefogBean(boolean z, DefogEnum defogEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? DefogEnum.DEFOG_CLOSE : defogEnum);
    }

    public static /* synthetic */ DefogBean copy$default(DefogBean defogBean, boolean z, DefogEnum defogEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            z = defogBean.enable;
        }
        if ((i & 2) != 0) {
            defogEnum = defogBean.strength;
        }
        return defogBean.copy(z, defogEnum);
    }

    public DefogBean() {
        this(false, null, 3, null);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    @NotNull
    public final DefogEnum getStrength() {
        return this.strength;
    }

    public final void setStrength(@NotNull DefogEnum defogEnum) {
        Intrinsics.checkNotNullParameter(defogEnum, "<set-?>");
        this.strength = defogEnum;
    }

    public final boolean component1() {
        return this.enable;
    }

    @NotNull
    public final DefogEnum component2() {
        return this.strength;
    }

    @NotNull
    public final DefogBean copy(boolean z, @NotNull DefogEnum defogEnum) {
        Intrinsics.checkNotNullParameter(defogEnum, "strength");
        return new DefogBean(z, defogEnum);
    }

    @NotNull
    public String toString() {
        return "DefogBean(enable=" + this.enable + ", strength=" + this.strength + ")";
    }

    public int hashCode() {
        boolean z = this.enable;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        return this.strength.hashCode() + ((z2 ? 1 : 0) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefogBean)) {
            return false;
        }
        DefogBean defogBean = (DefogBean) obj;
        return this.enable == defogBean.enable && this.strength == defogBean.strength;
    }
}
