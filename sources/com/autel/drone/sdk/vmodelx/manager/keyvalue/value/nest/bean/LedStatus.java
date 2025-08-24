package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus;", "", "land_led", "", "(I)V", "getLand_led", "()I", "setLand_led", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/LedStatus.class */
public final class LedStatus {
    private int land_led;

    public LedStatus(int i) {
        this.land_led = i;
    }

    public /* synthetic */ LedStatus(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public static /* synthetic */ LedStatus copy$default(LedStatus ledStatus, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ledStatus.land_led;
        }
        return ledStatus.copy(i);
    }

    public LedStatus() {
        this(0, 1, null);
    }

    public final int getLand_led() {
        return this.land_led;
    }

    public final void setLand_led(int i) {
        this.land_led = i;
    }

    public final int component1() {
        return this.land_led;
    }

    @NotNull
    public final LedStatus copy(int i) {
        return new LedStatus(i);
    }

    @NotNull
    public String toString() {
        return "LedStatus(land_led=" + this.land_led + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.land_led);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LedStatus) && this.land_led == ((LedStatus) obj).land_led;
    }
}
