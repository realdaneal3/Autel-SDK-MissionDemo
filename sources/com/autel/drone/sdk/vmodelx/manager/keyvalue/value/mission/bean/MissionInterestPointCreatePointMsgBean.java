package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.bean;

import com.autel.base.proguard.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointMsgBean;", "", "startX", "", "startY", "width", "height", "(FFFF)V", "getHeight", "()F", "setHeight", "(F)V", "getStartX", "setStartX", "getStartY", "setStartY", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/bean/MissionInterestPointCreatePointMsgBean.class */
public final class MissionInterestPointCreatePointMsgBean {
    private float startX;
    private float startY;
    private float width;
    private float height;

    public MissionInterestPointCreatePointMsgBean(float f, float f2, float f3, float f4) {
        this.startX = f;
        this.startY = f2;
        this.width = f3;
        this.height = f4;
    }

    public /* synthetic */ MissionInterestPointCreatePointMsgBean(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }

    public static /* synthetic */ MissionInterestPointCreatePointMsgBean copy$default(MissionInterestPointCreatePointMsgBean missionInterestPointCreatePointMsgBean, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = missionInterestPointCreatePointMsgBean.startX;
        }
        if ((i & 2) != 0) {
            f2 = missionInterestPointCreatePointMsgBean.startY;
        }
        if ((i & 4) != 0) {
            f3 = missionInterestPointCreatePointMsgBean.width;
        }
        if ((i & 8) != 0) {
            f4 = missionInterestPointCreatePointMsgBean.height;
        }
        return missionInterestPointCreatePointMsgBean.copy(f, f2, f3, f4);
    }

    public MissionInterestPointCreatePointMsgBean() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final float getStartX() {
        return this.startX;
    }

    public final void setStartX(float f) {
        this.startX = f;
    }

    public final float getStartY() {
        return this.startY;
    }

    public final void setStartY(float f) {
        this.startY = f;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float f) {
        this.height = f;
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
    public final MissionInterestPointCreatePointMsgBean copy(float f, float f2, float f3, float f4) {
        return new MissionInterestPointCreatePointMsgBean(f, f2, f3, f4);
    }

    @NotNull
    public String toString() {
        return "MissionInterestPointCreatePointMsgBean(startX=" + this.startX + ", startY=" + this.startY + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.height) + y.a(this.width, y.a(this.startY, Float.hashCode(this.startX) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionInterestPointCreatePointMsgBean)) {
            return false;
        }
        MissionInterestPointCreatePointMsgBean missionInterestPointCreatePointMsgBean = (MissionInterestPointCreatePointMsgBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.startX), Float.valueOf(missionInterestPointCreatePointMsgBean.startX)) && Intrinsics.areEqual(Float.valueOf(this.startY), Float.valueOf(missionInterestPointCreatePointMsgBean.startY)) && Intrinsics.areEqual(Float.valueOf(this.width), Float.valueOf(missionInterestPointCreatePointMsgBean.width)) && Intrinsics.areEqual(Float.valueOf(this.height), Float.valueOf(missionInterestPointCreatePointMsgBean.height));
    }
}
