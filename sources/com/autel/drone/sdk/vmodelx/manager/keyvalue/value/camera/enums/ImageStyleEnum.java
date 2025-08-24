package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\u0001\u0018�� \u001e2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "STANDARD", "CUSTOM", "LANDSCAPE", "SOFT", "FAIR", "CONTRAST", "JAPAN", "MOISTURE", "FRESH", "GOLDVIBES", "GOLDVIBES03", "GOLDVIBES04", "GOLDVIBES05", "BW", "NOSTALGIC", "NATUREJ", "HKMOVIE01", "ANTIAUITY01", "BRIGHT", "CLASSICLUT", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum.class */
public enum ImageStyleEnum {
    STANDARD(0),
    CUSTOM(1),
    LANDSCAPE(2),
    SOFT(3),
    FAIR(4),
    CONTRAST(5),
    JAPAN(6),
    MOISTURE(7),
    FRESH(8),
    GOLDVIBES(9),
    GOLDVIBES03(10),
    GOLDVIBES04(11),
    GOLDVIBES05(12),
    BW(13),
    NOSTALGIC(14),
    NATUREJ(15),
    HKMOVIE01(16),
    ANTIAUITY01(17),
    BRIGHT(18),
    CLASSICLUT(19),
    UNKNOWN(255);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/enums/ImageStyleEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImageStyleEnum findEnum(int i) {
            ImageStyleEnum[] imageStyleEnumArrValues = ImageStyleEnum.values();
            int i2 = 0;
            int length = imageStyleEnumArrValues.length;
            while (i2 < length) {
                ImageStyleEnum imageStyleEnum = imageStyleEnumArrValues[i2];
                i2++;
                if (imageStyleEnum.getValue() == i) {
                    return imageStyleEnum;
                }
            }
            return ImageStyleEnum.UNKNOWN;
        }
    }

    ImageStyleEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
