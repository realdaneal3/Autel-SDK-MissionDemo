package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneLostActionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.GearLevelEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��4\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b4\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\nHÆ\u0003J\t\u0010:\u001a\u00020\nHÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003Jw\u0010>\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010?\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u000eHÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u0010\u0014\"\u0004\b2\u0010\u0016¨\u0006D"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneCommonParamSetBean;", "", "supportRTK", "", "beginMode", "gearLevel", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;", "lostAction", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneLostActionEnum;", "maxHeight", "", "maxRange", "backHeight", "batLowWarningValue", "", "batSeriousWarningValue", "attiAllowFly", "magErrorAllowFly", "(ZZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneLostActionEnum;FFFIIZZ)V", "getAttiAllowFly", "()Z", "setAttiAllowFly", "(Z)V", "getBackHeight", "()F", "setBackHeight", "(F)V", "getBatLowWarningValue", "()I", "setBatLowWarningValue", "(I)V", "getBatSeriousWarningValue", "setBatSeriousWarningValue", "getBeginMode", "setBeginMode", "getGearLevel", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;", "setGearLevel", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GearLevelEnum;)V", "getLostAction", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneLostActionEnum;", "setLostAction", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneLostActionEnum;)V", "getMagErrorAllowFly", "setMagErrorAllowFly", "getMaxHeight", "setMaxHeight", "getMaxRange", "setMaxRange", "getSupportRTK", "setSupportRTK", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneCommonParamSetBean.class */
public final class DroneCommonParamSetBean {
    private boolean supportRTK;
    private boolean beginMode;

    @NotNull
    private GearLevelEnum gearLevel;

    @NotNull
    private DroneLostActionEnum lostAction;
    private float maxHeight;
    private float maxRange;
    private float backHeight;
    private int batLowWarningValue;
    private int batSeriousWarningValue;
    private boolean attiAllowFly;
    private boolean magErrorAllowFly;

