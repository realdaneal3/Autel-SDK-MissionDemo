package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ThermalImageModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean;", "", "imageMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;", "contrast", "", "lum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;II)V", "getContrast", "()I", "setContrast", "(I)V", "getImageMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;", "setImageMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ThermalImageModeEnum;)V", "getLum", "setLum", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalImageBean.class */
public final class ThermalImageBean {

    @NotNull
    private ThermalImageModeEnum imageMode;
    private int contrast;
    private int lum;

    public ThermalImageBean(@NotNull ThermalImageModeEnum thermalImageModeEnum, int i, int i2) {
        Intrinsics.checkNotNullParameter(thermalImageModeEnum, "imageMode");
        this.imageMode = thermalImageModeEnum;
        this.contrast = i;
        this.lum = i2;
    }

    public /* synthetic */ ThermalImageBean(ThermalImageModeEnum thermalImageModeEnum, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? ThermalImageModeEnum.UNKNOWN : thermalImageModeEnum, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ ThermalImageBean copy$default(ThermalImageBean thermalImageBean, ThermalImageModeEnum thermalImageModeEnum, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            thermalImageModeEnum = thermalImageBean.imageMode;
        }
        if ((i3 & 2) != 0) {
            i = thermalImageBean.contrast;
        }
        if ((i3 & 4) != 0) {
            i2 = thermalImageBean.lum;
        }
        return thermalImageBean.copy(thermalImageModeEnum, i, i2);
    }

    public ThermalImageBean() {
        this(null, 0, 0, 7, null);
    }

    @NotNull
    public final ThermalImageModeEnum getImageMode() {
        return this.imageMode;
    }

    public final void setImageMode(@NotNull ThermalImageModeEnum thermalImageModeEnum) {
        Intrinsics.checkNotNullParameter(thermalImageModeEnum, "<set-?>");
        this.imageMode = thermalImageModeEnum;
    }

    public final int getContrast() {
        return this.contrast;
    }

    public final void setContrast(int i) {
        this.contrast = i;
    }

    public final int getLum() {
        return this.lum;
    }

    public final void setLum(int i) {
        this.lum = i;
    }

    @NotNull
    public final ThermalImageModeEnum component1() {
        return this.imageMode;
    }

    public final int component2() {
        return this.contrast;
    }

    public final int component3() {
        return this.lum;
    }

    @NotNull
    public final ThermalImageBean copy(@NotNull ThermalImageModeEnum thermalImageModeEnum, int i, int i2) {
        Intrinsics.checkNotNullParameter(thermalImageModeEnum, "imageMode");
        return new ThermalImageBean(thermalImageModeEnum, i, i2);
    }

    @NotNull
    public String toString() {
        return "ThermalImageBean(imageMode=" + this.imageMode + ", contrast=" + this.contrast + ", lum=" + this.lum + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.lum) + r0.a(this.contrast, this.imageMode.hashCode() * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermalImageBean)) {
            return false;
        }
        ThermalImageBean thermalImageBean = (ThermalImageBean) obj;
        return this.imageMode == thermalImageBean.imageMode && this.contrast == thermalImageBean.contrast && this.lum == thermalImageBean.lum;
    }
}
