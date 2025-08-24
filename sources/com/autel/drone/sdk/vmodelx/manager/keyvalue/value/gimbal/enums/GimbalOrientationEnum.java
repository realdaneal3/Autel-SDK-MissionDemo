package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.gimbal.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u0007\n\u0002\b\n\b\u0086\u0001\u0018�� \f2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum;", "", "value", "", "(Ljava/lang/String;IF)V", "getValue", "()F", "setValue", "(F)V", "DOWN", "DOWN_45", "FORWARD", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum.class */
public enum GimbalOrientationEnum {
    DOWN(-1.5707964f),
    DOWN_45(-0.7853982f),
    FORWARD(0.0f);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private float value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0007\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/gimbal/enums/GimbalOrientationEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GimbalOrientationEnum findEnum(float f) {
            GimbalOrientationEnum[] gimbalOrientationEnumArrValues = GimbalOrientationEnum.values();
            int i = 0;
            int length = gimbalOrientationEnumArrValues.length;
            while (i < length) {
                GimbalOrientationEnum gimbalOrientationEnum = gimbalOrientationEnumArrValues[i];
                i++;
                if (gimbalOrientationEnum.getValue() == f) {
                    return gimbalOrientationEnum;
                }
            }
            return GimbalOrientationEnum.FORWARD;
        }
    }

    GimbalOrientationEnum(float f) {
        this.value = f;
    }

    public final float getValue() {
        return this.value;
    }

    public final void setValue(float f) {
        this.value = f;
    }
}
