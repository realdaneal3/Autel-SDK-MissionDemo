package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean;

import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003JE\u0010$\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006+"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectObjectInfoBean;", "", "startX", "", "startY", "width", "height", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "status", "", "(FFFFLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;I)V", "getHeight", "()F", "setHeight", "(F)V", "getStartX", "setStartX", "getStartY", "setStartY", "getStatus", "()I", "setStatus", "(I)V", "getType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "setType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;)V", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/DetectObjectInfoBean.class */
public final class DetectObjectInfoBean {
    private float startX;
    private float startY;
    private float width;
    private float height;

    @NotNull
    private DetectTargetEnum type;
    private int status;

    public DetectObjectInfoBean(float f, float f2, float f3, float f4, @NotNull DetectTargetEnum detectTargetEnum, int i) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "type");
        this.startX = f;
        this.startY = f2;
        this.width = f3;
        this.height = f4;
        this.type = detectTargetEnum;
        this.status = i;
    }

    public /* synthetic */ DetectObjectInfoBean(float f, float f2, float f3, float f4, DetectTargetEnum detectTargetEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0.0f : f2, (i2 & 4) != 0 ? 0.0f : f3, (i2 & 8) != 0 ? 0.0f : f4, (i2 & 16) != 0 ? DetectTargetEnum.UNKNOWN : detectTargetEnum, (i2 & 32) != 0 ? 0 : i);
    }

    public static /* synthetic */ DetectObjectInfoBean copy$default(DetectObjectInfoBean detectObjectInfoBean, float f, float f2, float f3, float f4, DetectTargetEnum detectTargetEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = detectObjectInfoBean.startX;
        }
        if ((i2 & 2) != 0) {
            f2 = detectObjectInfoBean.startY;
        }
        if ((i2 & 4) != 0) {
            f3 = detectObjectInfoBean.width;
        }
        if ((i2 & 8) != 0) {
            f4 = detectObjectInfoBean.height;
        }
        if ((i2 & 16) != 0) {
            detectTargetEnum = detectObjectInfoBean.type;
        }
        if ((i2 & 32) != 0) {
            i = detectObjectInfoBean.status;
        }
        return detectObjectInfoBean.copy(f, f2, f3, f4, detectTargetEnum, i);
    }

    public DetectObjectInfoBean() {
        this(0.0f, 0.0f, 0.0f, 0.0f, null, 0, 63, null);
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

    @NotNull
    public final DetectTargetEnum getType() {
        return this.type;
    }

    public final void setType(@NotNull DetectTargetEnum detectTargetEnum) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "<set-?>");
        this.type = detectTargetEnum;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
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
    public final DetectTargetEnum component5() {
        return this.type;
    }

    public final int component6() {
        return this.status;
    }

    @NotNull
    public final DetectObjectInfoBean copy(float f, float f2, float f3, float f4, @NotNull DetectTargetEnum detectTargetEnum, int i) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "type");
        return new DetectObjectInfoBean(f, f2, f3, f4, detectTargetEnum, i);
    }

    @NotNull
    public String toString() {
        return "DetectObjectInfoBean(startX=" + this.startX + ", startY=" + this.startY + ", width=" + this.width + ", height=" + this.height + ", type=" + this.type + ", status=" + this.status + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + ((this.type.hashCode() + y.a(this.height, y.a(this.width, y.a(this.startY, Float.hashCode(this.startX) * 31, 31), 31), 31)) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectObjectInfoBean)) {
            return false;
        }
        DetectObjectInfoBean detectObjectInfoBean = (DetectObjectInfoBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.startX), Float.valueOf(detectObjectInfoBean.startX)) && Intrinsics.areEqual(Float.valueOf(this.startY), Float.valueOf(detectObjectInfoBean.startY)) && Intrinsics.areEqual(Float.valueOf(this.width), Float.valueOf(detectObjectInfoBean.width)) && Intrinsics.areEqual(Float.valueOf(this.height), Float.valueOf(detectObjectInfoBean.height)) && this.type == detectObjectInfoBean.type && this.status == detectObjectInfoBean.status;
    }
}
