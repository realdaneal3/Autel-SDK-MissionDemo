package com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0001\u0018�� \u001c2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u001cB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "COMMON", "MISSION", "AI_SERVICE", "CAMERA", "RADAR_VISION_FUSION", "FLIGHT_CONTROLLER", "FLIGHT_PARAMS", "BATTERY", "GIMBAL", "VISION", "REMOTE_CONTROLLER", "ALINK", "REMOTEID", "Nest", "UPGRADE_SERVICE", "SYSTEM_MANAGER", "MISSION_MANAGER", "AccessoriesProxy", "RtkProxy", "RadarProxy", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType.class */
public enum ComponentType {
    UNKNOWN(0),
    COMMON(1),
    MISSION(2),
    AI_SERVICE(3),
    CAMERA(4),
    RADAR_VISION_FUSION(5),
    FLIGHT_CONTROLLER(6),
    FLIGHT_PARAMS(7),
    BATTERY(8),
    GIMBAL(9),
    VISION(10),
    REMOTE_CONTROLLER(11),
    ALINK(12),
    REMOTEID(13),
    Nest(14),
    UPGRADE_SERVICE(1000),
    SYSTEM_MANAGER(17),
    MISSION_MANAGER(19),
    AccessoriesProxy(20),
    RtkProxy(21),
    RadarProxy(22);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/ComponentType$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ComponentType find(int i) {
            ComponentType[] componentTypeArrValues = ComponentType.values();
            int i2 = 0;
            int length = componentTypeArrValues.length;
            while (i2 < length) {
                ComponentType componentType = componentTypeArrValues[i2];
                i2++;
                if (componentType.getValue() == i) {
                    return componentType;
                }
            }
            return ComponentType.UNKNOWN;
        }
    }

    ComponentType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
