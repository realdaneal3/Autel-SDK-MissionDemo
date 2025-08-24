package com.autel.drone.sdk.vmodelx.dronestate;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraAFAEStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.CameraStatusBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.PhotoResolutionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.ProfessionalParamInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.StorageStatusInfoBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.VideoResolutionBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��B\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jc\u0010;\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010<\u001a\u00020\r2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006A"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/dronestate/CameraStateMachineBean;", "", "cameraId", "", "stateBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;", "professionalParamInfoBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "aEAfState", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;", "storageStatusInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;", "aeLock", "", "photoResolutionBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "videoResolutionBean", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;ZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "getAEAfState", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;", "setAEAfState", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraAFAEStatusBean;)V", "getAeLock", "()Z", "setAeLock", "(Z)V", "getCameraId", "()I", "setCameraId", "(I)V", "getPhotoResolutionBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "setPhotoResolutionBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;)V", "getProfessionalParamInfoBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;", "setProfessionalParamInfoBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/ProfessionalParamInfoBean;)V", "getStateBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;", "setStateBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/CameraStatusBean;)V", "getStorageStatusInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;", "setStorageStatusInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/StorageStatusInfoBean;)V", "getVideoResolutionBean", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "setVideoResolutionBean", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/dronestate/CameraStateMachineBean.class */
public final class CameraStateMachineBean {
    private int cameraId;

    @Nullable
    private CameraStatusBean stateBean;

    @Nullable
    private ProfessionalParamInfoBean professionalParamInfoBean;

    @Nullable
    private CameraAFAEStatusBean aEAfState;

    @Nullable
    private StorageStatusInfoBean storageStatusInfo;
    private boolean aeLock;

    @NotNull
    private PhotoResolutionEnum photoResolutionBean;

    @Nullable
    private VideoResolutionBean videoResolutionBean;

