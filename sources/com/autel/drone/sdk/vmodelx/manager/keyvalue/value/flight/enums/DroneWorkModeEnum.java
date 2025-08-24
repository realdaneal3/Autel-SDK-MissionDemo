package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b#\b\u0086\u0001\u0018�� %2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001%B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006&"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "WAYPOINT", "RECTANGLE", "POLYGON", "PTHOTOGRAPHY", "VEDIO", "KEYFRAME", "DELAYSURR", "NORMAL_ORBIT", "PANORAMA", "RETURN", "SPIRAL", "SUPERCLEAR_MAT", "TRACK", "LAND", "TAKEOFF", "INTEREST_POINT", "INFRARED_TRACK", "AIR_STRIP", "POLYGONAL_IMITATION", "MONOMER_SURROUND", "LAND_MANUAL", "PANORAMIC_INTELLIGENT_DETECT", "SECURITY_INTELLIGENT_DETECT", "MANUAL_SMOOTH", "MANUAL_NORMAL", "SEMI_AUTO", "GPS_ESCAPE", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum.class */
public enum DroneWorkModeEnum {
    WAYPOINT(1),
    RECTANGLE(2),
    POLYGON(3),
    PTHOTOGRAPHY(4),
    VEDIO(5),
    KEYFRAME(6),
    DELAYSURR(7),
    NORMAL_ORBIT(8),
    PANORAMA(9),
    RETURN(10),
    SPIRAL(11),
    SUPERCLEAR_MAT(12),
    TRACK(13),
    LAND(14),
    TAKEOFF(15),
    INTEREST_POINT(16),
    INFRARED_TRACK(17),
    AIR_STRIP(18),
    POLYGONAL_IMITATION(19),
    MONOMER_SURROUND(20),
    LAND_MANUAL(21),
    PANORAMIC_INTELLIGENT_DETECT(22),
    SECURITY_INTELLIGENT_DETECT(23),
    MANUAL_SMOOTH(24),
    MANUAL_NORMAL(25),
    SEMI_AUTO(26),
    GPS_ESCAPE(27),
    UNKNOWN(0);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum;", "value", "", "isMissionMode", "", "mode", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum$Companion.class */
    public static final class Companion {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/flight/enums/DroneWorkModeEnum$Companion$WhenMappings.class */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DroneWorkModeEnum.values().length];
                iArr[DroneWorkModeEnum.WAYPOINT.ordinal()] = 1;
                iArr[DroneWorkModeEnum.RECTANGLE.ordinal()] = 2;
                iArr[DroneWorkModeEnum.POLYGON.ordinal()] = 3;
                iArr[DroneWorkModeEnum.PTHOTOGRAPHY.ordinal()] = 4;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DroneWorkModeEnum findEnum(int i) {
            DroneWorkModeEnum[] droneWorkModeEnumArrValues = DroneWorkModeEnum.values();
            int i2 = 0;
            int length = droneWorkModeEnumArrValues.length;
            while (i2 < length) {
                DroneWorkModeEnum droneWorkModeEnum = droneWorkModeEnumArrValues[i2];
                i2++;
                if (droneWorkModeEnum.getValue() == i) {
                    return droneWorkModeEnum;
                }
            }
            return DroneWorkModeEnum.UNKNOWN;
        }

        public final boolean isMissionMode(@NotNull DroneWorkModeEnum droneWorkModeEnum) {
            Intrinsics.checkNotNullParameter(droneWorkModeEnum, "mode");
            switch (WhenMappings.$EnumSwitchMapping$0[droneWorkModeEnum.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return true;
                default:
                    return false;
            }
        }
    }

    DroneWorkModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
