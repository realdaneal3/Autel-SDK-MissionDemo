package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.remoteid.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018�� \u000e2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TXT_DESC", "EMERGENCY_DESC", "EXT_STATUS_DESC", "RESERVED_MIN", "RESERVED_MAX", "PRIVATE_USE_MIN", "PRIVATE_USE_MAX", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum.class */
public enum RidSelfIdEnum {
    TXT_DESC(0),
    EMERGENCY_DESC(1),
    EXT_STATUS_DESC(2),
    RESERVED_MIN(3),
    RESERVED_MAX(200),
    PRIVATE_USE_MIN(201),
    PRIVATE_USE_MAX(255);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/remoteid/enums/RidSelfIdEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RidSelfIdEnum findEnum(int i) {
            RidSelfIdEnum[] ridSelfIdEnumArrValues = RidSelfIdEnum.values();
            int i2 = 0;
            int length = ridSelfIdEnumArrValues.length;
            while (i2 < length) {
                RidSelfIdEnum ridSelfIdEnum = ridSelfIdEnumArrValues[i2];
                i2++;
                if (ridSelfIdEnum.getValue() == i) {
                    return ridSelfIdEnum;
                }
            }
            return RidSelfIdEnum.TXT_DESC;
        }
    }

    RidSelfIdEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