    public CameraStateMachineBean(int i, @Nullable CameraStatusBean cameraStatusBean, @Nullable ProfessionalParamInfoBean professionalParamInfoBean, @Nullable CameraAFAEStatusBean cameraAFAEStatusBean, @Nullable StorageStatusInfoBean storageStatusInfoBean, boolean z, @NotNull PhotoResolutionEnum photoResolutionEnum, @Nullable VideoResolutionBean videoResolutionBean) {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "photoResolutionBean");
        this.cameraId = i;
        this.stateBean = cameraStatusBean;
        this.professionalParamInfoBean = professionalParamInfoBean;
        this.aEAfState = cameraAFAEStatusBean;
        this.storageStatusInfo = storageStatusInfoBean;
        this.aeLock = z;
        this.photoResolutionBean = photoResolutionEnum;
        this.videoResolutionBean = videoResolutionBean;
    }

    public /* synthetic */ CameraStateMachineBean(int i, CameraStatusBean cameraStatusBean, ProfessionalParamInfoBean professionalParamInfoBean, CameraAFAEStatusBean cameraAFAEStatusBean, StorageStatusInfoBean storageStatusInfoBean, boolean z, PhotoResolutionEnum photoResolutionEnum, VideoResolutionBean videoResolutionBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : cameraStatusBean, (i2 & 4) != 0 ? null : professionalParamInfoBean, (i2 & 8) != 0 ? null : cameraAFAEStatusBean, (i2 & 16) != 0 ? null : storageStatusInfoBean, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? PhotoResolutionEnum.PR_UNKNOWN : photoResolutionEnum, (i2 & 128) != 0 ? null : videoResolutionBean);
    }

    public static /* synthetic */ CameraStateMachineBean copy$default(CameraStateMachineBean cameraStateMachineBean, int i, CameraStatusBean cameraStatusBean, ProfessionalParamInfoBean professionalParamInfoBean, CameraAFAEStatusBean cameraAFAEStatusBean, StorageStatusInfoBean storageStatusInfoBean, boolean z, PhotoResolutionEnum photoResolutionEnum, VideoResolutionBean videoResolutionBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cameraStateMachineBean.cameraId;
        }
        if ((i2 & 2) != 0) {
            cameraStatusBean = cameraStateMachineBean.stateBean;
        }
        if ((i2 & 4) != 0) {
            professionalParamInfoBean = cameraStateMachineBean.professionalParamInfoBean;
        }
        if ((i2 & 8) != 0) {
            cameraAFAEStatusBean = cameraStateMachineBean.aEAfState;
        }
        if ((i2 & 16) != 0) {
            storageStatusInfoBean = cameraStateMachineBean.storageStatusInfo;
        }
        if ((i2 & 32) != 0) {
            z = cameraStateMachineBean.aeLock;
        }
        if ((i2 & 64) != 0) {
            photoResolutionEnum = cameraStateMachineBean.photoResolutionBean;
        }
        if ((i2 & 128) != 0) {
            videoResolutionBean = cameraStateMachineBean.videoResolutionBean;
        }
        return cameraStateMachineBean.copy(i, cameraStatusBean, professionalParamInfoBean, cameraAFAEStatusBean, storageStatusInfoBean, z, photoResolutionEnum, videoResolutionBean);
    }

    public CameraStateMachineBean() {
        this(0, null, null, null, null, false, null, null, 255, null);
    }

    public final int getCameraId() {
        return this.cameraId;
    }

    public final void setCameraId(int i) {
        this.cameraId = i;
    }

    @Nullable
    public final CameraStatusBean getStateBean() {
        return this.stateBean;
    }

    public final void setStateBean(@Nullable CameraStatusBean cameraStatusBean) {
        this.stateBean = cameraStatusBean;
    }

    @Nullable
    public final ProfessionalParamInfoBean getProfessionalParamInfoBean() {
        return this.professionalParamInfoBean;
    }

    public final void setProfessionalParamInfoBean(@Nullable ProfessionalParamInfoBean professionalParamInfoBean) {
        this.professionalParamInfoBean = professionalParamInfoBean;
    }

    @Nullable
    public final CameraAFAEStatusBean getAEAfState() {
        return this.aEAfState;
    }

    public final void setAEAfState(@Nullable CameraAFAEStatusBean cameraAFAEStatusBean) {
        this.aEAfState = cameraAFAEStatusBean;
    }

    @Nullable
    public final StorageStatusInfoBean getStorageStatusInfo() {
        return this.storageStatusInfo;
    }

    public final void setStorageStatusInfo(@Nullable StorageStatusInfoBean storageStatusInfoBean) {
        this.storageStatusInfo = storageStatusInfoBean;
    }

    public final boolean getAeLock() {
        return this.aeLock;
    }

    public final void setAeLock(boolean z) {
        this.aeLock = z;
    }

    @NotNull
    public final PhotoResolutionEnum getPhotoResolutionBean() {
        return this.photoResolutionBean;
    }

    public final void setPhotoResolutionBean(@NotNull PhotoResolutionEnum photoResolutionEnum) {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "<set-?>");
        this.photoResolutionBean = photoResolutionEnum;
    }

    @Nullable
    public final VideoResolutionBean getVideoResolutionBean() {
        return this.videoResolutionBean;
    }

    public final void setVideoResolutionBean(@Nullable VideoResolutionBean videoResolutionBean) {
        this.videoResolutionBean = videoResolutionBean;
    }

    public final int component1() {
        return this.cameraId;
    }

    @Nullable
    public final CameraStatusBean component2() {
        return this.stateBean;
    }

    @Nullable
    public final ProfessionalParamInfoBean component3() {
        return this.professionalParamInfoBean;
    }

    @Nullable
    public final CameraAFAEStatusBean component4() {
        return this.aEAfState;
    }

    @Nullable
    public final StorageStatusInfoBean component5() {
        return this.storageStatusInfo;
    }

    public final boolean component6() {
        return this.aeLock;
    }

    @NotNull
    public final PhotoResolutionEnum component7() {
        return this.photoResolutionBean;
    }

    @Nullable
    public final VideoResolutionBean component8() {
        return this.videoResolutionBean;
    }

    @NotNull
    public final CameraStateMachineBean copy(int i, @Nullable CameraStatusBean cameraStatusBean, @Nullable ProfessionalParamInfoBean professionalParamInfoBean, @Nullable CameraAFAEStatusBean cameraAFAEStatusBean, @Nullable StorageStatusInfoBean storageStatusInfoBean, boolean z, @NotNull PhotoResolutionEnum photoResolutionEnum, @Nullable VideoResolutionBean videoResolutionBean) {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "photoResolutionBean");
        return new CameraStateMachineBean(i, cameraStatusBean, professionalParamInfoBean, cameraAFAEStatusBean, storageStatusInfoBean, z, photoResolutionEnum, videoResolutionBean);
    }

    @NotNull
    public String toString() {
        return "CameraStateMachineBean(cameraId=" + this.cameraId + ", stateBean=" + this.stateBean + ", professionalParamInfoBean=" + this.professionalParamInfoBean + ", aEAfState=" + this.aEAfState + ", storageStatusInfo=" + this.storageStatusInfo + ", aeLock=" + this.aeLock + ", photoResolutionBean=" + this.photoResolutionBean + ", videoResolutionBean=" + this.videoResolutionBean + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.cameraId) * 31;
        CameraStatusBean cameraStatusBean = this.stateBean;
        int iHashCode2 = (iHashCode + (cameraStatusBean == null ? 0 : cameraStatusBean.hashCode())) * 31;
        ProfessionalParamInfoBean professionalParamInfoBean = this.professionalParamInfoBean;
        int iHashCode3 = (iHashCode2 + (professionalParamInfoBean == null ? 0 : professionalParamInfoBean.hashCode())) * 31;
        CameraAFAEStatusBean cameraAFAEStatusBean = this.aEAfState;
        int iHashCode4 = (iHashCode3 + (cameraAFAEStatusBean == null ? 0 : cameraAFAEStatusBean.hashCode())) * 31;
        StorageStatusInfoBean storageStatusInfoBean = this.storageStatusInfo;
        int iHashCode5 = (iHashCode4 + (storageStatusInfoBean == null ? 0 : storageStatusInfoBean.hashCode())) * 31;
        boolean z = this.aeLock;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iHashCode6 = (this.photoResolutionBean.hashCode() + ((iHashCode5 + i) * 31)) * 31;
        VideoResolutionBean videoResolutionBean = this.videoResolutionBean;
        return iHashCode6 + (videoResolutionBean == null ? 0 : videoResolutionBean.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraStateMachineBean)) {
            return false;
        }
        CameraStateMachineBean cameraStateMachineBean = (CameraStateMachineBean) obj;
        return this.cameraId == cameraStateMachineBean.cameraId && Intrinsics.areEqual(this.stateBean, cameraStateMachineBean.stateBean) && Intrinsics.areEqual(this.professionalParamInfoBean, cameraStateMachineBean.professionalParamInfoBean) && Intrinsics.areEqual(this.aEAfState, cameraStateMachineBean.aEAfState) && Intrinsics.areEqual(this.storageStatusInfo, cameraStateMachineBean.storageStatusInfo) && this.aeLock == cameraStateMachineBean.aeLock && this.photoResolutionBean == cameraStateMachineBean.photoResolutionBean && Intrinsics.areEqual(this.videoResolutionBean, cameraStateMachineBean.videoResolutionBean);
    }
}
