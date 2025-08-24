package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u001a\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;", "", "communicationFail", "", "batPosState", "batPowerState", "batChargingSta", "Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryEnum;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryEnum;)V", "getBatChargingSta", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryEnum;", "setBatChargingSta", "(Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryEnum;)V", "getBatPosState", "()Ljava/lang/Boolean;", "setBatPosState", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBatPowerState", "setBatPowerState", "getCommunicationFail", "setCommunicationFail", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryEnum;)Lcom/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo;", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/BatteryStatusInfo.class */
public final class BatteryStatusInfo {

    @Nullable
    private Boolean communicationFail;

    @Nullable
    private Boolean batPosState;

    @Nullable
    private Boolean batPowerState;

    @Nullable
    private BatteryEnum batChargingSta;

    public BatteryStatusInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable BatteryEnum batteryEnum) {
        this.communicationFail = bool;
        this.batPosState = bool2;
        this.batPowerState = bool3;
        this.batChargingSta = batteryEnum;
    }

    public /* synthetic */ BatteryStatusInfo(Boolean bool, Boolean bool2, Boolean bool3, BatteryEnum batteryEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.FALSE : bool3, (i & 8) != 0 ? null : batteryEnum);
    }

    public static /* synthetic */ BatteryStatusInfo copy$default(BatteryStatusInfo batteryStatusInfo, Boolean bool, Boolean bool2, Boolean bool3, BatteryEnum batteryEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = batteryStatusInfo.communicationFail;
        }
        if ((i & 2) != 0) {
            bool2 = batteryStatusInfo.batPosState;
        }
        if ((i & 4) != 0) {
            bool3 = batteryStatusInfo.batPowerState;
        }
        if ((i & 8) != 0) {
            batteryEnum = batteryStatusInfo.batChargingSta;
        }
        return batteryStatusInfo.copy(bool, bool2, bool3, batteryEnum);
    }

    public BatteryStatusInfo() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final Boolean getCommunicationFail() {
        return this.communicationFail;
    }

    public final void setCommunicationFail(@Nullable Boolean bool) {
        this.communicationFail = bool;
    }

    @Nullable
    public final Boolean getBatPosState() {
        return this.batPosState;
    }

    public final void setBatPosState(@Nullable Boolean bool) {
        this.batPosState = bool;
    }

    @Nullable
    public final Boolean getBatPowerState() {
        return this.batPowerState;
    }

    public final void setBatPowerState(@Nullable Boolean bool) {
        this.batPowerState = bool;
    }

    @Nullable
    public final BatteryEnum getBatChargingSta() {
        return this.batChargingSta;
    }

    public final void setBatChargingSta(@Nullable BatteryEnum batteryEnum) {
        this.batChargingSta = batteryEnum;
    }

    @Nullable
    public final Boolean component1() {
        return this.communicationFail;
    }

    @Nullable
    public final Boolean component2() {
        return this.batPosState;
    }

    @Nullable
    public final Boolean component3() {
        return this.batPowerState;
    }

    @Nullable
    public final BatteryEnum component4() {
        return this.batChargingSta;
    }

    @NotNull
    public final BatteryStatusInfo copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable BatteryEnum batteryEnum) {
        return new BatteryStatusInfo(bool, bool2, bool3, batteryEnum);
    }

    @NotNull
    public String toString() {
        return "BatteryStatusInfo(communicationFail=" + this.communicationFail + ", batPosState=" + this.batPosState + ", batPowerState=" + this.batPowerState + ", batChargingSta=" + this.batChargingSta + ")";
    }

    public int hashCode() {
        Boolean bool = this.communicationFail;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.batPosState;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.batPowerState;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        BatteryEnum batteryEnum = this.batChargingSta;
        return iHashCode3 + (batteryEnum == null ? 0 : batteryEnum.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryStatusInfo)) {
            return false;
        }
        BatteryStatusInfo batteryStatusInfo = (BatteryStatusInfo) obj;
        return Intrinsics.areEqual(this.communicationFail, batteryStatusInfo.communicationFail) && Intrinsics.areEqual(this.batPosState, batteryStatusInfo.batPosState) && Intrinsics.areEqual(this.batPowerState, batteryStatusInfo.batPowerState) && this.batChargingSta == batteryStatusInfo.batChargingSta;
    }
}
