package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.systemmanager.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0001\u0018�� \u00112\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "CORE_0", "CORE_1", "CORE_2", "CORE_3", "CORE_4", "CORE_5", "CORE_6", "CORE_7", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum.class */
public enum SystemCoreIndexEnum {
    CORE_0(0),
    CORE_1(1),
    CORE_2(2),
    CORE_3(3),
    CORE_4(4),
    CORE_5(5),
    CORE_6(6),
    CORE_7(7);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/systemmanager/enums/SystemCoreIndexEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SystemCoreIndexEnum findEnum(int i) {
            SystemCoreIndexEnum[] systemCoreIndexEnumArrValues = SystemCoreIndexEnum.values();
            int i2 = 0;
            int length = systemCoreIndexEnumArrValues.length;
            while (i2 < length) {
                SystemCoreIndexEnum systemCoreIndexEnum = systemCoreIndexEnumArrValues[i2];
                i2++;
                if (systemCoreIndexEnum.getValue() == i) {
                    return systemCoreIndexEnum;
                }
            }
            return SystemCoreIndexEnum.CORE_0;
        }
    }

    SystemCoreIndexEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
