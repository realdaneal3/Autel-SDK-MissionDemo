package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpDownBandModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeSwitchUpDownBandBean;", "", "mode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpDownBandModeEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpDownBandModeEnum;)V", "getMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpDownBandModeEnum;", "setMode", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeSwitchUpDownBandBean.class */
public final class UpgradeSwitchUpDownBandBean {

    @NotNull
    private UpDownBandModeEnum mode;

    public UpgradeSwitchUpDownBandBean(@NotNull UpDownBandModeEnum upDownBandModeEnum) {
        Intrinsics.checkNotNullParameter(upDownBandModeEnum, "mode");
        this.mode = upDownBandModeEnum;
    }

    public /* synthetic */ UpgradeSwitchUpDownBandBean(UpDownBandModeEnum upDownBandModeEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UpDownBandModeEnum.UPDOWN_BAND_UNKNOW : upDownBandModeEnum);
    }

    public static /* synthetic */ UpgradeSwitchUpDownBandBean copy$default(UpgradeSwitchUpDownBandBean upgradeSwitchUpDownBandBean, UpDownBandModeEnum upDownBandModeEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            upDownBandModeEnum = upgradeSwitchUpDownBandBean.mode;
        }
        return upgradeSwitchUpDownBandBean.copy(upDownBandModeEnum);
    }

    public UpgradeSwitchUpDownBandBean() {
        this(null, 1, null);
    }

    @NotNull
    public final UpDownBandModeEnum getMode() {
        return this.mode;
    }

    public final void setMode(@NotNull UpDownBandModeEnum upDownBandModeEnum) {
        Intrinsics.checkNotNullParameter(upDownBandModeEnum, "<set-?>");
        this.mode = upDownBandModeEnum;
    }

    @NotNull
    public final UpDownBandModeEnum component1() {
        return this.mode;
    }

    @NotNull
    public final UpgradeSwitchUpDownBandBean copy(@NotNull UpDownBandModeEnum upDownBandModeEnum) {
        Intrinsics.checkNotNullParameter(upDownBandModeEnum, "mode");
        return new UpgradeSwitchUpDownBandBean(upDownBandModeEnum);
    }

    @NotNull
    public String toString() {
        return "UpgradeSwitchUpDownBandBean(mode=" + this.mode + ")";
    }

    public int hashCode() {
        return this.mode.hashCode();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpgradeSwitchUpDownBandBean) && this.mode == ((UpgradeSwitchUpDownBandBean) obj).mode;
    }
}
