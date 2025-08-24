package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums.GimbalMotorStatus;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums.GimbalWorkModeEnum;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b3\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0002\u0010\u0015J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0013HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\u0095\u0001\u0010B\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001J\u0013\u0010C\u001a\u00020\u00032\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0013HÖ\u0001J\t\u0010F\u001a\u00020GHÖ\u0001R\u001a\u0010\u0014\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0002\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u001c\"\u0004\b\u001f\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\u001c\"\u0004\b#\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b%\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006H"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean;", "", "isAttitudeValid", "", "workMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalWorkModeEnum;", "isCalibrating", "motorStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalMotorStatus;", "isRollReachMax", "isOverheat", "isIMUNeedCalibrate", "rotateAngle", "", "rotateAngleRange", "isHardwareFail", "isSleepForNoAttitude", "isSleepForRollReachMax", "gimbalCalibrateStatus", "", "gimbalCalibratePercent", "(ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalWorkModeEnum;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalMotorStatus;ZZZFFZZZII)V", "getGimbalCalibratePercent", "()I", "setGimbalCalibratePercent", "(I)V", "getGimbalCalibrateStatus", "setGimbalCalibrateStatus", "()Z", "setAttitudeValid", "(Z)V", "setCalibrating", "setHardwareFail", "setIMUNeedCalibrate", "setOverheat", "setRollReachMax", "setSleepForNoAttitude", "setSleepForRollReachMax", "getMotorStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalMotorStatus;", "setMotorStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalMotorStatus;)V", "getRotateAngle", "()F", "setRotateAngle", "(F)V", "getRotateAngleRange", "setRotateAngleRange", "getWorkMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalWorkModeEnum;", "setWorkMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalWorkModeEnum;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/bean/DroneGimbalStateBean.class */
public final class DroneGimbalStateBean {
    private boolean isAttitudeValid;

    @NotNull
    private GimbalWorkModeEnum workMode;
    private boolean isCalibrating;

    @NotNull
    private GimbalMotorStatus motorStatus;
    private boolean isRollReachMax;
    private boolean isOverheat;
    private boolean isIMUNeedCalibrate;
    private float rotateAngle;
    private float rotateAngleRange;
    private boolean isHardwareFail;
    private boolean isSleepForNoAttitude;
    private boolean isSleepForRollReachMax;
    private int gimbalCalibrateStatus;
    private int gimbalCalibratePercent;

    public DroneGimbalStateBean(boolean z, @NotNull GimbalWorkModeEnum gimbalWorkModeEnum, boolean z2, @NotNull GimbalMotorStatus gimbalMotorStatus, boolean z3, boolean z4, boolean z5, float f, float f2, boolean z6, boolean z7, boolean z8, int i, int i2) {
        Intrinsics.checkNotNullParameter(gimbalWorkModeEnum, "workMode");
        Intrinsics.checkNotNullParameter(gimbalMotorStatus, "motorStatus");
        this.isAttitudeValid = z;
        this.workMode = gimbalWorkModeEnum;
        this.isCalibrating = z2;
        this.motorStatus = gimbalMotorStatus;
        this.isRollReachMax = z3;
        this.isOverheat = z4;
        this.isIMUNeedCalibrate = z5;
        this.rotateAngle = f;
        this.rotateAngleRange = f2;
        this.isHardwareFail = z6;
        this.isSleepForNoAttitude = z7;
        this.isSleepForRollReachMax = z8;
        this.gimbalCalibrateStatus = i;
        this.gimbalCalibratePercent = i2;
    }

