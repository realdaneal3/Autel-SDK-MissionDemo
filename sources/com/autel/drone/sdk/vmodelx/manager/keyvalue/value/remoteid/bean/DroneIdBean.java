package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.MarketEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.RegionEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/DroneIdBean;", "", "market", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/MarketEnum;", "region", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;", "droneId", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/MarketEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;Ljava/lang/String;)V", "getDroneId", "()Ljava/lang/String;", "setDroneId", "(Ljava/lang/String;)V", "getMarket", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/MarketEnum;", "setMarket", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/MarketEnum;)V", "getRegion", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;", "setRegion", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/DroneIdBean.class */
public final class DroneIdBean {

    @NotNull
    private MarketEnum market;

    @NotNull
    private RegionEnum region;

    @Nullable
    private String droneId;

    public DroneIdBean(@NotNull MarketEnum marketEnum, @NotNull RegionEnum regionEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(marketEnum, "market");
        Intrinsics.checkNotNullParameter(regionEnum, "region");
        this.market = marketEnum;
        this.region = regionEnum;
        this.droneId = str;
    }

    public /* synthetic */ DroneIdBean(MarketEnum marketEnum, RegionEnum regionEnum, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MarketEnum.UNKNOWN : marketEnum, (i & 2) != 0 ? RegionEnum.UNKNOWN : regionEnum, (i & 4) != 0 ? null : str);
    }

    public static /* synthetic */ DroneIdBean copy$default(DroneIdBean droneIdBean, MarketEnum marketEnum, RegionEnum regionEnum, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            marketEnum = droneIdBean.market;
        }
        if ((i & 2) != 0) {
            regionEnum = droneIdBean.region;
        }
        if ((i & 4) != 0) {
            str = droneIdBean.droneId;
        }
        return droneIdBean.copy(marketEnum, regionEnum, str);
    }

    public DroneIdBean() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final MarketEnum getMarket() {
        return this.market;
    }

    public final void setMarket(@NotNull MarketEnum marketEnum) {
        Intrinsics.checkNotNullParameter(marketEnum, "<set-?>");
        this.market = marketEnum;
    }

    @NotNull
    public final RegionEnum getRegion() {
        return this.region;
    }

    public final void setRegion(@NotNull RegionEnum regionEnum) {
        Intrinsics.checkNotNullParameter(regionEnum, "<set-?>");
        this.region = regionEnum;
    }

    @Nullable
    public final String getDroneId() {
        return this.droneId;
    }

    public final void setDroneId(@Nullable String str) {
        this.droneId = str;
    }

    @NotNull
    public final MarketEnum component1() {
        return this.market;
    }

    @NotNull
    public final RegionEnum component2() {
        return this.region;
    }

    @Nullable
    public final String component3() {
        return this.droneId;
    }

    @NotNull
    public final DroneIdBean copy(@NotNull MarketEnum marketEnum, @NotNull RegionEnum regionEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(marketEnum, "market");
        Intrinsics.checkNotNullParameter(regionEnum, "region");
        return new DroneIdBean(marketEnum, regionEnum, str);
    }

    @NotNull
    public String toString() {
        return "DroneIdBean(market=" + this.market + ", region=" + this.region + ", droneId=" + this.droneId + ")";
    }

    public int hashCode() {
        int iHashCode = (this.region.hashCode() + (this.market.hashCode() * 31)) * 31;
        String str = this.droneId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DroneIdBean)) {
            return false;
        }
        DroneIdBean droneIdBean = (DroneIdBean) obj;
        return this.market == droneIdBean.market && this.region == droneIdBean.region && Intrinsics.areEqual(this.droneId, droneIdBean.droneId);
    }
}