    public DroneCommonParamSetBean(boolean z, boolean z2, @NotNull GearLevelEnum gearLevelEnum, @NotNull DroneLostActionEnum droneLostActionEnum, float f, float f2, float f3, int i, int i2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "gearLevel");
        Intrinsics.checkNotNullParameter(droneLostActionEnum, "lostAction");
        this.supportRTK = z;
        this.beginMode = z2;
        this.gearLevel = gearLevelEnum;
        this.lostAction = droneLostActionEnum;
        this.maxHeight = f;
        this.maxRange = f2;
        this.backHeight = f3;
        this.batLowWarningValue = i;
        this.batSeriousWarningValue = i2;
        this.attiAllowFly = z3;
        this.magErrorAllowFly = z4;
    }

    public /* synthetic */ DroneCommonParamSetBean(boolean z, boolean z2, GearLevelEnum gearLevelEnum, DroneLostActionEnum droneLostActionEnum, float f, float f2, float f3, int i, int i2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? GearLevelEnum.UNKNOWN : gearLevelEnum, (i3 & 8) != 0 ? DroneLostActionEnum.UNKNOWN : droneLostActionEnum, (i3 & 16) != 0 ? 0.0f : f, (i3 & 32) != 0 ? 0.0f : f2, (i3 & 64) != 0 ? 0.0f : f3, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? false : z3, (i3 & 1024) != 0 ? false : z4);
    }

    public static /* synthetic */ DroneCommonParamSetBean copy$default(DroneCommonParamSetBean droneCommonParamSetBean, boolean z, boolean z2, GearLevelEnum gearLevelEnum, DroneLostActionEnum droneLostActionEnum, float f, float f2, float f3, int i, int i2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = droneCommonParamSetBean.supportRTK;
        }
        if ((i3 & 2) != 0) {
            z2 = droneCommonParamSetBean.beginMode;
        }
        if ((i3 & 4) != 0) {
            gearLevelEnum = droneCommonParamSetBean.gearLevel;
        }
        if ((i3 & 8) != 0) {
            droneLostActionEnum = droneCommonParamSetBean.lostAction;
        }
        if ((i3 & 16) != 0) {
            f = droneCommonParamSetBean.maxHeight;
        }
        if ((i3 & 32) != 0) {
            f2 = droneCommonParamSetBean.maxRange;
        }
        if ((i3 & 64) != 0) {
            f3 = droneCommonParamSetBean.backHeight;
        }
        if ((i3 & 128) != 0) {
            i = droneCommonParamSetBean.batLowWarningValue;
        }
        if ((i3 & 256) != 0) {
            i2 = droneCommonParamSetBean.batSeriousWarningValue;
        }
        if ((i3 & 512) != 0) {
            z3 = droneCommonParamSetBean.attiAllowFly;
        }
        if ((i3 & 1024) != 0) {
            z4 = droneCommonParamSetBean.magErrorAllowFly;
        }
        return droneCommonParamSetBean.copy(z, z2, gearLevelEnum, droneLostActionEnum, f, f2, f3, i, i2, z3, z4);
    }

    public DroneCommonParamSetBean() {
        this(false, false, null, null, 0.0f, 0.0f, 0.0f, 0, 0, false, false, 2047, null);
    }

    public final boolean getSupportRTK() {
        return this.supportRTK;
    }

    public final void setSupportRTK(boolean z) {
        this.supportRTK = z;
    }

    public final boolean getBeginMode() {
        return this.beginMode;
    }

    public final void setBeginMode(boolean z) {
        this.beginMode = z;
    }

    @NotNull
    public final GearLevelEnum getGearLevel() {
        return this.gearLevel;
    }

    public final void setGearLevel(@NotNull GearLevelEnum gearLevelEnum) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "<set-?>");
        this.gearLevel = gearLevelEnum;
    }

    @NotNull
    public final DroneLostActionEnum getLostAction() {
        return this.lostAction;
    }

    public final void setLostAction(@NotNull DroneLostActionEnum droneLostActionEnum) {
        Intrinsics.checkNotNullParameter(droneLostActionEnum, "<set-?>");
        this.lostAction = droneLostActionEnum;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final void setMaxHeight(float f) {
        this.maxHeight = f;
    }

    public final float getMaxRange() {
        return this.maxRange;
    }

    public final void setMaxRange(float f) {
        this.maxRange = f;
    }

    public final float getBackHeight() {
        return this.backHeight;
    }

    public final void setBackHeight(float f) {
        this.backHeight = f;
    }

    public final int getBatLowWarningValue() {
        return this.batLowWarningValue;
    }

    public final void setBatLowWarningValue(int i) {
        this.batLowWarningValue = i;
    }

    public final int getBatSeriousWarningValue() {
        return this.batSeriousWarningValue;
    }

    public final void setBatSeriousWarningValue(int i) {
        this.batSeriousWarningValue = i;
    }

    public final boolean getAttiAllowFly() {
        return this.attiAllowFly;
    }

    public final void setAttiAllowFly(boolean z) {
        this.attiAllowFly = z;
    }

    public final boolean getMagErrorAllowFly() {
        return this.magErrorAllowFly;
    }

    public final void setMagErrorAllowFly(boolean z) {
        this.magErrorAllowFly = z;
    }

    public final boolean component1() {
        return this.supportRTK;
    }

    public final boolean component2() {
        return this.beginMode;
    }

    @NotNull
    public final GearLevelEnum component3() {
        return this.gearLevel;
    }

    @NotNull
    public final DroneLostActionEnum component4() {
        return this.lostAction;
    }

    public final float component5() {
        return this.maxHeight;
    }

    public final float component6() {
        return this.maxRange;
    }

    public final float component7() {
        return this.backHeight;
    }

    public final int component8() {
        return this.batLowWarningValue;
    }

    public final int component9() {
        return this.batSeriousWarningValue;
    }

    public final boolean component10() {
        return this.attiAllowFly;
    }

    public final boolean component11() {
        return this.magErrorAllowFly;
    }

    @NotNull
    public final DroneCommonParamSetBean copy(boolean z, boolean z2, @NotNull GearLevelEnum gearLevelEnum, @NotNull DroneLostActionEnum droneLostActionEnum, float f, float f2, float f3, int i, int i2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(gearLevelEnum, "gearLevel");
        Intrinsics.checkNotNullParameter(droneLostActionEnum, "lostAction");
        return new DroneCommonParamSetBean(z, z2, gearLevelEnum, droneLostActionEnum, f, f2, f3, i, i2, z3, z4);
    }

    @NotNull
    public String toString() {
        return "DroneCommonParamSetBean(supportRTK=" + this.supportRTK + ", beginMode=" + this.beginMode + ", gearLevel=" + this.gearLevel + ", lostAction=" + this.lostAction + ", maxHeight=" + this.maxHeight + ", maxRange=" + this.maxRange + ", backHeight=" + this.backHeight + ", batLowWarningValue=" + this.batLowWarningValue + ", batSeriousWarningValue=" + this.batSeriousWarningValue + ", attiAllowFly=" + this.attiAllowFly + ", magErrorAllowFly=" + this.magErrorAllowFly + ")";
    }

    public int hashCode() {
        boolean z = this.supportRTK;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        int i = (z2 ? 1 : 0) * 31;
        boolean z3 = this.beginMode;
        int i2 = z3 ? 1 : 0;
        if (z3) {
            i2 = 1;
        }
        int iHashCode = this.gearLevel.hashCode();
        int iA = r0.a(this.batSeriousWarningValue, r0.a(this.batLowWarningValue, y.a(this.backHeight, y.a(this.maxRange, y.a(this.maxHeight, (this.lostAction.hashCode() + ((iHashCode + ((i + i2) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
        boolean z4 = this.attiAllowFly;
        int i3 = z4 ? 1 : 0;
        if (z4) {
            i3 = 1;
        }
        int i4 = (iA + i3) * 31;
        boolean z5 = this.magErrorAllowFly;
        int i5 = z5 ? 1 : 0;
        if (z5) {
            i5 = 1;
        }
        return i4 + i5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneCommonParamSetBean)) {
            return false;
        }
        DroneCommonParamSetBean droneCommonParamSetBean = (DroneCommonParamSetBean) obj;
        return this.supportRTK == droneCommonParamSetBean.supportRTK && this.beginMode == droneCommonParamSetBean.beginMode && this.gearLevel == droneCommonParamSetBean.gearLevel && this.lostAction == droneCommonParamSetBean.lostAction && Intrinsics.areEqual(Float.valueOf(this.maxHeight), Float.valueOf(droneCommonParamSetBean.maxHeight)) && Intrinsics.areEqual(Float.valueOf(this.maxRange), Float.valueOf(droneCommonParamSetBean.maxRange)) && Intrinsics.areEqual(Float.valueOf(this.backHeight), Float.valueOf(droneCommonParamSetBean.backHeight)) && this.batLowWarningValue == droneCommonParamSetBean.batLowWarningValue && this.batSeriousWarningValue == droneCommonParamSetBean.batSeriousWarningValue && this.attiAllowFly == droneCommonParamSetBean.attiAllowFly && this.magErrorAllowFly == droneCommonParamSetBean.magErrorAllowFly;
    }
}
