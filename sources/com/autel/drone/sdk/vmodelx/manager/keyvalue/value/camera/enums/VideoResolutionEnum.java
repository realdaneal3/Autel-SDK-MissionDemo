package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import com.autel.rtmp.publisher.Const;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018�� \u001c2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001cB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\fj\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "", "width", "", "height", "string", "", "vrID", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V", "getHeight", "()I", "setHeight", "(I)V", "getString", "()Ljava/lang/String;", "setString", "(Ljava/lang/String;)V", "getVrID", "setVrID", "getWidth", "setWidth", "VR_4000_3000", "VR_1920_1200", "VR_1920_1080", "VR_7680_4320", "VR_3840_2160", "VR_640_512", "VR_UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum.class */
public enum VideoResolutionEnum {
    VR_4000_3000(4000, 3000, "12M", "4000x3000"),
    VR_1920_1200(Const.RTMP_DEFAULT_VIDEO_WIDTH, 1200, "1200P", "1920x1200"),
    VR_1920_1080(Const.RTMP_DEFAULT_VIDEO_WIDTH, 1080, "1080P", "1920x1080"),
    VR_7680_4320(7680, 4320, "8K", "7680x4320"),
    VR_3840_2160(3840, 2160, "4K", "3840x2160"),
    VR_640_512(640, 512, "640x512", "640x512"),
    VR_UNKNOWN(0, 0, "unknown", "unknown");


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int width;
    private int height;

    @NotNull
    private String string;

    @NotNull
    private String vrID;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum;", "width", "", "height", "vrID", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/VideoResolutionEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VideoResolutionEnum findEnum(int i, int i2) {
            VideoResolutionEnum[] videoResolutionEnumArrValues = VideoResolutionEnum.values();
            int i3 = 0;
            int length = videoResolutionEnumArrValues.length;
            while (i3 < length) {
                VideoResolutionEnum videoResolutionEnum = videoResolutionEnumArrValues[i3];
                i3++;
                if (videoResolutionEnum.getWidth() == i && videoResolutionEnum.getHeight() == i2) {
                    return videoResolutionEnum;
                }
            }
            return VideoResolutionEnum.VR_UNKNOWN;
        }

        @NotNull
        public final VideoResolutionEnum findEnum(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "vrID");
            VideoResolutionEnum[] videoResolutionEnumArrValues = VideoResolutionEnum.values();
            int i = 0;
            int length = videoResolutionEnumArrValues.length;
            while (i < length) {
                VideoResolutionEnum videoResolutionEnum = videoResolutionEnumArrValues[i];
                i++;
                if (Intrinsics.areEqual(videoResolutionEnum.getVrID(), str)) {
                    return videoResolutionEnum;
                }
            }
            return VideoResolutionEnum.VR_UNKNOWN;
        }
    }

    VideoResolutionEnum(int i, int i2, String str, String str2) {
        this.width = i;
        this.height = i2;
        this.string = str;
        this.vrID = str2;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final int getHeight() {
        return this.height;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    @NotNull
    public final String getString() {
        return this.string;
    }

    public final void setString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.string = str;
    }

    @NotNull
    public final String getVrID() {
        return this.vrID;
    }

    public final void setVrID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vrID = str;
    }
}
