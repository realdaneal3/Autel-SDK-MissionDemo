package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0001\u0018�� \u00142\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "CENTER", "RIGHT", "RIGHT_TOP", "TOP", "LEFT_TOP", "LEFT", "LEFT_BOTTOM", "BOTTOM", "RIGHT_BOTTOM", "ROLL_CENTER", "ROLL_RIGHT", "ROLL_LEFT", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum.class */
public enum RcDirectionEnum {
    CENTER(0),
    RIGHT(1),
    RIGHT_TOP(2),
    TOP(3),
    LEFT_TOP(4),
    LEFT(5),
    LEFT_BOTTOM(6),
    BOTTOM(7),
    RIGHT_BOTTOM(8),
    ROLL_CENTER(9),
    ROLL_RIGHT(10),
    ROLL_LEFT(11),
    UNKNOWN(-1);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/RcDirectionEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RcDirectionEnum findEnum(int i) {
            RcDirectionEnum[] rcDirectionEnumArrValues = RcDirectionEnum.values();
            int i2 = 0;
            int length = rcDirectionEnumArrValues.length;
            while (i2 < length) {
                RcDirectionEnum rcDirectionEnum = rcDirectionEnumArrValues[i2];
                i2++;
                if (rcDirectionEnum.getValue() == i) {
                    return rcDirectionEnum;
                }
            }
            return RcDirectionEnum.UNKNOWN;
        }
    }

    RcDirectionEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
