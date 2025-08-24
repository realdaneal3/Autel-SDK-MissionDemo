package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018�� \u00122\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "GO_HOME", "HOVER", "PHOTO_RECORD", "PHOTO", "RECORD", "LEFT_CUSTOM", "RIGHT_CUSTOM", "ZOOM_IN", "ZOOM_OUT", "RC_LEFT_WHEEL", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum.class */
public enum RCButtonTypeEnum {
    UNKNOWN(0),
    GO_HOME(1),
    HOVER(2),
    PHOTO_RECORD(3),
    PHOTO(4),
    RECORD(5),
    LEFT_CUSTOM(6),
    RIGHT_CUSTOM(7),
    ZOOM_IN(8),
    ZOOM_OUT(9),
    RC_LEFT_WHEEL(10);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RCButtonTypeEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RCButtonTypeEnum findEnum(int i) {
            RCButtonTypeEnum[] rCButtonTypeEnumArrValues = RCButtonTypeEnum.values();
            int i2 = 0;
            int length = rCButtonTypeEnumArrValues.length;
            while (i2 < length) {
                RCButtonTypeEnum rCButtonTypeEnum = rCButtonTypeEnumArrValues[i2];
                i2++;
                if (rCButtonTypeEnum.getValue() == i) {
                    return rCButtonTypeEnum;
                }
            }
            return RCButtonTypeEnum.UNKNOWN;
        }
    }

    RCButtonTypeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
