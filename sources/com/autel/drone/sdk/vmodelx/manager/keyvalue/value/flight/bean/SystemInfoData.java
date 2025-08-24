package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkModeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneWorkStateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.FlightControlMainModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��<\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J]\u00105\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0006HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001c¨\u0006;"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData;", "", "mainControlVersion", "", "droneSN", "droneType", "", "activeState", "flightMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "droneMainMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;", "droneWorkMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "droneWorkStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;", "(Ljava/lang/String;Ljava/lang/String;IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;)V", "getActiveState", "()I", "setActiveState", "(I)V", "getDroneMainMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;", "setDroneMainMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlMainModeEnum;)V", "getDroneSN", "()Ljava/lang/String;", "setDroneSN", "(Ljava/lang/String;)V", "getDroneType", "setDroneType", "getDroneWorkMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "setDroneWorkMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;)V", "getDroneWorkStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;", "setDroneWorkStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkStateEnum;)V", "getFlightMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "setFlightMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;)V", "getMainControlVersion", "setMainControlVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInfoData.class */
public final class SystemInfoData {

    @Nullable
    private String mainControlVersion;

    @Nullable
    private String droneSN;
    private int droneType;
    private int activeState;

    @NotNull
    private DroneFlightModeEnum flightMode;

    @NotNull
    private FlightControlMainModeEnum droneMainMode;

    @NotNull
    private DroneWorkModeEnum droneWorkMode;

    @NotNull
    private DroneWorkStateEnum droneWorkStatus;

