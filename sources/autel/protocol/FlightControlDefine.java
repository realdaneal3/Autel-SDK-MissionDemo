package autel.protocol;

import com.autel.base.proguard.d0;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine.class */
public final class FlightControlDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019FlightControlDefine.proto\u0012\u000eautel.protocol*Ò\u0001\n\u0018FLIGHT_CONTROL_MAIN_MODE\u0012#\n\u001fFLIGHT_CONTROL_MAIN_MODE_UNKNOW\u0010��\u0012%\n!FLIGHT_CONTROL_MAIN_MODE_ATTITUDE\u0010\u0001\u0012 \n\u001cFLIGHT_CONTROL_MAIN_MODE_GPS\u0010\u0002\u0012 \n\u001cFLIGHT_CONTROL_MAIN_MODE_IOC\u0010\u0003\u0012&\n\"FLIGHT_CONTROL_MAIN_MODE_STARPOINT\u0010\u0004*\u0093\u0010\n\u0011DRONE_FLIGHT_MODE\u0012\u001c\n\u0018DRONE_FLIGHT_MODE_DISARM\u0010��\u0012\u001c\n\u0018DRONE_FLIGHT_MODE_LANDED\u0010\u0001\u0012\u001d\n\u0019DRONE_FLIGHT_MODE_LANDING\u0010\u0002\u0012\u001d\n\u0019DRONE_FLIGHT_MODE_TAKEOFF\u0010\u0003\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_ATTITUDE\u0010\u0004\u0012\u0019\n\u0015DRONE_FLIGHT_MODE_GPS\u0010\u0005\u0012\u0019\n\u0015DRONE_FLIGHT_MODE_IOC\u0010\u0006\u0012#\n\u001fDRONE_FLIGHT_MODE_MANUAL_GOHOME\u0010\u0007\u0012'\n#DRONE_FLIGHT_MODE_LOWBATTERY_GOHOME\u0010\b\u0012-\n)DRONE_FLIGHT_MODE_SMART_LOWBATTERY_GOHOME\u0010\t\u0012)\n%DRONE_FLIGHT_MODE_FAIL_CONNECT_GOHOME\u0010\n\u0012(\n$DRONE_FLIGHT_MODE_FAIL_CONNECT_HOVER\u0010\u000b\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_WAYPOINT\u0010\f\u0012$\n DRONE_FLIGHT_MODE_WAYPOINT_PAUSE\u0010\r\u0012%\n!DRONE_FLIGHT_MODE_WAYPOINT_GOHOME\u0010\u000e\u0012\u001c\n\u0018DRONE_FLIGHT_MODE_FOLLOW\u0010\u000f\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_HOTPOINT\u0010\u0010\u0012\"\n\u001eDRONE_FLIGHT_MODE_FOLLOW_PAUSE\u0010\u0011\u0012#\n\u001fDRONE_FLIGHT_MODE_HOTPOINTPAUSE\u0010\u0012\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_360SHOOT\u0010\u0013\u0012\u001a\n\u0016DRONE_FLIGHT_MODE_EPIC\u0010\u0014\u0012\u001b\n\u0017DRONE_FLIGHT_MODE_RAISE\u0010\u0015\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_FADEAWAY\u0010\u0016\u0012\u001d\n\u0019DRONE_FLIGHT_MODE_INTOSKY\u0010\u0017\u0012\u001f\n\u001bDRONE_FLIGHT_MODE_BOOMERANG\u0010\u0018\u0012\u001b\n\u0017DRONE_FLIGHT_MODE_SCREW\u0010\u0019\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_PARABOLA\u0010\u001a\u0012\u001e\n\u001aDRONE_FLIGHT_MODE_ASTEROID\u0010\u001b\u0012!\n\u001dDRONE_FLIGHT_MODE_CIRCLEROUND\u0010\u001c\u0012\u001f\n\u001bDRONE_FLIGHT_MODE_DOLLYZOOM\u0010\u001d\u0012\u001c\n\u0018DRONE_FLIGHT_MODE_TRIPOD\u0010\u001e\u0012\"\n\u001eDRONE_FLIGHT_MODE_PHOTOGRAPHER\u0010\u001f\u0012\u001f\n\u001bDRONE_FLIGHT_MODE_RECTANGLE\u0010 \u0012%\n!DRONE_FLIGHT_MODE_RECTANGLE_PAUSE\u0010!\u0012\u001d\n\u0019DRONE_FLIGHT_MODE_POLYGON\u0010\"\u0012#\n\u001fDRONE_FLIGHT_MODE_POLYGON_PAUSE\u0010#\u0012\u001f\n\u001bDRONE_FLIGHT_MODE_DELAYSHOT\u0010$\u0012%\n!DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE\u0010%\u0012\"\n\u001eDRONE_FLIGHT_MODE_OBLIQUEPHOTO\u0010&\u0012(\n$DRONE_FLIGHT_MODE_OBLIQUEPHOTO_PAUSE\u0010'\u0012$\n DRONE_FLIGHT_MODE_PANORAMICPHOTO\u0010(\u0012(\n$DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING\u0010)\u0012+\n'DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING\u0010*\u0012&\n\"DRONE_FLIGHT_MODE_SHOTVIDEO_FLYING\u0010+\u0012&\n\"DRONE_FLIGHT_MODE_SHOTVIDEO_GOHOME\u0010,\u0012(\n$DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF\u0010-\u0012(\n$DRONE_FLIGHT_MODE_PORTRAIT_RETURNING\u0010.\u0012%\n!DRONE_FLIGHT_MODE_PORTRAIT_LOCKED\u0010/\u0012%\n!DRONE_FLIGHT_MODE_PORTRAIT_MOVING\u00100\u00120\n,DRONE_FLIGHT_MODE_ORBITDELAYSHOT_CALCULATING\u00101\u0012+\n'DRONE_FLIGHT_MODE_ORBITDELAYSHOT_MOVING\u00102\u0012\"\n\u001dDRONE_FLIGHT_MODE_TRACKCOMMON\u0010È\u0001\u0012$\n\u001fDRONE_FLIGHT_MODE_TRACKPARALLEL\u0010É\u0001\u0012\"\n\u001dDRONE_FLIGHT_MODE_TRACKLOCKED\u0010Ê\u0001\u0012&\n!DRONE_FLIGHT_MODE_POINTFLY_INSIDE\u0010Ë\u0001\u0012'\n\"DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE\u0010Ì\u0001\u0012\u001d\n\u0018DRONE_FLIGHT_MODE_UNKNOW\u0010ÿ\u0001*i\n\u0012VIRTUAL_STICK_MODE\u0012\u001b\n\u0017VIRTUAL_STICK_MODE_NONE\u0010��\u0012\u001a\n\u0016VIRTUAL_STICK_MODE_ALL\u0010\u0001\u0012\u001a\n\u0016VIRTUAL_STICK_MODE_YAW\u0010\u0002*Ý\u0001\n\u0018IMU_CALIBRATOION_WARNING\u0012!\n\u001dIMU_CALIBRATOION_WARNING_NONE\u0010��\u0012\"\n\u001eIMU_CALIBRATOION_WARNING_BEGIN\u0010\u0001\u0012(\n$IMU_CALIBRATOION_WARNING_CALCULATING\u0010\u0002\u0012#\n\u001fIMU_CALIBRATOION_WARNING_SAKING\u0010\u0003\u0012+\n'IMU_CALIBRATOION_WARNING_WRONGDIRECTION\u0010\u0004*ã\u0002\n\u001cFLIGHT_CONTROL_NO_FLY_STATUS\u0012'\n#FLIGHT_CONTROL_NO_FLY_STATUS_NORMAL\u0010��\u0012/\n+FLIGHT_CONTROL_NO_FLY_STATUS_APPROACH_LIMIT\u0010\u0001\u0012,\n(FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT\u0010\u0002\u00127\n3FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT_MAX_HEIGHT\u0010\u0003\u0012)\n%FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING\u0010\u0004\u0012-\n)FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING_FLY\u0010\u0005\u0012(\n#FLIGHT_CONTROL_NO_FLY_STATUS_UNKNOW\u0010ÿ\u0001*Á\u0001\n\u001aCOMPASS_INTERFERENCE_LEVEL\u0012\u001f\n\u001bCOMPASS_INTERFERENCE_LEVEL0\u0010��\u0012\u001f\n\u001bCOMPASS_INTERFERENCE_LEVEL1\u0010\u0001\u0012\u001f\n\u001bCOMPASS_INTERFERENCE_LEVEL2\u0010\u0002\u0012\u001f\n\u001bCOMPASS_INTERFERENCE_LEVEL3\u0010\u0003\u0012\u001f\n\u001bCOMPASS_INTERFERENCE_LEVEL4\u0010\u0004*~\n\tGPS_LEVEL\u0012\u000e\n\nGPS_LEVEL0\u0010��\u0012\u000e\n\nGPS_LEVEL1\u0010\u0001\u0012\u000e\n\nGPS_LEVEL2\u0010\u0002\u0012\u000e\n\nGPS_LEVEL3\u0010\u0003\u0012\u000e\n\nGPS_LEVEL4\u0010\u0004\u0012\u000e\n\nGPS_LEVEL5\u0010\u0005\u0012\u0011\n\rGPS_LEVELNONE\u0010\u0006*}\n\u000fRTK_SIGNAL_TYPE\u0012\u0018\n\u0014RTK_SIGNAL_TYPE_NONE\u0010��\u0012\u001b\n\u0017RTK_SIGNAL_TYPE_STATION\u0010\u0001\u0012\u0017\n\u0013RTK_SIGNAL_TYPE_NET\u0010\u0002\u0012\u001a\n\u0016RTK_SIGNAL_TYPE_CUSTOM\u0010\u0003*F\n\u000eRTK_COORDINATE\u0012\u0018\n\u0014RTK_COORDINATE_WGS84\u0010��\u0012\u001a\n\u0016RTK_COORDINATE_STATION\u0010\u0001*j\n\u0011DRONE_LOST_ACTION\u0012\u001c\n\u0018DRONE_LOST_ACTION_UNKNOW\u0010��\u0012\u001a\n\u0016DRONE_LOST_ACTION_BACK\u0010\u0001\u0012\u001b\n\u0017DRONE_LOST_ACTION_HOVER\u0010\u0002*g\n\nGEAR_LEVEL\u0012\u0015\n\u0011GEAR_LEVEL_UNKNOW\u0010��\u0012\u0015\n\u0011GEAR_LEVEL_SMOOTH\u0010\u0001\u0012\u0015\n\u0011GEAR_LEVEL_NORMAL\u0010\u0002\u0012\u0014\n\u0010GEAR_LEVEL_SPORT\u0010\u0003*é\u0001\n\u000fDRONE_WORK_MODE\u0012\u001a\n\u0016DRONE_WORK_MODE_MANUAL\u0010��\u0012\u001f\n\u001bDRONE_WORK_MODE_MISSION_FLY\u0010\u0001\u0012\u0019\n\u0015DRONE_WORK_MODE_TRACK\u0010\u0002\u0012\u001f\n\u001bDRONE_WORK_MODE_DELAY_SHOOT\u0010\u0003\u0012 \n\u001cDRONE_WORK_MODE_VISION_ORBIT\u0010\u0004\u0012\u001d\n\u0019DRONE_WORK_MODE_PANORAMIC\u0010\u0006\u0012\u001c\n\u0017DRONE_WORK_MODE_UNKNOWN\u0010ÿ\u0001*É\u0003\n\u001aCOMPASS_CALIBRATION_STATUS\u0012#\n\u001fCOMPASS_CALIBRATION_STATUS_NONE\u0010��\u0012$\n COMPASS_CALIBRATION_STATUS_STEP1\u0010\u0001\u0012&\n\"COMPASS_CALIBRATION_STATUS_ROTATE1\u0010\u0002\u0012$\n COMPASS_CALIBRATION_STATUS_STEP2\u0010\u0003\u0012&\n\"COMPASS_CALIBRATION_STATUS_ROTATE2\u0010\u0004\u0012$\n COMPASS_CALIBRATION_STATUS_STEP3\u0010\b\u0012&\n\"COMPASS_CALIBRATION_STATUS_ROTATE3\u0010\t\u0012#\n\u001fCOMPASS_CALIBRATION_STATUS_CALC\u0010\u0005\u0012%\n!COMPASS_CALIBRATION_STATUS_FAILED\u0010\u0006\u0012(\n$COMPASS_CALIBRATION_STATUS_SUCCEEDED\u0010\u0007\u0012&\n!COMPASS_CALIBRATION_STATUS_UNKNOW\u0010ÿ\u0001*\u009d\u0001\n\u0010DRONE_LED_STATUS\u0012\u001b\n\u0017DRONE_LED_STATUS_UNKNOW\u0010��\u0012\u0019\n\u0015DRONE_LED_STATUS_OPEN\u0010\u0001\u0012\u0019\n\u0015DRONE_LED_STATUS_AUTO\u0010\u0002\u0012\u001a\n\u0016DRONE_LED_STATUS_FLASH\u0010\u0003\u0012\u001a\n\u0016DRONE_LED_STATUS_CLOSE\u0010\u0004*F\n\u000eDRONE_LED_TYPE\u0012\u0019\n\u0015DRONE_LED_TYPE_UNKNOW\u0010��\u0012\u0019\n\u0015DRONE_LED_TYPE_BOTTOM\u0010\u0001*\u009d\u0006\n\nSMART_MODE\u0012\u0016\n\u0012SMART_MODE_UNKNOWN\u0010��\u0012\u0017\n\u0013SMART_MODE_WAYPOINT\u0010\u0001\u0012\u0018\n\u0014SMART_MODE_RECTANGLE\u0010\u0002\u0012\u0016\n\u0012SMART_MODE_POLYGON\u0010\u0003\u0012\u001b\n\u0017SMART_MODE_PTHOTOGRAPHY\u0010\u0004\u0012\u0014\n\u0010SMART_MODE_VEDIO\u0010\u0005\u0012\u0017\n\u0013SMART_MODE_KEYFRAME\u0010\u0006\u0012\u0018\n\u0014SMART_MODE_DELAYSURR\u0010\u0007\u0012\u001b\n\u0017SMART_MODE_NORMAL_ORBIT\u0010\b\u0012\u0017\n\u0013SMART_MODE_PANORAMA\u0010\t\u0012\u0015\n\u0011SMART_MODE_RETURN\u0010\n\u0012\u0015\n\u0011SMART_MODE_SPIRAL\u0010\u000b\u0012\u001d\n\u0019SMART_MODE_SUPERCLEAR_MAT\u0010\f\u0012\u0014\n\u0010SMART_MODE_TRACK\u0010\r\u0012\u0013\n\u000fSMART_MODE_LAND\u0010\u000e\u0012\u0016\n\u0012SMART_MODE_TAKEOFF\u0010\u000f\u0012\u001c\n\u0018SMART_MODE_INTERESTPOINT\u0010\u0010\u0012\u001d\n\u0019SMART_MODE_INFRARED_TRACK\u0010\u0011\u0012\u0018\n\u0014SMART_MODE_AIR_STRIP\u0010\u0012\u0012\"\n\u001eSMART_MODE_POLYGONAL_IMITATION\u0010\u0013\u0012\u001f\n\u001bSMART_MODE_MONOMER_SURROUND\u0010\u0014\u0012\u001a\n\u0016SMART_MODE_LAND_MANUAL\u0010\u0015\u0012+\n'SMART_MODE_PANORAMIC_INTELLIGENT_DETECT\u0010\u0016\u0012*\n&SMART_MODE_SECURITY_INTELLIGENT_DETECT\u0010\u0017\u0012\u001c\n\u0018SMART_MODE_MANUAL_SMOOTH\u0010\u0018\u0012\u001c\n\u0018SMART_MODE_MANUAL_NORMAL\u0010\u0019\u0012\u0018\n\u0014SMART_MODE_SEMI_AUTO\u0010\u001a\u0012\u0019\n\u0015SMART_MODE_GPS_ESCAPE\u0010\u001b*Ô\u0001\n\u000fDRONE_TYPE_ENUM\u0012\u0017\n\u0013DRONE_TYPE_XSTAR2_0\u0010��\u0012\u0013\n\u000fDOONE_TYPE_GEN2\u0010\u0001\u0012\u0019\n\u0015DRONE_TYPE_DRAGONFISH\u0010\u0002\u0012\u0015\n\u0011DOONE_TYPE_MODELC\u0010\u0003\u0012\u001a\n\u0016DRONE_TYPE_MODELX_MINI\u0010\u0005\u0012\u0015\n\u0011DOONE_TYPE_MODELA\u0010\u0006\u0012\u0015\n\u0011DRONE_TYPE_MODELX\u0010\u0007\u0012\u0017\n\u0013DOONE_TYPE_ENUM_END\u0010\b*\u0084\u0001\n\rLOCATION_TYPE\u0012\u0019\n\u0015UNKNOWN_LOCATION_TYPE\u0010��\u0012\u0015\n\u0011TAKE_OFF_LOCATION\u0010\u0001\u0012\u000f\n\u000bRC_LOCATION\u0010\u0002\u0012\u001a\n\u0016DRONE_CURRENT_LOCATION\u0010\u0003\u0012\u0014\n\u0010STANDBY_LOCATION\u0010\u0004*ø\u0002\n\u0011RTK_POSITION_TYPE\u0012\u0014\n\u0010UNKNOWN_POSITION\u0010��\u0012\u0015\n\u0011POSITION_LOCATION\u0010\u0001\u0012\r\n\tUNSUPPORT\u0010\u0002\u0012\u000b\n\u0007DOPPLER\u0010\b\u0012\u0010\n\fSINGLE_POINT\u0010\u0010\u0012\u000f\n\u000bPSEUDORANGE\u0010\u0011\u0012\b\n\u0004SBAS\u0010\u0012\u0012\f\n\bL1_FLOAT\u0010 \u0012\u0015\n\u0011IONOSPHERIC_FLOAT\u0010!\u0012\u0010\n\fNARROW_FLOAT\u0010\"\u0012\u000f\n\u000bL1_LOCATION\u00100\u0012\u0016\n\u0012WIDE_LANE_LOCATION\u00101\u0012\u0013\n\u000fNARROW_LOCATION\u00102\u0012\u0017\n\u0013INERTIAL_NAVIGATION\u00104\u0012\u0013\n\u000fINERTIAL_SINGLE\u00105\u0012\u0018\n\u0014INERTIAL_PSEUDORANGE\u00106\u0012\u001a\n\u0016INERTIAL_CARRIER_FLOAT\u00107\u0012\u0014\n\u0010INERTIAL_CARRIER\u00108*]\n\u0011RTK_SOLUTION_TYPE\u0012\u000f\n\u000bSOL_COMPUTE\u0010��\u0012\u0014\n\u0010INSUFFICIENT_OBS\u0010\u0001\u0012\u0012\n\u000eNO_CONVERGENCE\u0010\u0002\u0012\r\n\tCOV_TRACE\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$COMPASS_CALIBRATION_STATUS.class */
    public enum COMPASS_CALIBRATION_STATUS implements ProtocolMessageEnum {
        COMPASS_CALIBRATION_STATUS_NONE(0),
        COMPASS_CALIBRATION_STATUS_STEP1(1),
        COMPASS_CALIBRATION_STATUS_ROTATE1(2),
        COMPASS_CALIBRATION_STATUS_STEP2(3),
        COMPASS_CALIBRATION_STATUS_ROTATE2(4),
        COMPASS_CALIBRATION_STATUS_STEP3(8),
        COMPASS_CALIBRATION_STATUS_ROTATE3(9),
        COMPASS_CALIBRATION_STATUS_CALC(5),
        COMPASS_CALIBRATION_STATUS_FAILED(6),
        COMPASS_CALIBRATION_STATUS_SUCCEEDED(7),
        COMPASS_CALIBRATION_STATUS_UNKNOW(255),
        UNRECOGNIZED(-1);

        public static final int COMPASS_CALIBRATION_STATUS_NONE_VALUE = 0;
        public static final int COMPASS_CALIBRATION_STATUS_STEP1_VALUE = 1;
        public static final int COMPASS_CALIBRATION_STATUS_ROTATE1_VALUE = 2;
        public static final int COMPASS_CALIBRATION_STATUS_STEP2_VALUE = 3;
        public static final int COMPASS_CALIBRATION_STATUS_ROTATE2_VALUE = 4;
        public static final int COMPASS_CALIBRATION_STATUS_STEP3_VALUE = 8;
        public static final int COMPASS_CALIBRATION_STATUS_ROTATE3_VALUE = 9;
        public static final int COMPASS_CALIBRATION_STATUS_CALC_VALUE = 5;
        public static final int COMPASS_CALIBRATION_STATUS_FAILED_VALUE = 6;
        public static final int COMPASS_CALIBRATION_STATUS_SUCCEEDED_VALUE = 7;
        public static final int COMPASS_CALIBRATION_STATUS_UNKNOW_VALUE = 255;
        private static final Internal.EnumLiteMap<COMPASS_CALIBRATION_STATUS> internalValueMap = new Internal.EnumLiteMap<COMPASS_CALIBRATION_STATUS>() { // from class: autel.protocol.FlightControlDefine.COMPASS_CALIBRATION_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public COMPASS_CALIBRATION_STATUS m5697findValueByNumber(int i) {
                return COMPASS_CALIBRATION_STATUS.forNumber(i);
            }
        };
        private static final COMPASS_CALIBRATION_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static COMPASS_CALIBRATION_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static COMPASS_CALIBRATION_STATUS forNumber(int i) {
            if (i == 255) {
                return COMPASS_CALIBRATION_STATUS_UNKNOW;
            }
            switch (i) {
                case 0:
                    return COMPASS_CALIBRATION_STATUS_NONE;
                case 1:
                    return COMPASS_CALIBRATION_STATUS_STEP1;
                case 2:
                    return COMPASS_CALIBRATION_STATUS_ROTATE1;
                case 3:
                    return COMPASS_CALIBRATION_STATUS_STEP2;
                case 4:
                    return COMPASS_CALIBRATION_STATUS_ROTATE2;
                case 5:
                    return COMPASS_CALIBRATION_STATUS_CALC;
                case 6:
                    return COMPASS_CALIBRATION_STATUS_FAILED;
                case 7:
                    return COMPASS_CALIBRATION_STATUS_SUCCEEDED;
                case 8:
                    return COMPASS_CALIBRATION_STATUS_STEP3;
                case 9:
                    return COMPASS_CALIBRATION_STATUS_ROTATE3;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<COMPASS_CALIBRATION_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(12);
        }

        public static COMPASS_CALIBRATION_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        COMPASS_CALIBRATION_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$COMPASS_INTERFERENCE_LEVEL.class */
    public enum COMPASS_INTERFERENCE_LEVEL implements ProtocolMessageEnum {
        COMPASS_INTERFERENCE_LEVEL0(0),
        COMPASS_INTERFERENCE_LEVEL1(1),
        COMPASS_INTERFERENCE_LEVEL2(2),
        COMPASS_INTERFERENCE_LEVEL3(3),
        COMPASS_INTERFERENCE_LEVEL4(4),
        UNRECOGNIZED(-1);

        public static final int COMPASS_INTERFERENCE_LEVEL0_VALUE = 0;
        public static final int COMPASS_INTERFERENCE_LEVEL1_VALUE = 1;
        public static final int COMPASS_INTERFERENCE_LEVEL2_VALUE = 2;
        public static final int COMPASS_INTERFERENCE_LEVEL3_VALUE = 3;
        public static final int COMPASS_INTERFERENCE_LEVEL4_VALUE = 4;
        private static final Internal.EnumLiteMap<COMPASS_INTERFERENCE_LEVEL> internalValueMap = new Internal.EnumLiteMap<COMPASS_INTERFERENCE_LEVEL>() { // from class: autel.protocol.FlightControlDefine.COMPASS_INTERFERENCE_LEVEL.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public COMPASS_INTERFERENCE_LEVEL m5699findValueByNumber(int i) {
                return COMPASS_INTERFERENCE_LEVEL.forNumber(i);
            }
        };
        private static final COMPASS_INTERFERENCE_LEVEL[] VALUES = values();
        private final int value;

        @Deprecated
        public static COMPASS_INTERFERENCE_LEVEL valueOf(int i) {
            return forNumber(i);
        }

        public static COMPASS_INTERFERENCE_LEVEL forNumber(int i) {
            switch (i) {
                case 0:
                    return COMPASS_INTERFERENCE_LEVEL0;
                case 1:
                    return COMPASS_INTERFERENCE_LEVEL1;
                case 2:
                    return COMPASS_INTERFERENCE_LEVEL2;
                case 3:
                    return COMPASS_INTERFERENCE_LEVEL3;
                case 4:
                    return COMPASS_INTERFERENCE_LEVEL4;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<COMPASS_INTERFERENCE_LEVEL> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(5);
        }

        public static COMPASS_INTERFERENCE_LEVEL valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        COMPASS_INTERFERENCE_LEVEL(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_FLIGHT_MODE.class */
    public enum DRONE_FLIGHT_MODE implements ProtocolMessageEnum {
        DRONE_FLIGHT_MODE_DISARM(0),
        DRONE_FLIGHT_MODE_LANDED(1),
        DRONE_FLIGHT_MODE_LANDING(2),
        DRONE_FLIGHT_MODE_TAKEOFF(3),
        DRONE_FLIGHT_MODE_ATTITUDE(4),
        DRONE_FLIGHT_MODE_GPS(5),
        DRONE_FLIGHT_MODE_IOC(6),
        DRONE_FLIGHT_MODE_MANUAL_GOHOME(7),
        DRONE_FLIGHT_MODE_LOWBATTERY_GOHOME(8),
        DRONE_FLIGHT_MODE_SMART_LOWBATTERY_GOHOME(9),
        DRONE_FLIGHT_MODE_FAIL_CONNECT_GOHOME(10),
        DRONE_FLIGHT_MODE_FAIL_CONNECT_HOVER(11),
        DRONE_FLIGHT_MODE_WAYPOINT(12),
        DRONE_FLIGHT_MODE_WAYPOINT_PAUSE(13),
        DRONE_FLIGHT_MODE_WAYPOINT_GOHOME(14),
        DRONE_FLIGHT_MODE_FOLLOW(15),
        DRONE_FLIGHT_MODE_HOTPOINT(16),
        DRONE_FLIGHT_MODE_FOLLOW_PAUSE(17),
        DRONE_FLIGHT_MODE_HOTPOINTPAUSE(18),
        DRONE_FLIGHT_MODE_360SHOOT(19),
        DRONE_FLIGHT_MODE_EPIC(20),
        DRONE_FLIGHT_MODE_RAISE(21),
        DRONE_FLIGHT_MODE_FADEAWAY(22),
        DRONE_FLIGHT_MODE_INTOSKY(23),
        DRONE_FLIGHT_MODE_BOOMERANG(24),
        DRONE_FLIGHT_MODE_SCREW(25),
        DRONE_FLIGHT_MODE_PARABOLA(26),
        DRONE_FLIGHT_MODE_ASTEROID(27),
        DRONE_FLIGHT_MODE_CIRCLEROUND(28),
        DRONE_FLIGHT_MODE_DOLLYZOOM(29),
        DRONE_FLIGHT_MODE_TRIPOD(30),
        DRONE_FLIGHT_MODE_PHOTOGRAPHER(31),
        DRONE_FLIGHT_MODE_RECTANGLE(32),
        DRONE_FLIGHT_MODE_RECTANGLE_PAUSE(33),
        DRONE_FLIGHT_MODE_POLYGON(34),
        DRONE_FLIGHT_MODE_POLYGON_PAUSE(35),
        DRONE_FLIGHT_MODE_DELAYSHOT(36),
        DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE(37),
        DRONE_FLIGHT_MODE_OBLIQUEPHOTO(38),
        DRONE_FLIGHT_MODE_OBLIQUEPHOTO_PAUSE(39),
        DRONE_FLIGHT_MODE_PANORAMICPHOTO(40),
        DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING(41),
        DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING(42),
        DRONE_FLIGHT_MODE_SHOTVIDEO_FLYING(43),
        DRONE_FLIGHT_MODE_SHOTVIDEO_GOHOME(44),
        DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF(45),
        DRONE_FLIGHT_MODE_PORTRAIT_RETURNING(46),
        DRONE_FLIGHT_MODE_PORTRAIT_LOCKED(47),
        DRONE_FLIGHT_MODE_PORTRAIT_MOVING(48),
        DRONE_FLIGHT_MODE_ORBITDELAYSHOT_CALCULATING(49),
        DRONE_FLIGHT_MODE_ORBITDELAYSHOT_MOVING(50),
        DRONE_FLIGHT_MODE_TRACKCOMMON(200),
        DRONE_FLIGHT_MODE_TRACKPARALLEL(201),
        DRONE_FLIGHT_MODE_TRACKLOCKED(DRONE_FLIGHT_MODE_TRACKLOCKED_VALUE),
        DRONE_FLIGHT_MODE_POINTFLY_INSIDE(DRONE_FLIGHT_MODE_POINTFLY_INSIDE_VALUE),
        DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE(DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE_VALUE),
        DRONE_FLIGHT_MODE_UNKNOW(255),
        UNRECOGNIZED(-1);

        public static final int DRONE_FLIGHT_MODE_DISARM_VALUE = 0;
        public static final int DRONE_FLIGHT_MODE_LANDED_VALUE = 1;
        public static final int DRONE_FLIGHT_MODE_LANDING_VALUE = 2;
        public static final int DRONE_FLIGHT_MODE_TAKEOFF_VALUE = 3;
        public static final int DRONE_FLIGHT_MODE_ATTITUDE_VALUE = 4;
        public static final int DRONE_FLIGHT_MODE_GPS_VALUE = 5;
        public static final int DRONE_FLIGHT_MODE_IOC_VALUE = 6;
        public static final int DRONE_FLIGHT_MODE_MANUAL_GOHOME_VALUE = 7;
        public static final int DRONE_FLIGHT_MODE_LOWBATTERY_GOHOME_VALUE = 8;
        public static final int DRONE_FLIGHT_MODE_SMART_LOWBATTERY_GOHOME_VALUE = 9;
        public static final int DRONE_FLIGHT_MODE_FAIL_CONNECT_GOHOME_VALUE = 10;
        public static final int DRONE_FLIGHT_MODE_FAIL_CONNECT_HOVER_VALUE = 11;
        public static final int DRONE_FLIGHT_MODE_WAYPOINT_VALUE = 12;
        public static final int DRONE_FLIGHT_MODE_WAYPOINT_PAUSE_VALUE = 13;
        public static final int DRONE_FLIGHT_MODE_WAYPOINT_GOHOME_VALUE = 14;
        public static final int DRONE_FLIGHT_MODE_FOLLOW_VALUE = 15;
        public static final int DRONE_FLIGHT_MODE_HOTPOINT_VALUE = 16;
        public static final int DRONE_FLIGHT_MODE_FOLLOW_PAUSE_VALUE = 17;
        public static final int DRONE_FLIGHT_MODE_HOTPOINTPAUSE_VALUE = 18;
        public static final int DRONE_FLIGHT_MODE_360SHOOT_VALUE = 19;
        public static final int DRONE_FLIGHT_MODE_EPIC_VALUE = 20;
        public static final int DRONE_FLIGHT_MODE_RAISE_VALUE = 21;
        public static final int DRONE_FLIGHT_MODE_FADEAWAY_VALUE = 22;
        public static final int DRONE_FLIGHT_MODE_INTOSKY_VALUE = 23;
        public static final int DRONE_FLIGHT_MODE_BOOMERANG_VALUE = 24;
        public static final int DRONE_FLIGHT_MODE_SCREW_VALUE = 25;
        public static final int DRONE_FLIGHT_MODE_PARABOLA_VALUE = 26;
        public static final int DRONE_FLIGHT_MODE_ASTEROID_VALUE = 27;
        public static final int DRONE_FLIGHT_MODE_CIRCLEROUND_VALUE = 28;
        public static final int DRONE_FLIGHT_MODE_DOLLYZOOM_VALUE = 29;
        public static final int DRONE_FLIGHT_MODE_TRIPOD_VALUE = 30;
        public static final int DRONE_FLIGHT_MODE_PHOTOGRAPHER_VALUE = 31;
        public static final int DRONE_FLIGHT_MODE_RECTANGLE_VALUE = 32;
        public static final int DRONE_FLIGHT_MODE_RECTANGLE_PAUSE_VALUE = 33;
        public static final int DRONE_FLIGHT_MODE_POLYGON_VALUE = 34;
        public static final int DRONE_FLIGHT_MODE_POLYGON_PAUSE_VALUE = 35;
        public static final int DRONE_FLIGHT_MODE_DELAYSHOT_VALUE = 36;
        public static final int DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE_VALUE = 37;
        public static final int DRONE_FLIGHT_MODE_OBLIQUEPHOTO_VALUE = 38;
        public static final int DRONE_FLIGHT_MODE_OBLIQUEPHOTO_PAUSE_VALUE = 39;
        public static final int DRONE_FLIGHT_MODE_PANORAMICPHOTO_VALUE = 40;
        public static final int DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING_VALUE = 41;
        public static final int DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING_VALUE = 42;
        public static final int DRONE_FLIGHT_MODE_SHOTVIDEO_FLYING_VALUE = 43;
        public static final int DRONE_FLIGHT_MODE_SHOTVIDEO_GOHOME_VALUE = 44;
        public static final int DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF_VALUE = 45;
        public static final int DRONE_FLIGHT_MODE_PORTRAIT_RETURNING_VALUE = 46;
        public static final int DRONE_FLIGHT_MODE_PORTRAIT_LOCKED_VALUE = 47;
        public static final int DRONE_FLIGHT_MODE_PORTRAIT_MOVING_VALUE = 48;
        public static final int DRONE_FLIGHT_MODE_ORBITDELAYSHOT_CALCULATING_VALUE = 49;
        public static final int DRONE_FLIGHT_MODE_ORBITDELAYSHOT_MOVING_VALUE = 50;
        public static final int DRONE_FLIGHT_MODE_TRACKCOMMON_VALUE = 200;
        public static final int DRONE_FLIGHT_MODE_TRACKPARALLEL_VALUE = 201;
        public static final int DRONE_FLIGHT_MODE_TRACKLOCKED_VALUE = 202;
        public static final int DRONE_FLIGHT_MODE_POINTFLY_INSIDE_VALUE = 203;
        public static final int DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE_VALUE = 204;
        public static final int DRONE_FLIGHT_MODE_UNKNOW_VALUE = 255;
        private static final Internal.EnumLiteMap<DRONE_FLIGHT_MODE> internalValueMap = new Internal.EnumLiteMap<DRONE_FLIGHT_MODE>() { // from class: autel.protocol.FlightControlDefine.DRONE_FLIGHT_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_FLIGHT_MODE m5701findValueByNumber(int i) {
                return DRONE_FLIGHT_MODE.forNumber(i);
            }
        };
        private static final DRONE_FLIGHT_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_FLIGHT_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_FLIGHT_MODE forNumber(int i) {
            if (i == 255) {
                return DRONE_FLIGHT_MODE_UNKNOW;
            }
            switch (i) {
                case 0:
                    return DRONE_FLIGHT_MODE_DISARM;
                case 1:
                    return DRONE_FLIGHT_MODE_LANDED;
                case 2:
                    return DRONE_FLIGHT_MODE_LANDING;
                case 3:
                    return DRONE_FLIGHT_MODE_TAKEOFF;
                case 4:
                    return DRONE_FLIGHT_MODE_ATTITUDE;
                case 5:
                    return DRONE_FLIGHT_MODE_GPS;
                case 6:
                    return DRONE_FLIGHT_MODE_IOC;
                case 7:
                    return DRONE_FLIGHT_MODE_MANUAL_GOHOME;
                case 8:
                    return DRONE_FLIGHT_MODE_LOWBATTERY_GOHOME;
                case 9:
                    return DRONE_FLIGHT_MODE_SMART_LOWBATTERY_GOHOME;
                case 10:
                    return DRONE_FLIGHT_MODE_FAIL_CONNECT_GOHOME;
                case 11:
                    return DRONE_FLIGHT_MODE_FAIL_CONNECT_HOVER;
                case 12:
                    return DRONE_FLIGHT_MODE_WAYPOINT;
                case 13:
                    return DRONE_FLIGHT_MODE_WAYPOINT_PAUSE;
                case 14:
                    return DRONE_FLIGHT_MODE_WAYPOINT_GOHOME;
                case 15:
                    return DRONE_FLIGHT_MODE_FOLLOW;
                case 16:
                    return DRONE_FLIGHT_MODE_HOTPOINT;
                case 17:
                    return DRONE_FLIGHT_MODE_FOLLOW_PAUSE;
                case 18:
                    return DRONE_FLIGHT_MODE_HOTPOINTPAUSE;
                case 19:
                    return DRONE_FLIGHT_MODE_360SHOOT;
                case 20:
                    return DRONE_FLIGHT_MODE_EPIC;
                case 21:
                    return DRONE_FLIGHT_MODE_RAISE;
                case 22:
                    return DRONE_FLIGHT_MODE_FADEAWAY;
                case 23:
                    return DRONE_FLIGHT_MODE_INTOSKY;
                case 24:
                    return DRONE_FLIGHT_MODE_BOOMERANG;
                case 25:
                    return DRONE_FLIGHT_MODE_SCREW;
                case 26:
                    return DRONE_FLIGHT_MODE_PARABOLA;
                case 27:
                    return DRONE_FLIGHT_MODE_ASTEROID;
                case 28:
                    return DRONE_FLIGHT_MODE_CIRCLEROUND;
                case 29:
                    return DRONE_FLIGHT_MODE_DOLLYZOOM;
                case 30:
                    return DRONE_FLIGHT_MODE_TRIPOD;
                case 31:
                    return DRONE_FLIGHT_MODE_PHOTOGRAPHER;
                case 32:
                    return DRONE_FLIGHT_MODE_RECTANGLE;
                case 33:
                    return DRONE_FLIGHT_MODE_RECTANGLE_PAUSE;
                case 34:
                    return DRONE_FLIGHT_MODE_POLYGON;
                case 35:
                    return DRONE_FLIGHT_MODE_POLYGON_PAUSE;
                case 36:
                    return DRONE_FLIGHT_MODE_DELAYSHOT;
                case DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE_VALUE:
                    return DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE;
                case DRONE_FLIGHT_MODE_OBLIQUEPHOTO_VALUE:
                    return DRONE_FLIGHT_MODE_OBLIQUEPHOTO;
                case DRONE_FLIGHT_MODE_OBLIQUEPHOTO_PAUSE_VALUE:
                    return DRONE_FLIGHT_MODE_OBLIQUEPHOTO_PAUSE;
                case 40:
                    return DRONE_FLIGHT_MODE_PANORAMICPHOTO;
                case DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING_VALUE:
                    return DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING;
                case DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING_VALUE:
                    return DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING;
                case DRONE_FLIGHT_MODE_SHOTVIDEO_FLYING_VALUE:
                    return DRONE_FLIGHT_MODE_SHOTVIDEO_FLYING;
                case 44:
                    return DRONE_FLIGHT_MODE_SHOTVIDEO_GOHOME;
                case DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF_VALUE:
                    return DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF;
                case DRONE_FLIGHT_MODE_PORTRAIT_RETURNING_VALUE:
                    return DRONE_FLIGHT_MODE_PORTRAIT_RETURNING;
                case DRONE_FLIGHT_MODE_PORTRAIT_LOCKED_VALUE:
                    return DRONE_FLIGHT_MODE_PORTRAIT_LOCKED;
                case 48:
                    return DRONE_FLIGHT_MODE_PORTRAIT_MOVING;
                case 49:
                    return DRONE_FLIGHT_MODE_ORBITDELAYSHOT_CALCULATING;
                case 50:
                    return DRONE_FLIGHT_MODE_ORBITDELAYSHOT_MOVING;
                default:
                    switch (i) {
                        case 200:
                            return DRONE_FLIGHT_MODE_TRACKCOMMON;
                        case 201:
                            return DRONE_FLIGHT_MODE_TRACKPARALLEL;
                        case DRONE_FLIGHT_MODE_TRACKLOCKED_VALUE:
                            return DRONE_FLIGHT_MODE_TRACKLOCKED;
                        case DRONE_FLIGHT_MODE_POINTFLY_INSIDE_VALUE:
                            return DRONE_FLIGHT_MODE_POINTFLY_INSIDE;
                        case DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE_VALUE:
                            return DRONE_FLIGHT_MODE_POINTFLY_OUTSIDE;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<DRONE_FLIGHT_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(1);
        }

        public static DRONE_FLIGHT_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_FLIGHT_MODE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_LED_STATUS.class */
    public enum DRONE_LED_STATUS implements ProtocolMessageEnum {
        DRONE_LED_STATUS_UNKNOW(0),
        DRONE_LED_STATUS_OPEN(1),
        DRONE_LED_STATUS_AUTO(2),
        DRONE_LED_STATUS_FLASH(3),
        DRONE_LED_STATUS_CLOSE(4),
        UNRECOGNIZED(-1);

        public static final int DRONE_LED_STATUS_UNKNOW_VALUE = 0;
        public static final int DRONE_LED_STATUS_OPEN_VALUE = 1;
        public static final int DRONE_LED_STATUS_AUTO_VALUE = 2;
        public static final int DRONE_LED_STATUS_FLASH_VALUE = 3;
        public static final int DRONE_LED_STATUS_CLOSE_VALUE = 4;
        private static final Internal.EnumLiteMap<DRONE_LED_STATUS> internalValueMap = new Internal.EnumLiteMap<DRONE_LED_STATUS>() { // from class: autel.protocol.FlightControlDefine.DRONE_LED_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_LED_STATUS m5703findValueByNumber(int i) {
                return DRONE_LED_STATUS.forNumber(i);
            }
        };
        private static final DRONE_LED_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_LED_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_LED_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return DRONE_LED_STATUS_UNKNOW;
                case 1:
                    return DRONE_LED_STATUS_OPEN;
                case 2:
                    return DRONE_LED_STATUS_AUTO;
                case 3:
                    return DRONE_LED_STATUS_FLASH;
                case 4:
                    return DRONE_LED_STATUS_CLOSE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DRONE_LED_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(13);
        }

        public static DRONE_LED_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_LED_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_LED_TYPE.class */
    public enum DRONE_LED_TYPE implements ProtocolMessageEnum {
        DRONE_LED_TYPE_UNKNOW(0),
        DRONE_LED_TYPE_BOTTOM(1),
        UNRECOGNIZED(-1);

        public static final int DRONE_LED_TYPE_UNKNOW_VALUE = 0;
        public static final int DRONE_LED_TYPE_BOTTOM_VALUE = 1;
        private static final Internal.EnumLiteMap<DRONE_LED_TYPE> internalValueMap = new Internal.EnumLiteMap<DRONE_LED_TYPE>() { // from class: autel.protocol.FlightControlDefine.DRONE_LED_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_LED_TYPE m5705findValueByNumber(int i) {
                return DRONE_LED_TYPE.forNumber(i);
            }
        };
        private static final DRONE_LED_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_LED_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_LED_TYPE forNumber(int i) {
            if (i == 0) {
                return DRONE_LED_TYPE_UNKNOW;
            }
            if (i != 1) {
                return null;
            }
            return DRONE_LED_TYPE_BOTTOM;
        }

        public static Internal.EnumLiteMap<DRONE_LED_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(14);
        }

        public static DRONE_LED_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_LED_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_LOST_ACTION.class */
    public enum DRONE_LOST_ACTION implements ProtocolMessageEnum {
        DRONE_LOST_ACTION_UNKNOW(0),
        DRONE_LOST_ACTION_BACK(1),
        DRONE_LOST_ACTION_HOVER(2),
        UNRECOGNIZED(-1);

        public static final int DRONE_LOST_ACTION_UNKNOW_VALUE = 0;
        public static final int DRONE_LOST_ACTION_BACK_VALUE = 1;
        public static final int DRONE_LOST_ACTION_HOVER_VALUE = 2;
        private static final Internal.EnumLiteMap<DRONE_LOST_ACTION> internalValueMap = new Internal.EnumLiteMap<DRONE_LOST_ACTION>() { // from class: autel.protocol.FlightControlDefine.DRONE_LOST_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_LOST_ACTION m5707findValueByNumber(int i) {
                return DRONE_LOST_ACTION.forNumber(i);
            }
        };
        private static final DRONE_LOST_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_LOST_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_LOST_ACTION forNumber(int i) {
            if (i == 0) {
                return DRONE_LOST_ACTION_UNKNOW;
            }
            if (i == 1) {
                return DRONE_LOST_ACTION_BACK;
            }
            if (i != 2) {
                return null;
            }
            return DRONE_LOST_ACTION_HOVER;
        }

        public static Internal.EnumLiteMap<DRONE_LOST_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(9);
        }

        public static DRONE_LOST_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_LOST_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_TYPE_ENUM.class */
    public enum DRONE_TYPE_ENUM implements ProtocolMessageEnum {
        DRONE_TYPE_XSTAR2_0(0),
        DOONE_TYPE_GEN2(1),
        DRONE_TYPE_DRAGONFISH(2),
        DOONE_TYPE_MODELC(3),
        DRONE_TYPE_MODELX_MINI(5),
        DOONE_TYPE_MODELA(6),
        DRONE_TYPE_MODELX(7),
        DOONE_TYPE_ENUM_END(8),
        UNRECOGNIZED(-1);

        public static final int DRONE_TYPE_XSTAR2_0_VALUE = 0;
        public static final int DOONE_TYPE_GEN2_VALUE = 1;
        public static final int DRONE_TYPE_DRAGONFISH_VALUE = 2;
        public static final int DOONE_TYPE_MODELC_VALUE = 3;
        public static final int DRONE_TYPE_MODELX_MINI_VALUE = 5;
        public static final int DOONE_TYPE_MODELA_VALUE = 6;
        public static final int DRONE_TYPE_MODELX_VALUE = 7;
        public static final int DOONE_TYPE_ENUM_END_VALUE = 8;
        private static final Internal.EnumLiteMap<DRONE_TYPE_ENUM> internalValueMap = new Internal.EnumLiteMap<DRONE_TYPE_ENUM>() { // from class: autel.protocol.FlightControlDefine.DRONE_TYPE_ENUM.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_TYPE_ENUM m5709findValueByNumber(int i) {
                return DRONE_TYPE_ENUM.forNumber(i);
            }
        };
        private static final DRONE_TYPE_ENUM[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_TYPE_ENUM valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_TYPE_ENUM forNumber(int i) {
            switch (i) {
                case 0:
                    return DRONE_TYPE_XSTAR2_0;
                case 1:
                    return DOONE_TYPE_GEN2;
                case 2:
                    return DRONE_TYPE_DRAGONFISH;
                case 3:
                    return DOONE_TYPE_MODELC;
                case 4:
                default:
                    return null;
                case 5:
                    return DRONE_TYPE_MODELX_MINI;
                case 6:
                    return DOONE_TYPE_MODELA;
                case 7:
                    return DRONE_TYPE_MODELX;
                case 8:
                    return DOONE_TYPE_ENUM_END;
            }
        }

        public static Internal.EnumLiteMap<DRONE_TYPE_ENUM> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(16);
        }

        public static DRONE_TYPE_ENUM valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_TYPE_ENUM(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$DRONE_WORK_MODE.class */
    public enum DRONE_WORK_MODE implements ProtocolMessageEnum {
        DRONE_WORK_MODE_MANUAL(0),
        DRONE_WORK_MODE_MISSION_FLY(1),
        DRONE_WORK_MODE_TRACK(2),
        DRONE_WORK_MODE_DELAY_SHOOT(3),
        DRONE_WORK_MODE_VISION_ORBIT(4),
        DRONE_WORK_MODE_PANORAMIC(6),
        DRONE_WORK_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int DRONE_WORK_MODE_MANUAL_VALUE = 0;
        public static final int DRONE_WORK_MODE_MISSION_FLY_VALUE = 1;
        public static final int DRONE_WORK_MODE_TRACK_VALUE = 2;
        public static final int DRONE_WORK_MODE_DELAY_SHOOT_VALUE = 3;
        public static final int DRONE_WORK_MODE_VISION_ORBIT_VALUE = 4;
        public static final int DRONE_WORK_MODE_PANORAMIC_VALUE = 6;
        public static final int DRONE_WORK_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<DRONE_WORK_MODE> internalValueMap = new Internal.EnumLiteMap<DRONE_WORK_MODE>() { // from class: autel.protocol.FlightControlDefine.DRONE_WORK_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_WORK_MODE m5711findValueByNumber(int i) {
                return DRONE_WORK_MODE.forNumber(i);
            }
        };
        private static final DRONE_WORK_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_WORK_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_WORK_MODE forNumber(int i) {
            if (i == 6) {
                return DRONE_WORK_MODE_PANORAMIC;
            }
            if (i == 255) {
                return DRONE_WORK_MODE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return DRONE_WORK_MODE_MANUAL;
                case 1:
                    return DRONE_WORK_MODE_MISSION_FLY;
                case 2:
                    return DRONE_WORK_MODE_TRACK;
                case 3:
                    return DRONE_WORK_MODE_DELAY_SHOOT;
                case 4:
                    return DRONE_WORK_MODE_VISION_ORBIT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DRONE_WORK_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(11);
        }

        public static DRONE_WORK_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_WORK_MODE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$FLIGHT_CONTROL_MAIN_MODE.class */
    public enum FLIGHT_CONTROL_MAIN_MODE implements ProtocolMessageEnum {
        FLIGHT_CONTROL_MAIN_MODE_UNKNOW(0),
        FLIGHT_CONTROL_MAIN_MODE_ATTITUDE(1),
        FLIGHT_CONTROL_MAIN_MODE_GPS(2),
        FLIGHT_CONTROL_MAIN_MODE_IOC(3),
        FLIGHT_CONTROL_MAIN_MODE_STARPOINT(4),
        UNRECOGNIZED(-1);

        public static final int FLIGHT_CONTROL_MAIN_MODE_UNKNOW_VALUE = 0;
        public static final int FLIGHT_CONTROL_MAIN_MODE_ATTITUDE_VALUE = 1;
        public static final int FLIGHT_CONTROL_MAIN_MODE_GPS_VALUE = 2;
        public static final int FLIGHT_CONTROL_MAIN_MODE_IOC_VALUE = 3;
        public static final int FLIGHT_CONTROL_MAIN_MODE_STARPOINT_VALUE = 4;
        private static final Internal.EnumLiteMap<FLIGHT_CONTROL_MAIN_MODE> internalValueMap = new Internal.EnumLiteMap<FLIGHT_CONTROL_MAIN_MODE>() { // from class: autel.protocol.FlightControlDefine.FLIGHT_CONTROL_MAIN_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public FLIGHT_CONTROL_MAIN_MODE m5713findValueByNumber(int i) {
                return FLIGHT_CONTROL_MAIN_MODE.forNumber(i);
            }
        };
        private static final FLIGHT_CONTROL_MAIN_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static FLIGHT_CONTROL_MAIN_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static FLIGHT_CONTROL_MAIN_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return FLIGHT_CONTROL_MAIN_MODE_UNKNOW;
                case 1:
                    return FLIGHT_CONTROL_MAIN_MODE_ATTITUDE;
                case 2:
                    return FLIGHT_CONTROL_MAIN_MODE_GPS;
                case 3:
                    return FLIGHT_CONTROL_MAIN_MODE_IOC;
                case 4:
                    return FLIGHT_CONTROL_MAIN_MODE_STARPOINT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FLIGHT_CONTROL_MAIN_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(0);
        }

        public static FLIGHT_CONTROL_MAIN_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        FLIGHT_CONTROL_MAIN_MODE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$FLIGHT_CONTROL_NO_FLY_STATUS.class */
    public enum FLIGHT_CONTROL_NO_FLY_STATUS implements ProtocolMessageEnum {
        FLIGHT_CONTROL_NO_FLY_STATUS_NORMAL(0),
        FLIGHT_CONTROL_NO_FLY_STATUS_APPROACH_LIMIT(1),
        FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT(2),
        FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT_MAX_HEIGHT(3),
        FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING(4),
        FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING_FLY(5),
        FLIGHT_CONTROL_NO_FLY_STATUS_UNKNOW(255),
        UNRECOGNIZED(-1);

        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_NORMAL_VALUE = 0;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_APPROACH_LIMIT_VALUE = 1;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT_VALUE = 2;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT_MAX_HEIGHT_VALUE = 3;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING_VALUE = 4;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING_FLY_VALUE = 5;
        public static final int FLIGHT_CONTROL_NO_FLY_STATUS_UNKNOW_VALUE = 255;
        private static final Internal.EnumLiteMap<FLIGHT_CONTROL_NO_FLY_STATUS> internalValueMap = new Internal.EnumLiteMap<FLIGHT_CONTROL_NO_FLY_STATUS>() { // from class: autel.protocol.FlightControlDefine.FLIGHT_CONTROL_NO_FLY_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public FLIGHT_CONTROL_NO_FLY_STATUS m5715findValueByNumber(int i) {
                return FLIGHT_CONTROL_NO_FLY_STATUS.forNumber(i);
            }
        };
        private static final FLIGHT_CONTROL_NO_FLY_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static FLIGHT_CONTROL_NO_FLY_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static FLIGHT_CONTROL_NO_FLY_STATUS forNumber(int i) {
            if (i == 255) {
                return FLIGHT_CONTROL_NO_FLY_STATUS_UNKNOW;
            }
            switch (i) {
                case 0:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_NORMAL;
                case 1:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_APPROACH_LIMIT;
                case 2:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT;
                case 3:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_REACH_LIMIT_MAX_HEIGHT;
                case 4:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING;
                case 5:
                    return FLIGHT_CONTROL_NO_FLY_STATUS_ENTERING_FLY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FLIGHT_CONTROL_NO_FLY_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(4);
        }

        public static FLIGHT_CONTROL_NO_FLY_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        FLIGHT_CONTROL_NO_FLY_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$GEAR_LEVEL.class */
    public enum GEAR_LEVEL implements ProtocolMessageEnum {
        GEAR_LEVEL_UNKNOW(0),
        GEAR_LEVEL_SMOOTH(1),
        GEAR_LEVEL_NORMAL(2),
        GEAR_LEVEL_SPORT(3),
        UNRECOGNIZED(-1);

        public static final int GEAR_LEVEL_UNKNOW_VALUE = 0;
        public static final int GEAR_LEVEL_SMOOTH_VALUE = 1;
        public static final int GEAR_LEVEL_NORMAL_VALUE = 2;
        public static final int GEAR_LEVEL_SPORT_VALUE = 3;
        private static final Internal.EnumLiteMap<GEAR_LEVEL> internalValueMap = new Internal.EnumLiteMap<GEAR_LEVEL>() { // from class: autel.protocol.FlightControlDefine.GEAR_LEVEL.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GEAR_LEVEL m5717findValueByNumber(int i) {
                return GEAR_LEVEL.forNumber(i);
            }
        };
        private static final GEAR_LEVEL[] VALUES = values();
        private final int value;

        @Deprecated
        public static GEAR_LEVEL valueOf(int i) {
            return forNumber(i);
        }

        public static GEAR_LEVEL forNumber(int i) {
            switch (i) {
                case 0:
                    return GEAR_LEVEL_UNKNOW;
                case 1:
                    return GEAR_LEVEL_SMOOTH;
                case 2:
                    return GEAR_LEVEL_NORMAL;
                case 3:
                    return GEAR_LEVEL_SPORT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<GEAR_LEVEL> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(10);
        }

        public static GEAR_LEVEL valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        GEAR_LEVEL(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$GPS_LEVEL.class */
    public enum GPS_LEVEL implements ProtocolMessageEnum {
        GPS_LEVEL0(0),
        GPS_LEVEL1(1),
        GPS_LEVEL2(2),
        GPS_LEVEL3(3),
        GPS_LEVEL4(4),
        GPS_LEVEL5(5),
        GPS_LEVELNONE(6),
        UNRECOGNIZED(-1);

        public static final int GPS_LEVEL0_VALUE = 0;
        public static final int GPS_LEVEL1_VALUE = 1;
        public static final int GPS_LEVEL2_VALUE = 2;
        public static final int GPS_LEVEL3_VALUE = 3;
        public static final int GPS_LEVEL4_VALUE = 4;
        public static final int GPS_LEVEL5_VALUE = 5;
        public static final int GPS_LEVELNONE_VALUE = 6;
        private static final Internal.EnumLiteMap<GPS_LEVEL> internalValueMap = new Internal.EnumLiteMap<GPS_LEVEL>() { // from class: autel.protocol.FlightControlDefine.GPS_LEVEL.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GPS_LEVEL m5719findValueByNumber(int i) {
                return GPS_LEVEL.forNumber(i);
            }
        };
        private static final GPS_LEVEL[] VALUES = values();
        private final int value;

        @Deprecated
        public static GPS_LEVEL valueOf(int i) {
            return forNumber(i);
        }

        public static GPS_LEVEL forNumber(int i) {
            switch (i) {
                case 0:
                    return GPS_LEVEL0;
                case 1:
                    return GPS_LEVEL1;
                case 2:
                    return GPS_LEVEL2;
                case 3:
                    return GPS_LEVEL3;
                case 4:
                    return GPS_LEVEL4;
                case 5:
                    return GPS_LEVEL5;
                case 6:
                    return GPS_LEVELNONE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<GPS_LEVEL> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(6);
        }

        public static GPS_LEVEL valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        GPS_LEVEL(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$IMU_CALIBRATOION_WARNING.class */
    public enum IMU_CALIBRATOION_WARNING implements ProtocolMessageEnum {
        IMU_CALIBRATOION_WARNING_NONE(0),
        IMU_CALIBRATOION_WARNING_BEGIN(1),
        IMU_CALIBRATOION_WARNING_CALCULATING(2),
        IMU_CALIBRATOION_WARNING_SAKING(3),
        IMU_CALIBRATOION_WARNING_WRONGDIRECTION(4),
        UNRECOGNIZED(-1);

        public static final int IMU_CALIBRATOION_WARNING_NONE_VALUE = 0;
        public static final int IMU_CALIBRATOION_WARNING_BEGIN_VALUE = 1;
        public static final int IMU_CALIBRATOION_WARNING_CALCULATING_VALUE = 2;
        public static final int IMU_CALIBRATOION_WARNING_SAKING_VALUE = 3;
        public static final int IMU_CALIBRATOION_WARNING_WRONGDIRECTION_VALUE = 4;
        private static final Internal.EnumLiteMap<IMU_CALIBRATOION_WARNING> internalValueMap = new Internal.EnumLiteMap<IMU_CALIBRATOION_WARNING>() { // from class: autel.protocol.FlightControlDefine.IMU_CALIBRATOION_WARNING.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public IMU_CALIBRATOION_WARNING m5721findValueByNumber(int i) {
                return IMU_CALIBRATOION_WARNING.forNumber(i);
            }
        };
        private static final IMU_CALIBRATOION_WARNING[] VALUES = values();
        private final int value;

        @Deprecated
        public static IMU_CALIBRATOION_WARNING valueOf(int i) {
            return forNumber(i);
        }

        public static IMU_CALIBRATOION_WARNING forNumber(int i) {
            switch (i) {
                case 0:
                    return IMU_CALIBRATOION_WARNING_NONE;
                case 1:
                    return IMU_CALIBRATOION_WARNING_BEGIN;
                case 2:
                    return IMU_CALIBRATOION_WARNING_CALCULATING;
                case 3:
                    return IMU_CALIBRATOION_WARNING_SAKING;
                case 4:
                    return IMU_CALIBRATOION_WARNING_WRONGDIRECTION;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<IMU_CALIBRATOION_WARNING> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(3);
        }

        public static IMU_CALIBRATOION_WARNING valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        IMU_CALIBRATOION_WARNING(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$LOCATION_TYPE.class */
    public enum LOCATION_TYPE implements ProtocolMessageEnum {
        UNKNOWN_LOCATION_TYPE(0),
        TAKE_OFF_LOCATION(1),
        RC_LOCATION(2),
        DRONE_CURRENT_LOCATION(3),
        STANDBY_LOCATION(4),
        UNRECOGNIZED(-1);

        public static final int UNKNOWN_LOCATION_TYPE_VALUE = 0;
        public static final int TAKE_OFF_LOCATION_VALUE = 1;
        public static final int RC_LOCATION_VALUE = 2;
        public static final int DRONE_CURRENT_LOCATION_VALUE = 3;
        public static final int STANDBY_LOCATION_VALUE = 4;
        private static final Internal.EnumLiteMap<LOCATION_TYPE> internalValueMap = new Internal.EnumLiteMap<LOCATION_TYPE>() { // from class: autel.protocol.FlightControlDefine.LOCATION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public LOCATION_TYPE m5723findValueByNumber(int i) {
                return LOCATION_TYPE.forNumber(i);
            }
        };
        private static final LOCATION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static LOCATION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static LOCATION_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_LOCATION_TYPE;
                case 1:
                    return TAKE_OFF_LOCATION;
                case 2:
                    return RC_LOCATION;
                case 3:
                    return DRONE_CURRENT_LOCATION;
                case 4:
                    return STANDBY_LOCATION;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<LOCATION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(17);
        }

        public static LOCATION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LOCATION_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$RTK_COORDINATE.class */
    public enum RTK_COORDINATE implements ProtocolMessageEnum {
        RTK_COORDINATE_WGS84(0),
        RTK_COORDINATE_STATION(1),
        UNRECOGNIZED(-1);

        public static final int RTK_COORDINATE_WGS84_VALUE = 0;
        public static final int RTK_COORDINATE_STATION_VALUE = 1;
        private static final Internal.EnumLiteMap<RTK_COORDINATE> internalValueMap = new Internal.EnumLiteMap<RTK_COORDINATE>() { // from class: autel.protocol.FlightControlDefine.RTK_COORDINATE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RTK_COORDINATE m5725findValueByNumber(int i) {
                return RTK_COORDINATE.forNumber(i);
            }
        };
        private static final RTK_COORDINATE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RTK_COORDINATE valueOf(int i) {
            return forNumber(i);
        }

        public static RTK_COORDINATE forNumber(int i) {
            if (i == 0) {
                return RTK_COORDINATE_WGS84;
            }
            if (i != 1) {
                return null;
            }
            return RTK_COORDINATE_STATION;
        }

        public static Internal.EnumLiteMap<RTK_COORDINATE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(8);
        }

        public static RTK_COORDINATE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RTK_COORDINATE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$RTK_POSITION_TYPE.class */
    public enum RTK_POSITION_TYPE implements ProtocolMessageEnum {
        UNKNOWN_POSITION(0),
        POSITION_LOCATION(1),
        UNSUPPORT(2),
        DOPPLER(8),
        SINGLE_POINT(16),
        PSEUDORANGE(17),
        SBAS(18),
        L1_FLOAT(32),
        IONOSPHERIC_FLOAT(33),
        NARROW_FLOAT(34),
        L1_LOCATION(48),
        WIDE_LANE_LOCATION(49),
        NARROW_LOCATION(50),
        INERTIAL_NAVIGATION(52),
        INERTIAL_SINGLE(53),
        INERTIAL_PSEUDORANGE(54),
        INERTIAL_CARRIER_FLOAT(55),
        INERTIAL_CARRIER(56),
        UNRECOGNIZED(-1);

        public static final int UNKNOWN_POSITION_VALUE = 0;
        public static final int POSITION_LOCATION_VALUE = 1;
        public static final int UNSUPPORT_VALUE = 2;
        public static final int DOPPLER_VALUE = 8;
        public static final int SINGLE_POINT_VALUE = 16;
        public static final int PSEUDORANGE_VALUE = 17;
        public static final int SBAS_VALUE = 18;
        public static final int L1_FLOAT_VALUE = 32;
        public static final int IONOSPHERIC_FLOAT_VALUE = 33;
        public static final int NARROW_FLOAT_VALUE = 34;
        public static final int L1_LOCATION_VALUE = 48;
        public static final int WIDE_LANE_LOCATION_VALUE = 49;
        public static final int NARROW_LOCATION_VALUE = 50;
        public static final int INERTIAL_NAVIGATION_VALUE = 52;
        public static final int INERTIAL_SINGLE_VALUE = 53;
        public static final int INERTIAL_PSEUDORANGE_VALUE = 54;
        public static final int INERTIAL_CARRIER_FLOAT_VALUE = 55;
        public static final int INERTIAL_CARRIER_VALUE = 56;
        private static final Internal.EnumLiteMap<RTK_POSITION_TYPE> internalValueMap = new Internal.EnumLiteMap<RTK_POSITION_TYPE>() { // from class: autel.protocol.FlightControlDefine.RTK_POSITION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RTK_POSITION_TYPE m5727findValueByNumber(int i) {
                return RTK_POSITION_TYPE.forNumber(i);
            }
        };
        private static final RTK_POSITION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RTK_POSITION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RTK_POSITION_TYPE forNumber(int i) {
            if (i == 0) {
                return UNKNOWN_POSITION;
            }
            if (i == 1) {
                return POSITION_LOCATION;
            }
            if (i == 2) {
                return UNSUPPORT;
            }
            if (i == 8) {
                return DOPPLER;
            }
            switch (i) {
                case 16:
                    return SINGLE_POINT;
                case 17:
                    return PSEUDORANGE;
                case 18:
                    return SBAS;
                default:
                    switch (i) {
                        case 32:
                            return L1_FLOAT;
                        case 33:
                            return IONOSPHERIC_FLOAT;
                        case 34:
                            return NARROW_FLOAT;
                        default:
                            switch (i) {
                                case 48:
                                    return L1_LOCATION;
                                case 49:
                                    return WIDE_LANE_LOCATION;
                                case 50:
                                    return NARROW_LOCATION;
                                default:
                                    switch (i) {
                                        case INERTIAL_NAVIGATION_VALUE:
                                            return INERTIAL_NAVIGATION;
                                        case INERTIAL_SINGLE_VALUE:
                                            return INERTIAL_SINGLE;
                                        case INERTIAL_PSEUDORANGE_VALUE:
                                            return INERTIAL_PSEUDORANGE;
                                        case INERTIAL_CARRIER_FLOAT_VALUE:
                                            return INERTIAL_CARRIER_FLOAT;
                                        case INERTIAL_CARRIER_VALUE:
                                            return INERTIAL_CARRIER;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        public static Internal.EnumLiteMap<RTK_POSITION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(18);
        }

        public static RTK_POSITION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RTK_POSITION_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$RTK_SIGNAL_TYPE.class */
    public enum RTK_SIGNAL_TYPE implements ProtocolMessageEnum {
        RTK_SIGNAL_TYPE_NONE(0),
        RTK_SIGNAL_TYPE_STATION(1),
        RTK_SIGNAL_TYPE_NET(2),
        RTK_SIGNAL_TYPE_CUSTOM(3),
        UNRECOGNIZED(-1);

        public static final int RTK_SIGNAL_TYPE_NONE_VALUE = 0;
        public static final int RTK_SIGNAL_TYPE_STATION_VALUE = 1;
        public static final int RTK_SIGNAL_TYPE_NET_VALUE = 2;
        public static final int RTK_SIGNAL_TYPE_CUSTOM_VALUE = 3;
        private static final Internal.EnumLiteMap<RTK_SIGNAL_TYPE> internalValueMap = new Internal.EnumLiteMap<RTK_SIGNAL_TYPE>() { // from class: autel.protocol.FlightControlDefine.RTK_SIGNAL_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RTK_SIGNAL_TYPE m5729findValueByNumber(int i) {
                return RTK_SIGNAL_TYPE.forNumber(i);
            }
        };
        private static final RTK_SIGNAL_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RTK_SIGNAL_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RTK_SIGNAL_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return RTK_SIGNAL_TYPE_NONE;
                case 1:
                    return RTK_SIGNAL_TYPE_STATION;
                case 2:
                    return RTK_SIGNAL_TYPE_NET;
                case 3:
                    return RTK_SIGNAL_TYPE_CUSTOM;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RTK_SIGNAL_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(7);
        }

        public static RTK_SIGNAL_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RTK_SIGNAL_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$RTK_SOLUTION_TYPE.class */
    public enum RTK_SOLUTION_TYPE implements ProtocolMessageEnum {
        SOL_COMPUTE(0),
        INSUFFICIENT_OBS(1),
        NO_CONVERGENCE(2),
        COV_TRACE(3),
        UNRECOGNIZED(-1);

        public static final int SOL_COMPUTE_VALUE = 0;
        public static final int INSUFFICIENT_OBS_VALUE = 1;
        public static final int NO_CONVERGENCE_VALUE = 2;
        public static final int COV_TRACE_VALUE = 3;
        private static final Internal.EnumLiteMap<RTK_SOLUTION_TYPE> internalValueMap = new Internal.EnumLiteMap<RTK_SOLUTION_TYPE>() { // from class: autel.protocol.FlightControlDefine.RTK_SOLUTION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RTK_SOLUTION_TYPE m5731findValueByNumber(int i) {
                return RTK_SOLUTION_TYPE.forNumber(i);
            }
        };
        private static final RTK_SOLUTION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RTK_SOLUTION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RTK_SOLUTION_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return SOL_COMPUTE;
                case 1:
                    return INSUFFICIENT_OBS;
                case 2:
                    return NO_CONVERGENCE;
                case 3:
                    return COV_TRACE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RTK_SOLUTION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(19);
        }

        public static RTK_SOLUTION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RTK_SOLUTION_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$SMART_MODE.class */
    public enum SMART_MODE implements ProtocolMessageEnum {
        SMART_MODE_UNKNOWN(0),
        SMART_MODE_WAYPOINT(1),
        SMART_MODE_RECTANGLE(2),
        SMART_MODE_POLYGON(3),
        SMART_MODE_PTHOTOGRAPHY(4),
        SMART_MODE_VEDIO(5),
        SMART_MODE_KEYFRAME(6),
        SMART_MODE_DELAYSURR(7),
        SMART_MODE_NORMAL_ORBIT(8),
        SMART_MODE_PANORAMA(9),
        SMART_MODE_RETURN(10),
        SMART_MODE_SPIRAL(11),
        SMART_MODE_SUPERCLEAR_MAT(12),
        SMART_MODE_TRACK(13),
        SMART_MODE_LAND(14),
        SMART_MODE_TAKEOFF(15),
        SMART_MODE_INTERESTPOINT(16),
        SMART_MODE_INFRARED_TRACK(17),
        SMART_MODE_AIR_STRIP(18),
        SMART_MODE_POLYGONAL_IMITATION(19),
        SMART_MODE_MONOMER_SURROUND(20),
        SMART_MODE_LAND_MANUAL(21),
        SMART_MODE_PANORAMIC_INTELLIGENT_DETECT(22),
        SMART_MODE_SECURITY_INTELLIGENT_DETECT(23),
        SMART_MODE_MANUAL_SMOOTH(24),
        SMART_MODE_MANUAL_NORMAL(25),
        SMART_MODE_SEMI_AUTO(26),
        SMART_MODE_GPS_ESCAPE(27),
        UNRECOGNIZED(-1);

        public static final int SMART_MODE_UNKNOWN_VALUE = 0;
        public static final int SMART_MODE_WAYPOINT_VALUE = 1;
        public static final int SMART_MODE_RECTANGLE_VALUE = 2;
        public static final int SMART_MODE_POLYGON_VALUE = 3;
        public static final int SMART_MODE_PTHOTOGRAPHY_VALUE = 4;
        public static final int SMART_MODE_VEDIO_VALUE = 5;
        public static final int SMART_MODE_KEYFRAME_VALUE = 6;
        public static final int SMART_MODE_DELAYSURR_VALUE = 7;
        public static final int SMART_MODE_NORMAL_ORBIT_VALUE = 8;
        public static final int SMART_MODE_PANORAMA_VALUE = 9;
        public static final int SMART_MODE_RETURN_VALUE = 10;
        public static final int SMART_MODE_SPIRAL_VALUE = 11;
        public static final int SMART_MODE_SUPERCLEAR_MAT_VALUE = 12;
        public static final int SMART_MODE_TRACK_VALUE = 13;
        public static final int SMART_MODE_LAND_VALUE = 14;
        public static final int SMART_MODE_TAKEOFF_VALUE = 15;
        public static final int SMART_MODE_INTERESTPOINT_VALUE = 16;
        public static final int SMART_MODE_INFRARED_TRACK_VALUE = 17;
        public static final int SMART_MODE_AIR_STRIP_VALUE = 18;
        public static final int SMART_MODE_POLYGONAL_IMITATION_VALUE = 19;
        public static final int SMART_MODE_MONOMER_SURROUND_VALUE = 20;
        public static final int SMART_MODE_LAND_MANUAL_VALUE = 21;
        public static final int SMART_MODE_PANORAMIC_INTELLIGENT_DETECT_VALUE = 22;
        public static final int SMART_MODE_SECURITY_INTELLIGENT_DETECT_VALUE = 23;
        public static final int SMART_MODE_MANUAL_SMOOTH_VALUE = 24;
        public static final int SMART_MODE_MANUAL_NORMAL_VALUE = 25;
        public static final int SMART_MODE_SEMI_AUTO_VALUE = 26;
        public static final int SMART_MODE_GPS_ESCAPE_VALUE = 27;
        private static final Internal.EnumLiteMap<SMART_MODE> internalValueMap = new Internal.EnumLiteMap<SMART_MODE>() { // from class: autel.protocol.FlightControlDefine.SMART_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SMART_MODE m5733findValueByNumber(int i) {
                return SMART_MODE.forNumber(i);
            }
        };
        private static final SMART_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static SMART_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static SMART_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return SMART_MODE_UNKNOWN;
                case 1:
                    return SMART_MODE_WAYPOINT;
                case 2:
                    return SMART_MODE_RECTANGLE;
                case 3:
                    return SMART_MODE_POLYGON;
                case 4:
                    return SMART_MODE_PTHOTOGRAPHY;
                case 5:
                    return SMART_MODE_VEDIO;
                case 6:
                    return SMART_MODE_KEYFRAME;
                case 7:
                    return SMART_MODE_DELAYSURR;
                case 8:
                    return SMART_MODE_NORMAL_ORBIT;
                case 9:
                    return SMART_MODE_PANORAMA;
                case 10:
                    return SMART_MODE_RETURN;
                case 11:
                    return SMART_MODE_SPIRAL;
                case 12:
                    return SMART_MODE_SUPERCLEAR_MAT;
                case 13:
                    return SMART_MODE_TRACK;
                case 14:
                    return SMART_MODE_LAND;
                case 15:
                    return SMART_MODE_TAKEOFF;
                case 16:
                    return SMART_MODE_INTERESTPOINT;
                case 17:
                    return SMART_MODE_INFRARED_TRACK;
                case 18:
                    return SMART_MODE_AIR_STRIP;
                case 19:
                    return SMART_MODE_POLYGONAL_IMITATION;
                case 20:
                    return SMART_MODE_MONOMER_SURROUND;
                case 21:
                    return SMART_MODE_LAND_MANUAL;
                case 22:
                    return SMART_MODE_PANORAMIC_INTELLIGENT_DETECT;
                case 23:
                    return SMART_MODE_SECURITY_INTELLIGENT_DETECT;
                case 24:
                    return SMART_MODE_MANUAL_SMOOTH;
                case 25:
                    return SMART_MODE_MANUAL_NORMAL;
                case 26:
                    return SMART_MODE_SEMI_AUTO;
                case 27:
                    return SMART_MODE_GPS_ESCAPE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SMART_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(15);
        }

        public static SMART_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SMART_MODE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlDefine$VIRTUAL_STICK_MODE.class */
    public enum VIRTUAL_STICK_MODE implements ProtocolMessageEnum {
        VIRTUAL_STICK_MODE_NONE(0),
        VIRTUAL_STICK_MODE_ALL(1),
        VIRTUAL_STICK_MODE_YAW(2),
        UNRECOGNIZED(-1);

        public static final int VIRTUAL_STICK_MODE_NONE_VALUE = 0;
        public static final int VIRTUAL_STICK_MODE_ALL_VALUE = 1;
        public static final int VIRTUAL_STICK_MODE_YAW_VALUE = 2;
        private static final Internal.EnumLiteMap<VIRTUAL_STICK_MODE> internalValueMap = new Internal.EnumLiteMap<VIRTUAL_STICK_MODE>() { // from class: autel.protocol.FlightControlDefine.VIRTUAL_STICK_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public VIRTUAL_STICK_MODE m5735findValueByNumber(int i) {
                return VIRTUAL_STICK_MODE.forNumber(i);
            }
        };
        private static final VIRTUAL_STICK_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static VIRTUAL_STICK_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static VIRTUAL_STICK_MODE forNumber(int i) {
            if (i == 0) {
                return VIRTUAL_STICK_MODE_NONE;
            }
            if (i == 1) {
                return VIRTUAL_STICK_MODE_ALL;
            }
            if (i != 2) {
                return null;
            }
            return VIRTUAL_STICK_MODE_YAW;
        }

        public static Internal.EnumLiteMap<VIRTUAL_STICK_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) d0.a(2);
        }

        public static VIRTUAL_STICK_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        VIRTUAL_STICK_MODE(int i) {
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

    private FlightControlDefine() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }
}
