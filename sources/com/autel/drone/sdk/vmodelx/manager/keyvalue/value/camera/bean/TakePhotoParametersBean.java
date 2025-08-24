package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.base.proguard.r0;
import com.autel.drone.sdk.pbprotocol.interaction.annotation.ConvertIgnore;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.GimbalRotateDirectionEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.PhotoFormatEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��:\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0002\u0010\u0014J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\fHÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\t\u0010D\u001a\u00020\u0007HÆ\u0003J\u0083\u0001\u0010E\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0007HÆ\u0001J\u0013\u0010F\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0007HÖ\u0001J\t\u0010I\u001a\u00020JHÖ\u0001R\u001a\u0010\u0013\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006K"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoParametersBean;", "", "picType", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "resolution", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "delaySeconds", "", "gimbalRollingStep", "gimbalRollingDirection", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/GimbalRotateDirectionEnum;", "enableHDR", "", "burstCount", "interval", "duration", "composeVideo", "resolutionInfo", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "aebCount", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;IILcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/GimbalRotateDirectionEnum;ZIIIZLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;I)V", "getAebCount", "()I", "setAebCount", "(I)V", "getBurstCount", "setBurstCount", "getComposeVideo", "()Z", "setComposeVideo", "(Z)V", "getDelaySeconds", "setDelaySeconds", "getDuration", "setDuration", "getEnableHDR", "setEnableHDR", "getGimbalRollingDirection", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/GimbalRotateDirectionEnum;", "setGimbalRollingDirection", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/GimbalRotateDirectionEnum;)V", "getGimbalRollingStep", "setGimbalRollingStep", "getInterval", "setInterval", "getPicType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;", "setPicType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoFormatEnum;)V", "getResolution", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "setResolution", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;)V", "getResolutionInfo", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;", "setResolutionInfo", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/VideoResolutionBean;)V", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/TakePhotoParametersBean.class */
public final class TakePhotoParametersBean {

    @NotNull
    private PhotoFormatEnum picType;

    @ConvertIgnore
    @NotNull
    private PhotoResolutionEnum resolution;
    private int delaySeconds;
    private int gimbalRollingStep;

    @NotNull
    private GimbalRotateDirectionEnum gimbalRollingDirection;
    private boolean enableHDR;
    private int burstCount;
    private int interval;
    private int duration;
    private boolean composeVideo;

    @Nullable
    private VideoResolutionBean resolutionInfo;
    private int aebCount;

