package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearValidEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J7\u0010\u0017\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearStatusBean;", "", "moduleID", "", "validFlag", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/enums/ThrowingGearValidEnum;", "status", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/enums/ThrowingGearStatusEnum;", "(ILjava/util/List;Ljava/util/List;)V", "getModuleID", "()I", "setModuleID", "(I)V", "getStatus", "()Ljava/util/List;", "setStatus", "(Ljava/util/List;)V", "getValidFlag", "setValidFlag", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearStatusBean.class */
public final class JettisionGearStatusBean {
    private int moduleID;

    @Nullable
    private List<ThrowingGearValidEnum> validFlag;

    @Nullable
    private List<ThrowingGearStatusEnum> status;

    public JettisionGearStatusBean(int i, @Nullable List<ThrowingGearValidEnum> list, @Nullable List<ThrowingGearStatusEnum> list2) {
        this.moduleID = i;
        this.validFlag = list;
        this.status = list2;
    }

    public /* synthetic */ JettisionGearStatusBean(int i, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2);
    }

    public static /* synthetic */ JettisionGearStatusBean copy$default(JettisionGearStatusBean jettisionGearStatusBean, int i, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = jettisionGearStatusBean.moduleID;
        }
        if ((i2 & 2) != 0) {
            list = jettisionGearStatusBean.validFlag;
        }
        if ((i2 & 4) != 0) {
            list2 = jettisionGearStatusBean.status;
        }
        return jettisionGearStatusBean.copy(i, list, list2);
    }

    public JettisionGearStatusBean() {
        this(0, null, null, 7, null);
    }

    public final int getModuleID() {
        return this.moduleID;
    }

    public final void setModuleID(int i) {
        this.moduleID = i;
    }

    @Nullable
    public final List<ThrowingGearValidEnum> getValidFlag() {
        return this.validFlag;
    }

    public final void setValidFlag(@Nullable List<ThrowingGearValidEnum> list) {
        this.validFlag = list;
    }

    @Nullable
    public final List<ThrowingGearStatusEnum> getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable List<ThrowingGearStatusEnum> list) {
        this.status = list;
    }

    public final int component1() {
        return this.moduleID;
    }

    @Nullable
    public final List<ThrowingGearValidEnum> component2() {
        return this.validFlag;
    }

    @Nullable
    public final List<ThrowingGearStatusEnum> component3() {
        return this.status;
    }

    @NotNull
    public final JettisionGearStatusBean copy(int i, @Nullable List<ThrowingGearValidEnum> list, @Nullable List<ThrowingGearStatusEnum> list2) {
        return new JettisionGearStatusBean(i, list, list2);
    }

    @NotNull
    public String toString() {
        return "JettisionGearStatusBean(moduleID=" + this.moduleID + ", validFlag=" + this.validFlag + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.moduleID) * 31;
        List<ThrowingGearValidEnum> list = this.validFlag;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ThrowingGearStatusEnum> list2 = this.status;
        return iHashCode2 + (list2 == null ? 0 : list2.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JettisionGearStatusBean)) {
            return false;
        }
        JettisionGearStatusBean jettisionGearStatusBean = (JettisionGearStatusBean) obj;
        return this.moduleID == jettisionGearStatusBean.moduleID && Intrinsics.areEqual(this.validFlag, jettisionGearStatusBean.validFlag) && Intrinsics.areEqual(this.status, jettisionGearStatusBean.status);
    }
}
