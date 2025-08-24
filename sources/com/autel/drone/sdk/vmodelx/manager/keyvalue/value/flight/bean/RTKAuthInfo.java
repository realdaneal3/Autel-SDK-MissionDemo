package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/RTKAuthInfo;", "", "account", "", "password", "deviceId", "deviceType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccount", "()Ljava/lang/String;", "setAccount", "(Ljava/lang/String;)V", "getDeviceId", "setDeviceId", "getDeviceType", "setDeviceType", "getPassword", "setPassword", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/RTKAuthInfo.class */
public final class RTKAuthInfo {

    @Nullable
    private String account;

    @Nullable
    private String password;

    @Nullable
    private String deviceId;

    @Nullable
    private String deviceType;

    public RTKAuthInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.account = str;
        this.password = str2;
        this.deviceId = str3;
        this.deviceType = str4;
    }

    public /* synthetic */ RTKAuthInfo(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ RTKAuthInfo copy$default(RTKAuthInfo rTKAuthInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rTKAuthInfo.account;
        }
        if ((i & 2) != 0) {
            str2 = rTKAuthInfo.password;
        }
        if ((i & 4) != 0) {
            str3 = rTKAuthInfo.deviceId;
        }
        if ((i & 8) != 0) {
            str4 = rTKAuthInfo.deviceType;
        }
        return rTKAuthInfo.copy(str, str2, str3, str4);
    }

    public RTKAuthInfo() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final String getAccount() {
        return this.account;
    }

    public final void setAccount(@Nullable String str) {
        this.account = str;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(@Nullable String str) {
        this.password = str;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    @Nullable
    public final String component1() {
        return this.account;
    }

    @Nullable
    public final String component2() {
        return this.password;
    }

    @Nullable
    public final String component3() {
        return this.deviceId;
    }

    @Nullable
    public final String component4() {
        return this.deviceType;
    }

    @NotNull
    public final RTKAuthInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new RTKAuthInfo(str, str2, str3, str4);
    }

    @NotNull
    public String toString() {
        return "RTKAuthInfo(account=" + this.account + ", password=" + this.password + ", deviceId=" + this.deviceId + ", deviceType=" + this.deviceType + ")";
    }

    public int hashCode() {
        String str = this.account;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.password;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceType;
        return iHashCode3 + (str4 == null ? 0 : str4.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RTKAuthInfo)) {
            return false;
        }
        RTKAuthInfo rTKAuthInfo = (RTKAuthInfo) obj;
        return Intrinsics.areEqual(this.account, rTKAuthInfo.account) && Intrinsics.areEqual(this.password, rTKAuthInfo.password) && Intrinsics.areEqual(this.deviceId, rTKAuthInfo.deviceId) && Intrinsics.areEqual(this.deviceType, rTKAuthInfo.deviceType);
    }
}
