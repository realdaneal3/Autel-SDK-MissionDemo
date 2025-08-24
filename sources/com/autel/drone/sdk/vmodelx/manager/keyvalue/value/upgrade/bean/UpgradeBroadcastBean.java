package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.upgrade.enums.ResponseResultEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeBroadcastBean;", "", "componentType", "", "componentID", "type", "result", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;", "(IIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;)V", "getComponentID", "()I", "setComponentID", "(I)V", "getComponentType", "setComponentType", "getResult", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;", "setResult", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/enums/ResponseResultEnum;)V", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/upgrade/bean/UpgradeBroadcastBean.class */
public final class UpgradeBroadcastBean {
    private int componentType;
    private int componentID;
    private int type;

    @NotNull
    private ResponseResultEnum result;

    public UpgradeBroadcastBean(int i, int i2, int i3, @NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(responseResultEnum, "result");
        this.componentType = i;
        this.componentID = i2;
        this.type = i3;
        this.result = responseResultEnum;
    }

    public /* synthetic */ UpgradeBroadcastBean(int i, int i2, int i3, ResponseResultEnum responseResultEnum, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? ResponseResultEnum.UNKNOWN : responseResultEnum);
    }

    public static /* synthetic */ UpgradeBroadcastBean copy$default(UpgradeBroadcastBean upgradeBroadcastBean, int i, int i2, int i3, ResponseResultEnum responseResultEnum, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = upgradeBroadcastBean.componentType;
        }
        if ((i4 & 2) != 0) {
            i2 = upgradeBroadcastBean.componentID;
        }
        if ((i4 & 4) != 0) {
            i3 = upgradeBroadcastBean.type;
        }
        if ((i4 & 8) != 0) {
            responseResultEnum = upgradeBroadcastBean.result;
        }
        return upgradeBroadcastBean.copy(i, i2, i3, responseResultEnum);
    }

    public UpgradeBroadcastBean() {
        this(0, 0, 0, null, 15, null);
    }

    public final int getComponentType() {
        return this.componentType;
    }

    public final void setComponentType(int i) {
        this.componentType = i;
    }

    public final int getComponentID() {
        return this.componentID;
    }

    public final void setComponentID(int i) {
        this.componentID = i;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public final ResponseResultEnum getResult() {
        return this.result;
    }

    public final void setResult(@NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(responseResultEnum, "<set-?>");
        this.result = responseResultEnum;
    }

    public final int component1() {
        return this.componentType;
    }

    public final int component2() {
        return this.componentID;
    }

    public final int component3() {
        return this.type;
    }

    @NotNull
    public final ResponseResultEnum component4() {
        return this.result;
    }

    @NotNull
    public final UpgradeBroadcastBean copy(int i, int i2, int i3, @NotNull ResponseResultEnum responseResultEnum) {
        Intrinsics.checkNotNullParameter(responseResultEnum, "result");
        return new UpgradeBroadcastBean(i, i2, i3, responseResultEnum);
    }

    @NotNull
    public String toString() {
        return "UpgradeBroadcastBean(componentType=" + this.componentType + ", componentID=" + this.componentID + ", type=" + this.type + ", result=" + this.result + ")";
    }

    public int hashCode() {
        return this.result.hashCode() + r0.a(this.type, r0.a(this.componentID, Integer.hashCode(this.componentType) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeBroadcastBean)) {
            return false;
        }
        UpgradeBroadcastBean upgradeBroadcastBean = (UpgradeBroadcastBean) obj;
        return this.componentType == upgradeBroadcastBean.componentType && this.componentID == upgradeBroadcastBean.componentID && this.type == upgradeBroadcastBean.type && this.result == upgradeBroadcastBean.result;
    }
}
