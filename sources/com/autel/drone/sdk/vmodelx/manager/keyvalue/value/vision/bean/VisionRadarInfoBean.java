package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.enums.VisionSensorPositionEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0019\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRadarInfoBean;", "", "timeStamp", "", "position", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "distances", "", "", "(JLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;Ljava/util/List;)V", "getDistances", "()Ljava/util/List;", "setDistances", "(Ljava/util/List;)V", "getPosition", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "setPosition", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;)V", "getTimeStamp", "()J", "setTimeStamp", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionRadarInfoBean.class */
public final class VisionRadarInfoBean {
    private long timeStamp;

    @NotNull
    private VisionSensorPositionEnum position;

    @Nullable
    private List<Float> distances;

    public VisionRadarInfoBean(long j, @NotNull VisionSensorPositionEnum visionSensorPositionEnum, @Nullable List<Float> list) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        this.timeStamp = j;
        this.position = visionSensorPositionEnum;
        this.distances = list;
    }

    public /* synthetic */ VisionRadarInfoBean(long j, VisionSensorPositionEnum visionSensorPositionEnum, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? VisionSensorPositionEnum.FRONT : visionSensorPositionEnum, (i & 4) != 0 ? null : list);
    }

    public static /* synthetic */ VisionRadarInfoBean copy$default(VisionRadarInfoBean visionRadarInfoBean, long j, VisionSensorPositionEnum visionSensorPositionEnum, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = visionRadarInfoBean.timeStamp;
        }
        if ((i & 2) != 0) {
            visionSensorPositionEnum = visionRadarInfoBean.position;
        }
        if ((i & 4) != 0) {
            list = visionRadarInfoBean.distances;
        }
        return visionRadarInfoBean.copy(j, visionSensorPositionEnum, list);
    }

    public VisionRadarInfoBean() {
        this(0L, null, null, 7, null);
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    @NotNull
    public final VisionSensorPositionEnum getPosition() {
        return this.position;
    }

    public final void setPosition(@NotNull VisionSensorPositionEnum visionSensorPositionEnum) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "<set-?>");
        this.position = visionSensorPositionEnum;
    }

    @Nullable
    public final List<Float> getDistances() {
        return this.distances;
    }

    public final void setDistances(@Nullable List<Float> list) {
        this.distances = list;
    }

    public final long component1() {
        return this.timeStamp;
    }

    @NotNull
    public final VisionSensorPositionEnum component2() {
        return this.position;
    }

    @Nullable
    public final List<Float> component3() {
        return this.distances;
    }

    @NotNull
    public final VisionRadarInfoBean copy(long j, @NotNull VisionSensorPositionEnum visionSensorPositionEnum, @Nullable List<Float> list) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        return new VisionRadarInfoBean(j, visionSensorPositionEnum, list);
    }

    @NotNull
    public String toString() {
        long j = this.timeStamp;
        VisionSensorPositionEnum visionSensorPositionEnum = this.position;
        List<Float> list = this.distances;
        return "VisionRadarInfoBean(timeStamp=" + j + ", position=" + j + ", distances=" + visionSensorPositionEnum + ")";
    }

    public int hashCode() {
        int iHashCode = (this.position.hashCode() + (Long.hashCode(this.timeStamp) * 31)) * 31;
        List<Float> list = this.distances;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisionRadarInfoBean)) {
            return false;
        }
        VisionRadarInfoBean visionRadarInfoBean = (VisionRadarInfoBean) obj;
        return this.timeStamp == visionRadarInfoBean.timeStamp && this.position == visionRadarInfoBean.position && Intrinsics.areEqual(this.distances, visionRadarInfoBean.distances);
    }
}
