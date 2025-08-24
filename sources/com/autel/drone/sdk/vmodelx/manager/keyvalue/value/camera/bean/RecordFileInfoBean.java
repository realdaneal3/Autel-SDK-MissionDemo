package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import autel.protocol.VersionMessage;
import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordStatusEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.RecordVideoFileEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��D\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018��2\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0012HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003Js\u0010@\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\rHÖ\u0001J\t\u0010E\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006F"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordFileInfoBean;", "", "currentMode", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordStatusEnum;", "state", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordVideoFileEnum;", "filePath", "", "thumbnailPath", "fileModifyTime", "", "fileSize", "fileFormat", "", "videoDuration", "videoResolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "videoCompressionStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordStatusEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordVideoFileEnum;Ljava/lang/String;Ljava/lang/String;JJIILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;)V", "getCurrentMode", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordStatusEnum;", "setCurrentMode", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordStatusEnum;)V", "getFileFormat", "()I", "setFileFormat", "(I)V", "getFileModifyTime", "()J", "setFileModifyTime", "(J)V", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getFileSize", "setFileSize", "getState", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordVideoFileEnum;", "setState", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/RecordVideoFileEnum;)V", "getThumbnailPath", "setThumbnailPath", "getVideoCompressionStandard", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "setVideoCompressionStandard", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;)V", "getVideoDuration", "setVideoDuration", "getVideoResolution", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "setVideoResolution", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/RecordFileInfoBean.class */
public final class RecordFileInfoBean {

    @NotNull
    private RecordStatusEnum currentMode;

    @NotNull
    private RecordVideoFileEnum state;

    @Nullable
    private String filePath;

    @Nullable
    private String thumbnailPath;
    private long fileModifyTime;
    private long fileSize;
    private int fileFormat;
    private int videoDuration;

    @Nullable
    private VideoResolutionBean videoResolution;

    @NotNull
    private VideoCompressStandardEnum videoCompressionStandard;

