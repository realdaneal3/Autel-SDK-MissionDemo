package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.base.proguard.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\u0007\n��\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u001b\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DeviceTempConnectBean;", "", "droneSn", "", "droneBatteryPercentage", "", "isMatched", "", "droneName", "(Ljava/lang/String;FZLjava/lang/String;)V", "getDroneBatteryPercentage", "()F", "setDroneBatteryPercentage", "(F)V", "getDroneName", "()Ljava/lang/String;", "setDroneName", "(Ljava/lang/String;)V", "getDroneSn", "setDroneSn", "()Z", "setMatched", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DeviceTempConnectBean.class */
public final class DeviceTempConnectBean {

    @Nullable
    private String droneSn;
    private float droneBatteryPercentage;
    private boolean isMatched;

    @Nullable
    private String droneName;

    public DeviceTempConnectBean(@Nullable String str, float f, boolean z, @Nullable String str2) {
        this.droneSn = str;
        this.droneBatteryPercentage = f;
        this.isMatched = z;
        this.droneName = str2;
    }

    public /* synthetic */ DeviceTempConnectBean(String str, float f, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ DeviceTempConnectBean copy$default(DeviceTempConnectBean deviceTempConnectBean, String str, float f, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceTempConnectBean.droneSn;
        }
        if ((i & 2) != 0) {
            f = deviceTempConnectBean.droneBatteryPercentage;
        }
        if ((i & 4) != 0) {
            z = deviceTempConnectBean.isMatched;
        }
        if ((i & 8) != 0) {
            str2 = deviceTempConnectBean.droneName;
        }
        return deviceTempConnectBean.copy(str, f, z, str2);
    }

    public DeviceTempConnectBean() {
        this(null, 0.0f, false, null, 15, null);
    }

    @Nullable
    public final String getDroneSn() {
        return this.droneSn;
    }

    public final void setDroneSn(@Nullable String str) {
        this.droneSn = str;
    }

    public final float getDroneBatteryPercentage() {
        return this.droneBatteryPercentage;
    }

    public final void setDroneBatteryPercentage(float f) {
        this.droneBatteryPercentage = f;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    public final void setMatched(boolean z) {
        this.isMatched = z;
    }

    @Nullable
    public final String getDroneName() {
        return this.droneName;
    }

    public final void setDroneName(@Nullable String str) {
        this.droneName = str;
    }

    @Nullable
    public final String component1() {
        return this.droneSn;
    }

    public final float component2() {
        return this.droneBatteryPercentage;
    }

    public final boolean component3() {
        return this.isMatched;
    }

    @Nullable
    public final String component4() {
        return this.droneName;
    }

    @NotNull
    public final DeviceTempConnectBean copy(@Nullable String str, float f, boolean z, @Nullable String str2) {
        return new DeviceTempConnectBean(str, f, z, str2);
    }

    @NotNull
    public String toString() {
        return "DeviceTempConnectBean(droneSn=" + this.droneSn + ", droneBatteryPercentage=" + this.droneBatteryPercentage + ", isMatched=" + this.isMatched + ", droneName=" + this.droneName + ")";
    }

    public int hashCode() {
        String str = this.droneSn;
        int iA = y.a(this.droneBatteryPercentage, (str == null ? 0 : str.hashCode()) * 31, 31);
        boolean z = this.isMatched;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        String str2 = this.droneName;
        return i2 + (str2 == null ? 0 : str2.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceTempConnectBean)) {
            return false;
        }
        DeviceTempConnectBean deviceTempConnectBean = (DeviceTempConnectBean) obj;
        return Intrinsics.areEqual(this.droneSn, deviceTempConnectBean.droneSn) && Intrinsics.areEqual(Float.valueOf(this.droneBatteryPercentage), Float.valueOf(deviceTempConnectBean.droneBatteryPercentage)) && this.isMatched == deviceTempConnectBean.isMatched && Intrinsics.areEqual(this.droneName, deviceTempConnectBean.droneName);
    }
}
