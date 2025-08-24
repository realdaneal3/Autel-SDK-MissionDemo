package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.GPSLevelEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��4\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n��\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u0006\n\u0002\b2\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018�� D2\u00020\u0001:\u0001DBs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003Jw\u0010>\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0013\u0010?\u001a\u00020\u000e2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u0005HÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006E"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean;", "", "remainingFlightTime", "", "batteryRemainingPower", "", "batteryPercentage", "batteryTemperature", "batteryVoltage", "batteryCurrent", "satelliteCount", "gpsLevel", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GPSLevelEnum;", "remoteIdStatus", "", "slamConfidence", "", "gpsStrengthPercentage", "(FIFFFFILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GPSLevelEnum;ZDI)V", "getBatteryCurrent", "()F", "setBatteryCurrent", "(F)V", "getBatteryPercentage", "setBatteryPercentage", "getBatteryRemainingPower", "()I", "setBatteryRemainingPower", "(I)V", "getBatteryTemperature", "setBatteryTemperature", "getBatteryVoltage", "setBatteryVoltage", "getGpsLevel", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GPSLevelEnum;", "setGpsLevel", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/GPSLevelEnum;)V", "getGpsStrengthPercentage", "setGpsStrengthPercentage", "getRemainingFlightTime", "setRemainingFlightTime", "getRemoteIdStatus", "()Z", "setRemoteIdStatus", "(Z)V", "getSatelliteCount", "setSatelliteCount", "getSlamConfidence", "()D", "setSlamConfidence", "(D)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean.class */
public final class DroneSystemStateLFNtfyBean {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int GPS_WEAK = 40;
    public static final int GPS_MIDDLE = 80;
    public static final int GPS_STRONG = 100;
    private float remainingFlightTime;
    private int batteryRemainingPower;
    private float batteryPercentage;
    private float batteryTemperature;
    private float batteryVoltage;
    private float batteryCurrent;
    private int satelliteCount;

