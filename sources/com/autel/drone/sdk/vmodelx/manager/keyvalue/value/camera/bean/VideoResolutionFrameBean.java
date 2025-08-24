package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoResolutionEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionFrameBean;", "", "videoResolutionEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "fpsList", "", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/FrameBean;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;Ljava/util/List;)V", "getFpsList", "()Ljava/util/List;", "setFpsList", "(Ljava/util/List;)V", "getVideoResolutionEnum", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "setVideoResolutionEnum", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionFrameBean.class */
public final class VideoResolutionFrameBean {

    @NotNull
    private VideoResolutionEnum videoResolutionEnum;

    @NotNull
    private List<FrameBean> fpsList;

    public VideoResolutionFrameBean(@NotNull VideoResolutionEnum videoResolutionEnum, @NotNull List<FrameBean> list) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "videoResolutionEnum");
        Intrinsics.checkNotNullParameter(list, "fpsList");
        this.videoResolutionEnum = videoResolutionEnum;
        this.fpsList = list;
    }

    public /* synthetic */ VideoResolutionFrameBean(VideoResolutionEnum videoResolutionEnum, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        videoResolutionEnum = (i & 1) != 0 ? VideoResolutionEnum.VR_UNKNOWN : videoResolutionEnum;
        if ((i & 2) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(videoResolutionEnum, list);
    }

    public static /* synthetic */ VideoResolutionFrameBean copy$default(VideoResolutionFrameBean videoResolutionFrameBean, VideoResolutionEnum videoResolutionEnum, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            videoResolutionEnum = videoResolutionFrameBean.videoResolutionEnum;
        }
        if ((i & 2) != 0) {
            list = videoResolutionFrameBean.fpsList;
        }
        return videoResolutionFrameBean.copy(videoResolutionEnum, list);
    }

    public VideoResolutionFrameBean() {
        this(null, null, 3, null);
    }

    @NotNull
    public final VideoResolutionEnum getVideoResolutionEnum() {
        return this.videoResolutionEnum;
    }

    public final void setVideoResolutionEnum(@NotNull VideoResolutionEnum videoResolutionEnum) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "<set-?>");
        this.videoResolutionEnum = videoResolutionEnum;
    }

    @NotNull
    public final List<FrameBean> getFpsList() {
        return this.fpsList;
    }

    public final void setFpsList(@NotNull List<FrameBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fpsList = list;
    }

    @NotNull
    public final VideoResolutionEnum component1() {
        return this.videoResolutionEnum;
    }

    @NotNull
    public final List<FrameBean> component2() {
        return this.fpsList;
    }

    @NotNull
    public final VideoResolutionFrameBean copy(@NotNull VideoResolutionEnum videoResolutionEnum, @NotNull List<FrameBean> list) {
        Intrinsics.checkNotNullParameter(videoResolutionEnum, "videoResolutionEnum");
        Intrinsics.checkNotNullParameter(list, "fpsList");
        return new VideoResolutionFrameBean(videoResolutionEnum, list);
    }

    @NotNull
    public String toString() {
        return "VideoResolutionFrameBean(videoResolutionEnum=" + this.videoResolutionEnum + ", fpsList=" + this.fpsList + ")";
    }

    public int hashCode() {
        return this.fpsList.hashCode() + (this.videoResolutionEnum.hashCode() * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoResolutionFrameBean)) {
            return false;
        }
        VideoResolutionFrameBean videoResolutionFrameBean = (VideoResolutionFrameBean) obj;
        return this.videoResolutionEnum == videoResolutionFrameBean.videoResolutionEnum && Intrinsics.areEqual(this.fpsList, videoResolutionFrameBean.fpsList);
    }
}
