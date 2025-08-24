package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PanoramaEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PanoramaShootStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��4\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J;\u0010#\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PanoramaStatusBean;", "", "state", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaShootStatusEnum;", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaEnum;", "totalStep", "", "currentStep", "proportion", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaShootStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaEnum;IIF)V", "getCurrentStep", "()I", "setCurrentStep", "(I)V", "getProportion", "()F", "setProportion", "(F)V", "getState", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaShootStatusEnum;", "setState", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaShootStatusEnum;)V", "getTotalStep", "setTotalStep", "getType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaEnum;", "setType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PanoramaEnum;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PanoramaStatusBean.class */
public final class PanoramaStatusBean {

    @NotNull
    private PanoramaShootStatusEnum state;

    @NotNull
    private PanoramaEnum type;
    private int totalStep;
    private int currentStep;
    private float proportion;

    public PanoramaStatusBean(@NotNull PanoramaShootStatusEnum panoramaShootStatusEnum, @NotNull PanoramaEnum panoramaEnum, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(panoramaShootStatusEnum, "state");
        Intrinsics.checkNotNullParameter(panoramaEnum, "type");
        this.state = panoramaShootStatusEnum;
        this.type = panoramaEnum;
        this.totalStep = i;
        this.currentStep = i2;
        this.proportion = f;
    }

    public /* synthetic */ PanoramaStatusBean(PanoramaShootStatusEnum panoramaShootStatusEnum, PanoramaEnum panoramaEnum, int i, int i2, float f, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? PanoramaShootStatusEnum.UNKNOWN : panoramaShootStatusEnum, (i3 & 2) != 0 ? PanoramaEnum.UNKNOWN : panoramaEnum, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? 0.0f : f);
    }

    public static /* synthetic */ PanoramaStatusBean copy$default(PanoramaStatusBean panoramaStatusBean, PanoramaShootStatusEnum panoramaShootStatusEnum, PanoramaEnum panoramaEnum, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            panoramaShootStatusEnum = panoramaStatusBean.state;
        }
        if ((i3 & 2) != 0) {
            panoramaEnum = panoramaStatusBean.type;
        }
        if ((i3 & 4) != 0) {
            i = panoramaStatusBean.totalStep;
        }
        if ((i3 & 8) != 0) {
            i2 = panoramaStatusBean.currentStep;
        }
        if ((i3 & 16) != 0) {
            f = panoramaStatusBean.proportion;
        }
        return panoramaStatusBean.copy(panoramaShootStatusEnum, panoramaEnum, i, i2, f);
    }

    public PanoramaStatusBean() {
        this(null, null, 0, 0, 0.0f, 31, null);
    }

    @NotNull
    public final PanoramaShootStatusEnum getState() {
        return this.state;
    }

    public final void setState(@NotNull PanoramaShootStatusEnum panoramaShootStatusEnum) {
        Intrinsics.checkNotNullParameter(panoramaShootStatusEnum, "<set-?>");
        this.state = panoramaShootStatusEnum;
    }

    @NotNull
    public final PanoramaEnum getType() {
        return this.type;
    }

    public final void setType(@NotNull PanoramaEnum panoramaEnum) {
        Intrinsics.checkNotNullParameter(panoramaEnum, "<set-?>");
        this.type = panoramaEnum;
    }

    public final int getTotalStep() {
        return this.totalStep;
    }

    public final void setTotalStep(int i) {
        this.totalStep = i;
    }

    public final int getCurrentStep() {
        return this.currentStep;
    }

    public final void setCurrentStep(int i) {
        this.currentStep = i;
    }

    public final float getProportion() {
        return this.proportion;
    }

    public final void setProportion(float f) {
        this.proportion = f;
    }

    @NotNull
    public final PanoramaShootStatusEnum component1() {
        return this.state;
    }

    @NotNull
    public final PanoramaEnum component2() {
        return this.type;
    }

    public final int component3() {
        return this.totalStep;
    }

    public final int component4() {
        return this.currentStep;
    }

    public final float component5() {
        return this.proportion;
    }

    @NotNull
    public final PanoramaStatusBean copy(@NotNull PanoramaShootStatusEnum panoramaShootStatusEnum, @NotNull PanoramaEnum panoramaEnum, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(panoramaShootStatusEnum, "state");
        Intrinsics.checkNotNullParameter(panoramaEnum, "type");
        return new PanoramaStatusBean(panoramaShootStatusEnum, panoramaEnum, i, i2, f);
    }

    @NotNull
    public String toString() {
        return "PanoramaStatusBean(state=" + this.state + ", type=" + this.type + ", totalStep=" + this.totalStep + ", currentStep=" + this.currentStep + ", proportion=" + this.proportion + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.proportion) + r0.a(this.currentStep, r0.a(this.totalStep, (this.type.hashCode() + (this.state.hashCode() * 31)) * 31, 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanoramaStatusBean)) {
            return false;
        }
        PanoramaStatusBean panoramaStatusBean = (PanoramaStatusBean) obj;
        return this.state == panoramaStatusBean.state && this.type == panoramaStatusBean.type && this.totalStep == panoramaStatusBean.totalStep && this.currentStep == panoramaStatusBean.currentStep && Intrinsics.areEqual(Float.valueOf(this.proportion), Float.valueOf(panoramaStatusBean.proportion));
    }
}
