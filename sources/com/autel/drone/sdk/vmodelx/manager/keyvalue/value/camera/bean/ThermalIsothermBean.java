package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.IsothermEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/IsothermEnum;", "hotThred", "", "coldThred", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/IsothermEnum;II)V", "getColdThred", "()I", "setColdThred", "(I)V", "getHotThred", "setHotThred", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/IsothermEnum;", "setMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/IsothermEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalIsothermBean.class */
public final class ThermalIsothermBean {

    @NotNull
    private IsothermEnum mode;
    private int hotThred;
    private int coldThred;

    public ThermalIsothermBean(@NotNull IsothermEnum isothermEnum, int i, int i2) {
        Intrinsics.checkNotNullParameter(isothermEnum, "mode");
        this.mode = isothermEnum;
        this.hotThred = i;
        this.coldThred = i2;
    }

    public /* synthetic */ ThermalIsothermBean(IsothermEnum isothermEnum, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? IsothermEnum.UNKNOWN : isothermEnum, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ ThermalIsothermBean copy$default(ThermalIsothermBean thermalIsothermBean, IsothermEnum isothermEnum, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            isothermEnum = thermalIsothermBean.mode;
        }
        if ((i3 & 2) != 0) {
            i = thermalIsothermBean.hotThred;
        }
        if ((i3 & 4) != 0) {
            i2 = thermalIsothermBean.coldThred;
        }
        return thermalIsothermBean.copy(isothermEnum, i, i2);
    }

    public ThermalIsothermBean() {
        this(null, 0, 0, 7, null);
    }

    @NotNull
    public final IsothermEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull IsothermEnum isothermEnum) {
        Intrinsics.checkNotNullParameter(isothermEnum, "<set-?>");
        this.mode = isothermEnum;
    }

    public final int getHotThred() {
        return this.hotThred;
    }

    public final void setHotThred(int i) {
        this.hotThred = i;
    }

    public final int getColdThred() {
        return this.coldThred;
    }

    public final void setColdThred(int i) {
        this.coldThred = i;
    }

    @NotNull
    public final IsothermEnum component1() {
        return this.mode;
    }

    public final int component2() {
        return this.hotThred;
    }

    public final int component3() {
        return this.coldThred;
    }

    @NotNull
    public final ThermalIsothermBean copy(@NotNull IsothermEnum isothermEnum, int i, int i2) {
        Intrinsics.checkNotNullParameter(isothermEnum, "mode");
        return new ThermalIsothermBean(isothermEnum, i, i2);
    }

    @NotNull
    public String toString() {
        return "ThermalIsothermBean(mode=" + this.mode + ", hotThred=" + this.hotThred + ", coldThred=" + this.coldThred + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.coldThred) + r0.a(this.hotThred, this.mode.hashCode() * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermalIsothermBean)) {
            return false;
        }
        ThermalIsothermBean thermalIsothermBean = (ThermalIsothermBean) obj;
        return this.mode == thermalIsothermBean.mode && this.hotThred == thermalIsothermBean.hotThred && this.coldThred == thermalIsothermBean.coldThred;
    }
}
