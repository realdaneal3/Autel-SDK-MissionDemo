package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.common.enums;

import autel.protocol.CommonHeadOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\bB\b\u0086\u0001\u0018�� F2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001FB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bE¨\u0006G"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "", "value", "", "englishName", "", "moduleName", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getEnglishName", "()Ljava/lang/String;", "setEnglishName", "(Ljava/lang/String;)V", "getModuleName", "setModuleName", "getValue", "()I", "setValue", "(I)V", "NONE", "UPGRADE_NODE1", "UPGRADE_NODE2", "MICRO_FTP_SKYLINK", "MICRO_FTP_VISION", "SERVICE_MAIN_CONTROL", "PROTOCOL_GATEWAY_RC", "SYSTEM_PACK", "SYS_MANAGER_LC1881", "SYS_MANAGER_QCOM8475", "COMPONENT_ID_SYS_MANAGER_SKYLINK_RC", "COMPONENT_ID_SYS_MANAGER_660_RC", "ALINK_ROS_VISION", "ALINK_ROS_SKYLINK", "MIF", "PLANNER", "SOA", "AI", "MISSION_MANAGER", "CAMERA", "RADAR", "RADAR_FRONT", "RADAR_BACK", "RADAR_UP", "RADAR_DOWN", "RADAR_LEFT", "RADAR_RIGHT", "REMOTEL_ID", "FCS", "BATTERY", "GIMBAL", "ESC1", "ESC2", "ESC3", "ESC4", "PLATFORM_VISION", "PLATFORM_SKYLINK", "FILL_LIGHT", "AUTEL_VISION", "LOG_COLLECTOR_SKYLINK", "LOG_COLLECTOR", "ATSERVICE", "NIGHT_LIGHT", "COMPONENT_RC", "COMPONENT_MCU", "COMPONENT_TRANSMIT", "COMPONENT_MOTOR", "COMPONENT_ATSERVICE_RC", "COMPONENT_PROTOCOL_GATEWAY_RC", "TIME_SYNC_LC1881", "TIME_SYNC_SM8475", "ALBUM_MANAGER", "Companion", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum.class */
public enum DroneComponentIdEnum {
    NONE(0, "None", "未知"),
    UPGRADE_NODE1(1000, "UpgradeService_VISION", "升级服务VISION"),
    UPGRADE_NODE2(1003, "UpgradeService_SKYLINK", "升级服务SKYLINK"),
    MICRO_FTP_SKYLINK(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_MICRO_FTP_SKYLINK_VALUE, "MicroFtp_SKYLINK", "文件服务SKYLINK"),
    MICRO_FTP_VISION(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_MICRO_FTP_VISION_VALUE, "MicroFtp_VISION", "文件服务VISION"),
    SERVICE_MAIN_CONTROL(1021, "ServiceMainControl", "业务主控服务"),
    PROTOCOL_GATEWAY_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_PROTOCOL_GATEWAY_RC_VALUE, "GATEWAY_RC", "协议网关"),
    SYSTEM_PACK(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_SYSTEM_PACKAGE_VALUE, "SystemPackage", "系统包版本"),
    SYS_MANAGER_LC1881(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_SYS_MANAGER_SKYLINK_VALUE, "SysStaManageService_SKYLINK", "系统资源管理服务SKYLINK"),
    SYS_MANAGER_QCOM8475(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_SYS_MANAGER_VISION_VALUE, "SysStaManageService_VISION", "系统资源管理服务VISION"),
    COMPONENT_ID_SYS_MANAGER_SKYLINK_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_SYS_MANAGER_SKYLINK_RC_VALUE, "SYS_MANAGER_SKYLINK_RC", "系统资源管理服务遥控器1881"),
    COMPONENT_ID_SYS_MANAGER_660_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_SYS_MANAGER_660_RC_VALUE, "SYS_MANAGER_660_RC", "系统资源管理服务遥控器660"),
    ALINK_ROS_VISION(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_TYPE_FCS_GATEWAY_VISION_VALUE, "FcsGateway_VISION", "飞控网关VISION"),
    ALINK_ROS_SKYLINK(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_TYPE_FCS_GATEWAY_SKYLINK_VALUE, "FcsGateway_SKYLINK", "飞控网关"),
    MIF(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_MIF_VALUE, "AutonomyMIF", "SLAM"),
    PLANNER(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_PLANNER_VALUE, "Planner", "运动规划"),
    SOA(1080, "SOACalib", "SOA"),
    AI(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_AI_VALUE, "AiService", "Ai服务"),
    MISSION_MANAGER(1100, "MissionManager", "飞行任务管理"),
    CAMERA(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_CAMERA_VALUE, "camera", "相机服务"),
    RADAR(1280, "RadarService", "雷达网关"),
    RADAR_FRONT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_FRONT_VALUE, "Radar_Front", "前视雷达"),
    RADAR_BACK(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_BACK_VALUE, "Radar_Back", "后视雷达"),
    RADAR_UP(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_UP_VALUE, "Radar_Up", "上视雷达"),
    RADAR_DOWN(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_DOWN_VALUE, "Radar_Down", "下视雷达"),
    RADAR_LEFT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_LEFT_VALUE, "Radar_Left", "左视雷达"),
    RADAR_RIGHT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_RADAR_RIGHT_VALUE, "Radar_Right", "右视雷达"),
    REMOTEL_ID(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_REMOTEL_ID_VALUE, "RemoteID", "RemoteID"),
    FCS(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_FCS_VALUE, "FCS", "飞控"),
    BATTERY(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_BATTERY_VALUE, "SmartBattery", "电池"),
    GIMBAL(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_GIMBAL_VALUE, "Gimbal", "云台"),
    ESC1(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ESC1_VALUE, "ESC1", "电调1"),
    ESC2(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ESC2_VALUE, "ESC2", "电调2"),
    ESC3(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ESC3_VALUE, "ESC3", "电调3"),
    ESC4(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ESC4_VALUE, "ESC4", "电调4"),
    PLATFORM_VISION(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_PLATFORM_VISION_VALUE, "VISION", "视觉平台系统"),
    PLATFORM_SKYLINK(1200, "SKYLINK", "图传平台系统镜像"),
    FILL_LIGHT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_FILL_LIGHT_VALUE, "FillLight", "下视补光灯"),
    AUTEL_VISION(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_AUTEL_VISION_VALUE, "AutelVision", "双目图像处理感知"),
    LOG_COLLECTOR_SKYLINK(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_LOG_COLLECT_SKYLINK_VALUE, "LogCollector_SKYLINK", "日志服务SKYLINK"),
    LOG_COLLECTOR(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_LOG_COLLECT_VISION_VALUE, "LogCollector_VISION", "日志服务VISION"),
    ATSERVICE(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ATSERVICE_AIR_VALUE, "AtServiceAir", "AT服务"),
    NIGHT_LIGHT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_NIGHT_LIGHT_VALUE, "NLight", "夜航灯"),
    COMPONENT_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_REMOTE_CONTROL_VALUE, "COMPONENT_RC", "遥控器"),
    COMPONENT_MCU(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_MCU_RC_VALUE, "COMPONENT_MCU", "遥控器mcu"),
    COMPONENT_TRANSMIT(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_TRANSMIT_RC_VALUE, "COMPONENT_TRANSMIT_RC", "遥控器transmit"),
    COMPONENT_MOTOR(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_MOTOR_RC_VALUE, "COMPONENT_MOTOR", "遥控器电机驱动板"),
    COMPONENT_ATSERVICE_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_ATSERVICE_RC_VALUE, "COMPONENT_ATSERVICE_RC", "遥控At服务"),
    COMPONENT_PROTOCOL_GATEWAY_RC(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_PROTOCOL_GATEWAY_RC_VALUE, "COMPONENT_PROTOCOL_GATEWAY_RC", "遥控协议网关"),
    TIME_SYNC_LC1881(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_TIME_SYNC_SKYLINK_VALUE, "TimeSync_SKYLINK", "时间同步服务SKYLINK"),
    TIME_SYNC_SM8475(CommonHeadOuterClass.DRONE_COMPONENT_ID.COMPONENT_ID_TIME_SYNC_VISION_VALUE, "TimeSync_VISION", "时间同步服务VISION"),
    ALBUM_MANAGER(1500, "ALBUM_MANAGER", "相册管理");


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int value;

    @NotNull
    private String englishName;

    @NotNull
    private String moduleName;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum$Companion;", "", "()V", "findEnum", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum;", "value", "", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/common/enums/DroneComponentIdEnum$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DroneComponentIdEnum findEnum(int i) {
            DroneComponentIdEnum[] droneComponentIdEnumArrValues = DroneComponentIdEnum.values();
            int i2 = 0;
            int length = droneComponentIdEnumArrValues.length;
            while (i2 < length) {
                DroneComponentIdEnum droneComponentIdEnum = droneComponentIdEnumArrValues[i2];
                i2++;
                if (droneComponentIdEnum.getValue() == i) {
                    return droneComponentIdEnum;
                }
            }
            return DroneComponentIdEnum.NONE;
        }
    }

    DroneComponentIdEnum(int i, String str, String str2) {
        this.value = i;
        this.englishName = str;
        this.moduleName = str2;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public final String getEnglishName() {
        return this.englishName;
    }

    public final void setEnglishName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.englishName = str;
    }

    @NotNull
    public final String getModuleName() {
        return this.moduleName;
    }

    public final void setModuleName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleName = str;
    }
}