    public RecordFileInfoBean(@NotNull RecordStatusEnum recordStatusEnum, @NotNull RecordVideoFileEnum recordVideoFileEnum, @Nullable String str, @Nullable String str2, long j, long j2, int i, int i2, @Nullable VideoResolutionBean videoResolutionBean, @NotNull VideoCompressStandardEnum videoCompressStandardEnum) {
        Intrinsics.checkNotNullParameter(recordStatusEnum, "currentMode");
        Intrinsics.checkNotNullParameter(recordVideoFileEnum, "state");
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "videoCompressionStandard");
        this.currentMode = recordStatusEnum;
        this.state = recordVideoFileEnum;
        this.filePath = str;
        this.thumbnailPath = str2;
        this.fileModifyTime = j;
        this.fileSize = j2;
        this.fileFormat = i;
        this.videoDuration = i2;
        this.videoResolution = videoResolutionBean;
        this.videoCompressionStandard = videoCompressStandardEnum;
    }

    public /* synthetic */ RecordFileInfoBean(RecordStatusEnum recordStatusEnum, RecordVideoFileEnum recordVideoFileEnum, String str, String str2, long j, long j2, int i, int i2, VideoResolutionBean videoResolutionBean, VideoCompressStandardEnum videoCompressStandardEnum, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? RecordStatusEnum.UNKNOWN : recordStatusEnum, (i3 & 2) != 0 ? RecordVideoFileEnum.UNKNOWN : recordVideoFileEnum, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? 0L : j2, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? null : videoResolutionBean, (i3 & 512) != 0 ? VideoCompressStandardEnum.UNKNOWN : videoCompressStandardEnum);
    }

    public static /* synthetic */ RecordFileInfoBean copy$default(RecordFileInfoBean recordFileInfoBean, RecordStatusEnum recordStatusEnum, RecordVideoFileEnum recordVideoFileEnum, String str, String str2, long j, long j2, int i, int i2, VideoResolutionBean videoResolutionBean, VideoCompressStandardEnum videoCompressStandardEnum, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            recordStatusEnum = recordFileInfoBean.currentMode;
        }
        if ((i3 & 2) != 0) {
            recordVideoFileEnum = recordFileInfoBean.state;
        }
        if ((i3 & 4) != 0) {
            str = recordFileInfoBean.filePath;
        }
        if ((i3 & 8) != 0) {
            str2 = recordFileInfoBean.thumbnailPath;
        }
        if ((i3 & 16) != 0) {
            j = recordFileInfoBean.fileModifyTime;
        }
        if ((i3 & 32) != 0) {
            j2 = recordFileInfoBean.fileSize;
        }
        if ((i3 & 64) != 0) {
            i = recordFileInfoBean.fileFormat;
        }
        if ((i3 & 128) != 0) {
            i2 = recordFileInfoBean.videoDuration;
        }
        if ((i3 & 256) != 0) {
            videoResolutionBean = recordFileInfoBean.videoResolution;
        }
        if ((i3 & 512) != 0) {
            videoCompressStandardEnum = recordFileInfoBean.videoCompressionStandard;
        }
        return recordFileInfoBean.copy(recordStatusEnum, recordVideoFileEnum, str, str2, j, j2, i, i2, videoResolutionBean, videoCompressStandardEnum);
    }

    public RecordFileInfoBean() {
        this(null, null, null, null, 0L, 0L, 0, 0, null, null, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
    }

    @NotNull
    public final RecordStatusEnum getCurrentMode() {
        return this.currentMode;
    }

    public final void setCurrentMode(@NotNull RecordStatusEnum recordStatusEnum) {
        Intrinsics.checkNotNullParameter(recordStatusEnum, "<set-?>");
        this.currentMode = recordStatusEnum;
    }

    @NotNull
    public final RecordVideoFileEnum getState() {
        return this.state;
    }

    public final void setState(@NotNull RecordVideoFileEnum recordVideoFileEnum) {
        Intrinsics.checkNotNullParameter(recordVideoFileEnum, "<set-?>");
        this.state = recordVideoFileEnum;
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

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    @Nullable
    public final VideoResolutionBean getVideoResolution() {
        return this.videoResolution;
    }

    public final void setVideoResolution(@Nullable VideoResolutionBean videoResolutionBean) {
        this.videoResolution = videoResolutionBean;
    }

    @NotNull
    public final VideoCompressStandardEnum getVideoCompressionStandard() {
        return this.videoCompressionStandard;
    }

    public final void setVideoCompressionStandard(@NotNull VideoCompressStandardEnum videoCompressStandardEnum) {
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "<set-?>");
        this.videoCompressionStandard = videoCompressStandardEnum;
    }

    @NotNull
    public final RecordStatusEnum component1() {
        return this.currentMode;
    }

    @NotNull
    public final RecordVideoFileEnum component2() {
        return this.state;
    }

    @Nullable
    public final String component3() {
        return this.filePath;
    }

    @Nullable
    public final String component4() {
        return this.thumbnailPath;
    }

    public final long component5() {
        return this.fileModifyTime;
    }

    public final long component6() {
        return this.fileSize;
    }

    public final int component7() {
        return this.fileFormat;
    }

    public final int component8() {
        return this.videoDuration;
    }

    @Nullable
    public final VideoResolutionBean component9() {
        return this.videoResolution;
    }

    @NotNull
    public final VideoCompressStandardEnum component10() {
        return this.videoCompressionStandard;
    }

    @NotNull
    public final RecordFileInfoBean copy(@NotNull RecordStatusEnum recordStatusEnum, @NotNull RecordVideoFileEnum recordVideoFileEnum, @Nullable String str, @Nullable String str2, long j, long j2, int i, int i2, @Nullable VideoResolutionBean videoResolutionBean, @NotNull VideoCompressStandardEnum videoCompressStandardEnum) {
        Intrinsics.checkNotNullParameter(recordStatusEnum, "currentMode");
        Intrinsics.checkNotNullParameter(recordVideoFileEnum, "state");
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "videoCompressionStandard");
        return new RecordFileInfoBean(recordStatusEnum, recordVideoFileEnum, str, str2, j, j2, i, i2, videoResolutionBean, videoCompressStandardEnum);
    }

    @NotNull
    public String toString() {
        RecordStatusEnum recordStatusEnum = this.currentMode;
        RecordVideoFileEnum recordVideoFileEnum = this.state;
        String str = this.filePath;
        String str2 = this.thumbnailPath;
        long j = this.fileModifyTime;
        long j2 = this.fileSize;
        int i = this.fileFormat;
        int i2 = this.videoDuration;
        VideoResolutionBean videoResolutionBean = this.videoResolution;
        VideoCompressStandardEnum videoCompressStandardEnum = this.videoCompressionStandard;
        return "RecordFileInfoBean(currentMode=" + recordStatusEnum + ", state=" + recordVideoFileEnum + ", filePath=" + str + ", thumbnailPath=" + str2 + ", fileModifyTime=" + j + ", fileSize=" + recordStatusEnum + ", fileFormat=" + j2 + ", videoDuration=" + recordStatusEnum + ", videoResolution=" + i + ", videoCompressionStandard=" + i2 + ")";
    }

    public int hashCode() {
        int iHashCode = (this.state.hashCode() + (this.currentMode.hashCode() * 31)) * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.thumbnailPath;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        int iHashCode4 = Long.hashCode(this.fileModifyTime);
        int iA = r0.a(this.videoDuration, r0.a(this.fileFormat, (Long.hashCode(this.fileSize) + ((iHashCode4 + ((iHashCode2 + iHashCode3) * 31)) * 31)) * 31, 31), 31);
        VideoResolutionBean videoResolutionBean = this.videoResolution;
        return this.videoCompressionStandard.hashCode() + ((iA + (videoResolutionBean == null ? 0 : videoResolutionBean.hashCode())) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordFileInfoBean)) {
            return false;
        }
        RecordFileInfoBean recordFileInfoBean = (RecordFileInfoBean) obj;
        return this.currentMode == recordFileInfoBean.currentMode && this.state == recordFileInfoBean.state && Intrinsics.areEqual(this.filePath, recordFileInfoBean.filePath) && Intrinsics.areEqual(this.thumbnailPath, recordFileInfoBean.thumbnailPath) && this.fileModifyTime == recordFileInfoBean.fileModifyTime && this.fileSize == recordFileInfoBean.fileSize && this.fileFormat == recordFileInfoBean.fileFormat && this.videoDuration == recordFileInfoBean.videoDuration && Intrinsics.areEqual(this.videoResolution, recordFileInfoBean.videoResolution) && this.videoCompressionStandard == recordFileInfoBean.videoCompressionStandard;
    }
}
