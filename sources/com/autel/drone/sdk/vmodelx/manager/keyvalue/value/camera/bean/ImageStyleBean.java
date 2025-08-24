package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ImageStyleEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JE\u0010!\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean;", "", "style", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;", "brightness", "", "contrast", "saturation", "hue", "sharpness", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;IIIII)V", "getBrightness", "()I", "setBrightness", "(I)V", "getContrast", "setContrast", "getHue", "setHue", "getSaturation", "setSaturation", "getSharpness", "setSharpness", "getStyle", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;", "setStyle", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ImageStyleBean.class */
public final class ImageStyleBean {

    @NotNull
    private ImageStyleEnum style;
    private int brightness;
    private int contrast;
    private int saturation;
    private int hue;
    private int sharpness;

    public ImageStyleBean(@NotNull ImageStyleEnum imageStyleEnum, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(imageStyleEnum, "style");
        this.style = imageStyleEnum;
        this.brightness = i;
        this.contrast = i2;
        this.saturation = i3;
        this.hue = i4;
        this.sharpness = i5;
    }

    public /* synthetic */ ImageStyleBean(ImageStyleEnum imageStyleEnum, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? ImageStyleEnum.UNKNOWN : imageStyleEnum, (i6 & 2) != 0 ? 0 : i, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? 0 : i3, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? 0 : i5);
    }

    public static /* synthetic */ ImageStyleBean copy$default(ImageStyleBean imageStyleBean, ImageStyleEnum imageStyleEnum, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            imageStyleEnum = imageStyleBean.style;
        }
        if ((i6 & 2) != 0) {
            i = imageStyleBean.brightness;
        }
        if ((i6 & 4) != 0) {
            i2 = imageStyleBean.contrast;
        }
        if ((i6 & 8) != 0) {
            i3 = imageStyleBean.saturation;
        }
        if ((i6 & 16) != 0) {
            i4 = imageStyleBean.hue;
        }
        if ((i6 & 32) != 0) {
            i5 = imageStyleBean.sharpness;
        }
        return imageStyleBean.copy(imageStyleEnum, i, i2, i3, i4, i5);
    }

    public ImageStyleBean() {
        this(null, 0, 0, 0, 0, 0, 63, null);
    }

    @NotNull
    public final ImageStyleEnum getStyle() {
        return this.style;
    }

    public final void setStyle(@NotNull ImageStyleEnum imageStyleEnum) {
        Intrinsics.checkNotNullParameter(imageStyleEnum, "<set-?>");
        this.style = imageStyleEnum;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    public final void setBrightness(int i) {
        this.brightness = i;
    }

    public final int getContrast() {
        return this.contrast;
    }

    public final void setContrast(int i) {
        this.contrast = i;
    }

    public final int getSaturation() {
        return this.saturation;
    }

    public final void setSaturation(int i) {
        this.saturation = i;
    }

    public final int getHue() {
        return this.hue;
    }

    public final void setHue(int i) {
        this.hue = i;
    }

    public final int getSharpness() {
        return this.sharpness;
    }

    public final void setSharpness(int i) {
        this.sharpness = i;
    }

    @NotNull
    public final ImageStyleEnum component1() {
        return this.style;
    }

    public final int component2() {
        return this.brightness;
    }

    public final int component3() {
        return this.contrast;
    }

    public final int component4() {
        return this.saturation;
    }

    public final int component5() {
        return this.hue;
    }

    public final int component6() {
        return this.sharpness;
    }

    @NotNull
    public final ImageStyleBean copy(@NotNull ImageStyleEnum imageStyleEnum, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(imageStyleEnum, "style");
        return new ImageStyleBean(imageStyleEnum, i, i2, i3, i4, i5);
    }

    @NotNull
    public String toString() {
        return "ImageStyleBean(style=" + this.style + ", brightness=" + this.brightness + ", contrast=" + this.contrast + ", saturation=" + this.saturation + ", hue=" + this.hue + ", sharpness=" + this.sharpness + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.sharpness) + r0.a(this.hue, r0.a(this.saturation, r0.a(this.contrast, r0.a(this.brightness, this.style.hashCode() * 31, 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageStyleBean)) {
            return false;
        }
        ImageStyleBean imageStyleBean = (ImageStyleBean) obj;
        return this.style == imageStyleBean.style && this.brightness == imageStyleBean.brightness && this.contrast == imageStyleBean.contrast && this.saturation == imageStyleBean.saturation && this.hue == imageStyleBean.hue && this.sharpness == imageStyleBean.sharpness;
    }
}