    @NotNull
    private GPSLevelEnum gpsLevel;
    private boolean remoteIdStatus;
    private double slamConfidence;
    private int gpsStrengthPercentage;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean$Companion;", "", "()V", "GPS_MIDDLE", "", "GPS_STRONG", "GPS_WEAK", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneSystemStateLFNtfyBean$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DroneSystemStateLFNtfyBean(float f, int i, float f2, float f3, float f4, float f5, int i2, @NotNull GPSLevelEnum gPSLevelEnum, boolean z, double d, int i3) {
        Intrinsics.checkNotNullParameter(gPSLevelEnum, "gpsLevel");
        this.remainingFlightTime = f;
        this.batteryRemainingPower = i;
        this.batteryPercentage = f2;
        this.batteryTemperature = f3;
        this.batteryVoltage = f4;
        this.batteryCurrent = f5;
        this.satelliteCount = i2;
        this.gpsLevel = gPSLevelEnum;
        this.remoteIdStatus = z;
        this.slamConfidence = d;
        this.gpsStrengthPercentage = i3;
    }

    public /* synthetic */ DroneSystemStateLFNtfyBean(float f, int i, float f2, float f3, float f4, float f5, int i2, GPSLevelEnum gPSLevelEnum, boolean z, double d, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0.0f : f, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0.0f : f2, (i4 & 8) != 0 ? 0.0f : f3, (i4 & 16) != 0 ? 0.0f : f4, (i4 & 32) != 0 ? 0.0f : f5, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? GPSLevelEnum.LEVEL_NONE : gPSLevelEnum, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? 0.0d : d, (i4 & 1024) != 0 ? 0 : i3);
    }

    public static /* synthetic */ DroneSystemStateLFNtfyBean copy$default(DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean, float f, int i, float f2, float f3, float f4, float f5, int i2, GPSLevelEnum gPSLevelEnum, boolean z, double d, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = droneSystemStateLFNtfyBean.remainingFlightTime;
        }
        if ((i4 & 2) != 0) {
            i = droneSystemStateLFNtfyBean.batteryRemainingPower;
        }
        if ((i4 & 4) != 0) {
            f2 = droneSystemStateLFNtfyBean.batteryPercentage;
        }
        if ((i4 & 8) != 0) {
            f3 = droneSystemStateLFNtfyBean.batteryTemperature;
        }
        if ((i4 & 16) != 0) {
            f4 = droneSystemStateLFNtfyBean.batteryVoltage;
        }
        if ((i4 & 32) != 0) {
            f5 = droneSystemStateLFNtfyBean.batteryCurrent;
        }
        if ((i4 & 64) != 0) {
            i2 = droneSystemStateLFNtfyBean.satelliteCount;
        }
        if ((i4 & 128) != 0) {
            gPSLevelEnum = droneSystemStateLFNtfyBean.gpsLevel;
        }
        if ((i4 & 256) != 0) {
            z = droneSystemStateLFNtfyBean.remoteIdStatus;
        }
        if ((i4 & 512) != 0) {
            d = droneSystemStateLFNtfyBean.slamConfidence;
        }
        if ((i4 & 1024) != 0) {
            i3 = droneSystemStateLFNtfyBean.gpsStrengthPercentage;
        }
        return droneSystemStateLFNtfyBean.copy(f, i, f2, f3, f4, f5, i2, gPSLevelEnum, z, d, i3);
    }

    public DroneSystemStateLFNtfyBean() {
        this(0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, false, 0.0d, 0, 2047, null);
    }

    public final float getRemainingFlightTime() {
        return this.remainingFlightTime;
    }

    public final void setRemainingFlightTime(float f) {
        this.remainingFlightTime = f;
    }

    public final int getBatteryRemainingPower() {
        return this.batteryRemainingPower;
    }

    public final void setBatteryRemainingPower(int i) {
        this.batteryRemainingPower = i;
    }

    public final float getBatteryPercentage() {
        return this.batteryPercentage;
    }

    public final void setBatteryPercentage(float f) {
        this.batteryPercentage = f;
    }

    public final float getBatteryTemperature() {
        return this.batteryTemperature;
    }

    public final void setBatteryTemperature(float f) {
        this.batteryTemperature = f;
    }

    public final float getBatteryVoltage() {
        return this.batteryVoltage;
    }

    public final void setBatteryVoltage(float f) {
        this.batteryVoltage = f;
    }

    public final float getBatteryCurrent() {
        return this.batteryCurrent;
    }

    public final void setBatteryCurrent(float f) {
        this.batteryCurrent = f;
    }

    public final int getSatelliteCount() {
        return this.satelliteCount;
    }

    public final void setSatelliteCount(int i) {
        this.satelliteCount = i;
    }

    @NotNull
    public final GPSLevelEnum getGpsLevel() {
        return this.gpsLevel;
    }

    public final void setGpsLevel(@NotNull GPSLevelEnum gPSLevelEnum) {
        Intrinsics.checkNotNullParameter(gPSLevelEnum, "<set-?>");
        this.gpsLevel = gPSLevelEnum;
    }

    public final boolean getRemoteIdStatus() {
        return this.remoteIdStatus;
    }

    public final void setRemoteIdStatus(boolean z) {
        this.remoteIdStatus = z;
    }

    public final double getSlamConfidence() {
        return this.slamConfidence;
    }

    public final void setSlamConfidence(double d) {
        this.slamConfidence = d;
    }

    public final int getGpsStrengthPercentage() {
        return this.gpsStrengthPercentage;
    }

    public final void setGpsStrengthPercentage(int i) {
        this.gpsStrengthPercentage = i;
    }

    public final float component1() {
        return this.remainingFlightTime;
    }

    public final int component2() {
        return this.batteryRemainingPower;
    }

    public final float component3() {
        return this.batteryPercentage;
    }

    public final float component4() {
        return this.batteryTemperature;
    }

    public final float component5() {
        return this.batteryVoltage;
    }

    public final float component6() {
        return this.batteryCurrent;
    }

    public final int component7() {
        return this.satelliteCount;
    }

    @NotNull
    public final GPSLevelEnum component8() {
        return this.gpsLevel;
    }

    public final boolean component9() {
        return this.remoteIdStatus;
    }

    public final double component10() {
        return this.slamConfidence;
    }

    public final int component11() {
        return this.gpsStrengthPercentage;
    }

    @NotNull
    public final DroneSystemStateLFNtfyBean copy(float f, int i, float f2, float f3, float f4, float f5, int i2, @NotNull GPSLevelEnum gPSLevelEnum, boolean z, double d, int i3) {
        Intrinsics.checkNotNullParameter(gPSLevelEnum, "gpsLevel");
        return new DroneSystemStateLFNtfyBean(f, i, f2, f3, f4, f5, i2, gPSLevelEnum, z, d, i3);
    }

    @NotNull
    public String toString() {
        float f = this.remainingFlightTime;
        int i = this.batteryRemainingPower;
        float f2 = this.batteryPercentage;
        float f3 = this.batteryTemperature;
        float f4 = this.batteryVoltage;
        float f5 = this.batteryCurrent;
        int i2 = this.satelliteCount;
        GPSLevelEnum gPSLevelEnum = this.gpsLevel;
        boolean z = this.remoteIdStatus;
        double d = this.slamConfidence;
        int i3 = this.gpsStrengthPercentage;
        return "DroneSystemStateLFNtfyBean(remainingFlightTime=" + f + ", batteryRemainingPower=" + i + ", batteryPercentage=" + f2 + ", batteryTemperature=" + f3 + ", batteryVoltage=" + f4 + ", batteryCurrent=" + f5 + ", satelliteCount=" + i2 + ", gpsLevel=" + gPSLevelEnum + ", remoteIdStatus=" + z + ", slamConfidence=" + d + ", gpsStrengthPercentage=" + f + ")";
    }

    public int hashCode() {
        int iHashCode = (this.gpsLevel.hashCode() + r0.a(this.satelliteCount, y.a(this.batteryCurrent, y.a(this.batteryVoltage, y.a(this.batteryTemperature, y.a(this.batteryPercentage, r0.a(this.batteryRemainingPower, Float.hashCode(this.remainingFlightTime) * 31, 31), 31), 31), 31), 31), 31)) * 31;
        boolean z = this.remoteIdStatus;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        return Integer.hashCode(this.gpsStrengthPercentage) + t.a(this.slamConfidence, (iHashCode + i) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneSystemStateLFNtfyBean)) {
            return false;
        }
        DroneSystemStateLFNtfyBean droneSystemStateLFNtfyBean = (DroneSystemStateLFNtfyBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.remainingFlightTime), Float.valueOf(droneSystemStateLFNtfyBean.remainingFlightTime)) && this.batteryRemainingPower == droneSystemStateLFNtfyBean.batteryRemainingPower && Intrinsics.areEqual(Float.valueOf(this.batteryPercentage), Float.valueOf(droneSystemStateLFNtfyBean.batteryPercentage)) && Intrinsics.areEqual(Float.valueOf(this.batteryTemperature), Float.valueOf(droneSystemStateLFNtfyBean.batteryTemperature)) && Intrinsics.areEqual(Float.valueOf(this.batteryVoltage), Float.valueOf(droneSystemStateLFNtfyBean.batteryVoltage)) && Intrinsics.areEqual(Float.valueOf(this.batteryCurrent), Float.valueOf(droneSystemStateLFNtfyBean.batteryCurrent)) && this.satelliteCount == droneSystemStateLFNtfyBean.satelliteCount && this.gpsLevel == droneSystemStateLFNtfyBean.gpsLevel && this.remoteIdStatus == droneSystemStateLFNtfyBean.remoteIdStatus && Intrinsics.areEqual(Double.valueOf(this.slamConfidence), Double.valueOf(droneSystemStateLFNtfyBean.slamConfidence)) && this.gpsStrengthPercentage == droneSystemStateLFNtfyBean.gpsStrengthPercentage;
    }
}
