package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018�� \u00102\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/PIPPositionEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "LEFT_UP", "MIDDLE_UP", "RIGHT_UP", "LEFT_MIDDLE", "CENTRAL", "RIGHT_MIDDLE", "LEFT_DOWN", "MIDDLE_DOWN", "RIGHT_DOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/PIPPositionEnum.class */
public enum PIPPositionEnum {
    LEFT_UP(0),
    MIDDLE_UP(0),
    RIGHT_UP(0),
    LEFT_MIDDLE(0),
    CENTRAL(0),
    RIGHT_MIDDLE(0),
    LEFT_DOWN(0),
    MIDDLE_DOWN(0),
    RIGHT_DOWN(1);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/PIPPositionEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/PIPPositionEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/PIPPositionEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PIPPositionEnum find(int i) {
            PIPPositionEnum[] pIPPositionEnumArrValues = PIPPositionEnum.values();
            int i2 = 0;
            int length = pIPPositionEnumArrValues.length;
            while (i2 < length) {
                PIPPositionEnum pIPPositionEnum = pIPPositionEnumArrValues[i2];
                i2++;
                if (pIPPositionEnum.getValue() == i) {
                    return pIPPositionEnum;
                }
            }
            return PIPPositionEnum.LEFT_UP;
        }
    }

    PIPPositionEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
