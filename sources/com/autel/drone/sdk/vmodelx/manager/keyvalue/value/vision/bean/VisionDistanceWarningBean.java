package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean;

import com.autel.drone.sdk.pbprotocol.interaction.annotation.ConvertName;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.enums.VisionSensorPositionEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��,\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionDistanceWarningBean;", "", "obstacleDistance", "", "position", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "(FLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;)V", "getObstacleDistance", "()F", "setObstacleDistance", "(F)V", "getPosition", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "setPosition", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionDistanceWarningBean.class */
public final class VisionDistanceWarningBean {

    @ConvertName("obstaceDistance")
    private float obstacleDistance;

    @NotNull
    private VisionSensorPositionEnum position;

    public VisionDistanceWarningBean(float f, @NotNull VisionSensorPositionEnum visionSensorPositionEnum) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        this.obstacleDistance = f;
        this.position = visionSensorPositionEnum;
    }

    public /* synthetic */ VisionDistanceWarningBean(float f, VisionSensorPositionEnum visionSensorPositionEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? VisionSensorPositionEnum.FRONT : visionSensorPositionEnum);
    }

    public static /* synthetic */ VisionDistanceWarningBean copy$default(VisionDistanceWarningBean visionDistanceWarningBean, float f, VisionSensorPositionEnum visionSensorPositionEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            f = visionDistanceWarningBean.obstacleDistance;
        }
        if ((i & 2) != 0) {
            visionSensorPositionEnum = visionDistanceWarningBean.position;
        }
        return visionDistanceWarningBean.copy(f, visionSensorPositionEnum);
    }

    public VisionDistanceWarningBean() {
        this(0.0f, null, 3, null);
    }

    public final float getObstacleDistance() {
        return this.obstacleDistance;
    }

    public final void setObstacleDistance(float f) {
        this.obstacleDistance = f;
    }

    @NotNull
    public final VisionSensorPositionEnum getPosition() {
        return this.position;
    }

    public final void setPosition(@NotNull VisionSensorPositionEnum visionSensorPositionEnum) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "<set-?>");
        this.position = visionSensorPositionEnum;
    }

    public final float component1() {
        return this.obstacleDistance;
    }

    @NotNull
    public final VisionSensorPositionEnum component2() {
        return this.position;
    }

    @NotNull
    public final VisionDistanceWarningBean copy(float f, @NotNull VisionSensorPositionEnum visionSensorPositionEnum) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        return new VisionDistanceWarningBean(f, visionSensorPositionEnum);
    }

    @NotNull
    public String toString() {
        return "VisionDistanceWarningBean(obstacleDistance=" + this.obstacleDistance + ", position=" + this.position + ")";
    }

    public int hashCode() {
        return this.position.hashCode() + (Float.hashCode(this.obstacleDistance) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisionDistanceWarningBean)) {
            return false;
        }
        VisionDistanceWarningBean visionDistanceWarningBean = (VisionDistanceWarningBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.obstacleDistance), Float.valueOf(visionDistanceWarningBean.obstacleDistance)) && this.position == visionDistanceWarningBean.position;
    }
}
