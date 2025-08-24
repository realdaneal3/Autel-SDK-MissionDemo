package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0001\u0018�� \u00172\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "UNKNOWN", "START", "SUCCESS", "SAVE_DATA_FAILED", "INVALID_LEANS", "INVALID_SHAKE", "INVALID_MOTOR_WORKING", "TIMEOUT", "NO_GPS", "WRONG_DIRECTION", "FAIL", "CALCULATE", "RESERVE_COMPASS_FAIL", "MAIN_COMPASS_FAIL", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum.class */
public enum CalibrationEventEnum {
    UNKNOWN(0),
    START(1),
    SUCCESS(2),
    SAVE_DATA_FAILED(3),
    INVALID_LEANS(4),
    INVALID_SHAKE(5),
    INVALID_MOTOR_WORKING(6),
    TIMEOUT(7),
    NO_GPS(8),
    WRONG_DIRECTION(9),
    FAIL(10),
    CALCULATE(11),
    RESERVE_COMPASS_FAIL(12),
    MAIN_COMPASS_FAIL(13);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/CalibrationEventEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CalibrationEventEnum findEnum(int i) {
            CalibrationEventEnum[] calibrationEventEnumArrValues = CalibrationEventEnum.values();
            int i2 = 0;
            int length = calibrationEventEnumArrValues.length;
            while (i2 < length) {
                CalibrationEventEnum calibrationEventEnum = calibrationEventEnumArrValues[i2];
                i2++;
                if (calibrationEventEnum.getValue() == i) {
                    return calibrationEventEnum;
                }
            }
            return CalibrationEventEnum.UNKNOWN;
        }
    }

    CalibrationEventEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
