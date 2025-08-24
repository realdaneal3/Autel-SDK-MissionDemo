package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums.AirLinkDeviceTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/AirlinkMatchCostTimeBean;", "", "deviceType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkDeviceTypeEnum;", "costTime", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkDeviceTypeEnum;I)V", "getCostTime", "()I", "setCostTime", "(I)V", "getDeviceType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkDeviceTypeEnum;", "setDeviceType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/AirLinkDeviceTypeEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/bean/AirlinkMatchCostTimeBean.class */
public final class AirlinkMatchCostTimeBean {

    @NotNull
    private AirLinkDeviceTypeEnum deviceType;
    private int costTime;

    public AirlinkMatchCostTimeBean(@NotNull AirLinkDeviceTypeEnum airLinkDeviceTypeEnum, int i) {
        Intrinsics.checkNotNullParameter(airLinkDeviceTypeEnum, "deviceType");
        this.deviceType = airLinkDeviceTypeEnum;
        this.costTime = i;
    }

    public /* synthetic */ AirlinkMatchCostTimeBean(AirLinkDeviceTypeEnum airLinkDeviceTypeEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AirLinkDeviceTypeEnum.UNKNOWN : airLinkDeviceTypeEnum, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ AirlinkMatchCostTimeBean copy$default(AirlinkMatchCostTimeBean airlinkMatchCostTimeBean, AirLinkDeviceTypeEnum airLinkDeviceTypeEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            airLinkDeviceTypeEnum = airlinkMatchCostTimeBean.deviceType;
        }
        if ((i2 & 2) != 0) {
            i = airlinkMatchCostTimeBean.costTime;
        }
        return airlinkMatchCostTimeBean.copy(airLinkDeviceTypeEnum, i);
    }

    public AirlinkMatchCostTimeBean() {
        this(null, 0, 3, null);
    }

    @NotNull
    public final AirLinkDeviceTypeEnum getDeviceType() {
        return this.deviceType;
    }

    public final void setDeviceType(@NotNull AirLinkDeviceTypeEnum airLinkDeviceTypeEnum) {
        Intrinsics.checkNotNullParameter(airLinkDeviceTypeEnum, "<set-?>");
        this.deviceType = airLinkDeviceTypeEnum;
    }

    public final int getCostTime() {
        return this.costTime;
    }

    public final void setCostTime(int i) {
        this.costTime = i;
    }

    @NotNull
    public final AirLinkDeviceTypeEnum component1() {
        return this.deviceType;
    }

    public final int component2() {
        return this.costTime;
    }

    @NotNull
    public final AirlinkMatchCostTimeBean copy(@NotNull AirLinkDeviceTypeEnum airLinkDeviceTypeEnum, int i) {
        Intrinsics.checkNotNullParameter(airLinkDeviceTypeEnum, "deviceType");
        return new AirlinkMatchCostTimeBean(airLinkDeviceTypeEnum, i);
    }

    @NotNull
    public String toString() {
        return "AirlinkMatchCostTimeBean(deviceType=" + this.deviceType + ", costTime=" + this.costTime + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.costTime) + (this.deviceType.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AirlinkMatchCostTimeBean)) {
            return false;
        }
        AirlinkMatchCostTimeBean airlinkMatchCostTimeBean = (AirlinkMatchCostTimeBean) obj;
        return this.deviceType == airlinkMatchCostTimeBean.deviceType && this.costTime == airlinkMatchCostTimeBean.costTime;
    }
}
