package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0001\u0018�� '2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001'B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "", "value", "", "info", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getValue", "()I", "setValue", "(I)V", "BACKGROUND", "ANIMAL", "BOAT", "CAR", "PERSON", "RIDER", "VEHICLE", "INSULATOR", "CROSSARMPOINT", "WIREPOINT", "EARTHWIREPOINT", "DAMPER", "POLE", "TOWER", "TOWER_HEAD", "TOWER_FOOT", "SECURITY_CIVILIAN", "SECURITY_SOLDIER", "SECURITY_ARMORED_VEHICLE", "SECURITY_EQUIPMENT", "SECURITY_AERIAL_VEHICLE", "SECURITY_SMOKE", "SECURITY_FIRE", "UNKNOWN", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum.class */
public enum DetectTargetEnum {
    BACKGROUND(0, "背景"),
    ANIMAL(1, "动物"),
    BOAT(2, "船"),
    CAR(3, "小车"),
    PERSON(4, "行人"),
    RIDER(5, "骑行者"),
    VEHICLE(6, "大车"),
    INSULATOR(10, "Insulated terminal"),
    CROSSARMPOINT(11, "Cross arm end hanging point"),
    WIREPOINT(12, "Wire end hanging point"),
    EARTHWIREPOINT(13, "Ground wire hanging point"),
    DAMPER(14, "Vibration hammer"),
    POLE(15, "Electric pole"),
    TOWER(16, "Tower body"),
    TOWER_HEAD(17, "Tower head"),
    TOWER_FOOT(18, "Taki"),
    SECURITY_CIVILIAN(30, "Civilian"),
    SECURITY_SOLDIER(31, "Soldier"),
    SECURITY_ARMORED_VEHICLE(32, "Combat vehicle"),
    SECURITY_EQUIPMENT(33, "Combat equipment"),
    SECURITY_AERIAL_VEHICLE(34, "Aircraft"),
    SECURITY_SMOKE(35, "Smoke"),
    SECURITY_FIRE(36, "Fire source"),
    UNKNOWN(99, "Unknown");


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @NotNull
    private String info;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "value", "", "getEnglishName", "", "enum", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum$Companion.class */
    public static final class Companion {

        @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum$Companion$WhenMappings.class */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DetectTargetEnum.values().length];
                iArr[DetectTargetEnum.BOAT.ordinal()] = 1;
                iArr[DetectTargetEnum.PERSON.ordinal()] = 2;
                iArr[DetectTargetEnum.SECURITY_CIVILIAN.ordinal()] = 3;
                iArr[DetectTargetEnum.SECURITY_SOLDIER.ordinal()] = 4;
                iArr[DetectTargetEnum.CAR.ordinal()] = 5;
                iArr[DetectTargetEnum.VEHICLE.ordinal()] = 6;
                iArr[DetectTargetEnum.SECURITY_ARMORED_VEHICLE.ordinal()] = 7;
                iArr[DetectTargetEnum.SECURITY_EQUIPMENT.ordinal()] = 8;
                iArr[DetectTargetEnum.SECURITY_AERIAL_VEHICLE.ordinal()] = 9;
                iArr[DetectTargetEnum.SECURITY_SMOKE.ordinal()] = 10;
                iArr[DetectTargetEnum.SECURITY_FIRE.ordinal()] = 11;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DetectTargetEnum findEnum(int i) {
            DetectTargetEnum[] detectTargetEnumArrValues = DetectTargetEnum.values();
            int i2 = 0;
            int length = detectTargetEnumArrValues.length;
            while (i2 < length) {
                DetectTargetEnum detectTargetEnum = detectTargetEnumArrValues[i2];
                i2++;
                if (detectTargetEnum.getValue() == i) {
                    return detectTargetEnum;
                }
            }
            return DetectTargetEnum.UNKNOWN;
        }

        @NotNull
        public final String getEnglishName(@NotNull DetectTargetEnum detectTargetEnum) {
            Intrinsics.checkNotNullParameter(detectTargetEnum, "enum");
            switch (WhenMappings.$EnumSwitchMapping$0[detectTargetEnum.ordinal()]) {
                case 1:
                    return "BOAT";
                case 2:
                    return "PERSON";
                case 3:
                    return "Civilian";
                case 4:
                    return "Soldier";
                case 5:
                    return "Car";
                case 6:
                    return "Vehicle";
                case 7:
                    return "ArmoredVehicle";
                case 8:
                    return "Equipment";
                case 9:
                    return "AerialVehicle";
                case 10:
                    return "Smoke";
                case 11:
                    return "Fire";
                default:
                    return "";
            }
        }
    }

    DetectTargetEnum(int i, String str) {
        this.value = i;
        this.info = str;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.info = str;
    }
}
