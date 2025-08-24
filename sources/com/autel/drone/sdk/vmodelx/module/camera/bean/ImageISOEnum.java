package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0001\u0018�� !2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001!B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006\""}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "toString", "", "ISO_0", "ISO_100", "ISO_200", "ISO_400", "ISO_800", "ISO_1600", "ISO_2400", "ISO_3200", "ISO_4800", "ISO_6400", "ISO_12800", "ISO_17200", "ISO_21600", "ISO_25600", "ISO_30400", "ISO_34800", "ISO_39600", "ISO_44000", "ISO_48000", "ISO_52000", "ISO_56000", "ISO_60000", "ISO_64000", "ISO_UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum.class */
public enum ImageISOEnum {
    ISO_0(0),
    ISO_100(100),
    ISO_200(200),
    ISO_400(400),
    ISO_800(800),
    ISO_1600(1600),
    ISO_2400(2400),
    ISO_3200(3200),
    ISO_4800(4800),
    ISO_6400(6400),
    ISO_12800(12800),
    ISO_17200(17200),
    ISO_21600(21600),
    ISO_25600(25600),
    ISO_30400(30400),
    ISO_34800(34800),
    ISO_39600(39600),
    ISO_44000(44000),
    ISO_48000(48000),
    ISO_52000(52000),
    ISO_56000(56000),
    ISO_60000(60000),
    ISO_64000(64000),
    ISO_UNKNOWN(-1);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/ImageISOEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImageISOEnum find(int i) {
            ImageISOEnum[] imageISOEnumArrValues = ImageISOEnum.values();
            int i2 = 0;
            int length = imageISOEnumArrValues.length;
            while (i2 < length) {
                ImageISOEnum imageISOEnum = imageISOEnumArrValues[i2];
                i2++;
                if (imageISOEnum.getValue() == i) {
                    return imageISOEnum;
                }
            }
            return ImageISOEnum.ISO_UNKNOWN;
        }
    }

    ImageISOEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return String.valueOf(this.value);
    }
}