    public /* synthetic */ DroneGimbalStateBean(boolean z, GimbalWorkModeEnum gimbalWorkModeEnum, boolean z2, GimbalMotorStatus gimbalMotorStatus, boolean z3, boolean z4, boolean z5, float f, float f2, boolean z6, boolean z7, boolean z8, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? GimbalWorkModeEnum.UNKNOWN : gimbalWorkModeEnum, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? GimbalMotorStatus.NONE : gimbalMotorStatus, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? false : z4, (i3 & 64) != 0 ? false : z5, (i3 & 128) != 0 ? 0.0f : f, (i3 & 256) != 0 ? 0.0f : f2, (i3 & 512) != 0 ? false : z6, (i3 & 1024) != 0 ? false : z7, (i3 & 2048) != 0 ? false : z8, (i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i, (i3 & 8192) != 0 ? 0 : i2);
    }

    public static /* synthetic */ DroneGimbalStateBean copy$default(DroneGimbalStateBean droneGimbalStateBean, boolean z, GimbalWorkModeEnum gimbalWorkModeEnum, boolean z2, GimbalMotorStatus gimbalMotorStatus, boolean z3, boolean z4, boolean z5, float f, float f2, boolean z6, boolean z7, boolean z8, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = droneGimbalStateBean.isAttitudeValid;
        }
        if ((i3 & 2) != 0) {
            gimbalWorkModeEnum = droneGimbalStateBean.workMode;
        }
        if ((i3 & 4) != 0) {
            z2 = droneGimbalStateBean.isCalibrating;
        }
        if ((i3 & 8) != 0) {
            gimbalMotorStatus = droneGimbalStateBean.motorStatus;
        }
        if ((i3 & 16) != 0) {
            z3 = droneGimbalStateBean.isRollReachMax;
        }
        if ((i3 & 32) != 0) {
            z4 = droneGimbalStateBean.isOverheat;
        }
        if ((i3 & 64) != 0) {
            z5 = droneGimbalStateBean.isIMUNeedCalibrate;
        }
        if ((i3 & 128) != 0) {
            f = droneGimbalStateBean.rotateAngle;
        }
        if ((i3 & 256) != 0) {
            f2 = droneGimbalStateBean.rotateAngleRange;
        }
        if ((i3 & 512) != 0) {
            z6 = droneGimbalStateBean.isHardwareFail;
        }
        if ((i3 & 1024) != 0) {
            z7 = droneGimbalStateBean.isSleepForNoAttitude;
        }
        if ((i3 & 2048) != 0) {
            z8 = droneGimbalStateBean.isSleepForRollReachMax;
        }
        if ((i3 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i = droneGimbalStateBean.gimbalCalibrateStatus;
        }
        if ((i3 & 8192) != 0) {
            i2 = droneGimbalStateBean.gimbalCalibratePercent;
        }
        return droneGimbalStateBean.copy(z, gimbalWorkModeEnum, z2, gimbalMotorStatus, z3, z4, z5, f, f2, z6, z7, z8, i, i2);
    }

    public DroneGimbalStateBean() {
        this(false, null, false, null, false, false, false, 0.0f, 0.0f, false, false, false, 0, 0, 16383, null);
    }

    public final boolean isAttitudeValid() {
        return this.isAttitudeValid;
    }

    public final void setAttitudeValid(boolean z) {
        this.isAttitudeValid = z;
    }

    @NotNull
    public final GimbalWorkModeEnum getWorkMode() {
        return this.workMode;
    }

    public final void setWorkMode(@NotNull GimbalWorkModeEnum gimbalWorkModeEnum) {
        Intrinsics.checkNotNullParameter(gimbalWorkModeEnum, "<set-?>");
        this.workMode = gimbalWorkModeEnum;
    }

    public final boolean isCalibrating() {
        return this.isCalibrating;
    }

    public final void setCalibrating(boolean z) {
        this.isCalibrating = z;
    }

    @NotNull
    public final GimbalMotorStatus getMotorStatus() {
        return this.motorStatus;
    }

    public final void setMotorStatus(@NotNull GimbalMotorStatus gimbalMotorStatus) {
        Intrinsics.checkNotNullParameter(gimbalMotorStatus, "<set-?>");
        this.motorStatus = gimbalMotorStatus;
    }

