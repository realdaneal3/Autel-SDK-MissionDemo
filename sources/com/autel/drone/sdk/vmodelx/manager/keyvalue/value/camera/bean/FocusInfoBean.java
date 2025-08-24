package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.AFLensFocusModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.FocusModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003JO\u0010+\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0007HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001f¨\u00061"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/FocusModeEnum;", "meterMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFLensFocusModeEnum;", "spotAreaX", "", "spotAreaY", "objectDistance", "aFAssistFocusEnable", "", "mFAssistFocusEnable", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/FocusModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFLensFocusModeEnum;IIIZZ)V", "getAFAssistFocusEnable", "()Z", "setAFAssistFocusEnable", "(Z)V", "getMFAssistFocusEnable", "setMFAssistFocusEnable", "getMeterMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFLensFocusModeEnum;", "setMeterMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/AFLensFocusModeEnum;)V", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/FocusModeEnum;", "setMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/FocusModeEnum;)V", "getObjectDistance", "()I", "setObjectDistance", "(I)V", "getSpotAreaX", "setSpotAreaX", "getSpotAreaY", "setSpotAreaY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FocusInfoBean.class */
public final class FocusInfoBean {

    @NotNull
    private FocusModeEnum mode;

    @NotNull
    private AFLensFocusModeEnum meterMode;
    private int spotAreaX;
    private int spotAreaY;
    private int objectDistance;
    private boolean aFAssistFocusEnable;
    private boolean mFAssistFocusEnable;

    public FocusInfoBean(@NotNull FocusModeEnum focusModeEnum, @NotNull AFLensFocusModeEnum aFLensFocusModeEnum, int i, int i2, int i3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(focusModeEnum, "mode");
        Intrinsics.checkNotNullParameter(aFLensFocusModeEnum, "meterMode");
        this.mode = focusModeEnum;
        this.meterMode = aFLensFocusModeEnum;
        this.spotAreaX = i;
        this.spotAreaY = i2;
        this.objectDistance = i3;
        this.aFAssistFocusEnable = z;
        this.mFAssistFocusEnable = z2;
    }

    public /* synthetic */ FocusInfoBean(FocusModeEnum focusModeEnum, AFLensFocusModeEnum aFLensFocusModeEnum, int i, int i2, int i3, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? FocusModeEnum.UNKNOWN : focusModeEnum, (i4 & 2) != 0 ? AFLensFocusModeEnum.UNKNOWN : aFLensFocusModeEnum, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? false : z2);
    }

    public static /* synthetic */ FocusInfoBean copy$default(FocusInfoBean focusInfoBean, FocusModeEnum focusModeEnum, AFLensFocusModeEnum aFLensFocusModeEnum, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            focusModeEnum = focusInfoBean.mode;
        }
        if ((i4 & 2) != 0) {
            aFLensFocusModeEnum = focusInfoBean.meterMode;
        }
        if ((i4 & 4) != 0) {
            i = focusInfoBean.spotAreaX;
        }
        if ((i4 & 8) != 0) {
            i2 = focusInfoBean.spotAreaY;
        }
        if ((i4 & 16) != 0) {
            i3 = focusInfoBean.objectDistance;
        }
        if ((i4 & 32) != 0) {
            z = focusInfoBean.aFAssistFocusEnable;
        }
        if ((i4 & 64) != 0) {
            z2 = focusInfoBean.mFAssistFocusEnable;
        }
        return focusInfoBean.copy(focusModeEnum, aFLensFocusModeEnum, i, i2, i3, z, z2);
    }

    public FocusInfoBean() {
        this(null, null, 0, 0, 0, false, false, 127, null);
    }

    @NotNull
    public final FocusModeEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull FocusModeEnum focusModeEnum) {
        Intrinsics.checkNotNullParameter(focusModeEnum, "<set-?>");
        this.mode = focusModeEnum;
    }

    @NotNull
    public final AFLensFocusModeEnum getMeterMode() {
        return this.meterMode;
    }

    public final void setMeterMode(@NotNull AFLensFocusModeEnum aFLensFocusModeEnum) {
        Intrinsics.checkNotNullParameter(aFLensFocusModeEnum, "<set-?>");
        this.meterMode = aFLensFocusModeEnum;
    }

    public final int getSpotAreaX() {
        return this.spotAreaX;
    }

    public final void setSpotAreaX(int i) {
        this.spotAreaX = i;
    }

    public final int getSpotAreaY() {
        return this.spotAreaY;
    }

    public final void setSpotAreaY(int i) {
        this.spotAreaY = i;
    }

    public final int getObjectDistance() {
        return this.objectDistance;
    }

    public final void setObjectDistance(int i) {
        this.objectDistance = i;
    }

    public final boolean getAFAssistFocusEnable() {
        return this.aFAssistFocusEnable;
    }

    public final void setAFAssistFocusEnable(boolean z) {
        this.aFAssistFocusEnable = z;
    }

    public final boolean getMFAssistFocusEnable() {
        return this.mFAssistFocusEnable;
    }

    public final void setMFAssistFocusEnable(boolean z) {
        this.mFAssistFocusEnable = z;
    }

    @NotNull
    public final FocusModeEnum component1() {
        return this.mode;
    }

    @NotNull
    public final AFLensFocusModeEnum component2() {
        return this.meterMode;
    }

    public final int component3() {
        return this.spotAreaX;
    }

    public final int component4() {
        return this.spotAreaY;
    }

    public final int component5() {
        return this.objectDistance;
    }

    public final boolean component6() {
        return this.aFAssistFocusEnable;
    }

    public final boolean component7() {
        return this.mFAssistFocusEnable;
    }

    @NotNull
    public final FocusInfoBean copy(@NotNull FocusModeEnum focusModeEnum, @NotNull AFLensFocusModeEnum aFLensFocusModeEnum, int i, int i2, int i3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(focusModeEnum, "mode");
        Intrinsics.checkNotNullParameter(aFLensFocusModeEnum, "meterMode");
        return new FocusInfoBean(focusModeEnum, aFLensFocusModeEnum, i, i2, i3, z, z2);
    }

    @NotNull
    public String toString() {
        return "FocusInfoBean(mode=" + this.mode + ", meterMode=" + this.meterMode + ", spotAreaX=" + this.spotAreaX + ", spotAreaY=" + this.spotAreaY + ", objectDistance=" + this.objectDistance + ", aFAssistFocusEnable=" + this.aFAssistFocusEnable + ", mFAssistFocusEnable=" + this.mFAssistFocusEnable + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.objectDistance, r0.a(this.spotAreaY, r0.a(this.spotAreaX, (this.meterMode.hashCode() + (this.mode.hashCode() * 31)) * 31, 31), 31), 31);
        boolean z = this.aFAssistFocusEnable;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.mFAssistFocusEnable;
        int i3 = z2 ? 1 : 0;
        if (z2) {
            i3 = 1;
        }
        return i2 + i3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FocusInfoBean)) {
            return false;
        }
        FocusInfoBean focusInfoBean = (FocusInfoBean) obj;
        return this.mode == focusInfoBean.mode && this.meterMode == focusInfoBean.meterMode && this.spotAreaX == focusInfoBean.spotAreaX && this.spotAreaY == focusInfoBean.spotAreaY && this.objectDistance == focusInfoBean.objectDistance && this.aFAssistFocusEnable == focusInfoBean.aFAssistFocusEnable && this.mFAssistFocusEnable == focusInfoBean.mFAssistFocusEnable;
    }
}
