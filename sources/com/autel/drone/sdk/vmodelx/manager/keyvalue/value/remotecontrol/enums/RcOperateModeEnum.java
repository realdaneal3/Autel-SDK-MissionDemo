package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remotecontrol.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018�� \n2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "AMERICA_HAND", "CHINESE_HAND", "JAPANESE_HAND", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum.class */
public enum RcOperateModeEnum {
    AMERICA_HAND(0),
    CHINESE_HAND(1),
    JAPANESE_HAND(2);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remotecontrol/enums/RcOperateModeEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RcOperateModeEnum findEnum(int i) {
            RcOperateModeEnum[] rcOperateModeEnumArrValues = RcOperateModeEnum.values();
            int i2 = 0;
            int length = rcOperateModeEnumArrValues.length;
            while (i2 < length) {
                RcOperateModeEnum rcOperateModeEnum = rcOperateModeEnumArrValues[i2];
                i2++;
                if (rcOperateModeEnum.getValue() == i) {
                    return rcOperateModeEnum;
                }
            }
            return RcOperateModeEnum.AMERICA_HAND;
        }
    }

    RcOperateModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
