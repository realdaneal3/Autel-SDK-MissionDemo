package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus;", "", "err_code", "", "pos_status", "power_status", "charge_status", "(IIII)V", "getCharge_status", "()I", "setCharge_status", "(I)V", "getErr_code", "setErr_code", "getPos_status", "setPos_status", "getPower_status", "setPower_status", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/BatteryStatus.class */
public final class BatteryStatus {
    private int err_code;
    private int pos_status;
    private int power_status;
    private int charge_status;

    public BatteryStatus(int i, int i2, int i3, int i4) {
        this.err_code = i;
        this.pos_status = i2;
        this.power_status = i3;
        this.charge_status = i4;
    }

    public /* synthetic */ BatteryStatus(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ BatteryStatus copy$default(BatteryStatus batteryStatus, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = batteryStatus.err_code;
        }
        if ((i5 & 2) != 0) {
            i2 = batteryStatus.pos_status;
        }
        if ((i5 & 4) != 0) {
            i3 = batteryStatus.power_status;
        }
        if ((i5 & 8) != 0) {
            i4 = batteryStatus.charge_status;
        }
        return batteryStatus.copy(i, i2, i3, i4);
    }

    public BatteryStatus() {
        this(0, 0, 0, 0, 15, null);
    }

    public final int getErr_code() {
        return this.err_code;
    }

    public final void setErr_code(int i) {
        this.err_code = i;
    }

    public final int getPos_status() {
        return this.pos_status;
    }

    public final void setPos_status(int i) {
        this.pos_status = i;
    }

    public final int getPower_status() {
        return this.power_status;
    }

    public final void setPower_status(int i) {
        this.power_status = i;
    }

    public final int getCharge_status() {
        return this.charge_status;
    }

    public final void setCharge_status(int i) {
        this.charge_status = i;
    }

    public final int component1() {
        return this.err_code;
    }

    public final int component2() {
        return this.pos_status;
    }

    public final int component3() {
        return this.power_status;
    }

    public final int component4() {
        return this.charge_status;
    }

    @NotNull
    public final BatteryStatus copy(int i, int i2, int i3, int i4) {
        return new BatteryStatus(i, i2, i3, i4);
    }

    @NotNull
    public String toString() {
        return "BatteryStatus(err_code=" + this.err_code + ", pos_status=" + this.pos_status + ", power_status=" + this.power_status + ", charge_status=" + this.charge_status + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.charge_status) + r0.a(this.power_status, r0.a(this.pos_status, Integer.hashCode(this.err_code) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryStatus)) {
            return false;
        }
        BatteryStatus batteryStatus = (BatteryStatus) obj;
        return this.err_code == batteryStatus.err_code && this.pos_status == batteryStatus.pos_status && this.power_status == batteryStatus.power_status && this.charge_status == batteryStatus.charge_status;
    }
}
