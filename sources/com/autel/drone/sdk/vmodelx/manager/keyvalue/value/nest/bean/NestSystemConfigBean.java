package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006%"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemConfigBean;", "", "nestType", "", "airOpenLimit", "unixTime", "autoDischarge", "autoCharge", "airCloseLimit", "(IIIIII)V", "getAirCloseLimit", "()I", "setAirCloseLimit", "(I)V", "getAirOpenLimit", "setAirOpenLimit", "getAutoCharge", "setAutoCharge", "getAutoDischarge", "setAutoDischarge", "getNestType", "setNestType", "getUnixTime", "setUnixTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemConfigBean.class */
public final class NestSystemConfigBean {
    private int nestType;
    private int airOpenLimit;
    private int unixTime;
    private int autoDischarge;
    private int autoCharge;
    private int airCloseLimit;

    public NestSystemConfigBean(int i, int i2, int i3, int i4, int i5, int i6) {
        this.nestType = i;
        this.airOpenLimit = i2;
        this.unixTime = i3;
        this.autoDischarge = i4;
        this.autoCharge = i5;
        this.airCloseLimit = i6;
    }

    public /* synthetic */ NestSystemConfigBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }

    public static /* synthetic */ NestSystemConfigBean copy$default(NestSystemConfigBean nestSystemConfigBean, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = nestSystemConfigBean.nestType;
        }
        if ((i7 & 2) != 0) {
            i2 = nestSystemConfigBean.airOpenLimit;
        }
        if ((i7 & 4) != 0) {
            i3 = nestSystemConfigBean.unixTime;
        }
        if ((i7 & 8) != 0) {
            i4 = nestSystemConfigBean.autoDischarge;
        }
        if ((i7 & 16) != 0) {
            i5 = nestSystemConfigBean.autoCharge;
        }
        if ((i7 & 32) != 0) {
            i6 = nestSystemConfigBean.airCloseLimit;
        }
        return nestSystemConfigBean.copy(i, i2, i3, i4, i5, i6);
    }

    public NestSystemConfigBean() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public final int getNestType() {
        return this.nestType;
    }

    public final void setNestType(int i) {
        this.nestType = i;
    }

    public final int getAirOpenLimit() {
        return this.airOpenLimit;
    }

    public final void setAirOpenLimit(int i) {
        this.airOpenLimit = i;
    }

    public final int getUnixTime() {
        return this.unixTime;
    }

    public final void setUnixTime(int i) {
        this.unixTime = i;
    }

    public final int getAutoDischarge() {
        return this.autoDischarge;
    }

    public final void setAutoDischarge(int i) {
        this.autoDischarge = i;
    }

    public final int getAutoCharge() {
        return this.autoCharge;
    }

    public final void setAutoCharge(int i) {
        this.autoCharge = i;
    }

    public final int getAirCloseLimit() {
        return this.airCloseLimit;
    }

    public final void setAirCloseLimit(int i) {
        this.airCloseLimit = i;
    }

    public final int component1() {
        return this.nestType;
    }

    public final int component2() {
        return this.airOpenLimit;
    }

    public final int component3() {
        return this.unixTime;
    }

    public final int component4() {
        return this.autoDischarge;
    }

    public final int component5() {
        return this.autoCharge;
    }

    public final int component6() {
        return this.airCloseLimit;
    }

    @NotNull
    public final NestSystemConfigBean copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new NestSystemConfigBean(i, i2, i3, i4, i5, i6);
    }

    @NotNull
    public String toString() {
        return "NestSystemConfigBean(nestType=" + this.nestType + ", airOpenLimit=" + this.airOpenLimit + ", unixTime=" + this.unixTime + ", autoDischarge=" + this.autoDischarge + ", autoCharge=" + this.autoCharge + ", airCloseLimit=" + this.airCloseLimit + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.airCloseLimit) + r0.a(this.autoCharge, r0.a(this.autoDischarge, r0.a(this.unixTime, r0.a(this.airOpenLimit, Integer.hashCode(this.nestType) * 31, 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestSystemConfigBean)) {
            return false;
        }
        NestSystemConfigBean nestSystemConfigBean = (NestSystemConfigBean) obj;
        return this.nestType == nestSystemConfigBean.nestType && this.airOpenLimit == nestSystemConfigBean.airOpenLimit && this.unixTime == nestSystemConfigBean.unixTime && this.autoDischarge == nestSystemConfigBean.autoDischarge && this.autoCharge == nestSystemConfigBean.autoCharge && this.airCloseLimit == nestSystemConfigBean.airCloseLimit;
    }
}
