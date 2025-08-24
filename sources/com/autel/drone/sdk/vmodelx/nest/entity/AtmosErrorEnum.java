package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018�� \u00122\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "NORMAL", "COMMUNICATION_FAIL", "ADDRESS_ERROR", "REGISTER_ERROR", "MODBUS1_ERROR", "MODBUS2_ERROR", "MODBUS3_ERROR", "MODBUS4_ERROR", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum.class */
public enum AtmosErrorEnum {
    NORMAL(0),
    COMMUNICATION_FAIL(1),
    ADDRESS_ERROR(2),
    REGISTER_ERROR(3),
    MODBUS1_ERROR(4),
    MODBUS2_ERROR(5),
    MODBUS3_ERROR(6),
    MODBUS4_ERROR(7),
    UNKNOWN(-1);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/AtmosErrorEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AtmosErrorEnum findEnum(int i) {
            AtmosErrorEnum[] atmosErrorEnumArrValues = AtmosErrorEnum.values();
            int i2 = 0;
            int length = atmosErrorEnumArrValues.length;
            while (i2 < length) {
                AtmosErrorEnum atmosErrorEnum = atmosErrorEnumArrValues[i2];
                i2++;
                if (atmosErrorEnum.getValue() == i) {
                    return atmosErrorEnum;
                }
            }
            return AtmosErrorEnum.UNKNOWN;
        }
    }

    AtmosErrorEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
