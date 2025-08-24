package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018�� \u00132\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/SmartTrackTargetEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "BACKGROUND", "ANIMAL", "BOAT", "CAR", "PERSON", "RIDER", "LARGE_VEHICLE", "B_BOX", "BIKE", "MOTORCYCLE", "FOUR_WHEELER", "UAV", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/SmartTrackTargetEnum.class */
public enum SmartTrackTargetEnum {
    BACKGROUND(0),
    ANIMAL(1),
    BOAT(2),
    CAR(3),
    PERSON(4),
    RIDER(5),
    LARGE_VEHICLE(6),
    B_BOX(7),
    BIKE(8),
    MOTORCYCLE(9),
    FOUR_WHEELER(10),
    UAV(11);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/SmartTrackTargetEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/SmartTrackTargetEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/SmartTrackTargetEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SmartTrackTargetEnum find(int i) {
            SmartTrackTargetEnum[] smartTrackTargetEnumArrValues = SmartTrackTargetEnum.values();
            int i2 = 0;
            int length = smartTrackTargetEnumArrValues.length;
            while (i2 < length) {
                SmartTrackTargetEnum smartTrackTargetEnum = smartTrackTargetEnumArrValues[i2];
                i2++;
                if (smartTrackTargetEnum.getValue() == i) {
                    return smartTrackTargetEnum;
                }
            }
            return SmartTrackTargetEnum.BACKGROUND;
        }
    }

    SmartTrackTargetEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
