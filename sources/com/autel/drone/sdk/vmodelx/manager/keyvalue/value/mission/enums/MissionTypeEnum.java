package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.mission.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018�� \u00102\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "WAYPOINT", "RECTANGLE", "POLYGON", "QBLIQUE", "RECORDING", "DELAYSUR", "ORBIT", "INTEREST_POINT", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum.class */
public enum MissionTypeEnum {
    UNKNOWN(0),
    WAYPOINT(1),
    RECTANGLE(2),
    POLYGON(3),
    QBLIQUE(4),
    RECORDING(5),
    DELAYSUR(6),
    ORBIT(7),
    INTEREST_POINT(8);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/mission/enums/MissionTypeEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MissionTypeEnum findEnum(int i) {
            MissionTypeEnum[] missionTypeEnumArrValues = MissionTypeEnum.values();
            int i2 = 0;
            int length = missionTypeEnumArrValues.length;
            while (i2 < length) {
                MissionTypeEnum missionTypeEnum = missionTypeEnumArrValues[i2];
                i2++;
                if (missionTypeEnum.getValue() == i) {
                    return missionTypeEnum;
                }
            }
            return MissionTypeEnum.UNKNOWN;
        }
    }

    MissionTypeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
