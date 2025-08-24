package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.TemperatureModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003Jw\u00105\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020;HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u0013¨\u0006<"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAttrBean;", "", "tempMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TemperatureModeEnum;", "touchX", "", "touchY", "regionX", "regionY", "regionW", "regionH", "limitTempX", "limitTempY", "limitTempW", "limitTempH", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TemperatureModeEnum;IIIIIIIIII)V", "getLimitTempH", "()I", "setLimitTempH", "(I)V", "getLimitTempW", "setLimitTempW", "getLimitTempX", "setLimitTempX", "getLimitTempY", "setLimitTempY", "getRegionH", "setRegionH", "getRegionW", "setRegionW", "getRegionX", "setRegionX", "getRegionY", "setRegionY", "getTempMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TemperatureModeEnum;", "setTempMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/TemperatureModeEnum;)V", "getTouchX", "setTouchX", "getTouchY", "setTouchY", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ThermalTempAttrBean.class */
public final class ThermalTempAttrBean {

    @NotNull
    private TemperatureModeEnum tempMode;
    private int touchX;
    private int touchY;
    private int regionX;
    private int regionY;
    private int regionW;
    private int regionH;
    private int limitTempX;
    private int limitTempY;
    private int limitTempW;
    private int limitTempH;

    public ThermalTempAttrBean(@NotNull TemperatureModeEnum temperatureModeEnum, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.checkNotNullParameter(temperatureModeEnum, "tempMode");
        this.tempMode = temperatureModeEnum;
        this.touchX = i;
        this.touchY = i2;
        this.regionX = i3;
        this.regionY = i4;
        this.regionW = i5;
        this.regionH = i6;
        this.limitTempX = i7;
        this.limitTempY = i8;
        this.limitTempW = i9;
        this.limitTempH = i10;
    }

