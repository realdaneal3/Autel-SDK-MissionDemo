package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.RcDirectionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RCButtonTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums.RcFlightModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018�� :2\u00020\u0001:\u0001:B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003Jc\u00100\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u000205J\t\u00107\u001a\u00020\u0003HÖ\u0001J\b\u00108\u001a\u000209H\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u0006;"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean;", "", "leftHorizontalValue", "", "leftVerticalValue", "rightHorizontalValue", "rightVerticalValue", "wheelValue1", "wheelValue2", "flightMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcFlightModeEnum;", "buttonType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "combinedButtonType", "(IIIIIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcFlightModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;I)V", "getButtonType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "setButtonType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;)V", "getCombinedButtonType", "()I", "setCombinedButtonType", "(I)V", "getFlightMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcFlightModeEnum;", "setFlightMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcFlightModeEnum;)V", "getLeftHorizontalValue", "setLeftHorizontalValue", "getLeftVerticalValue", "setLeftVerticalValue", "getRightHorizontalValue", "setRightHorizontalValue", "getRightVerticalValue", "setRightVerticalValue", "getWheelValue1", "setWheelValue1", "getWheelValue2", "setWheelValue2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getLeftStickDirection", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum;", "getRightStickDirection", "hashCode", "toString", "", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean.class */
public final class RCHardwareStateNtfyBean {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int MIDDLE_VALUE = 1024;
    public static final int RANGE = 665;
    private int leftHorizontalValue;
    private int leftVerticalValue;
    private int rightHorizontalValue;
    private int rightVerticalValue;
    private int wheelValue1;
    private int wheelValue2;

    @NotNull
    private RcFlightModeEnum flightMode;

    @NotNull
    private RCButtonTypeEnum buttonType;
    private int combinedButtonType;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0006"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean$Companion;", "", "()V", "MIDDLE_VALUE", "", "RANGE", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/bean/RCHardwareStateNtfyBean$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RCHardwareStateNtfyBean(int i, int i2, int i3, int i4, int i5, int i6, @NotNull RcFlightModeEnum rcFlightModeEnum, @NotNull RCButtonTypeEnum rCButtonTypeEnum, int i7) {
        Intrinsics.checkNotNullParameter(rcFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "buttonType");
        this.leftHorizontalValue = i;
        this.leftVerticalValue = i2;
        this.rightHorizontalValue = i3;
        this.rightVerticalValue = i4;
        this.wheelValue1 = i5;
        this.wheelValue2 = i6;
        this.flightMode = rcFlightModeEnum;
        this.buttonType = rCButtonTypeEnum;
        this.combinedButtonType = i7;
    }

