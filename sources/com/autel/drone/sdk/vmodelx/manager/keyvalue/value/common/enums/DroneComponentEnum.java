package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums;

import autel.protocol.VersionMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n\u0002\b0\b\u0086\u0001\u0018�� 22\b\u0012\u0004\u0012\u00020��0\u0001:\u00012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1¨\u00063"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "UNKNOWN", "SYSTEM_PACK", "MIF", "PLANNER", "SOA", "AISERVICE", "MISSION_MANAGER", "SERVICE_CONTROL", "ALINRK_ROS", "TARGET_ESTIMATION", "TARGET_CAMERA", "RADAR", "TARGET_UPGRADE", "TARGET_REMOTEID", "TARGET_FCS", "TARGET_BATTERY", "TARGET_GIMBAL", "TARGET_ESC", "SYSTEM_MANAGER", "PLATFORM_VISION", "PLATFORM_SKYLINK", "FILL_LIGHT", "AUTEL_VISION", "LOG_COLLECTOR", "MICRO_FTP", "ATSERVICE_AIR", "NIGHT_LIGHT", "TIME_SYNC", "COMPONENT_RC", "COMPONENT_MCU", "COMPONENT_TRANSMIT", "COMPONENT_MOTOR", "AT_SERVICE", "GATEWAY_RC", "ALBUM_MANAGER", "MCU_RC", "TRANSMIT_RC", "MOTOR", "ATSERVICE_RC", "PROTOCOL_GATEWAY_RC", "COMPONENT_SYS_MANAGER_RC", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum.class */
public enum DroneComponentEnum {
    UNKNOWN(0),
    SYSTEM_PACK(1000),
    MIF(1001),
    PLANNER(1002),
    SOA(1003),
    AISERVICE(1004),
    MISSION_MANAGER(1005),
    SERVICE_CONTROL(1006),
    ALINRK_ROS(1007),
    TARGET_ESTIMATION(1008),
    TARGET_CAMERA(1009),
    RADAR(1010),
    TARGET_UPGRADE(1011),
    TARGET_REMOTEID(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TARGET_REMOTEID_VALUE),
    TARGET_FCS(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TARGET_FCS_VALUE),
    TARGET_BATTERY(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TARGET_BATTERY_VALUE),
    TARGET_GIMBAL(1015),
    TARGET_ESC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TARGET_ESC_VALUE),
    SYSTEM_MANAGER(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_SYSTEM_MANAGER_VALUE),
    PLATFORM_VISION(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_PLATFORM_VISION_VALUE),
    PLATFORM_SKYLINK(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_PLATFORM_SKYLINK_VALUE),
    FILL_LIGHT(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_FILL_LIGHT_VALUE),
    AUTEL_VISION(1021),
    LOG_COLLECTOR(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_LOG_COLLECTOR_VALUE),
    MICRO_FTP(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE),
    ATSERVICE_AIR(1024),
    NIGHT_LIGHT(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_NIGHT_LIGHT_VALUE),
    TIME_SYNC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_TIME_SYNC_VALUE),
    COMPONENT_RC(1100),
    COMPONENT_MCU(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_MCU_VALUE),
    COMPONENT_TRANSMIT(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TRANSMIT_VALUE),
    COMPONENT_MOTOR(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_MOTOR_VALUE),
    AT_SERVICE(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_ATSERVICE_RC_VALUE),
    GATEWAY_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_PROTOCOL_GATEWAY_RC_VALUE),
    ALBUM_MANAGER(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_ALBUM_MANAGER_VALUE),
    MCU_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_MCU_VALUE),
    TRANSMIT_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TRANSMIT_VALUE),
    MOTOR(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_MOTOR_VALUE),
    ATSERVICE_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_ATSERVICE_RC_VALUE),
    PROTOCOL_GATEWAY_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_PROTOCOL_GATEWAY_RC_VALUE),
    COMPONENT_SYS_MANAGER_RC(VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_SYSTEM_MANAGER_RC_VALUE);


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DroneComponentEnum findEnum(int i) {
            DroneComponentEnum[] droneComponentEnumArrValues = DroneComponentEnum.values();
            int i2 = 0;
            int length = droneComponentEnumArrValues.length;
            while (i2 < length) {
                DroneComponentEnum droneComponentEnum = droneComponentEnumArrValues[i2];
                i2++;
                if (droneComponentEnum.getValue() == i) {
                    return droneComponentEnum;
                }
            }
            return DroneComponentEnum.UNKNOWN;
        }
    }

    DroneComponentEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }
}
