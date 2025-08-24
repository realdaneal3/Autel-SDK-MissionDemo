package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.base.proguard.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean;", "", "pitch", "", "roll", "yaw", "(FFF)V", "getPitch", "()F", "setPitch", "(F)V", "getRoll", "setRoll", "getYaw", "setYaw", "component1", "component2", "component3", "copy", "equals", "", "other", "getPitchDegree", "getRollDegree", "getYawDegree", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/DroneAttitudeBean.class */
public final class DroneAttitudeBean {
    private float pitch;
    private float roll;
    private float yaw;

    public DroneAttitudeBean(float f, float f2, float f3) {
        this.pitch = f;
        this.roll = f2;
        this.yaw = f3;
    }

    public /* synthetic */ DroneAttitudeBean(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3);
    }

    public static /* synthetic */ DroneAttitudeBean copy$default(DroneAttitudeBean droneAttitudeBean, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = droneAttitudeBean.pitch;
        }
        if ((i & 2) != 0) {
            f2 = droneAttitudeBean.roll;
        }
        if ((i & 4) != 0) {
            f3 = droneAttitudeBean.yaw;
        }
        return droneAttitudeBean.copy(f, f2, f3);
    }

    public DroneAttitudeBean() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final void setPitch(float f) {
        this.pitch = f;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final void setRoll(float f) {
        this.roll = f;
    }

    public final float getYaw() {
        return this.yaw;
    }

    public final void setYaw(float f) {
        this.yaw = f;
    }

    public final float getPitchDegree() {
        return (float) ((this.pitch * 180) / 3.141592653589793d);
    }

    public final float getRollDegree() {
        return (float) ((this.roll * 180) / 3.141592653589793d);
    }

    public final float getYawDegree() {
        return (float) ((this.yaw * 180) / 3.141592653589793d);
    }

    public final float component1() {
        return this.pitch;
    }

    public final float component2() {
        return this.roll;
    }

    public final float component3() {
        return this.yaw;
    }

    @NotNull
    public final DroneAttitudeBean copy(float f, float f2, float f3) {
        return new DroneAttitudeBean(f, f2, f3);
    }

    @NotNull
    public String toString() {
        return "DroneAttitudeBean(pitch=" + this.pitch + ", roll=" + this.roll + ", yaw=" + this.yaw + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.yaw) + y.a(this.roll, Float.hashCode(this.pitch) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneAttitudeBean)) {
            return false;
        }
        DroneAttitudeBean droneAttitudeBean = (DroneAttitudeBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.pitch), Float.valueOf(droneAttitudeBean.pitch)) && Intrinsics.areEqual(Float.valueOf(this.roll), Float.valueOf(droneAttitudeBean.roll)) && Intrinsics.areEqual(Float.valueOf(this.yaw), Float.valueOf(droneAttitudeBean.yaw));
    }
}