    public final boolean isRollReachMax() {
        return this.isRollReachMax;
    }

    public final void setRollReachMax(boolean z) {
        this.isRollReachMax = z;
    }

    public final boolean isOverheat() {
        return this.isOverheat;
    }

    public final void setOverheat(boolean z) {
        this.isOverheat = z;
    }

    public final boolean isIMUNeedCalibrate() {
        return this.isIMUNeedCalibrate;
    }

    public final void setIMUNeedCalibrate(boolean z) {
        this.isIMUNeedCalibrate = z;
    }

    public final float getRotateAngle() {
        return this.rotateAngle;
    }

    public final void setRotateAngle(float f) {
        this.rotateAngle = f;
    }

    public final float getRotateAngleRange() {
        return this.rotateAngleRange;
    }

    public final void setRotateAngleRange(float f) {
        this.rotateAngleRange = f;
    }

    public final boolean isHardwareFail() {
        return this.isHardwareFail;
    }

    public final void setHardwareFail(boolean z) {
        this.isHardwareFail = z;
    }

    public final boolean isSleepForNoAttitude() {
        return this.isSleepForNoAttitude;
    }

    public final void setSleepForNoAttitude(boolean z) {
        this.isSleepForNoAttitude = z;
    }

    public final boolean isSleepForRollReachMax() {
        return this.isSleepForRollReachMax;
    }

    public final void setSleepForRollReachMax(boolean z) {
        this.isSleepForRollReachMax = z;
    }

    public final int getGimbalCalibrateStatus() {
        return this.gimbalCalibrateStatus;
    }

    public final void setGimbalCalibrateStatus(int i) {
        this.gimbalCalibrateStatus = i;
    }

    public final int getGimbalCalibratePercent() {
        return this.gimbalCalibratePercent;
    }

    public final void setGimbalCalibratePercent(int i) {
        this.gimbalCalibratePercent = i;
    }

    public final boolean component1() {
        return this.isAttitudeValid;
    }

    @NotNull
    public final GimbalWorkModeEnum component2() {
        return this.workMode;
    }

    public final boolean component3() {
        return this.isCalibrating;
    }

    @NotNull
    public final GimbalMotorStatus component4() {
        return this.motorStatus;
    }

    public final boolean component5() {
        return this.isRollReachMax;
    }

    public final boolean component6() {
        return this.isOverheat;
    }

    public final boolean component7() {
        return this.isIMUNeedCalibrate;
    }

    public final float component8() {
        return this.rotateAngle;
    }

    public final float component9() {
        return this.rotateAngleRange;
    }

    public final boolean component10() {
        return this.isHardwareFail;
    }

    public final boolean component11() {
        return this.isSleepForNoAttitude;
    }

    public final boolean component12() {
        return this.isSleepForRollReachMax;
    }

    public final int component13() {
        return this.gimbalCalibrateStatus;
    }

    public final int component14() {
        return this.gimbalCalibratePercent;
    }

    @NotNull
    public final DroneGimbalStateBean copy(boolean z, @NotNull GimbalWorkModeEnum gimbalWorkModeEnum, boolean z2, @NotNull GimbalMotorStatus gimbalMotorStatus, boolean z3, boolean z4, boolean z5, float f, float f2, boolean z6, boolean z7, boolean z8, int i, int i2) {
        Intrinsics.checkNotNullParameter(gimbalWorkModeEnum, "workMode");
        Intrinsics.checkNotNullParameter(gimbalMotorStatus, "motorStatus");
        return new DroneGimbalStateBean(z, gimbalWorkModeEnum, z2, gimbalMotorStatus, z3, z4, z5, f, f2, z6, z7, z8, i, i2);
    }

