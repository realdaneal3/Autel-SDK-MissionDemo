package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "", "videoResolutionEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "fps", "", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;I)V", "getFps", "()I", "setFps", "(I)V", "getVideoResolutionEnum", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "setVideoResolutionEnum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean.class */
public final class VideoResolutionBean {

    @NotNull
    private VideoResolutionEnum videoResolutionEnum;
    private int fps;

    public VideoResolutionBean(@NotNull VideoResolutionEnum videoResolutionEnum, int i) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "videoResolutionEnum");
        this.videoResolutionEnum = videoResolutionEnum;
        this.fps = i;
    }

    public /* synthetic */ VideoResolutionBean(VideoResolutionEnum videoResolutionEnum, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? VideoResolutionEnum.VR_UNKNOWN : videoResolutionEnum, (i2 & 2) != 0 ? 0 : i);
    }

    public static /* synthetic */ VideoResolutionBean copy$default(VideoResolutionBean videoResolutionBean, VideoResolutionEnum videoResolutionEnum, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            videoResolutionEnum = videoResolutionBean.videoResolutionEnum;
        }
        if ((i2 & 2) != 0) {
            i = videoResolutionBean.fps;
        }
        return videoResolutionBean.copy(videoResolutionEnum, i);
    }

    public VideoResolutionBean() {
        this(null, 0, 3, null);
    }

    @NotNull
    public final VideoResolutionEnum getVideoResolutionEnum() {
        return this.videoResolutionEnum;
    }

    public final void setVideoResolutionEnum(@NotNull VideoResolutionEnum videoResolutionEnum) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "<set-?>");
        this.videoResolutionEnum = videoResolutionEnum;
    }

    public final int getFps() {
        return this.fps;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    @NotNull
    public final VideoResolutionEnum component1() {
        return this.videoResolutionEnum;
    }

    public final int component2() {
        return this.fps;
    }

    @NotNull
    public final VideoResolutionBean copy(@NotNull VideoResolutionEnum videoResolutionEnum, int i) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "videoResolutionEnum");
        return new VideoResolutionBean(videoResolutionEnum, i);
    }

    @NotNull
    public String toString() {
        return "VideoResolutionBean(videoResolutionEnum=" + this.videoResolutionEnum + ", fps=" + this.fps + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.fps) + (this.videoResolutionEnum.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoResolutionBean)) {
            return false;
        }
        VideoResolutionBean videoResolutionBean = (VideoResolutionBean) obj;
        return this.videoResolutionEnum == videoResolutionBean.videoResolutionEnum && this.fps == videoResolutionBean.fps;
    }
}
