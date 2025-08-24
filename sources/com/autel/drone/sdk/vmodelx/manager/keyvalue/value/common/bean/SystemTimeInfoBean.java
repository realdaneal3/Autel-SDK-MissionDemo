package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/SystemTimeInfoBean;", "", "utcTimeInterval", "", "timeZone", "", "(JF)V", "getTimeZone", "()F", "setTimeZone", "(F)V", "getUtcTimeInterval", "()J", "setUtcTimeInterval", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/SystemTimeInfoBean.class */
public final class SystemTimeInfoBean {
    private long utcTimeInterval;
    private float timeZone;

    public SystemTimeInfoBean(long j, float f) {
        this.utcTimeInterval = j;
        this.timeZone = f;
    }

    public /* synthetic */ SystemTimeInfoBean(long j, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0.0f : f);
    }

    public static /* synthetic */ SystemTimeInfoBean copy$default(SystemTimeInfoBean systemTimeInfoBean, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = systemTimeInfoBean.utcTimeInterval;
        }
        if ((i & 2) != 0) {
            f = systemTimeInfoBean.timeZone;
        }
        return systemTimeInfoBean.copy(j, f);
    }

    public SystemTimeInfoBean() {
        this(0L, 0.0f, 3, null);
    }

    public final long getUtcTimeInterval() {
        return this.utcTimeInterval;
    }

    public final void setUtcTimeInterval(long j) {
        this.utcTimeInterval = j;
    }

    public final float getTimeZone() {
        return this.timeZone;
    }

    public final void setTimeZone(float f) {
        this.timeZone = f;
    }

    public final long component1() {
        return this.utcTimeInterval;
    }

    public final float component2() {
        return this.timeZone;
    }

    @NotNull
    public final SystemTimeInfoBean copy(long j, float f) {
        return new SystemTimeInfoBean(j, f);
    }

    @NotNull
    public String toString() {
        long j = this.utcTimeInterval;
        float f = this.timeZone;
        return "SystemTimeInfoBean(utcTimeInterval=" + j + ", timeZone=" + j + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.timeZone) + (Long.hashCode(this.utcTimeInterval) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemTimeInfoBean)) {
            return false;
        }
        SystemTimeInfoBean systemTimeInfoBean = (SystemTimeInfoBean) obj;
        return this.utcTimeInterval == systemTimeInfoBean.utcTimeInterval && Intrinsics.areEqual(Float.valueOf(this.timeZone), Float.valueOf(systemTimeInfoBean.timeZone));
    }
}
