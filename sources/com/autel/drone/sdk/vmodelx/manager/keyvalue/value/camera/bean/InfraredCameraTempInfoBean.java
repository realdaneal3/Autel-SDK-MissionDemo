package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import autel.protocol.VersionMessage;
import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Jm\u0010.\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u00065"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/InfraredCameraTempInfoBean;", "", "averageTemp", "", "centerTemp", "hotTemp", "coldTemp", "touchTemp", "hotX", "hotY", "coldX", "coldY", "zoomValue", "(IIIIIIIIII)V", "getAverageTemp", "()I", "setAverageTemp", "(I)V", "getCenterTemp", "setCenterTemp", "getColdTemp", "setColdTemp", "getColdX", "setColdX", "getColdY", "setColdY", "getHotTemp", "setHotTemp", "getHotX", "setHotX", "getHotY", "setHotY", "getTouchTemp", "setTouchTemp", "getZoomValue", "setZoomValue", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/InfraredCameraTempInfoBean.class */
public final class InfraredCameraTempInfoBean {
    private int averageTemp;
    private int centerTemp;
    private int hotTemp;
    private int coldTemp;
    private int touchTemp;
    private int hotX;
    private int hotY;
    private int coldX;
    private int coldY;
    private int zoomValue;

    public InfraredCameraTempInfoBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.averageTemp = i;
        this.centerTemp = i2;
        this.hotTemp = i3;
        this.coldTemp = i4;
        this.touchTemp = i5;
        this.hotX = i6;
        this.hotY = i7;
        this.coldX = i8;
        this.coldY = i9;
        this.zoomValue = i10;
    }

    public /* synthetic */ InfraredCameraTempInfoBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i, (i11 & 2) != 0 ? 0 : i2, (i11 & 4) != 0 ? 0 : i3, (i11 & 8) != 0 ? 0 : i4, (i11 & 16) != 0 ? 0 : i5, (i11 & 32) != 0 ? 0 : i6, (i11 & 64) != 0 ? 0 : i7, (i11 & 128) != 0 ? 0 : i8, (i11 & 256) != 0 ? 0 : i9, (i11 & 512) != 0 ? 0 : i10);
    }

    public static /* synthetic */ InfraredCameraTempInfoBean copy$default(InfraredCameraTempInfoBean infraredCameraTempInfoBean, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i = infraredCameraTempInfoBean.averageTemp;
        }
        if ((i11 & 2) != 0) {
            i2 = infraredCameraTempInfoBean.centerTemp;
        }
        if ((i11 & 4) != 0) {
            i3 = infraredCameraTempInfoBean.hotTemp;
        }
        if ((i11 & 8) != 0) {
            i4 = infraredCameraTempInfoBean.coldTemp;
        }
        if ((i11 & 16) != 0) {
            i5 = infraredCameraTempInfoBean.touchTemp;
        }
        if ((i11 & 32) != 0) {
            i6 = infraredCameraTempInfoBean.hotX;
        }
        if ((i11 & 64) != 0) {
            i7 = infraredCameraTempInfoBean.hotY;
        }
        if ((i11 & 128) != 0) {
            i8 = infraredCameraTempInfoBean.coldX;
        }
        if ((i11 & 256) != 0) {
            i9 = infraredCameraTempInfoBean.coldY;
        }
        if ((i11 & 512) != 0) {
            i10 = infraredCameraTempInfoBean.zoomValue;
        }
        return infraredCameraTempInfoBean.copy(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    public InfraredCameraTempInfoBean() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
    }

    public final int getAverageTemp() {
        return this.averageTemp;
    }

    public final void setAverageTemp(int i) {
        this.averageTemp = i;
    }

    public final int getCenterTemp() {
        return this.centerTemp;
    }

    public final void setCenterTemp(int i) {
        this.centerTemp = i;
    }

    public final int getHotTemp() {
        return this.hotTemp;
    }

    public final void setHotTemp(int i) {
        this.hotTemp = i;
    }

    public final int getColdTemp() {
        return this.coldTemp;
    }

    public final void setColdTemp(int i) {
        this.coldTemp = i;
    }

    public final int getTouchTemp() {
        return this.touchTemp;
    }

    public final void setTouchTemp(int i) {
        this.touchTemp = i;
    }

    public final int getHotX() {
        return this.hotX;
    }

    public final void setHotX(int i) {
        this.hotX = i;
    }

    public final int getHotY() {
        return this.hotY;
    }

    public final void setHotY(int i) {
        this.hotY = i;
    }

    public final int getColdX() {
        return this.coldX;
    }

    public final void setColdX(int i) {
        this.coldX = i;
    }

    public final int getColdY() {
        return this.coldY;
    }

    public final void setColdY(int i) {
        this.coldY = i;
    }

    public final int getZoomValue() {
        return this.zoomValue;
    }

    public final void setZoomValue(int i) {
        this.zoomValue = i;
    }

    public final int component1() {
        return this.averageTemp;
    }

    public final int component2() {
        return this.centerTemp;
    }

    public final int component3() {
        return this.hotTemp;
    }

    public final int component4() {
        return this.coldTemp;
    }

    public final int component5() {
        return this.touchTemp;
    }

    public final int component6() {
        return this.hotX;
    }

    public final int component7() {
        return this.hotY;
    }

    public final int component8() {
        return this.coldX;
    }

    public final int component9() {
        return this.coldY;
    }

    public final int component10() {
        return this.zoomValue;
    }

    @NotNull
    public final InfraredCameraTempInfoBean copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        return new InfraredCameraTempInfoBean(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @NotNull
    public String toString() {
        return "InfraredCameraTempInfoBean(averageTemp=" + this.averageTemp + ", centerTemp=" + this.centerTemp + ", hotTemp=" + this.hotTemp + ", coldTemp=" + this.coldTemp + ", touchTemp=" + this.touchTemp + ", hotX=" + this.hotX + ", hotY=" + this.hotY + ", coldX=" + this.coldX + ", coldY=" + this.coldY + ", zoomValue=" + this.zoomValue + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.zoomValue) + r0.a(this.coldY, r0.a(this.coldX, r0.a(this.hotY, r0.a(this.hotX, r0.a(this.touchTemp, r0.a(this.coldTemp, r0.a(this.hotTemp, r0.a(this.centerTemp, Integer.hashCode(this.averageTemp) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfraredCameraTempInfoBean)) {
            return false;
        }
        InfraredCameraTempInfoBean infraredCameraTempInfoBean = (InfraredCameraTempInfoBean) obj;
        return this.averageTemp == infraredCameraTempInfoBean.averageTemp && this.centerTemp == infraredCameraTempInfoBean.centerTemp && this.hotTemp == infraredCameraTempInfoBean.hotTemp && this.coldTemp == infraredCameraTempInfoBean.coldTemp && this.touchTemp == infraredCameraTempInfoBean.touchTemp && this.hotX == infraredCameraTempInfoBean.hotX && this.hotY == infraredCameraTempInfoBean.hotY && this.coldX == infraredCameraTempInfoBean.coldX && this.coldY == infraredCameraTempInfoBean.coldY && this.zoomValue == infraredCameraTempInfoBean.zoomValue;
    }
}
