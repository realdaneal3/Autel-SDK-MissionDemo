package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b!\b\u0086\u0001\u0018�� #2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001#B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006$"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/NestCommandType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "CABIN_COMMAND", "POSITION_X_TO_CENTER", "POSITION_Y_TO_CENTER", "MOTOR_DRIVER_POWER", "MOTOR_DRIVER_BOARD_RESETS", "MOTOR_DRIVER_BOARD_CONFIG", "MOTOR_RETURN_TO_ZERO", "MPOSITION_Z_TO_CENTER", "NEST_SYSTEM_CONFIG", "NEST_SYSTEM_RESETS", "DRONE_CHARGING", "DRONE_SWITCH_ON_OFF", "AIR_CONDITIONING", "SOFT_STOP_ABRUPTLY", "UPS_POWER_SUPPLY", "BATTERY_CHARGE_RESET", "NEST_STATUS_INFO", "BATTERY_DYNAMIC_INFO", "BATTERY_STATIC_INFO", "SPARE_BATTERY_INFO", "MOTOR_DRIVE_BOARD_STATUS", "Z_ROD_STATUS", "AUTO_CHECK_SYSTEM", "AUTO_COMMAND", "AUTO_COMMAND_FINISH", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/NestCommandType.class */
public enum NestCommandType {
    CABIN_COMMAND(1),
    POSITION_X_TO_CENTER(2),
    POSITION_Y_TO_CENTER(3),
    MOTOR_DRIVER_POWER(4),
    MOTOR_DRIVER_BOARD_RESETS(5),
    MOTOR_DRIVER_BOARD_CONFIG(6),
    MOTOR_RETURN_TO_ZERO(7),
    MPOSITION_Z_TO_CENTER(8),
    NEST_SYSTEM_CONFIG(16),
    NEST_SYSTEM_RESETS(17),
    DRONE_CHARGING(18),
    DRONE_SWITCH_ON_OFF(19),
    AIR_CONDITIONING(20),
    SOFT_STOP_ABRUPTLY(21),
    UPS_POWER_SUPPLY(22),
    BATTERY_CHARGE_RESET(23),
    NEST_STATUS_INFO(32),
    BATTERY_DYNAMIC_INFO(33),
    BATTERY_STATIC_INFO(34),
    SPARE_BATTERY_INFO(35),
    MOTOR_DRIVE_BOARD_STATUS(37),
    Z_ROD_STATUS(39),
    AUTO_CHECK_SYSTEM(40),
    AUTO_COMMAND(48),
    AUTO_COMMAND_FINISH(49),
    UNKNOWN(0);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/NestCommandType$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/nest/entity/NestCommandType;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/NestCommandType$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NestCommandType findEnum(int i) {
            NestCommandType[] nestCommandTypeArrValues = NestCommandType.values();
            int i2 = 0;
            int length = nestCommandTypeArrValues.length;
            while (i2 < length) {
                NestCommandType nestCommandType = nestCommandTypeArrValues[i2];
                i2++;
                if (nestCommandType.getValue() == i) {
                    return nestCommandType;
                }
            }
            return NestCommandType.UNKNOWN;
        }
    }

    NestCommandType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
