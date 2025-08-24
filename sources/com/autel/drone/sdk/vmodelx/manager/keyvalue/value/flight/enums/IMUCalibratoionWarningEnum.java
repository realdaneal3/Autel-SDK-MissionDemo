package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018�� \u000e2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "NONE", "BEGIN", "CALCULATING", "SAKING", "WRONGDIRECTION", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum.class */
public enum IMUCalibratoionWarningEnum {
    NONE(0),
    BEGIN(1),
    CALCULATING(2),
    SAKING(3),
    WRONGDIRECTION(4);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/IMUCalibratoionWarningEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IMUCalibratoionWarningEnum findEnum(int i) {
            IMUCalibratoionWarningEnum[] iMUCalibratoionWarningEnumArrValues = IMUCalibratoionWarningEnum.values();
            int i2 = 0;
            int length = iMUCalibratoionWarningEnumArrValues.length;
            while (i2 < length) {
                IMUCalibratoionWarningEnum iMUCalibratoionWarningEnum = iMUCalibratoionWarningEnumArrValues[i2];
                i2++;
                if (iMUCalibratoionWarningEnum.getValue() == i) {
                    return iMUCalibratoionWarningEnum;
                }
            }
            return IMUCalibratoionWarningEnum.NONE;
        }
    }

    IMUCalibratoionWarningEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
