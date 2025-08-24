package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.battery.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018�� \r2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryTemperatureWarning;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "BATTERY_TEMPERATURE_WARNING_NORMAL", "BATTERY_TEMPERATURE_WARNING_HIGH", "BATTERY_TEMPERATURE_WARNING_OVERHEATED", "BATTERY_TEMPERATURE_WARNING_LOW", "BATTERY_TEMPERATURE_WARNING_SERIOUSLOW", "BATTERY_TEMPERATURE_WARNING_NONE", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryTemperatureWarning.class */
public enum BatteryTemperatureWarning {
    BATTERY_TEMPERATURE_WARNING_NORMAL(0),
    BATTERY_TEMPERATURE_WARNING_HIGH(1),
    BATTERY_TEMPERATURE_WARNING_OVERHEATED(2),
    BATTERY_TEMPERATURE_WARNING_LOW(3),
    BATTERY_TEMPERATURE_WARNING_SERIOUSLOW(4),
    BATTERY_TEMPERATURE_WARNING_NONE(256);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryTemperatureWarning$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryTemperatureWarning;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/battery/enums/BatteryTemperatureWarning$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BatteryTemperatureWarning findEnum(int i) {
            BatteryTemperatureWarning[] batteryTemperatureWarningArrValues = BatteryTemperatureWarning.values();
            int i2 = 0;
            int length = batteryTemperatureWarningArrValues.length;
            while (i2 < length) {
                BatteryTemperatureWarning batteryTemperatureWarning = batteryTemperatureWarningArrValues[i2];
                i2++;
                if (batteryTemperatureWarning.getValue() == i) {
                    return batteryTemperatureWarning;
                }
            }
            return BatteryTemperatureWarning.BATTERY_TEMPERATURE_WARNING_NONE;
        }
    }

    BatteryTemperatureWarning(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
