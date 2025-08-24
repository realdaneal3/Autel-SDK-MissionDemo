package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0001\u0018�� \u00192\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NO_ERROR", "IMU_LOSS", "CRITICASL_BATTERY", "BARO_LOSS", "REDZONE", "IOC_ERROR", "BEGINNER_NO_GPS", "DISARM_TILT_OVER_45DEG", "DISARM_IMU_LOSS", "IMU_IS_WARMING_UP", "MAGNETOMETER_ISCALIBRATING", "MULTIPLE_SENSORS_ERROR", "GIMBAL_IS_NOT_READY", "UPGRADE_IS_ONGOING", "IMU_NEED_USER_CALIBRATION", "ATTITUDE_INITIALIZATION", "RTK_NOT_READY", "DRONE_NONACTIVATED", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum.class */
public enum FlightControlTurnOnMotorStatusEnum {
    NO_ERROR(0),
    IMU_LOSS(1),
    CRITICASL_BATTERY(2),
    BARO_LOSS(3),
    REDZONE(4),
    IOC_ERROR(5),
    BEGINNER_NO_GPS(6),
    DISARM_TILT_OVER_45DEG(7),
    DISARM_IMU_LOSS(8),
    IMU_IS_WARMING_UP(9),
    MAGNETOMETER_ISCALIBRATING(10),
    MULTIPLE_SENSORS_ERROR(11),
    GIMBAL_IS_NOT_READY(12),
    UPGRADE_IS_ONGOING(13),
    IMU_NEED_USER_CALIBRATION(14),
    ATTITUDE_INITIALIZATION(15),
    RTK_NOT_READY(16),
    DRONE_NONACTIVATED(17);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/FlightControlTurnOnMotorStatusEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FlightControlTurnOnMotorStatusEnum findEnum(int i) {
            FlightControlTurnOnMotorStatusEnum[] flightControlTurnOnMotorStatusEnumArrValues = FlightControlTurnOnMotorStatusEnum.values();
            int i2 = 0;
            int length = flightControlTurnOnMotorStatusEnumArrValues.length;
            while (i2 < length) {
                FlightControlTurnOnMotorStatusEnum flightControlTurnOnMotorStatusEnum = flightControlTurnOnMotorStatusEnumArrValues[i2];
                i2++;
                if (flightControlTurnOnMotorStatusEnum.getValue() == i) {
                    return flightControlTurnOnMotorStatusEnum;
                }
            }
            return FlightControlTurnOnMotorStatusEnum.NO_ERROR;
        }
    }

    FlightControlTurnOnMotorStatusEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
