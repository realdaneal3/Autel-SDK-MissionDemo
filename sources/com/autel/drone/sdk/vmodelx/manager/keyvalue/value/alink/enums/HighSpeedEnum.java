package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.alink.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018�� \f2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "HIGH_UPLOAD", "HIGH_DOWNLOAD", "EXCLUSIVE", "EXIT", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum.class */
public enum HighSpeedEnum {
    NORMAL(0),
    HIGH_UPLOAD(1),
    HIGH_DOWNLOAD(2),
    EXCLUSIVE(3),
    EXIT(4);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/alink/enums/HighSpeedEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HighSpeedEnum findEnum(int i) {
            HighSpeedEnum[] highSpeedEnumArrValues = HighSpeedEnum.values();
            int i2 = 0;
            int length = highSpeedEnumArrValues.length;
            while (i2 < length) {
                HighSpeedEnum highSpeedEnum = highSpeedEnumArrValues[i2];
                i2++;
                if (highSpeedEnum.getValue() == i) {
                    return highSpeedEnum;
                }
            }
            return HighSpeedEnum.NORMAL;
        }
    }

    HighSpeedEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
