package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.WhiteBalanceEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WhiteBalanceBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "colorTemperature", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;I)V", "getColorTemperature", "()I", "setColorTemperature", "(I)V", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;", "setMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/WhiteBalanceEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/WhiteBalanceBean.class */
public final class WhiteBalanceBean {

    @NotNull
    private WhiteBalanceEnum mode;
    private int colorTemperature;

    public WhiteBalanceBean(@NotNull WhiteBalanceEnum whiteBalanceEnum, int i) {
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "mode");
        this.mode = whiteBalanceEnum;
        this.colorTemperature = i;
    }

    public /* synthetic */ WhiteBalanceBean(WhiteBalanceEnum whiteBalanceEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? WhiteBalanceEnum.UNKNOWN : whiteBalanceEnum, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ WhiteBalanceBean copy$default(WhiteBalanceBean whiteBalanceBean, WhiteBalanceEnum whiteBalanceEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            whiteBalanceEnum = whiteBalanceBean.mode;
        }
        if ((i2 & 2) != 0) {
            i = whiteBalanceBean.colorTemperature;
        }
        return whiteBalanceBean.copy(whiteBalanceEnum, i);
    }

    public WhiteBalanceBean() {
        this(null, 0, 3, null);
    }

    @NotNull
    public final WhiteBalanceEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull WhiteBalanceEnum whiteBalanceEnum) {
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "<set-?>");
        this.mode = whiteBalanceEnum;
    }

    public final int getColorTemperature() {
        return this.colorTemperature;
    }

    public final void setColorTemperature(int i) {
        this.colorTemperature = i;
    }

    @NotNull
    public final WhiteBalanceEnum component1() {
        return this.mode;
    }

    public final int component2() {
        return this.colorTemperature;
    }

    @NotNull
    public final WhiteBalanceBean copy(@NotNull WhiteBalanceEnum whiteBalanceEnum, int i) {
        Intrinsics.checkNotNullParameter(whiteBalanceEnum, "mode");
        return new WhiteBalanceBean(whiteBalanceEnum, i);
    }

    @NotNull
    public String toString() {
        return "WhiteBalanceBean(mode=" + this.mode + ", colorTemperature=" + this.colorTemperature + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.colorTemperature) + (this.mode.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhiteBalanceBean)) {
            return false;
        }
        WhiteBalanceBean whiteBalanceBean = (WhiteBalanceBean) obj;
        return this.mode == whiteBalanceBean.mode && this.colorTemperature == whiteBalanceBean.colorTemperature;
    }
}
