package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.nest.bean;

import com.autel.base.proguard.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSignalCalibrateBean;", "", "nestType", "", "nestComponents", "direction", "(III)V", "getDirection", "()I", "setDirection", "(I)V", "getNestComponents", "setNestComponents", "getNestType", "setNestType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/nest/bean/NestSignalCalibrateBean.class */
public final class NestSignalCalibrateBean {
    private int nestType;
    private int nestComponents;
    private int direction;

    public NestSignalCalibrateBean(int i, int i2, int i3) {
        this.nestType = i;
        this.nestComponents = i2;
        this.direction = i3;
    }

    public /* synthetic */ NestSignalCalibrateBean(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ NestSignalCalibrateBean copy$default(NestSignalCalibrateBean nestSignalCalibrateBean, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = nestSignalCalibrateBean.nestType;
        }
        if ((i4 & 2) != 0) {
            i2 = nestSignalCalibrateBean.nestComponents;
        }
        if ((i4 & 4) != 0) {
            i3 = nestSignalCalibrateBean.direction;
        }
        return nestSignalCalibrateBean.copy(i, i2, i3);
    }

    public NestSignalCalibrateBean() {
        this(0, 0, 0, 7, null);
    }

    public final int getNestType() {
        return this.nestType;
    }

    public final void setNestType(int i) {
        this.nestType = i;
    }

    public final int getNestComponents() {
        return this.nestComponents;
    }

    public final void setNestComponents(int i) {
        this.nestComponents = i;
    }

    public final int getDirection() {
        return this.direction;
    }

    public final void setDirection(int i) {
        this.direction = i;
    }

    public final int component1() {
        return this.nestType;
    }

    public final int component2() {
        return this.nestComponents;
    }

    public final int component3() {
        return this.direction;
    }

    @NotNull
    public final NestSignalCalibrateBean copy(int i, int i2, int i3) {
        return new NestSignalCalibrateBean(i, i2, i3);
    }

    @NotNull
    public String toString() {
        return "NestSignalCalibrateBean(nestType=" + this.nestType + ", nestComponents=" + this.nestComponents + ", direction=" + this.direction + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.direction) + r0.a(this.nestComponents, Integer.hashCode(this.nestType) * 31, 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestSignalCalibrateBean)) {
            return false;
        }
        NestSignalCalibrateBean nestSignalCalibrateBean = (NestSignalCalibrateBean) obj;
        return this.nestType == nestSignalCalibrateBean.nestType && this.nestComponents == nestSignalCalibrateBean.nestComponents && this.direction == nestSignalCalibrateBean.direction;
    }
}
