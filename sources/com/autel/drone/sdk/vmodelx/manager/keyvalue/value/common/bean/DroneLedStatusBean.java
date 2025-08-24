package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums.DroneLedTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneLedStatusBean;", "", "ledType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedTypeEnum;", "ledStatus", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedStatusEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedTypeEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedStatusEnum;)V", "getLedStatus", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedStatusEnum;", "setLedStatus", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedStatusEnum;)V", "getLedType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedTypeEnum;", "setLedType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneLedTypeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/bean/DroneLedStatusBean.class */
public final class DroneLedStatusBean {

    @NotNull
    private DroneLedTypeEnum ledType;

    @NotNull
    private DroneLedStatusEnum ledStatus;

    public DroneLedStatusBean(@NotNull DroneLedTypeEnum droneLedTypeEnum, @NotNull DroneLedStatusEnum droneLedStatusEnum) {
        Intrinsics.checkNotNullParameter(droneLedTypeEnum, "ledType");
        Intrinsics.checkNotNullParameter(droneLedStatusEnum, "ledStatus");
        this.ledType = droneLedTypeEnum;
        this.ledStatus = droneLedStatusEnum;
    }

    public /* synthetic */ DroneLedStatusBean(DroneLedTypeEnum droneLedTypeEnum, DroneLedStatusEnum droneLedStatusEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DroneLedTypeEnum.NONE : droneLedTypeEnum, (i & 2) != 0 ? DroneLedStatusEnum.CLOSE : droneLedStatusEnum);
    }

    public static /* synthetic */ DroneLedStatusBean copy$default(DroneLedStatusBean droneLedStatusBean, DroneLedTypeEnum droneLedTypeEnum, DroneLedStatusEnum droneLedStatusEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            droneLedTypeEnum = droneLedStatusBean.ledType;
        }
        if ((i & 2) != 0) {
            droneLedStatusEnum = droneLedStatusBean.ledStatus;
        }
        return droneLedStatusBean.copy(droneLedTypeEnum, droneLedStatusEnum);
    }

    public DroneLedStatusBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final DroneLedTypeEnum getLedType() {
        return this.ledType;
    }

    public final void setLedType(@NotNull DroneLedTypeEnum droneLedTypeEnum) {
        Intrinsics.checkNotNullParameter(droneLedTypeEnum, "<set-?>");
        this.ledType = droneLedTypeEnum;
    }

    @NotNull
    public final DroneLedStatusEnum getLedStatus() {
        return this.ledStatus;
    }

    public final void setLedStatus(@NotNull DroneLedStatusEnum droneLedStatusEnum) {
        Intrinsics.checkNotNullParameter(droneLedStatusEnum, "<set-?>");
        this.ledStatus = droneLedStatusEnum;
    }

    @NotNull
    public final DroneLedTypeEnum component1() {
        return this.ledType;
    }

    @NotNull
    public final DroneLedStatusEnum component2() {
        return this.ledStatus;
    }

    @NotNull
    public final DroneLedStatusBean copy(@NotNull DroneLedTypeEnum droneLedTypeEnum, @NotNull DroneLedStatusEnum droneLedStatusEnum) {
        Intrinsics.checkNotNullParameter(droneLedTypeEnum, "ledType");
        Intrinsics.checkNotNullParameter(droneLedStatusEnum, "ledStatus");
        return new DroneLedStatusBean(droneLedTypeEnum, droneLedStatusEnum);
    }

    @NotNull
    public String toString() {
        return "DroneLedStatusBean(ledType=" + this.ledType + ", ledStatus=" + this.ledStatus + ")";
    }

    public int hashCode() {
        return this.ledStatus.hashCode() + (this.ledType.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneLedStatusBean)) {
            return false;
        }
        DroneLedStatusBean droneLedStatusBean = (DroneLedStatusBean) obj;
        return this.ledType == droneLedStatusBean.ledType && this.ledStatus == droneLedStatusBean.ledStatus;
    }
}
