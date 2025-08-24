package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import com.autel.rtmp.publisher.Const;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018�� \u00192\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0019B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n��\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "", "width", "", "height", "tag", "", "prId", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V", "getHeight", "()I", "getPrId", "()Ljava/lang/String;", "getTag", "getWidth", "PR_4000_3000", "PR_1920_1200", "PR_1920_1080", "PR_4096_3072", "PR_8192_6144", "PR_640_512", "PR_3840_2160", "PR_5472_3648", "PR_5472_3076", "PR_UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum.class */
public enum PhotoResolutionEnum {
    PR_4000_3000(4000, 3000, "12M", "4000x3000"),
    PR_1920_1200(Const.RTMP_DEFAULT_VIDEO_WIDTH, 1200, "1200P", "1920x1200"),
    PR_1920_1080(Const.RTMP_DEFAULT_VIDEO_WIDTH, 1080, "1080", "1920x1080"),
    PR_4096_3072(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD, 3072, "4K", "4096x3072"),
    PR_8192_6144(8192, 6144, "8K", "8192x6144"),
    PR_640_512(640, 512, "640*512", "640x512"),
    PR_3840_2160(3840, 2160, "4K", "3840x2160"),
    PR_5472_3648(5472, 3648, "6K", "5472x3648"),
    PR_5472_3076(5472, 3076, "6K", "5472x3076"),
    PR_UNKNOWN(0, 0, "unknown", "unknown");


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int width;
    private final int height;

    @NotNull
    private final String tag;

    @NotNull
    private final String prId;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum;", "width", "", "height", "prId", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/PhotoResolutionEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoResolutionEnum find(int i, int i2) {
            PhotoResolutionEnum[] photoResolutionEnumArrValues = PhotoResolutionEnum.values();
            int i3 = 0;
            int length = photoResolutionEnumArrValues.length;
            while (i3 < length) {
                PhotoResolutionEnum photoResolutionEnum = photoResolutionEnumArrValues[i3];
                i3++;
                if (photoResolutionEnum.getWidth() == i && photoResolutionEnum.getHeight() == i2) {
                    return photoResolutionEnum;
                }
            }
            return PhotoResolutionEnum.PR_UNKNOWN;
        }

        @NotNull
        public final PhotoResolutionEnum find(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "prId");
            PhotoResolutionEnum[] photoResolutionEnumArrValues = PhotoResolutionEnum.values();
            int i = 0;
            int length = photoResolutionEnumArrValues.length;
            while (i < length) {
                PhotoResolutionEnum photoResolutionEnum = photoResolutionEnumArrValues[i];
                i++;
                if (Intrinsics.areEqual(photoResolutionEnum.getPrId(), str)) {
                    return photoResolutionEnum;
                }
            }
            return PhotoResolutionEnum.PR_UNKNOWN;
        }
    }

    PhotoResolutionEnum(int i, int i2, String str, String str2) {
        this.width = i;
        this.height = i2;
        this.tag = str;
        this.prId = str2;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getPrId() {
        return this.prId;
    }
}
