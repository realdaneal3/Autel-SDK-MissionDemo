package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums.LocationTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/HomeLocation;", "", "latitude", "", "longitude", "height", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/LocationTypeEnum;", "(JJJLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/LocationTypeEnum;)V", "getHeight", "()J", "setHeight", "(J)V", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/LocationTypeEnum;", "setType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/LocationTypeEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/HomeLocation.class */
public final class HomeLocation {
    private long latitude;
    private long longitude;
    private long height;

    @NotNull
    private LocationTypeEnum type;

    public HomeLocation(long j, long j2, long j3, @NotNull LocationTypeEnum locationTypeEnum) {
        Intrinsics.checkNotNullParameter(locationTypeEnum, "type");
        this.latitude = j;
        this.longitude = j2;
        this.height = j3;
        this.type = locationTypeEnum;
    }

    public /* synthetic */ HomeLocation(long j, long j2, long j3, LocationTypeEnum locationTypeEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? LocationTypeEnum.UNKNOWN : locationTypeEnum);
    }

    public static /* synthetic */ HomeLocation copy$default(HomeLocation homeLocation, long j, long j2, long j3, LocationTypeEnum locationTypeEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            j = homeLocation.latitude;
        }
        if ((i & 2) != 0) {
            j2 = homeLocation.longitude;
        }
        if ((i & 4) != 0) {
            j3 = homeLocation.height;
        }
        if ((i & 8) != 0) {
            locationTypeEnum = homeLocation.type;
        }
        return homeLocation.copy(j, j2, j3, locationTypeEnum);
    }

    public HomeLocation() {
        this(0L, 0L, 0L, null, 15, null);
    }

    public final long getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(long j) {
        this.latitude = j;
    }

    public final long getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(long j) {
        this.longitude = j;
    }

    public final long getHeight() {
        return this.height;
    }

    public final void setHeight(long j) {
        this.height = j;
    }

    @NotNull
    public final LocationTypeEnum getType() {
        return this.type;
    }

    public final void setType(@NotNull LocationTypeEnum locationTypeEnum) {
        Intrinsics.checkNotNullParameter(locationTypeEnum, "<set-?>");
        this.type = locationTypeEnum;
    }

    public final long component1() {
        return this.latitude;
    }

    public final long component2() {
        return this.longitude;
    }

    public final long component3() {
        return this.height;
    }

    @NotNull
    public final LocationTypeEnum component4() {
        return this.type;
    }

    @NotNull
    public final HomeLocation copy(long j, long j2, long j3, @NotNull LocationTypeEnum locationTypeEnum) {
        Intrinsics.checkNotNullParameter(locationTypeEnum, "type");
        return new HomeLocation(j, j2, j3, locationTypeEnum);
    }

    @NotNull
    public String toString() {
        long j = this.latitude;
        long j2 = this.longitude;
        long j3 = this.height;
        LocationTypeEnum locationTypeEnum = this.type;
        return "HomeLocation(latitude=" + j + ", longitude=" + j + ", height=" + j2 + ", type=" + j + ")";
    }

    public int hashCode() {
        return this.type.hashCode() + ((Long.hashCode(this.height) + ((Long.hashCode(this.longitude) + (Long.hashCode(this.latitude) * 31)) * 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeLocation)) {
            return false;
        }
        HomeLocation homeLocation = (HomeLocation) obj;
        return this.latitude == homeLocation.latitude && this.longitude == homeLocation.longitude && this.height == homeLocation.height && this.type == homeLocation.type;
    }
}
