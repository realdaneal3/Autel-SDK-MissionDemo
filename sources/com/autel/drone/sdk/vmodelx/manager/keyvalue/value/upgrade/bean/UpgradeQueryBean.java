package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeClientTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeQueryBean;", "", "clientType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;)V", "getClientType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeClientTypeEnum;", "setClientType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeQueryBean.class */
public final class UpgradeQueryBean {

    @NotNull
    private UpgradeClientTypeEnum clientType;

    public UpgradeQueryBean(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "clientType");
        this.clientType = upgradeClientTypeEnum;
    }

    public /* synthetic */ UpgradeQueryBean(UpgradeClientTypeEnum upgradeClientTypeEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UpgradeClientTypeEnum.CLIENT_TYPE_GND : upgradeClientTypeEnum);
    }

    public static /* synthetic */ UpgradeQueryBean copy$default(UpgradeQueryBean upgradeQueryBean, UpgradeClientTypeEnum upgradeClientTypeEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            upgradeClientTypeEnum = upgradeQueryBean.clientType;
        }
        return upgradeQueryBean.copy(upgradeClientTypeEnum);
    }

    public UpgradeQueryBean() {
        this(null, 1, null);
    }

    @NotNull
    public final UpgradeClientTypeEnum getClientType() {
        return this.clientType;
    }

    public final void setClientType(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "<set-?>");
        this.clientType = upgradeClientTypeEnum;
    }

    @NotNull
    public final UpgradeClientTypeEnum component1() {
        return this.clientType;
    }

    @NotNull
    public final UpgradeQueryBean copy(@NotNull UpgradeClientTypeEnum upgradeClientTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeClientTypeEnum, "clientType");
        return new UpgradeQueryBean(upgradeClientTypeEnum);
    }

    @NotNull
    public String toString() {
        return "UpgradeQueryBean(clientType=" + this.clientType + ")";
    }

    public int hashCode() {
        return this.clientType.hashCode();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpgradeQueryBean) && this.clientType == ((UpgradeQueryBean) obj).clientType;
    }
}
