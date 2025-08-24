package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.DroneFlightModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/ConditionalInformationBean;", "", "batteryRemainingPower", "", "flightMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;)V", "getBatteryRemainingPower", "()I", "setBatteryRemainingPower", "(I)V", "getFlightMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;", "setFlightMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneFlightModeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/ConditionalInformationBean.class */
public final class ConditionalInformationBean {
    private int batteryRemainingPower;

    @NotNull
    private DroneFlightModeEnum flightMode;

    public ConditionalInformationBean(int i, @NotNull DroneFlightModeEnum droneFlightModeEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        this.batteryRemainingPower = i;
        this.flightMode = droneFlightModeEnum;
    }

    public /* synthetic */ ConditionalInformationBean(int i, DroneFlightModeEnum droneFlightModeEnum, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? DroneFlightModeEnum.UNKNOWN : droneFlightModeEnum);
    }

    public static /* synthetic */ ConditionalInformationBean copy$default(ConditionalInformationBean conditionalInformationBean, int i, DroneFlightModeEnum droneFlightModeEnum, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = conditionalInformationBean.batteryRemainingPower;
        }
        if ((i2 & 2) != 0) {
            droneFlightModeEnum = conditionalInformationBean.flightMode;
        }
        return conditionalInformationBean.copy(i, droneFlightModeEnum);
    }

    public ConditionalInformationBean() {
        this(0, null, 3, null);
    }

    public final int getBatteryRemainingPower() {
        return this.batteryRemainingPower;
    }

    public final void setBatteryRemainingPower(int i) {
        this.batteryRemainingPower = i;
    }

    @NotNull
    public final DroneFlightModeEnum getFlightMode() {
        return this.flightMode;
    }

    public final void setFlightMode(@NotNull DroneFlightModeEnum droneFlightModeEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "<set-?>");
        this.flightMode = droneFlightModeEnum;
    }

    public final int component1() {
        return this.batteryRemainingPower;
    }

    @NotNull
    public final DroneFlightModeEnum component2() {
        return this.flightMode;
    }

    @NotNull
    public final ConditionalInformationBean copy(int i, @NotNull DroneFlightModeEnum droneFlightModeEnum) {
        Intrinsics.checkNotNullParameter(droneFlightModeEnum, "flightMode");
        return new ConditionalInformationBean(i, droneFlightModeEnum);
    }

    @NotNull
    public String toString() {
        return "ConditionalInformationBean(batteryRemainingPower=" + this.batteryRemainingPower + ", flightMode=" + this.flightMode + ")";
    }

    public int hashCode() {
        return this.flightMode.hashCode() + (Integer.hashCode(this.batteryRemainingPower) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConditionalInformationBean)) {
            return false;
        }
        ConditionalInformationBean conditionalInformationBean = (ConditionalInformationBean) obj;
        return this.batteryRemainingPower == conditionalInformationBean.batteryRemainingPower && this.flightMode == conditionalInformationBean.flightMode;
    }
}
