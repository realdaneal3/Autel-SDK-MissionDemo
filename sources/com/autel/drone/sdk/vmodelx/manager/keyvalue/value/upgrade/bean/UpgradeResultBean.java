package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.ResponseResultEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.UpgradeErrorTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeResultBean;", "", "errCode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;", "errDesc", "", "result", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;Ljava/lang/String;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;)V", "getErrCode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;", "setErrCode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/UpgradeErrorTypeEnum;)V", "getErrDesc", "()Ljava/lang/String;", "setErrDesc", "(Ljava/lang/String;)V", "getResult", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;", "setResult", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeResultBean.class */
public final class UpgradeResultBean {

    @NotNull
    private UpgradeErrorTypeEnum errCode;

    @NotNull
    private String errDesc;

    @NotNull
    private ResponseResultEnum result;

    public UpgradeResultBean(@NotNull UpgradeErrorTypeEnum upgradeErrorTypeEnum, @NotNull String str, @NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(upgradeErrorTypeEnum, "errCode");
        Intrinsics.checkNotNullParameter(str, "errDesc");
        Intrinsics.checkNotNullParameter(responseResultEnum, "result");
        this.errCode = upgradeErrorTypeEnum;
        this.errDesc = str;
        this.result = responseResultEnum;
    }

    public /* synthetic */ UpgradeResultBean(UpgradeErrorTypeEnum upgradeErrorTypeEnum, String str, ResponseResultEnum responseResultEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UpgradeErrorTypeEnum.UPGRADE_ERR_NONE : upgradeErrorTypeEnum, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? ResponseResultEnum.UNKNOWN : responseResultEnum);
    }

    public static /* synthetic */ UpgradeResultBean copy$default(UpgradeResultBean upgradeResultBean, UpgradeErrorTypeEnum upgradeErrorTypeEnum, String str, ResponseResultEnum responseResultEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            upgradeErrorTypeEnum = upgradeResultBean.errCode;
        }
        if ((i & 2) != 0) {
            str = upgradeResultBean.errDesc;
        }
        if ((i & 4) != 0) {
            responseResultEnum = upgradeResultBean.result;
        }
        return upgradeResultBean.copy(upgradeErrorTypeEnum, str, responseResultEnum);
    }

    public UpgradeResultBean() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final UpgradeErrorTypeEnum getErrCode() {
        return this.errCode;
    }

    public final void setErrCode(@NotNull UpgradeErrorTypeEnum upgradeErrorTypeEnum) {
        Intrinsics.checkNotNullParameter(upgradeErrorTypeEnum, "<set-?>");
        this.errCode = upgradeErrorTypeEnum;
    }

    @NotNull
    public final String getErrDesc() {
        return this.errDesc;
    }

    public final void setErrDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errDesc = str;
    }

    @NotNull
    public final ResponseResultEnum getResult() {
        return this.result;
    }

    public final void setResult(@NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(responseResultEnum, "<set-?>");
        this.result = responseResultEnum;
    }

    @NotNull
    public final UpgradeErrorTypeEnum component1() {
        return this.errCode;
    }

    @NotNull
    public final String component2() {
        return this.errDesc;
    }

    @NotNull
    public final ResponseResultEnum component3() {
        return this.result;
    }

    @NotNull
    public final UpgradeResultBean copy(@NotNull UpgradeErrorTypeEnum upgradeErrorTypeEnum, @NotNull String str, @NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(upgradeErrorTypeEnum, "errCode");
        Intrinsics.checkNotNullParameter(str, "errDesc");
        Intrinsics.checkNotNullParameter(responseResultEnum, "result");
        return new UpgradeResultBean(upgradeErrorTypeEnum, str, responseResultEnum);
    }

    @NotNull
    public String toString() {
        return "UpgradeResultBean(errCode=" + this.errCode + ", errDesc=" + this.errDesc + ", result=" + this.result + ")";
    }

    public int hashCode() {
        return this.result.hashCode() + ((this.errDesc.hashCode() + (this.errCode.hashCode() * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeResultBean)) {
            return false;
        }
        UpgradeResultBean upgradeResultBean = (UpgradeResultBean) obj;
        return this.errCode == upgradeResultBean.errCode && Intrinsics.areEqual(this.errDesc, upgradeResultBean.errDesc) && this.result == upgradeResultBean.result;
    }
}
