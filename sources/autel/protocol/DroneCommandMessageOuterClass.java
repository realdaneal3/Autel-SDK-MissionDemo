package autel.protocol;

import autel.protocol.AutelMessageOuterClass;
import autel.protocol.DroneBaseParamModel;
import autel.protocol.FlightControlMessage;
import com.autel.base.proguard.b;
import com.autel.base.proguard.i;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass.class */
public final class DroneCommandMessageOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneCommandRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneCommandRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneCommandResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneCommandResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneCommandMessage_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneCommandMessage_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneCommandMessageResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneCommandMessageResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneSystemStateHFNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneSystemStateHFNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneSystemStateLFNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneSystemStateLFNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneWorkStatusInfoNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneWorkStatusInfoNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneWarningStateNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneWarningStateNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneDevicesInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneDevicesInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemInitData_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemInitData_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemTimeInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemTimeInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_BroadcastMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_BroadcastMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceTempConnectInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceTempConnectInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneUTCTimeSync_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneUTCTimeSync_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019DroneCommandMessage.proto\u0012\u000eautel.protocol\u001a\u0012AutelMessage.proto\u001a\u0019DroneBaseParamModel.proto\u001a\u001aFlightControlMessage.proto\u001a\u0013CameraMessage.proto\u001a\u0013GimbalMessage.proto\u001a\u001aRemoteControlMessage.proto\"t\n\u0013DroneCommandRequest\u0012\u0010\n\bparam_id\u0018\u0001 \u0001(\r\u00126\n\nparam_type\u0018\u0002 \u0001(\u000e2\".autel.protocol.DroneParameterType\u0012\u0013\n\u000bparam_value\u0018\u0003 \u0001(\f\"Y\n\u0014DroneCommandResponse\u0012/\n\u000brsp_message\u0018\u0001 \u0001(\u000b2\u001a.autel.protocol.RspMessage\u0012\u0010\n\bparam_id\u0018\u0002 \u0001(\r\"O\n\u0013DroneCommandMessage\u00128\n\u000bparams_list\u0018\u0001 \u0003(\u000b2#.autel.protocol.DroneCommandRequest\"Y\n\u001bDroneCommandMessageResponse\u0012:\n\frespons_list\u0018\u0001 \u0003(\u000b2$.autel.protocol.DroneCommandResponse\"\u0096\u0004\n\u0016DroneSystemStateHFNtfy\u0012\u0015\n\rdroneLatitude\u0018\u0001 \u0001(\u0001\u0012\u0016\n\u000edroneLongitude\u0018\u0002 \u0001(\u0001\u0012\u0010\n\baltitude\u0018\u0003 \u0001(\u0002\u0012\u0013\n\u000baltitudeMSL\u0018\u0004 \u0001(\u0002\u0012\u0011\n\tvelocityX\u0018\u0005 \u0001(\u0002\u0012\u0011\n\tvelocityY\u0018\u0006 \u0001(\u0002\u0012\u0011\n\tvelocityZ\u0018\u0007 \u0001(\u0002\u00124\n\rdroneAttitude\u0018\b \u0001(\u000b2\u001d.autel.protocol.DroneAttitude\u00125\n\u000egimbalAttitude\u0018\t \u0001(\u000b2\u001d.autel.protocol.DroneAttitude\u0012\u0010\n\bdistance\u0018\n \u0001(\u0002\u0012\u001a\n\u0012ultrasoundAltitude\u0018\u000b \u0001(\u0002\u0012\u0015\n\rlaserDistance\u0018\f \u0001(\r\u0012\u001c\n\u0014laserDistanceIsValid\u0018\r \u0001(\r\u0012\u0012\n\nradarHight\u0018\u000e \u0001(\u0001\u0012\u0012\n\nflightMode\u0018\u000f \u0001(\u0005\u0012\u0010\n\bmainMode\u0018\u0010 \u0001(\u0005\u0012\u0015\n\rdroneWorkMode\u0018\u0011 \u0001(\u0005\u0012\u0017\n\u000fdroneWorkStatus\u0018\u0012 \u0001(\u0005\u0012\u0017\n\u000ftrackWorkStatus\u0018\u0013 \u0001(\u0005\u0012\u001a\n\u0012isGpsInterfaceOpen\u0018\u0014 \u0001(\u0005\"´\u0002\n\u0016DroneSystemStateLFNtfy\u0012\u001b\n\u0013remainingFlightTime\u0018\u0001 \u0001(\u0002\u0012\u001d\n\u0015batteryRemainingPower\u0018\u0002 \u0001(\u0005\u0012\u0019\n\u0011batteryPercentage\u0018\u0003 \u0001(\u0002\u0012\u001a\n\u0012batteryTemperature\u0018\u0004 \u0001(\u0002\u0012\u0016\n\u000ebatteryVoltage\u0018\u0005 \u0001(\u0002\u0012\u0016\n\u000ebatteryCurrent\u0018\u0006 \u0001(\u0002\u0012\u0016\n\u000esatelliteCount\u0018\u0007 \u0001(\u0005\u0012\u0010\n\bgpsLevel\u0018\b \u0001(\u0005\u0012\u0016\n\u000eremoteIdStatus\u0018\t \u0001(\u0005\u0012\u0016\n\u000eslamConfidence\u0018\n \u0001(\u0001\u0012\u001d\n\u0015gpsStrengthPercentage\u0018\u000b \u0001(\u0005\"\u0085\u0001\n!RemoteControllerSystemStateHFNtfy\u0012\u0017\n\u000fmLeftHorizontal\u0018\u0001 \u0001(\r\u0012\u0015\n\rmLeftVertical\u0018\u0002 \u0001(\r\u0012\u0018\n\u0010mRightHorizontal\u0018\u0003 \u0001(\r\u0012\u0016\n\u000emRightVertical\u0018\u0004 \u0001(\r\"s\n!RemoteControllerSystemStateLFNtfy\u0012\u001b\n\u0013rcBatteryPercentage\u0018\u0001 \u0001(\u0002\u0012\u0017\n\u000frcSignalQuality\u0018\u0002 \u0001(\u0002\u0012\u0018\n\u0010dspSignalQuality\u0018\u0003 \u0001(\u0002\"´\u0004\n\u0017DroneWorkStatusInfoNtfy\u0012\u0011\n\tdroneType\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tdroneGear\u0018\u0006 \u0001(\u0005\u0012\u0012\n\nsupportRTK\u0018\u0007 \u0001(\b\u0012\u0015\n\risHomeInvalid\u0018\b \u0001(\b\u0012\u0014\n\fhomeLatitude\u0018\t \u0001(\u0001\u0012\u0015\n\rhomeLongitude\u0018\n \u0001(\u0001\u0012 \n\u0018obstacleAvoidanceEnabled\u0018\u000b \u0001(\b\u0012\u001b\n\u0013radarChartDispalyed\u0018\f \u0001(\b\u0012\u0017\n\u000fvisionledStatus\u0018\u000e \u0001(\u0005\u0012!\n\u0019visionEnableSecureLanding\u0018\u000f \u0001(\b\u0012\"\n\u001avisionEnablePreciseLanding\u0018\u0010 \u0001(\b\u0012 \n\u0018compassCalibrationStatus\u0018\u0011 \u0001(\u0005\u0012\u001c\n\u0014imuCalibrationStatus\u0018\u0012 \u0001(\u0005\u0012\u0019\n\u0011numberOfDischarge\u0018\u0013 \u0001(\u0005\u0012\u001d\n\u0015batteryNotInPlaceFlag\u0018\u0014 \u0001(\u0005\u0012\u0017\n\u000fenvironmentInfo\u0018\u0015 \u0001(\u0005\u0012\u0019\n\u0011isBackupHomeValid\u0018\u0016 \u0001(\b\u0012\u001a\n\u0012backupHomeLatitude\u0018\u0017 \u0001(\u0001\u0012\u001b\n\u0013backupHomeLongitude\u0018\u0018 \u0001(\u0001\u0012\u0015\n\rbackupHomeAlt\u0018\u0019 \u0001(\u0001\"ä\u0004\n\u0015DroneWarningStateNtfy\u0012\u0017\n\u000flowPowerWarning\u0018\u0001 \u0001(\u0005\u0012\u001b\n\u0013isBatteryOverheated\u0018\u0002 \u0001(\b\u0012\u001f\n\u0017isBatteryLowTemperature\u0018\u0003 \u0001(\b\u0012\u001c\n\u0014isBatteryVoltageDiff\u0018\u0004 \u0001(\b\u0012\u0018\n\u0010turnOnMotorError\u0018\u0005 \u0001(\u0005\u0012\u0017\n\u000fisIMUOverheated\u0018\u0006 \u0001(\b\u0012\u0016\n\u000eisStickLimited\u0018\u0007 \u0001(\b\u0012\u0017\n\u000fhighWindWarning\u0018\b \u0001(\b\u0012\u001e\n\u0016isHomePointNotAccurate\u0018\t \u0001(\b\u0012\u0017\n\u000foverloadWarning\u0018\n \u0001(\b\u0012\u001a\n\u0012imuCalibrationWarn\u0018\u000b \u0001(\u0005\u0012\u0013\n\u000bnoFlyStatus\u0018\f \u0001(\u0005\u0012 \n\u0018compassInterferenceLevel\u0018\r \u0001(\u0005\u0012\u0017\n\u000fisReachMaxRange\u0018\u000e \u0001(\b\u0012\u0016\n\u000eisNearMaxRange\u0018\u000f \u0001(\b\u0012\u0018\n\u0010isReachMaxHeight\u0018\u0010 \u0001(\b\u0012\u0012\n\nisGPSValid\u0018\u0011 \u0001(\b\u0012\u0016\n\u000eisCompassValid\u0018\u0012 \u0001(\b\u0012\u001d\n\u0015visionLimitedWhenDark\u0018\u0013 \u0001(\b\u0012\u001f\n\u0017insufficientSpaceToPass\u0018\u0014 \u0001(\b\u0012\u0016\n\u000eflyToOpenSpace\u0018\u0015 \u0001(\b\u0012\u0017\n\u000fvisionErrorCode\u0018\u0016 \u0001(\u0005\"¬\u0003\n\u0010DroneDevicesInfo\u0012\u0012\n\ndeviceType\u0018\u0001 \u0001(\u0005\u0012\u000f\n\u0007droneSN\u0018\u0002 \u0001(\t\u0012\u0014\n\fdroneVersion\u0018\u0003 \u0001(\t\u0012\u0012\n\ncameraType\u0018\u0004 \u0001(\u0005\u0012\u0010\n\bcameraSN\u0018\u0005 \u0001(\t\u0012\u0015\n\rcameraVersion\u0018\u0006 \u0001(\t\u0012\u0011\n\tbatterySN\u0018\u0007 \u0001(\t\u0012\u0016\n\u000ebatteryVersion\u0018\b \u0001(\t\u0012\u0010\n\bgimbalSN\u0018\t \u0001(\t\u0012\u0015\n\rgimbalVersion\u0018\n \u0001(\t\u0012\r\n\u0005dspSN\u0018\u000b \u0001(\t\u0012\u0012\n\ndspVersion\u0018\f \u0001(\t\u0012\u0010\n\bvisualSN\u0018\r \u0001(\t\u0012\u0015\n\rvisualVersion\u0018\u000e \u0001(\t\u0012\u000f\n\u0007sonarSN\u0018\u000f \u0001(\t\u0012\u0014\n\fsonarVersion\u0018\u0010 \u0001(\t\u0012\r\n\u0005eSCSN\u0018\u0011 \u0001(\t\u0012\u0012\n\neSCVersion\u0018\u0012 \u0001(\t\u0012\u0017\n\u000ffirmwareVersion\u0018\u0013 \u0001(\t\u0012\u001d\n\u0015secureDatabaseVersion\u0018\u0014 \u0001(\t\"À\u0001\n\u000eSystemInitData\u0012\u001a\n\u0012mainControlVersion\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007droneSN\u0018\u0003 \u0001(\t\u0012\u0011\n\tdroneType\u0018\u0004 \u0001(\u0005\u0012\u0013\n\u000bactiveState\u0018\u0005 \u0001(\u0005\u0012\u0012\n\nflightMode\u0018\u0006 \u0001(\u0005\u0012\u0015\n\rdroneMainMode\u0018\u0007 \u0001(\u0005\u0012\u0015\n\rdroneWorkMode\u0018\b \u0001(\u0005\u0012\u0017\n\u000fdroneWorkStatus\u0018\t \u0001(\u0005\";\n\u000eSystemTimeInfo\u0012\u0017\n\u000futcTimeInterval\u0018\u0001 \u0001(\u0004\u0012\u0010\n\btimeZone\u0018\u0002 \u0001(\u0002\",\n\fBroadcastMsg\u0012\f\n\u0004type\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006params\u0018\u0002 \u0003(\u0005\"n\n\u0015DeviceTempConnectInfo\u0012\u000f\n\u0007DroneSn\u0018\u0001 \u0001(\t\u0012\u001e\n\u0016droneBatteryPercentage\u0018\u0002 \u0001(\u0002\u0012\u0011\n\tisMatched\u0018\u0003 \u0001(\r\u0012\u0011\n\tdroneName\u0018\u0004 \u0001(\t\"$\n\u0010DroneUTCTimeSync\u0012\u0010\n\bgps_time\u0018\u0001 \u0001(\u0004*Â\u0005\n#FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS\u0012\u001b\n\u0017FLIGHT_CONTROL_NO_ERROR\u0010��\u0012\u001b\n\u0017FLIGHT_CONTROL_IMU_LOSS\u0010\u0001\u0012$\n FLIGHT_CONTROL_CRITICASL_BATTERY\u0010\u0002\u0012\u001c\n\u0018FLIGHT_CONTROL_BARO_LOSS\u0010\u0003\u0012\u001a\n\u0016FLIGHT_CONTROL_REDZONE\u0010\u0004\u0012\u001c\n\u0018FLIGHT_CONTROL_IOC_ERROR\u0010\u0005\u0012\"\n\u001eFLIGHT_CONTROL_BEGINNER_NO_GPS\u0010\u0006\u0012)\n%FLIGHT_CONTROL_DISARM_TILT_OVER_45DEG\u0010\u0007\u0012\"\n\u001eFLIGHT_CONTROL_DISARM_IMU_LOSS\u0010\b\u0012$\n FLIGHT_CONTROL_IMU_IS_WARMING_UP\u0010\t\u0012-\n)FLIGHT_CONTROL_MAGNETOMETER_ISCALIBRATING\u0010\n\u0012)\n%FLIGHT_CONTROL_MULTIPLE_SENSORS_ERROR\u0010\u000b\u0012&\n\"FLIGHT_CONTROL_GIMBAL_IS_NOT_READY\u0010\f\u0012%\n!FLIGHT_CONTROL_UPGRADE_IS_ONGOING\u0010\r\u0012,\n(FLIGHT_CONTROL_IMU_NEED_USER_CALIBRATION\u0010\u000e\u0012*\n&FLIGHT_CONTROL_ATTITUDE_INITIALIZATION\u0010\u000f\u0012 \n\u001cFLIGHT_CONTROL_RTK_NOT_READY\u0010\u0010\u0012%\n!FLIGHT_CONTROL_DRONE_NONACTIVATED\u0010\u0011*Ã\u0001\n\u0012BROADCAST_MSG_TYPE\u0012\u000f\n\u000bTYPE_UNKNOW\u0010��\u0012\u001c\n\u0018TYPE_REPORT_VERSION_INFO\u0010\u0001\u0012\u0016\n\u0012TYPE_UPGRADE_ENTER\u0010\u0002\u0012\u0015\n\u0011TYPE_UPGRADE_EXIT\u0010\u0003\u0012\u001b\n\u0017TYPE_UPGRADE_INPROGRESS\u0010\u0004\u0012\u0018\n\u0014TYPE_UPGRADE_SUCCESS\u0010\u0005\u0012\u0018\n\u0014TYPE_UPGRADE_FAILURE\u0010\u0006b\u0006proto3"}, new Descriptors.FileDescriptor[]{AutelMessageOuterClass.getDescriptor(), DroneBaseParamModel.getDescriptor(), FlightControlMessage.getDescriptor(), CameraMessage.getDescriptor(), GimbalMessage.getDescriptor(), RemoteControlMessage.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$BROADCAST_MSG_TYPE.class */
    public enum BROADCAST_MSG_TYPE implements ProtocolMessageEnum {
        TYPE_UNKNOW(0),
        TYPE_REPORT_VERSION_INFO(1),
        TYPE_UPGRADE_ENTER(2),
        TYPE_UPGRADE_EXIT(3),
        TYPE_UPGRADE_INPROGRESS(4),
        TYPE_UPGRADE_SUCCESS(5),
        TYPE_UPGRADE_FAILURE(6),
        UNRECOGNIZED(-1);

