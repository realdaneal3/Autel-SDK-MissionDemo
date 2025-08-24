package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.accessories.enums.ThrowingGearActionEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n��\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearControlBean;", "", "moduleID", "", "action", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/enums/ThrowingGearActionEnum;", "(ILjava/util/List;)V", "getAction", "()Ljava/util/List;", "getModuleID", "()I", "setModuleID", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/accessories/bean/JettisionGearControlBean.class */
public final class JettisionGearControlBean {
    private int moduleID;

    @NotNull
    private final List<ThrowingGearActionEnum> action;

    public JettisionGearControlBean(int i, @NotNull List<ThrowingGearActionEnum> list) {
        Intrinsics.checkNotNullParameter(list, "action");
        this.moduleID = i;
        this.action = list;
    }

    public /* synthetic */ JettisionGearControlBean(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 2) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(i, list);
    }

    public static /* synthetic */ JettisionGearControlBean copy$default(JettisionGearControlBean jettisionGearControlBean, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = jettisionGearControlBean.moduleID;
        }
        if ((i2 & 2) != 0) {
            list = jettisionGearControlBean.action;
        }
        return jettisionGearControlBean.copy(i, list);
    }

    public JettisionGearControlBean() {
        this(0, null, 3, null);
    }

    public final int getModuleID() {
        return this.moduleID;
    }

    public final void setModuleID(int i) {
        this.moduleID = i;
    }

    @NotNull
    public final List<ThrowingGearActionEnum> getAction() {
        return this.action;
    }

    public final int component1() {
        return this.moduleID;
    }

    @NotNull
    public final List<ThrowingGearActionEnum> component2() {
        return this.action;
    }

    @NotNull
    public final JettisionGearControlBean copy(int i, @NotNull List<ThrowingGearActionEnum> list) {
        Intrinsics.checkNotNullParameter(list, "action");
        return new JettisionGearControlBean(i, list);
    }

    @NotNull
    public String toString() {
        return "JettisionGearControlBean(moduleID=" + this.moduleID + ", action=" + this.action + ")";
    }

    public int hashCode() {
        return this.action.hashCode() + (Integer.hashCode(this.moduleID) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JettisionGearControlBean)) {
            return false;
        }
        JettisionGearControlBean jettisionGearControlBean = (JettisionGearControlBean) obj;
        return this.moduleID == jettisionGearControlBean.moduleID && Intrinsics.areEqual(this.action, jettisionGearControlBean.action);
    }
}
