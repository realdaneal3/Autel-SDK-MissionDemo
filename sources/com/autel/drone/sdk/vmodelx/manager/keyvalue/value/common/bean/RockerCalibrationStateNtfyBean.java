package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.GimbalCalState;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.RcDirectionEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RockerCalibrationStateNtfyBean;", "", "rightStickStatus", "", "leftStickStatus", "rightThumbWheelStatus", "leftThumbWheelStatus", "midValibFlag", "(IIIII)V", "getLeftStickStatus", "()I", "setLeftStickStatus", "(I)V", "getLeftThumbWheelStatus", "setLeftThumbWheelStatus", "getMidValibFlag", "setMidValibFlag", "getRightStickStatus", "setRightStickStatus", "getRightThumbWheelStatus", "setRightThumbWheelStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "getLeftStickState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/GimbalCalState;", "directionEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum;", "getLeftThumbWheelState", "getRightStickState", "getRightThumbWheelState", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RockerCalibrationStateNtfyBean.class */
public final class RockerCalibrationStateNtfyBean {
    private int rightStickStatus;
    private int leftStickStatus;
    private int rightThumbWheelStatus;
    private int leftThumbWheelStatus;
    private int midValibFlag;

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/RockerCalibrationStateNtfyBean$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RcDirectionEnum.values().length];
            iArr[RcDirectionEnum.CENTER.ordinal()] = 1;
            iArr[RcDirectionEnum.RIGHT.ordinal()] = 2;
            iArr[RcDirectionEnum.RIGHT_TOP.ordinal()] = 3;
            iArr[RcDirectionEnum.TOP.ordinal()] = 4;
            iArr[RcDirectionEnum.LEFT_TOP.ordinal()] = 5;
            iArr[RcDirectionEnum.LEFT.ordinal()] = 6;
            iArr[RcDirectionEnum.LEFT_BOTTOM.ordinal()] = 7;
            iArr[RcDirectionEnum.BOTTOM.ordinal()] = 8;
            iArr[RcDirectionEnum.RIGHT_BOTTOM.ordinal()] = 9;
            iArr[RcDirectionEnum.ROLL_LEFT.ordinal()] = 10;
            iArr[RcDirectionEnum.ROLL_RIGHT.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RockerCalibrationStateNtfyBean(int i, int i2, int i3, int i4, int i5) {
        this.rightStickStatus = i;
        this.leftStickStatus = i2;
        this.rightThumbWheelStatus = i3;
        this.leftThumbWheelStatus = i4;
        this.midValibFlag = i5;
    }

    public /* synthetic */ RockerCalibrationStateNtfyBean(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5);
    }

    public static /* synthetic */ RockerCalibrationStateNtfyBean copy$default(RockerCalibrationStateNtfyBean rockerCalibrationStateNtfyBean, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = rockerCalibrationStateNtfyBean.rightStickStatus;
        }
        if ((i6 & 2) != 0) {
            i2 = rockerCalibrationStateNtfyBean.leftStickStatus;
        }
        if ((i6 & 4) != 0) {
            i3 = rockerCalibrationStateNtfyBean.rightThumbWheelStatus;
        }
        if ((i6 & 8) != 0) {
            i4 = rockerCalibrationStateNtfyBean.leftThumbWheelStatus;
        }
        if ((i6 & 16) != 0) {
            i5 = rockerCalibrationStateNtfyBean.midValibFlag;
        }
        return rockerCalibrationStateNtfyBean.copy(i, i2, i3, i4, i5);
    }

    public RockerCalibrationStateNtfyBean() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public final int getRightStickStatus() {
        return this.rightStickStatus;
    }

    public final void setRightStickStatus(int i) {
        this.rightStickStatus = i;
    }

    public final int getLeftStickStatus() {
        return this.leftStickStatus;
    }

    public final void setLeftStickStatus(int i) {
        this.leftStickStatus = i;
    }

    public final int getRightThumbWheelStatus() {
        return this.rightThumbWheelStatus;
    }

    public final void setRightThumbWheelStatus(int i) {
        this.rightThumbWheelStatus = i;
    }

    public final int getLeftThumbWheelStatus() {
        return this.leftThumbWheelStatus;
    }

    public final void setLeftThumbWheelStatus(int i) {
        this.leftThumbWheelStatus = i;
    }

    public final int getMidValibFlag() {
        return this.midValibFlag;
    }

    public final void setMidValibFlag(int i) {
        this.midValibFlag = i;
    }

    @NotNull
    public final GimbalCalState getLeftStickState(@NotNull RcDirectionEnum rcDirectionEnum) {
        Intrinsics.checkNotNullParameter(rcDirectionEnum, "directionEnum");
        switch (WhenMappings.$EnumSwitchMapping$0[rcDirectionEnum.ordinal()]) {
            case 1:
            default:
                return GimbalCalState.Companion.findEnum(this.leftStickStatus & 3);
            case 2:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 12) >> 2);
            case 3:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 48) >> 4);
            case 4:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 192) >> 6);
            case 5:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 768) >> 8);
            case 6:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 3072) >> 10);
            case 7:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 12288) >> 12);
            case 8:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 49152) >> 14);
            case 9:
                return GimbalCalState.Companion.findEnum((this.leftStickStatus & 196608) >> 16);
        }
    }

    @NotNull
    public final GimbalCalState getRightStickState(@NotNull RcDirectionEnum rcDirectionEnum) {
        Intrinsics.checkNotNullParameter(rcDirectionEnum, "directionEnum");
        switch (WhenMappings.$EnumSwitchMapping$0[rcDirectionEnum.ordinal()]) {
            case 1:
            default:
                return GimbalCalState.Companion.findEnum(this.rightStickStatus & 3);
            case 2:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 12) >> 2);
            case 3:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 48) >> 4);
            case 4:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 192) >> 6);
            case 5:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 768) >> 8);
            case 6:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 3072) >> 10);
            case 7:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 12288) >> 12);
            case 8:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 49152) >> 14);
            case 9:
                return GimbalCalState.Companion.findEnum((this.rightStickStatus & 196608) >> 16);
        }
    }

    @NotNull
    public final GimbalCalState getLeftThumbWheelState(@NotNull RcDirectionEnum rcDirectionEnum) {
        Intrinsics.checkNotNullParameter(rcDirectionEnum, "directionEnum");
        int i = WhenMappings.$EnumSwitchMapping$0[rcDirectionEnum.ordinal()];
        return i != 10 ? i != 11 ? GimbalCalState.Companion.findEnum((this.leftThumbWheelStatus & 12) >> 2) : GimbalCalState.Companion.findEnum((this.leftThumbWheelStatus & 48) >> 4) : GimbalCalState.Companion.findEnum(this.leftThumbWheelStatus & 3);
    }

    @NotNull
    public final GimbalCalState getRightThumbWheelState(@NotNull RcDirectionEnum rcDirectionEnum) {
        Intrinsics.checkNotNullParameter(rcDirectionEnum, "directionEnum");
        int i = WhenMappings.$EnumSwitchMapping$0[rcDirectionEnum.ordinal()];
        return i != 10 ? i != 11 ? GimbalCalState.Companion.findEnum((this.rightThumbWheelStatus & 12) >> 2) : GimbalCalState.Companion.findEnum((this.rightThumbWheelStatus & 48) >> 4) : GimbalCalState.Companion.findEnum(this.rightThumbWheelStatus & 3);
    }

    public final int component1() {
        return this.rightStickStatus;
    }

    public final int component2() {
        return this.leftStickStatus;
    }

    public final int component3() {
        return this.rightThumbWheelStatus;
    }

    public final int component4() {
        return this.leftThumbWheelStatus;
    }

    public final int component5() {
        return this.midValibFlag;
    }

    @NotNull
    public final RockerCalibrationStateNtfyBean copy(int i, int i2, int i3, int i4, int i5) {
        return new RockerCalibrationStateNtfyBean(i, i2, i3, i4, i5);
    }

    @NotNull
    public String toString() {
        return "RockerCalibrationStateNtfyBean(rightStickStatus=" + this.rightStickStatus + ", leftStickStatus=" + this.leftStickStatus + ", rightThumbWheelStatus=" + this.rightThumbWheelStatus + ", leftThumbWheelStatus=" + this.leftThumbWheelStatus + ", midValibFlag=" + this.midValibFlag + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.midValibFlag) + r0.a(this.leftThumbWheelStatus, r0.a(this.rightThumbWheelStatus, r0.a(this.leftStickStatus, Integer.hashCode(this.rightStickStatus) * 31, 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RockerCalibrationStateNtfyBean)) {
            return false;
        }
        RockerCalibrationStateNtfyBean rockerCalibrationStateNtfyBean = (RockerCalibrationStateNtfyBean) obj;
        return this.rightStickStatus == rockerCalibrationStateNtfyBean.rightStickStatus && this.leftStickStatus == rockerCalibrationStateNtfyBean.leftStickStatus && this.rightThumbWheelStatus == rockerCalibrationStateNtfyBean.rightThumbWheelStatus && this.leftThumbWheelStatus == rockerCalibrationStateNtfyBean.leftThumbWheelStatus && this.midValibFlag == rockerCalibrationStateNtfyBean.midValibFlag;
    }
}
