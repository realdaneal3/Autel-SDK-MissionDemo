package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.CameraWorkModeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��6\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003JU\u0010.\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u000bHÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001e¨\u00064"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoFileInfoBean;", "", "currentMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "filePath", "", "thumbnailPath", "fileModifyTime", "", "fileSize", "fileFormat", "", "photoResolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;Ljava/lang/String;Ljava/lang/String;JJILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean;)V", "getCurrentMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;", "setCurrentMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/CameraWorkModeEnum;)V", "getFileFormat", "()I", "setFileFormat", "(I)V", "getFileModifyTime", "()J", "setFileModifyTime", "(J)V", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getFileSize", "setFileSize", "getPhotoResolution", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean;", "setPhotoResolution", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionBean;)V", "getThumbnailPath", "setThumbnailPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoFileInfoBean.class */
public final class PhotoFileInfoBean {

    @NotNull
    private CameraWorkModeEnum currentMode;

    @Nullable
    private String filePath;

    @Nullable
    private String thumbnailPath;
    private long fileModifyTime;
    private long fileSize;
    private int fileFormat;

    @Nullable
    private PhotoResolutionBean photoResolution;

    public PhotoFileInfoBean(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @Nullable String str, @Nullable String str2, long j, long j2, int i, @Nullable PhotoResolutionBean photoResolutionBean) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        this.currentMode = cameraWorkModeEnum;
        this.filePath = str;
        this.thumbnailPath = str2;
        this.fileModifyTime = j;
        this.fileSize = j2;
        this.fileFormat = i;
        this.photoResolution = photoResolutionBean;
    }

    public /* synthetic */ PhotoFileInfoBean(CameraWorkModeEnum cameraWorkModeEnum, String str, String str2, long j, long j2, int i, PhotoResolutionBean photoResolutionBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CameraWorkModeEnum.UNKNOWN : cameraWorkModeEnum, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : photoResolutionBean);
    }

    public static /* synthetic */ PhotoFileInfoBean copy$default(PhotoFileInfoBean photoFileInfoBean, CameraWorkModeEnum cameraWorkModeEnum, String str, String str2, long j, long j2, int i, PhotoResolutionBean photoResolutionBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cameraWorkModeEnum = photoFileInfoBean.currentMode;
        }
        if ((i2 & 2) != 0) {
            str = photoFileInfoBean.filePath;
        }
        if ((i2 & 4) != 0) {
            str2 = photoFileInfoBean.thumbnailPath;
        }
        if ((i2 & 8) != 0) {
            j = photoFileInfoBean.fileModifyTime;
        }
        if ((i2 & 16) != 0) {
            j2 = photoFileInfoBean.fileSize;
        }
        if ((i2 & 32) != 0) {
            i = photoFileInfoBean.fileFormat;
        }
        if ((i2 & 64) != 0) {
            photoResolutionBean = photoFileInfoBean.photoResolution;
        }
        return photoFileInfoBean.copy(cameraWorkModeEnum, str, str2, j, j2, i, photoResolutionBean);
    }

    public PhotoFileInfoBean() {
        this(null, null, null, 0L, 0L, 0, null, 127, null);
    }

    @NotNull
    public final CameraWorkModeEnum getCurrentMode() {
        return this.currentMode;
    }

    public final void setCurrentMode(@NotNull CameraWorkModeEnum cameraWorkModeEnum) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "<set-?>");
        this.currentMode = cameraWorkModeEnum;
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(@Nullable String str) {
        this.filePath = str;
    }

    @Nullable
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final void setThumbnailPath(@Nullable String str) {
        this.thumbnailPath = str;
    }

    public final long getFileModifyTime() {
        return this.fileModifyTime;
    }

    public final void setFileModifyTime(long j) {
        this.fileModifyTime = j;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final int getFileFormat() {
        return this.fileFormat;
    }

    public final void setFileFormat(int i) {
        this.fileFormat = i;
    }

    @Nullable
    public final PhotoResolutionBean getPhotoResolution() {
        return this.photoResolution;
    }

    public final void setPhotoResolution(@Nullable PhotoResolutionBean photoResolutionBean) {
        this.photoResolution = photoResolutionBean;
    }

    @NotNull
    public final CameraWorkModeEnum component1() {
        return this.currentMode;
    }

    @Nullable
    public final String component2() {
        return this.filePath;
    }

    @Nullable
    public final String component3() {
        return this.thumbnailPath;
    }

    public final long component4() {
        return this.fileModifyTime;
    }

    public final long component5() {
        return this.fileSize;
    }

    public final int component6() {
        return this.fileFormat;
    }

    @Nullable
    public final PhotoResolutionBean component7() {
        return this.photoResolution;
    }

    @NotNull
    public final PhotoFileInfoBean copy(@NotNull CameraWorkModeEnum cameraWorkModeEnum, @Nullable String str, @Nullable String str2, long j, long j2, int i, @Nullable PhotoResolutionBean photoResolutionBean) {
        Intrinsics.checkNotNullParameter(cameraWorkModeEnum, "currentMode");
        return new PhotoFileInfoBean(cameraWorkModeEnum, str, str2, j, j2, i, photoResolutionBean);
    }

    @NotNull
    public String toString() {
        CameraWorkModeEnum cameraWorkModeEnum = this.currentMode;
        String str = this.filePath;
        String str2 = this.thumbnailPath;
        long j = this.fileModifyTime;
        long j2 = this.fileSize;
        int i = this.fileFormat;
        PhotoResolutionBean photoResolutionBean = this.photoResolution;
        return "PhotoFileInfoBean(currentMode=" + cameraWorkModeEnum + ", filePath=" + str + ", thumbnailPath=" + str2 + ", fileModifyTime=" + j + ", fileSize=" + cameraWorkModeEnum + ", fileFormat=" + j2 + ", photoResolution=" + cameraWorkModeEnum + ")";
    }

    public int hashCode() {
        int iHashCode = this.currentMode.hashCode() * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.thumbnailPath;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        int iA = r0.a(this.fileFormat, (Long.hashCode(this.fileSize) + ((Long.hashCode(this.fileModifyTime) + ((iHashCode2 + iHashCode3) * 31)) * 31)) * 31, 31);
        PhotoResolutionBean photoResolutionBean = this.photoResolution;
        return iA + (photoResolutionBean == null ? 0 : photoResolutionBean.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoFileInfoBean)) {
            return false;
        }
        PhotoFileInfoBean photoFileInfoBean = (PhotoFileInfoBean) obj;
        return this.currentMode == photoFileInfoBean.currentMode && Intrinsics.areEqual(this.filePath, photoFileInfoBean.filePath) && Intrinsics.areEqual(this.thumbnailPath, photoFileInfoBean.thumbnailPath) && this.fileModifyTime == photoFileInfoBean.fileModifyTime && this.fileSize == photoFileInfoBean.fileSize && this.fileFormat == photoFileInfoBean.fileFormat && Intrinsics.areEqual(this.photoResolution, photoFileInfoBean.photoResolution);
    }
}
