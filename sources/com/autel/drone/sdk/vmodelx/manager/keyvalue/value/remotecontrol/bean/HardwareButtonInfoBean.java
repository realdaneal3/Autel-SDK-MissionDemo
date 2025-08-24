package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RCButtonTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RcButtonStateEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/HardwareButtonInfoBean;", "", "buttonType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "clickType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcButtonStateEnum;", "thumbWheelValue", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcButtonStateEnum;I)V", "getButtonType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "setButtonType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;)V", "getClickType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcButtonStateEnum;", "setClickType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcButtonStateEnum;)V", "getThumbWheelValue", "()I", "setThumbWheelValue", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/HardwareButtonInfoBean.class */
public final class HardwareButtonInfoBean {

    @NotNull
    private RCButtonTypeEnum buttonType;

    @NotNull
    private RcButtonStateEnum clickType;
    private int thumbWheelValue;

    public HardwareButtonInfoBean(@NotNull RCButtonTypeEnum rCButtonTypeEnum, @NotNull RcButtonStateEnum rcButtonStateEnum, int i) {
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "buttonType");
        Intrinsics.checkNotNullParameter(rcButtonStateEnum, "clickType");
        this.buttonType = rCButtonTypeEnum;
        this.clickType = rcButtonStateEnum;
        this.thumbWheelValue = i;
    }

    public /* synthetic */ HardwareButtonInfoBean(RCButtonTypeEnum rCButtonTypeEnum, RcButtonStateEnum rcButtonStateEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? RCButtonTypeEnum.UNKNOWN : rCButtonTypeEnum, (i2 & 2) != 0 ? RcButtonStateEnum.UNKNOWN : rcButtonStateEnum, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ HardwareButtonInfoBean copy$default(HardwareButtonInfoBean hardwareButtonInfoBean, RCButtonTypeEnum rCButtonTypeEnum, RcButtonStateEnum rcButtonStateEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rCButtonTypeEnum = hardwareButtonInfoBean.buttonType;
        }
        if ((i2 & 2) != 0) {
            rcButtonStateEnum = hardwareButtonInfoBean.clickType;
        }
        if ((i2 & 4) != 0) {
            i = hardwareButtonInfoBean.thumbWheelValue;
        }
        return hardwareButtonInfoBean.copy(rCButtonTypeEnum, rcButtonStateEnum, i);
    }

    public HardwareButtonInfoBean() {
        this(null, null, 0, 7, null);
    }

    @NotNull
    public final RCButtonTypeEnum getButtonType() {
        return this.buttonType;
    }

    public final void setButtonType(@NotNull RCButtonTypeEnum rCButtonTypeEnum) {
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "<set-?>");
        this.buttonType = rCButtonTypeEnum;
    }

    @NotNull
    public final RcButtonStateEnum getClickType() {
        return this.clickType;
    }

    public final void setClickType(@NotNull RcButtonStateEnum rcButtonStateEnum) {
        Intrinsics.checkNotNullParameter(rcButtonStateEnum, "<set-?>");
        this.clickType = rcButtonStateEnum;
    }

    public final int getThumbWheelValue() {
        return this.thumbWheelValue;
    }

    public final void setThumbWheelValue(int i) {
        this.thumbWheelValue = i;
    }

    @NotNull
    public final RCButtonTypeEnum component1() {
        return this.buttonType;
    }

    @NotNull
    public final RcButtonStateEnum component2() {
        return this.clickType;
    }

    public final int component3() {
        return this.thumbWheelValue;
    }

    @NotNull
    public final HardwareButtonInfoBean copy(@NotNull RCButtonTypeEnum rCButtonTypeEnum, @NotNull RcButtonStateEnum rcButtonStateEnum, int i) {
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "buttonType");
        Intrinsics.checkNotNullParameter(rcButtonStateEnum, "clickType");
        return new HardwareButtonInfoBean(rCButtonTypeEnum, rcButtonStateEnum, i);
    }

    @NotNull
    public String toString() {
        return "HardwareButtonInfoBean(buttonType=" + this.buttonType + ", clickType=" + this.clickType + ", thumbWheelValue=" + this.thumbWheelValue + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.thumbWheelValue) + ((this.clickType.hashCode() + (this.buttonType.hashCode() * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HardwareButtonInfoBean)) {
            return false;
        }
        HardwareButtonInfoBean hardwareButtonInfoBean = (HardwareButtonInfoBean) obj;
        return this.buttonType == hardwareButtonInfoBean.buttonType && this.clickType == hardwareButtonInfoBean.clickType && this.thumbWheelValue == hardwareButtonInfoBean.thumbWheelValue;
    }
}
