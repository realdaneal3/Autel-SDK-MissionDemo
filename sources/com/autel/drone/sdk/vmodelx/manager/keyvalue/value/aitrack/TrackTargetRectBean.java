package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aitrack;

import com.autel.base.proguard.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aitrack/TrackTargetRectBean;", "", "startX", "", "startY", "width", "height", "(FFFF)V", "getHeight", "()F", "getStartX", "getStartY", "getWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aitrack/TrackTargetRectBean.class */
public final class TrackTargetRectBean {
    private final float startX;
    private final float startY;
    private final float width;
    private final float height;

    public TrackTargetRectBean(float f, float f2, float f3, float f4) {
        this.startX = f;
        this.startY = f2;
        this.width = f3;
        this.height = f4;
    }

    public /* synthetic */ TrackTargetRectBean(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }

    public static /* synthetic */ TrackTargetRectBean copy$default(TrackTargetRectBean trackTargetRectBean, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = trackTargetRectBean.startX;
        }
        if ((i & 2) != 0) {
            f2 = trackTargetRectBean.startY;
        }
        if ((i & 4) != 0) {
            f3 = trackTargetRectBean.width;
        }
        if ((i & 8) != 0) {
            f4 = trackTargetRectBean.height;
        }
        return trackTargetRectBean.copy(f, f2, f3, f4);
    }

    public TrackTargetRectBean() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final float getStartX() {
        return this.startX;
    }

    public final float getStartY() {
        return this.startY;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float component1() {
        return this.startX;
    }

    public final float component2() {
        return this.startY;
    }

    public final float component3() {
        return this.width;
    }

    public final float component4() {
        return this.height;
    }

    @NotNull
    public final TrackTargetRectBean copy(float f, float f2, float f3, float f4) {
        return new TrackTargetRectBean(f, f2, f3, f4);
    }

    @NotNull
    public String toString() {
        return "TrackTargetRectBean(startX=" + this.startX + ", startY=" + this.startY + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.height) + y.a(this.width, y.a(this.startY, Float.hashCode(this.startX) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackTargetRectBean)) {
            return false;
        }
        TrackTargetRectBean trackTargetRectBean = (TrackTargetRectBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.startX), Float.valueOf(trackTargetRectBean.startX)) && Intrinsics.areEqual(Float.valueOf(this.startY), Float.valueOf(trackTargetRectBean.startY)) && Intrinsics.areEqual(Float.valueOf(this.width), Float.valueOf(trackTargetRectBean.width)) && Intrinsics.areEqual(Float.valueOf(this.height), Float.valueOf(trackTargetRectBean.height));
    }
}
