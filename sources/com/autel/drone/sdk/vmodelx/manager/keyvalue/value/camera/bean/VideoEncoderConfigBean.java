package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoBitrateEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressProfileEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoCompressStandardEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��:\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003Je\u00109\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010:\u001a\u00020\u00102\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\t\u0010=\u001a\u00020>HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015¨\u0006?"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoEncoderConfigBean;", "", "streamId", "", "encoding", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "resolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "quality", "govLength", "profile", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressProfileEnum;", "bitrateType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoBitrateEnum;", "bitrate", "slow", "", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressProfileEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoBitrateEnum;IZ)V", "getBitrate", "()I", "setBitrate", "(I)V", "getBitrateType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoBitrateEnum;", "setBitrateType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoBitrateEnum;)V", "getEncoding", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;", "setEncoding", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressStandardEnum;)V", "getGovLength", "setGovLength", "getProfile", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressProfileEnum;", "setProfile", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoCompressProfileEnum;)V", "getQuality", "setQuality", "getResolution", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "setResolution", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "getSlow", "()Z", "setSlow", "(Z)V", "getStreamId", "setStreamId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoEncoderConfigBean.class */
public final class VideoEncoderConfigBean {
    private int streamId;

    @NotNull
    private VideoCompressStandardEnum encoding;

    @Nullable
    private VideoResolutionBean resolution;
    private int quality;
    private int govLength;

    @NotNull
    private VideoCompressProfileEnum profile;

    @NotNull
    private VideoBitrateEnum bitrateType;
    private int bitrate;
    private boolean slow;

