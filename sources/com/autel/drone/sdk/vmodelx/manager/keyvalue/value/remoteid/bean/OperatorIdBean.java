package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.RegionEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/OperatorIdBean;", "", "operatorIdType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;", "operatorId", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;Ljava/lang/String;)V", "getOperatorId", "()Ljava/lang/String;", "setOperatorId", "(Ljava/lang/String;)V", "getOperatorIdType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;", "setOperatorIdType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RegionEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/OperatorIdBean.class */
public final class OperatorIdBean {

    @NotNull
    private RegionEnum operatorIdType;

    @Nullable
    private String operatorId;

    public OperatorIdBean(@NotNull RegionEnum regionEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(regionEnum, "operatorIdType");
        this.operatorIdType = regionEnum;
        this.operatorId = str;
    }

    public /* synthetic */ OperatorIdBean(RegionEnum regionEnum, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RegionEnum.UNKNOWN : regionEnum, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ OperatorIdBean copy$default(OperatorIdBean operatorIdBean, RegionEnum regionEnum, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            regionEnum = operatorIdBean.operatorIdType;
        }
        if ((i & 2) != 0) {
            str = operatorIdBean.operatorId;
        }
        return operatorIdBean.copy(regionEnum, str);
    }

    public OperatorIdBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final RegionEnum getOperatorIdType() {
        return this.operatorIdType;
    }

    public final void setOperatorIdType(@NotNull RegionEnum regionEnum) {
        Intrinsics.checkNotNullParameter(regionEnum, "<set-?>");
        this.operatorIdType = regionEnum;
    }

    @Nullable
    public final String getOperatorId() {
        return this.operatorId;
    }

    public final void setOperatorId(@Nullable String str) {
        this.operatorId = str;
    }

    @NotNull
    public final RegionEnum component1() {
        return this.operatorIdType;
    }

    @Nullable
    public final String component2() {
        return this.operatorId;
    }

    @NotNull
    public final OperatorIdBean copy(@NotNull RegionEnum regionEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(regionEnum, "operatorIdType");
        return new OperatorIdBean(regionEnum, str);
    }

    @NotNull
    public String toString() {
        return "OperatorIdBean(operatorIdType=" + this.operatorIdType + ", operatorId=" + this.operatorId + ")";
    }

    public int hashCode() {
        int iHashCode = this.operatorIdType.hashCode() * 31;
        String str = this.operatorId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatorIdBean)) {
            return false;
        }
        OperatorIdBean operatorIdBean = (OperatorIdBean) obj;
        return this.operatorIdType == operatorIdBean.operatorIdType && Intrinsics.areEqual(this.operatorId, operatorIdBean.operatorId);
    }
}
