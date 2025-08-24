package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ProfessionalParamInfoBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInitCameraSpecialDataBean;", "", "cameraId", "", "cameraSpecialParameters", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;)V", "getCameraId", "()I", "setCameraId", "(I)V", "getCameraSpecialParameters", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "setCameraSpecialParameters", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/bean/SystemInitCameraSpecialDataBean.class */
public final class SystemInitCameraSpecialDataBean {
    private int cameraId;

    @Nullable
    private ProfessionalParamInfoBean cameraSpecialParameters;

    public SystemInitCameraSpecialDataBean(int i, @Nullable ProfessionalParamInfoBean professionalParamInfoBean) {
        this.cameraId = i;
        this.cameraSpecialParameters = professionalParamInfoBean;
    }

    public /* synthetic */ SystemInitCameraSpecialDataBean(int i, ProfessionalParamInfoBean professionalParamInfoBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : professionalParamInfoBean);
    }

    public static /* synthetic */ SystemInitCameraSpecialDataBean copy$default(SystemInitCameraSpecialDataBean systemInitCameraSpecialDataBean, int i, ProfessionalParamInfoBean professionalParamInfoBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = systemInitCameraSpecialDataBean.cameraId;
        }
        if ((i2 & 2) != 0) {
            professionalParamInfoBean = systemInitCameraSpecialDataBean.cameraSpecialParameters;
        }
        return systemInitCameraSpecialDataBean.copy(i, professionalParamInfoBean);
    }

    public SystemInitCameraSpecialDataBean() {
        this(0, null, 3, null);
    }

    public final int getCameraId() {
        return this.cameraId;
    }

    public final void setCameraId(int i) {
        this.cameraId = i;
    }

    @Nullable
    public final ProfessionalParamInfoBean getCameraSpecialParameters() {
        return this.cameraSpecialParameters;
    }

    public final void setCameraSpecialParameters(@Nullable ProfessionalParamInfoBean professionalParamInfoBean) {
        this.cameraSpecialParameters = professionalParamInfoBean;
    }

    public final int component1() {
        return this.cameraId;
    }

    @Nullable
    public final ProfessionalParamInfoBean component2() {
        return this.cameraSpecialParameters;
    }

    @NotNull
    public final SystemInitCameraSpecialDataBean copy(int i, @Nullable ProfessionalParamInfoBean professionalParamInfoBean) {
        return new SystemInitCameraSpecialDataBean(i, professionalParamInfoBean);
    }

    @NotNull
    public String toString() {
        return "SystemInitCameraSpecialDataBean(cameraId=" + this.cameraId + ", cameraSpecialParameters=" + this.cameraSpecialParameters + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.cameraId) * 31;
        ProfessionalParamInfoBean professionalParamInfoBean = this.cameraSpecialParameters;
        return iHashCode + (professionalParamInfoBean == null ? 0 : professionalParamInfoBean.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemInitCameraSpecialDataBean)) {
            return false;
        }
        SystemInitCameraSpecialDataBean systemInitCameraSpecialDataBean = (SystemInitCameraSpecialDataBean) obj;
        return this.cameraId == systemInitCameraSpecialDataBean.cameraId && Intrinsics.areEqual(this.cameraSpecialParameters, systemInitCameraSpecialDataBean.cameraSpecialParameters);
    }
}
