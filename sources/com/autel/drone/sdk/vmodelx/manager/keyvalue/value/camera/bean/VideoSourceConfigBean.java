package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.ResistanceBlinkEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.VideoStandardEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J1\u0010\u001f\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoSourceConfigBean;", "", "rotation", "", "videoStandard", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "antiFlicker", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;", "enable3DNR", "", "(ILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;Z)V", "getAntiFlicker", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;", "setAntiFlicker", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ResistanceBlinkEnum;)V", "getEnable3DNR", "()Z", "setEnable3DNR", "(Z)V", "getRotation", "()I", "setRotation", "(I)V", "getVideoStandard", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;", "setVideoStandard", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoStandardEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoSourceConfigBean.class */
public final class VideoSourceConfigBean {
    private int rotation;

    @NotNull
    private VideoStandardEnum videoStandard;

    @NotNull
    private ResistanceBlinkEnum antiFlicker;
    private boolean enable3DNR;

    public VideoSourceConfigBean(int i, @NotNull VideoStandardEnum videoStandardEnum, @NotNull ResistanceBlinkEnum resistanceBlinkEnum, boolean z) {
        Intrinsics.checkNotNullParameter(videoStandardEnum, "videoStandard");
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "antiFlicker");
        this.rotation = i;
        this.videoStandard = videoStandardEnum;
        this.antiFlicker = resistanceBlinkEnum;
        this.enable3DNR = z;
    }

    public /* synthetic */ VideoSourceConfigBean(int i, VideoStandardEnum videoStandardEnum, ResistanceBlinkEnum resistanceBlinkEnum, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? VideoStandardEnum.UNKNOWN : videoStandardEnum, (i2 & 4) != 0 ? ResistanceBlinkEnum.UNKNOWN : resistanceBlinkEnum, (i2 & 8) != 0 ? false : z);
    }

    public static /* synthetic */ VideoSourceConfigBean copy$default(VideoSourceConfigBean videoSourceConfigBean, int i, VideoStandardEnum videoStandardEnum, ResistanceBlinkEnum resistanceBlinkEnum, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoSourceConfigBean.rotation;
        }
        if ((i2 & 2) != 0) {
            videoStandardEnum = videoSourceConfigBean.videoStandard;
        }
        if ((i2 & 4) != 0) {
            resistanceBlinkEnum = videoSourceConfigBean.antiFlicker;
        }
        if ((i2 & 8) != 0) {
            z = videoSourceConfigBean.enable3DNR;
        }
        return videoSourceConfigBean.copy(i, videoStandardEnum, resistanceBlinkEnum, z);
    }

    public VideoSourceConfigBean() {
        this(0, null, null, false, 15, null);
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final void setRotation(int i) {
        this.rotation = i;
    }

    @NotNull
    public final VideoStandardEnum getVideoStandard() {
        return this.videoStandard;
    }

    public final void setVideoStandard(@NotNull VideoStandardEnum videoStandardEnum) {
        Intrinsics.checkNotNullParameter(videoStandardEnum, "<set-?>");
        this.videoStandard = videoStandardEnum;
    }

    @NotNull
    public final ResistanceBlinkEnum getAntiFlicker() {
        return this.antiFlicker;
    }

    public final void setAntiFlicker(@NotNull ResistanceBlinkEnum resistanceBlinkEnum) {
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "<set-?>");
        this.antiFlicker = resistanceBlinkEnum;
    }

    public final boolean getEnable3DNR() {
        return this.enable3DNR;
    }

    public final void setEnable3DNR(boolean z) {
        this.enable3DNR = z;
    }

    public final int component1() {
        return this.rotation;
    }

    @NotNull
    public final VideoStandardEnum component2() {
        return this.videoStandard;
    }

    @NotNull
    public final ResistanceBlinkEnum component3() {
        return this.antiFlicker;
    }

    public final boolean component4() {
        return this.enable3DNR;
    }

    @NotNull
    public final VideoSourceConfigBean copy(int i, @NotNull VideoStandardEnum videoStandardEnum, @NotNull ResistanceBlinkEnum resistanceBlinkEnum, boolean z) {
        Intrinsics.checkNotNullParameter(videoStandardEnum, "videoStandard");
        Intrinsics.checkNotNullParameter(resistanceBlinkEnum, "antiFlicker");
        return new VideoSourceConfigBean(i, videoStandardEnum, resistanceBlinkEnum, z);
    }

    @NotNull
    public String toString() {
        return "VideoSourceConfigBean(rotation=" + this.rotation + ", videoStandard=" + this.videoStandard + ", antiFlicker=" + this.antiFlicker + ", enable3DNR=" + this.enable3DNR + ")";
    }

    public int hashCode() {
        int iHashCode = (this.antiFlicker.hashCode() + ((this.videoStandard.hashCode() + (Integer.hashCode(this.rotation) * 31)) * 31)) * 31;
        boolean z = this.enable3DNR;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        return iHashCode + i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSourceConfigBean)) {
            return false;
        }
        VideoSourceConfigBean videoSourceConfigBean = (VideoSourceConfigBean) obj;
        return this.rotation == videoSourceConfigBean.rotation && this.videoStandard == videoSourceConfigBean.videoStandard && this.antiFlicker == videoSourceConfigBean.antiFlicker && this.enable3DNR == videoSourceConfigBean.enable3DNR;
    }
}
