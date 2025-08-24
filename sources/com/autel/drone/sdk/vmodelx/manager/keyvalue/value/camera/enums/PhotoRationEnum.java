package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0001\u0018�� \u001b2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoRationEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "RATION_5376x3584", "RATION_4864x3648", "RATION_5376x3024", "RATION_640x512", "RATION_4000x3000", "RATION_4000x2250", "RATION_1280x720", "RATION_1920x1080", "RATION_2720x1528", "RATION_3840x2160", "RATION_4096x3072", "RATION_5472x3076", "RATION_5472x3648", "RATION_5760x3240", "RATION_7680x4320", "RATION_8000x6000", "RATION_8192x6144", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoRationEnum.class */
public enum PhotoRationEnum {
    RATION_5376x3584(0),
    RATION_4864x3648(1),
    RATION_5376x3024(2),
    RATION_640x512(3),
    RATION_4000x3000(4),
    RATION_4000x2250(5),
    RATION_1280x720(6),
    RATION_1920x1080(7),
    RATION_2720x1528(8),
    RATION_3840x2160(9),
    RATION_4096x3072(10),
    RATION_5472x3076(11),
    RATION_5472x3648(12),
    RATION_5760x3240(13),
    RATION_7680x4320(14),
    RATION_8000x6000(15),
    RATION_8192x6144(16),
    UNKNOWN(255);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoRationEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoRationEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/PhotoRationEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoRationEnum findEnum(int i) {
            PhotoRationEnum[] photoRationEnumArrValues = PhotoRationEnum.values();
            int i2 = 0;
            int length = photoRationEnumArrValues.length;
            while (i2 < length) {
                PhotoRationEnum photoRationEnum = photoRationEnumArrValues[i2];
                i2++;
                if (photoRationEnum.getValue() == i) {
                    return photoRationEnum;
                }
            }
            return PhotoRationEnum.UNKNOWN;
        }
    }

    PhotoRationEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