    public SystemInfoData(@Nullable String str, @Nullable String str2, int i, int i2, @NotNull DroneFlightModeEnum droneFlightModeEnum, @NotNull FlightControlMainModeEnum flightControlMainModeEnum, @NotNull DroneWorkModeEnum droneWorkModeEnum, @NotNull DroneWorkStateEnum droneWorkStateEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "droneMainMode");
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "droneWorkMode");
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "droneWorkStatus");
        this.mainControlVersion = str;
        this.droneSN = str2;
        this.droneType = i;
        this.activeState = i2;
        this.flightMode = droneFlightModeEnum;
        this.droneMainMode = flightControlMainModeEnum;
        this.droneWorkMode = droneWorkModeEnum;
        this.droneWorkStatus = droneWorkStateEnum;
    }

    public /* synthetic */ SystemInfoData(String str, String str2, int i, int i2, DroneFlightModeEnum droneFlightModeEnum, FlightControlMainModeEnum flightControlMainModeEnum, DroneWorkModeEnum droneWorkModeEnum, DroneWorkStateEnum droneWorkStateEnum, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? DroneFlightModeEnum.UNKNOWN : droneFlightModeEnum, (i3 & 32) != 0 ? FlightControlMainModeEnum.UNKNOWN : flightControlMainModeEnum, (i3 & 64) != 0 ? DroneWorkModeEnum.UNKNOWN : droneWorkModeEnum, (i3 & 128) != 0 ? DroneWorkStateEnum.UNKNOWN : droneWorkStateEnum);
    }

    public static /* synthetic */ SystemInfoData copy$default(SystemInfoData systemInfoData, String str, String str2, int i, int i2, DroneFlightModeEnum droneFlightModeEnum, FlightControlMainModeEnum flightControlMainModeEnum, DroneWorkModeEnum droneWorkModeEnum, DroneWorkStateEnum droneWorkStateEnum, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = systemInfoData.mainControlVersion;
        }
        if ((i3 & 2) != 0) {
            str2 = systemInfoData.droneSN;
        }
        if ((i3 & 4) != 0) {
            i = systemInfoData.droneType;
        }
        if ((i3 & 8) != 0) {
            i2 = systemInfoData.activeState;
        }
        if ((i3 & 16) != 0) {
            droneFlightModeEnum = systemInfoData.flightMode;
        }
        if ((i3 & 32) != 0) {
            flightControlMainModeEnum = systemInfoData.droneMainMode;
        }
        if ((i3 & 64) != 0) {
            droneWorkModeEnum = systemInfoData.droneWorkMode;
        }
        if ((i3 & 128) != 0) {
            droneWorkStateEnum = systemInfoData.droneWorkStatus;
        }
        return systemInfoData.copy(str, str2, i, i2, droneFlightModeEnum, flightControlMainModeEnum, droneWorkModeEnum, droneWorkStateEnum);
    }

    public SystemInfoData() {
        this(null, null, 0, 0, null, null, null, null, 255, null);
    }

    @Nullable
    public final String getMainControlVersion() {
        return this.mainControlVersion;
    }

    public final void setMainControlVersion(@Nullable String str) {
        this.mainControlVersion = str;
    }

    @Nullable
    public final String getDroneSN() {
        return this.droneSN;
    }

    public final void setDroneSN(@Nullable String str) {
        this.droneSN = str;
    }

    public final int getDroneType() {
        return this.droneType;
    }

    public final void setDroneType(int i) {
        this.droneType = i;
    }

    public final int getActiveState() {
        return this.activeState;
    }

    public final void setActiveState(int i) {
        this.activeState = i;
    }

    @NotNull
    public final DroneFlightModeEnum getFlightMode() {
        return this.flightMode;
    }

    public final void setFlightMode(@NotNull DroneFlightModeEnum droneFlightModeEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "<set-?>");
        this.flightMode = droneFlightModeEnum;
    }

    @NotNull
    public final FlightControlMainModeEnum getDroneMainMode() {
        return this.droneMainMode;
    }

    public final void setDroneMainMode(@NotNull FlightControlMainModeEnum flightControlMainModeEnum) {
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "<set-?>");
        this.droneMainMode = flightControlMainModeEnum;
    }

    @NotNull
    public final DroneWorkModeEnum getDroneWorkMode() {
        return this.droneWorkMode;
    }

    public final void setDroneWorkMode(@NotNull DroneWorkModeEnum droneWorkModeEnum) {
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "<set-?>");
        this.droneWorkMode = droneWorkModeEnum;
    }

    @NotNull
    public final DroneWorkStateEnum getDroneWorkStatus() {
        return this.droneWorkStatus;
    }

    public final void setDroneWorkStatus(@NotNull DroneWorkStateEnum droneWorkStateEnum) {
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "<set-?>");
        this.droneWorkStatus = droneWorkStateEnum;
    }

    @Nullable
    public final String component1() {
        return this.mainControlVersion;
    }

    @Nullable
    public final String component2() {
        return this.droneSN;
    }

    public final int component3() {
        return this.droneType;
    }

    public final int component4() {
        return this.activeState;
    }

    @NotNull
    public final DroneFlightModeEnum component5() {
        return this.flightMode;
    }

    @NotNull
    public final FlightControlMainModeEnum component6() {
        return this.droneMainMode;
    }

    @NotNull
    public final DroneWorkModeEnum component7() {
        return this.droneWorkMode;
    }

    @NotNull
    public final DroneWorkStateEnum component8() {
        return this.droneWorkStatus;
    }

    @NotNull
    public final SystemInfoData copy(@Nullable String str, @Nullable String str2, int i, int i2, @NotNull DroneFlightModeEnum droneFlightModeEnum, @NotNull FlightControlMainModeEnum flightControlMainModeEnum, @NotNull DroneWorkModeEnum droneWorkModeEnum, @NotNull DroneWorkStateEnum droneWorkStateEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        Intrinsics.checkNotNullParameter(flightControlMainModeEnum, "droneMainMode");
        Intrinsics.checkNotNullParameter(droneWorkModeEnum, "droneWorkMode");
        Intrinsics.checkNotNullParameter(droneWorkStateEnum, "droneWorkStatus");
        return new SystemInfoData(str, str2, i, i2, droneFlightModeEnum, flightControlMainModeEnum, droneWorkModeEnum, droneWorkStateEnum);
    }

    @NotNull
    public String toString() {
        return "SystemInfoData(mainControlVersion=" + this.mainControlVersion + ", droneSN=" + this.droneSN + ", droneType=" + this.droneType + ", activeState=" + this.activeState + ", flightMode=" + this.flightMode + ", droneMainMode=" + this.droneMainMode + ", droneWorkMode=" + this.droneWorkMode + ", droneWorkStatus=" + this.droneWorkStatus + ")";
    }

    public int hashCode() {
        String str = this.mainControlVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.droneSN;
        return this.droneWorkStatus.hashCode() + ((this.droneWorkMode.hashCode() + ((this.droneMainMode.hashCode() + ((this.flightMode.hashCode() + r0.a(this.activeState, r0.a(this.droneType, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31)) * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemInfoData)) {
            return false;
        }
        SystemInfoData systemInfoData = (SystemInfoData) obj;
        return Intrinsics.areEqual(this.mainControlVersion, systemInfoData.mainControlVersion) && Intrinsics.areEqual(this.droneSN, systemInfoData.droneSN) && this.droneType == systemInfoData.droneType && this.activeState == systemInfoData.activeState && this.flightMode == systemInfoData.flightMode && this.droneMainMode == systemInfoData.droneMainMode && this.droneWorkMode == systemInfoData.droneWorkMode && this.droneWorkStatus == systemInfoData.droneWorkStatus;
    }
}
