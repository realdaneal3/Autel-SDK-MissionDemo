package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018��2\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020��2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/NoFlyQzoneBean;", "", "countryCode", "", "fileMd5", "(Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "getFileMd5", "setFileMd5", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/NoFlyQzoneBean.class */
public final class NoFlyQzoneBean {

    @Nullable
    private String countryCode;

    @Nullable
    private String fileMd5;

    public NoFlyQzoneBean(@Nullable String str, @Nullable String str2) {
        this.countryCode = str;
        this.fileMd5 = str2;
    }

    public /* synthetic */ NoFlyQzoneBean(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ NoFlyQzoneBean copy$default(NoFlyQzoneBean noFlyQzoneBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noFlyQzoneBean.countryCode;
        }
        if ((i & 2) != 0) {
            str2 = noFlyQzoneBean.fileMd5;
        }
        return noFlyQzoneBean.copy(str, str2);
    }

    public NoFlyQzoneBean() {
        this(null, null, 3, null);
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final void setCountryCode(@Nullable String str) {
        this.countryCode = str;
    }

    @Nullable
    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final void setFileMd5(@Nullable String str) {
        this.fileMd5 = str;
    }

    @Nullable
    public final String component1() {
        return this.countryCode;
    }

    @Nullable
    public final String component2() {
        return this.fileMd5;
    }

    @NotNull
    public final NoFlyQzoneBean copy(@Nullable String str, @Nullable String str2) {
        return new NoFlyQzoneBean(str, str2);
    }

    @NotNull
    public String toString() {
        return "NoFlyQzoneBean(countryCode=" + this.countryCode + ", fileMd5=" + this.fileMd5 + ")";
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fileMd5;
        return iHashCode + (str2 == null ? 0 : str2.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoFlyQzoneBean)) {
            return false;
        }
        NoFlyQzoneBean noFlyQzoneBean = (NoFlyQzoneBean) obj;
        return Intrinsics.areEqual(this.countryCode, noFlyQzoneBean.countryCode) && Intrinsics.areEqual(this.fileMd5, noFlyQzoneBean.fileMd5);
    }
}
