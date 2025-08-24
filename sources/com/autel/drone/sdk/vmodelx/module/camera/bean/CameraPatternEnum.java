package com.autel.drone.sdk.vmodelx.module.camera.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018�� \u00152\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraPatternEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "MANUAL_FLIGHT", "MISSION_FLIGHT", "INTELLIGENT_TRACKING", "TIME_LAPSE", "SURROUNDING_FLIGHT", "PANORAMA", "MISSION_RECORD", "MISSION_POLICE", "LOW_POWER", "SHORT_VIDEO", "PORTRAIT", "NIGHT", "MAJOR", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CameraPatternEnum.class */
public enum CameraPatternEnum {
    MANUAL_FLIGHT(0),
    MISSION_FLIGHT(1),
    INTELLIGENT_TRACKING(2),
    TIME_LAPSE(3),
    SURROUNDING_FLIGHT(4),
    PANORAMA(5),
    MISSION_RECORD(6),
    MISSION_POLICE(7),
    LOW_POWER(8),
    SHORT_VIDEO(9),
    PORTRAIT(10),
    NIGHT(11),
    MAJOR(12),
    UNKNOWN(-1);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraPatternEnum$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/CameraPatternEnum;", "value", "", "shootMode", "", "mode", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CameraPatternEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CameraPatternEnum find(int i) {
            CameraPatternEnum[] cameraPatternEnumArrValues = CameraPatternEnum.values();
            int i2 = 0;
            int length = cameraPatternEnumArrValues.length;
            while (i2 < length) {
                CameraPatternEnum cameraPatternEnum = cameraPatternEnumArrValues[i2];
                i2++;
                if (cameraPatternEnum.getValue() == i) {
                    return cameraPatternEnum;
                }
            }
            return CameraPatternEnum.UNKNOWN;
        }

        public final boolean shootMode(int i) {
            return i == CameraPatternEnum.MANUAL_FLIGHT.getValue() || i == CameraPatternEnum.LOW_POWER.getValue();
        }
    }

    CameraPatternEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