    public TakePhotoParametersBean(@NotNull PhotoFormatEnum photoFormatEnum, @NotNull PhotoResolutionEnum photoResolutionEnum, int i, int i2, @NotNull GimbalRotateDirectionEnum gimbalRotateDirectionEnum, boolean z, int i3, int i4, int i5, boolean z2, @Nullable VideoResolutionBean videoResolutionBean, int i6) {
        Intrinsics.checkNotNullParameter(photoFormatEnum, "picType");
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "resolution");
        Intrinsics.checkNotNullParameter(gimbalRotateDirectionEnum, "gimbalRollingDirection");
        this.picType = photoFormatEnum;
        this.resolution = photoResolutionEnum;
        this.delaySeconds = i;
        this.gimbalRollingStep = i2;
        this.gimbalRollingDirection = gimbalRotateDirectionEnum;
        this.enableHDR = z;
        this.burstCount = i3;
        this.interval = i4;
        this.duration = i5;
        this.composeVideo = z2;
        this.resolutionInfo = videoResolutionBean;
        this.aebCount = i6;
    }

    public /* synthetic */ TakePhotoParametersBean(PhotoFormatEnum photoFormatEnum, PhotoResolutionEnum photoResolutionEnum, int i, int i2, GimbalRotateDirectionEnum gimbalRotateDirectionEnum, boolean z, int i3, int i4, int i5, boolean z2, VideoResolutionBean videoResolutionBean, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? PhotoFormatEnum.UNKNOWN : photoFormatEnum, (i7 & 2) != 0 ? PhotoResolutionEnum.PR_UNKNOWN : photoResolutionEnum, (i7 & 4) != 0 ? 0 : i, (i7 & 8) != 0 ? 0 : i2, (i7 & 16) != 0 ? GimbalRotateDirectionEnum.CLOCKWISE : gimbalRotateDirectionEnum, (i7 & 32) != 0 ? false : z, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? 0 : i5, (i7 & 512) != 0 ? false : z2, (i7 & 1024) != 0 ? null : videoResolutionBean, (i7 & 2048) != 0 ? 0 : i6);
    }

    public static /* synthetic */ TakePhotoParametersBean copy$default(TakePhotoParametersBean takePhotoParametersBean, PhotoFormatEnum photoFormatEnum, PhotoResolutionEnum photoResolutionEnum, int i, int i2, GimbalRotateDirectionEnum gimbalRotateDirectionEnum, boolean z, int i3, int i4, int i5, boolean z2, VideoResolutionBean videoResolutionBean, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            photoFormatEnum = takePhotoParametersBean.picType;
        }
        if ((i7 & 2) != 0) {
            photoResolutionEnum = takePhotoParametersBean.resolution;
        }
        if ((i7 & 4) != 0) {
            i = takePhotoParametersBean.delaySeconds;
        }
        if ((i7 & 8) != 0) {
            i2 = takePhotoParametersBean.gimbalRollingStep;
        }
        if ((i7 & 16) != 0) {
            gimbalRotateDirectionEnum = takePhotoParametersBean.gimbalRollingDirection;
        }
        if ((i7 & 32) != 0) {
            z = takePhotoParametersBean.enableHDR;
        }
        if ((i7 & 64) != 0) {
            i3 = takePhotoParametersBean.burstCount;
        }
        if ((i7 & 128) != 0) {
            i4 = takePhotoParametersBean.interval;
        }
        if ((i7 & 256) != 0) {
            i5 = takePhotoParametersBean.duration;
        }
        if ((i7 & 512) != 0) {
            z2 = takePhotoParametersBean.composeVideo;
        }
        if ((i7 & 1024) != 0) {
            videoResolutionBean = takePhotoParametersBean.resolutionInfo;
        }
        if ((i7 & 2048) != 0) {
            i6 = takePhotoParametersBean.aebCount;
        }
        return takePhotoParametersBean.copy(photoFormatEnum, photoResolutionEnum, i, i2, gimbalRotateDirectionEnum, z, i3, i4, i5, z2, videoResolutionBean, i6);
    }

    public TakePhotoParametersBean() {
        this(null, null, 0, 0, null, false, 0, 0, 0, false, null, 0, 4095, null);
    }

    @NotNull
    public final PhotoFormatEnum getPicType() {
        return this.picType;
    }

    public final void setPicType(@NotNull PhotoFormatEnum photoFormatEnum) {
        Intrinsics.checkNotNullParameter(photoFormatEnum, "<set-?>");
        this.picType = photoFormatEnum;
    }

    @NotNull
    public final PhotoResolutionEnum getResolution() {
        return this.resolution;
    }

    public final void setResolution(@NotNull PhotoResolutionEnum photoResolutionEnum) {
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "<set-?>");
        this.resolution = photoResolutionEnum;
    }

    public final int getDelaySeconds() {
        return this.delaySeconds;
    }

    public final void setDelaySeconds(int i) {
        this.delaySeconds = i;
    }

    public final int getGimbalRollingStep() {
        return this.gimbalRollingStep;
    }

    public final void setGimbalRollingStep(int i) {
        this.gimbalRollingStep = i;
    }

    @NotNull
    public final GimbalRotateDirectionEnum getGimbalRollingDirection() {
        return this.gimbalRollingDirection;
    }

    public final void setGimbalRollingDirection(@NotNull GimbalRotateDirectionEnum gimbalRotateDirectionEnum) {
        Intrinsics.checkNotNullParameter(gimbalRotateDirectionEnum, "<set-?>");
        this.gimbalRollingDirection = gimbalRotateDirectionEnum;
    }

    public final boolean getEnableHDR() {
        return this.enableHDR;
    }

    public final void setEnableHDR(boolean z) {
        this.enableHDR = z;
    }

    public final int getBurstCount() {
        return this.burstCount;
    }

    public final void setBurstCount(int i) {
        this.burstCount = i;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final boolean getComposeVideo() {
        return this.composeVideo;
    }

    public final void setComposeVideo(boolean z) {
        this.composeVideo = z;
    }

    @Nullable
    public final VideoResolutionBean getResolutionInfo() {
        return this.resolutionInfo;
    }

    public final void setResolutionInfo(@Nullable VideoResolutionBean videoResolutionBean) {
        this.resolutionInfo = videoResolutionBean;
    }

    public final int getAebCount() {
        return this.aebCount;
    }

    public final void setAebCount(int i) {
        this.aebCount = i;
    }

    @NotNull
    public final PhotoFormatEnum component1() {
        return this.picType;
    }

    @NotNull
    public final PhotoResolutionEnum component2() {
        return this.resolution;
    }

    public final int component3() {
        return this.delaySeconds;
    }

    public final int component4() {
        return this.gimbalRollingStep;
    }

    @NotNull
    public final GimbalRotateDirectionEnum component5() {
        return this.gimbalRollingDirection;
    }

    public final boolean component6() {
        return this.enableHDR;
    }

    public final int component7() {
        return this.burstCount;
    }

    public final int component8() {
        return this.interval;
    }

    public final int component9() {
        return this.duration;
    }

    public final boolean component10() {
        return this.composeVideo;
    }

    @Nullable
    public final VideoResolutionBean component11() {
        return this.resolutionInfo;
    }

    public final int component12() {
        return this.aebCount;
    }

    @NotNull
    public final TakePhotoParametersBean copy(@NotNull PhotoFormatEnum photoFormatEnum, @NotNull PhotoResolutionEnum photoResolutionEnum, int i, int i2, @NotNull GimbalRotateDirectionEnum gimbalRotateDirectionEnum, boolean z, int i3, int i4, int i5, boolean z2, @Nullable VideoResolutionBean videoResolutionBean, int i6) {
        Intrinsics.checkNotNullParameter(photoFormatEnum, "picType");
        Intrinsics.checkNotNullParameter(photoResolutionEnum, "resolution");
        Intrinsics.checkNotNullParameter(gimbalRotateDirectionEnum, "gimbalRollingDirection");
        return new TakePhotoParametersBean(photoFormatEnum, photoResolutionEnum, i, i2, gimbalRotateDirectionEnum, z, i3, i4, i5, z2, videoResolutionBean, i6);
    }

    @NotNull
    public String toString() {
        return "TakePhotoParametersBean(picType=" + this.picType + ", resolution=" + this.resolution + ", delaySeconds=" + this.delaySeconds + ", gimbalRollingStep=" + this.gimbalRollingStep + ", gimbalRollingDirection=" + this.gimbalRollingDirection + ", enableHDR=" + this.enableHDR + ", burstCount=" + this.burstCount + ", interval=" + this.interval + ", duration=" + this.duration + ", composeVideo=" + this.composeVideo + ", resolutionInfo=" + this.resolutionInfo + ", aebCount=" + this.aebCount + ")";
    }

    public int hashCode() {
        int iHashCode = (this.gimbalRollingDirection.hashCode() + r0.a(this.gimbalRollingStep, r0.a(this.delaySeconds, (this.resolution.hashCode() + (this.picType.hashCode() * 31)) * 31, 31), 31)) * 31;
        boolean z = this.enableHDR;
        int i = z ? 1 : 0;
        if (z) {
            i = 1;
        }
        int iA = r0.a(this.duration, r0.a(this.interval, r0.a(this.burstCount, (iHashCode + i) * 31, 31), 31), 31);
        boolean z2 = this.composeVideo;
        int i2 = z2 ? 1 : 0;
        if (z2) {
            i2 = 1;
        }
        int i3 = (iA + i2) * 31;
        VideoResolutionBean videoResolutionBean = this.resolutionInfo;
        return Integer.hashCode(this.aebCount) + ((i3 + (videoResolutionBean == null ? 0 : videoResolutionBean.hashCode())) * 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TakePhotoParametersBean)) {
            return false;
        }
        TakePhotoParametersBean takePhotoParametersBean = (TakePhotoParametersBean) obj;
        return this.picType == takePhotoParametersBean.picType && this.resolution == takePhotoParametersBean.resolution && this.delaySeconds == takePhotoParametersBean.delaySeconds && this.gimbalRollingStep == takePhotoParametersBean.gimbalRollingStep && this.gimbalRollingDirection == takePhotoParametersBean.gimbalRollingDirection && this.enableHDR == takePhotoParametersBean.enableHDR && this.burstCount == takePhotoParametersBean.burstCount && this.interval == takePhotoParametersBean.interval && this.duration == takePhotoParametersBean.duration && this.composeVideo == takePhotoParametersBean.composeVideo && Intrinsics.areEqual(this.resolutionInfo, takePhotoParametersBean.resolutionInfo) && this.aebCount == takePhotoParametersBean.aebCount;
    }
}
