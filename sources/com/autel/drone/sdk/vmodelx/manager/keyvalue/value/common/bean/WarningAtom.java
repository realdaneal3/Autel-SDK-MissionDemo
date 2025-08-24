package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneComponentIdEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.WaringIdEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��2\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/WarningAtom;", "", "componentType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "componentId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "warningId", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/WaringIdEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/WaringIdEnum;)V", "getComponentId", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "setComponentId", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;)V", "getComponentType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "setComponentType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;)V", "getWarningId", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/WaringIdEnum;", "setWarningId", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/WaringIdEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/WarningAtom.class */
public final class WarningAtom {

    @NotNull
    private DroneComponentEnum componentType;

    @NotNull
    private DroneComponentIdEnum componentId;

    @NotNull
    private WaringIdEnum warningId;

    public WarningAtom(@NotNull DroneComponentEnum droneComponentEnum, @NotNull DroneComponentIdEnum droneComponentIdEnum, @NotNull WaringIdEnum waringIdEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentId");
        Intrinsics.checkNotNullParameter(waringIdEnum, "warningId");
        this.componentType = droneComponentEnum;
        this.componentId = droneComponentIdEnum;
        this.warningId = waringIdEnum;
    }

    public /* synthetic */ WarningAtom(DroneComponentEnum droneComponentEnum, DroneComponentIdEnum droneComponentIdEnum, WaringIdEnum waringIdEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DroneComponentEnum.UNKNOWN : droneComponentEnum, (i & 2) != 0 ? DroneComponentIdEnum.NONE : droneComponentIdEnum, (i & 4) != 0 ? WaringIdEnum.UNKNOWN : waringIdEnum);
    }

    public static /* synthetic */ WarningAtom copy$default(WarningAtom warningAtom, DroneComponentEnum droneComponentEnum, DroneComponentIdEnum droneComponentIdEnum, WaringIdEnum waringIdEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            droneComponentEnum = warningAtom.componentType;
        }
        if ((i & 2) != 0) {
            droneComponentIdEnum = warningAtom.componentId;
        }
        if ((i & 4) != 0) {
            waringIdEnum = warningAtom.warningId;
        }
        return warningAtom.copy(droneComponentEnum, droneComponentIdEnum, waringIdEnum);
    }

    public WarningAtom() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final DroneComponentEnum getComponentType() {
        return this.componentType;
    }

    public final void setComponentType(@NotNull DroneComponentEnum droneComponentEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "<set-?>");
        this.componentType = droneComponentEnum;
    }

    @NotNull
    public final DroneComponentIdEnum getComponentId() {
        return this.componentId;
    }

    public final void setComponentId(@NotNull DroneComponentIdEnum droneComponentIdEnum) {
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "<set-?>");
        this.componentId = droneComponentIdEnum;
    }

    @NotNull
    public final WaringIdEnum getWarningId() {
        return this.warningId;
    }

    public final void setWarningId(@NotNull WaringIdEnum waringIdEnum) {
        Intrinsics.checkNotNullParameter(waringIdEnum, "<set-?>");
        this.warningId = waringIdEnum;
    }

    @NotNull
    public String toString() {
        return "WarningAtom(componentType=" + this.componentType.getValue() + ",componentId=" + this.componentId.getValue() + ",warningId=" + this.warningId.getValue() + ")";
    }

    @NotNull
    public final DroneComponentEnum component1() {
        return this.componentType;
    }

    @NotNull
    public final DroneComponentIdEnum component2() {
        return this.componentId;
    }

    @NotNull
    public final WaringIdEnum component3() {
        return this.warningId;
    }

    @NotNull
    public final WarningAtom copy(@NotNull DroneComponentEnum droneComponentEnum, @NotNull DroneComponentIdEnum droneComponentIdEnum, @NotNull WaringIdEnum waringIdEnum) {
        Intrinsics.checkNotNullParameter(droneComponentEnum, "componentType");
        Intrinsics.checkNotNullParameter(droneComponentIdEnum, "componentId");
        Intrinsics.checkNotNullParameter(waringIdEnum, "warningId");
        return new WarningAtom(droneComponentEnum, droneComponentIdEnum, waringIdEnum);
    }

    public int hashCode() {
        return this.warningId.hashCode() + ((this.componentId.hashCode() + (this.componentType.hashCode() * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WarningAtom)) {
            return false;
        }
        WarningAtom warningAtom = (WarningAtom) obj;
        return this.componentType == warningAtom.componentType && this.componentId == warningAtom.componentId && this.warningId == warningAtom.warningId;
    }
}