    public /* synthetic */ ThermalTempAttrBean(TemperatureModeEnum temperatureModeEnum, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? TemperatureModeEnum.UNKNOWN : temperatureModeEnum, (i11 & 2) != 0 ? 0 : i, (i11 & 4) != 0 ? 0 : i2, (i11 & 8) != 0 ? 0 : i3, (i11 & 16) != 0 ? 0 : i4, (i11 & 32) != 0 ? 0 : i5, (i11 & 64) != 0 ? 0 : i6, (i11 & 128) != 0 ? 0 : i7, (i11 & 256) != 0 ? 0 : i8, (i11 & 512) != 0 ? 0 : i9, (i11 & 1024) != 0 ? 0 : i10);
    }

    public static /* synthetic */ ThermalTempAttrBean copy$default(ThermalTempAttrBean thermalTempAttrBean, TemperatureModeEnum temperatureModeEnum, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            temperatureModeEnum = thermalTempAttrBean.tempMode;
        }
        if ((i11 & 2) != 0) {
            i = thermalTempAttrBean.touchX;
        }
        if ((i11 & 4) != 0) {
            i2 = thermalTempAttrBean.touchY;
        }
        if ((i11 & 8) != 0) {
            i3 = thermalTempAttrBean.regionX;
        }
        if ((i11 & 16) != 0) {
            i4 = thermalTempAttrBean.regionY;
        }
        if ((i11 & 32) != 0) {
            i5 = thermalTempAttrBean.regionW;
        }
        if ((i11 & 64) != 0) {
            i6 = thermalTempAttrBean.regionH;
        }
        if ((i11 & 128) != 0) {
            i7 = thermalTempAttrBean.limitTempX;
        }
        if ((i11 & 256) != 0) {
            i8 = thermalTempAttrBean.limitTempY;
        }
        if ((i11 & 512) != 0) {
            i9 = thermalTempAttrBean.limitTempW;
        }
        if ((i11 & 1024) != 0) {
            i10 = thermalTempAttrBean.limitTempH;
        }
        return thermalTempAttrBean.copy(temperatureModeEnum, i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    public ThermalTempAttrBean() {
        this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, null);
    }

    @NotNull
    public final TemperatureModeEnum getTempMode() {
        return this.tempMode;
    }

    public final void setTempMode(@NotNull TemperatureModeEnum temperatureModeEnum) {
        Intrinsics.checkNotNullParameter(temperatureModeEnum, "<set-?>");
        this.tempMode = temperatureModeEnum;
    }

    public final int getTouchX() {
        return this.touchX;
    }

    public final void setTouchX(int i) {
        this.touchX = i;
    }

    public final int getTouchY() {
        return this.touchY;
    }

    public final void setTouchY(int i) {
        this.touchY = i;
    }

    public final int getRegionX() {
        return this.regionX;
    }

    public final void setRegionX(int i) {
        this.regionX = i;
    }

    public final int getRegionY() {
        return this.regionY;
    }

    public final void setRegionY(int i) {
        this.regionY = i;
    }

    public final int getRegionW() {
        return this.regionW;
    }

    public final void setRegionW(int i) {
        this.regionW = i;
    }

    public final int getRegionH() {
        return this.regionH;
    }

    public final void setRegionH(int i) {
        this.regionH = i;
    }

    public final int getLimitTempX() {
        return this.limitTempX;
    }

    public final void setLimitTempX(int i) {
        this.limitTempX = i;
    }

    public final int getLimitTempY() {
        return this.limitTempY;
    }

    public final void setLimitTempY(int i) {
        this.limitTempY = i;
    }

    public final int getLimitTempW() {
        return this.limitTempW;
    }

    public final void setLimitTempW(int i) {
        this.limitTempW = i;
    }

    public final int getLimitTempH() {
        return this.limitTempH;
    }

    public final void setLimitTempH(int i) {
        this.limitTempH = i;
    }

    @NotNull
    public final TemperatureModeEnum component1() {
        return this.tempMode;
    }

    public final int component2() {
        return this.touchX;
    }

    public final int component3() {
        return this.touchY;
    }

    public final int component4() {
        return this.regionX;
    }

    public final int component5() {
        return this.regionY;
    }

    public final int component6() {
        return this.regionW;
    }

    public final int component7() {
        return this.regionH;
    }

    public final int component8() {
        return this.limitTempX;
    }

    public final int component9() {
        return this.limitTempY;
    }

    public final int component10() {
        return this.limitTempW;
    }

    public final int component11() {
        return this.limitTempH;
    }

    @NotNull
    public final ThermalTempAttrBean copy(@NotNull TemperatureModeEnum temperatureModeEnum, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.checkNotNullParameter(temperatureModeEnum, "tempMode");
        return new ThermalTempAttrBean(temperatureModeEnum, i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @NotNull
    public String toString() {
        return "ThermalTempAttrBean(tempMode=" + this.tempMode + ", touchX=" + this.touchX + ", touchY=" + this.touchY + ", regionX=" + this.regionX + ", regionY=" + this.regionY + ", regionW=" + this.regionW + ", regionH=" + this.regionH + ", limitTempX=" + this.limitTempX + ", limitTempY=" + this.limitTempY + ", limitTempW=" + this.limitTempW + ", limitTempH=" + this.limitTempH + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.limitTempH) + r0.a(this.limitTempW, r0.a(this.limitTempY, r0.a(this.limitTempX, r0.a(this.regionH, r0.a(this.regionW, r0.a(this.regionY, r0.a(this.regionX, r0.a(this.touchY, r0.a(this.touchX, this.tempMode.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermalTempAttrBean)) {
            return false;
        }
        ThermalTempAttrBean thermalTempAttrBean = (ThermalTempAttrBean) obj;
        return this.tempMode == thermalTempAttrBean.tempMode && this.touchX == thermalTempAttrBean.touchX && this.touchY == thermalTempAttrBean.touchY && this.regionX == thermalTempAttrBean.regionX && this.regionY == thermalTempAttrBean.regionY && this.regionW == thermalTempAttrBean.regionW && this.regionH == thermalTempAttrBean.regionH && this.limitTempX == thermalTempAttrBean.limitTempX && this.limitTempY == thermalTempAttrBean.limitTempY && this.limitTempW == thermalTempAttrBean.limitTempW && this.limitTempH == thermalTempAttrBean.limitTempH;
    }
}
