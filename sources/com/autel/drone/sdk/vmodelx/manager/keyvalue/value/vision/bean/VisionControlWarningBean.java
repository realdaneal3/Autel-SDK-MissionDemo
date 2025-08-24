package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.bean;

import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.enums.VisionDistanceEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.vision.enums.VisionSensorPositionEnum;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��@\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0007\n��\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003JM\u0010-\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionControlWarningBean;", "", "timeStamp", "", "position", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "isSensorWorking", "", "warning", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionDistanceEnum;", "obstaceMinDistance", "", "warnings", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionDistanceWarningBean;", "(JLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionDistanceEnum;FLjava/util/List;)V", "()Z", "setSensorWorking", "(Z)V", "getObstaceMinDistance", "()F", "setObstaceMinDistance", "(F)V", "getPosition", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;", "setPosition", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionSensorPositionEnum;)V", "getTimeStamp", "()J", "setTimeStamp", "(J)V", "getWarning", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionDistanceEnum;", "setWarning", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/enums/VisionDistanceEnum;)V", "getWarnings", "()Ljava/util/List;", "setWarnings", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/vision/bean/VisionControlWarningBean.class */
public final class VisionControlWarningBean {
    private long timeStamp;

    @NotNull
    private VisionSensorPositionEnum position;
    private boolean isSensorWorking;

    @NotNull
    private VisionDistanceEnum warning;
    private float obstaceMinDistance;

    @Nullable
    private List<VisionDistanceWarningBean> warnings;

    public VisionControlWarningBean(long j, @NotNull VisionSensorPositionEnum visionSensorPositionEnum, boolean z, @NotNull VisionDistanceEnum visionDistanceEnum, float f, @Nullable List<VisionDistanceWarningBean> list) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        Intrinsics.checkNotNullParameter(visionDistanceEnum, "warning");
        this.timeStamp = j;
        this.position = visionSensorPositionEnum;
        this.isSensorWorking = z;
        this.warning = visionDistanceEnum;
        this.obstaceMinDistance = f;
        this.warnings = list;
    }

    public /* synthetic */ VisionControlWarningBean(long j, VisionSensorPositionEnum visionSensorPositionEnum, boolean z, VisionDistanceEnum visionDistanceEnum, float f, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? VisionSensorPositionEnum.FRONT : visionSensorPositionEnum, (i & 4) != 0 ? false : z, (i & 8) != 0 ? VisionDistanceEnum.INVALID : visionDistanceEnum, (i & 16) != 0 ? 0.0f : f, (i & 32) != 0 ? null : list);
    }

    public static /* synthetic */ VisionControlWarningBean copy$default(VisionControlWarningBean visionControlWarningBean, long j, VisionSensorPositionEnum visionSensorPositionEnum, boolean z, VisionDistanceEnum visionDistanceEnum, float f, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = visionControlWarningBean.timeStamp;
        }
        if ((i & 2) != 0) {
            visionSensorPositionEnum = visionControlWarningBean.position;
        }
        if ((i & 4) != 0) {
            z = visionControlWarningBean.isSensorWorking;
        }
        if ((i & 8) != 0) {
            visionDistanceEnum = visionControlWarningBean.warning;
        }
        if ((i & 16) != 0) {
            f = visionControlWarningBean.obstaceMinDistance;
        }
        if ((i & 32) != 0) {
            list = visionControlWarningBean.warnings;
        }
        return visionControlWarningBean.copy(j, visionSensorPositionEnum, z, visionDistanceEnum, f, list);
    }

    public VisionControlWarningBean() {
        this(0L, null, false, null, 0.0f, null, 63, null);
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

    public final boolean isSensorWorking() {
        return this.isSensorWorking;
    }

    public final void setSensorWorking(boolean z) {
        this.isSensorWorking = z;
    }

    @NotNull
    public final VisionDistanceEnum getWarning() {
        return this.warning;
    }

    public final void setWarning(@NotNull VisionDistanceEnum visionDistanceEnum) {
        Intrinsics.checkNotNullParameter(visionDistanceEnum, "<set-?>");
        this.warning = visionDistanceEnum;
    }

    public final float getObstaceMinDistance() {
        return this.obstaceMinDistance;
    }

    public final void setObstaceMinDistance(float f) {
        this.obstaceMinDistance = f;
    }

    @Nullable
    public final List<VisionDistanceWarningBean> getWarnings() {
        return this.warnings;
    }

    public final void setWarnings(@Nullable List<VisionDistanceWarningBean> list) {
        this.warnings = list;
    }

    public final long component1() {
        return this.timeStamp;
    }

    @NotNull
    public final VisionSensorPositionEnum component2() {
        return this.position;
    }

    public final boolean component3() {
        return this.isSensorWorking;
    }

    @NotNull
    public final VisionDistanceEnum component4() {
        return this.warning;
    }

    public final float component5() {
        return this.obstaceMinDistance;
    }

    @Nullable
    public final List<VisionDistanceWarningBean> component6() {
        return this.warnings;
    }

    @NotNull
    public final VisionControlWarningBean copy(long j, @NotNull VisionSensorPositionEnum visionSensorPositionEnum, boolean z, @NotNull VisionDistanceEnum visionDistanceEnum, float f, @Nullable List<VisionDistanceWarningBean> list) {
        Intrinsics.checkNotNullParameter(visionSensorPositionEnum, "position");
        Intrinsics.checkNotNullParameter(visionDistanceEnum, "warning");
        return new VisionControlWarningBean(j, visionSensorPositionEnum, z, visionDistanceEnum, f, list);
    }

    @NotNull
    public String toString() {
        long j = this.timeStamp;
        VisionSensorPositionEnum visionSensorPositionEnum = this.position;
        boolean z = this.isSensorWorking;
        VisionDistanceEnum visionDistanceEnum = this.warning;
        float f = this.obstaceMinDistance;
        List<VisionDistanceWarningBean> list = this.warnings;
        return "VisionControlWarningBean(timeStamp=" + j + ", position=" + j + ", isSensorWorking=" + visionSensorPositionEnum + ", warning=" + z + ", obstaceMinDistance=" + visionDistanceEnum + ", warnings=" + f + ")";
    }

    public int hashCode() {
        int iHashCode = (this.position.hashCode() + (Long.hashCode(this.timeStamp) * 31)) * 31;
        boolean z = this.isSensorWorking;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iA = y.a(this.obstaceMinDistance, (this.warning.hashCode() + ((iHashCode + i) * 31)) * 31, 31);
        List<VisionDistanceWarningBean> list = this.warnings;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisionControlWarningBean)) {
            return false;
        }
        VisionControlWarningBean visionControlWarningBean = (VisionControlWarningBean) obj;
        return this.timeStamp == visionControlWarningBean.timeStamp && this.position == visionControlWarningBean.position && this.isSensorWorking == visionControlWarningBean.isSensorWorking && this.warning == visionControlWarningBean.warning && Intrinsics.areEqual(Float.valueOf(this.obstaceMinDistance), Float.valueOf(visionControlWarningBean.obstaceMinDistance)) && Intrinsics.areEqual(this.warnings, visionControlWarningBean.warnings);
    }
}
