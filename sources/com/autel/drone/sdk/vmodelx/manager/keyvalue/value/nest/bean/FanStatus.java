package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003JC\u0010\u001d\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus;", "", "err_code", "", "fan1234_rpm_percent", "fan56_rpm_percent", "fan78_rpm_percent", "rpm", "", "(IIIILjava/util/List;)V", "getErr_code", "()I", "setErr_code", "(I)V", "getFan1234_rpm_percent", "setFan1234_rpm_percent", "getFan56_rpm_percent", "setFan56_rpm_percent", "getFan78_rpm_percent", "setFan78_rpm_percent", "getRpm", "()Ljava/util/List;", "setRpm", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/FanStatus.class */
public final class FanStatus {
    private int err_code;
    private int fan1234_rpm_percent;
    private int fan56_rpm_percent;
    private int fan78_rpm_percent;

    @Nullable
    private List<Integer> rpm;

    public FanStatus(int i, int i2, int i3, int i4, @Nullable List<Integer> list) {
        this.err_code = i;
        this.fan1234_rpm_percent = i2;
        this.fan56_rpm_percent = i3;
        this.fan78_rpm_percent = i4;
        this.rpm = list;
    }

    public /* synthetic */ FanStatus(int i, int i2, int i3, int i4, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? null : list);
    }

    public static /* synthetic */ FanStatus copy$default(FanStatus fanStatus, int i, int i2, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = fanStatus.err_code;
        }
        if ((i5 & 2) != 0) {
            i2 = fanStatus.fan1234_rpm_percent;
        }
        if ((i5 & 4) != 0) {
            i3 = fanStatus.fan56_rpm_percent;
        }
        if ((i5 & 8) != 0) {
            i4 = fanStatus.fan78_rpm_percent;
        }
        if ((i5 & 16) != 0) {
            list = fanStatus.rpm;
        }
        return fanStatus.copy(i, i2, i3, i4, list);
    }

    public FanStatus() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public final int getErr_code() {
        return this.err_code;
    }

    public final void setErr_code(int i) {
        this.err_code = i;
    }

    public final int getFan1234_rpm_percent() {
        return this.fan1234_rpm_percent;
    }

    public final void setFan1234_rpm_percent(int i) {
        this.fan1234_rpm_percent = i;
    }

    public final int getFan56_rpm_percent() {
        return this.fan56_rpm_percent;
    }

    public final void setFan56_rpm_percent(int i) {
        this.fan56_rpm_percent = i;
    }

    public final int getFan78_rpm_percent() {
        return this.fan78_rpm_percent;
    }

    public final void setFan78_rpm_percent(int i) {
        this.fan78_rpm_percent = i;
    }

    @Nullable
    public final List<Integer> getRpm() {
        return this.rpm;
    }

    public final void setRpm(@Nullable List<Integer> list) {
        this.rpm = list;
    }

    public final int component1() {
        return this.err_code;
    }

    public final int component2() {
        return this.fan1234_rpm_percent;
    }

    public final int component3() {
        return this.fan56_rpm_percent;
    }

    public final int component4() {
        return this.fan78_rpm_percent;
    }

    @Nullable
    public final List<Integer> component5() {
        return this.rpm;
    }

    @NotNull
    public final FanStatus copy(int i, int i2, int i3, int i4, @Nullable List<Integer> list) {
        return new FanStatus(i, i2, i3, i4, list);
    }

    @NotNull
    public String toString() {
        return "FanStatus(err_code=" + this.err_code + ", fan1234_rpm_percent=" + this.fan1234_rpm_percent + ", fan56_rpm_percent=" + this.fan56_rpm_percent + ", fan78_rpm_percent=" + this.fan78_rpm_percent + ", rpm=" + this.rpm + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.fan78_rpm_percent, r0.a(this.fan56_rpm_percent, r0.a(this.fan1234_rpm_percent, Integer.hashCode(this.err_code) * 31, 31), 31), 31);
        List<Integer> list = this.rpm;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FanStatus)) {
            return false;
        }
        FanStatus fanStatus = (FanStatus) obj;
        return this.err_code == fanStatus.err_code && this.fan1234_rpm_percent == fanStatus.fan1234_rpm_percent && this.fan56_rpm_percent == fanStatus.fan56_rpm_percent && this.fan78_rpm_percent == fanStatus.fan78_rpm_percent && Intrinsics.areEqual(this.rpm, fanStatus.rpm);
    }
}