    @NotNull
    public String toString() {
        return "DroneGimbalStateBean(isAttitudeValid=" + this.isAttitudeValid + ", workMode=" + this.workMode + ", isCalibrating=" + this.isCalibrating + ", motorStatus=" + this.motorStatus + ", isRollReachMax=" + this.isRollReachMax + ", isOverheat=" + this.isOverheat + ", isIMUNeedCalibrate=" + this.isIMUNeedCalibrate + ", rotateAngle=" + this.rotateAngle + ", rotateAngleRange=" + this.rotateAngleRange + ", isHardwareFail=" + this.isHardwareFail + ", isSleepForNoAttitude=" + this.isSleepForNoAttitude + ", isSleepForRollReachMax=" + this.isSleepForRollReachMax + ", gimbalCalibrateStatus=" + this.gimbalCalibrateStatus + ", gimbalCalibratePercent=" + this.gimbalCalibratePercent + ")";
    }

    public int hashCode() {
        boolean z = this.isAttitudeValid;
        boolean z2 = z;
        if (z) {
            z2 = true;
        }
        int iHashCode = (this.workMode.hashCode() + ((z2 ? 1 : 0) * 31)) * 31;
        boolean z3 = this.isCalibrating;
        int i = z3 ? 1 : 0;
        if (z3) {
            i = 1;
        }
        int iHashCode2 = (this.motorStatus.hashCode() + ((iHashCode + i) * 31)) * 31;
        boolean z4 = this.isRollReachMax;
        int i2 = z4 ? 1 : 0;
        if (z4) {
            i2 = 1;
        }
        int i3 = (iHashCode2 + i2) * 31;
        boolean z5 = this.isOverheat;
        int i4 = z5 ? 1 : 0;
        if (z5) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z6 = this.isIMUNeedCalibrate;
        int i6 = z6 ? 1 : 0;
        if (z6) {
            i6 = 1;
        }
        int iA = y.a(this.rotateAngleRange, y.a(this.rotateAngle, (i5 + i6) * 31, 31), 31);
        boolean z7 = this.isHardwareFail;
        int i7 = z7 ? 1 : 0;
        if (z7) {
            i7 = 1;
        }
        int i8 = (iA + i7) * 31;
        boolean z8 = this.isSleepForNoAttitude;
        int i9 = z8 ? 1 : 0;
        if (z8) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z9 = this.isSleepForRollReachMax;
        int i11 = z9 ? 1 : 0;
        if (z9) {
            i11 = 1;
        }
        return Integer.hashCode(this.gimbalCalibratePercent) + r0.a(this.gimbalCalibrateStatus, (i10 + i11) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneGimbalStateBean)) {
            return false;
        }
        DroneGimbalStateBean droneGimbalStateBean = (DroneGimbalStateBean) obj;
        return this.isAttitudeValid == droneGimbalStateBean.isAttitudeValid && this.workMode == droneGimbalStateBean.workMode && this.isCalibrating == droneGimbalStateBean.isCalibrating && this.motorStatus == droneGimbalStateBean.motorStatus && this.isRollReachMax == droneGimbalStateBean.isRollReachMax && this.isOverheat == droneGimbalStateBean.isOverheat && this.isIMUNeedCalibrate == droneGimbalStateBean.isIMUNeedCalibrate && Intrinsics.areEqual(Float.valueOf(this.rotateAngle), Float.valueOf(droneGimbalStateBean.rotateAngle)) && Intrinsics.areEqual(Float.valueOf(this.rotateAngleRange), Float.valueOf(droneGimbalStateBean.rotateAngleRange)) && this.isHardwareFail == droneGimbalStateBean.isHardwareFail && this.isSleepForNoAttitude == droneGimbalStateBean.isSleepForNoAttitude && this.isSleepForRollReachMax == droneGimbalStateBean.isSleepForRollReachMax && this.gimbalCalibrateStatus == droneGimbalStateBean.gimbalCalibrateStatus && this.gimbalCalibratePercent == droneGimbalStateBean.gimbalCalibratePercent;
    }
}
