package autel.protocol;

import com.autel.base.proguard.b;
import com.autel.drone.sdk.http.Headers;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.Any;
import com.google.protobuf.AnyOrBuilder;
import com.google.protobuf.AnyProto;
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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel.class */
public final class DroneBaseParamModel {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneParamsRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneParamsRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneParamResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneParamResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneParamMessageRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneParamMessageRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneParamMessageResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneParamMessageResponse_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019DroneBaseParamModel.proto\u0012\u000eautel.protocol\u001a\u0019google/protobuf/any.proto\"\u0098\u0001\n\u0012DroneParamsRequest\u0012\u0014\n\fcomponent_id\u0018\u0001 \u0001(\r\u0012\u0010\n\bparam_id\u0018\u0002 \u0001(\r\u00126\n\nparam_type\u0018\u0003 \u0001(\u000e2\".autel.protocol.DroneParameterType\u0012\"\n\u0004data\u0018\u0004 \u0001(\u000b2\u0014.google.protobuf.Any\"w\n\u0012DroneParamResponse\u0012\u0015\n\rresponse_code\u0018\u0001 \u0001(\r\u0012\u0014\n\fcomponent_id\u0018\u0002 \u0001(\r\u0012\u0010\n\bparam_id\u0018\u0003 \u0001(\r\u0012\"\n\u0004data\u0018\u0004 \u0001(\u000b2\u0014.google.protobuf.Any\"g\n\u0018DroneParamMessageRequest\u00127\n\u000bparams_list\u0018\u0001 \u0003(\u000b2\".autel.protocol.DroneParamsRequest\u0012\u0012\n\ntime_stamp\u0018\u0002 \u0001(\u0003\"T\n\u0019DroneParamMessageResponse\u00127\n\u000bparams_list\u0018\u0001 \u0003(\u000b2\".autel.protocol.DroneParamResponse*µ\u0001\n\u0012DroneParameterType\u0012\n\n\u0006UNKOWN\u0010��\u0012\t\n\u0005UINT8\u0010\u0001\u0012\b\n\u0004INT8\u0010\u0002\u0012\n\n\u0006UINT16\u0010\u0003\u0012\t\n\u0005INT16\u0010\u0004\u0012\n\n\u0006UINT32\u0010\u0005\u0012\t\n\u0005INT32\u0010\u0006\u0012\n\n\u0006UINT64\u0010\u0007\u0012\t\n\u0005INT64\u0010\b\u0012\t\n\u0005FLOAT\u0010\t\u0012\n\n\u0006DOUBLE\u0010\n\u0012\b\n\u0004BOOL\u0010\u000b\u0012\n\n\u0006STRING\u0010\f\u0012\f\n\bANY_DATA\u0010\r*ú\u0001\n\u0010E_DRONE_GPS_MODE\u0012\u0014\n\u0010GPS_MODE_UNKNOWN\u0010��\u0012\u0010\n\fGPS_MODE_BDS\u0010\u0001\u0012\u0010\n\fGPS_MODE_GPS\u0010\u0002\u0012\u0014\n\u0010GPS_MODE_BDS_GPS\u0010\u0003\u0012\u0014\n\u0010GPS_MODE_BDS_GLO\u0010\u0005\u0012\u0014\n\u0010GPS_MODE_GPS_GAL\u0010\n\u0012\u0018\n\u0014GPS_MODE_BDS_GPS_GLO\u0010\u0007\u0012\u0018\n\u0014GPS_MODE_BDS_GPS_GAL\u0010\u000b\u0012\u0018\n\u0014GPS_MODE_GPS_GLO_GAL\u0010\u000e\u0012\u001c\n\u0018GPS_MODE_BDS_GPS_GAL_GLO\u0010\u000f*æ5\n\rParameterType\u0012\u0019\n\u0015PARAMETER_TYPE_UNKNOW\u0010��\u0012\u0016\n\u0012FCS_MAX_RADIUS_MSG\u0010\u001c\u0012\u0016\n\u0012FCS_MAX_HEIGHT_MSG\u0010\u001b\u0012\u001e\n\u0019FCS_MAX_DESCENT_SPEED_MSG\u0010\u0094\u0001\u0012\u001c\n\u0018FCS_MAX_ASCENT_SPEED_MSG\u0010\u0001\u0012\u0016\n\u0012FCS_BEGIN_MODE_MSG\u0010\u0019\u0012 \n\u001cFCS_MAX_HORIZONTAL_SPEED_MSG\u0010\"\u0012\u0015\n\u0011FCS_ATTI_MODE_MSG\u0010\u001a\u0012!\n\u001dFCS_YAW_ANGLE_SENSITIVITY_MSG\u0010\u0016\u0012\u001d\n\u0019FCS_PITCH_SENSITIVITY_MSG\u0010\u0015\u0012\u001c\n\u0018FCS_ROLL_SENSITIVITY_MSG\u0010\u0014\u0012\u001e\n\u001aFCS_THRUST_SENSITIVITY_MSG\u0010\u0013\u0012 \n\u001cFCS_ATTITUDE_SENSITIVITY_MSG\u0010\u0012\u0012\u001d\n\u0019FCS_BRAKE_SENSITIVITY_MSG\u0010\u0011\u0012 \n\u001cFCS_YAW_TRIP_SENSITIVITY_MSG\u0010\u0010\u0012\u001f\n\u001bFCS_RTK_LOCATION_ENABLE_MSG\u0010\t\u0012\u001b\n\u0017FCS_RTK_SIGNAl_TYPE_MSG\u0010\b\u0012!\n\u001dFCS_RTK_COORDINATE_SYSTEM_MSG\u0010\u0007\u0012\u001f\n\u001bFCS_AIRCRAFT_ACTIVATION_MSG\u0010\u0006\u0012\u001d\n\u0018FCS_COORDINATED_TURN_MSG\u0010\u0093\u0001\u0012\u0017\n\u0012FCS_GEAR_LEVEL_MSG\u0010\u0091\u0001\u0012\u001b\n\u0016FCS_RC_LOST_ACTION_MSG\u0010\u0092\u0001\u0012\"\n\u001eFCS_VISION_LOCATION_STATUS_MSG\u0010\r\u0012\u001b\n\u0016FCS_BUZZING_STATUS_MSG\u0010¬\u0002\u0012\u001f\n\u001aFCS_SILENT_MODE_STATUS_MSG\u0010¥\u0001\u0012!\n\u001cFCS_SMOOTH_GIMBAL_PITCH_RATE\u0010\u009f\u0001\u0012!\n\u001cFCS_NORMAL_GIMBAL_PITCH_RATE\u0010 \u0001\u0012 \n\u001bFCS_SPORT_GIMBAL_PITCH_RATE\u0010¡\u0001\u0012\u001f\n\u001aFCS_SMOOTH_GIMBAL_YAW_RATE\u0010¢\u0001\u0012\u001f\n\u001aFCS_NORMAL_GIMBAL_YAW_RATE\u0010£\u0001\u0012\u001e\n\u0019FCS_SPORT_GIMBAL_YAW_RATE\u0010¤\u0001\u0012\u0015\n\u0010FCS_EN_SUPER_CAP\u0010§\u0001\u0012\u0014\n\u000fFCS_EN_GPS_MODE\u0010¨\u0001\u0012\u0018\n\u0013FCS_SWITCH_GPS_MODE\u0010©\u0001\u0012\"\n\u001dCAMERA_DEVICE_INFORMATION_MSG\u0010\u0081 \u0012\u001c\n\u0017CAMERA_STORAGE_TYPE_MSG\u0010\u0082 \u0012\u0019\n\u0014CAMERA_SD_STATUS_MSG\u0010\u0083 \u0012\u001a\n\u0015CAMERA_MMC_STATUS_MSG\u0010\u0084 \u0012&\n!CAMERA_VIDEO_ENCODER_CONFIGON_MSG\u0010\u0085 \u0012%\n CAMERA_VIDEO_SOURCE_CONFIGON_MSG\u0010\u0086 \u0012\u001d\n\u0018CAMERA_EXPOSURE_MODE_MSG\u0010\u0087 \u0012\u0019\n\u0014CAMERA_WORK_MODE_MSG\u0010\u0088 \u0012\u001c\n\u0017CAMERA_DISPLAY_MODE_MSG\u0010\u0089 \u0012#\n\u001eCAMERA_TAKE_PHOTO_SETTINGS_MSG\u0010\u008a \u0012\u001f\n\u001aCAMERA_RECORD_SETTINGS_MSG\u0010\u008b \u0012\u001e\n\u0019CAMERA_LOCATION_METER_MSG\u0010\u008c \u0012\u001b\n\u0016CAMERA_IMAGE_STYLE_MSG\u0010\u008d \u0012\u001d\n\u0018CAMERA_WHITE_BALANCE_MSG\u0010\u008e \u0012\u001b\n\u0016CAMERA_IMAGE_COLOR_MSG\u0010\u008f \u0012\u001e\n\u0019CAMERA_IMAGE_EXPOSURE_MSG\u0010\u0090 \u0012\u0019\n\u0014CAMERA_IMAGE_ISO_MSG\u0010\u0091 \u0012\u0016\n\u0011CAMERA_AELOCK_MSG\u0010\u0092 \u0012\u001d\n\u0018CAMERA_SHUTTER_SPEED_MSG\u0010\u0093 \u0012\u001c\n\u0017CAMERA_SHUTTER_MODE_MSG\u0010\u0094 \u0012\u0016\n\u0011CAMERA_FOCUS_MODE\u0010\u0095 \u0012\u0014\n\u000fCAMERA_IRIS_MSG\u0010\u0096 \u0012\u0018\n\u0013CAMERA_APERTURE_MSG\u0010\u0097 \u0012\u001b\n\u0016CAMERA_ZOOM_FACTOR_MSG\u0010\u0098 \u0012\u0017\n\u0012CAMERA_PATTERN_MSG\u0010\u0099 \u0012\u0013\n\u000eCAMERA_PIV_MSG\u0010\u009a \u0012\u0013\n\u000eCAMERA_HDR_MSG\u0010\u009b \u0012\u0016\n\u0011CAMERA_DEHAZE_MSG\u0010\u009c \u0012\u0013\n\u000eCAMERA_ROI_MSG\u0010\u009d \u0012\u0018\n\u0013CAMERA_ISO_MODE_MSG\u0010\u009e \u0012\u001d\n\u0018CAMERA_RECORD_PACKET_MSG\u0010\u009f \u0012\u001a\n\u0015CAMERA_WATER_MARK_MSG\u0010  \u0012\u0018\n\u0013CAMERA_IR_COLOR_MSG\u0010¡ \u0012\u001d\n\u0018CAMERA_IR_IMAGE_MODE_MSG\u0010¢ \u0012\u001a\n\u0015CAMERA_IR_ENHANCE_MSG\u0010£ \u0012\u0015\n\u0010CAMERA_IR_NR_MSG\u0010¤ \u0012\u0017\n\u0012CAMERA_IR_GAIN_MSG\u0010¥ \u0012\u001c\n\u0017CAMERA_IR_ISO_THERM_MSG\u0010¦ \u0012\u001c\n\u0017CAMERA_IR_TEMP_ATTR_MSG\u0010§ \u0012\u001d\n\u0018CAMERA_IR_TEMP_ALARM_MSG\u0010¨ \u0012\u001c\n\u0017CAMERA_IR_TEMP_EMIT_MSG\u0010© \u0012\u001f\n\u001aCAMERA_TAKE_PHOTO_MODE_MSG\u0010ª \u0012\u0019\n\u0014CAMERA_PHOTO_RES_MSG\u0010« \u0012\u0019\n\u0014CAMERA_VIDEO_RES_MSG\u0010¬ \u0012\u001d\n\u0018CAMERA_PHOTO_FILE_FORMAT\u0010\u00ad \u0012 \n\u001bCAMERA_TAKE_PHOTO_AEB_COUNT\u0010® \u0012!\n\u001cCAMERA_TAKE_PHOTO_BUST_COUNT\u0010¯ \u0012!\n\u001cCAMERA_TAKE_PHOTO_TIME_LAPSE\u0010° \u0012\u001e\n\u0019CAMERA_RECORD_FILE_FORMAT\u0010± \u0012 \n\u001bCAMERA_RECORD_ENCODE_FORMAT\u0010² \u0012\u0018\n\u0013CAMERA_SUBTITLE_KEY\u0010³ \u0012\u001e\n\u0019CAMERA_GET_BASE_PARAM_MSG\u0010´ \u0012\u001b\n\u0016CAMERA_ANTIFLICKER_MSG\u0010µ \u0012\"\n\u001dCAMERA_TURN_OFF_ARM_LIGHT_MSG\u0010¶ \u0012$\n\u001fCAMERA_PICTURE_STORAGE_TYPE_MSG\u0010· \u0012\"\n\u001dCAMERA_VIDEO_STORAGE_TYPE_MSG\u0010¸ \u0012\u001c\n\u0017CAMERA_LINK_ZOOM_SWITCH\u0010¹ \u0012\u001b\n\u0016CAMERA_SMOOTH_ZOOM_MSG\u0010º \u0012\u0019\n\u0014CAMERA_AF_METER_MODE\u0010» \u0012\u001b\n\u0016CAMERA_FOCUS_SPOT_AREA\u0010¼ \u0012\u001e\n\u0019CAMERA_MF_OBJECT_DISTANCE\u0010½ \u0012\"\n\u001dCAMERA_AF_ASSIST_FOCUS_ENABLE\u0010¾ \u0012\"\n\u001dCAMERA_MF_ASSIST_FOCUS_ENABLE\u0010¿ \u0012\u001b\n\u0016CAMERA_VISUAL_TRANSFER\u0010À \u0012\u001d\n\u0018CAMERA_WORK_MODE_NEW_MSG\u0010Á \u0012$\n\u001fCAMERA_WORK_MODE_TAKE_PHOTO_MSG\u0010Â \u0012\u001f\n\u001aCAMERA_WORK_MODE_VIDEO_MSG\u0010Ã \u0012 \n\u001bCAMERA_IMAGE_STYLE_TYPE_MSG\u0010Ä \u0012&\n!CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG\u0010Å \u0012$\n\u001fCAMERA_IMAGE_STYLE_CONTRAST_MSG\u0010Æ \u0012&\n!CAMERA_IMAGE_STYLE_SATURATION_MSG\u0010Ç \u0012\u001f\n\u001aCAMERA_IMAGE_STYLE_HUE_MSG\u0010È \u0012%\n CAMERA_IMAGE_STYLE_SHARPNESS_MSG\u0010É \u0012\"\n\u001dCAMERA_WHITE_BALANCE_TYPE_MSG\u0010Ê \u0012(\n#CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG\u0010Ë \u0012\u001a\n\u0015CAMERA_PIV_ENABLE_MSG\u0010Ì \u0012\u001c\n\u0017CAMERA_PIV_INTERVAL_MSG\u0010Í \u0012\u001d\n\u0018CAMERA_DEHAZE_ENABLE_MSG\u0010Î \u0012\u001f\n\u001aCAMERA_DEHAZE_STRENGTH_MSG\u0010Ï \u0012\"\n\u001dCAMERA_IR_IMAGE_MODE_TYPE_MSG\u0010Ð \u0012&\n!CAMERA_IR_IMAGE_MODE_CONTRAST_MSG\u0010Ñ \u0012!\n\u001cCAMERA_IR_IMAGE_MODE_LUM_MSG\u0010Ò \u0012!\n\u001cCAMERA_IR_ENHANCE_ENABLE_MSG\u0010Ó \u0012#\n\u001eCAMERA_IR_ENHANCE_STRENGTH_MSG\u0010Ô \u0012!\n\u001cCAMERA_IR_TEMP_ATTR_TYPE_MSG\u0010Õ \u0012\"\n\u001dCAMERA_IR_TEMP_ATTR_TOUCH_MSG\u0010Ö \u0012#\n\u001eCAMERA_IR_TEMP_ATTR_REGION_MSG\u0010× \u0012&\n!CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG\u0010Ø \u0012$\n\u001fCAMERA_IR_TEMP_ALARM_ENABLE_MSG\u0010Ù \u0012&\n!CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG\u0010Ú \u0012'\n\"CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG\u0010Û \u0012'\n\"CAMERA_ELECTRONIC_ANTI_SHAKING_MSG\u0010Ü \u0012\u001e\n\u0019CAMERA_SAVE_MAP_TASK_NAME\u0010Ý \u0012\"\n\u001dCAMERA_SAVE_MAP_USER_DIR_NAME\u0010Þ \u0012&\n!CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG\u0010ß \u0012\u001f\n\u001aCAMERA_TYPE_ENCRYPT_ENABLE\u0010à \u0012\u0017\n\u0012CAMERA_DEBUG_EVENT\u0010á \u0012\u0019\n\u0014CAMERA_RECORD_ENABLE\u0010â \u0012\u0016\n\u0011CAMERA_RECORD_FPS\u0010ã \u0012\u001b\n\u0016CAMERA_RECORD_DURATION\u0010ä \u0012\u0019\n\u0014CAMERA_RECORD_NUMBER\u0010å \u0012\u001e\n\u0019CAMERA_CAPABILITY_VERSION\u0010æ \u0012\u0012\n\rCAMERA_ENABLE\u0010ç \u0012 \n\u001bCAMERA_WATERMARK_GPS_ENABLE\u0010è \u0012\u001f\n\u001aCAMERA_WATERMARK_SN_ENABLE\u0010é \u0012\u0019\n\u0014CAMERA_VISUAL_ENABLE\u0010ê \u0012\u001e\n\u0019CAMERA_ULTRA_PIXEL_ENABLE\u0010ë \u0012!\n\u001cCAMERA_TRANSFER_PAYLOAD_TYPE\u0010ì \u0012\u001e\n\u0019CAMERA_PREVIEW_RESOLUTION\u0010í \u0012\u001f\n\u001aVISION_RADAR_DETECTION_MSG\u0010\u008a@\u0012!\n\u001cVISION_BOTTOM_LED_STATUS_MSG\u0010\u008b@\u0012$\n\u001fVISION_PERCEPTION_DATA_HEAD_MSG\u0010\u008d@\u0012$\n\u001fVISION_PERCEPTION_DATA_REAR_MSG\u0010\u008e@\u0012&\n!VISION_PERCEPTION_DATA_BOTTOM_MSG\u0010\u008f@\u0012%\n VISION_PERCEPTION_DATA_RIGHT_MSG\u0010\u0090@\u0012$\n\u001fVISION_PERCEPTION_DATA_LEFT_MSG\u0010\u0091@\u0012#\n\u001eVISION_PERCEPTION_DATA_TOP_MSG\u0010\u0092@\u0012(\n#VISION_PERCEPTION_DATA_HEAD_KEY_MSG\u0010\u0093@\u0012(\n#VISION_PERCEPTION_DATA_REAR_KEY_MSG\u0010\u0094@\u0012*\n%VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG\u0010\u0095@\u0012)\n$VISION_PERCEPTION_DATA_RIGHT_KEY_MSG\u0010\u0096@\u0012(\n#VISION_PERCEPTION_DATA_LEFT_KEY_MSG\u0010\u0097@\u0012'\n\"VISION_PERCEPTION_DATA_TOP_KEY_MSG\u0010\u0098@\u0012.\n)VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG\u0010\u0099@\u0012)\n$FRONT_VISION_ORIGINAL_DATA_RECORD_HZ\u0010\u0080B\u0012(\n#REAR_VISION_ORIGINAL_DATA_RECORD_HZ\u0010\u0081B\u0012'\n\"TOP_VISION_ORIGINAL_DATA_RECORD_HZ\u0010\u0082B\u0012*\n%BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ\u0010\u0083B\u0012+\n&FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG\u0010\u0084B\u0012*\n%REAR_VISION_ORIGINAL_DATA_RECORD_FLAG\u0010\u0085B\u0012)\n$TOP_VISION_ORIGINAL_DATA_RECORD_FLAG\u0010\u0086B\u0012,\n'BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG\u0010\u0087B\u0012$\n\u001fVISION_ORIGINAL_DATA_RECORD_CMD\u0010\u0088B\u0012!\n\u001bBATTERY_LOW_BACK_ACTION_MSG\u0010\u0081\u0080\u0001\u0012\u0015\n\u000fBACK_HEIGHT_MSG\u0010\u0082\u0080\u0001\u0012\u001d\n\u0017BATTERY_LOW_WARNING_MSG\u0010\u0083\u0080\u0001\u0012%\n\u001fBATTERY_SERIOUS_LOW_WARNING_MSG\u0010\u0084\u0080\u0001\u0012!\n\u001bBATTERY_SMART_LOW_POWER_MSG\u0010\u0085\u0080\u0001\u0012.\n(VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG\u0010\u0086\u0080\u0001\u0012'\n!VISION_TOP_OBSTACLE_AVOIDANCE_MSG\u0010\u0087\u0080\u0001\u0012*\n$VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG\u0010\u0088\u0080\u0001\u0012*\n$VISION_HOROZONTAL_BRAKE_DISTANCE_MSG\u0010\u0089\u0080\u0001\u0012#\n\u001dVISION_TOP_BRAKE_DISTANCE_MSG\u0010\u008a\u0080\u0001\u0012&\n VISION_BOTTOM_BRAKE_DISTANCE_MSG\u0010\u008b\u0080\u0001\u0012,\n&VISION_HOROZONTAL_WARNING_DISTANCE_MSG\u0010\u008c\u0080\u0001\u0012%\n\u001fVISION_TOP_WARNING_DISTANCE_MSG\u0010\u008d\u0080\u0001\u0012(\n\"VISION_BOTTOM_WARNING_DISTANCE_MSG\u0010\u008e\u0080\u0001\u0012\u0016\n\u0010FCS_APAS_MODE_EN\u0010\u008f\u0080\u0001\u0012\"\n\u001cMISSION_MANAGER_RADAR_FUSION\u0010\u0094\u0080\u0001\u0012)\n#MISSION_MANAGER_PERCISE_LAND_ENABLE\u0010\u0095\u0080\u0001\u0012'\n!MISSION_MANAGER_RETURN_OBS_ENABLE\u0010\u0096\u0080\u0001\u0012\"\n\u001cAUTONOMY_MIF_WORK_STATUS_MSG\u0010\u0081 \u0001\u0012$\n\u001eAUTONOMY_MIF_BAG_RECORD_ENABLE\u0010\u0082 \u0001\u0012\u001f\n\u0019BATTERY_DISCHARGE_DAY_MSG\u0010\u0081À\u0001\u0012!\n\u001bBATTERY_DISCHARGE_COUNT_MSG\u0010\u0082À\u0001\u0012\u001c\n\u0016BATTERY_PROTECTION_MSG\u0010\u0083À\u0001\u0012\u001a\n\u0014GIMBAL_WORK_MODE_MSG\u0010\u0080Â\u0001\u0012\u001c\n\u0016GIMBAL_PITCH_SPEED_MSG\u0010\u0081Â\u0001\u0012\"\n\u001cGIMBAL_PITCH_ANGLE_RANGE_MSG\u0010\u0082Â\u0001\u0012\"\n\u001cGIMBAL_ROLL_ADJUST_ANGLE_MSG\u0010\u0083Â\u0001\u0012#\n\u001dGIMBAL_PITCH_ADJUST_ANGLE_MSG\u0010\u0084Â\u0001\u0012!\n\u001bGIMBAL_YAW_ADJUST_ANGLE_MSG\u0010\u0085Â\u0001\u0012!\n\u001bGIMBAL_LASER_RANGING_SWITCH\u0010\u0086Â\u0001\u0012 \n\u001aRC_ROCKER_CONTROL_MODE_MSG\u0010\u0081à\u0001\u0012\u001b\n\u0015AIRLINK_BAND_MODE_MSG\u0010\u0084à\u0001\u0012)\n#AIRLINK_VIDEO_TRANSMISSION_MODE_MSG\u0010\u0085à\u0001\u0012\u001d\n\u0017AIRLINK_FCC_CE_MODE_MSG\u0010\u0086à\u0001\u0012\u001e\n\u0018AIRLINK_FAST_PAIR_SWITCH\u0010\u0087à\u0001\u0012&\n SYSTEM_MANAGER_DRONE_CUSTOM_NAME\u0010\u0081\u0080\u0002\u0012-\n'SYSTEM_MANAGER_STATUS_REPORT_CONTROL_SW\u0010\u0082\u0080\u0002\u0012\u001f\n\u0019PLANNER_BAG_RECORD_ENABLE\u0010\u0081 \u0002\u0012\u0017\n\u0011RADAR_CALIB_STATE\u0010\u0081À\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[]{AnyProto.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageRequest.class */
    public static final class DroneParamMessageRequest extends GeneratedMessageV3 implements DroneParamMessageRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PARAMS_LIST_FIELD_NUMBER = 1;
        public static final int TIME_STAMP_FIELD_NUMBER = 2;
        private static final DroneParamMessageRequest DEFAULT_INSTANCE = new DroneParamMessageRequest();
        private static final Parser<DroneParamMessageRequest> PARSER = new AbstractParser<DroneParamMessageRequest>() { // from class: autel.protocol.DroneBaseParamModel.DroneParamMessageRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneParamMessageRequest m4700parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneParamMessageRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneParamsRequest> paramsList_;
        private long timeStamp_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneParamMessageRequestOrBuilder {
            private int bitField0_;
            private List<DroneParamsRequest> paramsList_;
            private RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> paramsListBuilder_;
            private long timeStamp_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageRequest_descriptor;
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

            private RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> getParamsListFieldBuilder() {
                if (this.paramsListBuilder_ == null) {
                    this.paramsListBuilder_ = new RepeatedFieldBuilderV3<>(this.paramsList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.paramsList_ = null;
                }
                return this.paramsListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamMessageRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4733clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.paramsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                this.timeStamp_ = DroneParamMessageRequest.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageRequest m4735getDefaultInstanceForType() {
                return DroneParamMessageRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageRequest m4732build() throws UninitializedMessageException {
                DroneParamMessageRequest droneParamMessageRequestM4731buildPartial = m4731buildPartial();
                if (droneParamMessageRequestM4731buildPartial.isInitialized()) {
                    return droneParamMessageRequestM4731buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneParamMessageRequestM4731buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageRequest m4731buildPartial() {
                DroneParamMessageRequest droneParamMessageRequest = new DroneParamMessageRequest(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.paramsList_ = Collections.unmodifiableList(this.paramsList_);
                        this.bitField0_ &= -2;
                    }
                    droneParamMessageRequest.paramsList_ = this.paramsList_;
                } else {
                    droneParamMessageRequest.paramsList_ = repeatedFieldBuilderV3.build();
                }
                droneParamMessageRequest.timeStamp_ = this.timeStamp_;
                onBuilt();
                return droneParamMessageRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4738clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4722setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4721clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4720clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4719setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4718addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4727mergeFrom(Message message) {
                if (message instanceof DroneParamMessageRequest) {
                    return mergeFrom((DroneParamMessageRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneParamMessageRequest droneParamMessageRequest) {
                if (droneParamMessageRequest == DroneParamMessageRequest.getDefaultInstance()) {
                    return this;
                }
                if (this.paramsListBuilder_ == null) {
                    if (!droneParamMessageRequest.paramsList_.isEmpty()) {
                        if (this.paramsList_.isEmpty()) {
                            this.paramsList_ = droneParamMessageRequest.paramsList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureParamsListIsMutable();
                            this.paramsList_.addAll(droneParamMessageRequest.paramsList_);
                        }
                        onChanged();
                    }
                } else if (!droneParamMessageRequest.paramsList_.isEmpty()) {
                    if (this.paramsListBuilder_.isEmpty()) {
                        this.paramsListBuilder_.dispose();
                        this.paramsListBuilder_ = null;
                        this.paramsList_ = droneParamMessageRequest.paramsList_;
                        this.bitField0_ &= -2;
                        this.paramsListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getParamsListFieldBuilder() : null;
                    } else {
                        this.paramsListBuilder_.addAllMessages(droneParamMessageRequest.paramsList_);
                    }
                }
                if (droneParamMessageRequest.getTimeStamp() != DroneParamMessageRequest.serialVersionUID) {
                    setTimeStamp(droneParamMessageRequest.getTimeStamp());
                }
                m4716mergeUnknownFields(((GeneratedMessageV3) droneParamMessageRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4736mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneParamMessageRequest droneParamMessageRequest = null;
                try {
                    try {
                        droneParamMessageRequest = (DroneParamMessageRequest) DroneParamMessageRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneParamMessageRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneParamMessageRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public List<DroneParamsRequest> getParamsListList() {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.paramsList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public int getParamsListCount() {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public DroneParamsRequest getParamsList(int i) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setParamsList(int i, DroneParamsRequest droneParamsRequest) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamsRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, droneParamsRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneParamsRequest);
                }
                return this;
            }

            public Builder setParamsList(int i, DroneParamsRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, builder.m4875build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m4875build());
                }
                return this;
            }

            public Builder addParamsList(DroneParamsRequest droneParamsRequest) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamsRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(droneParamsRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneParamsRequest);
                }
                return this;
            }

            public Builder addParamsList(int i, DroneParamsRequest droneParamsRequest) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamsRequest.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, droneParamsRequest);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneParamsRequest);
                }
                return this;
            }

            public Builder addParamsList(DroneParamsRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(builder.m4875build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m4875build());
                }
                return this;
            }

            public Builder addParamsList(int i, DroneParamsRequest.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, builder.m4875build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m4875build());
                }
                return this;
            }

            public Builder addAllParamsList(Iterable<? extends DroneParamsRequest> iterable) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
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
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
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
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneParamsRequest.Builder getParamsListBuilder(int i) {
                return getParamsListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public DroneParamsRequestOrBuilder getParamsListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : (DroneParamsRequestOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public List<? extends DroneParamsRequestOrBuilder> getParamsListOrBuilderList() {
                RepeatedFieldBuilderV3<DroneParamsRequest, DroneParamsRequest.Builder, DroneParamsRequestOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.paramsList_);
            }

            public DroneParamsRequest.Builder addParamsListBuilder() {
                return getParamsListFieldBuilder().addBuilder(DroneParamsRequest.getDefaultInstance());
            }

            public DroneParamsRequest.Builder addParamsListBuilder(int i) {
                return getParamsListFieldBuilder().addBuilder(i, DroneParamsRequest.getDefaultInstance());
            }

            public List<DroneParamsRequest.Builder> getParamsListBuilderList() {
                return getParamsListFieldBuilder().getBuilderList();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
            public long getTimeStamp() {
                return this.timeStamp_;
            }

            public Builder setTimeStamp(long j) {
                this.timeStamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeStamp() {
                this.timeStamp_ = DroneParamMessageRequest.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4717setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4716mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneParamMessageRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneParamMessageRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.paramsList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneParamMessageRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.paramsList_.add((DroneParamsRequest) codedInputStream.readMessage(DroneParamsRequest.parser(), extensionRegistryLite));
                                    } else if (tag == 16) {
                                        this.timeStamp_ = codedInputStream.readInt64();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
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
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageRequest_descriptor;
        }

        public static DroneParamMessageRequest parseFrom(ByteBuffer byteBuffer) {
            return (DroneParamMessageRequest) PARSER.parseFrom(byteBuffer);
        }

        public static DroneParamMessageRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneParamMessageRequest parseFrom(ByteString byteString) {
            return (DroneParamMessageRequest) PARSER.parseFrom(byteString);
        }

        public static DroneParamMessageRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneParamMessageRequest parseFrom(byte[] bArr) {
            return (DroneParamMessageRequest) PARSER.parseFrom(bArr);
        }

        public static DroneParamMessageRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneParamMessageRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneParamMessageRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamMessageRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneParamMessageRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamMessageRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneParamMessageRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4696toBuilder();
        }

        public static Builder newBuilder(DroneParamMessageRequest droneParamMessageRequest) {
            return DEFAULT_INSTANCE.m4696toBuilder().mergeFrom(droneParamMessageRequest);
        }

        public static DroneParamMessageRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneParamMessageRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneParamMessageRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamMessageRequest.class, Builder.class);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public List<DroneParamsRequest> getParamsListList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public List<? extends DroneParamsRequestOrBuilder> getParamsListOrBuilderList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public int getParamsListCount() {
            return this.paramsList_.size();
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public DroneParamsRequest getParamsList(int i) {
            return this.paramsList_.get(i);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public DroneParamsRequestOrBuilder getParamsListOrBuilder(int i) {
            return this.paramsList_.get(i);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageRequestOrBuilder
        public long getTimeStamp() {
            return this.timeStamp_;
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
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(2, j);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt64Size = 0;
            for (int i2 = 0; i2 < this.paramsList_.size(); i2++) {
                iComputeInt64Size = CodedOutputStream.computeMessageSize(1, this.paramsList_.get(i2)) + iComputeInt64Size;
            }
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(2, j) + iComputeInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneParamMessageRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneParamMessageRequest droneParamMessageRequest = (DroneParamMessageRequest) obj;
            return getParamsListList().equals(droneParamMessageRequest.getParamsListList()) && getTimeStamp() == droneParamMessageRequest.getTimeStamp() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneParamMessageRequest).unknownFields);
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
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getTimeStamp()) + b.a(iHashCode, 37, 2, 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4697newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4696toBuilder() {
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
        public Builder m4693newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneParamMessageRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneParamMessageRequest m4699getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageRequestOrBuilder.class */
    public interface DroneParamMessageRequestOrBuilder extends MessageOrBuilder {
        List<DroneParamsRequest> getParamsListList();

        DroneParamsRequest getParamsList(int i);

        int getParamsListCount();

        List<? extends DroneParamsRequestOrBuilder> getParamsListOrBuilderList();

        DroneParamsRequestOrBuilder getParamsListOrBuilder(int i);

        long getTimeStamp();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageResponse.class */
    public static final class DroneParamMessageResponse extends GeneratedMessageV3 implements DroneParamMessageResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PARAMS_LIST_FIELD_NUMBER = 1;
        private static final DroneParamMessageResponse DEFAULT_INSTANCE = new DroneParamMessageResponse();
        private static final Parser<DroneParamMessageResponse> PARSER = new AbstractParser<DroneParamMessageResponse>() { // from class: autel.protocol.DroneBaseParamModel.DroneParamMessageResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneParamMessageResponse m4747parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneParamMessageResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneParamResponse> paramsList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneParamMessageResponseOrBuilder {
            private int bitField0_;
            private List<DroneParamResponse> paramsList_;
            private RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> paramsListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageResponse_descriptor;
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

            private RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> getParamsListFieldBuilder() {
                if (this.paramsListBuilder_ == null) {
                    this.paramsListBuilder_ = new RepeatedFieldBuilderV3<>(this.paramsList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.paramsList_ = null;
                }
                return this.paramsListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamMessageResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4780clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.paramsList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageResponse m4782getDefaultInstanceForType() {
                return DroneParamMessageResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageResponse m4779build() throws UninitializedMessageException {
                DroneParamMessageResponse droneParamMessageResponseM4778buildPartial = m4778buildPartial();
                if (droneParamMessageResponseM4778buildPartial.isInitialized()) {
                    return droneParamMessageResponseM4778buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneParamMessageResponseM4778buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamMessageResponse m4778buildPartial() {
                DroneParamMessageResponse droneParamMessageResponse = new DroneParamMessageResponse(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.paramsList_ = Collections.unmodifiableList(this.paramsList_);
                        this.bitField0_ &= -2;
                    }
                    droneParamMessageResponse.paramsList_ = this.paramsList_;
                } else {
                    droneParamMessageResponse.paramsList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return droneParamMessageResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4785clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4769setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4768clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4767clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4766setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4765addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4774mergeFrom(Message message) {
                if (message instanceof DroneParamMessageResponse) {
                    return mergeFrom((DroneParamMessageResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneParamMessageResponse droneParamMessageResponse) {
                if (droneParamMessageResponse == DroneParamMessageResponse.getDefaultInstance()) {
                    return this;
                }
                if (this.paramsListBuilder_ == null) {
                    if (!droneParamMessageResponse.paramsList_.isEmpty()) {
                        if (this.paramsList_.isEmpty()) {
                            this.paramsList_ = droneParamMessageResponse.paramsList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureParamsListIsMutable();
                            this.paramsList_.addAll(droneParamMessageResponse.paramsList_);
                        }
                        onChanged();
                    }
                } else if (!droneParamMessageResponse.paramsList_.isEmpty()) {
                    if (this.paramsListBuilder_.isEmpty()) {
                        this.paramsListBuilder_.dispose();
                        this.paramsListBuilder_ = null;
                        this.paramsList_ = droneParamMessageResponse.paramsList_;
                        this.bitField0_ &= -2;
                        this.paramsListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getParamsListFieldBuilder() : null;
                    } else {
                        this.paramsListBuilder_.addAllMessages(droneParamMessageResponse.paramsList_);
                    }
                }
                m4763mergeUnknownFields(((GeneratedMessageV3) droneParamMessageResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4783mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneParamMessageResponse droneParamMessageResponse = null;
                try {
                    try {
                        droneParamMessageResponse = (DroneParamMessageResponse) DroneParamMessageResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneParamMessageResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneParamMessageResponse) null);
                    }
                }
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
            public List<DroneParamResponse> getParamsListList() {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.paramsList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
            public int getParamsListCount() {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
            public DroneParamResponse getParamsList(int i) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setParamsList(int i, DroneParamResponse droneParamResponse) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamResponse.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, droneParamResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneParamResponse);
                }
                return this;
            }

            public Builder setParamsList(int i, DroneParamResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.set(i, builder.m4826build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m4826build());
                }
                return this;
            }

            public Builder addParamsList(DroneParamResponse droneParamResponse) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamResponse.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(droneParamResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneParamResponse);
                }
                return this;
            }

            public Builder addParamsList(int i, DroneParamResponse droneParamResponse) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneParamResponse.getClass();
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, droneParamResponse);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneParamResponse);
                }
                return this;
            }

            public Builder addParamsList(DroneParamResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(builder.m4826build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m4826build());
                }
                return this;
            }

            public Builder addParamsList(int i, DroneParamResponse.Builder builder) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.add(i, builder.m4826build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m4826build());
                }
                return this;
            }

            public Builder addAllParamsList(Iterable<? extends DroneParamResponse> iterable) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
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
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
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
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureParamsListIsMutable();
                    this.paramsList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneParamResponse.Builder getParamsListBuilder(int i) {
                return getParamsListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
            public DroneParamResponseOrBuilder getParamsListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.paramsList_.get(i) : (DroneParamResponseOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
            public List<? extends DroneParamResponseOrBuilder> getParamsListOrBuilderList() {
                RepeatedFieldBuilderV3<DroneParamResponse, DroneParamResponse.Builder, DroneParamResponseOrBuilder> repeatedFieldBuilderV3 = this.paramsListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.paramsList_);
            }

            public DroneParamResponse.Builder addParamsListBuilder() {
                return getParamsListFieldBuilder().addBuilder(DroneParamResponse.getDefaultInstance());
            }

            public DroneParamResponse.Builder addParamsListBuilder(int i) {
                return getParamsListFieldBuilder().addBuilder(i, DroneParamResponse.getDefaultInstance());
            }

            public List<DroneParamResponse.Builder> getParamsListBuilderList() {
                return getParamsListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4764setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4763mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneParamMessageResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneParamMessageResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.paramsList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneParamMessageResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.paramsList_.add((DroneParamResponse) codedInputStream.readMessage(DroneParamResponse.parser(), extensionRegistryLite));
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
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageResponse_descriptor;
        }

        public static DroneParamMessageResponse parseFrom(ByteBuffer byteBuffer) {
            return (DroneParamMessageResponse) PARSER.parseFrom(byteBuffer);
        }

        public static DroneParamMessageResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneParamMessageResponse parseFrom(ByteString byteString) {
            return (DroneParamMessageResponse) PARSER.parseFrom(byteString);
        }

        public static DroneParamMessageResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneParamMessageResponse parseFrom(byte[] bArr) {
            return (DroneParamMessageResponse) PARSER.parseFrom(bArr);
        }

        public static DroneParamMessageResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamMessageResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneParamMessageResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneParamMessageResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamMessageResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneParamMessageResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamMessageResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneParamMessageResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4743toBuilder();
        }

        public static Builder newBuilder(DroneParamMessageResponse droneParamMessageResponse) {
            return DEFAULT_INSTANCE.m4743toBuilder().mergeFrom(droneParamMessageResponse);
        }

        public static DroneParamMessageResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneParamMessageResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneParamMessageResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamMessageResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamMessageResponse.class, Builder.class);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
        public List<DroneParamResponse> getParamsListList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
        public List<? extends DroneParamResponseOrBuilder> getParamsListOrBuilderList() {
            return this.paramsList_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
        public int getParamsListCount() {
            return this.paramsList_.size();
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
        public DroneParamResponse getParamsList(int i) {
            return this.paramsList_.get(i);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamMessageResponseOrBuilder
        public DroneParamResponseOrBuilder getParamsListOrBuilder(int i) {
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
            if (!(obj instanceof DroneParamMessageResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneParamMessageResponse droneParamMessageResponse = (DroneParamMessageResponse) obj;
            return getParamsListList().equals(droneParamMessageResponse.getParamsListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneParamMessageResponse).unknownFields);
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
        public Builder m4744newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4743toBuilder() {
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
        public Builder m4740newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneParamMessageResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneParamMessageResponse m4746getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamMessageResponseOrBuilder.class */
    public interface DroneParamMessageResponseOrBuilder extends MessageOrBuilder {
        List<DroneParamResponse> getParamsListList();

        DroneParamResponse getParamsList(int i);

        int getParamsListCount();

        List<? extends DroneParamResponseOrBuilder> getParamsListOrBuilderList();

        DroneParamResponseOrBuilder getParamsListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamResponse.class */
    public static final class DroneParamResponse extends GeneratedMessageV3 implements DroneParamResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESPONSE_CODE_FIELD_NUMBER = 1;
        public static final int COMPONENT_ID_FIELD_NUMBER = 2;
        public static final int PARAM_ID_FIELD_NUMBER = 3;
        public static final int DATA_FIELD_NUMBER = 4;
        private static final DroneParamResponse DEFAULT_INSTANCE = new DroneParamResponse();
        private static final Parser<DroneParamResponse> PARSER = new AbstractParser<DroneParamResponse>() { // from class: autel.protocol.DroneBaseParamModel.DroneParamResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneParamResponse m4794parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneParamResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private int responseCode_;
        private int componentId_;
        private int paramId_;
        private Any data_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneParamResponseOrBuilder {
            private int responseCode_;
            private int componentId_;
            private int paramId_;
            private Any data_;
            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> dataBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamResponse_descriptor;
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

            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> getDataFieldBuilder() {
                if (this.dataBuilder_ == null) {
                    this.dataBuilder_ = new SingleFieldBuilderV3<>(getData(), getParentForChildren(), isClean());
                    this.data_ = null;
                }
                return this.dataBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4827clear() {
                super.clear();
                this.responseCode_ = 0;
                this.componentId_ = 0;
                this.paramId_ = 0;
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamResponse m4829getDefaultInstanceForType() {
                return DroneParamResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamResponse m4826build() throws UninitializedMessageException {
                DroneParamResponse droneParamResponseM4825buildPartial = m4825buildPartial();
                if (droneParamResponseM4825buildPartial.isInitialized()) {
                    return droneParamResponseM4825buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneParamResponseM4825buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamResponse m4825buildPartial() {
                DroneParamResponse droneParamResponse = new DroneParamResponse(this);
                droneParamResponse.responseCode_ = this.responseCode_;
                droneParamResponse.componentId_ = this.componentId_;
                droneParamResponse.paramId_ = this.paramId_;
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneParamResponse.data_ = this.data_;
                } else {
                    droneParamResponse.data_ = singleFieldBuilderV3.build();
                }
                onBuilt();
                return droneParamResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4832clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4816setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4815clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4814clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4813setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4812addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4821mergeFrom(Message message) {
                if (message instanceof DroneParamResponse) {
                    return mergeFrom((DroneParamResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneParamResponse droneParamResponse) {
                if (droneParamResponse == DroneParamResponse.getDefaultInstance()) {
                    return this;
                }
                if (droneParamResponse.getResponseCode() != 0) {
                    setResponseCode(droneParamResponse.getResponseCode());
                }
                if (droneParamResponse.getComponentId() != 0) {
                    setComponentId(droneParamResponse.getComponentId());
                }
                if (droneParamResponse.getParamId() != 0) {
                    setParamId(droneParamResponse.getParamId());
                }
                if (droneParamResponse.hasData()) {
                    mergeData(droneParamResponse.getData());
                }
                m4810mergeUnknownFields(((GeneratedMessageV3) droneParamResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4830mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneParamResponse droneParamResponse = null;
                try {
                    try {
                        droneParamResponse = (DroneParamResponse) DroneParamResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneParamResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneParamResponse) null);
                    }
                }
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
            public int getResponseCode() {
                return this.responseCode_;
            }

            public Builder setResponseCode(int i) {
                this.responseCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearResponseCode() {
                this.responseCode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
            public int getComponentId() {
                return this.componentId_;
            }

            public Builder setComponentId(int i) {
                this.componentId_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentId() {
                this.componentId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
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

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
            public boolean hasData() {
                return (this.dataBuilder_ == null && this.data_ == null) ? false : true;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
            public Any getData() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    any.getClass();
                    this.data_ = any;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(any);
                }
                return this;
            }

            public Builder setData(Any.Builder builder) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.data_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                return this;
            }

            public Builder mergeData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Any any2 = this.data_;
                    if (any2 != null) {
                        this.data_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                    } else {
                        this.data_ = any;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(any);
                }
                return this;
            }

            public Builder clearData() {
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                    onChanged();
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Any.Builder getDataBuilder() {
                onChanged();
                return getDataFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
            public AnyOrBuilder getDataOrBuilder() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessageOrBuilder();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4811setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4810mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneParamResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneParamResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private DroneParamResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.responseCode_ = codedInputStream.readUInt32();
                            } else if (tag == 16) {
                                this.componentId_ = codedInputStream.readUInt32();
                            } else if (tag == 24) {
                                this.paramId_ = codedInputStream.readUInt32();
                            } else if (tag == 34) {
                                Any.Builder builder = null;
                                Any any = this.data_;
                                builder = any != null ? any.toBuilder() : builder;
                                Any.Builder builder2 = builder;
                                Any message = codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                this.data_ = message;
                                if (builder2 != null) {
                                    Any.Builder builder3 = builder;
                                    builder3.mergeFrom(message);
                                    this.data_ = builder3.buildPartial();
                                }
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw tag.setUnfinishedMessage(e);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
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
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamResponse_descriptor;
        }

        public static DroneParamResponse parseFrom(ByteBuffer byteBuffer) {
            return (DroneParamResponse) PARSER.parseFrom(byteBuffer);
        }

        public static DroneParamResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneParamResponse parseFrom(ByteString byteString) {
            return (DroneParamResponse) PARSER.parseFrom(byteString);
        }

        public static DroneParamResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneParamResponse parseFrom(byte[] bArr) {
            return (DroneParamResponse) PARSER.parseFrom(bArr);
        }

        public static DroneParamResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneParamResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneParamResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneParamResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneParamResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4790toBuilder();
        }

        public static Builder newBuilder(DroneParamResponse droneParamResponse) {
            return DEFAULT_INSTANCE.m4790toBuilder().mergeFrom(droneParamResponse);
        }

        public static DroneParamResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneParamResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneParamResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamResponse.class, Builder.class);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public int getResponseCode() {
            return this.responseCode_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public int getComponentId() {
            return this.componentId_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public int getParamId() {
            return this.paramId_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public boolean hasData() {
            return this.data_ != null;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public Any getData() {
            Any any = this.data_;
            Any defaultInstance = any;
            if (any == null) {
                defaultInstance = Any.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamResponseOrBuilder
        public AnyOrBuilder getDataOrBuilder() {
            return getData();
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
            int i = this.responseCode_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.componentId_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.paramId_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            if (this.data_ != null) {
                codedOutputStream.writeMessage(4, getData());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            int i2 = this.responseCode_;
            if (i2 != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.componentId_;
            if (i3 != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt32Size(2, i3) + iComputeMessageSize;
            }
            int i4 = this.paramId_;
            if (i4 != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt32Size(3, i4) + iComputeMessageSize;
            }
            if (this.data_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(4, getData()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneParamResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneParamResponse droneParamResponse = (DroneParamResponse) obj;
            if (getResponseCode() == droneParamResponse.getResponseCode() && getComponentId() == droneParamResponse.getComponentId() && getParamId() == droneParamResponse.getParamId() && hasData() == droneParamResponse.hasData()) {
                return (!hasData() || getData().equals(droneParamResponse.getData())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneParamResponse).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int paramId = getParamId() + ((((getComponentId() + ((((getResponseCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
            if (hasData()) {
                paramId = getData().hashCode() + b.a(paramId, 37, 4, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (paramId * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4791newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4790toBuilder() {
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
        public Builder m4787newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneParamResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneParamResponse m4793getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamResponseOrBuilder.class */
    public interface DroneParamResponseOrBuilder extends MessageOrBuilder {
        int getResponseCode();

        int getComponentId();

        int getParamId();

        boolean hasData();

        Any getData();

        AnyOrBuilder getDataOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParameterType.class */
    public enum DroneParameterType implements ProtocolMessageEnum {
        UNKOWN(0),
        UINT8(1),
        INT8(2),
        UINT16(3),
        INT16(4),
        UINT32(5),
        INT32(6),
        UINT64(7),
        INT64(8),
        FLOAT(9),
        DOUBLE(10),
        BOOL(11),
        STRING(12),
        ANY_DATA(13),
        UNRECOGNIZED(-1);

        public static final int UNKOWN_VALUE = 0;
        public static final int UINT8_VALUE = 1;
        public static final int INT8_VALUE = 2;
        public static final int UINT16_VALUE = 3;
        public static final int INT16_VALUE = 4;
        public static final int UINT32_VALUE = 5;
        public static final int INT32_VALUE = 6;
        public static final int UINT64_VALUE = 7;
        public static final int INT64_VALUE = 8;
        public static final int FLOAT_VALUE = 9;
        public static final int DOUBLE_VALUE = 10;
        public static final int BOOL_VALUE = 11;
        public static final int STRING_VALUE = 12;
        public static final int ANY_DATA_VALUE = 13;
        private static final Internal.EnumLiteMap<DroneParameterType> internalValueMap = new Internal.EnumLiteMap<DroneParameterType>() { // from class: autel.protocol.DroneBaseParamModel.DroneParameterType.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DroneParameterType m4834findValueByNumber(int i) {
                return DroneParameterType.forNumber(i);
            }
        };
        private static final DroneParameterType[] VALUES = values();
        private final int value;

        @Deprecated
        public static DroneParameterType valueOf(int i) {
            return forNumber(i);
        }

        public static DroneParameterType forNumber(int i) {
            switch (i) {
                case 0:
                    return UNKOWN;
                case 1:
                    return UINT8;
                case 2:
                    return INT8;
                case 3:
                    return UINT16;
                case 4:
                    return INT16;
                case 5:
                    return UINT32;
                case 6:
                    return INT32;
                case 7:
                    return UINT64;
                case 8:
                    return INT64;
                case 9:
                    return FLOAT;
                case 10:
                    return DOUBLE;
                case 11:
                    return BOOL;
                case 12:
                    return STRING;
                case 13:
                    return ANY_DATA;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DroneParameterType> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneBaseParamModel.getDescriptor().getEnumTypes().get(0);
        }

        public static DroneParameterType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DroneParameterType(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamsRequest.class */
    public static final class DroneParamsRequest extends GeneratedMessageV3 implements DroneParamsRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMPONENT_ID_FIELD_NUMBER = 1;
        public static final int PARAM_ID_FIELD_NUMBER = 2;
        public static final int PARAM_TYPE_FIELD_NUMBER = 3;
        public static final int DATA_FIELD_NUMBER = 4;
        private static final DroneParamsRequest DEFAULT_INSTANCE = new DroneParamsRequest();
        private static final Parser<DroneParamsRequest> PARSER = new AbstractParser<DroneParamsRequest>() { // from class: autel.protocol.DroneBaseParamModel.DroneParamsRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneParamsRequest m4843parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneParamsRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private int componentId_;
        private int paramId_;
        private int paramType_;
        private Any data_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamsRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneParamsRequestOrBuilder {
            private int componentId_;
            private int paramId_;
            private int paramType_;
            private Any data_;
            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> dataBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamsRequest_descriptor;
            }

            private Builder() {
                this.paramType_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.paramType_ = 0;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> getDataFieldBuilder() {
                if (this.dataBuilder_ == null) {
                    this.dataBuilder_ = new SingleFieldBuilderV3<>(getData(), getParentForChildren(), isClean());
                    this.data_ = null;
                }
                return this.dataBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamsRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4876clear() {
                super.clear();
                this.componentId_ = 0;
                this.paramId_ = 0;
                this.paramType_ = 0;
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneBaseParamModel.internal_static_autel_protocol_DroneParamsRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamsRequest m4878getDefaultInstanceForType() {
                return DroneParamsRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamsRequest m4875build() throws UninitializedMessageException {
                DroneParamsRequest droneParamsRequestM4874buildPartial = m4874buildPartial();
                if (droneParamsRequestM4874buildPartial.isInitialized()) {
                    return droneParamsRequestM4874buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneParamsRequestM4874buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneParamsRequest m4874buildPartial() {
                DroneParamsRequest droneParamsRequest = new DroneParamsRequest(this);
                droneParamsRequest.componentId_ = this.componentId_;
                droneParamsRequest.paramId_ = this.paramId_;
                droneParamsRequest.paramType_ = this.paramType_;
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    droneParamsRequest.data_ = this.data_;
                } else {
                    droneParamsRequest.data_ = singleFieldBuilderV3.build();
                }
                onBuilt();
                return droneParamsRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4881clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4865setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4864clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4863clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4862setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4861addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4870mergeFrom(Message message) {
                if (message instanceof DroneParamsRequest) {
                    return mergeFrom((DroneParamsRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneParamsRequest droneParamsRequest) {
                if (droneParamsRequest == DroneParamsRequest.getDefaultInstance()) {
                    return this;
                }
                if (droneParamsRequest.getComponentId() != 0) {
                    setComponentId(droneParamsRequest.getComponentId());
                }
                if (droneParamsRequest.getParamId() != 0) {
                    setParamId(droneParamsRequest.getParamId());
                }
                if (droneParamsRequest.paramType_ != 0) {
                    setParamTypeValue(droneParamsRequest.getParamTypeValue());
                }
                if (droneParamsRequest.hasData()) {
                    mergeData(droneParamsRequest.getData());
                }
                m4859mergeUnknownFields(((GeneratedMessageV3) droneParamsRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4879mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneParamsRequest droneParamsRequest = null;
                try {
                    try {
                        droneParamsRequest = (DroneParamsRequest) DroneParamsRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneParamsRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneParamsRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public int getComponentId() {
                return this.componentId_;
            }

            public Builder setComponentId(int i) {
                this.componentId_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentId() {
                this.componentId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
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

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public int getParamTypeValue() {
                return this.paramType_;
            }

            public Builder setParamTypeValue(int i) {
                this.paramType_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public DroneParameterType getParamType() {
                DroneParameterType droneParameterTypeValueOf = DroneParameterType.valueOf(this.paramType_);
                DroneParameterType droneParameterType = droneParameterTypeValueOf;
                if (droneParameterTypeValueOf == null) {
                    droneParameterType = DroneParameterType.UNRECOGNIZED;
                }
                return droneParameterType;
            }

            public Builder setParamType(DroneParameterType droneParameterType) {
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

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public boolean hasData() {
                return (this.dataBuilder_ == null && this.data_ == null) ? false : true;
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public Any getData() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    any.getClass();
                    this.data_ = any;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(any);
                }
                return this;
            }

            public Builder setData(Any.Builder builder) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.data_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                return this;
            }

            public Builder mergeData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Any any2 = this.data_;
                    if (any2 != null) {
                        this.data_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                    } else {
                        this.data_ = any;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(any);
                }
                return this;
            }

            public Builder clearData() {
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                    onChanged();
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Any.Builder getDataBuilder() {
                onChanged();
                return getDataFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
            public AnyOrBuilder getDataOrBuilder() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessageOrBuilder();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4860setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4859mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneParamsRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneParamsRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.paramType_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private DroneParamsRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.componentId_ = codedInputStream.readUInt32();
                            } else if (tag == 16) {
                                this.paramId_ = codedInputStream.readUInt32();
                            } else if (tag == 24) {
                                this.paramType_ = codedInputStream.readEnum();
                            } else if (tag == 34) {
                                Any.Builder builder = null;
                                Any any = this.data_;
                                builder = any != null ? any.toBuilder() : builder;
                                Any.Builder builder2 = builder;
                                Any message = codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                this.data_ = message;
                                if (builder2 != null) {
                                    Any.Builder builder3 = builder;
                                    builder3.mergeFrom(message);
                                    this.data_ = builder3.buildPartial();
                                }
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw tag.setUnfinishedMessage(e);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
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
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamsRequest_descriptor;
        }

        public static DroneParamsRequest parseFrom(ByteBuffer byteBuffer) {
            return (DroneParamsRequest) PARSER.parseFrom(byteBuffer);
        }

        public static DroneParamsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamsRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneParamsRequest parseFrom(ByteString byteString) {
            return (DroneParamsRequest) PARSER.parseFrom(byteString);
        }

        public static DroneParamsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamsRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneParamsRequest parseFrom(byte[] bArr) {
            return (DroneParamsRequest) PARSER.parseFrom(bArr);
        }

        public static DroneParamsRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneParamsRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneParamsRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneParamsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamsRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneParamsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneParamsRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneParamsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4839toBuilder();
        }

        public static Builder newBuilder(DroneParamsRequest droneParamsRequest) {
            return DEFAULT_INSTANCE.m4839toBuilder().mergeFrom(droneParamsRequest);
        }

        public static DroneParamsRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneParamsRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneParamsRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneBaseParamModel.internal_static_autel_protocol_DroneParamsRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneParamsRequest.class, Builder.class);
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public int getComponentId() {
            return this.componentId_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public int getParamId() {
            return this.paramId_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public int getParamTypeValue() {
            return this.paramType_;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public DroneParameterType getParamType() {
            DroneParameterType droneParameterTypeValueOf = DroneParameterType.valueOf(this.paramType_);
            DroneParameterType droneParameterType = droneParameterTypeValueOf;
            if (droneParameterTypeValueOf == null) {
                droneParameterType = DroneParameterType.UNRECOGNIZED;
            }
            return droneParameterType;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public boolean hasData() {
            return this.data_ != null;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public Any getData() {
            Any any = this.data_;
            Any defaultInstance = any;
            if (any == null) {
                defaultInstance = Any.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DroneBaseParamModel.DroneParamsRequestOrBuilder
        public AnyOrBuilder getDataOrBuilder() {
            return getData();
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
            int i = this.componentId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.paramId_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            if (this.paramType_ != DroneParameterType.UNKOWN.getNumber()) {
                codedOutputStream.writeEnum(3, this.paramType_);
            }
            if (this.data_ != null) {
                codedOutputStream.writeMessage(4, getData());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            int i2 = this.componentId_;
            if (i2 != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.paramId_;
            if (i3 != 0) {
                iComputeMessageSize = CodedOutputStream.computeUInt32Size(2, i3) + iComputeMessageSize;
            }
            if (this.paramType_ != DroneParameterType.UNKOWN.getNumber()) {
                iComputeMessageSize = CodedOutputStream.computeEnumSize(3, this.paramType_) + iComputeMessageSize;
            }
            if (this.data_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(4, getData()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneParamsRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneParamsRequest droneParamsRequest = (DroneParamsRequest) obj;
            if (getComponentId() == droneParamsRequest.getComponentId() && getParamId() == droneParamsRequest.getParamId() && this.paramType_ == droneParamsRequest.paramType_ && hasData() == droneParamsRequest.hasData()) {
                return (!hasData() || getData().equals(droneParamsRequest.getData())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneParamsRequest).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int paramId = ((((getParamId() + ((((getComponentId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53) + this.paramType_;
            if (hasData()) {
                paramId = getData().hashCode() + b.a(paramId, 37, 4, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (paramId * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4840newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4839toBuilder() {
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
        public Builder m4836newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneParamsRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneParamsRequest m4842getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$DroneParamsRequestOrBuilder.class */
    public interface DroneParamsRequestOrBuilder extends MessageOrBuilder {
        int getComponentId();

        int getParamId();

        int getParamTypeValue();

        DroneParameterType getParamType();

        boolean hasData();

        Any getData();

        AnyOrBuilder getDataOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$E_DRONE_GPS_MODE.class */
    public enum E_DRONE_GPS_MODE implements ProtocolMessageEnum {
        GPS_MODE_UNKNOWN(0),
        GPS_MODE_BDS(1),
        GPS_MODE_GPS(2),
        GPS_MODE_BDS_GPS(3),
        GPS_MODE_BDS_GLO(5),
        GPS_MODE_GPS_GAL(10),
        GPS_MODE_BDS_GPS_GLO(7),
        GPS_MODE_BDS_GPS_GAL(11),
        GPS_MODE_GPS_GLO_GAL(14),
        GPS_MODE_BDS_GPS_GAL_GLO(15),
        UNRECOGNIZED(-1);

        public static final int GPS_MODE_UNKNOWN_VALUE = 0;
        public static final int GPS_MODE_BDS_VALUE = 1;
        public static final int GPS_MODE_GPS_VALUE = 2;
        public static final int GPS_MODE_BDS_GPS_VALUE = 3;
        public static final int GPS_MODE_BDS_GLO_VALUE = 5;
        public static final int GPS_MODE_GPS_GAL_VALUE = 10;
        public static final int GPS_MODE_BDS_GPS_GLO_VALUE = 7;
        public static final int GPS_MODE_BDS_GPS_GAL_VALUE = 11;
        public static final int GPS_MODE_GPS_GLO_GAL_VALUE = 14;
        public static final int GPS_MODE_BDS_GPS_GAL_GLO_VALUE = 15;
        private static final Internal.EnumLiteMap<E_DRONE_GPS_MODE> internalValueMap = new Internal.EnumLiteMap<E_DRONE_GPS_MODE>() { // from class: autel.protocol.DroneBaseParamModel.E_DRONE_GPS_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public E_DRONE_GPS_MODE m4883findValueByNumber(int i) {
                return E_DRONE_GPS_MODE.forNumber(i);
            }
        };
        private static final E_DRONE_GPS_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static E_DRONE_GPS_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static E_DRONE_GPS_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return GPS_MODE_UNKNOWN;
                case 1:
                    return GPS_MODE_BDS;
                case 2:
                    return GPS_MODE_GPS;
                case 3:
                    return GPS_MODE_BDS_GPS;
                case 4:
                case 6:
                case 8:
                case 9:
                case 12:
                case 13:
                default:
                    return null;
                case 5:
                    return GPS_MODE_BDS_GLO;
                case 7:
                    return GPS_MODE_BDS_GPS_GLO;
                case 10:
                    return GPS_MODE_GPS_GAL;
                case 11:
                    return GPS_MODE_BDS_GPS_GAL;
                case 14:
                    return GPS_MODE_GPS_GLO_GAL;
                case 15:
                    return GPS_MODE_BDS_GPS_GAL_GLO;
            }
        }

        public static Internal.EnumLiteMap<E_DRONE_GPS_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneBaseParamModel.getDescriptor().getEnumTypes().get(1);
        }

        public static E_DRONE_GPS_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        E_DRONE_GPS_MODE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneBaseParamModel$ParameterType.class */
    public enum ParameterType implements ProtocolMessageEnum {
        PARAMETER_TYPE_UNKNOW(0),
        FCS_MAX_RADIUS_MSG(28),
        FCS_MAX_HEIGHT_MSG(27),
        FCS_MAX_DESCENT_SPEED_MSG(FCS_MAX_DESCENT_SPEED_MSG_VALUE),
        FCS_MAX_ASCENT_SPEED_MSG(1),
        FCS_BEGIN_MODE_MSG(25),
        FCS_MAX_HORIZONTAL_SPEED_MSG(34),
        FCS_ATTI_MODE_MSG(26),
        FCS_YAW_ANGLE_SENSITIVITY_MSG(22),
        FCS_PITCH_SENSITIVITY_MSG(21),
        FCS_ROLL_SENSITIVITY_MSG(20),
        FCS_THRUST_SENSITIVITY_MSG(19),
        FCS_ATTITUDE_SENSITIVITY_MSG(18),
        FCS_BRAKE_SENSITIVITY_MSG(17),
        FCS_YAW_TRIP_SENSITIVITY_MSG(16),
        FCS_RTK_LOCATION_ENABLE_MSG(9),
        FCS_RTK_SIGNAl_TYPE_MSG(8),
        FCS_RTK_COORDINATE_SYSTEM_MSG(7),
        FCS_AIRCRAFT_ACTIVATION_MSG(6),
        FCS_COORDINATED_TURN_MSG(FCS_COORDINATED_TURN_MSG_VALUE),
        FCS_GEAR_LEVEL_MSG(FCS_GEAR_LEVEL_MSG_VALUE),
        FCS_RC_LOST_ACTION_MSG(FCS_RC_LOST_ACTION_MSG_VALUE),
        FCS_VISION_LOCATION_STATUS_MSG(13),
        FCS_BUZZING_STATUS_MSG(FCS_BUZZING_STATUS_MSG_VALUE),
        FCS_SILENT_MODE_STATUS_MSG(FCS_SILENT_MODE_STATUS_MSG_VALUE),
        FCS_SMOOTH_GIMBAL_PITCH_RATE(FCS_SMOOTH_GIMBAL_PITCH_RATE_VALUE),
        FCS_NORMAL_GIMBAL_PITCH_RATE(FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE),
        FCS_SPORT_GIMBAL_PITCH_RATE(FCS_SPORT_GIMBAL_PITCH_RATE_VALUE),
        FCS_SMOOTH_GIMBAL_YAW_RATE(FCS_SMOOTH_GIMBAL_YAW_RATE_VALUE),
        FCS_NORMAL_GIMBAL_YAW_RATE(FCS_NORMAL_GIMBAL_YAW_RATE_VALUE),
        FCS_SPORT_GIMBAL_YAW_RATE(FCS_SPORT_GIMBAL_YAW_RATE_VALUE),
        FCS_EN_SUPER_CAP(FCS_EN_SUPER_CAP_VALUE),
        FCS_EN_GPS_MODE(FCS_EN_GPS_MODE_VALUE),
        FCS_SWITCH_GPS_MODE(FCS_SWITCH_GPS_MODE_VALUE),
        CAMERA_DEVICE_INFORMATION_MSG(CAMERA_DEVICE_INFORMATION_MSG_VALUE),
        CAMERA_STORAGE_TYPE_MSG(CAMERA_STORAGE_TYPE_MSG_VALUE),
        CAMERA_SD_STATUS_MSG(CAMERA_SD_STATUS_MSG_VALUE),
        CAMERA_MMC_STATUS_MSG(CAMERA_MMC_STATUS_MSG_VALUE),
        CAMERA_VIDEO_ENCODER_CONFIGON_MSG(CAMERA_VIDEO_ENCODER_CONFIGON_MSG_VALUE),
        CAMERA_VIDEO_SOURCE_CONFIGON_MSG(CAMERA_VIDEO_SOURCE_CONFIGON_MSG_VALUE),
        CAMERA_EXPOSURE_MODE_MSG(CAMERA_EXPOSURE_MODE_MSG_VALUE),
        CAMERA_WORK_MODE_MSG(CAMERA_WORK_MODE_MSG_VALUE),
        CAMERA_DISPLAY_MODE_MSG(CAMERA_DISPLAY_MODE_MSG_VALUE),
        CAMERA_TAKE_PHOTO_SETTINGS_MSG(CAMERA_TAKE_PHOTO_SETTINGS_MSG_VALUE),
        CAMERA_RECORD_SETTINGS_MSG(CAMERA_RECORD_SETTINGS_MSG_VALUE),
        CAMERA_LOCATION_METER_MSG(CAMERA_LOCATION_METER_MSG_VALUE),
        CAMERA_IMAGE_STYLE_MSG(CAMERA_IMAGE_STYLE_MSG_VALUE),
        CAMERA_WHITE_BALANCE_MSG(CAMERA_WHITE_BALANCE_MSG_VALUE),
        CAMERA_IMAGE_COLOR_MSG(CAMERA_IMAGE_COLOR_MSG_VALUE),
        CAMERA_IMAGE_EXPOSURE_MSG(CAMERA_IMAGE_EXPOSURE_MSG_VALUE),
        CAMERA_IMAGE_ISO_MSG(CAMERA_IMAGE_ISO_MSG_VALUE),
        CAMERA_AELOCK_MSG(CAMERA_AELOCK_MSG_VALUE),
        CAMERA_SHUTTER_SPEED_MSG(CAMERA_SHUTTER_SPEED_MSG_VALUE),
        CAMERA_SHUTTER_MODE_MSG(CAMERA_SHUTTER_MODE_MSG_VALUE),
        CAMERA_FOCUS_MODE(CAMERA_FOCUS_MODE_VALUE),
        CAMERA_IRIS_MSG(CAMERA_IRIS_MSG_VALUE),
        CAMERA_APERTURE_MSG(CAMERA_APERTURE_MSG_VALUE),
        CAMERA_ZOOM_FACTOR_MSG(CAMERA_ZOOM_FACTOR_MSG_VALUE),
        CAMERA_PATTERN_MSG(CAMERA_PATTERN_MSG_VALUE),
        CAMERA_PIV_MSG(CAMERA_PIV_MSG_VALUE),
        CAMERA_HDR_MSG(CAMERA_HDR_MSG_VALUE),
        CAMERA_DEHAZE_MSG(CAMERA_DEHAZE_MSG_VALUE),
        CAMERA_ROI_MSG(CAMERA_ROI_MSG_VALUE),
        CAMERA_ISO_MODE_MSG(CAMERA_ISO_MODE_MSG_VALUE),
        CAMERA_RECORD_PACKET_MSG(CAMERA_RECORD_PACKET_MSG_VALUE),
        CAMERA_WATER_MARK_MSG(CAMERA_WATER_MARK_MSG_VALUE),
        CAMERA_IR_COLOR_MSG(CAMERA_IR_COLOR_MSG_VALUE),
        CAMERA_IR_IMAGE_MODE_MSG(CAMERA_IR_IMAGE_MODE_MSG_VALUE),
        CAMERA_IR_ENHANCE_MSG(CAMERA_IR_ENHANCE_MSG_VALUE),
        CAMERA_IR_NR_MSG(CAMERA_IR_NR_MSG_VALUE),
        CAMERA_IR_GAIN_MSG(CAMERA_IR_GAIN_MSG_VALUE),
        CAMERA_IR_ISO_THERM_MSG(CAMERA_IR_ISO_THERM_MSG_VALUE),
        CAMERA_IR_TEMP_ATTR_MSG(CAMERA_IR_TEMP_ATTR_MSG_VALUE),
        CAMERA_IR_TEMP_ALARM_MSG(CAMERA_IR_TEMP_ALARM_MSG_VALUE),
        CAMERA_IR_TEMP_EMIT_MSG(CAMERA_IR_TEMP_EMIT_MSG_VALUE),
        CAMERA_TAKE_PHOTO_MODE_MSG(CAMERA_TAKE_PHOTO_MODE_MSG_VALUE),
        CAMERA_PHOTO_RES_MSG(CAMERA_PHOTO_RES_MSG_VALUE),
        CAMERA_VIDEO_RES_MSG(CAMERA_VIDEO_RES_MSG_VALUE),
        CAMERA_PHOTO_FILE_FORMAT(CAMERA_PHOTO_FILE_FORMAT_VALUE),
        CAMERA_TAKE_PHOTO_AEB_COUNT(CAMERA_TAKE_PHOTO_AEB_COUNT_VALUE),
        CAMERA_TAKE_PHOTO_BUST_COUNT(CAMERA_TAKE_PHOTO_BUST_COUNT_VALUE),
        CAMERA_TAKE_PHOTO_TIME_LAPSE(CAMERA_TAKE_PHOTO_TIME_LAPSE_VALUE),
        CAMERA_RECORD_FILE_FORMAT(CAMERA_RECORD_FILE_FORMAT_VALUE),
        CAMERA_RECORD_ENCODE_FORMAT(CAMERA_RECORD_ENCODE_FORMAT_VALUE),
        CAMERA_SUBTITLE_KEY(CAMERA_SUBTITLE_KEY_VALUE),
        CAMERA_GET_BASE_PARAM_MSG(CAMERA_GET_BASE_PARAM_MSG_VALUE),
        CAMERA_ANTIFLICKER_MSG(CAMERA_ANTIFLICKER_MSG_VALUE),
        CAMERA_TURN_OFF_ARM_LIGHT_MSG(CAMERA_TURN_OFF_ARM_LIGHT_MSG_VALUE),
        CAMERA_PICTURE_STORAGE_TYPE_MSG(CAMERA_PICTURE_STORAGE_TYPE_MSG_VALUE),
        CAMERA_VIDEO_STORAGE_TYPE_MSG(CAMERA_VIDEO_STORAGE_TYPE_MSG_VALUE),
        CAMERA_LINK_ZOOM_SWITCH(CAMERA_LINK_ZOOM_SWITCH_VALUE),
        CAMERA_SMOOTH_ZOOM_MSG(CAMERA_SMOOTH_ZOOM_MSG_VALUE),
        CAMERA_AF_METER_MODE(CAMERA_AF_METER_MODE_VALUE),
        CAMERA_FOCUS_SPOT_AREA(CAMERA_FOCUS_SPOT_AREA_VALUE),
        CAMERA_MF_OBJECT_DISTANCE(CAMERA_MF_OBJECT_DISTANCE_VALUE),
        CAMERA_AF_ASSIST_FOCUS_ENABLE(CAMERA_AF_ASSIST_FOCUS_ENABLE_VALUE),
        CAMERA_MF_ASSIST_FOCUS_ENABLE(CAMERA_MF_ASSIST_FOCUS_ENABLE_VALUE),
        CAMERA_VISUAL_TRANSFER(CAMERA_VISUAL_TRANSFER_VALUE),
        CAMERA_WORK_MODE_NEW_MSG(CAMERA_WORK_MODE_NEW_MSG_VALUE),
        CAMERA_WORK_MODE_TAKE_PHOTO_MSG(CAMERA_WORK_MODE_TAKE_PHOTO_MSG_VALUE),
        CAMERA_WORK_MODE_VIDEO_MSG(CAMERA_WORK_MODE_VIDEO_MSG_VALUE),
        CAMERA_IMAGE_STYLE_TYPE_MSG(CAMERA_IMAGE_STYLE_TYPE_MSG_VALUE),
        CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG(CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG_VALUE),
        CAMERA_IMAGE_STYLE_CONTRAST_MSG(CAMERA_IMAGE_STYLE_CONTRAST_MSG_VALUE),
        CAMERA_IMAGE_STYLE_SATURATION_MSG(CAMERA_IMAGE_STYLE_SATURATION_MSG_VALUE),
        CAMERA_IMAGE_STYLE_HUE_MSG(CAMERA_IMAGE_STYLE_HUE_MSG_VALUE),
        CAMERA_IMAGE_STYLE_SHARPNESS_MSG(CAMERA_IMAGE_STYLE_SHARPNESS_MSG_VALUE),
        CAMERA_WHITE_BALANCE_TYPE_MSG(CAMERA_WHITE_BALANCE_TYPE_MSG_VALUE),
        CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG(CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG_VALUE),
        CAMERA_PIV_ENABLE_MSG(CAMERA_PIV_ENABLE_MSG_VALUE),
        CAMERA_PIV_INTERVAL_MSG(CAMERA_PIV_INTERVAL_MSG_VALUE),
        CAMERA_DEHAZE_ENABLE_MSG(CAMERA_DEHAZE_ENABLE_MSG_VALUE),
        CAMERA_DEHAZE_STRENGTH_MSG(CAMERA_DEHAZE_STRENGTH_MSG_VALUE),
        CAMERA_IR_IMAGE_MODE_TYPE_MSG(CAMERA_IR_IMAGE_MODE_TYPE_MSG_VALUE),
        CAMERA_IR_IMAGE_MODE_CONTRAST_MSG(CAMERA_IR_IMAGE_MODE_CONTRAST_MSG_VALUE),
        CAMERA_IR_IMAGE_MODE_LUM_MSG(CAMERA_IR_IMAGE_MODE_LUM_MSG_VALUE),
        CAMERA_IR_ENHANCE_ENABLE_MSG(CAMERA_IR_ENHANCE_ENABLE_MSG_VALUE),
        CAMERA_IR_ENHANCE_STRENGTH_MSG(CAMERA_IR_ENHANCE_STRENGTH_MSG_VALUE),
        CAMERA_IR_TEMP_ATTR_TYPE_MSG(CAMERA_IR_TEMP_ATTR_TYPE_MSG_VALUE),
        CAMERA_IR_TEMP_ATTR_TOUCH_MSG(CAMERA_IR_TEMP_ATTR_TOUCH_MSG_VALUE),
        CAMERA_IR_TEMP_ATTR_REGION_MSG(CAMERA_IR_TEMP_ATTR_REGION_MSG_VALUE),
        CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG(CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG_VALUE),
        CAMERA_IR_TEMP_ALARM_ENABLE_MSG(CAMERA_IR_TEMP_ALARM_ENABLE_MSG_VALUE),
        CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG(CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG_VALUE),
        CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG(CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG_VALUE),
        CAMERA_ELECTRONIC_ANTI_SHAKING_MSG(CAMERA_ELECTRONIC_ANTI_SHAKING_MSG_VALUE),
        CAMERA_SAVE_MAP_TASK_NAME(CAMERA_SAVE_MAP_TASK_NAME_VALUE),
        CAMERA_SAVE_MAP_USER_DIR_NAME(CAMERA_SAVE_MAP_USER_DIR_NAME_VALUE),
        CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG(CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG_VALUE),
        CAMERA_TYPE_ENCRYPT_ENABLE(CAMERA_TYPE_ENCRYPT_ENABLE_VALUE),
        CAMERA_DEBUG_EVENT(CAMERA_DEBUG_EVENT_VALUE),
        CAMERA_RECORD_ENABLE(CAMERA_RECORD_ENABLE_VALUE),
        CAMERA_RECORD_FPS(CAMERA_RECORD_FPS_VALUE),
        CAMERA_RECORD_DURATION(CAMERA_RECORD_DURATION_VALUE),
        CAMERA_RECORD_NUMBER(CAMERA_RECORD_NUMBER_VALUE),
        CAMERA_CAPABILITY_VERSION(CAMERA_CAPABILITY_VERSION_VALUE),
        CAMERA_ENABLE(CAMERA_ENABLE_VALUE),
        CAMERA_WATERMARK_GPS_ENABLE(CAMERA_WATERMARK_GPS_ENABLE_VALUE),
        CAMERA_WATERMARK_SN_ENABLE(CAMERA_WATERMARK_SN_ENABLE_VALUE),
        CAMERA_VISUAL_ENABLE(CAMERA_VISUAL_ENABLE_VALUE),
        CAMERA_ULTRA_PIXEL_ENABLE(CAMERA_ULTRA_PIXEL_ENABLE_VALUE),
        CAMERA_TRANSFER_PAYLOAD_TYPE(CAMERA_TRANSFER_PAYLOAD_TYPE_VALUE),
        CAMERA_PREVIEW_RESOLUTION(CAMERA_PREVIEW_RESOLUTION_VALUE),
        VISION_RADAR_DETECTION_MSG(VISION_RADAR_DETECTION_MSG_VALUE),
        VISION_BOTTOM_LED_STATUS_MSG(VISION_BOTTOM_LED_STATUS_MSG_VALUE),
        VISION_PERCEPTION_DATA_HEAD_MSG(VISION_PERCEPTION_DATA_HEAD_MSG_VALUE),
        VISION_PERCEPTION_DATA_REAR_MSG(VISION_PERCEPTION_DATA_REAR_MSG_VALUE),
        VISION_PERCEPTION_DATA_BOTTOM_MSG(VISION_PERCEPTION_DATA_BOTTOM_MSG_VALUE),
        VISION_PERCEPTION_DATA_RIGHT_MSG(VISION_PERCEPTION_DATA_RIGHT_MSG_VALUE),
        VISION_PERCEPTION_DATA_LEFT_MSG(VISION_PERCEPTION_DATA_LEFT_MSG_VALUE),
        VISION_PERCEPTION_DATA_TOP_MSG(VISION_PERCEPTION_DATA_TOP_MSG_VALUE),
        VISION_PERCEPTION_DATA_HEAD_KEY_MSG(VISION_PERCEPTION_DATA_HEAD_KEY_MSG_VALUE),
        VISION_PERCEPTION_DATA_REAR_KEY_MSG(VISION_PERCEPTION_DATA_REAR_KEY_MSG_VALUE),
        VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG(VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG_VALUE),
        VISION_PERCEPTION_DATA_RIGHT_KEY_MSG(VISION_PERCEPTION_DATA_RIGHT_KEY_MSG_VALUE),
        VISION_PERCEPTION_DATA_LEFT_KEY_MSG(VISION_PERCEPTION_DATA_LEFT_KEY_MSG_VALUE),
        VISION_PERCEPTION_DATA_TOP_KEY_MSG(VISION_PERCEPTION_DATA_TOP_KEY_MSG_VALUE),
        VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG(VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG_VALUE),
        FRONT_VISION_ORIGINAL_DATA_RECORD_HZ(FRONT_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE),
        REAR_VISION_ORIGINAL_DATA_RECORD_HZ(REAR_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE),
        TOP_VISION_ORIGINAL_DATA_RECORD_HZ(TOP_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE),
        BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ(BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE),
        FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG(FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE),
        REAR_VISION_ORIGINAL_DATA_RECORD_FLAG(REAR_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE),
        TOP_VISION_ORIGINAL_DATA_RECORD_FLAG(TOP_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE),
        BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG(BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE),
        VISION_ORIGINAL_DATA_RECORD_CMD(VISION_ORIGINAL_DATA_RECORD_CMD_VALUE),
        BATTERY_LOW_BACK_ACTION_MSG(BATTERY_LOW_BACK_ACTION_MSG_VALUE),
        BACK_HEIGHT_MSG(BACK_HEIGHT_MSG_VALUE),
        BATTERY_LOW_WARNING_MSG(BATTERY_LOW_WARNING_MSG_VALUE),
        BATTERY_SERIOUS_LOW_WARNING_MSG(BATTERY_SERIOUS_LOW_WARNING_MSG_VALUE),
        BATTERY_SMART_LOW_POWER_MSG(BATTERY_SMART_LOW_POWER_MSG_VALUE),
        VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG(VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG_VALUE),
        VISION_TOP_OBSTACLE_AVOIDANCE_MSG(VISION_TOP_OBSTACLE_AVOIDANCE_MSG_VALUE),
        VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG(VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG_VALUE),
        VISION_HOROZONTAL_BRAKE_DISTANCE_MSG(VISION_HOROZONTAL_BRAKE_DISTANCE_MSG_VALUE),
        VISION_TOP_BRAKE_DISTANCE_MSG(VISION_TOP_BRAKE_DISTANCE_MSG_VALUE),
        VISION_BOTTOM_BRAKE_DISTANCE_MSG(VISION_BOTTOM_BRAKE_DISTANCE_MSG_VALUE),
        VISION_HOROZONTAL_WARNING_DISTANCE_MSG(VISION_HOROZONTAL_WARNING_DISTANCE_MSG_VALUE),
        VISION_TOP_WARNING_DISTANCE_MSG(VISION_TOP_WARNING_DISTANCE_MSG_VALUE),
        VISION_BOTTOM_WARNING_DISTANCE_MSG(VISION_BOTTOM_WARNING_DISTANCE_MSG_VALUE),
        FCS_APAS_MODE_EN(FCS_APAS_MODE_EN_VALUE),
        MISSION_MANAGER_RADAR_FUSION(MISSION_MANAGER_RADAR_FUSION_VALUE),
        MISSION_MANAGER_PERCISE_LAND_ENABLE(MISSION_MANAGER_PERCISE_LAND_ENABLE_VALUE),
        MISSION_MANAGER_RETURN_OBS_ENABLE(MISSION_MANAGER_RETURN_OBS_ENABLE_VALUE),
        AUTONOMY_MIF_WORK_STATUS_MSG(20481),
        AUTONOMY_MIF_BAG_RECORD_ENABLE(20482),
        BATTERY_DISCHARGE_DAY_MSG(BATTERY_DISCHARGE_DAY_MSG_VALUE),
        BATTERY_DISCHARGE_COUNT_MSG(BATTERY_DISCHARGE_COUNT_MSG_VALUE),
        BATTERY_PROTECTION_MSG(BATTERY_PROTECTION_MSG_VALUE),
        GIMBAL_WORK_MODE_MSG(GIMBAL_WORK_MODE_MSG_VALUE),
        GIMBAL_PITCH_SPEED_MSG(GIMBAL_PITCH_SPEED_MSG_VALUE),
        GIMBAL_PITCH_ANGLE_RANGE_MSG(GIMBAL_PITCH_ANGLE_RANGE_MSG_VALUE),
        GIMBAL_ROLL_ADJUST_ANGLE_MSG(GIMBAL_ROLL_ADJUST_ANGLE_MSG_VALUE),
        GIMBAL_PITCH_ADJUST_ANGLE_MSG(GIMBAL_PITCH_ADJUST_ANGLE_MSG_VALUE),
        GIMBAL_YAW_ADJUST_ANGLE_MSG(GIMBAL_YAW_ADJUST_ANGLE_MSG_VALUE),
        GIMBAL_LASER_RANGING_SWITCH(GIMBAL_LASER_RANGING_SWITCH_VALUE),
        RC_ROCKER_CONTROL_MODE_MSG(28673),
        AIRLINK_BAND_MODE_MSG(28676),
        AIRLINK_VIDEO_TRANSMISSION_MODE_MSG(28677),
        AIRLINK_FCC_CE_MODE_MSG(28678),
        AIRLINK_FAST_PAIR_SWITCH(28679),
        SYSTEM_MANAGER_DRONE_CUSTOM_NAME(32769),
        SYSTEM_MANAGER_STATUS_REPORT_CONTROL_SW(32770),
        PLANNER_BAG_RECORD_ENABLE(36865),
        RADAR_CALIB_STATE(40961),
        UNRECOGNIZED(-1);

        public static final int PARAMETER_TYPE_UNKNOW_VALUE = 0;
        public static final int FCS_MAX_RADIUS_MSG_VALUE = 28;
        public static final int FCS_MAX_HEIGHT_MSG_VALUE = 27;
        public static final int FCS_MAX_DESCENT_SPEED_MSG_VALUE = 148;
        public static final int FCS_MAX_ASCENT_SPEED_MSG_VALUE = 1;
        public static final int FCS_BEGIN_MODE_MSG_VALUE = 25;
        public static final int FCS_MAX_HORIZONTAL_SPEED_MSG_VALUE = 34;
        public static final int FCS_ATTI_MODE_MSG_VALUE = 26;
        public static final int FCS_YAW_ANGLE_SENSITIVITY_MSG_VALUE = 22;
        public static final int FCS_PITCH_SENSITIVITY_MSG_VALUE = 21;
        public static final int FCS_ROLL_SENSITIVITY_MSG_VALUE = 20;
        public static final int FCS_THRUST_SENSITIVITY_MSG_VALUE = 19;
        public static final int FCS_ATTITUDE_SENSITIVITY_MSG_VALUE = 18;
        public static final int FCS_BRAKE_SENSITIVITY_MSG_VALUE = 17;
        public static final int FCS_YAW_TRIP_SENSITIVITY_MSG_VALUE = 16;
        public static final int FCS_RTK_LOCATION_ENABLE_MSG_VALUE = 9;
        public static final int FCS_RTK_SIGNAl_TYPE_MSG_VALUE = 8;
        public static final int FCS_RTK_COORDINATE_SYSTEM_MSG_VALUE = 7;
        public static final int FCS_AIRCRAFT_ACTIVATION_MSG_VALUE = 6;
        public static final int FCS_COORDINATED_TURN_MSG_VALUE = 147;
        public static final int FCS_GEAR_LEVEL_MSG_VALUE = 145;
        public static final int FCS_RC_LOST_ACTION_MSG_VALUE = 146;
        public static final int FCS_VISION_LOCATION_STATUS_MSG_VALUE = 13;
        public static final int FCS_BUZZING_STATUS_MSG_VALUE = 300;
        public static final int FCS_SILENT_MODE_STATUS_MSG_VALUE = 165;
        public static final int FCS_SMOOTH_GIMBAL_PITCH_RATE_VALUE = 159;
        public static final int FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE = 160;
        public static final int FCS_SPORT_GIMBAL_PITCH_RATE_VALUE = 161;
        public static final int FCS_SMOOTH_GIMBAL_YAW_RATE_VALUE = 162;
        public static final int FCS_NORMAL_GIMBAL_YAW_RATE_VALUE = 163;
        public static final int FCS_SPORT_GIMBAL_YAW_RATE_VALUE = 164;
        public static final int FCS_EN_SUPER_CAP_VALUE = 167;
        public static final int FCS_EN_GPS_MODE_VALUE = 168;
        public static final int FCS_SWITCH_GPS_MODE_VALUE = 169;
        public static final int CAMERA_DEVICE_INFORMATION_MSG_VALUE = 4097;
        public static final int CAMERA_STORAGE_TYPE_MSG_VALUE = 4098;
        public static final int CAMERA_SD_STATUS_MSG_VALUE = 4099;
        public static final int CAMERA_MMC_STATUS_MSG_VALUE = 4100;
        public static final int CAMERA_VIDEO_ENCODER_CONFIGON_MSG_VALUE = 4101;
        public static final int CAMERA_VIDEO_SOURCE_CONFIGON_MSG_VALUE = 4102;
        public static final int CAMERA_EXPOSURE_MODE_MSG_VALUE = 4103;
        public static final int CAMERA_WORK_MODE_MSG_VALUE = 4104;
        public static final int CAMERA_DISPLAY_MODE_MSG_VALUE = 4105;
        public static final int CAMERA_TAKE_PHOTO_SETTINGS_MSG_VALUE = 4106;
        public static final int CAMERA_RECORD_SETTINGS_MSG_VALUE = 4107;
        public static final int CAMERA_LOCATION_METER_MSG_VALUE = 4108;
        public static final int CAMERA_IMAGE_STYLE_MSG_VALUE = 4109;
        public static final int CAMERA_WHITE_BALANCE_MSG_VALUE = 4110;
        public static final int CAMERA_IMAGE_COLOR_MSG_VALUE = 4111;
        public static final int CAMERA_IMAGE_EXPOSURE_MSG_VALUE = 4112;
        public static final int CAMERA_IMAGE_ISO_MSG_VALUE = 4113;
        public static final int CAMERA_AELOCK_MSG_VALUE = 4114;
        public static final int CAMERA_SHUTTER_SPEED_MSG_VALUE = 4115;
        public static final int CAMERA_SHUTTER_MODE_MSG_VALUE = 4116;
        public static final int CAMERA_FOCUS_MODE_VALUE = 4117;
        public static final int CAMERA_IRIS_MSG_VALUE = 4118;
        public static final int CAMERA_APERTURE_MSG_VALUE = 4119;
        public static final int CAMERA_ZOOM_FACTOR_MSG_VALUE = 4120;
        public static final int CAMERA_PATTERN_MSG_VALUE = 4121;
        public static final int CAMERA_PIV_MSG_VALUE = 4122;
        public static final int CAMERA_HDR_MSG_VALUE = 4123;
        public static final int CAMERA_DEHAZE_MSG_VALUE = 4124;
        public static final int CAMERA_ROI_MSG_VALUE = 4125;
        public static final int CAMERA_ISO_MODE_MSG_VALUE = 4126;
        public static final int CAMERA_RECORD_PACKET_MSG_VALUE = 4127;
        public static final int CAMERA_WATER_MARK_MSG_VALUE = 4128;
        public static final int CAMERA_IR_COLOR_MSG_VALUE = 4129;
        public static final int CAMERA_IR_IMAGE_MODE_MSG_VALUE = 4130;
        public static final int CAMERA_IR_ENHANCE_MSG_VALUE = 4131;
        public static final int CAMERA_IR_NR_MSG_VALUE = 4132;
        public static final int CAMERA_IR_GAIN_MSG_VALUE = 4133;
        public static final int CAMERA_IR_ISO_THERM_MSG_VALUE = 4134;
        public static final int CAMERA_IR_TEMP_ATTR_MSG_VALUE = 4135;
        public static final int CAMERA_IR_TEMP_ALARM_MSG_VALUE = 4136;
        public static final int CAMERA_IR_TEMP_EMIT_MSG_VALUE = 4137;
        public static final int CAMERA_TAKE_PHOTO_MODE_MSG_VALUE = 4138;
        public static final int CAMERA_PHOTO_RES_MSG_VALUE = 4139;
        public static final int CAMERA_VIDEO_RES_MSG_VALUE = 4140;
        public static final int CAMERA_PHOTO_FILE_FORMAT_VALUE = 4141;
        public static final int CAMERA_TAKE_PHOTO_AEB_COUNT_VALUE = 4142;
        public static final int CAMERA_TAKE_PHOTO_BUST_COUNT_VALUE = 4143;
        public static final int CAMERA_TAKE_PHOTO_TIME_LAPSE_VALUE = 4144;
        public static final int CAMERA_RECORD_FILE_FORMAT_VALUE = 4145;
        public static final int CAMERA_RECORD_ENCODE_FORMAT_VALUE = 4146;
        public static final int CAMERA_SUBTITLE_KEY_VALUE = 4147;
        public static final int CAMERA_GET_BASE_PARAM_MSG_VALUE = 4148;
        public static final int CAMERA_ANTIFLICKER_MSG_VALUE = 4149;
        public static final int CAMERA_TURN_OFF_ARM_LIGHT_MSG_VALUE = 4150;
        public static final int CAMERA_PICTURE_STORAGE_TYPE_MSG_VALUE = 4151;
        public static final int CAMERA_VIDEO_STORAGE_TYPE_MSG_VALUE = 4152;
        public static final int CAMERA_LINK_ZOOM_SWITCH_VALUE = 4153;
        public static final int CAMERA_SMOOTH_ZOOM_MSG_VALUE = 4154;
        public static final int CAMERA_AF_METER_MODE_VALUE = 4155;
        public static final int CAMERA_FOCUS_SPOT_AREA_VALUE = 4156;
        public static final int CAMERA_MF_OBJECT_DISTANCE_VALUE = 4157;
        public static final int CAMERA_AF_ASSIST_FOCUS_ENABLE_VALUE = 4158;
        public static final int CAMERA_MF_ASSIST_FOCUS_ENABLE_VALUE = 4159;
        public static final int CAMERA_VISUAL_TRANSFER_VALUE = 4160;
        public static final int CAMERA_WORK_MODE_NEW_MSG_VALUE = 4161;
        public static final int CAMERA_WORK_MODE_TAKE_PHOTO_MSG_VALUE = 4162;
        public static final int CAMERA_WORK_MODE_VIDEO_MSG_VALUE = 4163;
        public static final int CAMERA_IMAGE_STYLE_TYPE_MSG_VALUE = 4164;
        public static final int CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG_VALUE = 4165;
        public static final int CAMERA_IMAGE_STYLE_CONTRAST_MSG_VALUE = 4166;
        public static final int CAMERA_IMAGE_STYLE_SATURATION_MSG_VALUE = 4167;
        public static final int CAMERA_IMAGE_STYLE_HUE_MSG_VALUE = 4168;
        public static final int CAMERA_IMAGE_STYLE_SHARPNESS_MSG_VALUE = 4169;
        public static final int CAMERA_WHITE_BALANCE_TYPE_MSG_VALUE = 4170;
        public static final int CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG_VALUE = 4171;
        public static final int CAMERA_PIV_ENABLE_MSG_VALUE = 4172;
        public static final int CAMERA_PIV_INTERVAL_MSG_VALUE = 4173;
        public static final int CAMERA_DEHAZE_ENABLE_MSG_VALUE = 4174;
        public static final int CAMERA_DEHAZE_STRENGTH_MSG_VALUE = 4175;
        public static final int CAMERA_IR_IMAGE_MODE_TYPE_MSG_VALUE = 4176;
        public static final int CAMERA_IR_IMAGE_MODE_CONTRAST_MSG_VALUE = 4177;
        public static final int CAMERA_IR_IMAGE_MODE_LUM_MSG_VALUE = 4178;
        public static final int CAMERA_IR_ENHANCE_ENABLE_MSG_VALUE = 4179;
        public static final int CAMERA_IR_ENHANCE_STRENGTH_MSG_VALUE = 4180;
        public static final int CAMERA_IR_TEMP_ATTR_TYPE_MSG_VALUE = 4181;
        public static final int CAMERA_IR_TEMP_ATTR_TOUCH_MSG_VALUE = 4182;
        public static final int CAMERA_IR_TEMP_ATTR_REGION_MSG_VALUE = 4183;
        public static final int CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG_VALUE = 4184;
        public static final int CAMERA_IR_TEMP_ALARM_ENABLE_MSG_VALUE = 4185;
        public static final int CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG_VALUE = 4186;
        public static final int CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG_VALUE = 4187;
        public static final int CAMERA_ELECTRONIC_ANTI_SHAKING_MSG_VALUE = 4188;
        public static final int CAMERA_SAVE_MAP_TASK_NAME_VALUE = 4189;
        public static final int CAMERA_SAVE_MAP_USER_DIR_NAME_VALUE = 4190;
        public static final int CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG_VALUE = 4191;
        public static final int CAMERA_TYPE_ENCRYPT_ENABLE_VALUE = 4192;
        public static final int CAMERA_DEBUG_EVENT_VALUE = 4193;
        public static final int CAMERA_RECORD_ENABLE_VALUE = 4194;
        public static final int CAMERA_RECORD_FPS_VALUE = 4195;
        public static final int CAMERA_RECORD_DURATION_VALUE = 4196;
        public static final int CAMERA_RECORD_NUMBER_VALUE = 4197;
        public static final int CAMERA_CAPABILITY_VERSION_VALUE = 4198;
        public static final int CAMERA_ENABLE_VALUE = 4199;
        public static final int CAMERA_WATERMARK_GPS_ENABLE_VALUE = 4200;
        public static final int CAMERA_WATERMARK_SN_ENABLE_VALUE = 4201;
        public static final int CAMERA_VISUAL_ENABLE_VALUE = 4202;
        public static final int CAMERA_ULTRA_PIXEL_ENABLE_VALUE = 4203;
        public static final int CAMERA_TRANSFER_PAYLOAD_TYPE_VALUE = 4204;
        public static final int CAMERA_PREVIEW_RESOLUTION_VALUE = 4205;
        public static final int VISION_RADAR_DETECTION_MSG_VALUE = 8202;
        public static final int VISION_BOTTOM_LED_STATUS_MSG_VALUE = 8203;
        public static final int VISION_PERCEPTION_DATA_HEAD_MSG_VALUE = 8205;
        public static final int VISION_PERCEPTION_DATA_REAR_MSG_VALUE = 8206;
        public static final int VISION_PERCEPTION_DATA_BOTTOM_MSG_VALUE = 8207;
        public static final int VISION_PERCEPTION_DATA_RIGHT_MSG_VALUE = 8208;
        public static final int VISION_PERCEPTION_DATA_LEFT_MSG_VALUE = 8209;
        public static final int VISION_PERCEPTION_DATA_TOP_MSG_VALUE = 8210;
        public static final int VISION_PERCEPTION_DATA_HEAD_KEY_MSG_VALUE = 8211;
        public static final int VISION_PERCEPTION_DATA_REAR_KEY_MSG_VALUE = 8212;
        public static final int VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG_VALUE = 8213;
        public static final int VISION_PERCEPTION_DATA_RIGHT_KEY_MSG_VALUE = 8214;
        public static final int VISION_PERCEPTION_DATA_LEFT_KEY_MSG_VALUE = 8215;
        public static final int VISION_PERCEPTION_DATA_TOP_KEY_MSG_VALUE = 8216;
        public static final int VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG_VALUE = 8217;
        public static final int FRONT_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE = 8448;
        public static final int REAR_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE = 8449;
        public static final int TOP_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE = 8450;
        public static final int BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE = 8451;
        public static final int FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE = 8452;
        public static final int REAR_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE = 8453;
        public static final int TOP_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE = 8454;
        public static final int BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE = 8455;
        public static final int VISION_ORIGINAL_DATA_RECORD_CMD_VALUE = 8456;
        public static final int BATTERY_LOW_BACK_ACTION_MSG_VALUE = 16385;
        public static final int BACK_HEIGHT_MSG_VALUE = 16386;
        public static final int BATTERY_LOW_WARNING_MSG_VALUE = 16387;
        public static final int BATTERY_SERIOUS_LOW_WARNING_MSG_VALUE = 16388;
        public static final int BATTERY_SMART_LOW_POWER_MSG_VALUE = 16389;
        public static final int VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG_VALUE = 16390;
        public static final int VISION_TOP_OBSTACLE_AVOIDANCE_MSG_VALUE = 16391;
        public static final int VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG_VALUE = 16392;
        public static final int VISION_HOROZONTAL_BRAKE_DISTANCE_MSG_VALUE = 16393;
        public static final int VISION_TOP_BRAKE_DISTANCE_MSG_VALUE = 16394;
        public static final int VISION_BOTTOM_BRAKE_DISTANCE_MSG_VALUE = 16395;
        public static final int VISION_HOROZONTAL_WARNING_DISTANCE_MSG_VALUE = 16396;
        public static final int VISION_TOP_WARNING_DISTANCE_MSG_VALUE = 16397;
        public static final int VISION_BOTTOM_WARNING_DISTANCE_MSG_VALUE = 16398;
        public static final int FCS_APAS_MODE_EN_VALUE = 16399;
        public static final int MISSION_MANAGER_RADAR_FUSION_VALUE = 16404;
        public static final int MISSION_MANAGER_PERCISE_LAND_ENABLE_VALUE = 16405;
        public static final int MISSION_MANAGER_RETURN_OBS_ENABLE_VALUE = 16406;
        public static final int AUTONOMY_MIF_WORK_STATUS_MSG_VALUE = 20481;
        public static final int AUTONOMY_MIF_BAG_RECORD_ENABLE_VALUE = 20482;
        public static final int BATTERY_DISCHARGE_DAY_MSG_VALUE = 24577;
        public static final int BATTERY_DISCHARGE_COUNT_MSG_VALUE = 24578;
        public static final int BATTERY_PROTECTION_MSG_VALUE = 24579;
        public static final int GIMBAL_WORK_MODE_MSG_VALUE = 24832;
        public static final int GIMBAL_PITCH_SPEED_MSG_VALUE = 24833;
        public static final int GIMBAL_PITCH_ANGLE_RANGE_MSG_VALUE = 24834;
        public static final int GIMBAL_ROLL_ADJUST_ANGLE_MSG_VALUE = 24835;
        public static final int GIMBAL_PITCH_ADJUST_ANGLE_MSG_VALUE = 24836;
        public static final int GIMBAL_YAW_ADJUST_ANGLE_MSG_VALUE = 24837;
        public static final int GIMBAL_LASER_RANGING_SWITCH_VALUE = 24838;
        public static final int RC_ROCKER_CONTROL_MODE_MSG_VALUE = 28673;
        public static final int AIRLINK_BAND_MODE_MSG_VALUE = 28676;
        public static final int AIRLINK_VIDEO_TRANSMISSION_MODE_MSG_VALUE = 28677;
        public static final int AIRLINK_FCC_CE_MODE_MSG_VALUE = 28678;
        public static final int AIRLINK_FAST_PAIR_SWITCH_VALUE = 28679;
        public static final int SYSTEM_MANAGER_DRONE_CUSTOM_NAME_VALUE = 32769;
        public static final int SYSTEM_MANAGER_STATUS_REPORT_CONTROL_SW_VALUE = 32770;
        public static final int PLANNER_BAG_RECORD_ENABLE_VALUE = 36865;
        public static final int RADAR_CALIB_STATE_VALUE = 40961;
        private static final Internal.EnumLiteMap<ParameterType> internalValueMap = new Internal.EnumLiteMap<ParameterType>() { // from class: autel.protocol.DroneBaseParamModel.ParameterType.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ParameterType m4885findValueByNumber(int i) {
                return ParameterType.forNumber(i);
            }
        };
        private static final ParameterType[] VALUES = values();
        private final int value;

        @Deprecated
        public static ParameterType valueOf(int i) {
            return forNumber(i);
        }

        public static ParameterType forNumber(int i) {
            if (i == 0) {
                return PARAMETER_TYPE_UNKNOW;
            }
            if (i == 1) {
                return FCS_MAX_ASCENT_SPEED_MSG;
            }
            if (i == 8202) {
                return VISION_RADAR_DETECTION_MSG;
            }
            if (i == 8203) {
                return VISION_BOTTOM_LED_STATUS_MSG;
            }
            switch (i) {
                case 6:
                    return FCS_AIRCRAFT_ACTIVATION_MSG;
                case 7:
                    return FCS_RTK_COORDINATE_SYSTEM_MSG;
                case 8:
                    return FCS_RTK_SIGNAl_TYPE_MSG;
                case 9:
                    return FCS_RTK_LOCATION_ENABLE_MSG;
                default:
                    switch (i) {
                        case 13:
                            return FCS_VISION_LOCATION_STATUS_MSG;
                        case 34:
                            return FCS_MAX_HORIZONTAL_SPEED_MSG;
                        case FCS_BUZZING_STATUS_MSG_VALUE:
                            return FCS_BUZZING_STATUS_MSG;
                        case CAMERA_DEVICE_INFORMATION_MSG_VALUE:
                            return CAMERA_DEVICE_INFORMATION_MSG;
                        case CAMERA_STORAGE_TYPE_MSG_VALUE:
                            return CAMERA_STORAGE_TYPE_MSG;
                        case CAMERA_SD_STATUS_MSG_VALUE:
                            return CAMERA_SD_STATUS_MSG;
                        case CAMERA_MMC_STATUS_MSG_VALUE:
                            return CAMERA_MMC_STATUS_MSG;
                        case CAMERA_VIDEO_ENCODER_CONFIGON_MSG_VALUE:
                            return CAMERA_VIDEO_ENCODER_CONFIGON_MSG;
                        case CAMERA_VIDEO_SOURCE_CONFIGON_MSG_VALUE:
                            return CAMERA_VIDEO_SOURCE_CONFIGON_MSG;
                        case CAMERA_EXPOSURE_MODE_MSG_VALUE:
                            return CAMERA_EXPOSURE_MODE_MSG;
                        case CAMERA_WORK_MODE_MSG_VALUE:
                            return CAMERA_WORK_MODE_MSG;
                        case CAMERA_DISPLAY_MODE_MSG_VALUE:
                            return CAMERA_DISPLAY_MODE_MSG;
                        case CAMERA_TAKE_PHOTO_SETTINGS_MSG_VALUE:
                            return CAMERA_TAKE_PHOTO_SETTINGS_MSG;
                        case CAMERA_RECORD_SETTINGS_MSG_VALUE:
                            return CAMERA_RECORD_SETTINGS_MSG;
                        case CAMERA_LOCATION_METER_MSG_VALUE:
                            return CAMERA_LOCATION_METER_MSG;
                        case CAMERA_IMAGE_STYLE_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_MSG;
                        case CAMERA_WHITE_BALANCE_MSG_VALUE:
                            return CAMERA_WHITE_BALANCE_MSG;
                        case CAMERA_IMAGE_COLOR_MSG_VALUE:
                            return CAMERA_IMAGE_COLOR_MSG;
                        case CAMERA_IMAGE_EXPOSURE_MSG_VALUE:
                            return CAMERA_IMAGE_EXPOSURE_MSG;
                        case CAMERA_IMAGE_ISO_MSG_VALUE:
                            return CAMERA_IMAGE_ISO_MSG;
                        case CAMERA_AELOCK_MSG_VALUE:
                            return CAMERA_AELOCK_MSG;
                        case CAMERA_SHUTTER_SPEED_MSG_VALUE:
                            return CAMERA_SHUTTER_SPEED_MSG;
                        case CAMERA_SHUTTER_MODE_MSG_VALUE:
                            return CAMERA_SHUTTER_MODE_MSG;
                        case CAMERA_FOCUS_MODE_VALUE:
                            return CAMERA_FOCUS_MODE;
                        case CAMERA_IRIS_MSG_VALUE:
                            return CAMERA_IRIS_MSG;
                        case CAMERA_APERTURE_MSG_VALUE:
                            return CAMERA_APERTURE_MSG;
                        case CAMERA_ZOOM_FACTOR_MSG_VALUE:
                            return CAMERA_ZOOM_FACTOR_MSG;
                        case CAMERA_PATTERN_MSG_VALUE:
                            return CAMERA_PATTERN_MSG;
                        case CAMERA_PIV_MSG_VALUE:
                            return CAMERA_PIV_MSG;
                        case CAMERA_HDR_MSG_VALUE:
                            return CAMERA_HDR_MSG;
                        case CAMERA_DEHAZE_MSG_VALUE:
                            return CAMERA_DEHAZE_MSG;
                        case CAMERA_ROI_MSG_VALUE:
                            return CAMERA_ROI_MSG;
                        case CAMERA_ISO_MODE_MSG_VALUE:
                            return CAMERA_ISO_MODE_MSG;
                        case CAMERA_RECORD_PACKET_MSG_VALUE:
                            return CAMERA_RECORD_PACKET_MSG;
                        case CAMERA_WATER_MARK_MSG_VALUE:
                            return CAMERA_WATER_MARK_MSG;
                        case CAMERA_IR_COLOR_MSG_VALUE:
                            return CAMERA_IR_COLOR_MSG;
                        case CAMERA_IR_IMAGE_MODE_MSG_VALUE:
                            return CAMERA_IR_IMAGE_MODE_MSG;
                        case CAMERA_IR_ENHANCE_MSG_VALUE:
                            return CAMERA_IR_ENHANCE_MSG;
                        case CAMERA_IR_NR_MSG_VALUE:
                            return CAMERA_IR_NR_MSG;
                        case CAMERA_IR_GAIN_MSG_VALUE:
                            return CAMERA_IR_GAIN_MSG;
                        case CAMERA_IR_ISO_THERM_MSG_VALUE:
                            return CAMERA_IR_ISO_THERM_MSG;
                        case CAMERA_IR_TEMP_ATTR_MSG_VALUE:
                            return CAMERA_IR_TEMP_ATTR_MSG;
                        case CAMERA_IR_TEMP_ALARM_MSG_VALUE:
                            return CAMERA_IR_TEMP_ALARM_MSG;
                        case CAMERA_IR_TEMP_EMIT_MSG_VALUE:
                            return CAMERA_IR_TEMP_EMIT_MSG;
                        case CAMERA_TAKE_PHOTO_MODE_MSG_VALUE:
                            return CAMERA_TAKE_PHOTO_MODE_MSG;
                        case CAMERA_PHOTO_RES_MSG_VALUE:
                            return CAMERA_PHOTO_RES_MSG;
                        case CAMERA_VIDEO_RES_MSG_VALUE:
                            return CAMERA_VIDEO_RES_MSG;
                        case CAMERA_PHOTO_FILE_FORMAT_VALUE:
                            return CAMERA_PHOTO_FILE_FORMAT;
                        case CAMERA_TAKE_PHOTO_AEB_COUNT_VALUE:
                            return CAMERA_TAKE_PHOTO_AEB_COUNT;
                        case CAMERA_TAKE_PHOTO_BUST_COUNT_VALUE:
                            return CAMERA_TAKE_PHOTO_BUST_COUNT;
                        case CAMERA_TAKE_PHOTO_TIME_LAPSE_VALUE:
                            return CAMERA_TAKE_PHOTO_TIME_LAPSE;
                        case CAMERA_RECORD_FILE_FORMAT_VALUE:
                            return CAMERA_RECORD_FILE_FORMAT;
                        case CAMERA_RECORD_ENCODE_FORMAT_VALUE:
                            return CAMERA_RECORD_ENCODE_FORMAT;
                        case CAMERA_SUBTITLE_KEY_VALUE:
                            return CAMERA_SUBTITLE_KEY;
                        case CAMERA_GET_BASE_PARAM_MSG_VALUE:
                            return CAMERA_GET_BASE_PARAM_MSG;
                        case CAMERA_ANTIFLICKER_MSG_VALUE:
                            return CAMERA_ANTIFLICKER_MSG;
                        case CAMERA_TURN_OFF_ARM_LIGHT_MSG_VALUE:
                            return CAMERA_TURN_OFF_ARM_LIGHT_MSG;
                        case CAMERA_PICTURE_STORAGE_TYPE_MSG_VALUE:
                            return CAMERA_PICTURE_STORAGE_TYPE_MSG;
                        case CAMERA_VIDEO_STORAGE_TYPE_MSG_VALUE:
                            return CAMERA_VIDEO_STORAGE_TYPE_MSG;
                        case CAMERA_LINK_ZOOM_SWITCH_VALUE:
                            return CAMERA_LINK_ZOOM_SWITCH;
                        case CAMERA_SMOOTH_ZOOM_MSG_VALUE:
                            return CAMERA_SMOOTH_ZOOM_MSG;
                        case CAMERA_AF_METER_MODE_VALUE:
                            return CAMERA_AF_METER_MODE;
                        case CAMERA_FOCUS_SPOT_AREA_VALUE:
                            return CAMERA_FOCUS_SPOT_AREA;
                        case CAMERA_MF_OBJECT_DISTANCE_VALUE:
                            return CAMERA_MF_OBJECT_DISTANCE;
                        case CAMERA_AF_ASSIST_FOCUS_ENABLE_VALUE:
                            return CAMERA_AF_ASSIST_FOCUS_ENABLE;
                        case CAMERA_MF_ASSIST_FOCUS_ENABLE_VALUE:
                            return CAMERA_MF_ASSIST_FOCUS_ENABLE;
                        case CAMERA_VISUAL_TRANSFER_VALUE:
                            return CAMERA_VISUAL_TRANSFER;
                        case CAMERA_WORK_MODE_NEW_MSG_VALUE:
                            return CAMERA_WORK_MODE_NEW_MSG;
                        case CAMERA_WORK_MODE_TAKE_PHOTO_MSG_VALUE:
                            return CAMERA_WORK_MODE_TAKE_PHOTO_MSG;
                        case CAMERA_WORK_MODE_VIDEO_MSG_VALUE:
                            return CAMERA_WORK_MODE_VIDEO_MSG;
                        case CAMERA_IMAGE_STYLE_TYPE_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_TYPE_MSG;
                        case CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_BRIGHTNESS_MSG;
                        case CAMERA_IMAGE_STYLE_CONTRAST_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_CONTRAST_MSG;
                        case CAMERA_IMAGE_STYLE_SATURATION_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_SATURATION_MSG;
                        case CAMERA_IMAGE_STYLE_HUE_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_HUE_MSG;
                        case CAMERA_IMAGE_STYLE_SHARPNESS_MSG_VALUE:
                            return CAMERA_IMAGE_STYLE_SHARPNESS_MSG;
                        case CAMERA_WHITE_BALANCE_TYPE_MSG_VALUE:
                            return CAMERA_WHITE_BALANCE_TYPE_MSG;
                        case CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG_VALUE:
                            return CAMERA_WHITE_BALANCE_COLOR_TEMP_MSG;
                        case CAMERA_PIV_ENABLE_MSG_VALUE:
                            return CAMERA_PIV_ENABLE_MSG;
                        case CAMERA_PIV_INTERVAL_MSG_VALUE:
                            return CAMERA_PIV_INTERVAL_MSG;
                        case CAMERA_DEHAZE_ENABLE_MSG_VALUE:
                            return CAMERA_DEHAZE_ENABLE_MSG;
                        case CAMERA_DEHAZE_STRENGTH_MSG_VALUE:
                            return CAMERA_DEHAZE_STRENGTH_MSG;
                        case CAMERA_IR_IMAGE_MODE_TYPE_MSG_VALUE:
                            return CAMERA_IR_IMAGE_MODE_TYPE_MSG;
                        case CAMERA_IR_IMAGE_MODE_CONTRAST_MSG_VALUE:
                            return CAMERA_IR_IMAGE_MODE_CONTRAST_MSG;
                        case CAMERA_IR_IMAGE_MODE_LUM_MSG_VALUE:
                            return CAMERA_IR_IMAGE_MODE_LUM_MSG;
                        case CAMERA_IR_ENHANCE_ENABLE_MSG_VALUE:
                            return CAMERA_IR_ENHANCE_ENABLE_MSG;
                        case CAMERA_IR_ENHANCE_STRENGTH_MSG_VALUE:
                            return CAMERA_IR_ENHANCE_STRENGTH_MSG;
                        case CAMERA_IR_TEMP_ATTR_TYPE_MSG_VALUE:
                            return CAMERA_IR_TEMP_ATTR_TYPE_MSG;
                        case CAMERA_IR_TEMP_ATTR_TOUCH_MSG_VALUE:
                            return CAMERA_IR_TEMP_ATTR_TOUCH_MSG;
                        case CAMERA_IR_TEMP_ATTR_REGION_MSG_VALUE:
                            return CAMERA_IR_TEMP_ATTR_REGION_MSG;
                        case CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG_VALUE:
                            return CAMERA_IR_TEMP_ATTR_LIMITTEMP_MSG;
                        case CAMERA_IR_TEMP_ALARM_ENABLE_MSG_VALUE:
                            return CAMERA_IR_TEMP_ALARM_ENABLE_MSG;
                        case CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG_VALUE:
                            return CAMERA_IR_TEMP_ALARM_HOTTHRED_MSG;
                        case CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG_VALUE:
                            return CAMERA_IR_TEMP_ALARM_COLDTHRED_MSG;
                        case CAMERA_ELECTRONIC_ANTI_SHAKING_MSG_VALUE:
                            return CAMERA_ELECTRONIC_ANTI_SHAKING_MSG;
                        case CAMERA_SAVE_MAP_TASK_NAME_VALUE:
                            return CAMERA_SAVE_MAP_TASK_NAME;
                        case CAMERA_SAVE_MAP_USER_DIR_NAME_VALUE:
                            return CAMERA_SAVE_MAP_USER_DIR_NAME;
                        case CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG_VALUE:
                            return CAMERA_TYPE_ZOOM_FIXED_FACTOR_MSG;
                        case CAMERA_TYPE_ENCRYPT_ENABLE_VALUE:
                            return CAMERA_TYPE_ENCRYPT_ENABLE;
                        case CAMERA_DEBUG_EVENT_VALUE:
                            return CAMERA_DEBUG_EVENT;
                        case CAMERA_RECORD_ENABLE_VALUE:
                            return CAMERA_RECORD_ENABLE;
                        case CAMERA_RECORD_FPS_VALUE:
                            return CAMERA_RECORD_FPS;
                        case CAMERA_RECORD_DURATION_VALUE:
                            return CAMERA_RECORD_DURATION;
                        case CAMERA_RECORD_NUMBER_VALUE:
                            return CAMERA_RECORD_NUMBER;
                        case CAMERA_CAPABILITY_VERSION_VALUE:
                            return CAMERA_CAPABILITY_VERSION;
                        case CAMERA_ENABLE_VALUE:
                            return CAMERA_ENABLE;
                        case CAMERA_WATERMARK_GPS_ENABLE_VALUE:
                            return CAMERA_WATERMARK_GPS_ENABLE;
                        case CAMERA_WATERMARK_SN_ENABLE_VALUE:
                            return CAMERA_WATERMARK_SN_ENABLE;
                        case CAMERA_VISUAL_ENABLE_VALUE:
                            return CAMERA_VISUAL_ENABLE;
                        case CAMERA_ULTRA_PIXEL_ENABLE_VALUE:
                            return CAMERA_ULTRA_PIXEL_ENABLE;
                        case CAMERA_TRANSFER_PAYLOAD_TYPE_VALUE:
                            return CAMERA_TRANSFER_PAYLOAD_TYPE;
                        case CAMERA_PREVIEW_RESOLUTION_VALUE:
                            return CAMERA_PREVIEW_RESOLUTION;
                        case FRONT_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE:
                            return FRONT_VISION_ORIGINAL_DATA_RECORD_HZ;
                        case REAR_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE:
                            return REAR_VISION_ORIGINAL_DATA_RECORD_HZ;
                        case TOP_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE:
                            return TOP_VISION_ORIGINAL_DATA_RECORD_HZ;
                        case BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ_VALUE:
                            return BOTTOM_VISION_ORIGINAL_DATA_RECORD_HZ;
                        case FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE:
                            return FRONT_VISION_ORIGINAL_DATA_RECORD_FLAG;
                        case REAR_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE:
                            return REAR_VISION_ORIGINAL_DATA_RECORD_FLAG;
                        case TOP_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE:
                            return TOP_VISION_ORIGINAL_DATA_RECORD_FLAG;
                        case BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG_VALUE:
                            return BOTTOM_VISION_ORIGINAL_DATA_RECORD_FLAG;
                        case VISION_ORIGINAL_DATA_RECORD_CMD_VALUE:
                            return VISION_ORIGINAL_DATA_RECORD_CMD;
                        case BATTERY_LOW_BACK_ACTION_MSG_VALUE:
                            return BATTERY_LOW_BACK_ACTION_MSG;
                        case BACK_HEIGHT_MSG_VALUE:
                            return BACK_HEIGHT_MSG;
                        case BATTERY_LOW_WARNING_MSG_VALUE:
                            return BATTERY_LOW_WARNING_MSG;
                        case BATTERY_SERIOUS_LOW_WARNING_MSG_VALUE:
                            return BATTERY_SERIOUS_LOW_WARNING_MSG;
                        case BATTERY_SMART_LOW_POWER_MSG_VALUE:
                            return BATTERY_SMART_LOW_POWER_MSG;
                        case VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG_VALUE:
                            return VISION_HOROZONTAL_OBSTACLE_AVOIDANCE_MSG;
                        case VISION_TOP_OBSTACLE_AVOIDANCE_MSG_VALUE:
                            return VISION_TOP_OBSTACLE_AVOIDANCE_MSG;
                        case VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG_VALUE:
                            return VISION_BOTTOM_OBSTACLE_AVOIDANCE_MSG;
                        case VISION_HOROZONTAL_BRAKE_DISTANCE_MSG_VALUE:
                            return VISION_HOROZONTAL_BRAKE_DISTANCE_MSG;
                        case VISION_TOP_BRAKE_DISTANCE_MSG_VALUE:
                            return VISION_TOP_BRAKE_DISTANCE_MSG;
                        case VISION_BOTTOM_BRAKE_DISTANCE_MSG_VALUE:
                            return VISION_BOTTOM_BRAKE_DISTANCE_MSG;
                        case VISION_HOROZONTAL_WARNING_DISTANCE_MSG_VALUE:
                            return VISION_HOROZONTAL_WARNING_DISTANCE_MSG;
                        case VISION_TOP_WARNING_DISTANCE_MSG_VALUE:
                            return VISION_TOP_WARNING_DISTANCE_MSG;
                        case VISION_BOTTOM_WARNING_DISTANCE_MSG_VALUE:
                            return VISION_BOTTOM_WARNING_DISTANCE_MSG;
                        case FCS_APAS_MODE_EN_VALUE:
                            return FCS_APAS_MODE_EN;
                        case MISSION_MANAGER_RADAR_FUSION_VALUE:
                            return MISSION_MANAGER_RADAR_FUSION;
                        case MISSION_MANAGER_PERCISE_LAND_ENABLE_VALUE:
                            return MISSION_MANAGER_PERCISE_LAND_ENABLE;
                        case MISSION_MANAGER_RETURN_OBS_ENABLE_VALUE:
                            return MISSION_MANAGER_RETURN_OBS_ENABLE;
                        case 20481:
                            return AUTONOMY_MIF_WORK_STATUS_MSG;
                        case 20482:
                            return AUTONOMY_MIF_BAG_RECORD_ENABLE;
                        case BATTERY_DISCHARGE_DAY_MSG_VALUE:
                            return BATTERY_DISCHARGE_DAY_MSG;
                        case BATTERY_DISCHARGE_COUNT_MSG_VALUE:
                            return BATTERY_DISCHARGE_COUNT_MSG;
                        case BATTERY_PROTECTION_MSG_VALUE:
                            return BATTERY_PROTECTION_MSG;
                        case GIMBAL_WORK_MODE_MSG_VALUE:
                            return GIMBAL_WORK_MODE_MSG;
                        case GIMBAL_PITCH_SPEED_MSG_VALUE:
                            return GIMBAL_PITCH_SPEED_MSG;
                        case GIMBAL_PITCH_ANGLE_RANGE_MSG_VALUE:
                            return GIMBAL_PITCH_ANGLE_RANGE_MSG;
                        case GIMBAL_ROLL_ADJUST_ANGLE_MSG_VALUE:
                            return GIMBAL_ROLL_ADJUST_ANGLE_MSG;
                        case GIMBAL_PITCH_ADJUST_ANGLE_MSG_VALUE:
                            return GIMBAL_PITCH_ADJUST_ANGLE_MSG;
                        case GIMBAL_YAW_ADJUST_ANGLE_MSG_VALUE:
                            return GIMBAL_YAW_ADJUST_ANGLE_MSG;
                        case GIMBAL_LASER_RANGING_SWITCH_VALUE:
                            return GIMBAL_LASER_RANGING_SWITCH;
                        case 28673:
                            return RC_ROCKER_CONTROL_MODE_MSG;
                        case 28676:
                            return AIRLINK_BAND_MODE_MSG;
                        case 28677:
                            return AIRLINK_VIDEO_TRANSMISSION_MODE_MSG;
                        case 28678:
                            return AIRLINK_FCC_CE_MODE_MSG;
                        case 28679:
                            return AIRLINK_FAST_PAIR_SWITCH;
                        case 32769:
                            return SYSTEM_MANAGER_DRONE_CUSTOM_NAME;
                        case 32770:
                            return SYSTEM_MANAGER_STATUS_REPORT_CONTROL_SW;
                        case 36865:
                            return PLANNER_BAG_RECORD_ENABLE;
                        case 40961:
                            return RADAR_CALIB_STATE;
                        default:
                            switch (i) {
                                case 16:
                                    return FCS_YAW_TRIP_SENSITIVITY_MSG;
                                case 17:
                                    return FCS_BRAKE_SENSITIVITY_MSG;
                                case 18:
                                    return FCS_ATTITUDE_SENSITIVITY_MSG;
                                case 19:
                                    return FCS_THRUST_SENSITIVITY_MSG;
                                case 20:
                                    return FCS_ROLL_SENSITIVITY_MSG;
                                case 21:
                                    return FCS_PITCH_SENSITIVITY_MSG;
                                case 22:
                                    return FCS_YAW_ANGLE_SENSITIVITY_MSG;
                                default:
                                    switch (i) {
                                        case 25:
                                            return FCS_BEGIN_MODE_MSG;
                                        case 26:
                                            return FCS_ATTI_MODE_MSG;
                                        case 27:
                                            return FCS_MAX_HEIGHT_MSG;
                                        case 28:
                                            return FCS_MAX_RADIUS_MSG;
                                        default:
                                            switch (i) {
                                                case FCS_GEAR_LEVEL_MSG_VALUE:
                                                    return FCS_GEAR_LEVEL_MSG;
                                                case FCS_RC_LOST_ACTION_MSG_VALUE:
                                                    return FCS_RC_LOST_ACTION_MSG;
                                                case FCS_COORDINATED_TURN_MSG_VALUE:
                                                    return FCS_COORDINATED_TURN_MSG;
                                                case FCS_MAX_DESCENT_SPEED_MSG_VALUE:
                                                    return FCS_MAX_DESCENT_SPEED_MSG;
                                                default:
                                                    switch (i) {
                                                        case FCS_SMOOTH_GIMBAL_PITCH_RATE_VALUE:
                                                            return FCS_SMOOTH_GIMBAL_PITCH_RATE;
                                                        case FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE:
                                                            return FCS_NORMAL_GIMBAL_PITCH_RATE;
                                                        case FCS_SPORT_GIMBAL_PITCH_RATE_VALUE:
                                                            return FCS_SPORT_GIMBAL_PITCH_RATE;
                                                        case FCS_SMOOTH_GIMBAL_YAW_RATE_VALUE:
                                                            return FCS_SMOOTH_GIMBAL_YAW_RATE;
                                                        case FCS_NORMAL_GIMBAL_YAW_RATE_VALUE:
                                                            return FCS_NORMAL_GIMBAL_YAW_RATE;
                                                        case FCS_SPORT_GIMBAL_YAW_RATE_VALUE:
                                                            return FCS_SPORT_GIMBAL_YAW_RATE;
                                                        case FCS_SILENT_MODE_STATUS_MSG_VALUE:
                                                            return FCS_SILENT_MODE_STATUS_MSG;
                                                        default:
                                                            switch (i) {
                                                                case FCS_EN_SUPER_CAP_VALUE:
                                                                    return FCS_EN_SUPER_CAP;
                                                                case FCS_EN_GPS_MODE_VALUE:
                                                                    return FCS_EN_GPS_MODE;
                                                                case FCS_SWITCH_GPS_MODE_VALUE:
                                                                    return FCS_SWITCH_GPS_MODE;
                                                                default:
                                                                    switch (i) {
                                                                        case VISION_PERCEPTION_DATA_HEAD_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_HEAD_MSG;
                                                                        case VISION_PERCEPTION_DATA_REAR_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_REAR_MSG;
                                                                        case VISION_PERCEPTION_DATA_BOTTOM_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_BOTTOM_MSG;
                                                                        case VISION_PERCEPTION_DATA_RIGHT_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_RIGHT_MSG;
                                                                        case VISION_PERCEPTION_DATA_LEFT_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_LEFT_MSG;
                                                                        case VISION_PERCEPTION_DATA_TOP_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_TOP_MSG;
                                                                        case VISION_PERCEPTION_DATA_HEAD_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_HEAD_KEY_MSG;
                                                                        case VISION_PERCEPTION_DATA_REAR_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_REAR_KEY_MSG;
                                                                        case VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_BOTTOM_KEY_MSG;
                                                                        case VISION_PERCEPTION_DATA_RIGHT_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_RIGHT_KEY_MSG;
                                                                        case VISION_PERCEPTION_DATA_LEFT_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_LEFT_KEY_MSG;
                                                                        case VISION_PERCEPTION_DATA_TOP_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DATA_TOP_KEY_MSG;
                                                                        case VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG_VALUE:
                                                                            return VISION_PERCEPTION_DISTORTED_IMAGE_KEY_MSG;
                                                                        default:
                                                                            return null;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }

        public static Internal.EnumLiteMap<ParameterType> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneBaseParamModel.getDescriptor().getEnumTypes().get(2);
        }

        public static ParameterType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        ParameterType(int i) {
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

    private DroneBaseParamModel() {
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
        internal_static_autel_protocol_DroneParamsRequest_descriptor = descriptor2;
        internal_static_autel_protocol_DroneParamsRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ComponentId", "ParamId", "ParamType", "Data"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_DroneParamResponse_descriptor = descriptor3;
        internal_static_autel_protocol_DroneParamResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{Headers.HEAD_KEY_RESPONSE_CODE, "ComponentId", "ParamId", "Data"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DroneParamMessageRequest_descriptor = descriptor4;
        internal_static_autel_protocol_DroneParamMessageRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"ParamsList", "TimeStamp"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_DroneParamMessageResponse_descriptor = descriptor5;
        internal_static_autel_protocol_DroneParamMessageResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"ParamsList"});
        AnyProto.getDescriptor();
    }
}