    public /* synthetic */ RCHardwareStateNtfyBean(int i, int i2, int i3, int i4, int i5, int i6, RcFlightModeEnum rcFlightModeEnum, RCButtonTypeEnum rCButtonTypeEnum, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) != 0 ? 0 : i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? RcFlightModeEnum.UNKNOWN : rcFlightModeEnum, (i8 & 128) != 0 ? RCButtonTypeEnum.UNKNOWN : rCButtonTypeEnum, (i8 & 256) != 0 ? 0 : i7);
    }

    public static /* synthetic */ RCHardwareStateNtfyBean copy$default(RCHardwareStateNtfyBean rCHardwareStateNtfyBean, int i, int i2, int i3, int i4, int i5, int i6, RcFlightModeEnum rcFlightModeEnum, RCButtonTypeEnum rCButtonTypeEnum, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = rCHardwareStateNtfyBean.leftHorizontalValue;
        }
        if ((i8 & 2) != 0) {
            i2 = rCHardwareStateNtfyBean.leftVerticalValue;
        }
        if ((i8 & 4) != 0) {
            i3 = rCHardwareStateNtfyBean.rightHorizontalValue;
        }
        if ((i8 & 8) != 0) {
            i4 = rCHardwareStateNtfyBean.rightVerticalValue;
        }
        if ((i8 & 16) != 0) {
            i5 = rCHardwareStateNtfyBean.wheelValue1;
        }
        if ((i8 & 32) != 0) {
            i6 = rCHardwareStateNtfyBean.wheelValue2;
        }
        if ((i8 & 64) != 0) {
            rcFlightModeEnum = rCHardwareStateNtfyBean.flightMode;
        }
        if ((i8 & 128) != 0) {
            rCButtonTypeEnum = rCHardwareStateNtfyBean.buttonType;
        }
        if ((i8 & 256) != 0) {
            i7 = rCHardwareStateNtfyBean.combinedButtonType;
        }
        return rCHardwareStateNtfyBean.copy(i, i2, i3, i4, i5, i6, rcFlightModeEnum, rCButtonTypeEnum, i7);
    }

    public RCHardwareStateNtfyBean() {
        this(0, 0, 0, 0, 0, 0, null, null, 0, 511, null);
    }

    public final int getLeftHorizontalValue() {
        return this.leftHorizontalValue;
    }

    public final void setLeftHorizontalValue(int i) {
        this.leftHorizontalValue = i;
    }

    public final int getLeftVerticalValue() {
        return this.leftVerticalValue;
    }

    public final void setLeftVerticalValue(int i) {
        this.leftVerticalValue = i;
    }

    public final int getRightHorizontalValue() {
        return this.rightHorizontalValue;
    }

    public final void setRightHorizontalValue(int i) {
        this.rightHorizontalValue = i;
    }

    public final int getRightVerticalValue() {
        return this.rightVerticalValue;
    }

    public final void setRightVerticalValue(int i) {
        this.rightVerticalValue = i;
    }

    public final int getWheelValue1() {
        return this.wheelValue1;
    }

    public final void setWheelValue1(int i) {
        this.wheelValue1 = i;
    }

    public final int getWheelValue2() {
        return this.wheelValue2;
    }

    public final void setWheelValue2(int i) {
        this.wheelValue2 = i;
    }

    @NotNull
    public final RcFlightModeEnum getFlightMode() {
        return this.flightMode;
    }

    public final void setFlightMode(@NotNull RcFlightModeEnum rcFlightModeEnum) {
        Intrinsics.checkNotNullParameter(rcFlightModeEnum, "<set-?>");
        this.flightMode = rcFlightModeEnum;
    }

    @NotNull
    public final RCButtonTypeEnum getButtonType() {
        return this.buttonType;
    }

    public final void setButtonType(@NotNull RCButtonTypeEnum rCButtonTypeEnum) {
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "<set-?>");
        this.buttonType = rCButtonTypeEnum;
    }

    public final int getCombinedButtonType() {
        return this.combinedButtonType;
    }

    public final void setCombinedButtonType(int i) {
        this.combinedButtonType = i;
    }

    @NotNull
    public final RcDirectionEnum getLeftStickDirection() {
        int i = this.leftVerticalValue;
        if (i == 1024) {
            int i2 = this.leftHorizontalValue;
            if (i2 == 359) {
                return RcDirectionEnum.LEFT;
            }
            if (i2 == 1689) {
                return RcDirectionEnum.RIGHT;
            }
        } else if (this.leftHorizontalValue == 1024) {
            if (i == 359) {
                return RcDirectionEnum.BOTTOM;
            }
            if (i == 1689) {
                return RcDirectionEnum.TOP;
            }
        }
        return RcDirectionEnum.UNKNOWN;
    }

    @NotNull
    public final RcDirectionEnum getRightStickDirection() {
        int i = this.rightVerticalValue;
        if (i == 1024) {
            int i2 = this.rightHorizontalValue;
            if (i2 == 359) {
                return RcDirectionEnum.RIGHT;
            }
            if (i2 == 1689) {
                return RcDirectionEnum.LEFT;
            }
        } else if (this.rightHorizontalValue == 1024) {
            if (i == 359) {
                return RcDirectionEnum.TOP;
            }
            if (i == 1689) {
                return RcDirectionEnum.BOTTOM;
            }
        }
        return RcDirectionEnum.UNKNOWN;
    }

    @NotNull
    public String toString() {
        return "RCHardwareStateNtfyBean(leftHorizontalValue=" + this.leftHorizontalValue + ", leftVerticalValue=" + this.leftVerticalValue + ", rightHorizontalValue=" + this.rightHorizontalValue + ", rightVerticalValue=" + this.rightVerticalValue + ", wheelValue1=" + this.wheelValue1 + ", wheelValue2=" + this.wheelValue2 + ", flightMode=" + this.flightMode + ", buttonType=" + this.buttonType + ", combinedButtonType=" + this.combinedButtonType + "),LeftStickDirection=" + getLeftStickDirection() + ",RightStickDirection=" + getRightStickDirection() + "}";
    }

    public final int component1() {
        return this.leftHorizontalValue;
    }

    public final int component2() {
        return this.leftVerticalValue;
    }

    public final int component3() {
        return this.rightHorizontalValue;
    }

    public final int component4() {
        return this.rightVerticalValue;
    }

    public final int component5() {
        return this.wheelValue1;
    }

    public final int component6() {
        return this.wheelValue2;
    }

    @NotNull
    public final RcFlightModeEnum component7() {
        return this.flightMode;
    }

    @NotNull
    public final RCButtonTypeEnum component8() {
        return this.buttonType;
    }

    public final int component9() {
        return this.combinedButtonType;
    }

    @NotNull
    public final RCHardwareStateNtfyBean copy(int i, int i2, int i3, int i4, int i5, int i6, @NotNull RcFlightModeEnum rcFlightModeEnum, @NotNull RCButtonTypeEnum rCButtonTypeEnum, int i7) {
        Intrinsics.checkNotNullParameter(rcFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(rCButtonTypeEnum, "buttonType");
        return new RCHardwareStateNtfyBean(i, i2, i3, i4, i5, i6, rcFlightModeEnum, rCButtonTypeEnum, i7);
    }

    public int hashCode() {
        return Integer.hashCode(this.combinedButtonType) + ((this.buttonType.hashCode() + ((this.flightMode.hashCode() + r0.a(this.wheelValue2, r0.a(this.wheelValue1, r0.a(this.rightVerticalValue, r0.a(this.rightHorizontalValue, r0.a(this.leftVerticalValue, Integer.hashCode(this.leftHorizontalValue) * 31, 31), 31), 31), 31), 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RCHardwareStateNtfyBean)) {
            return false;
        }
        RCHardwareStateNtfyBean rCHardwareStateNtfyBean = (RCHardwareStateNtfyBean) obj;
        return this.leftHorizontalValue == rCHardwareStateNtfyBean.leftHorizontalValue && this.leftVerticalValue == rCHardwareStateNtfyBean.leftVerticalValue && this.rightHorizontalValue == rCHardwareStateNtfyBean.rightHorizontalValue && this.rightVerticalValue == rCHardwareStateNtfyBean.rightVerticalValue && this.wheelValue1 == rCHardwareStateNtfyBean.wheelValue1 && this.wheelValue2 == rCHardwareStateNtfyBean.wheelValue2 && this.flightMode == rCHardwareStateNtfyBean.flightMode && this.buttonType == rCHardwareStateNtfyBean.buttonType && this.combinedButtonType == rCHardwareStateNtfyBean.combinedButtonType;
    }
}
