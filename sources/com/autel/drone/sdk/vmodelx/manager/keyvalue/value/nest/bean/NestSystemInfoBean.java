package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JO\u0010\"\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemInfoBean;", "", "work_status1", "", "work_status2", "device_type", "work_mode", "cpu_usage", "mem_usage", "cpu_temp", "(IIIIIII)V", "getCpu_temp", "()I", "setCpu_temp", "(I)V", "getCpu_usage", "setCpu_usage", "getDevice_type", "setDevice_type", "getMem_usage", "setMem_usage", "getWork_mode", "setWork_mode", "getWork_status1", "setWork_status1", "getWork_status2", "setWork_status2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSystemInfoBean.class */
public final class NestSystemInfoBean {
    private int work_status1;
    private int work_status2;
    private int device_type;
    private int work_mode;
    private int cpu_usage;
    private int mem_usage;
    private int cpu_temp;

    public NestSystemInfoBean(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.work_status1 = i;
        this.work_status2 = i2;
        this.device_type = i3;
        this.work_mode = i4;
        this.cpu_usage = i5;
        this.mem_usage = i6;
        this.cpu_temp = i7;
    }

    public /* synthetic */ NestSystemInfoBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i, (i8 & 2) != 0 ? 0 : i2, (i8 & 4) != 0 ? 0 : i3, (i8 & 8) != 0 ? 0 : i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? 0 : i6, (i8 & 64) != 0 ? 0 : i7);
    }

    public static /* synthetic */ NestSystemInfoBean copy$default(NestSystemInfoBean nestSystemInfoBean, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = nestSystemInfoBean.work_status1;
        }
        if ((i8 & 2) != 0) {
            i2 = nestSystemInfoBean.work_status2;
        }
        if ((i8 & 4) != 0) {
            i3 = nestSystemInfoBean.device_type;
        }
        if ((i8 & 8) != 0) {
            i4 = nestSystemInfoBean.work_mode;
        }
        if ((i8 & 16) != 0) {
            i5 = nestSystemInfoBean.cpu_usage;
        }
        if ((i8 & 32) != 0) {
            i6 = nestSystemInfoBean.mem_usage;
        }
        if ((i8 & 64) != 0) {
            i7 = nestSystemInfoBean.cpu_temp;
        }
        return nestSystemInfoBean.copy(i, i2, i3, i4, i5, i6, i7);
    }

    public NestSystemInfoBean() {
        this(0, 0, 0, 0, 0, 0, 0, 127, null);
    }

    public final int getWork_status1() {
        return this.work_status1;
    }

    public final void setWork_status1(int i) {
        this.work_status1 = i;
    }

    public final int getWork_status2() {
        return this.work_status2;
    }

    public final void setWork_status2(int i) {
        this.work_status2 = i;
    }

    public final int getDevice_type() {
        return this.device_type;
    }

    public final void setDevice_type(int i) {
        this.device_type = i;
    }

    public final int getWork_mode() {
        return this.work_mode;
    }

    public final void setWork_mode(int i) {
        this.work_mode = i;
    }

    public final int getCpu_usage() {
        return this.cpu_usage;
    }

    public final void setCpu_usage(int i) {
        this.cpu_usage = i;
    }

    public final int getMem_usage() {
        return this.mem_usage;
    }

    public final void setMem_usage(int i) {
        this.mem_usage = i;
    }

    public final int getCpu_temp() {
        return this.cpu_temp;
    }

    public final void setCpu_temp(int i) {
        this.cpu_temp = i;
    }

    public final int component1() {
        return this.work_status1;
    }

    public final int component2() {
        return this.work_status2;
    }

    public final int component3() {
        return this.device_type;
    }

    public final int component4() {
        return this.work_mode;
    }

    public final int component5() {
        return this.cpu_usage;
    }

    public final int component6() {
        return this.mem_usage;
    }

    public final int component7() {
        return this.cpu_temp;
    }

    @NotNull
    public final NestSystemInfoBean copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new NestSystemInfoBean(i, i2, i3, i4, i5, i6, i7);
    }

    @NotNull
    public String toString() {
        return "NestSystemInfoBean(work_status1=" + this.work_status1 + ", work_status2=" + this.work_status2 + ", device_type=" + this.device_type + ", work_mode=" + this.work_mode + ", cpu_usage=" + this.cpu_usage + ", mem_usage=" + this.mem_usage + ", cpu_temp=" + this.cpu_temp + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.cpu_temp) + r0.a(this.mem_usage, r0.a(this.cpu_usage, r0.a(this.work_mode, r0.a(this.device_type, r0.a(this.work_status2, Integer.hashCode(this.work_status1) * 31, 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestSystemInfoBean)) {
            return false;
        }
        NestSystemInfoBean nestSystemInfoBean = (NestSystemInfoBean) obj;
        return this.work_status1 == nestSystemInfoBean.work_status1 && this.work_status2 == nestSystemInfoBean.work_status2 && this.device_type == nestSystemInfoBean.device_type && this.work_mode == nestSystemInfoBean.work_mode && this.cpu_usage == nestSystemInfoBean.cpu_usage && this.mem_usage == nestSystemInfoBean.mem_usage && this.cpu_temp == nestSystemInfoBean.cpu_temp;
    }
}
