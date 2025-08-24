package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums.RidSelfIdEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/RIDSetSelfIDBean;", "", "selfIDMsgType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;", "selfIDMsg", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;Ljava/lang/String;)V", "getSelfIDMsg", "()Ljava/lang/String;", "setSelfIDMsg", "(Ljava/lang/String;)V", "getSelfIDMsgType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;", "setSelfIDMsgType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/bean/RIDSetSelfIDBean.class */
public final class RIDSetSelfIDBean {

    @NotNull
    private RidSelfIdEnum selfIDMsgType;

    @Nullable
    private String selfIDMsg;

    public RIDSetSelfIDBean(@NotNull RidSelfIdEnum ridSelfIdEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(ridSelfIdEnum, "selfIDMsgType");
        this.selfIDMsgType = ridSelfIdEnum;
        this.selfIDMsg = str;
    }

    public /* synthetic */ RIDSetSelfIDBean(RidSelfIdEnum ridSelfIdEnum, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RidSelfIdEnum.TXT_DESC : ridSelfIdEnum, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ RIDSetSelfIDBean copy$default(RIDSetSelfIDBean rIDSetSelfIDBean, RidSelfIdEnum ridSelfIdEnum, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            ridSelfIdEnum = rIDSetSelfIDBean.selfIDMsgType;
        }
        if ((i & 2) != 0) {
            str = rIDSetSelfIDBean.selfIDMsg;
        }
        return rIDSetSelfIDBean.copy(ridSelfIdEnum, str);
    }

    public RIDSetSelfIDBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final RidSelfIdEnum getSelfIDMsgType() {
        return this.selfIDMsgType;
    }

    public final void setSelfIDMsgType(@NotNull RidSelfIdEnum ridSelfIdEnum) {
        Intrinsics.checkNotNullParameter(ridSelfIdEnum, "<set-?>");
        this.selfIDMsgType = ridSelfIdEnum;
    }

    @Nullable
    public final String getSelfIDMsg() {
        return this.selfIDMsg;
    }

    public final void setSelfIDMsg(@Nullable String str) {
        this.selfIDMsg = str;
    }

    @NotNull
    public final RidSelfIdEnum component1() {
        return this.selfIDMsgType;
    }

    @Nullable
    public final String component2() {
        return this.selfIDMsg;
    }

    @NotNull
    public final RIDSetSelfIDBean copy(@NotNull RidSelfIdEnum ridSelfIdEnum, @Nullable String str) {
        Intrinsics.checkNotNullParameter(ridSelfIdEnum, "selfIDMsgType");
        return new RIDSetSelfIDBean(ridSelfIdEnum, str);
    }

    @NotNull
    public String toString() {
        return "RIDSetSelfIDBean(selfIDMsgType=" + this.selfIDMsgType + ", selfIDMsg=" + this.selfIDMsg + ")";
    }

    public int hashCode() {
        int iHashCode = this.selfIDMsgType.hashCode() * 31;
        String str = this.selfIDMsg;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RIDSetSelfIDBean)) {
            return false;
        }
        RIDSetSelfIDBean rIDSetSelfIDBean = (RIDSetSelfIDBean) obj;
        return this.selfIDMsgType == rIDSetSelfIDBean.selfIDMsgType && Intrinsics.areEqual(this.selfIDMsg, rIDSetSelfIDBean.selfIDMsg);
    }
}