        public static final int TYPE_UNKNOW_VALUE = 0;
        public static final int TYPE_REPORT_VERSION_INFO_VALUE = 1;
        public static final int TYPE_UPGRADE_ENTER_VALUE = 2;
        public static final int TYPE_UPGRADE_EXIT_VALUE = 3;
        public static final int TYPE_UPGRADE_INPROGRESS_VALUE = 4;
        public static final int TYPE_UPGRADE_SUCCESS_VALUE = 5;
        public static final int TYPE_UPGRADE_FAILURE_VALUE = 6;
        private static final Internal.EnumLiteMap<BROADCAST_MSG_TYPE> internalValueMap = new Internal.EnumLiteMap<BROADCAST_MSG_TYPE>() { // from class: autel.protocol.DroneCommandMessageOuterClass.BROADCAST_MSG_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public BROADCAST_MSG_TYPE m4888findValueByNumber(int i) {
                return BROADCAST_MSG_TYPE.forNumber(i);
            }
        };
        private static final BROADCAST_MSG_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static BROADCAST_MSG_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static BROADCAST_MSG_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return TYPE_UNKNOW;
                case 1:
                    return TYPE_REPORT_VERSION_INFO;
                case 2:
                    return TYPE_UPGRADE_ENTER;
                case 3:
                    return TYPE_UPGRADE_EXIT;
                case 4:
                    return TYPE_UPGRADE_INPROGRESS;
                case 5:
                    return TYPE_UPGRADE_SUCCESS;
                case 6:
                    return TYPE_UPGRADE_FAILURE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<BROADCAST_MSG_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneCommandMessageOuterClass.getDescriptor().getEnumTypes().get(1);
        }

        public static BROADCAST_MSG_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        BROADCAST_MSG_TYPE(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$BroadcastMsg.class */
    public static final class BroadcastMsg extends GeneratedMessageV3 implements BroadcastMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 2;
        private static final BroadcastMsg DEFAULT_INSTANCE = new BroadcastMsg();
        private static final Parser<BroadcastMsg> PARSER = new AbstractParser<BroadcastMsg>() { // from class: autel.protocol.DroneCommandMessageOuterClass.BroadcastMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BroadcastMsg m4897parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new BroadcastMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private int type_;
        private Internal.IntList params_;
        private int paramsMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$BroadcastMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BroadcastMsgOrBuilder {
            private int bitField0_;
            private int type_;
            private Internal.IntList params_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_BroadcastMsg_descriptor;
            }

            private Builder() {
                this.params_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.params_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureParamsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.params_ = GeneratedMessageV3.mutableCopy(this.params_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_BroadcastMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(BroadcastMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4930clear() {
                super.clear();
                this.type_ = 0;
                this.params_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_BroadcastMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BroadcastMsg m4932getDefaultInstanceForType() {
                return BroadcastMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BroadcastMsg m4929build() throws UninitializedMessageException {
                BroadcastMsg broadcastMsgM4928buildPartial = m4928buildPartial();
                if (broadcastMsgM4928buildPartial.isInitialized()) {
                    return broadcastMsgM4928buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(broadcastMsgM4928buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BroadcastMsg m4928buildPartial() {
                BroadcastMsg broadcastMsg = new BroadcastMsg(this);
                int i = this.bitField0_;
                broadcastMsg.type_ = this.type_;
                if ((i & 1) != 0) {
                    this.params_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                broadcastMsg.params_ = this.params_;
                onBuilt();
                return broadcastMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4935clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4919setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4918clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4917clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4916setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4915addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4924mergeFrom(Message message) {
                if (message instanceof BroadcastMsg) {
                    return mergeFrom((BroadcastMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BroadcastMsg broadcastMsg) {
                if (broadcastMsg == BroadcastMsg.getDefaultInstance()) {
                    return this;
                }
                if (broadcastMsg.getType() != 0) {
                    setType(broadcastMsg.getType());
                }
                if (!broadcastMsg.params_.isEmpty()) {
                    if (this.params_.isEmpty()) {
                        this.params_ = broadcastMsg.params_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureParamsIsMutable();
                        this.params_.addAll(broadcastMsg.params_);
                    }
                    onChanged();
                }
                m4913mergeUnknownFields(((GeneratedMessageV3) broadcastMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4933mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                BroadcastMsg broadcastMsg = null;
                try {
                    try {
                        broadcastMsg = (BroadcastMsg) BroadcastMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw broadcastMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((BroadcastMsg) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
            public int getType() {
                return this.type_;
            }

            public Builder setType(int i) {
                this.type_ = i;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
            public List<Integer> getParamsList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.params_) : this.params_;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
            public int getParamsCount() {
                return this.params_.size();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
            public int getParams(int i) {
                return this.params_.getInt(i);
            }

            public Builder setParams(int i, int i2) {
                ensureParamsIsMutable();
                this.params_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addParams(int i) {
                ensureParamsIsMutable();
                this.params_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllParams(Iterable<? extends Integer> iterable) {
                ensureParamsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.params_);
                onChanged();
                return this;
            }

            public Builder clearParams() {
                this.params_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4914setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4913mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private BroadcastMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.paramsMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private BroadcastMsg() {
            this.paramsMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.params_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private BroadcastMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                InvalidProtocolBufferException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.type_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                if (!(z & true)) {
                                    boolean z3 = z;
                                    this.params_ = GeneratedMessageV3.newIntList();
                                    z = z3 | true;
                                }
                                this.params_.addInt(codedInputStream.readInt32());
                            } else if (tag == 18) {
                                boolean z4 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z5 = z;
                                    this.params_ = GeneratedMessageV3.newIntList();
                                    z = z5 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.params_.addInt(codedInputStream.readInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z2 = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.params_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.params_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_BroadcastMsg_descriptor;
        }

        public static BroadcastMsg parseFrom(ByteBuffer byteBuffer) {
            return (BroadcastMsg) PARSER.parseFrom(byteBuffer);
        }

        public static BroadcastMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (BroadcastMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BroadcastMsg parseFrom(ByteString byteString) {
            return (BroadcastMsg) PARSER.parseFrom(byteString);
        }

        public static BroadcastMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (BroadcastMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BroadcastMsg parseFrom(byte[] bArr) {
            return (BroadcastMsg) PARSER.parseFrom(bArr);
        }

        public static BroadcastMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (BroadcastMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BroadcastMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BroadcastMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BroadcastMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BroadcastMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BroadcastMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BroadcastMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4893toBuilder();
        }

        public static Builder newBuilder(BroadcastMsg broadcastMsg) {
            return DEFAULT_INSTANCE.m4893toBuilder().mergeFrom(broadcastMsg);
        }

        public static BroadcastMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BroadcastMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BroadcastMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_BroadcastMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(BroadcastMsg.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
        public List<Integer> getParamsList() {
            return this.params_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
        public int getParamsCount() {
            return this.params_.size();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.BroadcastMsgOrBuilder
        public int getParams(int i) {
            return this.params_.getInt(i);
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            int i = this.type_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (getParamsList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(18);
                codedOutputStream.writeUInt32NoTag(this.paramsMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.params_.size(); i2++) {
                codedOutputStream.writeInt32NoTag(this.params_.getInt(i2));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.type_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) + 0 : 0;
            int iComputeInt32SizeNoTag = 0;
            for (int i3 = 0; i3 < this.params_.size(); i3++) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(this.params_.getInt(i3)) + iComputeInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag2 = iComputeInt32Size + iComputeInt32SizeNoTag;
            if (!getParamsList().isEmpty()) {
                iComputeInt32SizeNoTag2 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag) + iComputeInt32SizeNoTag2 + 1;
            }
            this.paramsMemoizedSerializedSize = iComputeInt32SizeNoTag;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag2;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BroadcastMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BroadcastMsg broadcastMsg = (BroadcastMsg) obj;
            return getType() == broadcastMsg.getType() && getParamsList().equals(broadcastMsg.getParamsList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) broadcastMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int type = getType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (getParamsCount() > 0) {
                type = getParamsList().hashCode() + b.a(type, 37, 2, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (type * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4894newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4893toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4890newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<BroadcastMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BroadcastMsg m4896getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$BroadcastMsgOrBuilder.class */
    public interface BroadcastMsgOrBuilder extends MessageOrBuilder {
        int getType();

        List<Integer> getParamsList();

        int getParamsCount();

        int getParams(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DeviceTempConnectInfo.class */
    public static final class DeviceTempConnectInfo extends GeneratedMessageV3 implements DeviceTempConnectInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DRONESN_FIELD_NUMBER = 1;
        public static final int DRONEBATTERYPERCENTAGE_FIELD_NUMBER = 2;
        public static final int ISMATCHED_FIELD_NUMBER = 3;
        public static final int DRONENAME_FIELD_NUMBER = 4;
        private static final DeviceTempConnectInfo DEFAULT_INSTANCE = new DeviceTempConnectInfo();
        private static final Parser<DeviceTempConnectInfo> PARSER = new AbstractParser<DeviceTempConnectInfo>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceTempConnectInfo m4944parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceTempConnectInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object droneSn_;
        private float droneBatteryPercentage_;
        private int isMatched_;
        private volatile Object droneName_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DeviceTempConnectInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceTempConnectInfoOrBuilder {
            private Object droneSn_;
            private float droneBatteryPercentage_;
            private int isMatched_;
            private Object droneName_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DeviceTempConnectInfo_descriptor;
            }

            private Builder() {
                this.droneSn_ = "";
                this.droneName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.droneSn_ = "";
                this.droneName_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DeviceTempConnectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceTempConnectInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4977clear() {
                super.clear();
                this.droneSn_ = "";
                this.droneBatteryPercentage_ = 0.0f;
                this.isMatched_ = 0;
                this.droneName_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DeviceTempConnectInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceTempConnectInfo m4979getDefaultInstanceForType() {
                return DeviceTempConnectInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceTempConnectInfo m4976build() throws UninitializedMessageException {
                DeviceTempConnectInfo deviceTempConnectInfoM4975buildPartial = m4975buildPartial();
                if (deviceTempConnectInfoM4975buildPartial.isInitialized()) {
                    return deviceTempConnectInfoM4975buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceTempConnectInfoM4975buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceTempConnectInfo m4975buildPartial() {
                DeviceTempConnectInfo deviceTempConnectInfo = new DeviceTempConnectInfo(this);
                deviceTempConnectInfo.droneSn_ = this.droneSn_;
                deviceTempConnectInfo.droneBatteryPercentage_ = this.droneBatteryPercentage_;
                deviceTempConnectInfo.isMatched_ = this.isMatched_;
                deviceTempConnectInfo.droneName_ = this.droneName_;
                onBuilt();
                return deviceTempConnectInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4982clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4966setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4965clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4964clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4963setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4962addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4971mergeFrom(Message message) {
                if (message instanceof DeviceTempConnectInfo) {
                    return mergeFrom((DeviceTempConnectInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceTempConnectInfo deviceTempConnectInfo) {
                if (deviceTempConnectInfo == DeviceTempConnectInfo.getDefaultInstance()) {
                    return this;
                }
                if (!deviceTempConnectInfo.getDroneSn().isEmpty()) {
                    this.droneSn_ = deviceTempConnectInfo.droneSn_;
                    onChanged();
                }
                if (deviceTempConnectInfo.getDroneBatteryPercentage() != 0.0f) {
                    setDroneBatteryPercentage(deviceTempConnectInfo.getDroneBatteryPercentage());
                }
                if (deviceTempConnectInfo.getIsMatched() != 0) {
                    setIsMatched(deviceTempConnectInfo.getIsMatched());
                }
                if (!deviceTempConnectInfo.getDroneName().isEmpty()) {
                    this.droneName_ = deviceTempConnectInfo.droneName_;
                    onChanged();
                }
                m4960mergeUnknownFields(((GeneratedMessageV3) deviceTempConnectInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4980mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceTempConnectInfo deviceTempConnectInfo = null;
                try {
                    try {
                        deviceTempConnectInfo = (DeviceTempConnectInfo) DeviceTempConnectInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceTempConnectInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceTempConnectInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public String getDroneSn() {
                Object obj = this.droneSn_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneSn_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public ByteString getDroneSnBytes() {
                Object obj = this.droneSn_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneSn_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneSn(String str) {
                str.getClass();
                this.droneSn_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneSn() {
                this.droneSn_ = DeviceTempConnectInfo.getDefaultInstance().getDroneSn();
                onChanged();
                return this;
            }

            public Builder setDroneSnBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneSn_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public float getDroneBatteryPercentage() {
                return this.droneBatteryPercentage_;
            }

            public Builder setDroneBatteryPercentage(float f) {
                this.droneBatteryPercentage_ = f;
                onChanged();
                return this;
            }

            public Builder clearDroneBatteryPercentage() {
                this.droneBatteryPercentage_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public int getIsMatched() {
                return this.isMatched_;
            }

            public Builder setIsMatched(int i) {
                this.isMatched_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsMatched() {
                this.isMatched_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public String getDroneName() {
                Object obj = this.droneName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
            public ByteString getDroneNameBytes() {
                Object obj = this.droneName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneName(String str) {
                str.getClass();
                this.droneName_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneName() {
                this.droneName_ = DeviceTempConnectInfo.getDefaultInstance().getDroneName();
                onChanged();
                return this;
            }

            public Builder setDroneNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneName_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4961setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4960mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceTempConnectInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceTempConnectInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.droneSn_ = "";
            this.droneName_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceTempConnectInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.droneSn_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 21) {
                                this.droneBatteryPercentage_ = codedInputStream.readFloat();
                            } else if (tag == 24) {
                                this.isMatched_ = codedInputStream.readUInt32();
                            } else if (tag == 34) {
                                this.droneName_ = codedInputStream.readStringRequireUtf8();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DeviceTempConnectInfo_descriptor;
        }

        public static DeviceTempConnectInfo parseFrom(ByteBuffer byteBuffer) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceTempConnectInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceTempConnectInfo parseFrom(ByteString byteString) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(byteString);
        }

        public static DeviceTempConnectInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceTempConnectInfo parseFrom(byte[] bArr) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(bArr);
        }

        public static DeviceTempConnectInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceTempConnectInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceTempConnectInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceTempConnectInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceTempConnectInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceTempConnectInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceTempConnectInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceTempConnectInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4940toBuilder();
        }

        public static Builder newBuilder(DeviceTempConnectInfo deviceTempConnectInfo) {
            return DEFAULT_INSTANCE.m4940toBuilder().mergeFrom(deviceTempConnectInfo);
        }

        public static DeviceTempConnectInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceTempConnectInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceTempConnectInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DeviceTempConnectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceTempConnectInfo.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public String getDroneSn() {
            Object obj = this.droneSn_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneSn_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public ByteString getDroneSnBytes() {
            Object obj = this.droneSn_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneSn_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public float getDroneBatteryPercentage() {
            return this.droneBatteryPercentage_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public int getIsMatched() {
            return this.isMatched_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public String getDroneName() {
            Object obj = this.droneName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DeviceTempConnectInfoOrBuilder
        public ByteString getDroneNameBytes() {
            Object obj = this.droneName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!GeneratedMessageV3.isStringEmpty(this.droneSn_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.droneSn_);
            }
            if (Float.floatToRawIntBits(this.droneBatteryPercentage_) != 0) {
                codedOutputStream.writeFloat(2, this.droneBatteryPercentage_);
            }
            int i = this.isMatched_;
            if (i != 0) {
                codedOutputStream.writeUInt32(3, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.droneName_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.droneSn_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.droneSn_) + 0;
            }
            if (Float.floatToRawIntBits(this.droneBatteryPercentage_) != 0) {
                iComputeStringSize = CodedOutputStream.computeFloatSize(2, this.droneBatteryPercentage_) + iComputeStringSize;
            }
            int i2 = this.isMatched_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeUInt32Size(3, i2) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneName_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.droneName_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceTempConnectInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceTempConnectInfo deviceTempConnectInfo = (DeviceTempConnectInfo) obj;
            return getDroneSn().equals(deviceTempConnectInfo.getDroneSn()) && Float.floatToIntBits(getDroneBatteryPercentage()) == Float.floatToIntBits(deviceTempConnectInfo.getDroneBatteryPercentage()) && getIsMatched() == deviceTempConnectInfo.getIsMatched() && getDroneName().equals(deviceTempConnectInfo.getDroneName()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceTempConnectInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDroneName().hashCode() + ((((getIsMatched() + ((((Float.floatToIntBits(getDroneBatteryPercentage()) + ((((getDroneSn().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4941newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4940toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4937newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceTempConnectInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceTempConnectInfo m4943getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DeviceTempConnectInfoOrBuilder.class */
    public interface DeviceTempConnectInfoOrBuilder extends MessageOrBuilder {
        String getDroneSn();

        ByteString getDroneSnBytes();

        float getDroneBatteryPercentage();

        int getIsMatched();

        String getDroneName();

        ByteString getDroneNameBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessage.class */
    public static final class DroneCommandMessage extends GeneratedMessageV3 implements DroneCommandMessageOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PARAMS_LIST_FIELD_NUMBER = 1;
        private static final DroneCommandMessage DEFAULT_INSTANCE = new DroneCommandMessage();
        private static final Parser<DroneCommandMessage> PARSER = new AbstractParser<DroneCommandMessage>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessage.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneCommandMessage m4991parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneCommandMessage(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneCommandRequest> paramsList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessage$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneCommandMessageOrBuilder {
            private int bitField0_;
            private List<DroneCommandRequest> paramsList_;
            private RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> paramsListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessage_descriptor;
            }

            private Builder() {
                this.paramsList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.paramsList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getParamsListFieldBuilder();
                }
            }

            private void ensureParamsListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.paramsList_ = new ArrayList(this.paramsList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> getParamsListFieldBuilder() {
                if (this.paramsListBuilder_ == null) {
                    this.paramsListBuilder_ = new RepeatedFieldBuilderV3<>(this.paramsList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.paramsList_ = null;
                }
                return this.paramsListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandMessage.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5024clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.paramsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessage_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessage m5026getDefaultInstanceForType() {
                return DroneCommandMessage.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessage m5023build() throws UninitializedMessageException {
                DroneCommandMessage droneCommandMessageM5022buildPartial = m5022buildPartial();
                if (droneCommandMessageM5022buildPartial.isInitialized()) {
                    return droneCommandMessageM5022buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneCommandMessageM5022buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessage m5022buildPartial() {
                DroneCommandMessage droneCommandMessage = new DroneCommandMessage(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.paramsList_ = Collections.unmodifiableList(this.paramsList_);
                        this.bitField0_ &= -2;
                    }
                    droneCommandMessage.paramsList_ = this.paramsList_;
                } else {
                    droneCommandMessage.paramsList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return droneCommandMessage;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5029clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5013setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5012clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5011clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5010setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5009addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5018mergeFrom(Message message) {
                if (message instanceof DroneCommandMessage) {
                    return mergeFrom((DroneCommandMessage) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneCommandMessage droneCommandMessage) {
                if (droneCommandMessage == DroneCommandMessage.getDefaultInstance()) {
                    return this;
                }
                if (this.paramsListBuilder_ == null) {
                    if (!droneCommandMessage.paramsList_.isEmpty()) {
                        if (this.paramsList_.isEmpty()) {
                            this.paramsList_ = droneCommandMessage.paramsList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureParamsListIsMutable();
                            this.paramsList_.addAll(droneCommandMessage.paramsList_);
                        }
                        onChanged();
                    }
                } else if (!droneCommandMessage.paramsList_.isEmpty()) {
                    if (this.paramsListBuilder_.isEmpty()) {
                        this.paramsListBuilder_.dispose();
                        this.paramsListBuilder_ = null;
                        this.paramsList_ = droneCommandMessage.paramsList_;
                        this.bitField0_ &= -2;
                        this.paramsListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getParamsListFieldBuilder() : null;
                    } else {
                        this.paramsListBuilder_.addAllMessages(droneCommandMessage.paramsList_);
                    }
                }
                m5007mergeUnknownFields(((GeneratedMessageV3) droneCommandMessage).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5027mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneCommandMessage droneCommandMessage = null;
                try {
                    try {
                        droneCommandMessage = (DroneCommandMessage) DroneCommandMessage.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneCommandMessage.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneCommandMessage) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
            public List<DroneCommandRequest> getParamsListList() {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.paramsList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
            public int getParamsListCount() {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
            public DroneCommandRequest getParamsList(int i) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setParamsList(int i, DroneCommandRequest droneCommandRequest) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, droneCommandRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneCommandRequest);
                }
                return this;
            }

            public Builder setParamsList(int i, DroneCommandRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, builder.m5117build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m5117build());
                }
                return this;
            }

            public Builder addParamsList(DroneCommandRequest droneCommandRequest) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(droneCommandRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneCommandRequest);
                }
                return this;
            }

            public Builder addParamsList(int i, DroneCommandRequest droneCommandRequest) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, droneCommandRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneCommandRequest);
                }
                return this;
            }

            public Builder addParamsList(DroneCommandRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(builder.m5117build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m5117build());
                }
                return this;
            }

            public Builder addParamsList(int i, DroneCommandRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, builder.m5117build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m5117build());
                }
                return this;
            }

            public Builder addAllParamsList(Iterable<? extends DroneCommandRequest> iterable) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.paramsList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearParamsList() {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.paramsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeParamsList(int i) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneCommandRequest.Builder getParamsListBuilder(int i) {
                return getParamsListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
            public DroneCommandRequestOrBuilder getParamsListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : (DroneCommandRequestOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
            public List<? extends DroneCommandRequestOrBuilder> getParamsListOrBuilderList() {
                RepeatedFieldBuilderV3<DroneCommandRequest, DroneCommandRequest.Builder, DroneCommandRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.paramsList_);
            }

            public DroneCommandRequest.Builder addParamsListBuilder() {
                return getParamsListFieldBuilder().addBuilder(DroneCommandRequest.getDefaultInstance());
            }

            public DroneCommandRequest.Builder addParamsListBuilder(int i) {
                return getParamsListFieldBuilder().addBuilder(i, DroneCommandRequest.getDefaultInstance());
            }

            public List<DroneCommandRequest.Builder> getParamsListBuilderList() {
                return getParamsListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5008setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5007mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneCommandMessage(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneCommandMessage() {
            this.memoizedIsInitialized = (byte) -1;
            this.paramsList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneCommandMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                UninitializedMessageException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        try {
                            try {
                                tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        if (!(z & true)) {
                                            boolean z3 = z;
                                            this.paramsList_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.paramsList_.add((DroneCommandRequest) codedInputStream.readMessage(DroneCommandRequest.parser(), extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.paramsList_ = Collections.unmodifiableList(this.paramsList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.paramsList_ = Collections.unmodifiableList(this.paramsList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessage_descriptor;
        }

        public static DroneCommandMessage parseFrom(ByteBuffer byteBuffer) {
            return (DroneCommandMessage) PARSER.parseFrom(byteBuffer);
        }

        public static DroneCommandMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessage) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneCommandMessage parseFrom(ByteString byteString) {
            return (DroneCommandMessage) PARSER.parseFrom(byteString);
        }

        public static DroneCommandMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessage) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneCommandMessage parseFrom(byte[] bArr) {
            return (DroneCommandMessage) PARSER.parseFrom(bArr);
        }

        public static DroneCommandMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessage) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneCommandMessage parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneCommandMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandMessage parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneCommandMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandMessage parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneCommandMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4987toBuilder();
        }

        public static Builder newBuilder(DroneCommandMessage droneCommandMessage) {
            return DEFAULT_INSTANCE.m4987toBuilder().mergeFrom(droneCommandMessage);
        }

        public static DroneCommandMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneCommandMessage> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneCommandMessage();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandMessage.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
        public List<DroneCommandRequest> getParamsListList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
        public List<? extends DroneCommandRequestOrBuilder> getParamsListOrBuilderList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
        public int getParamsListCount() {
            return this.paramsList_.size();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
        public DroneCommandRequest getParamsList(int i) {
            return this.paramsList_.get(i);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageOrBuilder
        public DroneCommandRequestOrBuilder getParamsListOrBuilder(int i) {
            return this.paramsList_.get(i);
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            for (int i = 0; i < this.paramsList_.size(); i++) {
                codedOutputStream.writeMessage(1, this.paramsList_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.paramsList_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.paramsList_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneCommandMessage)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneCommandMessage droneCommandMessage = (DroneCommandMessage) obj;
            return getParamsListList().equals(droneCommandMessage.getParamsListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneCommandMessage).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getParamsListCount() > 0) {
                iHashCode = getParamsListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4988newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4987toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4984newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneCommandMessage> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneCommandMessage m4990getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessageOrBuilder.class */
    public interface DroneCommandMessageOrBuilder extends MessageOrBuilder {
        List<DroneCommandRequest> getParamsListList();

        DroneCommandRequest getParamsList(int i);

        int getParamsListCount();

        List<? extends DroneCommandRequestOrBuilder> getParamsListOrBuilderList();

        DroneCommandRequestOrBuilder getParamsListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessageResponse.class */
    public static final class DroneCommandMessageResponse extends GeneratedMessageV3 implements DroneCommandMessageResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESPONS_LIST_FIELD_NUMBER = 1;
        private static final DroneCommandMessageResponse DEFAULT_INSTANCE = new DroneCommandMessageResponse();
        private static final Parser<DroneCommandMessageResponse> PARSER = new AbstractParser<DroneCommandMessageResponse>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneCommandMessageResponse m5038parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneCommandMessageResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneCommandResponse> responsList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessageResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneCommandMessageResponseOrBuilder {
            private int bitField0_;
            private List<DroneCommandResponse> responsList_;
            private RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> responsListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessageResponse_descriptor;
            }

            private Builder() {
                this.responsList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.responsList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getResponsListFieldBuilder();
                }
            }

            private void ensureResponsListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.responsList_ = new ArrayList(this.responsList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> getResponsListFieldBuilder() {
                if (this.responsListBuilder_ == null) {
                    this.responsListBuilder_ = new RepeatedFieldBuilderV3<>(this.responsList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.responsList_ = null;
                }
                return this.responsListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessageResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandMessageResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5071clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.responsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessageResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessageResponse m5073getDefaultInstanceForType() {
                return DroneCommandMessageResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessageResponse m5070build() throws UninitializedMessageException {
                DroneCommandMessageResponse droneCommandMessageResponseM5069buildPartial = m5069buildPartial();
                if (droneCommandMessageResponseM5069buildPartial.isInitialized()) {
                    return droneCommandMessageResponseM5069buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneCommandMessageResponseM5069buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandMessageResponse m5069buildPartial() {
                DroneCommandMessageResponse droneCommandMessageResponse = new DroneCommandMessageResponse(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.responsList_ = Collections.unmodifiableList(this.responsList_);
                        this.bitField0_ &= -2;
                    }
                    droneCommandMessageResponse.responsList_ = this.responsList_;
                } else {
                    droneCommandMessageResponse.responsList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return droneCommandMessageResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5076clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5060setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5059clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5058clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5057setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5056addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5065mergeFrom(Message message) {
                if (message instanceof DroneCommandMessageResponse) {
                    return mergeFrom((DroneCommandMessageResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneCommandMessageResponse droneCommandMessageResponse) {
                if (droneCommandMessageResponse == DroneCommandMessageResponse.getDefaultInstance()) {
                    return this;
                }
                if (this.responsListBuilder_ == null) {
                    if (!droneCommandMessageResponse.responsList_.isEmpty()) {
                        if (this.responsList_.isEmpty()) {
                            this.responsList_ = droneCommandMessageResponse.responsList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureResponsListIsMutable();
                            this.responsList_.addAll(droneCommandMessageResponse.responsList_);
                        }
                        onChanged();
                    }
                } else if (!droneCommandMessageResponse.responsList_.isEmpty()) {
                    if (this.responsListBuilder_.isEmpty()) {
                        this.responsListBuilder_.dispose();
                        this.responsListBuilder_ = null;
                        this.responsList_ = droneCommandMessageResponse.responsList_;
                        this.bitField0_ &= -2;
                        this.responsListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getResponsListFieldBuilder() : null;
                    } else {
                        this.responsListBuilder_.addAllMessages(droneCommandMessageResponse.responsList_);
                    }
                }
                m5054mergeUnknownFields(((GeneratedMessageV3) droneCommandMessageResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5074mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneCommandMessageResponse droneCommandMessageResponse = null;
                try {
                    try {
                        droneCommandMessageResponse = (DroneCommandMessageResponse) DroneCommandMessageResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneCommandMessageResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneCommandMessageResponse) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
            public List<DroneCommandResponse> getResponsListList() {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.responsList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
            public int getResponsListCount() {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.responsList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
            public DroneCommandResponse getResponsList(int i) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.responsList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setResponsList(int i, DroneCommandResponse droneCommandResponse) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandResponse.getClass();
                    ensureResponsListIsMutable();
                    this.responsList_.set(i, droneCommandResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneCommandResponse);
                }
                return this;
            }

            public Builder setResponsList(int i, DroneCommandResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureResponsListIsMutable();
                    this.responsList_.set(i, builder.m5164build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m5164build());
                }
                return this;
            }

            public Builder addResponsList(DroneCommandResponse droneCommandResponse) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandResponse.getClass();
                    ensureResponsListIsMutable();
                    this.responsList_.add(droneCommandResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneCommandResponse);
                }
                return this;
            }

            public Builder addResponsList(int i, DroneCommandResponse droneCommandResponse) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneCommandResponse.getClass();
                    ensureResponsListIsMutable();
                    this.responsList_.add(i, droneCommandResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneCommandResponse);
                }
                return this;
            }

            public Builder addResponsList(DroneCommandResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureResponsListIsMutable();
                    this.responsList_.add(builder.m5164build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m5164build());
                }
                return this;
            }

            public Builder addResponsList(int i, DroneCommandResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureResponsListIsMutable();
                    this.responsList_.add(i, builder.m5164build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m5164build());
                }
                return this;
            }

            public Builder addAllResponsList(Iterable<? extends DroneCommandResponse> iterable) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureResponsListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.responsList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearResponsList() {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.responsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeResponsList(int i) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureResponsListIsMutable();
                    this.responsList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneCommandResponse.Builder getResponsListBuilder(int i) {
                return getResponsListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
            public DroneCommandResponseOrBuilder getResponsListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.responsList_.get(i) : (DroneCommandResponseOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
            public List<? extends DroneCommandResponseOrBuilder> getResponsListOrBuilderList() {
                RepeatedFieldBuilderV3<DroneCommandResponse, DroneCommandResponse.Builder, DroneCommandResponseOrBuilder> repeatedFieldBuilderV3 = this.responsListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.responsList_);
            }

            public DroneCommandResponse.Builder addResponsListBuilder() {
                return getResponsListFieldBuilder().addBuilder(DroneCommandResponse.getDefaultInstance());
            }

            public DroneCommandResponse.Builder addResponsListBuilder(int i) {
                return getResponsListFieldBuilder().addBuilder(i, DroneCommandResponse.getDefaultInstance());
            }

            public List<DroneCommandResponse.Builder> getResponsListBuilderList() {
                return getResponsListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5055setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5054mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneCommandMessageResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneCommandMessageResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.responsList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneCommandMessageResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                UninitializedMessageException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        try {
                            try {
                                tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        if (!(z & true)) {
                                            boolean z3 = z;
                                            this.responsList_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.responsList_.add((DroneCommandResponse) codedInputStream.readMessage(DroneCommandResponse.parser(), extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.responsList_ = Collections.unmodifiableList(this.responsList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.responsList_ = Collections.unmodifiableList(this.responsList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessageResponse_descriptor;
        }

        public static DroneCommandMessageResponse parseFrom(ByteBuffer byteBuffer) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(byteBuffer);
        }

        public static DroneCommandMessageResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneCommandMessageResponse parseFrom(ByteString byteString) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(byteString);
        }

        public static DroneCommandMessageResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneCommandMessageResponse parseFrom(byte[] bArr) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(bArr);
        }

        public static DroneCommandMessageResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandMessageResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneCommandMessageResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneCommandMessageResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandMessageResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneCommandMessageResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandMessageResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneCommandMessageResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5034toBuilder();
        }

        public static Builder newBuilder(DroneCommandMessageResponse droneCommandMessageResponse) {
            return DEFAULT_INSTANCE.m5034toBuilder().mergeFrom(droneCommandMessageResponse);
        }

        public static DroneCommandMessageResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneCommandMessageResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneCommandMessageResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandMessageResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandMessageResponse.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
        public List<DroneCommandResponse> getResponsListList() {
            return this.responsList_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
        public List<? extends DroneCommandResponseOrBuilder> getResponsListOrBuilderList() {
            return this.responsList_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
        public int getResponsListCount() {
            return this.responsList_.size();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
        public DroneCommandResponse getResponsList(int i) {
            return this.responsList_.get(i);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandMessageResponseOrBuilder
        public DroneCommandResponseOrBuilder getResponsListOrBuilder(int i) {
            return this.responsList_.get(i);
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            for (int i = 0; i < this.responsList_.size(); i++) {
                codedOutputStream.writeMessage(1, this.responsList_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.responsList_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.responsList_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneCommandMessageResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneCommandMessageResponse droneCommandMessageResponse = (DroneCommandMessageResponse) obj;
            return getResponsListList().equals(droneCommandMessageResponse.getResponsListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneCommandMessageResponse).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getResponsListCount() > 0) {
                iHashCode = getResponsListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5035newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5034toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5031newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneCommandMessageResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneCommandMessageResponse m5037getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandMessageResponseOrBuilder.class */
    public interface DroneCommandMessageResponseOrBuilder extends MessageOrBuilder {
        List<DroneCommandResponse> getResponsListList();

        DroneCommandResponse getResponsList(int i);

        int getResponsListCount();

        List<? extends DroneCommandResponseOrBuilder> getResponsListOrBuilderList();

        DroneCommandResponseOrBuilder getResponsListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandRequest.class */
    public static final class DroneCommandRequest extends GeneratedMessageV3 implements DroneCommandRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PARAM_ID_FIELD_NUMBER = 1;
        public static final int PARAM_TYPE_FIELD_NUMBER = 2;
        public static final int PARAM_VALUE_FIELD_NUMBER = 3;
        private static final DroneCommandRequest DEFAULT_INSTANCE = new DroneCommandRequest();
        private static final Parser<DroneCommandRequest> PARSER = new AbstractParser<DroneCommandRequest>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneCommandRequest m5085parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneCommandRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private int paramId_;
        private int paramType_;
        private ByteString paramValue_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneCommandRequestOrBuilder {
            private int paramId_;
            private int paramType_;
            private ByteString paramValue_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandRequest_descriptor;
            }

            private Builder() {
                this.paramType_ = 0;
                this.paramValue_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.paramType_ = 0;
                this.paramValue_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5118clear() {
                super.clear();
                this.paramId_ = 0;
                this.paramType_ = 0;
                this.paramValue_ = ByteString.EMPTY;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandRequest m5120getDefaultInstanceForType() {
                return DroneCommandRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandRequest m5117build() throws UninitializedMessageException {
                DroneCommandRequest droneCommandRequestM5116buildPartial = m5116buildPartial();
                if (droneCommandRequestM5116buildPartial.isInitialized()) {
                    return droneCommandRequestM5116buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneCommandRequestM5116buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandRequest m5116buildPartial() {
                DroneCommandRequest droneCommandRequest = new DroneCommandRequest(this);
                droneCommandRequest.paramId_ = this.paramId_;
                droneCommandRequest.paramType_ = this.paramType_;
                droneCommandRequest.paramValue_ = this.paramValue_;
                onBuilt();
                return droneCommandRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5123clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5107setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5106clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5105clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5104setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5103addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5112mergeFrom(Message message) {
                if (message instanceof DroneCommandRequest) {
                    return mergeFrom((DroneCommandRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneCommandRequest droneCommandRequest) {
                if (droneCommandRequest == DroneCommandRequest.getDefaultInstance()) {
                    return this;
                }
                if (droneCommandRequest.getParamId() != 0) {
                    setParamId(droneCommandRequest.getParamId());
                }
                if (droneCommandRequest.paramType_ != 0) {
                    setParamTypeValue(droneCommandRequest.getParamTypeValue());
                }
                if (droneCommandRequest.getParamValue() != ByteString.EMPTY) {
                    setParamValue(droneCommandRequest.getParamValue());
                }
                m5101mergeUnknownFields(((GeneratedMessageV3) droneCommandRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5121mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneCommandRequest droneCommandRequest = null;
                try {
                    try {
                        droneCommandRequest = (DroneCommandRequest) DroneCommandRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneCommandRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneCommandRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
            public int getParamId() {
                return this.paramId_;
            }

            public Builder setParamId(int i) {
                this.paramId_ = i;
                onChanged();
                return this;
            }

            public Builder clearParamId() {
                this.paramId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
            public int getParamTypeValue() {
                return this.paramType_;
            }

            public Builder setParamTypeValue(int i) {
                this.paramType_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
            public DroneBaseParamModel.DroneParameterType getParamType() {
                DroneBaseParamModel.DroneParameterType droneParameterTypeValueOf = DroneBaseParamModel.DroneParameterType.valueOf(this.paramType_);
                DroneBaseParamModel.DroneParameterType droneParameterType = droneParameterTypeValueOf;
                if (droneParameterTypeValueOf == null) {
                    droneParameterType = DroneBaseParamModel.DroneParameterType.UNRECOGNIZED;
                }
                return droneParameterType;
            }

            public Builder setParamType(DroneBaseParamModel.DroneParameterType droneParameterType) {
                droneParameterType.getClass();
                this.paramType_ = droneParameterType.getNumber();
                onChanged();
                return this;
            }

            public Builder clearParamType() {
                this.paramType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
            public ByteString getParamValue() {
                return this.paramValue_;
            }

            public Builder setParamValue(ByteString byteString) {
                byteString.getClass();
                this.paramValue_ = byteString;
                onChanged();
                return this;
            }

            public Builder clearParamValue() {
                this.paramValue_ = DroneCommandRequest.getDefaultInstance().getParamValue();
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5102setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5101mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneCommandRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneCommandRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.paramType_ = 0;
            this.paramValue_ = ByteString.EMPTY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneCommandRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.paramId_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.paramType_ = codedInputStream.readEnum();
                                } else if (tag == 26) {
                                    this.paramValue_ = codedInputStream.readBytes();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandRequest_descriptor;
        }

        public static DroneCommandRequest parseFrom(ByteBuffer byteBuffer) {
            return (DroneCommandRequest) PARSER.parseFrom(byteBuffer);
        }

        public static DroneCommandRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneCommandRequest parseFrom(ByteString byteString) {
            return (DroneCommandRequest) PARSER.parseFrom(byteString);
        }

        public static DroneCommandRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneCommandRequest parseFrom(byte[] bArr) {
            return (DroneCommandRequest) PARSER.parseFrom(bArr);
        }

        public static DroneCommandRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneCommandRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneCommandRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneCommandRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneCommandRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5081toBuilder();
        }

        public static Builder newBuilder(DroneCommandRequest droneCommandRequest) {
            return DEFAULT_INSTANCE.m5081toBuilder().mergeFrom(droneCommandRequest);
        }

        public static DroneCommandRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneCommandRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneCommandRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandRequest.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
        public int getParamId() {
            return this.paramId_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
        public int getParamTypeValue() {
            return this.paramType_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
        public DroneBaseParamModel.DroneParameterType getParamType() {
            DroneBaseParamModel.DroneParameterType droneParameterTypeValueOf = DroneBaseParamModel.DroneParameterType.valueOf(this.paramType_);
            DroneBaseParamModel.DroneParameterType droneParameterType = droneParameterTypeValueOf;
            if (droneParameterTypeValueOf == null) {
                droneParameterType = DroneBaseParamModel.DroneParameterType.UNRECOGNIZED;
            }
            return droneParameterType;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandRequestOrBuilder
        public ByteString getParamValue() {
            return this.paramValue_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.paramId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (this.paramType_ != DroneBaseParamModel.DroneParameterType.UNKOWN.getNumber()) {
                codedOutputStream.writeEnum(2, this.paramType_);
            }
            if (!this.paramValue_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.paramValue_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            int i2 = this.paramId_;
            if (i2 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            if (this.paramType_ != DroneBaseParamModel.DroneParameterType.UNKOWN.getNumber()) {
                iComputeBytesSize = CodedOutputStream.computeEnumSize(2, this.paramType_) + iComputeBytesSize;
            }
            if (!this.paramValue_.isEmpty()) {
                iComputeBytesSize = CodedOutputStream.computeBytesSize(3, this.paramValue_) + iComputeBytesSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBytesSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneCommandRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneCommandRequest droneCommandRequest = (DroneCommandRequest) obj;
            return getParamId() == droneCommandRequest.getParamId() && this.paramType_ == droneCommandRequest.paramType_ && getParamValue().equals(droneCommandRequest.getParamValue()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneCommandRequest).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getParamValue().hashCode() + i.a((((getParamId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.paramType_, 37, 3, 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5082newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5081toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5078newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneCommandRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneCommandRequest m5084getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandRequestOrBuilder.class */
    public interface DroneCommandRequestOrBuilder extends MessageOrBuilder {
        int getParamId();

        int getParamTypeValue();

        DroneBaseParamModel.DroneParameterType getParamType();

        ByteString getParamValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandResponse.class */
    public static final class DroneCommandResponse extends GeneratedMessageV3 implements DroneCommandResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RSP_MESSAGE_FIELD_NUMBER = 1;
        public static final int PARAM_ID_FIELD_NUMBER = 2;
        private static final DroneCommandResponse DEFAULT_INSTANCE = new DroneCommandResponse();
        private static final Parser<DroneCommandResponse> PARSER = new AbstractParser<DroneCommandResponse>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneCommandResponse m5132parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneCommandResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private AutelMessageOuterClass.RspMessage rspMessage_;
        private int paramId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneCommandResponseOrBuilder {
            private AutelMessageOuterClass.RspMessage rspMessage_;
            private SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> rspMessageBuilder_;
            private int paramId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandResponse_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> getRspMessageFieldBuilder() {
                if (this.rspMessageBuilder_ == null) {
                    this.rspMessageBuilder_ = new SingleFieldBuilderV3<>(getRspMessage(), getParentForChildren(), isClean());
                    this.rspMessage_ = null;
                }
                return this.rspMessageBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5165clear() {
                super.clear();
                if (this.rspMessageBuilder_ == null) {
                    this.rspMessage_ = null;
                } else {
                    this.rspMessage_ = null;
                    this.rspMessageBuilder_ = null;
                }
                this.paramId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandResponse m5167getDefaultInstanceForType() {
                return DroneCommandResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandResponse m5164build() throws UninitializedMessageException {
                DroneCommandResponse droneCommandResponseM5163buildPartial = m5163buildPartial();
                if (droneCommandResponseM5163buildPartial.isInitialized()) {
                    return droneCommandResponseM5163buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneCommandResponseM5163buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommandResponse m5163buildPartial() {
                DroneCommandResponse droneCommandResponse = new DroneCommandResponse(this);
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneCommandResponse.rspMessage_ = this.rspMessage_;
                } else {
                    droneCommandResponse.rspMessage_ = singleFieldBuilderV3.build();
                }
                droneCommandResponse.paramId_ = this.paramId_;
                onBuilt();
                return droneCommandResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5170clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5154setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5153clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5152clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5151setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5150addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5159mergeFrom(Message message) {
                if (message instanceof DroneCommandResponse) {
                    return mergeFrom((DroneCommandResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneCommandResponse droneCommandResponse) {
                if (droneCommandResponse == DroneCommandResponse.getDefaultInstance()) {
                    return this;
                }
                if (droneCommandResponse.hasRspMessage()) {
                    mergeRspMessage(droneCommandResponse.getRspMessage());
                }
                if (droneCommandResponse.getParamId() != 0) {
                    setParamId(droneCommandResponse.getParamId());
                }
                m5148mergeUnknownFields(((GeneratedMessageV3) droneCommandResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5168mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneCommandResponse droneCommandResponse = null;
                try {
                    try {
                        droneCommandResponse = (DroneCommandResponse) DroneCommandResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneCommandResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneCommandResponse) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
            public boolean hasRspMessage() {
                return (this.rspMessageBuilder_ == null && this.rspMessage_ == null) ? false : true;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
            public AutelMessageOuterClass.RspMessage getRspMessage() {
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                AutelMessageOuterClass.RspMessage rspMessage = this.rspMessage_;
                AutelMessageOuterClass.RspMessage defaultInstance = rspMessage;
                if (rspMessage == null) {
                    defaultInstance = AutelMessageOuterClass.RspMessage.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setRspMessage(AutelMessageOuterClass.RspMessage rspMessage) {
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rspMessage.getClass();
                    this.rspMessage_ = rspMessage;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rspMessage);
                }
                return this;
            }

            public Builder setRspMessage(AutelMessageOuterClass.RspMessage.Builder builder) {
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.rspMessage_ = builder.m857build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m857build());
                }
                return this;
            }

            public Builder mergeRspMessage(AutelMessageOuterClass.RspMessage rspMessage) {
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 == null) {
                    AutelMessageOuterClass.RspMessage rspMessage2 = this.rspMessage_;
                    if (rspMessage2 != null) {
                        this.rspMessage_ = AutelMessageOuterClass.RspMessage.newBuilder(rspMessage2).mergeFrom(rspMessage).m856buildPartial();
                    } else {
                        this.rspMessage_ = rspMessage;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(rspMessage);
                }
                return this;
            }

            public Builder clearRspMessage() {
                if (this.rspMessageBuilder_ == null) {
                    this.rspMessage_ = null;
                    onChanged();
                } else {
                    this.rspMessage_ = null;
                    this.rspMessageBuilder_ = null;
                }
                return this;
            }

            public AutelMessageOuterClass.RspMessage.Builder getRspMessageBuilder() {
                onChanged();
                return getRspMessageFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
            public AutelMessageOuterClass.RspMessageOrBuilder getRspMessageOrBuilder() {
                SingleFieldBuilderV3<AutelMessageOuterClass.RspMessage, AutelMessageOuterClass.RspMessage.Builder, AutelMessageOuterClass.RspMessageOrBuilder> singleFieldBuilderV3 = this.rspMessageBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (AutelMessageOuterClass.RspMessageOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                AutelMessageOuterClass.RspMessage rspMessage = this.rspMessage_;
                AutelMessageOuterClass.RspMessage defaultInstance = rspMessage;
                if (rspMessage == null) {
                    defaultInstance = AutelMessageOuterClass.RspMessage.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
            public int getParamId() {
                return this.paramId_;
            }

            public Builder setParamId(int i) {
                this.paramId_ = i;
                onChanged();
                return this;
            }

            public Builder clearParamId() {
                this.paramId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5149setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5148mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneCommandResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneCommandResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneCommandResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    AutelMessageOuterClass.RspMessage.Builder builderM821toBuilder = null;
                                    AutelMessageOuterClass.RspMessage rspMessage = this.rspMessage_;
                                    builderM821toBuilder = rspMessage != null ? rspMessage.m821toBuilder() : builderM821toBuilder;
                                    AutelMessageOuterClass.RspMessage.Builder builder = builderM821toBuilder;
                                    AutelMessageOuterClass.RspMessage rspMessage2 = (AutelMessageOuterClass.RspMessage) codedInputStream.readMessage(AutelMessageOuterClass.RspMessage.parser(), extensionRegistryLite);
                                    this.rspMessage_ = rspMessage2;
                                    if (builder != null) {
                                        AutelMessageOuterClass.RspMessage.Builder builder2 = builderM821toBuilder;
                                        builder2.mergeFrom(rspMessage2);
                                        this.rspMessage_ = builder2.m856buildPartial();
                                    }
                                } else if (tag == 16) {
                                    this.paramId_ = codedInputStream.readUInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandResponse_descriptor;
        }

        public static DroneCommandResponse parseFrom(ByteBuffer byteBuffer) {
            return (DroneCommandResponse) PARSER.parseFrom(byteBuffer);
        }

        public static DroneCommandResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneCommandResponse parseFrom(ByteString byteString) {
            return (DroneCommandResponse) PARSER.parseFrom(byteString);
        }

        public static DroneCommandResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneCommandResponse parseFrom(byte[] bArr) {
            return (DroneCommandResponse) PARSER.parseFrom(bArr);
        }

        public static DroneCommandResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommandResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneCommandResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneCommandResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneCommandResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommandResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneCommandResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5128toBuilder();
        }

        public static Builder newBuilder(DroneCommandResponse droneCommandResponse) {
            return DEFAULT_INSTANCE.m5128toBuilder().mergeFrom(droneCommandResponse);
        }

        public static DroneCommandResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneCommandResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneCommandResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneCommandResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommandResponse.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
        public boolean hasRspMessage() {
            return this.rspMessage_ != null;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
        public AutelMessageOuterClass.RspMessage getRspMessage() {
            AutelMessageOuterClass.RspMessage rspMessage = this.rspMessage_;
            AutelMessageOuterClass.RspMessage defaultInstance = rspMessage;
            if (rspMessage == null) {
                defaultInstance = AutelMessageOuterClass.RspMessage.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
        public AutelMessageOuterClass.RspMessageOrBuilder getRspMessageOrBuilder() {
            return getRspMessage();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneCommandResponseOrBuilder
        public int getParamId() {
            return this.paramId_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (this.rspMessage_ != null) {
                codedOutputStream.writeMessage(1, getRspMessage());
            }
            int i = this.paramId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            if (this.rspMessage_ != null) {
                iComputeUInt32Size = CodedOutputStream.computeMessageSize(1, getRspMessage()) + 0;
            }
            int i2 = this.paramId_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i2) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneCommandResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneCommandResponse droneCommandResponse = (DroneCommandResponse) obj;
            if (hasRspMessage() != droneCommandResponse.hasRspMessage()) {
                return false;
            }
            return (!hasRspMessage() || getRspMessage().equals(droneCommandResponse.getRspMessage())) && getParamId() == droneCommandResponse.getParamId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneCommandResponse).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasRspMessage()) {
                iHashCode = getRspMessage().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getParamId() + b.a(iHashCode, 37, 2, 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5129newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5128toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5125newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneCommandResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneCommandResponse m5131getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneCommandResponseOrBuilder.class */
    public interface DroneCommandResponseOrBuilder extends MessageOrBuilder {
        boolean hasRspMessage();

        AutelMessageOuterClass.RspMessage getRspMessage();

        AutelMessageOuterClass.RspMessageOrBuilder getRspMessageOrBuilder();

        int getParamId();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneDevicesInfo.class */
    public static final class DroneDevicesInfo extends GeneratedMessageV3 implements DroneDevicesInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICETYPE_FIELD_NUMBER = 1;
        public static final int DRONESN_FIELD_NUMBER = 2;
        public static final int DRONEVERSION_FIELD_NUMBER = 3;
        public static final int CAMERATYPE_FIELD_NUMBER = 4;
        public static final int CAMERASN_FIELD_NUMBER = 5;
        public static final int CAMERAVERSION_FIELD_NUMBER = 6;
        public static final int BATTERYSN_FIELD_NUMBER = 7;
        public static final int BATTERYVERSION_FIELD_NUMBER = 8;
        public static final int GIMBALSN_FIELD_NUMBER = 9;
        public static final int GIMBALVERSION_FIELD_NUMBER = 10;
        public static final int DSPSN_FIELD_NUMBER = 11;
        public static final int DSPVERSION_FIELD_NUMBER = 12;
        public static final int VISUALSN_FIELD_NUMBER = 13;
        public static final int VISUALVERSION_FIELD_NUMBER = 14;
        public static final int SONARSN_FIELD_NUMBER = 15;
        public static final int SONARVERSION_FIELD_NUMBER = 16;
        public static final int ESCSN_FIELD_NUMBER = 17;
        public static final int ESCVERSION_FIELD_NUMBER = 18;
        public static final int FIRMWAREVERSION_FIELD_NUMBER = 19;
        public static final int SECUREDATABASEVERSION_FIELD_NUMBER = 20;
        private static final DroneDevicesInfo DEFAULT_INSTANCE = new DroneDevicesInfo();
        private static final Parser<DroneDevicesInfo> PARSER = new AbstractParser<DroneDevicesInfo>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneDevicesInfo m5179parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneDevicesInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int deviceType_;
        private volatile Object droneSN_;
        private volatile Object droneVersion_;
        private int cameraType_;
        private volatile Object cameraSN_;
        private volatile Object cameraVersion_;
        private volatile Object batterySN_;
        private volatile Object batteryVersion_;
        private volatile Object gimbalSN_;
        private volatile Object gimbalVersion_;
        private volatile Object dspSN_;
        private volatile Object dspVersion_;
        private volatile Object visualSN_;
        private volatile Object visualVersion_;
        private volatile Object sonarSN_;
        private volatile Object sonarVersion_;
        private volatile Object eSCSN_;
        private volatile Object eSCVersion_;
        private volatile Object firmwareVersion_;
        private volatile Object secureDatabaseVersion_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneDevicesInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneDevicesInfoOrBuilder {
            private int deviceType_;
            private Object droneSN_;
            private Object droneVersion_;
            private int cameraType_;
            private Object cameraSN_;
            private Object cameraVersion_;
            private Object batterySN_;
            private Object batteryVersion_;
            private Object gimbalSN_;
            private Object gimbalVersion_;
            private Object dspSN_;
            private Object dspVersion_;
            private Object visualSN_;
            private Object visualVersion_;
            private Object sonarSN_;
            private Object sonarVersion_;
            private Object eSCSN_;
            private Object eSCVersion_;
            private Object firmwareVersion_;
            private Object secureDatabaseVersion_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneDevicesInfo_descriptor;
            }

            private Builder() {
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.cameraSN_ = "";
                this.cameraVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.visualSN_ = "";
                this.visualVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVersion_ = "";
                this.firmwareVersion_ = "";
                this.secureDatabaseVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.cameraSN_ = "";
                this.cameraVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.visualSN_ = "";
                this.visualVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVersion_ = "";
                this.firmwareVersion_ = "";
                this.secureDatabaseVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneDevicesInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneDevicesInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5212clear() {
                super.clear();
                this.deviceType_ = 0;
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.cameraType_ = 0;
                this.cameraSN_ = "";
                this.cameraVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.visualSN_ = "";
                this.visualVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVersion_ = "";
                this.firmwareVersion_ = "";
                this.secureDatabaseVersion_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneDevicesInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneDevicesInfo m5214getDefaultInstanceForType() {
                return DroneDevicesInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneDevicesInfo m5211build() throws UninitializedMessageException {
                DroneDevicesInfo droneDevicesInfoM5210buildPartial = m5210buildPartial();
                if (droneDevicesInfoM5210buildPartial.isInitialized()) {
                    return droneDevicesInfoM5210buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneDevicesInfoM5210buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneDevicesInfo m5210buildPartial() {
                DroneDevicesInfo droneDevicesInfo = new DroneDevicesInfo(this);
                droneDevicesInfo.deviceType_ = this.deviceType_;
                droneDevicesInfo.droneSN_ = this.droneSN_;
                droneDevicesInfo.droneVersion_ = this.droneVersion_;
                droneDevicesInfo.cameraType_ = this.cameraType_;
                droneDevicesInfo.cameraSN_ = this.cameraSN_;
                droneDevicesInfo.cameraVersion_ = this.cameraVersion_;
                droneDevicesInfo.batterySN_ = this.batterySN_;
                droneDevicesInfo.batteryVersion_ = this.batteryVersion_;
                droneDevicesInfo.gimbalSN_ = this.gimbalSN_;
                droneDevicesInfo.gimbalVersion_ = this.gimbalVersion_;
                droneDevicesInfo.dspSN_ = this.dspSN_;
                droneDevicesInfo.dspVersion_ = this.dspVersion_;
                droneDevicesInfo.visualSN_ = this.visualSN_;
                droneDevicesInfo.visualVersion_ = this.visualVersion_;
                droneDevicesInfo.sonarSN_ = this.sonarSN_;
                droneDevicesInfo.sonarVersion_ = this.sonarVersion_;
                droneDevicesInfo.eSCSN_ = this.eSCSN_;
                droneDevicesInfo.eSCVersion_ = this.eSCVersion_;
                droneDevicesInfo.firmwareVersion_ = this.firmwareVersion_;
                droneDevicesInfo.secureDatabaseVersion_ = this.secureDatabaseVersion_;
                onBuilt();
                return droneDevicesInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5217clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5201setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5200clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5199clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5198setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5197addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5206mergeFrom(Message message) {
                if (message instanceof DroneDevicesInfo) {
                    return mergeFrom((DroneDevicesInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneDevicesInfo droneDevicesInfo) {
                if (droneDevicesInfo == DroneDevicesInfo.getDefaultInstance()) {
                    return this;
                }
                if (droneDevicesInfo.getDeviceType() != 0) {
                    setDeviceType(droneDevicesInfo.getDeviceType());
                }
                if (!droneDevicesInfo.getDroneSN().isEmpty()) {
                    this.droneSN_ = droneDevicesInfo.droneSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getDroneVersion().isEmpty()) {
                    this.droneVersion_ = droneDevicesInfo.droneVersion_;
                    onChanged();
                }
                if (droneDevicesInfo.getCameraType() != 0) {
                    setCameraType(droneDevicesInfo.getCameraType());
                }
                if (!droneDevicesInfo.getCameraSN().isEmpty()) {
                    this.cameraSN_ = droneDevicesInfo.cameraSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getCameraVersion().isEmpty()) {
                    this.cameraVersion_ = droneDevicesInfo.cameraVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getBatterySN().isEmpty()) {
                    this.batterySN_ = droneDevicesInfo.batterySN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getBatteryVersion().isEmpty()) {
                    this.batteryVersion_ = droneDevicesInfo.batteryVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getGimbalSN().isEmpty()) {
                    this.gimbalSN_ = droneDevicesInfo.gimbalSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getGimbalVersion().isEmpty()) {
                    this.gimbalVersion_ = droneDevicesInfo.gimbalVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getDspSN().isEmpty()) {
                    this.dspSN_ = droneDevicesInfo.dspSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getDspVersion().isEmpty()) {
                    this.dspVersion_ = droneDevicesInfo.dspVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getVisualSN().isEmpty()) {
                    this.visualSN_ = droneDevicesInfo.visualSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getVisualVersion().isEmpty()) {
                    this.visualVersion_ = droneDevicesInfo.visualVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getSonarSN().isEmpty()) {
                    this.sonarSN_ = droneDevicesInfo.sonarSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getSonarVersion().isEmpty()) {
                    this.sonarVersion_ = droneDevicesInfo.sonarVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getESCSN().isEmpty()) {
                    this.eSCSN_ = droneDevicesInfo.eSCSN_;
                    onChanged();
                }
                if (!droneDevicesInfo.getESCVersion().isEmpty()) {
                    this.eSCVersion_ = droneDevicesInfo.eSCVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getFirmwareVersion().isEmpty()) {
                    this.firmwareVersion_ = droneDevicesInfo.firmwareVersion_;
                    onChanged();
                }
                if (!droneDevicesInfo.getSecureDatabaseVersion().isEmpty()) {
                    this.secureDatabaseVersion_ = droneDevicesInfo.secureDatabaseVersion_;
                    onChanged();
                }
                m5195mergeUnknownFields(((GeneratedMessageV3) droneDevicesInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5215mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneDevicesInfo droneDevicesInfo = null;
                try {
                    try {
                        droneDevicesInfo = (DroneDevicesInfo) DroneDevicesInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneDevicesInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneDevicesInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public int getDeviceType() {
                return this.deviceType_;
            }

            public Builder setDeviceType(int i) {
                this.deviceType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getDroneSN() {
                Object obj = this.droneSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getDroneSNBytes() {
                Object obj = this.droneSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneSN(String str) {
                str.getClass();
                this.droneSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneSN() {
                this.droneSN_ = DroneDevicesInfo.getDefaultInstance().getDroneSN();
                onChanged();
                return this;
            }

            public Builder setDroneSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getDroneVersion() {
                Object obj = this.droneVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getDroneVersionBytes() {
                Object obj = this.droneVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneVersion(String str) {
                str.getClass();
                this.droneVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneVersion() {
                this.droneVersion_ = DroneDevicesInfo.getDefaultInstance().getDroneVersion();
                onChanged();
                return this;
            }

            public Builder setDroneVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public int getCameraType() {
                return this.cameraType_;
            }

            public Builder setCameraType(int i) {
                this.cameraType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCameraType() {
                this.cameraType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getCameraSN() {
                Object obj = this.cameraSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.cameraSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getCameraSNBytes() {
                Object obj = this.cameraSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.cameraSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setCameraSN(String str) {
                str.getClass();
                this.cameraSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearCameraSN() {
                this.cameraSN_ = DroneDevicesInfo.getDefaultInstance().getCameraSN();
                onChanged();
                return this;
            }

            public Builder setCameraSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.cameraSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getCameraVersion() {
                Object obj = this.cameraVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.cameraVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getCameraVersionBytes() {
                Object obj = this.cameraVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.cameraVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setCameraVersion(String str) {
                str.getClass();
                this.cameraVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearCameraVersion() {
                this.cameraVersion_ = DroneDevicesInfo.getDefaultInstance().getCameraVersion();
                onChanged();
                return this;
            }

            public Builder setCameraVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.cameraVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getBatterySN() {
                Object obj = this.batterySN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.batterySN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getBatterySNBytes() {
                Object obj = this.batterySN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.batterySN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBatterySN(String str) {
                str.getClass();
                this.batterySN_ = str;
                onChanged();
                return this;
            }

            public Builder clearBatterySN() {
                this.batterySN_ = DroneDevicesInfo.getDefaultInstance().getBatterySN();
                onChanged();
                return this;
            }

            public Builder setBatterySNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.batterySN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getBatteryVersion() {
                Object obj = this.batteryVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.batteryVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getBatteryVersionBytes() {
                Object obj = this.batteryVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.batteryVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBatteryVersion(String str) {
                str.getClass();
                this.batteryVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearBatteryVersion() {
                this.batteryVersion_ = DroneDevicesInfo.getDefaultInstance().getBatteryVersion();
                onChanged();
                return this;
            }

            public Builder setBatteryVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.batteryVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getGimbalSN() {
                Object obj = this.gimbalSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.gimbalSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getGimbalSNBytes() {
                Object obj = this.gimbalSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.gimbalSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setGimbalSN(String str) {
                str.getClass();
                this.gimbalSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearGimbalSN() {
                this.gimbalSN_ = DroneDevicesInfo.getDefaultInstance().getGimbalSN();
                onChanged();
                return this;
            }

            public Builder setGimbalSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.gimbalSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getGimbalVersion() {
                Object obj = this.gimbalVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.gimbalVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getGimbalVersionBytes() {
                Object obj = this.gimbalVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.gimbalVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setGimbalVersion(String str) {
                str.getClass();
                this.gimbalVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearGimbalVersion() {
                this.gimbalVersion_ = DroneDevicesInfo.getDefaultInstance().getGimbalVersion();
                onChanged();
                return this;
            }

            public Builder setGimbalVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.gimbalVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getDspSN() {
                Object obj = this.dspSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.dspSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getDspSNBytes() {
                Object obj = this.dspSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.dspSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDspSN(String str) {
                str.getClass();
                this.dspSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearDspSN() {
                this.dspSN_ = DroneDevicesInfo.getDefaultInstance().getDspSN();
                onChanged();
                return this;
            }

            public Builder setDspSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.dspSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getDspVersion() {
                Object obj = this.dspVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.dspVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getDspVersionBytes() {
                Object obj = this.dspVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.dspVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDspVersion(String str) {
                str.getClass();
                this.dspVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearDspVersion() {
                this.dspVersion_ = DroneDevicesInfo.getDefaultInstance().getDspVersion();
                onChanged();
                return this;
            }

            public Builder setDspVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.dspVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getVisualSN() {
                Object obj = this.visualSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.visualSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getVisualSNBytes() {
                Object obj = this.visualSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.visualSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setVisualSN(String str) {
                str.getClass();
                this.visualSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearVisualSN() {
                this.visualSN_ = DroneDevicesInfo.getDefaultInstance().getVisualSN();
                onChanged();
                return this;
            }

            public Builder setVisualSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.visualSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getVisualVersion() {
                Object obj = this.visualVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.visualVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getVisualVersionBytes() {
                Object obj = this.visualVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.visualVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setVisualVersion(String str) {
                str.getClass();
                this.visualVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearVisualVersion() {
                this.visualVersion_ = DroneDevicesInfo.getDefaultInstance().getVisualVersion();
                onChanged();
                return this;
            }

            public Builder setVisualVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.visualVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getSonarSN() {
                Object obj = this.sonarSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.sonarSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getSonarSNBytes() {
                Object obj = this.sonarSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.sonarSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSonarSN(String str) {
                str.getClass();
                this.sonarSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearSonarSN() {
                this.sonarSN_ = DroneDevicesInfo.getDefaultInstance().getSonarSN();
                onChanged();
                return this;
            }

            public Builder setSonarSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.sonarSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getSonarVersion() {
                Object obj = this.sonarVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.sonarVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getSonarVersionBytes() {
                Object obj = this.sonarVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.sonarVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSonarVersion(String str) {
                str.getClass();
                this.sonarVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearSonarVersion() {
                this.sonarVersion_ = DroneDevicesInfo.getDefaultInstance().getSonarVersion();
                onChanged();
                return this;
            }

            public Builder setSonarVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.sonarVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getESCSN() {
                Object obj = this.eSCSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eSCSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getESCSNBytes() {
                Object obj = this.eSCSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eSCSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setESCSN(String str) {
                str.getClass();
                this.eSCSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearESCSN() {
                this.eSCSN_ = DroneDevicesInfo.getDefaultInstance().getESCSN();
                onChanged();
                return this;
            }

            public Builder setESCSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.eSCSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getESCVersion() {
                Object obj = this.eSCVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eSCVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getESCVersionBytes() {
                Object obj = this.eSCVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eSCVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setESCVersion(String str) {
                str.getClass();
                this.eSCVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearESCVersion() {
                this.eSCVersion_ = DroneDevicesInfo.getDefaultInstance().getESCVersion();
                onChanged();
                return this;
            }

            public Builder setESCVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.eSCVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getFirmwareVersion() {
                Object obj = this.firmwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.firmwareVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getFirmwareVersionBytes() {
                Object obj = this.firmwareVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.firmwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFirmwareVersion(String str) {
                str.getClass();
                this.firmwareVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearFirmwareVersion() {
                this.firmwareVersion_ = DroneDevicesInfo.getDefaultInstance().getFirmwareVersion();
                onChanged();
                return this;
            }

            public Builder setFirmwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.firmwareVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public String getSecureDatabaseVersion() {
                Object obj = this.secureDatabaseVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.secureDatabaseVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
            public ByteString getSecureDatabaseVersionBytes() {
                Object obj = this.secureDatabaseVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.secureDatabaseVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSecureDatabaseVersion(String str) {
                str.getClass();
                this.secureDatabaseVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearSecureDatabaseVersion() {
                this.secureDatabaseVersion_ = DroneDevicesInfo.getDefaultInstance().getSecureDatabaseVersion();
                onChanged();
                return this;
            }

            public Builder setSecureDatabaseVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.secureDatabaseVersion_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5196setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5195mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneDevicesInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneDevicesInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.droneSN_ = "";
            this.droneVersion_ = "";
            this.cameraSN_ = "";
            this.cameraVersion_ = "";
            this.batterySN_ = "";
            this.batteryVersion_ = "";
            this.gimbalSN_ = "";
            this.gimbalVersion_ = "";
            this.dspSN_ = "";
            this.dspVersion_ = "";
            this.visualSN_ = "";
            this.visualVersion_ = "";
            this.sonarSN_ = "";
            this.sonarVersion_ = "";
            this.eSCSN_ = "";
            this.eSCVersion_ = "";
            this.firmwareVersion_ = "";
            this.secureDatabaseVersion_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneDevicesInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.deviceType_ = codedInputStream.readInt32();
                                    continue;
                                case 18:
                                    this.droneSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 26:
                                    this.droneVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 32:
                                    this.cameraType_ = codedInputStream.readInt32();
                                    continue;
                                case DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING_VALUE:
                                    this.cameraSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 50:
                                    this.cameraVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 58:
                                    this.batterySN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 66:
                                    this.batteryVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 74:
                                    this.gimbalSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 82:
                                    this.gimbalVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 90:
                                    this.dspSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 98:
                                    this.dspVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 106:
                                    this.visualSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 114:
                                    this.visualVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 122:
                                    this.sonarSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 130:
                                    this.sonarVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 138:
                                    this.eSCSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case FCS_RC_LOST_ACTION_MSG_VALUE:
                                    this.eSCVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 154:
                                    this.firmwareVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case FCS_SMOOTH_GIMBAL_YAW_RATE_VALUE:
                                    this.secureDatabaseVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
                                    }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneDevicesInfo_descriptor;
        }

        public static DroneDevicesInfo parseFrom(ByteBuffer byteBuffer) {
            return (DroneDevicesInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DroneDevicesInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneDevicesInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneDevicesInfo parseFrom(ByteString byteString) {
            return (DroneDevicesInfo) PARSER.parseFrom(byteString);
        }

        public static DroneDevicesInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneDevicesInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneDevicesInfo parseFrom(byte[] bArr) {
            return (DroneDevicesInfo) PARSER.parseFrom(bArr);
        }

        public static DroneDevicesInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneDevicesInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneDevicesInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneDevicesInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneDevicesInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneDevicesInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneDevicesInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneDevicesInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5175toBuilder();
        }

        public static Builder newBuilder(DroneDevicesInfo droneDevicesInfo) {
            return DEFAULT_INSTANCE.m5175toBuilder().mergeFrom(droneDevicesInfo);
        }

        public static DroneDevicesInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneDevicesInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneDevicesInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneDevicesInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneDevicesInfo.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getDroneSN() {
            Object obj = this.droneSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getDroneSNBytes() {
            Object obj = this.droneSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getDroneVersion() {
            Object obj = this.droneVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getDroneVersionBytes() {
            Object obj = this.droneVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public int getCameraType() {
            return this.cameraType_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getCameraSN() {
            Object obj = this.cameraSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cameraSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getCameraSNBytes() {
            Object obj = this.cameraSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cameraSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getCameraVersion() {
            Object obj = this.cameraVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cameraVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getCameraVersionBytes() {
            Object obj = this.cameraVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cameraVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getBatterySN() {
            Object obj = this.batterySN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.batterySN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getBatterySNBytes() {
            Object obj = this.batterySN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.batterySN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getBatteryVersion() {
            Object obj = this.batteryVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.batteryVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getBatteryVersionBytes() {
            Object obj = this.batteryVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.batteryVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getGimbalSN() {
            Object obj = this.gimbalSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gimbalSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getGimbalSNBytes() {
            Object obj = this.gimbalSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gimbalSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getGimbalVersion() {
            Object obj = this.gimbalVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gimbalVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getGimbalVersionBytes() {
            Object obj = this.gimbalVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gimbalVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getDspSN() {
            Object obj = this.dspSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.dspSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getDspSNBytes() {
            Object obj = this.dspSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.dspSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getDspVersion() {
            Object obj = this.dspVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.dspVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getDspVersionBytes() {
            Object obj = this.dspVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.dspVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getVisualSN() {
            Object obj = this.visualSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.visualSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getVisualSNBytes() {
            Object obj = this.visualSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.visualSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getVisualVersion() {
            Object obj = this.visualVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.visualVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getVisualVersionBytes() {
            Object obj = this.visualVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.visualVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getSonarSN() {
            Object obj = this.sonarSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.sonarSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getSonarSNBytes() {
            Object obj = this.sonarSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sonarSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getSonarVersion() {
            Object obj = this.sonarVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.sonarVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getSonarVersionBytes() {
            Object obj = this.sonarVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sonarVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getESCSN() {
            Object obj = this.eSCSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eSCSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getESCSNBytes() {
            Object obj = this.eSCSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eSCSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getESCVersion() {
            Object obj = this.eSCVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eSCVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getESCVersionBytes() {
            Object obj = this.eSCVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eSCVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getFirmwareVersion() {
            Object obj = this.firmwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.firmwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getFirmwareVersionBytes() {
            Object obj = this.firmwareVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.firmwareVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public String getSecureDatabaseVersion() {
            Object obj = this.secureDatabaseVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.secureDatabaseVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneDevicesInfoOrBuilder
        public ByteString getSecureDatabaseVersionBytes() {
            Object obj = this.secureDatabaseVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.secureDatabaseVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.deviceType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.droneSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.droneVersion_);
            }
            int i2 = this.cameraType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(4, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.cameraSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.cameraSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.cameraVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.cameraVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batterySN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.batterySN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batteryVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.batteryVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 9, this.gimbalSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 10, this.gimbalVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 11, this.dspSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 12, this.dspVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 13, this.visualSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 14, this.visualVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 15, this.sonarSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 16, this.sonarVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 17, this.eSCSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 18, this.eSCVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 19, this.firmwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.secureDatabaseVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 20, this.secureDatabaseVersion_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.droneSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.droneVersion_);
            }
            int i3 = this.cameraType_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(4, i3) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.cameraSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.cameraSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.cameraVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.cameraVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batterySN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(7, this.batterySN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batteryVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.batteryVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(9, this.gimbalSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(10, this.gimbalVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(11, this.dspSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(12, this.dspVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(13, this.visualSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(14, this.visualVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(15, this.sonarSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(16, this.sonarVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(17, this.eSCSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(18, this.eSCVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(19, this.firmwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.secureDatabaseVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(20, this.secureDatabaseVersion_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneDevicesInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneDevicesInfo droneDevicesInfo = (DroneDevicesInfo) obj;
            return getDeviceType() == droneDevicesInfo.getDeviceType() && getDroneSN().equals(droneDevicesInfo.getDroneSN()) && getDroneVersion().equals(droneDevicesInfo.getDroneVersion()) && getCameraType() == droneDevicesInfo.getCameraType() && getCameraSN().equals(droneDevicesInfo.getCameraSN()) && getCameraVersion().equals(droneDevicesInfo.getCameraVersion()) && getBatterySN().equals(droneDevicesInfo.getBatterySN()) && getBatteryVersion().equals(droneDevicesInfo.getBatteryVersion()) && getGimbalSN().equals(droneDevicesInfo.getGimbalSN()) && getGimbalVersion().equals(droneDevicesInfo.getGimbalVersion()) && getDspSN().equals(droneDevicesInfo.getDspSN()) && getDspVersion().equals(droneDevicesInfo.getDspVersion()) && getVisualSN().equals(droneDevicesInfo.getVisualSN()) && getVisualVersion().equals(droneDevicesInfo.getVisualVersion()) && getSonarSN().equals(droneDevicesInfo.getSonarSN()) && getSonarVersion().equals(droneDevicesInfo.getSonarVersion()) && getESCSN().equals(droneDevicesInfo.getESCSN()) && getESCVersion().equals(droneDevicesInfo.getESCVersion()) && getFirmwareVersion().equals(droneDevicesInfo.getFirmwareVersion()) && getSecureDatabaseVersion().equals(droneDevicesInfo.getSecureDatabaseVersion()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneDevicesInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getSecureDatabaseVersion().hashCode() + ((((getFirmwareVersion().hashCode() + ((((getESCVersion().hashCode() + ((((getESCSN().hashCode() + ((((getSonarVersion().hashCode() + ((((getSonarSN().hashCode() + ((((getVisualVersion().hashCode() + ((((getVisualSN().hashCode() + ((((getDspVersion().hashCode() + ((((getDspSN().hashCode() + ((((getGimbalVersion().hashCode() + ((((getGimbalSN().hashCode() + ((((getBatteryVersion().hashCode() + ((((getBatterySN().hashCode() + ((((getCameraVersion().hashCode() + ((((getCameraSN().hashCode() + ((((getCameraType() + ((((getDroneVersion().hashCode() + ((((getDroneSN().hashCode() + ((((getDeviceType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5176newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5175toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5172newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneDevicesInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneDevicesInfo m5178getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneDevicesInfoOrBuilder.class */
    public interface DroneDevicesInfoOrBuilder extends MessageOrBuilder {
        int getDeviceType();

        String getDroneSN();

        ByteString getDroneSNBytes();

        String getDroneVersion();

        ByteString getDroneVersionBytes();

        int getCameraType();

        String getCameraSN();

        ByteString getCameraSNBytes();

        String getCameraVersion();

        ByteString getCameraVersionBytes();

        String getBatterySN();

        ByteString getBatterySNBytes();

        String getBatteryVersion();

        ByteString getBatteryVersionBytes();

        String getGimbalSN();

        ByteString getGimbalSNBytes();

        String getGimbalVersion();

        ByteString getGimbalVersionBytes();

        String getDspSN();

        ByteString getDspSNBytes();

        String getDspVersion();

        ByteString getDspVersionBytes();

        String getVisualSN();

        ByteString getVisualSNBytes();

        String getVisualVersion();

        ByteString getVisualVersionBytes();

        String getSonarSN();

        ByteString getSonarSNBytes();

        String getSonarVersion();

        ByteString getSonarVersionBytes();

        String getESCSN();

        ByteString getESCSNBytes();

        String getESCVersion();

        ByteString getESCVersionBytes();

        String getFirmwareVersion();

        ByteString getFirmwareVersionBytes();

        String getSecureDatabaseVersion();

        ByteString getSecureDatabaseVersionBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateHFNtfy.class */
    public static final class DroneSystemStateHFNtfy extends GeneratedMessageV3 implements DroneSystemStateHFNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DRONELATITUDE_FIELD_NUMBER = 1;
        public static final int DRONELONGITUDE_FIELD_NUMBER = 2;
        public static final int ALTITUDE_FIELD_NUMBER = 3;
        public static final int ALTITUDEMSL_FIELD_NUMBER = 4;
        public static final int VELOCITYX_FIELD_NUMBER = 5;
        public static final int VELOCITYY_FIELD_NUMBER = 6;
        public static final int VELOCITYZ_FIELD_NUMBER = 7;
        public static final int DRONEATTITUDE_FIELD_NUMBER = 8;
        public static final int GIMBALATTITUDE_FIELD_NUMBER = 9;
        public static final int DISTANCE_FIELD_NUMBER = 10;
        public static final int ULTRASOUNDALTITUDE_FIELD_NUMBER = 11;
        public static final int LASERDISTANCE_FIELD_NUMBER = 12;
        public static final int LASERDISTANCEISVALID_FIELD_NUMBER = 13;
        public static final int RADARHIGHT_FIELD_NUMBER = 14;
        public static final int FLIGHTMODE_FIELD_NUMBER = 15;
        public static final int MAINMODE_FIELD_NUMBER = 16;
        public static final int DRONEWORKMODE_FIELD_NUMBER = 17;
        public static final int DRONEWORKSTATUS_FIELD_NUMBER = 18;
        public static final int TRACKWORKSTATUS_FIELD_NUMBER = 19;
        public static final int ISGPSINTERFACEOPEN_FIELD_NUMBER = 20;
        private static final DroneSystemStateHFNtfy DEFAULT_INSTANCE = new DroneSystemStateHFNtfy();
        private static final Parser<DroneSystemStateHFNtfy> PARSER = new AbstractParser<DroneSystemStateHFNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneSystemStateHFNtfy m5226parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneSystemStateHFNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private double droneLatitude_;
        private double droneLongitude_;
        private float altitude_;
        private float altitudeMSL_;
        private float velocityX_;
        private float velocityY_;
        private float velocityZ_;
        private FlightControlMessage.DroneAttitude droneAttitude_;
        private FlightControlMessage.DroneAttitude gimbalAttitude_;
        private float distance_;
        private float ultrasoundAltitude_;
        private int laserDistance_;
        private int laserDistanceIsValid_;
        private double radarHight_;
        private int flightMode_;
        private int mainMode_;
        private int droneWorkMode_;
        private int droneWorkStatus_;
        private int trackWorkStatus_;
        private int isGpsInterfaceOpen_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateHFNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneSystemStateHFNtfyOrBuilder {
            private double droneLatitude_;
            private double droneLongitude_;
            private float altitude_;
            private float altitudeMSL_;
            private float velocityX_;
            private float velocityY_;
            private float velocityZ_;
            private FlightControlMessage.DroneAttitude droneAttitude_;
            private SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> droneAttitudeBuilder_;
            private FlightControlMessage.DroneAttitude gimbalAttitude_;
            private SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> gimbalAttitudeBuilder_;
            private float distance_;
            private float ultrasoundAltitude_;
            private int laserDistance_;
            private int laserDistanceIsValid_;
            private double radarHight_;
            private int flightMode_;
            private int mainMode_;
            private int droneWorkMode_;
            private int droneWorkStatus_;
            private int trackWorkStatus_;
            private int isGpsInterfaceOpen_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateHFNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> getDroneAttitudeFieldBuilder() {
                if (this.droneAttitudeBuilder_ == null) {
                    this.droneAttitudeBuilder_ = new SingleFieldBuilderV3<>(getDroneAttitude(), getParentForChildren(), isClean());
                    this.droneAttitude_ = null;
                }
                return this.droneAttitudeBuilder_;
            }

            private SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> getGimbalAttitudeFieldBuilder() {
                if (this.gimbalAttitudeBuilder_ == null) {
                    this.gimbalAttitudeBuilder_ = new SingleFieldBuilderV3<>(getGimbalAttitude(), getParentForChildren(), isClean());
                    this.gimbalAttitude_ = null;
                }
                return this.gimbalAttitudeBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateHFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneSystemStateHFNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5259clear() {
                super.clear();
                this.droneLatitude_ = 0.0d;
                this.droneLongitude_ = 0.0d;
                this.altitude_ = 0.0f;
                this.altitudeMSL_ = 0.0f;
                this.velocityX_ = 0.0f;
                this.velocityY_ = 0.0f;
                this.velocityZ_ = 0.0f;
                if (this.droneAttitudeBuilder_ == null) {
                    this.droneAttitude_ = null;
                } else {
                    this.droneAttitude_ = null;
                    this.droneAttitudeBuilder_ = null;
                }
                if (this.gimbalAttitudeBuilder_ == null) {
                    this.gimbalAttitude_ = null;
                } else {
                    this.gimbalAttitude_ = null;
                    this.gimbalAttitudeBuilder_ = null;
                }
                this.distance_ = 0.0f;
                this.ultrasoundAltitude_ = 0.0f;
                this.laserDistance_ = 0;
                this.laserDistanceIsValid_ = 0;
                this.radarHight_ = 0.0d;
                this.flightMode_ = 0;
                this.mainMode_ = 0;
                this.droneWorkMode_ = 0;
                this.droneWorkStatus_ = 0;
                this.trackWorkStatus_ = 0;
                this.isGpsInterfaceOpen_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateHFNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateHFNtfy m5261getDefaultInstanceForType() {
                return DroneSystemStateHFNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateHFNtfy m5258build() throws UninitializedMessageException {
                DroneSystemStateHFNtfy droneSystemStateHFNtfyM5257buildPartial = m5257buildPartial();
                if (droneSystemStateHFNtfyM5257buildPartial.isInitialized()) {
                    return droneSystemStateHFNtfyM5257buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneSystemStateHFNtfyM5257buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateHFNtfy m5257buildPartial() {
                DroneSystemStateHFNtfy droneSystemStateHFNtfy = new DroneSystemStateHFNtfy(this);
                droneSystemStateHFNtfy.droneLatitude_ = this.droneLatitude_;
                droneSystemStateHFNtfy.droneLongitude_ = this.droneLongitude_;
                droneSystemStateHFNtfy.altitude_ = this.altitude_;
                droneSystemStateHFNtfy.altitudeMSL_ = this.altitudeMSL_;
                droneSystemStateHFNtfy.velocityX_ = this.velocityX_;
                droneSystemStateHFNtfy.velocityY_ = this.velocityY_;
                droneSystemStateHFNtfy.velocityZ_ = this.velocityZ_;
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneSystemStateHFNtfy.droneAttitude_ = this.droneAttitude_;
                } else {
                    droneSystemStateHFNtfy.droneAttitude_ = singleFieldBuilderV3.build();
                }
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV32 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV32 == null) {
                    droneSystemStateHFNtfy.gimbalAttitude_ = this.gimbalAttitude_;
                } else {
                    droneSystemStateHFNtfy.gimbalAttitude_ = singleFieldBuilderV32.build();
                }
                droneSystemStateHFNtfy.distance_ = this.distance_;
                droneSystemStateHFNtfy.ultrasoundAltitude_ = this.ultrasoundAltitude_;
                droneSystemStateHFNtfy.laserDistance_ = this.laserDistance_;
                droneSystemStateHFNtfy.laserDistanceIsValid_ = this.laserDistanceIsValid_;
                droneSystemStateHFNtfy.radarHight_ = this.radarHight_;
                droneSystemStateHFNtfy.flightMode_ = this.flightMode_;
                droneSystemStateHFNtfy.mainMode_ = this.mainMode_;
                droneSystemStateHFNtfy.droneWorkMode_ = this.droneWorkMode_;
                droneSystemStateHFNtfy.droneWorkStatus_ = this.droneWorkStatus_;
                droneSystemStateHFNtfy.trackWorkStatus_ = this.trackWorkStatus_;
                droneSystemStateHFNtfy.isGpsInterfaceOpen_ = this.isGpsInterfaceOpen_;
                onBuilt();
                return droneSystemStateHFNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5264clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5248setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5247clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5246clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5245setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5244addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5253mergeFrom(Message message) {
                if (message instanceof DroneSystemStateHFNtfy) {
                    return mergeFrom((DroneSystemStateHFNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneSystemStateHFNtfy droneSystemStateHFNtfy) {
                if (droneSystemStateHFNtfy == DroneSystemStateHFNtfy.getDefaultInstance()) {
                    return this;
                }
                if (droneSystemStateHFNtfy.getDroneLatitude() != 0.0d) {
                    setDroneLatitude(droneSystemStateHFNtfy.getDroneLatitude());
                }
                if (droneSystemStateHFNtfy.getDroneLongitude() != 0.0d) {
                    setDroneLongitude(droneSystemStateHFNtfy.getDroneLongitude());
                }
                if (droneSystemStateHFNtfy.getAltitude() != 0.0f) {
                    setAltitude(droneSystemStateHFNtfy.getAltitude());
                }
                if (droneSystemStateHFNtfy.getAltitudeMSL() != 0.0f) {
                    setAltitudeMSL(droneSystemStateHFNtfy.getAltitudeMSL());
                }
                if (droneSystemStateHFNtfy.getVelocityX() != 0.0f) {
                    setVelocityX(droneSystemStateHFNtfy.getVelocityX());
                }
                if (droneSystemStateHFNtfy.getVelocityY() != 0.0f) {
                    setVelocityY(droneSystemStateHFNtfy.getVelocityY());
                }
                if (droneSystemStateHFNtfy.getVelocityZ() != 0.0f) {
                    setVelocityZ(droneSystemStateHFNtfy.getVelocityZ());
                }
                if (droneSystemStateHFNtfy.hasDroneAttitude()) {
                    mergeDroneAttitude(droneSystemStateHFNtfy.getDroneAttitude());
                }
                if (droneSystemStateHFNtfy.hasGimbalAttitude()) {
                    mergeGimbalAttitude(droneSystemStateHFNtfy.getGimbalAttitude());
                }
                if (droneSystemStateHFNtfy.getDistance() != 0.0f) {
                    setDistance(droneSystemStateHFNtfy.getDistance());
                }
                if (droneSystemStateHFNtfy.getUltrasoundAltitude() != 0.0f) {
                    setUltrasoundAltitude(droneSystemStateHFNtfy.getUltrasoundAltitude());
                }
                if (droneSystemStateHFNtfy.getLaserDistance() != 0) {
                    setLaserDistance(droneSystemStateHFNtfy.getLaserDistance());
                }
                if (droneSystemStateHFNtfy.getLaserDistanceIsValid() != 0) {
                    setLaserDistanceIsValid(droneSystemStateHFNtfy.getLaserDistanceIsValid());
                }
                if (droneSystemStateHFNtfy.getRadarHight() != 0.0d) {
                    setRadarHight(droneSystemStateHFNtfy.getRadarHight());
                }
                if (droneSystemStateHFNtfy.getFlightMode() != 0) {
                    setFlightMode(droneSystemStateHFNtfy.getFlightMode());
                }
                if (droneSystemStateHFNtfy.getMainMode() != 0) {
                    setMainMode(droneSystemStateHFNtfy.getMainMode());
                }
                if (droneSystemStateHFNtfy.getDroneWorkMode() != 0) {
                    setDroneWorkMode(droneSystemStateHFNtfy.getDroneWorkMode());
                }
                if (droneSystemStateHFNtfy.getDroneWorkStatus() != 0) {
                    setDroneWorkStatus(droneSystemStateHFNtfy.getDroneWorkStatus());
                }
                if (droneSystemStateHFNtfy.getTrackWorkStatus() != 0) {
                    setTrackWorkStatus(droneSystemStateHFNtfy.getTrackWorkStatus());
                }
                if (droneSystemStateHFNtfy.getIsGpsInterfaceOpen() != 0) {
                    setIsGpsInterfaceOpen(droneSystemStateHFNtfy.getIsGpsInterfaceOpen());
                }
                m5242mergeUnknownFields(((GeneratedMessageV3) droneSystemStateHFNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5262mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneSystemStateHFNtfy droneSystemStateHFNtfy = null;
                try {
                    try {
                        droneSystemStateHFNtfy = (DroneSystemStateHFNtfy) DroneSystemStateHFNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneSystemStateHFNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneSystemStateHFNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public double getDroneLatitude() {
                return this.droneLatitude_;
            }

            public Builder setDroneLatitude(double d) {
                this.droneLatitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearDroneLatitude() {
                this.droneLatitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public double getDroneLongitude() {
                return this.droneLongitude_;
            }

            public Builder setDroneLongitude(double d) {
                this.droneLongitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearDroneLongitude() {
                this.droneLongitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getAltitude() {
                return this.altitude_;
            }

            public Builder setAltitude(float f) {
                this.altitude_ = f;
                onChanged();
                return this;
            }

            public Builder clearAltitude() {
                this.altitude_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getAltitudeMSL() {
                return this.altitudeMSL_;
            }

            public Builder setAltitudeMSL(float f) {
                this.altitudeMSL_ = f;
                onChanged();
                return this;
            }

            public Builder clearAltitudeMSL() {
                this.altitudeMSL_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getVelocityX() {
                return this.velocityX_;
            }

            public Builder setVelocityX(float f) {
                this.velocityX_ = f;
                onChanged();
                return this;
            }

            public Builder clearVelocityX() {
                this.velocityX_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getVelocityY() {
                return this.velocityY_;
            }

            public Builder setVelocityY(float f) {
                this.velocityY_ = f;
                onChanged();
                return this;
            }

            public Builder clearVelocityY() {
                this.velocityY_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getVelocityZ() {
                return this.velocityZ_;
            }

            public Builder setVelocityZ(float f) {
                this.velocityZ_ = f;
                onChanged();
                return this;
            }

            public Builder clearVelocityZ() {
                this.velocityZ_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public boolean hasDroneAttitude() {
                return (this.droneAttitudeBuilder_ == null && this.droneAttitude_ == null) ? false : true;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public FlightControlMessage.DroneAttitude getDroneAttitude() {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                FlightControlMessage.DroneAttitude droneAttitude = this.droneAttitude_;
                FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
                if (droneAttitude == null) {
                    defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setDroneAttitude(FlightControlMessage.DroneAttitude droneAttitude) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneAttitude.getClass();
                    this.droneAttitude_ = droneAttitude;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(droneAttitude);
                }
                return this;
            }

            public Builder setDroneAttitude(FlightControlMessage.DroneAttitude.Builder builder) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.droneAttitude_ = builder.m5824build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m5824build());
                }
                return this;
            }

            public Builder mergeDroneAttitude(FlightControlMessage.DroneAttitude droneAttitude) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    FlightControlMessage.DroneAttitude droneAttitude2 = this.droneAttitude_;
                    if (droneAttitude2 != null) {
                        this.droneAttitude_ = FlightControlMessage.DroneAttitude.newBuilder(droneAttitude2).mergeFrom(droneAttitude).m5823buildPartial();
                    } else {
                        this.droneAttitude_ = droneAttitude;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(droneAttitude);
                }
                return this;
            }

            public Builder clearDroneAttitude() {
                if (this.droneAttitudeBuilder_ == null) {
                    this.droneAttitude_ = null;
                    onChanged();
                } else {
                    this.droneAttitude_ = null;
                    this.droneAttitudeBuilder_ = null;
                }
                return this;
            }

            public FlightControlMessage.DroneAttitude.Builder getDroneAttitudeBuilder() {
                onChanged();
                return getDroneAttitudeFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public FlightControlMessage.DroneAttitudeOrBuilder getDroneAttitudeOrBuilder() {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.droneAttitudeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (FlightControlMessage.DroneAttitudeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                FlightControlMessage.DroneAttitude droneAttitude = this.droneAttitude_;
                FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
                if (droneAttitude == null) {
                    defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public boolean hasGimbalAttitude() {
                return (this.gimbalAttitudeBuilder_ == null && this.gimbalAttitude_ == null) ? false : true;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public FlightControlMessage.DroneAttitude getGimbalAttitude() {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                FlightControlMessage.DroneAttitude droneAttitude = this.gimbalAttitude_;
                FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
                if (droneAttitude == null) {
                    defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setGimbalAttitude(FlightControlMessage.DroneAttitude droneAttitude) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneAttitude.getClass();
                    this.gimbalAttitude_ = droneAttitude;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(droneAttitude);
                }
                return this;
            }

            public Builder setGimbalAttitude(FlightControlMessage.DroneAttitude.Builder builder) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.gimbalAttitude_ = builder.m5824build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m5824build());
                }
                return this;
            }

            public Builder mergeGimbalAttitude(FlightControlMessage.DroneAttitude droneAttitude) {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    FlightControlMessage.DroneAttitude droneAttitude2 = this.gimbalAttitude_;
                    if (droneAttitude2 != null) {
                        this.gimbalAttitude_ = FlightControlMessage.DroneAttitude.newBuilder(droneAttitude2).mergeFrom(droneAttitude).m5823buildPartial();
                    } else {
                        this.gimbalAttitude_ = droneAttitude;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(droneAttitude);
                }
                return this;
            }

            public Builder clearGimbalAttitude() {
                if (this.gimbalAttitudeBuilder_ == null) {
                    this.gimbalAttitude_ = null;
                    onChanged();
                } else {
                    this.gimbalAttitude_ = null;
                    this.gimbalAttitudeBuilder_ = null;
                }
                return this;
            }

            public FlightControlMessage.DroneAttitude.Builder getGimbalAttitudeBuilder() {
                onChanged();
                return getGimbalAttitudeFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public FlightControlMessage.DroneAttitudeOrBuilder getGimbalAttitudeOrBuilder() {
                SingleFieldBuilderV3<FlightControlMessage.DroneAttitude, FlightControlMessage.DroneAttitude.Builder, FlightControlMessage.DroneAttitudeOrBuilder> singleFieldBuilderV3 = this.gimbalAttitudeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (FlightControlMessage.DroneAttitudeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                FlightControlMessage.DroneAttitude droneAttitude = this.gimbalAttitude_;
                FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
                if (droneAttitude == null) {
                    defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getDistance() {
                return this.distance_;
            }

            public Builder setDistance(float f) {
                this.distance_ = f;
                onChanged();
                return this;
            }

            public Builder clearDistance() {
                this.distance_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public float getUltrasoundAltitude() {
                return this.ultrasoundAltitude_;
            }

            public Builder setUltrasoundAltitude(float f) {
                this.ultrasoundAltitude_ = f;
                onChanged();
                return this;
            }

            public Builder clearUltrasoundAltitude() {
                this.ultrasoundAltitude_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getLaserDistance() {
                return this.laserDistance_;
            }

            public Builder setLaserDistance(int i) {
                this.laserDistance_ = i;
                onChanged();
                return this;
            }

            public Builder clearLaserDistance() {
                this.laserDistance_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getLaserDistanceIsValid() {
                return this.laserDistanceIsValid_;
            }

            public Builder setLaserDistanceIsValid(int i) {
                this.laserDistanceIsValid_ = i;
                onChanged();
                return this;
            }

            public Builder clearLaserDistanceIsValid() {
                this.laserDistanceIsValid_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public double getRadarHight() {
                return this.radarHight_;
            }

            public Builder setRadarHight(double d) {
                this.radarHight_ = d;
                onChanged();
                return this;
            }

            public Builder clearRadarHight() {
                this.radarHight_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getFlightMode() {
                return this.flightMode_;
            }

            public Builder setFlightMode(int i) {
                this.flightMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearFlightMode() {
                this.flightMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getMainMode() {
                return this.mainMode_;
            }

            public Builder setMainMode(int i) {
                this.mainMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearMainMode() {
                this.mainMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getDroneWorkMode() {
                return this.droneWorkMode_;
            }

            public Builder setDroneWorkMode(int i) {
                this.droneWorkMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneWorkMode() {
                this.droneWorkMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getDroneWorkStatus() {
                return this.droneWorkStatus_;
            }

            public Builder setDroneWorkStatus(int i) {
                this.droneWorkStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneWorkStatus() {
                this.droneWorkStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getTrackWorkStatus() {
                return this.trackWorkStatus_;
            }

            public Builder setTrackWorkStatus(int i) {
                this.trackWorkStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearTrackWorkStatus() {
                this.trackWorkStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
            public int getIsGpsInterfaceOpen() {
                return this.isGpsInterfaceOpen_;
            }

            public Builder setIsGpsInterfaceOpen(int i) {
                this.isGpsInterfaceOpen_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsGpsInterfaceOpen() {
                this.isGpsInterfaceOpen_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5243setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5242mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneSystemStateHFNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneSystemStateHFNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneSystemStateHFNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 9:
                                    this.droneLatitude_ = codedInputStream.readDouble();
                                    continue;
                                case 17:
                                    this.droneLongitude_ = codedInputStream.readDouble();
                                    continue;
                                case 29:
                                    this.altitude_ = codedInputStream.readFloat();
                                    continue;
                                case DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE_VALUE:
                                    this.altitudeMSL_ = codedInputStream.readFloat();
                                    continue;
                                case DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF_VALUE:
                                    this.velocityX_ = codedInputStream.readFloat();
                                    continue;
                                case INERTIAL_SINGLE_VALUE:
                                    this.velocityY_ = codedInputStream.readFloat();
                                    continue;
                                case 61:
                                    this.velocityZ_ = codedInputStream.readFloat();
                                    continue;
                                case 66:
                                    FlightControlMessage.DroneAttitude.Builder builderM5788toBuilder = null;
                                    FlightControlMessage.DroneAttitude droneAttitude = this.droneAttitude_;
                                    builderM5788toBuilder = droneAttitude != null ? droneAttitude.m5788toBuilder() : builderM5788toBuilder;
                                    FlightControlMessage.DroneAttitude.Builder builder = builderM5788toBuilder;
                                    FlightControlMessage.DroneAttitude droneAttitude2 = (FlightControlMessage.DroneAttitude) codedInputStream.readMessage(FlightControlMessage.DroneAttitude.parser(), extensionRegistryLite);
                                    this.droneAttitude_ = droneAttitude2;
                                    if (builder != null) {
                                        FlightControlMessage.DroneAttitude.Builder builder2 = builderM5788toBuilder;
                                        builder2.mergeFrom(droneAttitude2);
                                        this.droneAttitude_ = builder2.m5823buildPartial();
                                    } else {
                                        continue;
                                    }
                                case 74:
                                    FlightControlMessage.DroneAttitude.Builder builderM5788toBuilder2 = null;
                                    FlightControlMessage.DroneAttitude droneAttitude3 = this.gimbalAttitude_;
                                    builderM5788toBuilder2 = droneAttitude3 != null ? droneAttitude3.m5788toBuilder() : builderM5788toBuilder2;
                                    FlightControlMessage.DroneAttitude.Builder builder3 = builderM5788toBuilder2;
                                    FlightControlMessage.DroneAttitude droneAttitude4 = (FlightControlMessage.DroneAttitude) codedInputStream.readMessage(FlightControlMessage.DroneAttitude.parser(), extensionRegistryLite);
                                    this.gimbalAttitude_ = droneAttitude4;
                                    if (builder3 != null) {
                                        FlightControlMessage.DroneAttitude.Builder builder4 = builderM5788toBuilder2;
                                        builder4.mergeFrom(droneAttitude4);
                                        this.gimbalAttitude_ = builder4.m5823buildPartial();
                                    } else {
                                        continue;
                                    }
                                case 85:
                                    this.distance_ = codedInputStream.readFloat();
                                    continue;
                                case 93:
                                    this.ultrasoundAltitude_ = codedInputStream.readFloat();
                                    continue;
                                case 96:
                                    this.laserDistance_ = codedInputStream.readUInt32();
                                    continue;
                                case 104:
                                    this.laserDistanceIsValid_ = codedInputStream.readUInt32();
                                    continue;
                                case 113:
                                    this.radarHight_ = codedInputStream.readDouble();
                                    continue;
                                case 120:
                                    this.flightMode_ = codedInputStream.readInt32();
                                    continue;
                                case 128:
                                    this.mainMode_ = codedInputStream.readInt32();
                                    continue;
                                case 136:
                                    this.droneWorkMode_ = codedInputStream.readInt32();
                                    continue;
                                case 144:
                                    this.droneWorkStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 152:
                                    this.trackWorkStatus_ = codedInputStream.readInt32();
                                    continue;
                                case FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE:
                                    this.isGpsInterfaceOpen_ = codedInputStream.readInt32();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
                                    }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateHFNtfy_descriptor;
        }

        public static DroneSystemStateHFNtfy parseFrom(ByteBuffer byteBuffer) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static DroneSystemStateHFNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneSystemStateHFNtfy parseFrom(ByteString byteString) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(byteString);
        }

        public static DroneSystemStateHFNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneSystemStateHFNtfy parseFrom(byte[] bArr) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(bArr);
        }

        public static DroneSystemStateHFNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateHFNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneSystemStateHFNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneSystemStateHFNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneSystemStateHFNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneSystemStateHFNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneSystemStateHFNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneSystemStateHFNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5222toBuilder();
        }

        public static Builder newBuilder(DroneSystemStateHFNtfy droneSystemStateHFNtfy) {
            return DEFAULT_INSTANCE.m5222toBuilder().mergeFrom(droneSystemStateHFNtfy);
        }

        public static DroneSystemStateHFNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneSystemStateHFNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneSystemStateHFNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateHFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneSystemStateHFNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public double getDroneLatitude() {
            return this.droneLatitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public double getDroneLongitude() {
            return this.droneLongitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getAltitude() {
            return this.altitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getAltitudeMSL() {
            return this.altitudeMSL_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getVelocityX() {
            return this.velocityX_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getVelocityY() {
            return this.velocityY_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getVelocityZ() {
            return this.velocityZ_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public boolean hasDroneAttitude() {
            return this.droneAttitude_ != null;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public FlightControlMessage.DroneAttitude getDroneAttitude() {
            FlightControlMessage.DroneAttitude droneAttitude = this.droneAttitude_;
            FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
            if (droneAttitude == null) {
                defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public FlightControlMessage.DroneAttitudeOrBuilder getDroneAttitudeOrBuilder() {
            return getDroneAttitude();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public boolean hasGimbalAttitude() {
            return this.gimbalAttitude_ != null;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public FlightControlMessage.DroneAttitude getGimbalAttitude() {
            FlightControlMessage.DroneAttitude droneAttitude = this.gimbalAttitude_;
            FlightControlMessage.DroneAttitude defaultInstance = droneAttitude;
            if (droneAttitude == null) {
                defaultInstance = FlightControlMessage.DroneAttitude.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public FlightControlMessage.DroneAttitudeOrBuilder getGimbalAttitudeOrBuilder() {
            return getGimbalAttitude();
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getDistance() {
            return this.distance_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public float getUltrasoundAltitude() {
            return this.ultrasoundAltitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getLaserDistance() {
            return this.laserDistance_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getLaserDistanceIsValid() {
            return this.laserDistanceIsValid_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public double getRadarHight() {
            return this.radarHight_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getFlightMode() {
            return this.flightMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getMainMode() {
            return this.mainMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getDroneWorkMode() {
            return this.droneWorkMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getDroneWorkStatus() {
            return this.droneWorkStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getTrackWorkStatus() {
            return this.trackWorkStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateHFNtfyOrBuilder
        public int getIsGpsInterfaceOpen() {
            return this.isGpsInterfaceOpen_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (Double.doubleToRawLongBits(this.droneLatitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(1, this.droneLatitude_);
            }
            if (Double.doubleToRawLongBits(this.droneLongitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(2, this.droneLongitude_);
            }
            if (Float.floatToRawIntBits(this.altitude_) != 0) {
                codedOutputStream.writeFloat(3, this.altitude_);
            }
            if (Float.floatToRawIntBits(this.altitudeMSL_) != 0) {
                codedOutputStream.writeFloat(4, this.altitudeMSL_);
            }
            if (Float.floatToRawIntBits(this.velocityX_) != 0) {
                codedOutputStream.writeFloat(5, this.velocityX_);
            }
            if (Float.floatToRawIntBits(this.velocityY_) != 0) {
                codedOutputStream.writeFloat(6, this.velocityY_);
            }
            if (Float.floatToRawIntBits(this.velocityZ_) != 0) {
                codedOutputStream.writeFloat(7, this.velocityZ_);
            }
            if (this.droneAttitude_ != null) {
                codedOutputStream.writeMessage(8, getDroneAttitude());
            }
            if (this.gimbalAttitude_ != null) {
                codedOutputStream.writeMessage(9, getGimbalAttitude());
            }
            if (Float.floatToRawIntBits(this.distance_) != 0) {
                codedOutputStream.writeFloat(10, this.distance_);
            }
            if (Float.floatToRawIntBits(this.ultrasoundAltitude_) != 0) {
                codedOutputStream.writeFloat(11, this.ultrasoundAltitude_);
            }
            int i = this.laserDistance_;
            if (i != 0) {
                codedOutputStream.writeUInt32(12, i);
            }
            int i2 = this.laserDistanceIsValid_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(13, i2);
            }
            if (Double.doubleToRawLongBits(this.radarHight_) != serialVersionUID) {
                codedOutputStream.writeDouble(14, this.radarHight_);
            }
            int i3 = this.flightMode_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(15, i3);
            }
            int i4 = this.mainMode_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(16, i4);
            }
            int i5 = this.droneWorkMode_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(17, i5);
            }
            int i6 = this.droneWorkStatus_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(18, i6);
            }
            int i7 = this.trackWorkStatus_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(19, i7);
            }
            int i8 = this.isGpsInterfaceOpen_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(20, i8);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (Double.doubleToRawLongBits(this.droneLatitude_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(1, this.droneLatitude_) + 0;
            }
            if (Double.doubleToRawLongBits(this.droneLongitude_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(2, this.droneLongitude_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.altitude_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(3, this.altitude_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.altitudeMSL_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(4, this.altitudeMSL_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.velocityX_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(5, this.velocityX_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.velocityY_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(6, this.velocityY_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.velocityZ_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(7, this.velocityZ_) + iComputeInt32Size;
            }
            if (this.droneAttitude_ != null) {
                iComputeInt32Size = CodedOutputStream.computeMessageSize(8, getDroneAttitude()) + iComputeInt32Size;
            }
            if (this.gimbalAttitude_ != null) {
                iComputeInt32Size = CodedOutputStream.computeMessageSize(9, getGimbalAttitude()) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.distance_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(10, this.distance_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.ultrasoundAltitude_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(11, this.ultrasoundAltitude_) + iComputeInt32Size;
            }
            int i2 = this.laserDistance_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(12, i2) + iComputeInt32Size;
            }
            int i3 = this.laserDistanceIsValid_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(13, i3) + iComputeInt32Size;
            }
            if (Double.doubleToRawLongBits(this.radarHight_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(14, this.radarHight_) + iComputeInt32Size;
            }
            int i4 = this.flightMode_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(15, i4) + iComputeInt32Size;
            }
            int i5 = this.mainMode_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(16, i5) + iComputeInt32Size;
            }
            int i6 = this.droneWorkMode_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(17, i6) + iComputeInt32Size;
            }
            int i7 = this.droneWorkStatus_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(18, i7) + iComputeInt32Size;
            }
            int i8 = this.trackWorkStatus_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(19, i8) + iComputeInt32Size;
            }
            int i9 = this.isGpsInterfaceOpen_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(20, i9) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneSystemStateHFNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneSystemStateHFNtfy droneSystemStateHFNtfy = (DroneSystemStateHFNtfy) obj;
            if (Double.doubleToLongBits(getDroneLatitude()) != Double.doubleToLongBits(droneSystemStateHFNtfy.getDroneLatitude()) || Double.doubleToLongBits(getDroneLongitude()) != Double.doubleToLongBits(droneSystemStateHFNtfy.getDroneLongitude()) || Float.floatToIntBits(getAltitude()) != Float.floatToIntBits(droneSystemStateHFNtfy.getAltitude()) || Float.floatToIntBits(getAltitudeMSL()) != Float.floatToIntBits(droneSystemStateHFNtfy.getAltitudeMSL()) || Float.floatToIntBits(getVelocityX()) != Float.floatToIntBits(droneSystemStateHFNtfy.getVelocityX()) || Float.floatToIntBits(getVelocityY()) != Float.floatToIntBits(droneSystemStateHFNtfy.getVelocityY()) || Float.floatToIntBits(getVelocityZ()) != Float.floatToIntBits(droneSystemStateHFNtfy.getVelocityZ()) || hasDroneAttitude() != droneSystemStateHFNtfy.hasDroneAttitude()) {
                return false;
            }
            if ((!hasDroneAttitude() || getDroneAttitude().equals(droneSystemStateHFNtfy.getDroneAttitude())) && hasGimbalAttitude() == droneSystemStateHFNtfy.hasGimbalAttitude()) {
                return (!hasGimbalAttitude() || getGimbalAttitude().equals(droneSystemStateHFNtfy.getGimbalAttitude())) && Float.floatToIntBits(getDistance()) == Float.floatToIntBits(droneSystemStateHFNtfy.getDistance()) && Float.floatToIntBits(getUltrasoundAltitude()) == Float.floatToIntBits(droneSystemStateHFNtfy.getUltrasoundAltitude()) && getLaserDistance() == droneSystemStateHFNtfy.getLaserDistance() && getLaserDistanceIsValid() == droneSystemStateHFNtfy.getLaserDistanceIsValid() && Double.doubleToLongBits(getRadarHight()) == Double.doubleToLongBits(droneSystemStateHFNtfy.getRadarHight()) && getFlightMode() == droneSystemStateHFNtfy.getFlightMode() && getMainMode() == droneSystemStateHFNtfy.getMainMode() && getDroneWorkMode() == droneSystemStateHFNtfy.getDroneWorkMode() && getDroneWorkStatus() == droneSystemStateHFNtfy.getDroneWorkStatus() && getTrackWorkStatus() == droneSystemStateHFNtfy.getTrackWorkStatus() && getIsGpsInterfaceOpen() == droneSystemStateHFNtfy.getIsGpsInterfaceOpen() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneSystemStateHFNtfy).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iFloatToIntBits = Float.floatToIntBits(getVelocityZ()) + ((((Float.floatToIntBits(getVelocityY()) + ((((Float.floatToIntBits(getVelocityX()) + ((((Float.floatToIntBits(getAltitudeMSL()) + ((((Float.floatToIntBits(getAltitude()) + ((((Internal.hashLong(Double.doubleToLongBits(getDroneLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getDroneLatitude())) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53);
            if (hasDroneAttitude()) {
                iFloatToIntBits = getDroneAttitude().hashCode() + b.a(iFloatToIntBits, 37, 8, 53);
            }
            if (hasGimbalAttitude()) {
                iFloatToIntBits = getGimbalAttitude().hashCode() + b.a(iFloatToIntBits, 37, 9, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getIsGpsInterfaceOpen() + ((((getTrackWorkStatus() + ((((getDroneWorkStatus() + ((((getDroneWorkMode() + ((((getMainMode() + ((((getFlightMode() + ((((Internal.hashLong(Double.doubleToLongBits(getRadarHight())) + ((((getLaserDistanceIsValid() + ((((getLaserDistance() + ((((Float.floatToIntBits(getUltrasoundAltitude()) + ((((Float.floatToIntBits(getDistance()) + b.a(iFloatToIntBits, 37, 10, 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5223newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5222toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5219newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneSystemStateHFNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneSystemStateHFNtfy m5225getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateHFNtfyOrBuilder.class */
    public interface DroneSystemStateHFNtfyOrBuilder extends MessageOrBuilder {
        double getDroneLatitude();

        double getDroneLongitude();

        float getAltitude();

        float getAltitudeMSL();

        float getVelocityX();

        float getVelocityY();

        float getVelocityZ();

        boolean hasDroneAttitude();

        FlightControlMessage.DroneAttitude getDroneAttitude();

        FlightControlMessage.DroneAttitudeOrBuilder getDroneAttitudeOrBuilder();

        boolean hasGimbalAttitude();

        FlightControlMessage.DroneAttitude getGimbalAttitude();

        FlightControlMessage.DroneAttitudeOrBuilder getGimbalAttitudeOrBuilder();

        float getDistance();

        float getUltrasoundAltitude();

        int getLaserDistance();

        int getLaserDistanceIsValid();

        double getRadarHight();

        int getFlightMode();

        int getMainMode();

        int getDroneWorkMode();

        int getDroneWorkStatus();

        int getTrackWorkStatus();

        int getIsGpsInterfaceOpen();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateLFNtfy.class */
    public static final class DroneSystemStateLFNtfy extends GeneratedMessageV3 implements DroneSystemStateLFNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int REMAININGFLIGHTTIME_FIELD_NUMBER = 1;
        public static final int BATTERYREMAININGPOWER_FIELD_NUMBER = 2;
        public static final int BATTERYPERCENTAGE_FIELD_NUMBER = 3;
        public static final int BATTERYTEMPERATURE_FIELD_NUMBER = 4;
        public static final int BATTERYVOLTAGE_FIELD_NUMBER = 5;
        public static final int BATTERYCURRENT_FIELD_NUMBER = 6;
        public static final int SATELLITECOUNT_FIELD_NUMBER = 7;
        public static final int GPSLEVEL_FIELD_NUMBER = 8;
        public static final int REMOTEIDSTATUS_FIELD_NUMBER = 9;
        public static final int SLAMCONFIDENCE_FIELD_NUMBER = 10;
        public static final int GPSSTRENGTHPERCENTAGE_FIELD_NUMBER = 11;
        private static final DroneSystemStateLFNtfy DEFAULT_INSTANCE = new DroneSystemStateLFNtfy();
        private static final Parser<DroneSystemStateLFNtfy> PARSER = new AbstractParser<DroneSystemStateLFNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneSystemStateLFNtfy m5273parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneSystemStateLFNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private float remainingFlightTime_;
        private int batteryRemainingPower_;
        private float batteryPercentage_;
        private float batteryTemperature_;
        private float batteryVoltage_;
        private float batteryCurrent_;
        private int satelliteCount_;
        private int gpsLevel_;
        private int remoteIdStatus_;
        private double slamConfidence_;
        private int gpsStrengthPercentage_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateLFNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneSystemStateLFNtfyOrBuilder {
            private float remainingFlightTime_;
            private int batteryRemainingPower_;
            private float batteryPercentage_;
            private float batteryTemperature_;
            private float batteryVoltage_;
            private float batteryCurrent_;
            private int satelliteCount_;
            private int gpsLevel_;
            private int remoteIdStatus_;
            private double slamConfidence_;
            private int gpsStrengthPercentage_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateLFNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateLFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneSystemStateLFNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5306clear() {
                super.clear();
                this.remainingFlightTime_ = 0.0f;
                this.batteryRemainingPower_ = 0;
                this.batteryPercentage_ = 0.0f;
                this.batteryTemperature_ = 0.0f;
                this.batteryVoltage_ = 0.0f;
                this.batteryCurrent_ = 0.0f;
                this.satelliteCount_ = 0;
                this.gpsLevel_ = 0;
                this.remoteIdStatus_ = 0;
                this.slamConfidence_ = 0.0d;
                this.gpsStrengthPercentage_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateLFNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateLFNtfy m5308getDefaultInstanceForType() {
                return DroneSystemStateLFNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateLFNtfy m5305build() throws UninitializedMessageException {
                DroneSystemStateLFNtfy droneSystemStateLFNtfyM5304buildPartial = m5304buildPartial();
                if (droneSystemStateLFNtfyM5304buildPartial.isInitialized()) {
                    return droneSystemStateLFNtfyM5304buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneSystemStateLFNtfyM5304buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneSystemStateLFNtfy m5304buildPartial() {
                DroneSystemStateLFNtfy droneSystemStateLFNtfy = new DroneSystemStateLFNtfy(this);
                droneSystemStateLFNtfy.remainingFlightTime_ = this.remainingFlightTime_;
                droneSystemStateLFNtfy.batteryRemainingPower_ = this.batteryRemainingPower_;
                droneSystemStateLFNtfy.batteryPercentage_ = this.batteryPercentage_;
                droneSystemStateLFNtfy.batteryTemperature_ = this.batteryTemperature_;
                droneSystemStateLFNtfy.batteryVoltage_ = this.batteryVoltage_;
                droneSystemStateLFNtfy.batteryCurrent_ = this.batteryCurrent_;
                droneSystemStateLFNtfy.satelliteCount_ = this.satelliteCount_;
                droneSystemStateLFNtfy.gpsLevel_ = this.gpsLevel_;
                droneSystemStateLFNtfy.remoteIdStatus_ = this.remoteIdStatus_;
                droneSystemStateLFNtfy.slamConfidence_ = this.slamConfidence_;
                droneSystemStateLFNtfy.gpsStrengthPercentage_ = this.gpsStrengthPercentage_;
                onBuilt();
                return droneSystemStateLFNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5311clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5295setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5294clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5293clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5292setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5291addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5300mergeFrom(Message message) {
                if (message instanceof DroneSystemStateLFNtfy) {
                    return mergeFrom((DroneSystemStateLFNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneSystemStateLFNtfy droneSystemStateLFNtfy) {
                if (droneSystemStateLFNtfy == DroneSystemStateLFNtfy.getDefaultInstance()) {
                    return this;
                }
                if (droneSystemStateLFNtfy.getRemainingFlightTime() != 0.0f) {
                    setRemainingFlightTime(droneSystemStateLFNtfy.getRemainingFlightTime());
                }
                if (droneSystemStateLFNtfy.getBatteryRemainingPower() != 0) {
                    setBatteryRemainingPower(droneSystemStateLFNtfy.getBatteryRemainingPower());
                }
                if (droneSystemStateLFNtfy.getBatteryPercentage() != 0.0f) {
                    setBatteryPercentage(droneSystemStateLFNtfy.getBatteryPercentage());
                }
                if (droneSystemStateLFNtfy.getBatteryTemperature() != 0.0f) {
                    setBatteryTemperature(droneSystemStateLFNtfy.getBatteryTemperature());
                }
                if (droneSystemStateLFNtfy.getBatteryVoltage() != 0.0f) {
                    setBatteryVoltage(droneSystemStateLFNtfy.getBatteryVoltage());
                }
                if (droneSystemStateLFNtfy.getBatteryCurrent() != 0.0f) {
                    setBatteryCurrent(droneSystemStateLFNtfy.getBatteryCurrent());
                }
                if (droneSystemStateLFNtfy.getSatelliteCount() != 0) {
                    setSatelliteCount(droneSystemStateLFNtfy.getSatelliteCount());
                }
                if (droneSystemStateLFNtfy.getGpsLevel() != 0) {
                    setGpsLevel(droneSystemStateLFNtfy.getGpsLevel());
                }
                if (droneSystemStateLFNtfy.getRemoteIdStatus() != 0) {
                    setRemoteIdStatus(droneSystemStateLFNtfy.getRemoteIdStatus());
                }
                if (droneSystemStateLFNtfy.getSlamConfidence() != 0.0d) {
                    setSlamConfidence(droneSystemStateLFNtfy.getSlamConfidence());
                }
                if (droneSystemStateLFNtfy.getGpsStrengthPercentage() != 0) {
                    setGpsStrengthPercentage(droneSystemStateLFNtfy.getGpsStrengthPercentage());
                }
                m5289mergeUnknownFields(((GeneratedMessageV3) droneSystemStateLFNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5309mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneSystemStateLFNtfy droneSystemStateLFNtfy = null;
                try {
                    try {
                        droneSystemStateLFNtfy = (DroneSystemStateLFNtfy) DroneSystemStateLFNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneSystemStateLFNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneSystemStateLFNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public float getRemainingFlightTime() {
                return this.remainingFlightTime_;
            }

            public Builder setRemainingFlightTime(float f) {
                this.remainingFlightTime_ = f;
                onChanged();
                return this;
            }

            public Builder clearRemainingFlightTime() {
                this.remainingFlightTime_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public int getBatteryRemainingPower() {
                return this.batteryRemainingPower_;
            }

            public Builder setBatteryRemainingPower(int i) {
                this.batteryRemainingPower_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatteryRemainingPower() {
                this.batteryRemainingPower_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public float getBatteryPercentage() {
                return this.batteryPercentage_;
            }

            public Builder setBatteryPercentage(float f) {
                this.batteryPercentage_ = f;
                onChanged();
                return this;
            }

            public Builder clearBatteryPercentage() {
                this.batteryPercentage_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public float getBatteryTemperature() {
                return this.batteryTemperature_;
            }

            public Builder setBatteryTemperature(float f) {
                this.batteryTemperature_ = f;
                onChanged();
                return this;
            }

            public Builder clearBatteryTemperature() {
                this.batteryTemperature_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public float getBatteryVoltage() {
                return this.batteryVoltage_;
            }

            public Builder setBatteryVoltage(float f) {
                this.batteryVoltage_ = f;
                onChanged();
                return this;
            }

            public Builder clearBatteryVoltage() {
                this.batteryVoltage_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public float getBatteryCurrent() {
                return this.batteryCurrent_;
            }

            public Builder setBatteryCurrent(float f) {
                this.batteryCurrent_ = f;
                onChanged();
                return this;
            }

            public Builder clearBatteryCurrent() {
                this.batteryCurrent_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public int getSatelliteCount() {
                return this.satelliteCount_;
            }

            public Builder setSatelliteCount(int i) {
                this.satelliteCount_ = i;
                onChanged();
                return this;
            }

            public Builder clearSatelliteCount() {
                this.satelliteCount_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public int getGpsLevel() {
                return this.gpsLevel_;
            }

            public Builder setGpsLevel(int i) {
                this.gpsLevel_ = i;
                onChanged();
                return this;
            }

            public Builder clearGpsLevel() {
                this.gpsLevel_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public int getRemoteIdStatus() {
                return this.remoteIdStatus_;
            }

            public Builder setRemoteIdStatus(int i) {
                this.remoteIdStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemoteIdStatus() {
                this.remoteIdStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public double getSlamConfidence() {
                return this.slamConfidence_;
            }

            public Builder setSlamConfidence(double d) {
                this.slamConfidence_ = d;
                onChanged();
                return this;
            }

            public Builder clearSlamConfidence() {
                this.slamConfidence_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
            public int getGpsStrengthPercentage() {
                return this.gpsStrengthPercentage_;
            }

            public Builder setGpsStrengthPercentage(int i) {
                this.gpsStrengthPercentage_ = i;
                onChanged();
                return this;
            }

            public Builder clearGpsStrengthPercentage() {
                this.gpsStrengthPercentage_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5290setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5289mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneSystemStateLFNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneSystemStateLFNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneSystemStateLFNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 13:
                                    this.remainingFlightTime_ = codedInputStream.readFloat();
                                    continue;
                                case 16:
                                    this.batteryRemainingPower_ = codedInputStream.readInt32();
                                    continue;
                                case 29:
                                    this.batteryPercentage_ = codedInputStream.readFloat();
                                    continue;
                                case DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE_VALUE:
                                    this.batteryTemperature_ = codedInputStream.readFloat();
                                    continue;
                                case DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF_VALUE:
                                    this.batteryVoltage_ = codedInputStream.readFloat();
                                    continue;
                                case INERTIAL_SINGLE_VALUE:
                                    this.batteryCurrent_ = codedInputStream.readFloat();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.satelliteCount_ = codedInputStream.readInt32();
                                    continue;
                                case 64:
                                    this.gpsLevel_ = codedInputStream.readInt32();
                                    continue;
                                case 72:
                                    this.remoteIdStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 81:
                                    this.slamConfidence_ = codedInputStream.readDouble();
                                    continue;
                                case 88:
                                    this.gpsStrengthPercentage_ = codedInputStream.readInt32();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
                                    }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateLFNtfy_descriptor;
        }

        public static DroneSystemStateLFNtfy parseFrom(ByteBuffer byteBuffer) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static DroneSystemStateLFNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneSystemStateLFNtfy parseFrom(ByteString byteString) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(byteString);
        }

        public static DroneSystemStateLFNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneSystemStateLFNtfy parseFrom(byte[] bArr) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(bArr);
        }

        public static DroneSystemStateLFNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneSystemStateLFNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneSystemStateLFNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneSystemStateLFNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneSystemStateLFNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneSystemStateLFNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneSystemStateLFNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneSystemStateLFNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5269toBuilder();
        }

        public static Builder newBuilder(DroneSystemStateLFNtfy droneSystemStateLFNtfy) {
            return DEFAULT_INSTANCE.m5269toBuilder().mergeFrom(droneSystemStateLFNtfy);
        }

        public static DroneSystemStateLFNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneSystemStateLFNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneSystemStateLFNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneSystemStateLFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneSystemStateLFNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public float getRemainingFlightTime() {
            return this.remainingFlightTime_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public int getBatteryRemainingPower() {
            return this.batteryRemainingPower_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public float getBatteryPercentage() {
            return this.batteryPercentage_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public float getBatteryTemperature() {
            return this.batteryTemperature_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public float getBatteryVoltage() {
            return this.batteryVoltage_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public float getBatteryCurrent() {
            return this.batteryCurrent_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public int getSatelliteCount() {
            return this.satelliteCount_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public int getGpsLevel() {
            return this.gpsLevel_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public int getRemoteIdStatus() {
            return this.remoteIdStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public double getSlamConfidence() {
            return this.slamConfidence_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneSystemStateLFNtfyOrBuilder
        public int getGpsStrengthPercentage() {
            return this.gpsStrengthPercentage_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (Float.floatToRawIntBits(this.remainingFlightTime_) != 0) {
                codedOutputStream.writeFloat(1, this.remainingFlightTime_);
            }
            int i = this.batteryRemainingPower_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            if (Float.floatToRawIntBits(this.batteryPercentage_) != 0) {
                codedOutputStream.writeFloat(3, this.batteryPercentage_);
            }
            if (Float.floatToRawIntBits(this.batteryTemperature_) != 0) {
                codedOutputStream.writeFloat(4, this.batteryTemperature_);
            }
            if (Float.floatToRawIntBits(this.batteryVoltage_) != 0) {
                codedOutputStream.writeFloat(5, this.batteryVoltage_);
            }
            if (Float.floatToRawIntBits(this.batteryCurrent_) != 0) {
                codedOutputStream.writeFloat(6, this.batteryCurrent_);
            }
            int i2 = this.satelliteCount_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(7, i2);
            }
            int i3 = this.gpsLevel_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(8, i3);
            }
            int i4 = this.remoteIdStatus_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(9, i4);
            }
            if (Double.doubleToRawLongBits(this.slamConfidence_) != serialVersionUID) {
                codedOutputStream.writeDouble(10, this.slamConfidence_);
            }
            int i5 = this.gpsStrengthPercentage_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(11, i5);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (Float.floatToRawIntBits(this.remainingFlightTime_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(1, this.remainingFlightTime_) + 0;
            }
            int i2 = this.batteryRemainingPower_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.batteryPercentage_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(3, this.batteryPercentage_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.batteryTemperature_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(4, this.batteryTemperature_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.batteryVoltage_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(5, this.batteryVoltage_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.batteryCurrent_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(6, this.batteryCurrent_) + iComputeInt32Size;
            }
            int i3 = this.satelliteCount_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i3) + iComputeInt32Size;
            }
            int i4 = this.gpsLevel_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(8, i4) + iComputeInt32Size;
            }
            int i5 = this.remoteIdStatus_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i5) + iComputeInt32Size;
            }
            if (Double.doubleToRawLongBits(this.slamConfidence_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(10, this.slamConfidence_) + iComputeInt32Size;
            }
            int i6 = this.gpsStrengthPercentage_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(11, i6) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneSystemStateLFNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneSystemStateLFNtfy droneSystemStateLFNtfy = (DroneSystemStateLFNtfy) obj;
            return Float.floatToIntBits(getRemainingFlightTime()) == Float.floatToIntBits(droneSystemStateLFNtfy.getRemainingFlightTime()) && getBatteryRemainingPower() == droneSystemStateLFNtfy.getBatteryRemainingPower() && Float.floatToIntBits(getBatteryPercentage()) == Float.floatToIntBits(droneSystemStateLFNtfy.getBatteryPercentage()) && Float.floatToIntBits(getBatteryTemperature()) == Float.floatToIntBits(droneSystemStateLFNtfy.getBatteryTemperature()) && Float.floatToIntBits(getBatteryVoltage()) == Float.floatToIntBits(droneSystemStateLFNtfy.getBatteryVoltage()) && Float.floatToIntBits(getBatteryCurrent()) == Float.floatToIntBits(droneSystemStateLFNtfy.getBatteryCurrent()) && getSatelliteCount() == droneSystemStateLFNtfy.getSatelliteCount() && getGpsLevel() == droneSystemStateLFNtfy.getGpsLevel() && getRemoteIdStatus() == droneSystemStateLFNtfy.getRemoteIdStatus() && Double.doubleToLongBits(getSlamConfidence()) == Double.doubleToLongBits(droneSystemStateLFNtfy.getSlamConfidence()) && getGpsStrengthPercentage() == droneSystemStateLFNtfy.getGpsStrengthPercentage() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneSystemStateLFNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getGpsStrengthPercentage() + ((((Internal.hashLong(Double.doubleToLongBits(getSlamConfidence())) + ((((getRemoteIdStatus() + ((((getGpsLevel() + ((((getSatelliteCount() + ((((Float.floatToIntBits(getBatteryCurrent()) + ((((Float.floatToIntBits(getBatteryVoltage()) + ((((Float.floatToIntBits(getBatteryTemperature()) + ((((Float.floatToIntBits(getBatteryPercentage()) + ((((getBatteryRemainingPower() + ((((Float.floatToIntBits(getRemainingFlightTime()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5270newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5269toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5266newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneSystemStateLFNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneSystemStateLFNtfy m5272getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneSystemStateLFNtfyOrBuilder.class */
    public interface DroneSystemStateLFNtfyOrBuilder extends MessageOrBuilder {
        float getRemainingFlightTime();

        int getBatteryRemainingPower();

        float getBatteryPercentage();

        float getBatteryTemperature();

        float getBatteryVoltage();

        float getBatteryCurrent();

        int getSatelliteCount();

        int getGpsLevel();

        int getRemoteIdStatus();

        double getSlamConfidence();

        int getGpsStrengthPercentage();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneUTCTimeSync.class */
    public static final class DroneUTCTimeSync extends GeneratedMessageV3 implements DroneUTCTimeSyncOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int GPS_TIME_FIELD_NUMBER = 1;
        private static final DroneUTCTimeSync DEFAULT_INSTANCE = new DroneUTCTimeSync();
        private static final Parser<DroneUTCTimeSync> PARSER = new AbstractParser<DroneUTCTimeSync>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneUTCTimeSync.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneUTCTimeSync m5320parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneUTCTimeSync(codedInputStream, extensionRegistryLite);
            }
        };
        private long gpsTime_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneUTCTimeSync$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneUTCTimeSyncOrBuilder {
            private long gpsTime_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneUTCTimeSync_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneUTCTimeSync_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneUTCTimeSync.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5353clear() {
                super.clear();
                this.gpsTime_ = DroneUTCTimeSync.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneUTCTimeSync_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneUTCTimeSync m5355getDefaultInstanceForType() {
                return DroneUTCTimeSync.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneUTCTimeSync m5352build() throws UninitializedMessageException {
                DroneUTCTimeSync droneUTCTimeSyncM5351buildPartial = m5351buildPartial();
                if (droneUTCTimeSyncM5351buildPartial.isInitialized()) {
                    return droneUTCTimeSyncM5351buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneUTCTimeSyncM5351buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneUTCTimeSync m5351buildPartial() {
                DroneUTCTimeSync droneUTCTimeSync = new DroneUTCTimeSync(this);
                droneUTCTimeSync.gpsTime_ = this.gpsTime_;
                onBuilt();
                return droneUTCTimeSync;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5358clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5342setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5341clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5340clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5339setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5338addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5347mergeFrom(Message message) {
                if (message instanceof DroneUTCTimeSync) {
                    return mergeFrom((DroneUTCTimeSync) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneUTCTimeSync droneUTCTimeSync) {
                if (droneUTCTimeSync == DroneUTCTimeSync.getDefaultInstance()) {
                    return this;
                }
                if (droneUTCTimeSync.getGpsTime() != DroneUTCTimeSync.serialVersionUID) {
                    setGpsTime(droneUTCTimeSync.getGpsTime());
                }
                m5336mergeUnknownFields(((GeneratedMessageV3) droneUTCTimeSync).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5356mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneUTCTimeSync droneUTCTimeSync = null;
                try {
                    try {
                        droneUTCTimeSync = (DroneUTCTimeSync) DroneUTCTimeSync.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneUTCTimeSync.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneUTCTimeSync) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneUTCTimeSyncOrBuilder
            public long getGpsTime() {
                return this.gpsTime_;
            }

            public Builder setGpsTime(long j) {
                this.gpsTime_ = j;
                onChanged();
                return this;
            }

            public Builder clearGpsTime() {
                this.gpsTime_ = DroneUTCTimeSync.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5337setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5336mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneUTCTimeSync(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneUTCTimeSync() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneUTCTimeSync(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.gpsTime_ = codedInputStream.readUInt64();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneUTCTimeSync_descriptor;
        }

        public static DroneUTCTimeSync parseFrom(ByteBuffer byteBuffer) {
            return (DroneUTCTimeSync) PARSER.parseFrom(byteBuffer);
        }

        public static DroneUTCTimeSync parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneUTCTimeSync) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneUTCTimeSync parseFrom(ByteString byteString) {
            return (DroneUTCTimeSync) PARSER.parseFrom(byteString);
        }

        public static DroneUTCTimeSync parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneUTCTimeSync) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneUTCTimeSync parseFrom(byte[] bArr) {
            return (DroneUTCTimeSync) PARSER.parseFrom(bArr);
        }

        public static DroneUTCTimeSync parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneUTCTimeSync) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneUTCTimeSync parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneUTCTimeSync parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneUTCTimeSync parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneUTCTimeSync parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneUTCTimeSync parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneUTCTimeSync parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5316toBuilder();
        }

        public static Builder newBuilder(DroneUTCTimeSync droneUTCTimeSync) {
            return DEFAULT_INSTANCE.m5316toBuilder().mergeFrom(droneUTCTimeSync);
        }

        public static DroneUTCTimeSync getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneUTCTimeSync> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneUTCTimeSync();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneUTCTimeSync_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneUTCTimeSync.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneUTCTimeSyncOrBuilder
        public long getGpsTime() {
            return this.gpsTime_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            long j = this.gpsTime_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt64Size = 0;
            long j = this.gpsTime_;
            if (j != serialVersionUID) {
                iComputeUInt64Size = CodedOutputStream.computeUInt64Size(1, j) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneUTCTimeSync)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneUTCTimeSync droneUTCTimeSync = (DroneUTCTimeSync) obj;
            return getGpsTime() == droneUTCTimeSync.getGpsTime() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneUTCTimeSync).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getGpsTime()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5317newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5316toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5313newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneUTCTimeSync> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneUTCTimeSync m5319getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneUTCTimeSyncOrBuilder.class */
    public interface DroneUTCTimeSyncOrBuilder extends MessageOrBuilder {
        long getGpsTime();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWarningStateNtfy.class */
    public static final class DroneWarningStateNtfy extends GeneratedMessageV3 implements DroneWarningStateNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LOWPOWERWARNING_FIELD_NUMBER = 1;
        public static final int ISBATTERYOVERHEATED_FIELD_NUMBER = 2;
        public static final int ISBATTERYLOWTEMPERATURE_FIELD_NUMBER = 3;
        public static final int ISBATTERYVOLTAGEDIFF_FIELD_NUMBER = 4;
        public static final int TURNONMOTORERROR_FIELD_NUMBER = 5;
        public static final int ISIMUOVERHEATED_FIELD_NUMBER = 6;
        public static final int ISSTICKLIMITED_FIELD_NUMBER = 7;
        public static final int HIGHWINDWARNING_FIELD_NUMBER = 8;
        public static final int ISHOMEPOINTNOTACCURATE_FIELD_NUMBER = 9;
        public static final int OVERLOADWARNING_FIELD_NUMBER = 10;
        public static final int IMUCALIBRATIONWARN_FIELD_NUMBER = 11;
        public static final int NOFLYSTATUS_FIELD_NUMBER = 12;
        public static final int COMPASSINTERFERENCELEVEL_FIELD_NUMBER = 13;
        public static final int ISREACHMAXRANGE_FIELD_NUMBER = 14;
        public static final int ISNEARMAXRANGE_FIELD_NUMBER = 15;
        public static final int ISREACHMAXHEIGHT_FIELD_NUMBER = 16;
        public static final int ISGPSVALID_FIELD_NUMBER = 17;
        public static final int ISCOMPASSVALID_FIELD_NUMBER = 18;
        public static final int VISIONLIMITEDWHENDARK_FIELD_NUMBER = 19;
        public static final int INSUFFICIENTSPACETOPASS_FIELD_NUMBER = 20;
        public static final int FLYTOOPENSPACE_FIELD_NUMBER = 21;
        public static final int VISIONERRORCODE_FIELD_NUMBER = 22;
        private static final DroneWarningStateNtfy DEFAULT_INSTANCE = new DroneWarningStateNtfy();
        private static final Parser<DroneWarningStateNtfy> PARSER = new AbstractParser<DroneWarningStateNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneWarningStateNtfy m5367parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneWarningStateNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int lowPowerWarning_;
        private boolean isBatteryOverheated_;
        private boolean isBatteryLowTemperature_;
        private boolean isBatteryVoltageDiff_;
        private int turnOnMotorError_;
        private boolean isIMUOverheated_;
        private boolean isStickLimited_;
        private boolean highWindWarning_;
        private boolean isHomePointNotAccurate_;
        private boolean overloadWarning_;
        private int imuCalibrationWarn_;
        private int noFlyStatus_;
        private int compassInterferenceLevel_;
        private boolean isReachMaxRange_;
        private boolean isNearMaxRange_;
        private boolean isReachMaxHeight_;
        private boolean isGPSValid_;
        private boolean isCompassValid_;
        private boolean visionLimitedWhenDark_;
        private boolean insufficientSpaceToPass_;
        private boolean flyToOpenSpace_;
        private int visionErrorCode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWarningStateNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneWarningStateNtfyOrBuilder {
            private int lowPowerWarning_;
            private boolean isBatteryOverheated_;
            private boolean isBatteryLowTemperature_;
            private boolean isBatteryVoltageDiff_;
            private int turnOnMotorError_;
            private boolean isIMUOverheated_;
            private boolean isStickLimited_;
            private boolean highWindWarning_;
            private boolean isHomePointNotAccurate_;
            private boolean overloadWarning_;
            private int imuCalibrationWarn_;
            private int noFlyStatus_;
            private int compassInterferenceLevel_;
            private boolean isReachMaxRange_;
            private boolean isNearMaxRange_;
            private boolean isReachMaxHeight_;
            private boolean isGPSValid_;
            private boolean isCompassValid_;
            private boolean visionLimitedWhenDark_;
            private boolean insufficientSpaceToPass_;
            private boolean flyToOpenSpace_;
            private int visionErrorCode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWarningStateNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWarningStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneWarningStateNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5400clear() {
                super.clear();
                this.lowPowerWarning_ = 0;
                this.isBatteryOverheated_ = false;
                this.isBatteryLowTemperature_ = false;
                this.isBatteryVoltageDiff_ = false;
                this.turnOnMotorError_ = 0;
                this.isIMUOverheated_ = false;
                this.isStickLimited_ = false;
                this.highWindWarning_ = false;
                this.isHomePointNotAccurate_ = false;
                this.overloadWarning_ = false;
                this.imuCalibrationWarn_ = 0;
                this.noFlyStatus_ = 0;
                this.compassInterferenceLevel_ = 0;
                this.isReachMaxRange_ = false;
                this.isNearMaxRange_ = false;
                this.isReachMaxHeight_ = false;
                this.isGPSValid_ = false;
                this.isCompassValid_ = false;
                this.visionLimitedWhenDark_ = false;
                this.insufficientSpaceToPass_ = false;
                this.flyToOpenSpace_ = false;
                this.visionErrorCode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWarningStateNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWarningStateNtfy m5402getDefaultInstanceForType() {
                return DroneWarningStateNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWarningStateNtfy m5399build() throws UninitializedMessageException {
                DroneWarningStateNtfy droneWarningStateNtfyM5398buildPartial = m5398buildPartial();
                if (droneWarningStateNtfyM5398buildPartial.isInitialized()) {
                    return droneWarningStateNtfyM5398buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneWarningStateNtfyM5398buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWarningStateNtfy m5398buildPartial() {
                DroneWarningStateNtfy droneWarningStateNtfy = new DroneWarningStateNtfy(this);
                droneWarningStateNtfy.lowPowerWarning_ = this.lowPowerWarning_;
                droneWarningStateNtfy.isBatteryOverheated_ = this.isBatteryOverheated_;
                droneWarningStateNtfy.isBatteryLowTemperature_ = this.isBatteryLowTemperature_;
                droneWarningStateNtfy.isBatteryVoltageDiff_ = this.isBatteryVoltageDiff_;
                droneWarningStateNtfy.turnOnMotorError_ = this.turnOnMotorError_;
                droneWarningStateNtfy.isIMUOverheated_ = this.isIMUOverheated_;
                droneWarningStateNtfy.isStickLimited_ = this.isStickLimited_;
                droneWarningStateNtfy.highWindWarning_ = this.highWindWarning_;
                droneWarningStateNtfy.isHomePointNotAccurate_ = this.isHomePointNotAccurate_;
                droneWarningStateNtfy.overloadWarning_ = this.overloadWarning_;
                droneWarningStateNtfy.imuCalibrationWarn_ = this.imuCalibrationWarn_;
                droneWarningStateNtfy.noFlyStatus_ = this.noFlyStatus_;
                droneWarningStateNtfy.compassInterferenceLevel_ = this.compassInterferenceLevel_;
                droneWarningStateNtfy.isReachMaxRange_ = this.isReachMaxRange_;
                droneWarningStateNtfy.isNearMaxRange_ = this.isNearMaxRange_;
                droneWarningStateNtfy.isReachMaxHeight_ = this.isReachMaxHeight_;
                droneWarningStateNtfy.isGPSValid_ = this.isGPSValid_;
                droneWarningStateNtfy.isCompassValid_ = this.isCompassValid_;
                droneWarningStateNtfy.visionLimitedWhenDark_ = this.visionLimitedWhenDark_;
                droneWarningStateNtfy.insufficientSpaceToPass_ = this.insufficientSpaceToPass_;
                droneWarningStateNtfy.flyToOpenSpace_ = this.flyToOpenSpace_;
                droneWarningStateNtfy.visionErrorCode_ = this.visionErrorCode_;
                onBuilt();
                return droneWarningStateNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5405clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5389setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5388clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5387clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5386setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5385addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5394mergeFrom(Message message) {
                if (message instanceof DroneWarningStateNtfy) {
                    return mergeFrom((DroneWarningStateNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneWarningStateNtfy droneWarningStateNtfy) {
                if (droneWarningStateNtfy == DroneWarningStateNtfy.getDefaultInstance()) {
                    return this;
                }
                if (droneWarningStateNtfy.getLowPowerWarning() != 0) {
                    setLowPowerWarning(droneWarningStateNtfy.getLowPowerWarning());
                }
                if (droneWarningStateNtfy.getIsBatteryOverheated()) {
                    setIsBatteryOverheated(droneWarningStateNtfy.getIsBatteryOverheated());
                }
                if (droneWarningStateNtfy.getIsBatteryLowTemperature()) {
                    setIsBatteryLowTemperature(droneWarningStateNtfy.getIsBatteryLowTemperature());
                }
                if (droneWarningStateNtfy.getIsBatteryVoltageDiff()) {
                    setIsBatteryVoltageDiff(droneWarningStateNtfy.getIsBatteryVoltageDiff());
                }
                if (droneWarningStateNtfy.getTurnOnMotorError() != 0) {
                    setTurnOnMotorError(droneWarningStateNtfy.getTurnOnMotorError());
                }
                if (droneWarningStateNtfy.getIsIMUOverheated()) {
                    setIsIMUOverheated(droneWarningStateNtfy.getIsIMUOverheated());
                }
                if (droneWarningStateNtfy.getIsStickLimited()) {
                    setIsStickLimited(droneWarningStateNtfy.getIsStickLimited());
                }
                if (droneWarningStateNtfy.getHighWindWarning()) {
                    setHighWindWarning(droneWarningStateNtfy.getHighWindWarning());
                }
                if (droneWarningStateNtfy.getIsHomePointNotAccurate()) {
                    setIsHomePointNotAccurate(droneWarningStateNtfy.getIsHomePointNotAccurate());
                }
                if (droneWarningStateNtfy.getOverloadWarning()) {
                    setOverloadWarning(droneWarningStateNtfy.getOverloadWarning());
                }
                if (droneWarningStateNtfy.getImuCalibrationWarn() != 0) {
                    setImuCalibrationWarn(droneWarningStateNtfy.getImuCalibrationWarn());
                }
                if (droneWarningStateNtfy.getNoFlyStatus() != 0) {
                    setNoFlyStatus(droneWarningStateNtfy.getNoFlyStatus());
                }
                if (droneWarningStateNtfy.getCompassInterferenceLevel() != 0) {
                    setCompassInterferenceLevel(droneWarningStateNtfy.getCompassInterferenceLevel());
                }
                if (droneWarningStateNtfy.getIsReachMaxRange()) {
                    setIsReachMaxRange(droneWarningStateNtfy.getIsReachMaxRange());
                }
                if (droneWarningStateNtfy.getIsNearMaxRange()) {
                    setIsNearMaxRange(droneWarningStateNtfy.getIsNearMaxRange());
                }
                if (droneWarningStateNtfy.getIsReachMaxHeight()) {
                    setIsReachMaxHeight(droneWarningStateNtfy.getIsReachMaxHeight());
                }
                if (droneWarningStateNtfy.getIsGPSValid()) {
                    setIsGPSValid(droneWarningStateNtfy.getIsGPSValid());
                }
                if (droneWarningStateNtfy.getIsCompassValid()) {
                    setIsCompassValid(droneWarningStateNtfy.getIsCompassValid());
                }
                if (droneWarningStateNtfy.getVisionLimitedWhenDark()) {
                    setVisionLimitedWhenDark(droneWarningStateNtfy.getVisionLimitedWhenDark());
                }
                if (droneWarningStateNtfy.getInsufficientSpaceToPass()) {
                    setInsufficientSpaceToPass(droneWarningStateNtfy.getInsufficientSpaceToPass());
                }
                if (droneWarningStateNtfy.getFlyToOpenSpace()) {
                    setFlyToOpenSpace(droneWarningStateNtfy.getFlyToOpenSpace());
                }
                if (droneWarningStateNtfy.getVisionErrorCode() != 0) {
                    setVisionErrorCode(droneWarningStateNtfy.getVisionErrorCode());
                }
                m5383mergeUnknownFields(((GeneratedMessageV3) droneWarningStateNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5403mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneWarningStateNtfy droneWarningStateNtfy = null;
                try {
                    try {
                        droneWarningStateNtfy = (DroneWarningStateNtfy) DroneWarningStateNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneWarningStateNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneWarningStateNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getLowPowerWarning() {
                return this.lowPowerWarning_;
            }

            public Builder setLowPowerWarning(int i) {
                this.lowPowerWarning_ = i;
                onChanged();
                return this;
            }

            public Builder clearLowPowerWarning() {
                this.lowPowerWarning_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsBatteryOverheated() {
                return this.isBatteryOverheated_;
            }

            public Builder setIsBatteryOverheated(boolean z) {
                this.isBatteryOverheated_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsBatteryOverheated() {
                this.isBatteryOverheated_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsBatteryLowTemperature() {
                return this.isBatteryLowTemperature_;
            }

            public Builder setIsBatteryLowTemperature(boolean z) {
                this.isBatteryLowTemperature_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsBatteryLowTemperature() {
                this.isBatteryLowTemperature_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsBatteryVoltageDiff() {
                return this.isBatteryVoltageDiff_;
            }

            public Builder setIsBatteryVoltageDiff(boolean z) {
                this.isBatteryVoltageDiff_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsBatteryVoltageDiff() {
                this.isBatteryVoltageDiff_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getTurnOnMotorError() {
                return this.turnOnMotorError_;
            }

            public Builder setTurnOnMotorError(int i) {
                this.turnOnMotorError_ = i;
                onChanged();
                return this;
            }

            public Builder clearTurnOnMotorError() {
                this.turnOnMotorError_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsIMUOverheated() {
                return this.isIMUOverheated_;
            }

            public Builder setIsIMUOverheated(boolean z) {
                this.isIMUOverheated_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsIMUOverheated() {
                this.isIMUOverheated_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsStickLimited() {
                return this.isStickLimited_;
            }

            public Builder setIsStickLimited(boolean z) {
                this.isStickLimited_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsStickLimited() {
                this.isStickLimited_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getHighWindWarning() {
                return this.highWindWarning_;
            }

            public Builder setHighWindWarning(boolean z) {
                this.highWindWarning_ = z;
                onChanged();
                return this;
            }

            public Builder clearHighWindWarning() {
                this.highWindWarning_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsHomePointNotAccurate() {
                return this.isHomePointNotAccurate_;
            }

            public Builder setIsHomePointNotAccurate(boolean z) {
                this.isHomePointNotAccurate_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsHomePointNotAccurate() {
                this.isHomePointNotAccurate_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getOverloadWarning() {
                return this.overloadWarning_;
            }

            public Builder setOverloadWarning(boolean z) {
                this.overloadWarning_ = z;
                onChanged();
                return this;
            }

            public Builder clearOverloadWarning() {
                this.overloadWarning_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getImuCalibrationWarn() {
                return this.imuCalibrationWarn_;
            }

            public Builder setImuCalibrationWarn(int i) {
                this.imuCalibrationWarn_ = i;
                onChanged();
                return this;
            }

            public Builder clearImuCalibrationWarn() {
                this.imuCalibrationWarn_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getNoFlyStatus() {
                return this.noFlyStatus_;
            }

            public Builder setNoFlyStatus(int i) {
                this.noFlyStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearNoFlyStatus() {
                this.noFlyStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getCompassInterferenceLevel() {
                return this.compassInterferenceLevel_;
            }

            public Builder setCompassInterferenceLevel(int i) {
                this.compassInterferenceLevel_ = i;
                onChanged();
                return this;
            }

            public Builder clearCompassInterferenceLevel() {
                this.compassInterferenceLevel_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsReachMaxRange() {
                return this.isReachMaxRange_;
            }

            public Builder setIsReachMaxRange(boolean z) {
                this.isReachMaxRange_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsReachMaxRange() {
                this.isReachMaxRange_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsNearMaxRange() {
                return this.isNearMaxRange_;
            }

            public Builder setIsNearMaxRange(boolean z) {
                this.isNearMaxRange_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsNearMaxRange() {
                this.isNearMaxRange_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsReachMaxHeight() {
                return this.isReachMaxHeight_;
            }

            public Builder setIsReachMaxHeight(boolean z) {
                this.isReachMaxHeight_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsReachMaxHeight() {
                this.isReachMaxHeight_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsGPSValid() {
                return this.isGPSValid_;
            }

            public Builder setIsGPSValid(boolean z) {
                this.isGPSValid_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsGPSValid() {
                this.isGPSValid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getIsCompassValid() {
                return this.isCompassValid_;
            }

            public Builder setIsCompassValid(boolean z) {
                this.isCompassValid_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsCompassValid() {
                this.isCompassValid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getVisionLimitedWhenDark() {
                return this.visionLimitedWhenDark_;
            }

            public Builder setVisionLimitedWhenDark(boolean z) {
                this.visionLimitedWhenDark_ = z;
                onChanged();
                return this;
            }

            public Builder clearVisionLimitedWhenDark() {
                this.visionLimitedWhenDark_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getInsufficientSpaceToPass() {
                return this.insufficientSpaceToPass_;
            }

            public Builder setInsufficientSpaceToPass(boolean z) {
                this.insufficientSpaceToPass_ = z;
                onChanged();
                return this;
            }

            public Builder clearInsufficientSpaceToPass() {
                this.insufficientSpaceToPass_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public boolean getFlyToOpenSpace() {
                return this.flyToOpenSpace_;
            }

            public Builder setFlyToOpenSpace(boolean z) {
                this.flyToOpenSpace_ = z;
                onChanged();
                return this;
            }

            public Builder clearFlyToOpenSpace() {
                this.flyToOpenSpace_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
            public int getVisionErrorCode() {
                return this.visionErrorCode_;
            }

            public Builder setVisionErrorCode(int i) {
                this.visionErrorCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearVisionErrorCode() {
                this.visionErrorCode_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5384setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5383mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneWarningStateNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneWarningStateNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneWarningStateNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.lowPowerWarning_ = codedInputStream.readInt32();
                                    continue;
                                case 16:
                                    this.isBatteryOverheated_ = codedInputStream.readBool();
                                    continue;
                                case 24:
                                    this.isBatteryLowTemperature_ = codedInputStream.readBool();
                                    continue;
                                case 32:
                                    this.isBatteryVoltageDiff_ = codedInputStream.readBool();
                                    continue;
                                case 40:
                                    this.turnOnMotorError_ = codedInputStream.readInt32();
                                    continue;
                                case 48:
                                    this.isIMUOverheated_ = codedInputStream.readBool();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.isStickLimited_ = codedInputStream.readBool();
                                    continue;
                                case 64:
                                    this.highWindWarning_ = codedInputStream.readBool();
                                    continue;
                                case 72:
                                    this.isHomePointNotAccurate_ = codedInputStream.readBool();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.overloadWarning_ = codedInputStream.readBool();
                                    continue;
                                case 88:
                                    this.imuCalibrationWarn_ = codedInputStream.readInt32();
                                    continue;
                                case 96:
                                    this.noFlyStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 104:
                                    this.compassInterferenceLevel_ = codedInputStream.readInt32();
                                    continue;
                                case 112:
                                    this.isReachMaxRange_ = codedInputStream.readBool();
                                    continue;
                                case 120:
                                    this.isNearMaxRange_ = codedInputStream.readBool();
                                    continue;
                                case 128:
                                    this.isReachMaxHeight_ = codedInputStream.readBool();
                                    continue;
                                case 136:
                                    this.isGPSValid_ = codedInputStream.readBool();
                                    continue;
                                case 144:
                                    this.isCompassValid_ = codedInputStream.readBool();
                                    continue;
                                case 152:
                                    this.visionLimitedWhenDark_ = codedInputStream.readBool();
                                    continue;
                                case FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE:
                                    this.insufficientSpaceToPass_ = codedInputStream.readBool();
                                    continue;
                                case FCS_EN_GPS_MODE_VALUE:
                                    this.flyToOpenSpace_ = codedInputStream.readBool();
                                    continue;
                                case 176:
                                    this.visionErrorCode_ = codedInputStream.readInt32();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
                                    }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWarningStateNtfy_descriptor;
        }

        public static DroneWarningStateNtfy parseFrom(ByteBuffer byteBuffer) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static DroneWarningStateNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneWarningStateNtfy parseFrom(ByteString byteString) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(byteString);
        }

        public static DroneWarningStateNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneWarningStateNtfy parseFrom(byte[] bArr) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(bArr);
        }

        public static DroneWarningStateNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWarningStateNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneWarningStateNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneWarningStateNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneWarningStateNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneWarningStateNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneWarningStateNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneWarningStateNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5363toBuilder();
        }

        public static Builder newBuilder(DroneWarningStateNtfy droneWarningStateNtfy) {
            return DEFAULT_INSTANCE.m5363toBuilder().mergeFrom(droneWarningStateNtfy);
        }

        public static DroneWarningStateNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneWarningStateNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneWarningStateNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWarningStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneWarningStateNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getLowPowerWarning() {
            return this.lowPowerWarning_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsBatteryOverheated() {
            return this.isBatteryOverheated_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsBatteryLowTemperature() {
            return this.isBatteryLowTemperature_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsBatteryVoltageDiff() {
            return this.isBatteryVoltageDiff_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getTurnOnMotorError() {
            return this.turnOnMotorError_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsIMUOverheated() {
            return this.isIMUOverheated_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsStickLimited() {
            return this.isStickLimited_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getHighWindWarning() {
            return this.highWindWarning_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsHomePointNotAccurate() {
            return this.isHomePointNotAccurate_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getOverloadWarning() {
            return this.overloadWarning_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getImuCalibrationWarn() {
            return this.imuCalibrationWarn_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getNoFlyStatus() {
            return this.noFlyStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getCompassInterferenceLevel() {
            return this.compassInterferenceLevel_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsReachMaxRange() {
            return this.isReachMaxRange_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsNearMaxRange() {
            return this.isNearMaxRange_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsReachMaxHeight() {
            return this.isReachMaxHeight_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsGPSValid() {
            return this.isGPSValid_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getIsCompassValid() {
            return this.isCompassValid_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getVisionLimitedWhenDark() {
            return this.visionLimitedWhenDark_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getInsufficientSpaceToPass() {
            return this.insufficientSpaceToPass_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public boolean getFlyToOpenSpace() {
            return this.flyToOpenSpace_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWarningStateNtfyOrBuilder
        public int getVisionErrorCode() {
            return this.visionErrorCode_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.lowPowerWarning_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            boolean z = this.isBatteryOverheated_;
            if (z) {
                codedOutputStream.writeBool(2, z);
            }
            boolean z2 = this.isBatteryLowTemperature_;
            if (z2) {
                codedOutputStream.writeBool(3, z2);
            }
            boolean z3 = this.isBatteryVoltageDiff_;
            if (z3) {
                codedOutputStream.writeBool(4, z3);
            }
            int i2 = this.turnOnMotorError_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(5, i2);
            }
            boolean z4 = this.isIMUOverheated_;
            if (z4) {
                codedOutputStream.writeBool(6, z4);
            }
            boolean z5 = this.isStickLimited_;
            if (z5) {
                codedOutputStream.writeBool(7, z5);
            }
            boolean z6 = this.highWindWarning_;
            if (z6) {
                codedOutputStream.writeBool(8, z6);
            }
            boolean z7 = this.isHomePointNotAccurate_;
            if (z7) {
                codedOutputStream.writeBool(9, z7);
            }
            boolean z8 = this.overloadWarning_;
            if (z8) {
                codedOutputStream.writeBool(10, z8);
            }
            int i3 = this.imuCalibrationWarn_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(11, i3);
            }
            int i4 = this.noFlyStatus_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(12, i4);
            }
            int i5 = this.compassInterferenceLevel_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(13, i5);
            }
            boolean z9 = this.isReachMaxRange_;
            if (z9) {
                codedOutputStream.writeBool(14, z9);
            }
            boolean z10 = this.isNearMaxRange_;
            if (z10) {
                codedOutputStream.writeBool(15, z10);
            }
            boolean z11 = this.isReachMaxHeight_;
            if (z11) {
                codedOutputStream.writeBool(16, z11);
            }
            boolean z12 = this.isGPSValid_;
            if (z12) {
                codedOutputStream.writeBool(17, z12);
            }
            boolean z13 = this.isCompassValid_;
            if (z13) {
                codedOutputStream.writeBool(18, z13);
            }
            boolean z14 = this.visionLimitedWhenDark_;
            if (z14) {
                codedOutputStream.writeBool(19, z14);
            }
            boolean z15 = this.insufficientSpaceToPass_;
            if (z15) {
                codedOutputStream.writeBool(20, z15);
            }
            boolean z16 = this.flyToOpenSpace_;
            if (z16) {
                codedOutputStream.writeBool(21, z16);
            }
            int i6 = this.visionErrorCode_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(22, i6);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.lowPowerWarning_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            boolean z = this.isBatteryOverheated_;
            if (z) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(2, z) + iComputeInt32Size;
            }
            boolean z2 = this.isBatteryLowTemperature_;
            if (z2) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(3, z2) + iComputeInt32Size;
            }
            boolean z3 = this.isBatteryVoltageDiff_;
            if (z3) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(4, z3) + iComputeInt32Size;
            }
            int i3 = this.turnOnMotorError_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i3) + iComputeInt32Size;
            }
            boolean z4 = this.isIMUOverheated_;
            if (z4) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(6, z4) + iComputeInt32Size;
            }
            boolean z5 = this.isStickLimited_;
            if (z5) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(7, z5) + iComputeInt32Size;
            }
            boolean z6 = this.highWindWarning_;
            if (z6) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(8, z6) + iComputeInt32Size;
            }
            boolean z7 = this.isHomePointNotAccurate_;
            if (z7) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(9, z7) + iComputeInt32Size;
            }
            boolean z8 = this.overloadWarning_;
            if (z8) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(10, z8) + iComputeInt32Size;
            }
            int i4 = this.imuCalibrationWarn_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(11, i4) + iComputeInt32Size;
            }
            int i5 = this.noFlyStatus_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(12, i5) + iComputeInt32Size;
            }
            int i6 = this.compassInterferenceLevel_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(13, i6) + iComputeInt32Size;
            }
            boolean z9 = this.isReachMaxRange_;
            if (z9) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(14, z9) + iComputeInt32Size;
            }
            boolean z10 = this.isNearMaxRange_;
            if (z10) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(15, z10) + iComputeInt32Size;
            }
            boolean z11 = this.isReachMaxHeight_;
            if (z11) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(16, z11) + iComputeInt32Size;
            }
            boolean z12 = this.isGPSValid_;
            if (z12) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(17, z12) + iComputeInt32Size;
            }
            boolean z13 = this.isCompassValid_;
            if (z13) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(18, z13) + iComputeInt32Size;
            }
            boolean z14 = this.visionLimitedWhenDark_;
            if (z14) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(19, z14) + iComputeInt32Size;
            }
            boolean z15 = this.insufficientSpaceToPass_;
            if (z15) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(20, z15) + iComputeInt32Size;
            }
            boolean z16 = this.flyToOpenSpace_;
            if (z16) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(21, z16) + iComputeInt32Size;
            }
            int i7 = this.visionErrorCode_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(22, i7) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneWarningStateNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneWarningStateNtfy droneWarningStateNtfy = (DroneWarningStateNtfy) obj;
            return getLowPowerWarning() == droneWarningStateNtfy.getLowPowerWarning() && getIsBatteryOverheated() == droneWarningStateNtfy.getIsBatteryOverheated() && getIsBatteryLowTemperature() == droneWarningStateNtfy.getIsBatteryLowTemperature() && getIsBatteryVoltageDiff() == droneWarningStateNtfy.getIsBatteryVoltageDiff() && getTurnOnMotorError() == droneWarningStateNtfy.getTurnOnMotorError() && getIsIMUOverheated() == droneWarningStateNtfy.getIsIMUOverheated() && getIsStickLimited() == droneWarningStateNtfy.getIsStickLimited() && getHighWindWarning() == droneWarningStateNtfy.getHighWindWarning() && getIsHomePointNotAccurate() == droneWarningStateNtfy.getIsHomePointNotAccurate() && getOverloadWarning() == droneWarningStateNtfy.getOverloadWarning() && getImuCalibrationWarn() == droneWarningStateNtfy.getImuCalibrationWarn() && getNoFlyStatus() == droneWarningStateNtfy.getNoFlyStatus() && getCompassInterferenceLevel() == droneWarningStateNtfy.getCompassInterferenceLevel() && getIsReachMaxRange() == droneWarningStateNtfy.getIsReachMaxRange() && getIsNearMaxRange() == droneWarningStateNtfy.getIsNearMaxRange() && getIsReachMaxHeight() == droneWarningStateNtfy.getIsReachMaxHeight() && getIsGPSValid() == droneWarningStateNtfy.getIsGPSValid() && getIsCompassValid() == droneWarningStateNtfy.getIsCompassValid() && getVisionLimitedWhenDark() == droneWarningStateNtfy.getVisionLimitedWhenDark() && getInsufficientSpaceToPass() == droneWarningStateNtfy.getInsufficientSpaceToPass() && getFlyToOpenSpace() == droneWarningStateNtfy.getFlyToOpenSpace() && getVisionErrorCode() == droneWarningStateNtfy.getVisionErrorCode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneWarningStateNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getVisionErrorCode() + ((((Internal.hashBoolean(getFlyToOpenSpace()) + ((((Internal.hashBoolean(getInsufficientSpaceToPass()) + ((((Internal.hashBoolean(getVisionLimitedWhenDark()) + ((((Internal.hashBoolean(getIsCompassValid()) + ((((Internal.hashBoolean(getIsGPSValid()) + ((((Internal.hashBoolean(getIsReachMaxHeight()) + ((((Internal.hashBoolean(getIsNearMaxRange()) + ((((Internal.hashBoolean(getIsReachMaxRange()) + ((((getCompassInterferenceLevel() + ((((getNoFlyStatus() + ((((getImuCalibrationWarn() + ((((Internal.hashBoolean(getOverloadWarning()) + ((((Internal.hashBoolean(getIsHomePointNotAccurate()) + ((((Internal.hashBoolean(getHighWindWarning()) + ((((Internal.hashBoolean(getIsStickLimited()) + ((((Internal.hashBoolean(getIsIMUOverheated()) + ((((getTurnOnMotorError() + ((((Internal.hashBoolean(getIsBatteryVoltageDiff()) + ((((Internal.hashBoolean(getIsBatteryLowTemperature()) + ((((Internal.hashBoolean(getIsBatteryOverheated()) + ((((getLowPowerWarning() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 37) + 21) * 53)) * 37) + 22) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5364newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5363toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5360newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneWarningStateNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneWarningStateNtfy m5366getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWarningStateNtfyOrBuilder.class */
    public interface DroneWarningStateNtfyOrBuilder extends MessageOrBuilder {
        int getLowPowerWarning();

        boolean getIsBatteryOverheated();

        boolean getIsBatteryLowTemperature();

        boolean getIsBatteryVoltageDiff();

        int getTurnOnMotorError();

        boolean getIsIMUOverheated();

        boolean getIsStickLimited();

        boolean getHighWindWarning();

        boolean getIsHomePointNotAccurate();

        boolean getOverloadWarning();

        int getImuCalibrationWarn();

        int getNoFlyStatus();

        int getCompassInterferenceLevel();

        boolean getIsReachMaxRange();

        boolean getIsNearMaxRange();

        boolean getIsReachMaxHeight();

        boolean getIsGPSValid();

        boolean getIsCompassValid();

        boolean getVisionLimitedWhenDark();

        boolean getInsufficientSpaceToPass();

        boolean getFlyToOpenSpace();

        int getVisionErrorCode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWorkStatusInfoNtfy.class */
    public static final class DroneWorkStatusInfoNtfy extends GeneratedMessageV3 implements DroneWorkStatusInfoNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DRONETYPE_FIELD_NUMBER = 1;
        public static final int DRONEGEAR_FIELD_NUMBER = 6;
        public static final int SUPPORTRTK_FIELD_NUMBER = 7;
        public static final int ISHOMEINVALID_FIELD_NUMBER = 8;
        public static final int HOMELATITUDE_FIELD_NUMBER = 9;
        public static final int HOMELONGITUDE_FIELD_NUMBER = 10;
        public static final int OBSTACLEAVOIDANCEENABLED_FIELD_NUMBER = 11;
        public static final int RADARCHARTDISPALYED_FIELD_NUMBER = 12;
        public static final int VISIONLEDSTATUS_FIELD_NUMBER = 14;
        public static final int VISIONENABLESECURELANDING_FIELD_NUMBER = 15;
        public static final int VISIONENABLEPRECISELANDING_FIELD_NUMBER = 16;
        public static final int COMPASSCALIBRATIONSTATUS_FIELD_NUMBER = 17;
        public static final int IMUCALIBRATIONSTATUS_FIELD_NUMBER = 18;
        public static final int NUMBEROFDISCHARGE_FIELD_NUMBER = 19;
        public static final int BATTERYNOTINPLACEFLAG_FIELD_NUMBER = 20;
        public static final int ENVIRONMENTINFO_FIELD_NUMBER = 21;
        public static final int ISBACKUPHOMEVALID_FIELD_NUMBER = 22;
        public static final int BACKUPHOMELATITUDE_FIELD_NUMBER = 23;
        public static final int BACKUPHOMELONGITUDE_FIELD_NUMBER = 24;
        public static final int BACKUPHOMEALT_FIELD_NUMBER = 25;
        private static final DroneWorkStatusInfoNtfy DEFAULT_INSTANCE = new DroneWorkStatusInfoNtfy();
        private static final Parser<DroneWorkStatusInfoNtfy> PARSER = new AbstractParser<DroneWorkStatusInfoNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneWorkStatusInfoNtfy m5414parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneWorkStatusInfoNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int droneType_;
        private int droneGear_;
        private boolean supportRTK_;
        private boolean isHomeInvalid_;
        private double homeLatitude_;
        private double homeLongitude_;
        private boolean obstacleAvoidanceEnabled_;
        private boolean radarChartDispalyed_;
        private int visionledStatus_;
        private boolean visionEnableSecureLanding_;
        private boolean visionEnablePreciseLanding_;
        private int compassCalibrationStatus_;
        private int imuCalibrationStatus_;
        private int numberOfDischarge_;
        private int batteryNotInPlaceFlag_;
        private int environmentInfo_;
        private boolean isBackupHomeValid_;
        private double backupHomeLatitude_;
        private double backupHomeLongitude_;
        private double backupHomeAlt_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWorkStatusInfoNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneWorkStatusInfoNtfyOrBuilder {
            private int droneType_;
            private int droneGear_;
            private boolean supportRTK_;
            private boolean isHomeInvalid_;
            private double homeLatitude_;
            private double homeLongitude_;
            private boolean obstacleAvoidanceEnabled_;
            private boolean radarChartDispalyed_;
            private int visionledStatus_;
            private boolean visionEnableSecureLanding_;
            private boolean visionEnablePreciseLanding_;
            private int compassCalibrationStatus_;
            private int imuCalibrationStatus_;
            private int numberOfDischarge_;
            private int batteryNotInPlaceFlag_;
            private int environmentInfo_;
            private boolean isBackupHomeValid_;
            private double backupHomeLatitude_;
            private double backupHomeLongitude_;
            private double backupHomeAlt_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWorkStatusInfoNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWorkStatusInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneWorkStatusInfoNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5447clear() {
                super.clear();
                this.droneType_ = 0;
                this.droneGear_ = 0;
                this.supportRTK_ = false;
                this.isHomeInvalid_ = false;
                this.homeLatitude_ = 0.0d;
                this.homeLongitude_ = 0.0d;
                this.obstacleAvoidanceEnabled_ = false;
                this.radarChartDispalyed_ = false;
                this.visionledStatus_ = 0;
                this.visionEnableSecureLanding_ = false;
                this.visionEnablePreciseLanding_ = false;
                this.compassCalibrationStatus_ = 0;
                this.imuCalibrationStatus_ = 0;
                this.numberOfDischarge_ = 0;
                this.batteryNotInPlaceFlag_ = 0;
                this.environmentInfo_ = 0;
                this.isBackupHomeValid_ = false;
                this.backupHomeLatitude_ = 0.0d;
                this.backupHomeLongitude_ = 0.0d;
                this.backupHomeAlt_ = 0.0d;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWorkStatusInfoNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWorkStatusInfoNtfy m5449getDefaultInstanceForType() {
                return DroneWorkStatusInfoNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWorkStatusInfoNtfy m5446build() throws UninitializedMessageException {
                DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfyM5445buildPartial = m5445buildPartial();
                if (droneWorkStatusInfoNtfyM5445buildPartial.isInitialized()) {
                    return droneWorkStatusInfoNtfyM5445buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneWorkStatusInfoNtfyM5445buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneWorkStatusInfoNtfy m5445buildPartial() {
                DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfy = new DroneWorkStatusInfoNtfy(this);
                droneWorkStatusInfoNtfy.droneType_ = this.droneType_;
                droneWorkStatusInfoNtfy.droneGear_ = this.droneGear_;
                droneWorkStatusInfoNtfy.supportRTK_ = this.supportRTK_;
                droneWorkStatusInfoNtfy.isHomeInvalid_ = this.isHomeInvalid_;
                droneWorkStatusInfoNtfy.homeLatitude_ = this.homeLatitude_;
                droneWorkStatusInfoNtfy.homeLongitude_ = this.homeLongitude_;
                droneWorkStatusInfoNtfy.obstacleAvoidanceEnabled_ = this.obstacleAvoidanceEnabled_;
                droneWorkStatusInfoNtfy.radarChartDispalyed_ = this.radarChartDispalyed_;
                droneWorkStatusInfoNtfy.visionledStatus_ = this.visionledStatus_;
                droneWorkStatusInfoNtfy.visionEnableSecureLanding_ = this.visionEnableSecureLanding_;
                droneWorkStatusInfoNtfy.visionEnablePreciseLanding_ = this.visionEnablePreciseLanding_;
                droneWorkStatusInfoNtfy.compassCalibrationStatus_ = this.compassCalibrationStatus_;
                droneWorkStatusInfoNtfy.imuCalibrationStatus_ = this.imuCalibrationStatus_;
                droneWorkStatusInfoNtfy.numberOfDischarge_ = this.numberOfDischarge_;
                droneWorkStatusInfoNtfy.batteryNotInPlaceFlag_ = this.batteryNotInPlaceFlag_;
                droneWorkStatusInfoNtfy.environmentInfo_ = this.environmentInfo_;
                droneWorkStatusInfoNtfy.isBackupHomeValid_ = this.isBackupHomeValid_;
                droneWorkStatusInfoNtfy.backupHomeLatitude_ = this.backupHomeLatitude_;
                droneWorkStatusInfoNtfy.backupHomeLongitude_ = this.backupHomeLongitude_;
                droneWorkStatusInfoNtfy.backupHomeAlt_ = this.backupHomeAlt_;
                onBuilt();
                return droneWorkStatusInfoNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5452clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5436setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5435clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5434clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5433setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5432addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5441mergeFrom(Message message) {
                if (message instanceof DroneWorkStatusInfoNtfy) {
                    return mergeFrom((DroneWorkStatusInfoNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfy) {
                if (droneWorkStatusInfoNtfy == DroneWorkStatusInfoNtfy.getDefaultInstance()) {
                    return this;
                }
                if (droneWorkStatusInfoNtfy.getDroneType() != 0) {
                    setDroneType(droneWorkStatusInfoNtfy.getDroneType());
                }
                if (droneWorkStatusInfoNtfy.getDroneGear() != 0) {
                    setDroneGear(droneWorkStatusInfoNtfy.getDroneGear());
                }
                if (droneWorkStatusInfoNtfy.getSupportRTK()) {
                    setSupportRTK(droneWorkStatusInfoNtfy.getSupportRTK());
                }
                if (droneWorkStatusInfoNtfy.getIsHomeInvalid()) {
                    setIsHomeInvalid(droneWorkStatusInfoNtfy.getIsHomeInvalid());
                }
                if (droneWorkStatusInfoNtfy.getHomeLatitude() != 0.0d) {
                    setHomeLatitude(droneWorkStatusInfoNtfy.getHomeLatitude());
                }
                if (droneWorkStatusInfoNtfy.getHomeLongitude() != 0.0d) {
                    setHomeLongitude(droneWorkStatusInfoNtfy.getHomeLongitude());
                }
                if (droneWorkStatusInfoNtfy.getObstacleAvoidanceEnabled()) {
                    setObstacleAvoidanceEnabled(droneWorkStatusInfoNtfy.getObstacleAvoidanceEnabled());
                }
                if (droneWorkStatusInfoNtfy.getRadarChartDispalyed()) {
                    setRadarChartDispalyed(droneWorkStatusInfoNtfy.getRadarChartDispalyed());
                }
                if (droneWorkStatusInfoNtfy.getVisionledStatus() != 0) {
                    setVisionledStatus(droneWorkStatusInfoNtfy.getVisionledStatus());
                }
                if (droneWorkStatusInfoNtfy.getVisionEnableSecureLanding()) {
                    setVisionEnableSecureLanding(droneWorkStatusInfoNtfy.getVisionEnableSecureLanding());
                }
                if (droneWorkStatusInfoNtfy.getVisionEnablePreciseLanding()) {
                    setVisionEnablePreciseLanding(droneWorkStatusInfoNtfy.getVisionEnablePreciseLanding());
                }
                if (droneWorkStatusInfoNtfy.getCompassCalibrationStatus() != 0) {
                    setCompassCalibrationStatus(droneWorkStatusInfoNtfy.getCompassCalibrationStatus());
                }
                if (droneWorkStatusInfoNtfy.getImuCalibrationStatus() != 0) {
                    setImuCalibrationStatus(droneWorkStatusInfoNtfy.getImuCalibrationStatus());
                }
                if (droneWorkStatusInfoNtfy.getNumberOfDischarge() != 0) {
                    setNumberOfDischarge(droneWorkStatusInfoNtfy.getNumberOfDischarge());
                }
                if (droneWorkStatusInfoNtfy.getBatteryNotInPlaceFlag() != 0) {
                    setBatteryNotInPlaceFlag(droneWorkStatusInfoNtfy.getBatteryNotInPlaceFlag());
                }
                if (droneWorkStatusInfoNtfy.getEnvironmentInfo() != 0) {
                    setEnvironmentInfo(droneWorkStatusInfoNtfy.getEnvironmentInfo());
                }
                if (droneWorkStatusInfoNtfy.getIsBackupHomeValid()) {
                    setIsBackupHomeValid(droneWorkStatusInfoNtfy.getIsBackupHomeValid());
                }
                if (droneWorkStatusInfoNtfy.getBackupHomeLatitude() != 0.0d) {
                    setBackupHomeLatitude(droneWorkStatusInfoNtfy.getBackupHomeLatitude());
                }
                if (droneWorkStatusInfoNtfy.getBackupHomeLongitude() != 0.0d) {
                    setBackupHomeLongitude(droneWorkStatusInfoNtfy.getBackupHomeLongitude());
                }
                if (droneWorkStatusInfoNtfy.getBackupHomeAlt() != 0.0d) {
                    setBackupHomeAlt(droneWorkStatusInfoNtfy.getBackupHomeAlt());
                }
                m5430mergeUnknownFields(((GeneratedMessageV3) droneWorkStatusInfoNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5450mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfy = null;
                try {
                    try {
                        droneWorkStatusInfoNtfy = (DroneWorkStatusInfoNtfy) DroneWorkStatusInfoNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneWorkStatusInfoNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneWorkStatusInfoNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getDroneType() {
                return this.droneType_;
            }

            public Builder setDroneType(int i) {
                this.droneType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneType() {
                this.droneType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getDroneGear() {
                return this.droneGear_;
            }

            public Builder setDroneGear(int i) {
                this.droneGear_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneGear() {
                this.droneGear_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getSupportRTK() {
                return this.supportRTK_;
            }

            public Builder setSupportRTK(boolean z) {
                this.supportRTK_ = z;
                onChanged();
                return this;
            }

            public Builder clearSupportRTK() {
                this.supportRTK_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getIsHomeInvalid() {
                return this.isHomeInvalid_;
            }

            public Builder setIsHomeInvalid(boolean z) {
                this.isHomeInvalid_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsHomeInvalid() {
                this.isHomeInvalid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public double getHomeLatitude() {
                return this.homeLatitude_;
            }

            public Builder setHomeLatitude(double d) {
                this.homeLatitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearHomeLatitude() {
                this.homeLatitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public double getHomeLongitude() {
                return this.homeLongitude_;
            }

            public Builder setHomeLongitude(double d) {
                this.homeLongitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearHomeLongitude() {
                this.homeLongitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getObstacleAvoidanceEnabled() {
                return this.obstacleAvoidanceEnabled_;
            }

            public Builder setObstacleAvoidanceEnabled(boolean z) {
                this.obstacleAvoidanceEnabled_ = z;
                onChanged();
                return this;
            }

            public Builder clearObstacleAvoidanceEnabled() {
                this.obstacleAvoidanceEnabled_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getRadarChartDispalyed() {
                return this.radarChartDispalyed_;
            }

            public Builder setRadarChartDispalyed(boolean z) {
                this.radarChartDispalyed_ = z;
                onChanged();
                return this;
            }

            public Builder clearRadarChartDispalyed() {
                this.radarChartDispalyed_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getVisionledStatus() {
                return this.visionledStatus_;
            }

            public Builder setVisionledStatus(int i) {
                this.visionledStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearVisionledStatus() {
                this.visionledStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getVisionEnableSecureLanding() {
                return this.visionEnableSecureLanding_;
            }

            public Builder setVisionEnableSecureLanding(boolean z) {
                this.visionEnableSecureLanding_ = z;
                onChanged();
                return this;
            }

            public Builder clearVisionEnableSecureLanding() {
                this.visionEnableSecureLanding_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getVisionEnablePreciseLanding() {
                return this.visionEnablePreciseLanding_;
            }

            public Builder setVisionEnablePreciseLanding(boolean z) {
                this.visionEnablePreciseLanding_ = z;
                onChanged();
                return this;
            }

            public Builder clearVisionEnablePreciseLanding() {
                this.visionEnablePreciseLanding_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getCompassCalibrationStatus() {
                return this.compassCalibrationStatus_;
            }

            public Builder setCompassCalibrationStatus(int i) {
                this.compassCalibrationStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearCompassCalibrationStatus() {
                this.compassCalibrationStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getImuCalibrationStatus() {
                return this.imuCalibrationStatus_;
            }

            public Builder setImuCalibrationStatus(int i) {
                this.imuCalibrationStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearImuCalibrationStatus() {
                this.imuCalibrationStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getNumberOfDischarge() {
                return this.numberOfDischarge_;
            }

            public Builder setNumberOfDischarge(int i) {
                this.numberOfDischarge_ = i;
                onChanged();
                return this;
            }

            public Builder clearNumberOfDischarge() {
                this.numberOfDischarge_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getBatteryNotInPlaceFlag() {
                return this.batteryNotInPlaceFlag_;
            }

            public Builder setBatteryNotInPlaceFlag(int i) {
                this.batteryNotInPlaceFlag_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatteryNotInPlaceFlag() {
                this.batteryNotInPlaceFlag_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public int getEnvironmentInfo() {
                return this.environmentInfo_;
            }

            public Builder setEnvironmentInfo(int i) {
                this.environmentInfo_ = i;
                onChanged();
                return this;
            }

            public Builder clearEnvironmentInfo() {
                this.environmentInfo_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public boolean getIsBackupHomeValid() {
                return this.isBackupHomeValid_;
            }

            public Builder setIsBackupHomeValid(boolean z) {
                this.isBackupHomeValid_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsBackupHomeValid() {
                this.isBackupHomeValid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public double getBackupHomeLatitude() {
                return this.backupHomeLatitude_;
            }

            public Builder setBackupHomeLatitude(double d) {
                this.backupHomeLatitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearBackupHomeLatitude() {
                this.backupHomeLatitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public double getBackupHomeLongitude() {
                return this.backupHomeLongitude_;
            }

            public Builder setBackupHomeLongitude(double d) {
                this.backupHomeLongitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearBackupHomeLongitude() {
                this.backupHomeLongitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
            public double getBackupHomeAlt() {
                return this.backupHomeAlt_;
            }

            public Builder setBackupHomeAlt(double d) {
                this.backupHomeAlt_ = d;
                onChanged();
                return this;
            }

            public Builder clearBackupHomeAlt() {
                this.backupHomeAlt_ = 0.0d;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5431setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5430mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneWorkStatusInfoNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneWorkStatusInfoNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneWorkStatusInfoNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.droneType_ = codedInputStream.readInt32();
                                    continue;
                                case 48:
                                    this.droneGear_ = codedInputStream.readInt32();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.supportRTK_ = codedInputStream.readBool();
                                    continue;
                                case 64:
                                    this.isHomeInvalid_ = codedInputStream.readBool();
                                    continue;
                                case 73:
                                    this.homeLatitude_ = codedInputStream.readDouble();
                                    continue;
                                case 81:
                                    this.homeLongitude_ = codedInputStream.readDouble();
                                    continue;
                                case 88:
                                    this.obstacleAvoidanceEnabled_ = codedInputStream.readBool();
                                    continue;
                                case 96:
                                    this.radarChartDispalyed_ = codedInputStream.readBool();
                                    continue;
                                case 112:
                                    this.visionledStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 120:
                                    this.visionEnableSecureLanding_ = codedInputStream.readBool();
                                    continue;
                                case 128:
                                    this.visionEnablePreciseLanding_ = codedInputStream.readBool();
                                    continue;
                                case 136:
                                    this.compassCalibrationStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 144:
                                    this.imuCalibrationStatus_ = codedInputStream.readInt32();
                                    continue;
                                case 152:
                                    this.numberOfDischarge_ = codedInputStream.readInt32();
                                    continue;
                                case FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE:
                                    this.batteryNotInPlaceFlag_ = codedInputStream.readInt32();
                                    continue;
                                case FCS_EN_GPS_MODE_VALUE:
                                    this.environmentInfo_ = codedInputStream.readInt32();
                                    continue;
                                case 176:
                                    this.isBackupHomeValid_ = codedInputStream.readBool();
                                    continue;
                                case 185:
                                    this.backupHomeLatitude_ = codedInputStream.readDouble();
                                    continue;
                                case 193:
                                    this.backupHomeLongitude_ = codedInputStream.readDouble();
                                    continue;
                                case 201:
                                    this.backupHomeAlt_ = codedInputStream.readDouble();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
                                    }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWorkStatusInfoNtfy_descriptor;
        }

        public static DroneWorkStatusInfoNtfy parseFrom(ByteBuffer byteBuffer) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(ByteString byteString) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(byteString);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(byte[] bArr) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(bArr);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneWorkStatusInfoNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneWorkStatusInfoNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneWorkStatusInfoNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneWorkStatusInfoNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5410toBuilder();
        }

        public static Builder newBuilder(DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfy) {
            return DEFAULT_INSTANCE.m5410toBuilder().mergeFrom(droneWorkStatusInfoNtfy);
        }

        public static DroneWorkStatusInfoNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneWorkStatusInfoNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneWorkStatusInfoNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_DroneWorkStatusInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneWorkStatusInfoNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getDroneType() {
            return this.droneType_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getDroneGear() {
            return this.droneGear_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getSupportRTK() {
            return this.supportRTK_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getIsHomeInvalid() {
            return this.isHomeInvalid_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public double getHomeLatitude() {
            return this.homeLatitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public double getHomeLongitude() {
            return this.homeLongitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getObstacleAvoidanceEnabled() {
            return this.obstacleAvoidanceEnabled_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getRadarChartDispalyed() {
            return this.radarChartDispalyed_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getVisionledStatus() {
            return this.visionledStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getVisionEnableSecureLanding() {
            return this.visionEnableSecureLanding_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getVisionEnablePreciseLanding() {
            return this.visionEnablePreciseLanding_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getCompassCalibrationStatus() {
            return this.compassCalibrationStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getImuCalibrationStatus() {
            return this.imuCalibrationStatus_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getNumberOfDischarge() {
            return this.numberOfDischarge_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getBatteryNotInPlaceFlag() {
            return this.batteryNotInPlaceFlag_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public int getEnvironmentInfo() {
            return this.environmentInfo_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public boolean getIsBackupHomeValid() {
            return this.isBackupHomeValid_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public double getBackupHomeLatitude() {
            return this.backupHomeLatitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public double getBackupHomeLongitude() {
            return this.backupHomeLongitude_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.DroneWorkStatusInfoNtfyOrBuilder
        public double getBackupHomeAlt() {
            return this.backupHomeAlt_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.droneType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.droneGear_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(6, i2);
            }
            boolean z = this.supportRTK_;
            if (z) {
                codedOutputStream.writeBool(7, z);
            }
            boolean z2 = this.isHomeInvalid_;
            if (z2) {
                codedOutputStream.writeBool(8, z2);
            }
            if (Double.doubleToRawLongBits(this.homeLatitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(9, this.homeLatitude_);
            }
            if (Double.doubleToRawLongBits(this.homeLongitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(10, this.homeLongitude_);
            }
            boolean z3 = this.obstacleAvoidanceEnabled_;
            if (z3) {
                codedOutputStream.writeBool(11, z3);
            }
            boolean z4 = this.radarChartDispalyed_;
            if (z4) {
                codedOutputStream.writeBool(12, z4);
            }
            int i3 = this.visionledStatus_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(14, i3);
            }
            boolean z5 = this.visionEnableSecureLanding_;
            if (z5) {
                codedOutputStream.writeBool(15, z5);
            }
            boolean z6 = this.visionEnablePreciseLanding_;
            if (z6) {
                codedOutputStream.writeBool(16, z6);
            }
            int i4 = this.compassCalibrationStatus_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(17, i4);
            }
            int i5 = this.imuCalibrationStatus_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(18, i5);
            }
            int i6 = this.numberOfDischarge_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(19, i6);
            }
            int i7 = this.batteryNotInPlaceFlag_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(20, i7);
            }
            int i8 = this.environmentInfo_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(21, i8);
            }
            boolean z7 = this.isBackupHomeValid_;
            if (z7) {
                codedOutputStream.writeBool(22, z7);
            }
            if (Double.doubleToRawLongBits(this.backupHomeLatitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(23, this.backupHomeLatitude_);
            }
            if (Double.doubleToRawLongBits(this.backupHomeLongitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(24, this.backupHomeLongitude_);
            }
            if (Double.doubleToRawLongBits(this.backupHomeAlt_) != serialVersionUID) {
                codedOutputStream.writeDouble(25, this.backupHomeAlt_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeDoubleSize = 0;
            int i2 = this.droneType_;
            if (i2 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.droneGear_;
            if (i3 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(6, i3) + iComputeDoubleSize;
            }
            boolean z = this.supportRTK_;
            if (z) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(7, z) + iComputeDoubleSize;
            }
            boolean z2 = this.isHomeInvalid_;
            if (z2) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(8, z2) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.homeLatitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(9, this.homeLatitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.homeLongitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(10, this.homeLongitude_) + iComputeDoubleSize;
            }
            boolean z3 = this.obstacleAvoidanceEnabled_;
            if (z3) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(11, z3) + iComputeDoubleSize;
            }
            boolean z4 = this.radarChartDispalyed_;
            if (z4) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(12, z4) + iComputeDoubleSize;
            }
            int i4 = this.visionledStatus_;
            if (i4 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(14, i4) + iComputeDoubleSize;
            }
            boolean z5 = this.visionEnableSecureLanding_;
            if (z5) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(15, z5) + iComputeDoubleSize;
            }
            boolean z6 = this.visionEnablePreciseLanding_;
            if (z6) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(16, z6) + iComputeDoubleSize;
            }
            int i5 = this.compassCalibrationStatus_;
            if (i5 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(17, i5) + iComputeDoubleSize;
            }
            int i6 = this.imuCalibrationStatus_;
            if (i6 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(18, i6) + iComputeDoubleSize;
            }
            int i7 = this.numberOfDischarge_;
            if (i7 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(19, i7) + iComputeDoubleSize;
            }
            int i8 = this.batteryNotInPlaceFlag_;
            if (i8 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(20, i8) + iComputeDoubleSize;
            }
            int i9 = this.environmentInfo_;
            if (i9 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(21, i9) + iComputeDoubleSize;
            }
            boolean z7 = this.isBackupHomeValid_;
            if (z7) {
                iComputeDoubleSize = CodedOutputStream.computeBoolSize(22, z7) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.backupHomeLatitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(23, this.backupHomeLatitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.backupHomeLongitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(24, this.backupHomeLongitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.backupHomeAlt_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(25, this.backupHomeAlt_) + iComputeDoubleSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeDoubleSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneWorkStatusInfoNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneWorkStatusInfoNtfy droneWorkStatusInfoNtfy = (DroneWorkStatusInfoNtfy) obj;
            return getDroneType() == droneWorkStatusInfoNtfy.getDroneType() && getDroneGear() == droneWorkStatusInfoNtfy.getDroneGear() && getSupportRTK() == droneWorkStatusInfoNtfy.getSupportRTK() && getIsHomeInvalid() == droneWorkStatusInfoNtfy.getIsHomeInvalid() && Double.doubleToLongBits(getHomeLatitude()) == Double.doubleToLongBits(droneWorkStatusInfoNtfy.getHomeLatitude()) && Double.doubleToLongBits(getHomeLongitude()) == Double.doubleToLongBits(droneWorkStatusInfoNtfy.getHomeLongitude()) && getObstacleAvoidanceEnabled() == droneWorkStatusInfoNtfy.getObstacleAvoidanceEnabled() && getRadarChartDispalyed() == droneWorkStatusInfoNtfy.getRadarChartDispalyed() && getVisionledStatus() == droneWorkStatusInfoNtfy.getVisionledStatus() && getVisionEnableSecureLanding() == droneWorkStatusInfoNtfy.getVisionEnableSecureLanding() && getVisionEnablePreciseLanding() == droneWorkStatusInfoNtfy.getVisionEnablePreciseLanding() && getCompassCalibrationStatus() == droneWorkStatusInfoNtfy.getCompassCalibrationStatus() && getImuCalibrationStatus() == droneWorkStatusInfoNtfy.getImuCalibrationStatus() && getNumberOfDischarge() == droneWorkStatusInfoNtfy.getNumberOfDischarge() && getBatteryNotInPlaceFlag() == droneWorkStatusInfoNtfy.getBatteryNotInPlaceFlag() && getEnvironmentInfo() == droneWorkStatusInfoNtfy.getEnvironmentInfo() && getIsBackupHomeValid() == droneWorkStatusInfoNtfy.getIsBackupHomeValid() && Double.doubleToLongBits(getBackupHomeLatitude()) == Double.doubleToLongBits(droneWorkStatusInfoNtfy.getBackupHomeLatitude()) && Double.doubleToLongBits(getBackupHomeLongitude()) == Double.doubleToLongBits(droneWorkStatusInfoNtfy.getBackupHomeLongitude()) && Double.doubleToLongBits(getBackupHomeAlt()) == Double.doubleToLongBits(droneWorkStatusInfoNtfy.getBackupHomeAlt()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneWorkStatusInfoNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(Double.doubleToLongBits(getBackupHomeAlt())) + ((((Internal.hashLong(Double.doubleToLongBits(getBackupHomeLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getBackupHomeLatitude())) + ((((Internal.hashBoolean(getIsBackupHomeValid()) + ((((getEnvironmentInfo() + ((((getBatteryNotInPlaceFlag() + ((((getNumberOfDischarge() + ((((getImuCalibrationStatus() + ((((getCompassCalibrationStatus() + ((((Internal.hashBoolean(getVisionEnablePreciseLanding()) + ((((Internal.hashBoolean(getVisionEnableSecureLanding()) + ((((getVisionledStatus() + ((((Internal.hashBoolean(getRadarChartDispalyed()) + ((((Internal.hashBoolean(getObstacleAvoidanceEnabled()) + ((((Internal.hashLong(Double.doubleToLongBits(getHomeLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getHomeLatitude())) + ((((Internal.hashBoolean(getIsHomeInvalid()) + ((((Internal.hashBoolean(getSupportRTK()) + ((((getDroneGear() + ((((getDroneType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 37) + 21) * 53)) * 37) + 22) * 53)) * 37) + 23) * 53)) * 37) + 24) * 53)) * 37) + 25) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5411newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5410toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5407newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneWorkStatusInfoNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneWorkStatusInfoNtfy m5413getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$DroneWorkStatusInfoNtfyOrBuilder.class */
    public interface DroneWorkStatusInfoNtfyOrBuilder extends MessageOrBuilder {
        int getDroneType();

        int getDroneGear();

        boolean getSupportRTK();

        boolean getIsHomeInvalid();

        double getHomeLatitude();

        double getHomeLongitude();

        boolean getObstacleAvoidanceEnabled();

        boolean getRadarChartDispalyed();

        int getVisionledStatus();

        boolean getVisionEnableSecureLanding();

        boolean getVisionEnablePreciseLanding();

        int getCompassCalibrationStatus();

        int getImuCalibrationStatus();

        int getNumberOfDischarge();

        int getBatteryNotInPlaceFlag();

        int getEnvironmentInfo();

        boolean getIsBackupHomeValid();

        double getBackupHomeLatitude();

        double getBackupHomeLongitude();

        double getBackupHomeAlt();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS.class */
    public enum FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS implements ProtocolMessageEnum {
        FLIGHT_CONTROL_NO_ERROR(0),
        FLIGHT_CONTROL_IMU_LOSS(1),
        FLIGHT_CONTROL_CRITICASL_BATTERY(2),
        FLIGHT_CONTROL_BARO_LOSS(3),
        FLIGHT_CONTROL_REDZONE(4),
        FLIGHT_CONTROL_IOC_ERROR(5),
        FLIGHT_CONTROL_BEGINNER_NO_GPS(6),
        FLIGHT_CONTROL_DISARM_TILT_OVER_45DEG(7),
        FLIGHT_CONTROL_DISARM_IMU_LOSS(8),
        FLIGHT_CONTROL_IMU_IS_WARMING_UP(9),
        FLIGHT_CONTROL_MAGNETOMETER_ISCALIBRATING(10),
        FLIGHT_CONTROL_MULTIPLE_SENSORS_ERROR(11),
        FLIGHT_CONTROL_GIMBAL_IS_NOT_READY(12),
        FLIGHT_CONTROL_UPGRADE_IS_ONGOING(13),
        FLIGHT_CONTROL_IMU_NEED_USER_CALIBRATION(14),
        FLIGHT_CONTROL_ATTITUDE_INITIALIZATION(15),
        FLIGHT_CONTROL_RTK_NOT_READY(16),
        FLIGHT_CONTROL_DRONE_NONACTIVATED(17),
        UNRECOGNIZED(-1);

        public static final int FLIGHT_CONTROL_NO_ERROR_VALUE = 0;
        public static final int FLIGHT_CONTROL_IMU_LOSS_VALUE = 1;
        public static final int FLIGHT_CONTROL_CRITICASL_BATTERY_VALUE = 2;
        public static final int FLIGHT_CONTROL_BARO_LOSS_VALUE = 3;
        public static final int FLIGHT_CONTROL_REDZONE_VALUE = 4;
        public static final int FLIGHT_CONTROL_IOC_ERROR_VALUE = 5;
        public static final int FLIGHT_CONTROL_BEGINNER_NO_GPS_VALUE = 6;
        public static final int FLIGHT_CONTROL_DISARM_TILT_OVER_45DEG_VALUE = 7;
        public static final int FLIGHT_CONTROL_DISARM_IMU_LOSS_VALUE = 8;
        public static final int FLIGHT_CONTROL_IMU_IS_WARMING_UP_VALUE = 9;
        public static final int FLIGHT_CONTROL_MAGNETOMETER_ISCALIBRATING_VALUE = 10;
        public static final int FLIGHT_CONTROL_MULTIPLE_SENSORS_ERROR_VALUE = 11;
        public static final int FLIGHT_CONTROL_GIMBAL_IS_NOT_READY_VALUE = 12;
        public static final int FLIGHT_CONTROL_UPGRADE_IS_ONGOING_VALUE = 13;
        public static final int FLIGHT_CONTROL_IMU_NEED_USER_CALIBRATION_VALUE = 14;
        public static final int FLIGHT_CONTROL_ATTITUDE_INITIALIZATION_VALUE = 15;
        public static final int FLIGHT_CONTROL_RTK_NOT_READY_VALUE = 16;
        public static final int FLIGHT_CONTROL_DRONE_NONACTIVATED_VALUE = 17;
        private static final Internal.EnumLiteMap<FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS> internalValueMap = new Internal.EnumLiteMap<FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS>() { // from class: autel.protocol.DroneCommandMessageOuterClass.FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS m5454findValueByNumber(int i) {
                return FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS.forNumber(i);
            }
        };
        private static final FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return FLIGHT_CONTROL_NO_ERROR;
                case 1:
                    return FLIGHT_CONTROL_IMU_LOSS;
                case 2:
                    return FLIGHT_CONTROL_CRITICASL_BATTERY;
                case 3:
                    return FLIGHT_CONTROL_BARO_LOSS;
                case 4:
                    return FLIGHT_CONTROL_REDZONE;
                case 5:
                    return FLIGHT_CONTROL_IOC_ERROR;
                case 6:
                    return FLIGHT_CONTROL_BEGINNER_NO_GPS;
                case 7:
                    return FLIGHT_CONTROL_DISARM_TILT_OVER_45DEG;
                case 8:
                    return FLIGHT_CONTROL_DISARM_IMU_LOSS;
                case 9:
                    return FLIGHT_CONTROL_IMU_IS_WARMING_UP;
                case 10:
                    return FLIGHT_CONTROL_MAGNETOMETER_ISCALIBRATING;
                case 11:
                    return FLIGHT_CONTROL_MULTIPLE_SENSORS_ERROR;
                case 12:
                    return FLIGHT_CONTROL_GIMBAL_IS_NOT_READY;
                case 13:
                    return FLIGHT_CONTROL_UPGRADE_IS_ONGOING;
                case 14:
                    return FLIGHT_CONTROL_IMU_NEED_USER_CALIBRATION;
                case 15:
                    return FLIGHT_CONTROL_ATTITUDE_INITIALIZATION;
                case 16:
                    return FLIGHT_CONTROL_RTK_NOT_READY;
                case 17:
                    return FLIGHT_CONTROL_DRONE_NONACTIVATED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneCommandMessageOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        FLIGHT_CONTROL_TURN_ON_MOTOR_STATUS(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateHFNtfy.class */
    public static final class RemoteControllerSystemStateHFNtfy extends GeneratedMessageV3 implements RemoteControllerSystemStateHFNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MLEFTHORIZONTAL_FIELD_NUMBER = 1;
        public static final int MLEFTVERTICAL_FIELD_NUMBER = 2;
        public static final int MRIGHTHORIZONTAL_FIELD_NUMBER = 3;
        public static final int MRIGHTVERTICAL_FIELD_NUMBER = 4;
        private static final RemoteControllerSystemStateHFNtfy DEFAULT_INSTANCE = new RemoteControllerSystemStateHFNtfy();
        private static final Parser<RemoteControllerSystemStateHFNtfy> PARSER = new AbstractParser<RemoteControllerSystemStateHFNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateHFNtfy m5463parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RemoteControllerSystemStateHFNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int mLeftHorizontal_;
        private int mLeftVertical_;
        private int mRightHorizontal_;
        private int mRightVertical_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateHFNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RemoteControllerSystemStateHFNtfyOrBuilder {
            private int mLeftHorizontal_;
            private int mLeftVertical_;
            private int mRightHorizontal_;
            private int mRightVertical_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControllerSystemStateHFNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5496clear() {
                super.clear();
                this.mLeftHorizontal_ = 0;
                this.mLeftVertical_ = 0;
                this.mRightHorizontal_ = 0;
                this.mRightVertical_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateHFNtfy m5498getDefaultInstanceForType() {
                return RemoteControllerSystemStateHFNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateHFNtfy m5495build() throws UninitializedMessageException {
                RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfyM5494buildPartial = m5494buildPartial();
                if (remoteControllerSystemStateHFNtfyM5494buildPartial.isInitialized()) {
                    return remoteControllerSystemStateHFNtfyM5494buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(remoteControllerSystemStateHFNtfyM5494buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateHFNtfy m5494buildPartial() {
                RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfy = new RemoteControllerSystemStateHFNtfy(this);
                remoteControllerSystemStateHFNtfy.mLeftHorizontal_ = this.mLeftHorizontal_;
                remoteControllerSystemStateHFNtfy.mLeftVertical_ = this.mLeftVertical_;
                remoteControllerSystemStateHFNtfy.mRightHorizontal_ = this.mRightHorizontal_;
                remoteControllerSystemStateHFNtfy.mRightVertical_ = this.mRightVertical_;
                onBuilt();
                return remoteControllerSystemStateHFNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5501clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5485setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5484clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5483clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5482setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5481addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5490mergeFrom(Message message) {
                if (message instanceof RemoteControllerSystemStateHFNtfy) {
                    return mergeFrom((RemoteControllerSystemStateHFNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfy) {
                if (remoteControllerSystemStateHFNtfy == RemoteControllerSystemStateHFNtfy.getDefaultInstance()) {
                    return this;
                }
                if (remoteControllerSystemStateHFNtfy.getMLeftHorizontal() != 0) {
                    setMLeftHorizontal(remoteControllerSystemStateHFNtfy.getMLeftHorizontal());
                }
                if (remoteControllerSystemStateHFNtfy.getMLeftVertical() != 0) {
                    setMLeftVertical(remoteControllerSystemStateHFNtfy.getMLeftVertical());
                }
                if (remoteControllerSystemStateHFNtfy.getMRightHorizontal() != 0) {
                    setMRightHorizontal(remoteControllerSystemStateHFNtfy.getMRightHorizontal());
                }
                if (remoteControllerSystemStateHFNtfy.getMRightVertical() != 0) {
                    setMRightVertical(remoteControllerSystemStateHFNtfy.getMRightVertical());
                }
                m5479mergeUnknownFields(((GeneratedMessageV3) remoteControllerSystemStateHFNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5499mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfy = null;
                try {
                    try {
                        remoteControllerSystemStateHFNtfy = (RemoteControllerSystemStateHFNtfy) RemoteControllerSystemStateHFNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw remoteControllerSystemStateHFNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RemoteControllerSystemStateHFNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
            public int getMLeftHorizontal() {
                return this.mLeftHorizontal_;
            }

            public Builder setMLeftHorizontal(int i) {
                this.mLeftHorizontal_ = i;
                onChanged();
                return this;
            }

            public Builder clearMLeftHorizontal() {
                this.mLeftHorizontal_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
            public int getMLeftVertical() {
                return this.mLeftVertical_;
            }

            public Builder setMLeftVertical(int i) {
                this.mLeftVertical_ = i;
                onChanged();
                return this;
            }

            public Builder clearMLeftVertical() {
                this.mLeftVertical_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
            public int getMRightHorizontal() {
                return this.mRightHorizontal_;
            }

            public Builder setMRightHorizontal(int i) {
                this.mRightHorizontal_ = i;
                onChanged();
                return this;
            }

            public Builder clearMRightHorizontal() {
                this.mRightHorizontal_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
            public int getMRightVertical() {
                return this.mRightVertical_;
            }

            public Builder setMRightVertical(int i) {
                this.mRightVertical_ = i;
                onChanged();
                return this;
            }

            public Builder clearMRightVertical() {
                this.mRightVertical_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5480setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5479mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RemoteControllerSystemStateHFNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RemoteControllerSystemStateHFNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RemoteControllerSystemStateHFNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.mLeftHorizontal_ = codedInputStream.readUInt32();
                            } else if (tag == 16) {
                                this.mLeftVertical_ = codedInputStream.readUInt32();
                            } else if (tag == 24) {
                                this.mRightHorizontal_ = codedInputStream.readUInt32();
                            } else if (tag == 32) {
                                this.mRightVertical_ = codedInputStream.readUInt32();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_descriptor;
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(ByteString byteString) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(byteString);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(byte[] bArr) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(bArr);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateHFNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateHFNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RemoteControllerSystemStateHFNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RemoteControllerSystemStateHFNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5459toBuilder();
        }

        public static Builder newBuilder(RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfy) {
            return DEFAULT_INSTANCE.m5459toBuilder().mergeFrom(remoteControllerSystemStateHFNtfy);
        }

        public static RemoteControllerSystemStateHFNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RemoteControllerSystemStateHFNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RemoteControllerSystemStateHFNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControllerSystemStateHFNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
        public int getMLeftHorizontal() {
            return this.mLeftHorizontal_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
        public int getMLeftVertical() {
            return this.mLeftVertical_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
        public int getMRightHorizontal() {
            return this.mRightHorizontal_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateHFNtfyOrBuilder
        public int getMRightVertical() {
            return this.mRightVertical_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.mLeftHorizontal_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.mLeftVertical_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.mRightHorizontal_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            int i4 = this.mRightVertical_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(4, i4);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.mLeftHorizontal_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.mLeftVertical_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.mRightHorizontal_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int i5 = this.mRightVertical_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i5) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RemoteControllerSystemStateHFNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RemoteControllerSystemStateHFNtfy remoteControllerSystemStateHFNtfy = (RemoteControllerSystemStateHFNtfy) obj;
            return getMLeftHorizontal() == remoteControllerSystemStateHFNtfy.getMLeftHorizontal() && getMLeftVertical() == remoteControllerSystemStateHFNtfy.getMLeftVertical() && getMRightHorizontal() == remoteControllerSystemStateHFNtfy.getMRightHorizontal() && getMRightVertical() == remoteControllerSystemStateHFNtfy.getMRightVertical() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) remoteControllerSystemStateHFNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getMRightVertical() + ((((getMRightHorizontal() + ((((getMLeftVertical() + ((((getMLeftHorizontal() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5460newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5459toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5456newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RemoteControllerSystemStateHFNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RemoteControllerSystemStateHFNtfy m5462getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateHFNtfyOrBuilder.class */
    public interface RemoteControllerSystemStateHFNtfyOrBuilder extends MessageOrBuilder {
        int getMLeftHorizontal();

        int getMLeftVertical();

        int getMRightHorizontal();

        int getMRightVertical();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateLFNtfy.class */
    public static final class RemoteControllerSystemStateLFNtfy extends GeneratedMessageV3 implements RemoteControllerSystemStateLFNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RCBATTERYPERCENTAGE_FIELD_NUMBER = 1;
        public static final int RCSIGNALQUALITY_FIELD_NUMBER = 2;
        public static final int DSPSIGNALQUALITY_FIELD_NUMBER = 3;
        private static final RemoteControllerSystemStateLFNtfy DEFAULT_INSTANCE = new RemoteControllerSystemStateLFNtfy();
        private static final Parser<RemoteControllerSystemStateLFNtfy> PARSER = new AbstractParser<RemoteControllerSystemStateLFNtfy>() { // from class: autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateLFNtfy m5510parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RemoteControllerSystemStateLFNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private float rcBatteryPercentage_;
        private float rcSignalQuality_;
        private float dspSignalQuality_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateLFNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RemoteControllerSystemStateLFNtfyOrBuilder {
            private float rcBatteryPercentage_;
            private float rcSignalQuality_;
            private float dspSignalQuality_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControllerSystemStateLFNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5543clear() {
                super.clear();
                this.rcBatteryPercentage_ = 0.0f;
                this.rcSignalQuality_ = 0.0f;
                this.dspSignalQuality_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateLFNtfy m5545getDefaultInstanceForType() {
                return RemoteControllerSystemStateLFNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateLFNtfy m5542build() throws UninitializedMessageException {
                RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfyM5541buildPartial = m5541buildPartial();
                if (remoteControllerSystemStateLFNtfyM5541buildPartial.isInitialized()) {
                    return remoteControllerSystemStateLFNtfyM5541buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(remoteControllerSystemStateLFNtfyM5541buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControllerSystemStateLFNtfy m5541buildPartial() {
                RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfy = new RemoteControllerSystemStateLFNtfy(this);
                remoteControllerSystemStateLFNtfy.rcBatteryPercentage_ = this.rcBatteryPercentage_;
                remoteControllerSystemStateLFNtfy.rcSignalQuality_ = this.rcSignalQuality_;
                remoteControllerSystemStateLFNtfy.dspSignalQuality_ = this.dspSignalQuality_;
                onBuilt();
                return remoteControllerSystemStateLFNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5548clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5532setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5531clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5530clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5529setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5528addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5537mergeFrom(Message message) {
                if (message instanceof RemoteControllerSystemStateLFNtfy) {
                    return mergeFrom((RemoteControllerSystemStateLFNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfy) {
                if (remoteControllerSystemStateLFNtfy == RemoteControllerSystemStateLFNtfy.getDefaultInstance()) {
                    return this;
                }
                if (remoteControllerSystemStateLFNtfy.getRcBatteryPercentage() != 0.0f) {
                    setRcBatteryPercentage(remoteControllerSystemStateLFNtfy.getRcBatteryPercentage());
                }
                if (remoteControllerSystemStateLFNtfy.getRcSignalQuality() != 0.0f) {
                    setRcSignalQuality(remoteControllerSystemStateLFNtfy.getRcSignalQuality());
                }
                if (remoteControllerSystemStateLFNtfy.getDspSignalQuality() != 0.0f) {
                    setDspSignalQuality(remoteControllerSystemStateLFNtfy.getDspSignalQuality());
                }
                m5526mergeUnknownFields(((GeneratedMessageV3) remoteControllerSystemStateLFNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5546mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfy = null;
                try {
                    try {
                        remoteControllerSystemStateLFNtfy = (RemoteControllerSystemStateLFNtfy) RemoteControllerSystemStateLFNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw remoteControllerSystemStateLFNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RemoteControllerSystemStateLFNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
            public float getRcBatteryPercentage() {
                return this.rcBatteryPercentage_;
            }

            public Builder setRcBatteryPercentage(float f) {
                this.rcBatteryPercentage_ = f;
                onChanged();
                return this;
            }

            public Builder clearRcBatteryPercentage() {
                this.rcBatteryPercentage_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
            public float getRcSignalQuality() {
                return this.rcSignalQuality_;
            }

            public Builder setRcSignalQuality(float f) {
                this.rcSignalQuality_ = f;
                onChanged();
                return this;
            }

            public Builder clearRcSignalQuality() {
                this.rcSignalQuality_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
            public float getDspSignalQuality() {
                return this.dspSignalQuality_;
            }

            public Builder setDspSignalQuality(float f) {
                this.dspSignalQuality_ = f;
                onChanged();
                return this;
            }

            public Builder clearDspSignalQuality() {
                this.dspSignalQuality_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5527setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5526mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RemoteControllerSystemStateLFNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RemoteControllerSystemStateLFNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RemoteControllerSystemStateLFNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 13) {
                                    this.rcBatteryPercentage_ = codedInputStream.readFloat();
                                } else if (tag == 21) {
                                    this.rcSignalQuality_ = codedInputStream.readFloat();
                                } else if (tag == 29) {
                                    this.dspSignalQuality_ = codedInputStream.readFloat();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_descriptor;
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(ByteString byteString) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(byteString);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(byte[] bArr) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(bArr);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControllerSystemStateLFNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateLFNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RemoteControllerSystemStateLFNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RemoteControllerSystemStateLFNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5506toBuilder();
        }

        public static Builder newBuilder(RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfy) {
            return DEFAULT_INSTANCE.m5506toBuilder().mergeFrom(remoteControllerSystemStateLFNtfy);
        }

        public static RemoteControllerSystemStateLFNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RemoteControllerSystemStateLFNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RemoteControllerSystemStateLFNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControllerSystemStateLFNtfy.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
        public float getRcBatteryPercentage() {
            return this.rcBatteryPercentage_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
        public float getRcSignalQuality() {
            return this.rcSignalQuality_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.RemoteControllerSystemStateLFNtfyOrBuilder
        public float getDspSignalQuality() {
            return this.dspSignalQuality_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (Float.floatToRawIntBits(this.rcBatteryPercentage_) != 0) {
                codedOutputStream.writeFloat(1, this.rcBatteryPercentage_);
            }
            if (Float.floatToRawIntBits(this.rcSignalQuality_) != 0) {
                codedOutputStream.writeFloat(2, this.rcSignalQuality_);
            }
            if (Float.floatToRawIntBits(this.dspSignalQuality_) != 0) {
                codedOutputStream.writeFloat(3, this.dspSignalQuality_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.rcBatteryPercentage_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.rcBatteryPercentage_) + 0;
            }
            if (Float.floatToRawIntBits(this.rcSignalQuality_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.rcSignalQuality_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.dspSignalQuality_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(3, this.dspSignalQuality_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RemoteControllerSystemStateLFNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RemoteControllerSystemStateLFNtfy remoteControllerSystemStateLFNtfy = (RemoteControllerSystemStateLFNtfy) obj;
            return Float.floatToIntBits(getRcBatteryPercentage()) == Float.floatToIntBits(remoteControllerSystemStateLFNtfy.getRcBatteryPercentage()) && Float.floatToIntBits(getRcSignalQuality()) == Float.floatToIntBits(remoteControllerSystemStateLFNtfy.getRcSignalQuality()) && Float.floatToIntBits(getDspSignalQuality()) == Float.floatToIntBits(remoteControllerSystemStateLFNtfy.getDspSignalQuality()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) remoteControllerSystemStateLFNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getDspSignalQuality()) + ((((Float.floatToIntBits(getRcSignalQuality()) + ((((Float.floatToIntBits(getRcBatteryPercentage()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5507newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5506toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5503newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RemoteControllerSystemStateLFNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RemoteControllerSystemStateLFNtfy m5509getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$RemoteControllerSystemStateLFNtfyOrBuilder.class */
    public interface RemoteControllerSystemStateLFNtfyOrBuilder extends MessageOrBuilder {
        float getRcBatteryPercentage();

        float getRcSignalQuality();

        float getDspSignalQuality();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemInitData.class */
    public static final class SystemInitData extends GeneratedMessageV3 implements SystemInitDataOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MAINCONTROLVERSION_FIELD_NUMBER = 2;
        public static final int DRONESN_FIELD_NUMBER = 3;
        public static final int DRONETYPE_FIELD_NUMBER = 4;
        public static final int ACTIVESTATE_FIELD_NUMBER = 5;
        public static final int FLIGHTMODE_FIELD_NUMBER = 6;
        public static final int DRONEMAINMODE_FIELD_NUMBER = 7;
        public static final int DRONEWORKMODE_FIELD_NUMBER = 8;
        public static final int DRONEWORKSTATUS_FIELD_NUMBER = 9;
        private static final SystemInitData DEFAULT_INSTANCE = new SystemInitData();
        private static final Parser<SystemInitData> PARSER = new AbstractParser<SystemInitData>() { // from class: autel.protocol.DroneCommandMessageOuterClass.SystemInitData.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemInitData m5557parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemInitData(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object mainControlVersion_;
        private volatile Object droneSN_;
        private int droneType_;
        private int activeState_;
        private int flightMode_;
        private int droneMainMode_;
        private int droneWorkMode_;
        private int droneWorkStatus_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemInitData$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemInitDataOrBuilder {
            private Object mainControlVersion_;
            private Object droneSN_;
            private int droneType_;
            private int activeState_;
            private int flightMode_;
            private int droneMainMode_;
            private int droneWorkMode_;
            private int droneWorkStatus_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemInitData_descriptor;
            }

            private Builder() {
                this.mainControlVersion_ = "";
                this.droneSN_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.mainControlVersion_ = "";
                this.droneSN_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemInitData_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemInitData.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5590clear() {
                super.clear();
                this.mainControlVersion_ = "";
                this.droneSN_ = "";
                this.droneType_ = 0;
                this.activeState_ = 0;
                this.flightMode_ = 0;
                this.droneMainMode_ = 0;
                this.droneWorkMode_ = 0;
                this.droneWorkStatus_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemInitData_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemInitData m5592getDefaultInstanceForType() {
                return SystemInitData.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemInitData m5589build() throws UninitializedMessageException {
                SystemInitData systemInitDataM5588buildPartial = m5588buildPartial();
                if (systemInitDataM5588buildPartial.isInitialized()) {
                    return systemInitDataM5588buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemInitDataM5588buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemInitData m5588buildPartial() {
                SystemInitData systemInitData = new SystemInitData(this);
                systemInitData.mainControlVersion_ = this.mainControlVersion_;
                systemInitData.droneSN_ = this.droneSN_;
                systemInitData.droneType_ = this.droneType_;
                systemInitData.activeState_ = this.activeState_;
                systemInitData.flightMode_ = this.flightMode_;
                systemInitData.droneMainMode_ = this.droneMainMode_;
                systemInitData.droneWorkMode_ = this.droneWorkMode_;
                systemInitData.droneWorkStatus_ = this.droneWorkStatus_;
                onBuilt();
                return systemInitData;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5595clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5579setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5578clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5577clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5576setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5575addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5584mergeFrom(Message message) {
                if (message instanceof SystemInitData) {
                    return mergeFrom((SystemInitData) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemInitData systemInitData) {
                if (systemInitData == SystemInitData.getDefaultInstance()) {
                    return this;
                }
                if (!systemInitData.getMainControlVersion().isEmpty()) {
                    this.mainControlVersion_ = systemInitData.mainControlVersion_;
                    onChanged();
                }
                if (!systemInitData.getDroneSN().isEmpty()) {
                    this.droneSN_ = systemInitData.droneSN_;
                    onChanged();
                }
                if (systemInitData.getDroneType() != 0) {
                    setDroneType(systemInitData.getDroneType());
                }
                if (systemInitData.getActiveState() != 0) {
                    setActiveState(systemInitData.getActiveState());
                }
                if (systemInitData.getFlightMode() != 0) {
                    setFlightMode(systemInitData.getFlightMode());
                }
                if (systemInitData.getDroneMainMode() != 0) {
                    setDroneMainMode(systemInitData.getDroneMainMode());
                }
                if (systemInitData.getDroneWorkMode() != 0) {
                    setDroneWorkMode(systemInitData.getDroneWorkMode());
                }
                if (systemInitData.getDroneWorkStatus() != 0) {
                    setDroneWorkStatus(systemInitData.getDroneWorkStatus());
                }
                m5573mergeUnknownFields(((GeneratedMessageV3) systemInitData).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5593mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemInitData systemInitData = null;
                try {
                    try {
                        systemInitData = (SystemInitData) SystemInitData.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemInitData.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemInitData) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public String getMainControlVersion() {
                Object obj = this.mainControlVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.mainControlVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public ByteString getMainControlVersionBytes() {
                Object obj = this.mainControlVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mainControlVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setMainControlVersion(String str) {
                str.getClass();
                this.mainControlVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearMainControlVersion() {
                this.mainControlVersion_ = SystemInitData.getDefaultInstance().getMainControlVersion();
                onChanged();
                return this;
            }

            public Builder setMainControlVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.mainControlVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public String getDroneSN() {
                Object obj = this.droneSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public ByteString getDroneSNBytes() {
                Object obj = this.droneSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneSN(String str) {
                str.getClass();
                this.droneSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneSN() {
                this.droneSN_ = SystemInitData.getDefaultInstance().getDroneSN();
                onChanged();
                return this;
            }

            public Builder setDroneSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getDroneType() {
                return this.droneType_;
            }

            public Builder setDroneType(int i) {
                this.droneType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneType() {
                this.droneType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getActiveState() {
                return this.activeState_;
            }

            public Builder setActiveState(int i) {
                this.activeState_ = i;
                onChanged();
                return this;
            }

            public Builder clearActiveState() {
                this.activeState_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getFlightMode() {
                return this.flightMode_;
            }

            public Builder setFlightMode(int i) {
                this.flightMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearFlightMode() {
                this.flightMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getDroneMainMode() {
                return this.droneMainMode_;
            }

            public Builder setDroneMainMode(int i) {
                this.droneMainMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneMainMode() {
                this.droneMainMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getDroneWorkMode() {
                return this.droneWorkMode_;
            }

            public Builder setDroneWorkMode(int i) {
                this.droneWorkMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneWorkMode() {
                this.droneWorkMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
            public int getDroneWorkStatus() {
                return this.droneWorkStatus_;
            }

            public Builder setDroneWorkStatus(int i) {
                this.droneWorkStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearDroneWorkStatus() {
                this.droneWorkStatus_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5574setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5573mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemInitData(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemInitData() {
            this.memoizedIsInitialized = (byte) -1;
            this.mainControlVersion_ = "";
            this.droneSN_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private SystemInitData(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 18) {
                                    this.mainControlVersion_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 26) {
                                    this.droneSN_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 32) {
                                    this.droneType_ = codedInputStream.readInt32();
                                } else if (tag == 40) {
                                    this.activeState_ = codedInputStream.readInt32();
                                } else if (tag == 48) {
                                    this.flightMode_ = codedInputStream.readInt32();
                                } else if (tag == 56) {
                                    this.droneMainMode_ = codedInputStream.readInt32();
                                } else if (tag == 64) {
                                    this.droneWorkMode_ = codedInputStream.readInt32();
                                } else if (tag == 72) {
                                    this.droneWorkStatus_ = codedInputStream.readInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemInitData_descriptor;
        }

        public static SystemInitData parseFrom(ByteBuffer byteBuffer) {
            return (SystemInitData) PARSER.parseFrom(byteBuffer);
        }

        public static SystemInitData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemInitData) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemInitData parseFrom(ByteString byteString) {
            return (SystemInitData) PARSER.parseFrom(byteString);
        }

        public static SystemInitData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemInitData) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemInitData parseFrom(byte[] bArr) {
            return (SystemInitData) PARSER.parseFrom(bArr);
        }

        public static SystemInitData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemInitData) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemInitData parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemInitData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemInitData parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemInitData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemInitData parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemInitData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5553toBuilder();
        }

        public static Builder newBuilder(SystemInitData systemInitData) {
            return DEFAULT_INSTANCE.m5553toBuilder().mergeFrom(systemInitData);
        }

        public static SystemInitData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemInitData> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemInitData();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemInitData_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemInitData.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public String getMainControlVersion() {
            Object obj = this.mainControlVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mainControlVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public ByteString getMainControlVersionBytes() {
            Object obj = this.mainControlVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.mainControlVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public String getDroneSN() {
            Object obj = this.droneSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public ByteString getDroneSNBytes() {
            Object obj = this.droneSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getDroneType() {
            return this.droneType_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getActiveState() {
            return this.activeState_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getFlightMode() {
            return this.flightMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getDroneMainMode() {
            return this.droneMainMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getDroneWorkMode() {
            return this.droneWorkMode_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemInitDataOrBuilder
        public int getDroneWorkStatus() {
            return this.droneWorkStatus_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!GeneratedMessageV3.isStringEmpty(this.mainControlVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.mainControlVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.droneSN_);
            }
            int i = this.droneType_;
            if (i != 0) {
                codedOutputStream.writeInt32(4, i);
            }
            int i2 = this.activeState_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(5, i2);
            }
            int i3 = this.flightMode_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(6, i3);
            }
            int i4 = this.droneMainMode_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(7, i4);
            }
            int i5 = this.droneWorkMode_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(8, i5);
            }
            int i6 = this.droneWorkStatus_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(9, i6);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.mainControlVersion_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(2, this.mainControlVersion_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(3, this.droneSN_);
            }
            int i2 = this.droneType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i2) + iComputeInt32Size;
            }
            int i3 = this.activeState_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i3) + iComputeInt32Size;
            }
            int i4 = this.flightMode_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i4) + iComputeInt32Size;
            }
            int i5 = this.droneMainMode_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i5) + iComputeInt32Size;
            }
            int i6 = this.droneWorkMode_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(8, i6) + iComputeInt32Size;
            }
            int i7 = this.droneWorkStatus_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i7) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemInitData)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemInitData systemInitData = (SystemInitData) obj;
            return getMainControlVersion().equals(systemInitData.getMainControlVersion()) && getDroneSN().equals(systemInitData.getDroneSN()) && getDroneType() == systemInitData.getDroneType() && getActiveState() == systemInitData.getActiveState() && getFlightMode() == systemInitData.getFlightMode() && getDroneMainMode() == systemInitData.getDroneMainMode() && getDroneWorkMode() == systemInitData.getDroneWorkMode() && getDroneWorkStatus() == systemInitData.getDroneWorkStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemInitData).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDroneWorkStatus() + ((((getDroneWorkMode() + ((((getDroneMainMode() + ((((getFlightMode() + ((((getActiveState() + ((((getDroneType() + ((((getDroneSN().hashCode() + ((((getMainControlVersion().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5554newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5553toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5550newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemInitData> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemInitData m5556getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemInitDataOrBuilder.class */
    public interface SystemInitDataOrBuilder extends MessageOrBuilder {
        String getMainControlVersion();

        ByteString getMainControlVersionBytes();

        String getDroneSN();

        ByteString getDroneSNBytes();

        int getDroneType();

        int getActiveState();

        int getFlightMode();

        int getDroneMainMode();

        int getDroneWorkMode();

        int getDroneWorkStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemTimeInfo.class */
    public static final class SystemTimeInfo extends GeneratedMessageV3 implements SystemTimeInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int UTCTIMEINTERVAL_FIELD_NUMBER = 1;
        public static final int TIMEZONE_FIELD_NUMBER = 2;
        private static final SystemTimeInfo DEFAULT_INSTANCE = new SystemTimeInfo();
        private static final Parser<SystemTimeInfo> PARSER = new AbstractParser<SystemTimeInfo>() { // from class: autel.protocol.DroneCommandMessageOuterClass.SystemTimeInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemTimeInfo m5604parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemTimeInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private long utcTimeInterval_;
        private float timeZone_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemTimeInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemTimeInfoOrBuilder {
            private long utcTimeInterval_;
            private float timeZone_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemTimeInfo_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemTimeInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemTimeInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5637clear() {
                super.clear();
                this.utcTimeInterval_ = SystemTimeInfo.serialVersionUID;
                this.timeZone_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemTimeInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemTimeInfo m5639getDefaultInstanceForType() {
                return SystemTimeInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemTimeInfo m5636build() throws UninitializedMessageException {
                SystemTimeInfo systemTimeInfoM5635buildPartial = m5635buildPartial();
                if (systemTimeInfoM5635buildPartial.isInitialized()) {
                    return systemTimeInfoM5635buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemTimeInfoM5635buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemTimeInfo m5635buildPartial() {
                SystemTimeInfo systemTimeInfo = new SystemTimeInfo(this);
                systemTimeInfo.utcTimeInterval_ = this.utcTimeInterval_;
                systemTimeInfo.timeZone_ = this.timeZone_;
                onBuilt();
                return systemTimeInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5642clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5626setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5625clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5624clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5623setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5622addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5631mergeFrom(Message message) {
                if (message instanceof SystemTimeInfo) {
                    return mergeFrom((SystemTimeInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemTimeInfo systemTimeInfo) {
                if (systemTimeInfo == SystemTimeInfo.getDefaultInstance()) {
                    return this;
                }
                if (systemTimeInfo.getUtcTimeInterval() != SystemTimeInfo.serialVersionUID) {
                    setUtcTimeInterval(systemTimeInfo.getUtcTimeInterval());
                }
                if (systemTimeInfo.getTimeZone() != 0.0f) {
                    setTimeZone(systemTimeInfo.getTimeZone());
                }
                m5620mergeUnknownFields(((GeneratedMessageV3) systemTimeInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5640mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemTimeInfo systemTimeInfo = null;
                try {
                    try {
                        systemTimeInfo = (SystemTimeInfo) SystemTimeInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemTimeInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemTimeInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemTimeInfoOrBuilder
            public long getUtcTimeInterval() {
                return this.utcTimeInterval_;
            }

            public Builder setUtcTimeInterval(long j) {
                this.utcTimeInterval_ = j;
                onChanged();
                return this;
            }

            public Builder clearUtcTimeInterval() {
                this.utcTimeInterval_ = SystemTimeInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneCommandMessageOuterClass.SystemTimeInfoOrBuilder
            public float getTimeZone() {
                return this.timeZone_;
            }

            public Builder setTimeZone(float f) {
                this.timeZone_ = f;
                onChanged();
                return this;
            }

            public Builder clearTimeZone() {
                this.timeZone_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5621setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5620mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemTimeInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemTimeInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private SystemTimeInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.utcTimeInterval_ = codedInputStream.readUInt64();
                                } else if (tag == 21) {
                                    this.timeZone_ = codedInputStream.readFloat();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemTimeInfo_descriptor;
        }

        public static SystemTimeInfo parseFrom(ByteBuffer byteBuffer) {
            return (SystemTimeInfo) PARSER.parseFrom(byteBuffer);
        }

        public static SystemTimeInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemTimeInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemTimeInfo parseFrom(ByteString byteString) {
            return (SystemTimeInfo) PARSER.parseFrom(byteString);
        }

        public static SystemTimeInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemTimeInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemTimeInfo parseFrom(byte[] bArr) {
            return (SystemTimeInfo) PARSER.parseFrom(bArr);
        }

        public static SystemTimeInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemTimeInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemTimeInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemTimeInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemTimeInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemTimeInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemTimeInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemTimeInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5600toBuilder();
        }

        public static Builder newBuilder(SystemTimeInfo systemTimeInfo) {
            return DEFAULT_INSTANCE.m5600toBuilder().mergeFrom(systemTimeInfo);
        }

        public static SystemTimeInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemTimeInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemTimeInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneCommandMessageOuterClass.internal_static_autel_protocol_SystemTimeInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemTimeInfo.class, Builder.class);
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemTimeInfoOrBuilder
        public long getUtcTimeInterval() {
            return this.utcTimeInterval_;
        }

        @Override // autel.protocol.DroneCommandMessageOuterClass.SystemTimeInfoOrBuilder
        public float getTimeZone() {
            return this.timeZone_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            long j = this.utcTimeInterval_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            if (Float.floatToRawIntBits(this.timeZone_) != 0) {
                codedOutputStream.writeFloat(2, this.timeZone_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            long j = this.utcTimeInterval_;
            if (j != serialVersionUID) {
                iComputeFloatSize = CodedOutputStream.computeUInt64Size(1, j) + 0;
            }
            if (Float.floatToRawIntBits(this.timeZone_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.timeZone_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemTimeInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemTimeInfo systemTimeInfo = (SystemTimeInfo) obj;
            return getUtcTimeInterval() == systemTimeInfo.getUtcTimeInterval() && Float.floatToIntBits(getTimeZone()) == Float.floatToIntBits(systemTimeInfo.getTimeZone()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemTimeInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getTimeZone()) + ((((Internal.hashLong(getUtcTimeInterval()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5601newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5600toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5597newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemTimeInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemTimeInfo m5603getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneCommandMessageOuterClass$SystemTimeInfoOrBuilder.class */
    public interface SystemTimeInfoOrBuilder extends MessageOrBuilder {
        long getUtcTimeInterval();

        float getTimeZone();
    }

    private DroneCommandMessageOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_autel_protocol_DroneCommandRequest_descriptor = descriptor2;
        internal_static_autel_protocol_DroneCommandRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ParamId", "ParamType", "ParamValue"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_DroneCommandResponse_descriptor = descriptor3;
        internal_static_autel_protocol_DroneCommandResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"RspMessage", "ParamId"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DroneCommandMessage_descriptor = descriptor4;
        internal_static_autel_protocol_DroneCommandMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"ParamsList"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_DroneCommandMessageResponse_descriptor = descriptor5;
        internal_static_autel_protocol_DroneCommandMessageResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"ResponsList"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_DroneSystemStateHFNtfy_descriptor = descriptor6;
        internal_static_autel_protocol_DroneSystemStateHFNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"DroneLatitude", "DroneLongitude", "Altitude", "AltitudeMSL", "VelocityX", "VelocityY", "VelocityZ", "DroneAttitude", "GimbalAttitude", "Distance", "UltrasoundAltitude", "LaserDistance", "LaserDistanceIsValid", "RadarHight", "FlightMode", "MainMode", "DroneWorkMode", "DroneWorkStatus", "TrackWorkStatus", "IsGpsInterfaceOpen"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_DroneSystemStateLFNtfy_descriptor = descriptor7;
        internal_static_autel_protocol_DroneSystemStateLFNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"RemainingFlightTime", "BatteryRemainingPower", "BatteryPercentage", "BatteryTemperature", "BatteryVoltage", "BatteryCurrent", "SatelliteCount", "GpsLevel", "RemoteIdStatus", "SlamConfidence", "GpsStrengthPercentage"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_descriptor = descriptor8;
        internal_static_autel_protocol_RemoteControllerSystemStateHFNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"MLeftHorizontal", "MLeftVertical", "MRightHorizontal", "MRightVertical"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_descriptor = descriptor9;
        internal_static_autel_protocol_RemoteControllerSystemStateLFNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"RcBatteryPercentage", "RcSignalQuality", "DspSignalQuality"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_autel_protocol_DroneWorkStatusInfoNtfy_descriptor = descriptor10;
        internal_static_autel_protocol_DroneWorkStatusInfoNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"DroneType", "DroneGear", "SupportRTK", "IsHomeInvalid", "HomeLatitude", "HomeLongitude", "ObstacleAvoidanceEnabled", "RadarChartDispalyed", "VisionledStatus", "VisionEnableSecureLanding", "VisionEnablePreciseLanding", "CompassCalibrationStatus", "ImuCalibrationStatus", "NumberOfDischarge", "BatteryNotInPlaceFlag", "EnvironmentInfo", "IsBackupHomeValid", "BackupHomeLatitude", "BackupHomeLongitude", "BackupHomeAlt"});
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(9);
        internal_static_autel_protocol_DroneWarningStateNtfy_descriptor = descriptor11;
        internal_static_autel_protocol_DroneWarningStateNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"LowPowerWarning", "IsBatteryOverheated", "IsBatteryLowTemperature", "IsBatteryVoltageDiff", "TurnOnMotorError", "IsIMUOverheated", "IsStickLimited", "HighWindWarning", "IsHomePointNotAccurate", "OverloadWarning", "ImuCalibrationWarn", "NoFlyStatus", "CompassInterferenceLevel", "IsReachMaxRange", "IsNearMaxRange", "IsReachMaxHeight", "IsGPSValid", "IsCompassValid", "VisionLimitedWhenDark", "InsufficientSpaceToPass", "FlyToOpenSpace", "VisionErrorCode"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(10);
        internal_static_autel_protocol_DroneDevicesInfo_descriptor = descriptor12;
        internal_static_autel_protocol_DroneDevicesInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"DeviceType", "DroneSN", "DroneVersion", "CameraType", "CameraSN", "CameraVersion", "BatterySN", "BatteryVersion", "GimbalSN", "GimbalVersion", "DspSN", "DspVersion", "VisualSN", "VisualVersion", "SonarSN", "SonarVersion", "ESCSN", "ESCVersion", "FirmwareVersion", "SecureDatabaseVersion"});
        Descriptors.Descriptor descriptor13 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(11);
        internal_static_autel_protocol_SystemInitData_descriptor = descriptor13;
        internal_static_autel_protocol_SystemInitData_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"MainControlVersion", "DroneSN", "DroneType", "ActiveState", "FlightMode", "DroneMainMode", "DroneWorkMode", "DroneWorkStatus"});
        Descriptors.Descriptor descriptor14 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(12);
        internal_static_autel_protocol_SystemTimeInfo_descriptor = descriptor14;
        internal_static_autel_protocol_SystemTimeInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"UtcTimeInterval", "TimeZone"});
        Descriptors.Descriptor descriptor15 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(13);
        internal_static_autel_protocol_BroadcastMsg_descriptor = descriptor15;
        internal_static_autel_protocol_BroadcastMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"Type", "Params"});
        Descriptors.Descriptor descriptor16 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(14);
        internal_static_autel_protocol_DeviceTempConnectInfo_descriptor = descriptor16;
        internal_static_autel_protocol_DeviceTempConnectInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[]{"DroneSn", "DroneBatteryPercentage", "IsMatched", "DroneName"});
        Descriptors.Descriptor descriptor17 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(15);
        internal_static_autel_protocol_DroneUTCTimeSync_descriptor = descriptor17;
        internal_static_autel_protocol_DroneUTCTimeSync_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor17, new String[]{"GpsTime"});
        AutelMessageOuterClass.getDescriptor();
        DroneBaseParamModel.getDescriptor();
        FlightControlMessage.getDescriptor();
        CameraMessage.getDescriptor();
        GimbalMessage.getDescriptor();
        RemoteControlMessage.getDescriptor();
    }
}