    public VideoEncoderConfigBean(int i, @NotNull VideoCompressStandardEnum videoCompressStandardEnum, @Nullable VideoResolutionBean videoResolutionBean, int i2, int i3, @NotNull VideoCompressProfileEnum videoCompressProfileEnum, @NotNull VideoBitrateEnum videoBitrateEnum, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "encoding");
        Intrinsics.checkNotNullParameter(videoCompressProfileEnum, "profile");
        Intrinsics.checkNotNullParameter(videoBitrateEnum, "bitrateType");
        this.streamId = i;
        this.encoding = videoCompressStandardEnum;
        this.resolution = videoResolutionBean;
        this.quality = i2;
        this.govLength = i3;
        this.profile = videoCompressProfileEnum;
        this.bitrateType = videoBitrateEnum;
        this.bitrate = i4;
        this.slow = z;
    }

    public /* synthetic */ VideoEncoderConfigBean(int i, VideoCompressStandardEnum videoCompressStandardEnum, VideoResolutionBean videoResolutionBean, int i2, int i3, VideoCompressProfileEnum videoCompressProfileEnum, VideoBitrateEnum videoBitrateEnum, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? VideoCompressStandardEnum.UNKNOWN : videoCompressStandardEnum, (i5 & 4) != 0 ? null : videoResolutionBean, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? VideoCompressProfileEnum.UNKNOWN : videoCompressProfileEnum, (i5 & 64) != 0 ? VideoBitrateEnum.UNKNOWN : videoBitrateEnum, (i5 & 128) != 0 ? 0 : i4, (i5 & 256) != 0 ? false : z);
    }

    public static /* synthetic */ VideoEncoderConfigBean copy$default(VideoEncoderConfigBean videoEncoderConfigBean, int i, VideoCompressStandardEnum videoCompressStandardEnum, VideoResolutionBean videoResolutionBean, int i2, int i3, VideoCompressProfileEnum videoCompressProfileEnum, VideoBitrateEnum videoBitrateEnum, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = videoEncoderConfigBean.streamId;
        }
        if ((i5 & 2) != 0) {
            videoCompressStandardEnum = videoEncoderConfigBean.encoding;
        }
        if ((i5 & 4) != 0) {
            videoResolutionBean = videoEncoderConfigBean.resolution;
        }
        if ((i5 & 8) != 0) {
            i2 = videoEncoderConfigBean.quality;
        }
        if ((i5 & 16) != 0) {
            i3 = videoEncoderConfigBean.govLength;
        }
        if ((i5 & 32) != 0) {
            videoCompressProfileEnum = videoEncoderConfigBean.profile;
        }
        if ((i5 & 64) != 0) {
            videoBitrateEnum = videoEncoderConfigBean.bitrateType;
        }
        if ((i5 & 128) != 0) {
            i4 = videoEncoderConfigBean.bitrate;
        }
        if ((i5 & 256) != 0) {
            z = videoEncoderConfigBean.slow;
        }
        return videoEncoderConfigBean.copy(i, videoCompressStandardEnum, videoResolutionBean, i2, i3, videoCompressProfileEnum, videoBitrateEnum, i4, z);
    }

    public VideoEncoderConfigBean() {
        this(0, null, null, 0, 0, null, null, 0, false, 511, null);
    }

    public final int getStreamId() {
        return this.streamId;
    }

    public final void setStreamId(int i) {
        this.streamId = i;
    }

    @NotNull
    public final VideoCompressStandardEnum getEncoding() {
        return this.encoding;
    }

    public final void setEncoding(@NotNull VideoCompressStandardEnum videoCompressStandardEnum) {
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "<set-?>");
        this.encoding = videoCompressStandardEnum;
    }

    @Nullable
    public final VideoResolutionBean getResolution() {
        return this.resolution;
    }

    public final void setResolution(@Nullable VideoResolutionBean videoResolutionBean) {
        this.resolution = videoResolutionBean;
    }

    public final int getQuality() {
        return this.quality;
    }

    public final void setQuality(int i) {
        this.quality = i;
    }

    public final int getGovLength() {
        return this.govLength;
    }

    public final void setGovLength(int i) {
        this.govLength = i;
    }

    @NotNull
    public final VideoCompressProfileEnum getProfile() {
        return this.profile;
    }

    public final void setProfile(@NotNull VideoCompressProfileEnum videoCompressProfileEnum) {
        Intrinsics.checkNotNullParameter(videoCompressProfileEnum, "<set-?>");
        this.profile = videoCompressProfileEnum;
    }

    @NotNull
    public final VideoBitrateEnum getBitrateType() {
        return this.bitrateType;
    }

    public final void setBitrateType(@NotNull VideoBitrateEnum videoBitrateEnum) {
        Intrinsics.checkNotNullParameter(videoBitrateEnum, "<set-?>");
        this.bitrateType = videoBitrateEnum;
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final void setBitrate(int i) {
        this.bitrate = i;
    }

    public final boolean getSlow() {
        return this.slow;
    }

    public final void setSlow(boolean z) {
        this.slow = z;
    }

    public final int component1() {
        return this.streamId;
    }

    @NotNull
    public final VideoCompressStandardEnum component2() {
        return this.encoding;
    }

    @Nullable
    public final VideoResolutionBean component3() {
        return this.resolution;
    }

    public final int component4() {
        return this.quality;
    }

    public final int component5() {
        return this.govLength;
    }

    @NotNull
    public final VideoCompressProfileEnum component6() {
        return this.profile;
    }

    @NotNull
    public final VideoBitrateEnum component7() {
        return this.bitrateType;
    }

    public final int component8() {
        return this.bitrate;
    }

    public final boolean component9() {
        return this.slow;
    }

    @NotNull
    public final VideoEncoderConfigBean copy(int i, @NotNull VideoCompressStandardEnum videoCompressStandardEnum, @Nullable VideoResolutionBean videoResolutionBean, int i2, int i3, @NotNull VideoCompressProfileEnum videoCompressProfileEnum, @NotNull VideoBitrateEnum videoBitrateEnum, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(videoCompressStandardEnum, "encoding");
        Intrinsics.checkNotNullParameter(videoCompressProfileEnum, "profile");
        Intrinsics.checkNotNullParameter(videoBitrateEnum, "bitrateType");
        return new VideoEncoderConfigBean(i, videoCompressStandardEnum, videoResolutionBean, i2, i3, videoCompressProfileEnum, videoBitrateEnum, i4, z);
    }

    @NotNull
    public String toString() {
        return "VideoEncoderConfigBean(streamId=" + this.streamId + ", encoding=" + this.encoding + ", resolution=" + this.resolution + ", quality=" + this.quality + ", govLength=" + this.govLength + ", profile=" + this.profile + ", bitrateType=" + this.bitrateType + ", bitrate=" + this.bitrate + ", slow=" + this.slow + ")";
    }

    public int hashCode() {
        int iHashCode = (this.encoding.hashCode() + (Integer.hashCode(this.streamId) * 31)) * 31;
        VideoResolutionBean videoResolutionBean = this.resolution;
        int iA = r0.a(this.bitrate, (this.bitrateType.hashCode() + ((this.profile.hashCode() + r0.a(this.govLength, r0.a(this.quality, (iHashCode + (videoResolutionBean == null ? 0 : videoResolutionBean.hashCode())) * 31, 31), 31)) * 31)) * 31, 31);
        boolean z = this.slow;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        return iA + i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoEncoderConfigBean)) {
            return false;
        }
        VideoEncoderConfigBean videoEncoderConfigBean = (VideoEncoderConfigBean) obj;
        return this.streamId == videoEncoderConfigBean.streamId && this.encoding == videoEncoderConfigBean.encoding && Intrinsics.areEqual(this.resolution, videoEncoderConfigBean.resolution) && this.quality == videoEncoderConfigBean.quality && this.govLength == videoEncoderConfigBean.govLength && this.profile == videoEncoderConfigBean.profile && this.bitrateType == videoEncoderConfigBean.bitrateType && this.bitrate == videoEncoderConfigBean.bitrate && this.slow == videoEncoderConfigBean.slow;
    }
}
