package autel.protocol;

import com.autel.base.proguard.s;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine.class */
public final class CameraDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0012CameraDefine.proto\u0012\u000eautel.protocol*j\n\u0015CAMERA_WORK_MODE_TYPE\u0012\u001b\n\u0017CAMERA_WORK_MODE_RECORD\u0010��\u0012\u001a\n\u0016CAMERA_WORK_MODE_PHOTO\u0010\u0001\u0012\u0018\n\u0013CAMERA_WORK_UNKNOWN\u0010ÿ\u0001*Ä\u0001\n\u0014CAMERA_SYSTEM_STATUS\u0012\u001d\n\u0019CAMERA_SYSTEM_STATUS_IDLE\u0010��\u0012\"\n\u001eCAMERA_SYSTEM_STATUS_RECORDING\u0010\u0001\u0012$\n CAMERA_SYSTEM_STATUS_TAKINGPHOTO\u0010\u0002\u0012 \n\u001cCAMERA_SYSTEM_STATUS_UNREADY\u0010\u0003\u0012!\n\u001cCAMERA_SYSTEM_STATUS_UNKNOWN\u0010ÿ\u0001*¸\u0002\n\u001bCAMERA_TAKE_PHOTO_MODE_TYPE\u0012!\n\u001dCAMERA_TAKE_PHOTO_MODE_SINGLE\u0010��\u0012\u001f\n\u001bCAMERA_TAKE_PHOTO_MODE_BUST\u0010\u0001\u0012#\n\u001fCAMERA_TAKE_PHOTO_MODE_INTERVAL\u0010\u0002\u0012\u001e\n\u001aCAMERA_TAKE_PHOTO_MODE_AEB\u0010\u0003\u0012#\n\u001fCAMERA_TAKE_PHOTO_MODE_HYPERSEN\u0010\u0004\u0012#\n\u001fCAMERA_TAKE_PHOTO_MODE_PANORAMA\u0010\u0005\u0012!\n\u001dCAMERA_TAKE_PHOTO_MODE_MATRIX\u0010\u0006\u0012#\n\u001eCAMERA_TAKE_PHOTO_MODE_UNKNOWN\u0010ÿ\u0001*£\u0001\n\u0017CAMERA_RECORD_MODE_TYPE\u0012\u001f\n\u001bCAMERA_RECORD_MODE_STANDARD\u0010��\u0012\"\n\u001eCAMERA_RECORD_MODE_SLOW_MOTION\u0010\u0001\u0012\"\n\u001eCAMERA_RECORD_MODE_ULTRA_PIXEL\u0010\u0002\u0012\u001f\n\u001aCAMERA_RECORD_MODE_UNKNOWN\u0010ÿ\u0001*¶\u0002\n\u0018CAMERA_PATTERN_MODE_TYPE\u0012\u001e\n\u001aCAMERA_PATTERN_MODE_MANUAL\u0010��\u0012#\n\u001fCAMERA_PATTERN_MODE_MISSION_FLY\u0010\u0001\u0012\u001d\n\u0019CAMERA_PATTERN_MODE_TRACK\u0010\u0002\u0012#\n\u001fCAMERA_PATTERN_MODE_DELAY_SHOOT\u0010\u0003\u0012$\n CAMERA_PATTERN_MODE_VISION_ORBIT\u0010\u0004\u0012!\n\u001dCAMERA_PATTERN_MODE_PANORAMIC\u0010\u0006\u0012&\n\"CAMERA_PATTERN_MODE_MISSION_RECORD\u0010\u0007\u0012 \n\u001bCAMERA_PATTERN_MODE_UNKNOWN\u0010ÿ\u0001*\\\n\u0013CAMERA_STORAGE_TYPE\u0012\u0013\n\u000fSTORAGE_TYPE_SD\u0010��\u0012\u0015\n\u0011STORAGE_TYPE_EMMC\u0010\u0001\u0012\u0019\n\u0014STORAGE_TYPE_UNKNOWN\u0010ÿ\u0001*¢\u0003\n\u001aCAMERA_STORAGE_STATUS_TYPE\u0012\u001d\n\u0019STORAGE_STATUS_TYPE_READY\u0010��\u0012\u001d\n\u0019STORAGE_STATUS_TYPE_ERROR\u0010\u0001\u0012 \n\u001cSTORAGE_STATUS_TYPE_LOWSPEED\u0010\u0002\u0012!\n\u001dSTORAGE_STATUS_TYPE_PROTECTED\u0010\u0003\u0012\u001c\n\u0018STORAGE_STATUS_TYPE_FULL\u0010\u0004\u0012\u001e\n\u001aSTORAGE_STATUS_TYPE_NOCARD\u0010\u0005\u0012)\n%STORAGE_STATUS_TYPE_UNKNOWNFILESYSTEM\u0010\u0006\u0012-\n)STORAGE_STATUS_TYPE_LOOPRECORDLACKOFSPACE\u0010\u0007\u0012!\n\u001dSTORAGE_STATUS_TYPE_FOMATTing\u0010\b\u0012!\n\u001dSTORAGE_STATUS_TYPE_FOMATFAIL\u0010\t\u0012#\n\u001fSTORAGE_STATUS_TYPE_FOMATSUCESS\u0010\n*°\u0001\n&CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE\u0012*\n&CAMERA_VIDEO_COMPRESSION_STANDARD_H264\u0010��\u0012*\n&CAMERA_VIDEO_COMPRESSION_STANDARD_H265\u0010\u0001\u0012.\n)CAMERA_VIDEO_COMPRESSION_STANDARD_UNKNOWN\u0010ÿ\u0001*×\u0001\n%CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE\u0012)\n%CAMERA_VIDEO_COMPRESSION_PROFILE_LINE\u0010��\u0012)\n%CAMERA_VIDEO_COMPRESSION_PROFILE_MAIN\u0010\u0001\u0012)\n%CAMERA_VIDEO_COMPRESSION_PROFILE_HIGH\u0010\u0003\u0012-\n(CAMERA_VIDEO_COMPRESSION_PROFILE_UNKNOWN\u0010ÿ\u0001*z\n\u0019CAMERA_VIDEO_BITRATE_TYPE\u0012\u001c\n\u0018CAMERA_VIDEO_BITRATE_VBR\u0010��\u0012\u001c\n\u0018CAMERA_VIDEO_BITRATE_CBR\u0010\u0001\u0012!\n\u001cCAMERA_VIDEO_BITRATE_UNKNOWN\u0010ÿ\u0001*Ó\u0001\n\u001dCAMERA_VIDEO_ANTIFLICKER_TYPE\u0012!\n\u001dCAMERA_VIDEO_ANTIFLICKER_AUTO\u0010��\u0012!\n\u001dCAMERA_VIDEO_ANTIFLICKER_50HZ\u0010\u0001\u0012!\n\u001dCAMERA_VIDEO_ANTIFLICKER_60HZ\u0010\u0002\u0012\"\n\u001eCAMERA_VIDEO_ANTIFLICKER_CLOSE\u0010\u0003\u0012%\n CAMERA_VIDEO_ANTIFLICKER_UNKNOWN\u0010ÿ\u0001*\u007f\n\u001aCAMERA_VIDEO_STANDARD_TYPE\u0012\u001d\n\u0019CAMERA_VIDEO_STANDARD_PAL\u0010��\u0012\u001e\n\u001aCAMERA_VIDEO_STANDARD_NTSC\u0010\u0001\u0012\"\n\u001dCAMERA_VIDEO_STANDARD_UNKNOWN\u0010ÿ\u0001*¼\u0001\n\u0019CAMERA_EXPOSURE_MODE_TYPE\u0012\u0018\n\u0014CAMERA_EXPOSURE_AUTO\u0010��\u0012\u001a\n\u0016CAMERA_EXPOSURE_MANUAL\u0010\u0001\u0012$\n CAMERA_EXPOSURE_SHUTTER_PRIORITY\u0010\u0002\u0012%\n!CAMERA_EXPOSURE_APERTURE_PRIORITY\u0010\u0003\u0012\u001c\n\u0017CAMERA_EXPOSURE_UNKNOWN\u0010ÿ\u0001*Á\u0001\n\u0018CAMERA_DISPLAY_MODE_TYPE\u0012\u001f\n\u001bCAMERA_DISPLAY_MODE_VISIBLE\u0010��\u0012\u001f\n\u001bCAMERA_DISPLAY_MODE_PICTURE\u0010\u0001\u0012 \n\u001cCAMERA_DISPLAY_MODE_INFRARED\u0010\u0002\u0012\u001f\n\u001bCAMERA_DISPLAY_MODE_OVERLAP\u0010\u0003\u0012 \n\u001bCAMERA_DISPLAY_MODE_UNKNOWN\u0010ÿ\u0001*w\n\u001dGIMBALE_ROTATE_DIRECTION_TYPE\u0012&\n\"GIMBALE_ROTATE_DIRECTION_CLOCKWISE\u0010��\u0012.\n*GIMBALE_ROTATE_DIRECTION_COUNTER_CLOCKWISE\u0010\u0001*û\u0001\n\u001dCAMERA_PHOTO_FILE_FORMAT_TYPE\u0012 \n\u001cCAMERA_PHOTO_FILE_FORMAT_JPG\u0010��\u0012 \n\u001cCAMERA_PHOTO_FILE_FORMAT_DNG\u0010\u0001\u0012#\n\u001fCAMERA_PHOTO_FILE_FORMAT_JPGDNG\u0010\u0002\u0012\"\n\u001eCAMERA_PHOTO_FILE_FORMAT_RJPEG\u0010\u0003\u0012&\n\"CAMERA_PHOTO_FILE_FORMAT_RJPEGTIFF\u0010\u0004\u0012%\n CAMERA_PHOTO_FILE_FORMAT_UNKNOWN\u0010ÿ\u0001*\u00ad\u0001\n\u001dCAMERA_VIDEO_FILE_FORMAT_TYPE\u0012 \n\u001cCAMERA_VIDEO_FILE_FORMAT_MOV\u0010��\u0012 \n\u001cCAMERA_VIDEO_FILE_FORMAT_MP4\u0010\u0001\u0012!\n\u001dCAMERA_VIDEO_FILE_FORMAT_TIFF\u0010\u0002\u0012%\n CAMERA_VIDEO_FILE_FORMAT_UNKNOWN\u0010ÿ\u0001*Ç\u0005\n\u0017CAMERA_IMAGE_STYLE_TYPE\u0012\u001f\n\u001bCAMERA_IMAGE_STYLE_STANDARD\u0010��\u0012\u001d\n\u0019CAMERA_IMAGE_STYLE_CUSTOM\u0010\u0001\u0012 \n\u001cCAMERA_IMAGE_STYLE_LANDSCAPE\u0010\u0002\u0012\u001b\n\u0017CAMERA_IMAGE_STYLE_SOFT\u0010\u0003\u0012\u001b\n\u0017CAMERA_IMAGE_STYLE_FAIR\u0010\u0004\u0012\u001f\n\u001bCAMERA_IMAGE_STYLE_CONTRAST\u0010\u0005\u0012\u001c\n\u0018CAMERA_IMAGE_STYLE_JAPAN\u0010\u0006\u0012\u001f\n\u001bCAMERA_IMAGE_STYLE_MOISTURE\u0010\u0007\u0012\u001c\n\u0018CAMERA_IMAGE_STYLE_FRESH\u0010\b\u0012 \n\u001cCAMERA_IMAGE_STYLE_GOLDVIBES\u0010\t\u0012\"\n\u001eCAMERA_IMAGE_STYLE_GOLDVIBES03\u0010\n\u0012\"\n\u001eCAMERA_IMAGE_STYLE_GOLDVIBES04\u0010\u000b\u0012\"\n\u001eCAMERA_IMAGE_STYLE_GOLDVIBES05\u0010\f\u0012\u0019\n\u0015CAMERA_IMAGE_STYLE_BW\u0010\r\u0012 \n\u001cCAMERA_IMAGE_STYLE_NOSTALGIC\u0010\u000e\u0012\u001e\n\u001aCAMERA_IMAGE_STYLE_NATUREJ\u0010\u000f\u0012 \n\u001cCAMERA_IMAGE_STYLE_HKMOVIE01\u0010\u0010\u0012\"\n\u001eCAMERA_IMAGE_STYLE_ANTIAUITY01\u0010\u0011\u0012\u001d\n\u0019CAMERA_IMAGE_STYLE_BRIGHT\u0010\u0012\u0012!\n\u001dCAMERA_IMAGE_STYLE_CLASSICLUT\u0010\u0013\u0012\u001f\n\u001aCAMERA_IMAGE_STYLE_UNKNOWN\u0010ÿ\u0001*\u008c\u0002\n\u0019CAMERA_WHITE_BALANCE_TYPE\u0012\u001d\n\u0019CAMERA_WHITE_BALANCE_AUTO\u0010��\u0012\u001e\n\u001aCAMERA_WHITE_BALANCE_SUNNY\u0010\u0001\u0012\u001f\n\u001bCAMERA_WHITE_BALANCE_CLOUDY\u0010\u0002\u0012%\n!CAMERA_WHITE_BALANCE_INCANDESCENT\u0010\u0003\u0012$\n CAMERA_WHITE_BALANCE_FLUORESCENT\u0010\u0004\u0012\u001f\n\u001bCAMERA_WHITE_BALANCE_CUSTOM\u0010\u0005\u0012!\n\u001cCAMERA_WHITE_BALANCE_UNKNOWN\u0010ÿ\u0001*\u0092\u0003\n\u001aCAMERA_DIGITAL_FILTER_TYPE\u0012\u001e\n\u001aCAMERA_DIGITAL_FILTER_NONE\u0010��\u0012\u001d\n\u0019CAMERA_DIGITAL_FILTER_LOG\u0010\u0001\u0012\u001f\n\u001bCAMERA_DIGITAL_FILTER_VIVID\u0010\u0002\u0012'\n#CAMERA_DIGITAL_FILTER_BLACKANDWHITE\u0010\u0003\u0012\u001d\n\u0019CAMERA_DIGITAL_FILTER_ART\u0010\u0004\u0012\u001e\n\u001aCAMERA_DIGITAL_FILTER_FILM\u0010\u0005\u0012\u001f\n\u001bCAMERA_DIGITAL_FILTER_BEACH\u0010\u0006\u0012\u001f\n\u001bCAMERA_DIGITAL_FILTER_DREAM\u0010\u0007\u0012!\n\u001dCAMERA_DIGITAL_FILTER_CLASSIC\u0010\b\u0012#\n\u001fCAMERA_DIGITAL_FILTER_NOSTALGIC\u0010\t\u0012\"\n\u001dCAMERA_DIGITAL_FILTER_UNKNOWN\u0010ÿ\u0001*z\n\u0018CAMERA_SHUTTER_MODE_TYPE\u0012\u001c\n\u0018CAMERA_SHUTTER_MODE_AUTO\u0010��\u0012\u001e\n\u001aCAMERA_SHUTTER_MODE_MANUAL\u0010\u0001\u0012 \n\u001bCAMERA_SHUTTER_MODE_UNKNOWN\u0010ÿ\u0001*´\u0001\n\u001dCAMERA_AFLENS_METER_MODE_TYPE\u0012$\n CAMERA_AFLENS_METER_MODE_AVERAGE\u0010��\u0012#\n\u001fCAMERA_AFLENS_METER_MODE_CENTER\u0010\u0001\u0012!\n\u001dCAMERA_AFLENS_METER_MODE_SPOT\u0010\u0002\u0012%\n CAMERA_AFLENS_METER_MODE_UNKNOWN\u0010ÿ\u0001*[\n\u0019CAMERA_APERTURE_MODE_TYPE\u0012\u001d\n\u0019CAMERA_APERTURE_MODE_AUTO\u0010��\u0012\u001f\n\u001bCAMERA_APERTURE_MODE_MANUAL\u0010\u0001*L\n\u0014CAMERA_ISO_MODE_TYPE\u0012\u0018\n\u0014CAMERA_ISO_MODE_AUTO\u0010��\u0012\u001a\n\u0016CAMERA_ISO_MODE_MANUAL\u0010\u0001*\u0084\u0001\n\u001aCAMERA_STORAGE_FORMAT_TYPE\u0012\u001f\n\u001bCAMERA_STORAGE_FORMAT_SDFAT\u0010��\u0012!\n\u001dCAMERA_STORAGE_FORMAT_EMMCFAT\u0010\u0001\u0012\"\n\u001eCAMERA_STORAGE_FORMAT_SDEXTFAT\u0010\u0002*\u0099\u0003\n\u0014CAMERA_IR_COLOR_TYPE\u0012\u001c\n\u0018CAMERA_IR_COLOR_WHITEHOT\u0010��\u0012\u001c\n\u0018CAMERA_IR_COLOR_BLACKHOT\u0010\u0001\u0012\u001b\n\u0017CAMERA_IR_COLOR_RAINBOW\u0010\u0002\u0012\u001a\n\u0016CAMERA_IR_COLOR_RAINHC\u0010\u0003\u0012\u001b\n\u0017CAMERA_IR_COLOR_IRONBOW\u0010\u0004\u0012\u0018\n\u0014CAMERA_IR_COLOR_LAVA\u0010\u0006\u0012\u001a\n\u0016CAMERA_IR_COLOR_ARCTIC\u0010\u0007\u0012\u001b\n\u0017CAMERA_IR_COLOR_GLOWBOW\u0010\b\u0012\u001e\n\u001aCAMERA_IR_COLOR_GRADEDFIRE\u0010\t\u0012\u001b\n\u0017CAMERA_IR_COLOR_HOTTEST\u0010\n\u0012!\n\u001dCAMERA_IR_COLOR_DOUBLERAINBOW\u0010\u000b\u0012\u001e\n\u001aCAMERA_IR_COLOR_COLORWHEEl\u0010\f\u0012\u001c\n\u0017CAMERA_IR_COLOR_UNKNOWN\u0010ÿ\u0001*\u009f\u0001\n\u0019CAMERA_IR_IMAGE_MODE_TYPE\u0012\u001f\n\u001bCAMERA_IR_IMAGE_MODE_MANUAL\u0010��\u0012\u001e\n\u001aCAMERA_IR_IMAGE_MODE_AUTO1\u0010\u0001\u0012\u001e\n\u001aCAMERA_IR_IMAGE_MODE_AUTO2\u0010\u0002\u0012!\n\u001cCAMERA_IR_IMAGE_MODE_UNKNOWN\u0010ÿ\u0001*|\n\u0013CAMERA_IR_GAIN_TYPE\u0012\u0017\n\u0013CAMERA_IR_GAIN_HIGH\u0010��\u0012\u0016\n\u0012CAMERA_IR_GAIN_LOW\u0010\u0001\u0012\u0017\n\u0013CAMERA_IR_GAIN_AUTO\u0010\u0002\u0012\u001b\n\u0016CAMERA_IR_GAIN_UNKNOWN\u0010ÿ\u0001*¼\u0001\n\u0018CAMERA_IR_ISO_THERM_TYPE\u0012\u001d\n\u0019CAMERA_IR_ISO_THERM_CLOSE\u0010��\u0012\u001e\n\u001aCAMERA_IR_ISO_THERM_PEOPLE\u0010\u0001\u0012\u001c\n\u0018CAMERA_IR_ISO_THERM_FIRE\u0010\u0002\u0012!\n\u001dCAMERA_IR_ISO_THERM_CUSTOMIZE\u0010\u0003\u0012 \n\u001bCAMERA_IR_ISO_THERM_UNKNOWN\u0010ÿ\u0001*Ñ\u0002\n\u0018CAMERA_IR_TEMP_MODE_TYPE\u0012\u001c\n\u0018CAMERA_IR_TEMP_MODE_NONE\u0010��\u0012\u001e\n\u001aCAMERA_IR_TEMP_MODE_CENTER\u0010\u0001\u0012\u001b\n\u0017CAMERA_IR_TEMP_MODE_HOT\u0010\u0002\u0012\u001c\n\u0018CAMERA_IR_TEMP_MODE_COLD\u0010\u0003\u0012\u001d\n\u0019CAMERA_IR_TEMP_MODE_TOUCH\u0010\u0004\u0012\u001e\n\u001aCAMERA_IR_TEMP_MODE_REGION\u0010\u0005\u0012\u001d\n\u0019CAMERA_IR_TEMP_MODE_TRACK\u0010\u0007\u0012\u001d\n\u0019CAMERA_IR_TEMP_MODE_USER1\u0010\b\u0012\u001d\n\u0019CAMERA_IR_TEMP_MODE_USER2\u0010\t\u0012 \n\u001bCAMERA_IR_TEMP_MODE_UNKNOWN\u0010ÿ\u0001*r\n\u0018CAMERA_TAKE_PHOTO_STATUS\u0012\u001b\n\u0017CAMERA_TAKE_PHOTO_START\u0010��\u0012\u0019\n\u0015CAMERA_TAKE_PHOTO_END\u0010\u0001\u0012\u001e\n\u0019CAMERA_TAKE_PHOTO_UNKNOWN\u0010ÿ\u0001*\u009e\u0001\n\u001aCAMERA_RECORD_VIDEO_STATUS\u0012\u001d\n\u0019CAMERA_RECORD_VIDEO_START\u0010��\u0012\"\n\u001eCAMERA_RECORD_VIDEO_RECORDDING\u0010\u0001\u0012\u001b\n\u0017CAMERA_RECORD_VIDEO_END\u0010\u0002\u0012 \n\u001bCAMERA_RECORD_VIDEO_UNKNOWN\u0010ÿ\u0001*ÿ\u0002\n\u001fCAMERA_RECORD_VIDEO_FILE_STATUS\u0012$\n CAMERA_RECORD_VIDEO_FILE_SUCCESS\u0010��\u0012'\n#CAMERA_RECORD_VIDEO_FILE_WRITEERROR\u0010\u0001\u0012'\n#CAMERA_RECORD_VIDEO_FILE_BUFFERFULL\u0010\u0002\u0012$\n CAMERA_RECORD_VIDEO_FILE_NOSPACE\u0010\u0003\u0012'\n#CAMERA_RECORD_VIDEO_FILE_NOTSUPPORT\u0010\u0004\u0012%\n!CAMERA_RECORD_VIDEO_FILE_SDREMOVE\u0010\u0005\u0012\"\n\u001eCAMERA_RECORD_VIDEO_FILE_SPLIT\u0010\u0006\u0012#\n\u001fCAMERA_RECORD_VIDEO_FILE_FAILED\u0010\u0007\u0012%\n CAMERA_RECORD_VIDEO_FILE_UNKNOWN\u0010ÿ\u0001*\u009a\u0001\n\u0019CAMERA_PANORA_SHOOT_STAUE\u0012\u001d\n\u0019CAMERA_PANORA_SHOOT__STOP\u0010��\u0012\u001a\n\u0016CAMERA_PANORA_SHOOTING\u0010\u0001\u0012 \n\u001cCAMERA_PANORA_SHOOT__JOINING\u0010\u0002\u0012 \n\u001bCAMERA_PANORA_SHOOT_UNKNOWN\u0010ÿ\u0001*¿\u0001\n\u0012CAMERA_PANORA_TYPE\u0012!\n\u001dCAMERA_PANORA_TYPE_HORIZONTAL\u0010��\u0012\u001f\n\u001bCAMERA_PANORA_TYPE_VERTICAL\u0010\u0001\u0012!\n\u001dCAMERA_PANORA_STAUE_WIDEANGLE\u0010\u0002\u0012!\n\u001dCAMERA_PANORA_STAUE_SPHERICAL\u0010\u0003\u0012\u001f\n\u001aCAMERA_PANORA_TYPE_UNKNOWN\u0010ÿ\u0001*m\n\u0011CAMERA_AFAE_STAUE\u0012\u001c\n\u0018CAMERA_AFAE_STAUE_CENTER\u0010��\u0012\u001a\n\u0016CAMERA_AFAE_STAUE_SPOT\u0010\u0001\u0012\u001e\n\u0019CAMERA_AFAE_STAUE_UNKNOWN\u0010ÿ\u0001*ß\u0001\n\u001fCAMERA_MOTION_DEALY_SHOOT_STAUE\u0012\"\n\u001eCAMERA_MOTION_DEALY_SHOOT_STOP\u0010��\u0012#\n\u001fCAMERA_MOTION_DEALY_SHOOT_PAUSE\u0010\u0001\u0012$\n CAMERA_MOTION_DEALY_SHOOT_TAKING\u0010\u0002\u0012%\n!CAMERA_MOTION_DEALY_SHOOT_JOINING\u0010\u0003\u0012&\n!CAMERA_MOTION_DEALY_SHOOT_UNKNOWN\u0010ÿ\u0001*Z\n\u0013CAMERA_ENCRYPT_TYPE\u0012\u0016\n\u0012ENCRYPT_TYPE_CLOSE\u0010��\u0012\u0015\n\u0011ENCRYPT_TYPE_OPEN\u0010\u0001\u0012\u0014\n\u0010ENCRYPT_TYPE_ALL\u0010\u0002*\u008a\u0001\n\u001eCAMERA_PREVIEW_RESOLUTION_TYPE\u0012!\n\u001dCAMERA_PREVIEW_RESOLUTION_480\u0010��\u0012!\n\u001dCAMERA_PREVIEW_RESOLUTION_720\u0010\u0001\u0012\"\n\u001eCAMERA_PREVIEW_RESOLUTION_1080\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_AFAE_STAUE.class */
    public enum CAMERA_AFAE_STAUE implements ProtocolMessageEnum {
        CAMERA_AFAE_STAUE_CENTER(0),
        CAMERA_AFAE_STAUE_SPOT(1),
        CAMERA_AFAE_STAUE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_AFAE_STAUE_CENTER_VALUE = 0;
        public static final int CAMERA_AFAE_STAUE_SPOT_VALUE = 1;
        public static final int CAMERA_AFAE_STAUE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_AFAE_STAUE> internalValueMap = new Internal.EnumLiteMap<CAMERA_AFAE_STAUE>() { // from class: autel.protocol.CameraDefine.CAMERA_AFAE_STAUE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_AFAE_STAUE m1166findValueByNumber(int i) {
                return CAMERA_AFAE_STAUE.forNumber(i);
            }
        };
        private static final CAMERA_AFAE_STAUE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_AFAE_STAUE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_AFAE_STAUE forNumber(int i) {
            if (i == 0) {
                return CAMERA_AFAE_STAUE_CENTER;
            }
            if (i == 1) {
                return CAMERA_AFAE_STAUE_SPOT;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_AFAE_STAUE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_AFAE_STAUE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(35);
        }

        public static CAMERA_AFAE_STAUE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_AFAE_STAUE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_AFLENS_METER_MODE_TYPE.class */
    public enum CAMERA_AFLENS_METER_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_AFLENS_METER_MODE_AVERAGE(0),
        CAMERA_AFLENS_METER_MODE_CENTER(1),
        CAMERA_AFLENS_METER_MODE_SPOT(2),
        CAMERA_AFLENS_METER_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_AFLENS_METER_MODE_AVERAGE_VALUE = 0;
        public static final int CAMERA_AFLENS_METER_MODE_CENTER_VALUE = 1;
        public static final int CAMERA_AFLENS_METER_MODE_SPOT_VALUE = 2;
        public static final int CAMERA_AFLENS_METER_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_AFLENS_METER_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_AFLENS_METER_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_AFLENS_METER_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_AFLENS_METER_MODE_TYPE m1168findValueByNumber(int i) {
                return CAMERA_AFLENS_METER_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_AFLENS_METER_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_AFLENS_METER_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_AFLENS_METER_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_AFLENS_METER_MODE_AVERAGE;
            }
            if (i == 1) {
                return CAMERA_AFLENS_METER_MODE_CENTER;
            }
            if (i == 2) {
                return CAMERA_AFLENS_METER_MODE_SPOT;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_AFLENS_METER_MODE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_AFLENS_METER_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(21);
        }

        public static CAMERA_AFLENS_METER_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_AFLENS_METER_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_APERTURE_MODE_TYPE.class */
    public enum CAMERA_APERTURE_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_APERTURE_MODE_AUTO(0),
        CAMERA_APERTURE_MODE_MANUAL(1),
        UNRECOGNIZED(-1);

        public static final int CAMERA_APERTURE_MODE_AUTO_VALUE = 0;
        public static final int CAMERA_APERTURE_MODE_MANUAL_VALUE = 1;
        private static final Internal.EnumLiteMap<CAMERA_APERTURE_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_APERTURE_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_APERTURE_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_APERTURE_MODE_TYPE m1170findValueByNumber(int i) {
                return CAMERA_APERTURE_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_APERTURE_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_APERTURE_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_APERTURE_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_APERTURE_MODE_AUTO;
            }
            if (i != 1) {
                return null;
            }
            return CAMERA_APERTURE_MODE_MANUAL;
        }

        public static Internal.EnumLiteMap<CAMERA_APERTURE_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(22);
        }

        public static CAMERA_APERTURE_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_APERTURE_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_DIGITAL_FILTER_TYPE.class */
    public enum CAMERA_DIGITAL_FILTER_TYPE implements ProtocolMessageEnum {
        CAMERA_DIGITAL_FILTER_NONE(0),
        CAMERA_DIGITAL_FILTER_LOG(1),
        CAMERA_DIGITAL_FILTER_VIVID(2),
        CAMERA_DIGITAL_FILTER_BLACKANDWHITE(3),
        CAMERA_DIGITAL_FILTER_ART(4),
        CAMERA_DIGITAL_FILTER_FILM(5),
        CAMERA_DIGITAL_FILTER_BEACH(6),
        CAMERA_DIGITAL_FILTER_DREAM(7),
        CAMERA_DIGITAL_FILTER_CLASSIC(8),
        CAMERA_DIGITAL_FILTER_NOSTALGIC(9),
        CAMERA_DIGITAL_FILTER_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_DIGITAL_FILTER_NONE_VALUE = 0;
        public static final int CAMERA_DIGITAL_FILTER_LOG_VALUE = 1;
        public static final int CAMERA_DIGITAL_FILTER_VIVID_VALUE = 2;
        public static final int CAMERA_DIGITAL_FILTER_BLACKANDWHITE_VALUE = 3;
        public static final int CAMERA_DIGITAL_FILTER_ART_VALUE = 4;
        public static final int CAMERA_DIGITAL_FILTER_FILM_VALUE = 5;
        public static final int CAMERA_DIGITAL_FILTER_BEACH_VALUE = 6;
        public static final int CAMERA_DIGITAL_FILTER_DREAM_VALUE = 7;
        public static final int CAMERA_DIGITAL_FILTER_CLASSIC_VALUE = 8;
        public static final int CAMERA_DIGITAL_FILTER_NOSTALGIC_VALUE = 9;
        public static final int CAMERA_DIGITAL_FILTER_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_DIGITAL_FILTER_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_DIGITAL_FILTER_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_DIGITAL_FILTER_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_DIGITAL_FILTER_TYPE m1172findValueByNumber(int i) {
                return CAMERA_DIGITAL_FILTER_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_DIGITAL_FILTER_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_DIGITAL_FILTER_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_DIGITAL_FILTER_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_DIGITAL_FILTER_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_DIGITAL_FILTER_NONE;
                case 1:
                    return CAMERA_DIGITAL_FILTER_LOG;
                case 2:
                    return CAMERA_DIGITAL_FILTER_VIVID;
                case 3:
                    return CAMERA_DIGITAL_FILTER_BLACKANDWHITE;
                case 4:
                    return CAMERA_DIGITAL_FILTER_ART;
                case 5:
                    return CAMERA_DIGITAL_FILTER_FILM;
                case 6:
                    return CAMERA_DIGITAL_FILTER_BEACH;
                case 7:
                    return CAMERA_DIGITAL_FILTER_DREAM;
                case 8:
                    return CAMERA_DIGITAL_FILTER_CLASSIC;
                case 9:
                    return CAMERA_DIGITAL_FILTER_NOSTALGIC;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_DIGITAL_FILTER_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(19);
        }

        public static CAMERA_DIGITAL_FILTER_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_DIGITAL_FILTER_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_DISPLAY_MODE_TYPE.class */
    public enum CAMERA_DISPLAY_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_DISPLAY_MODE_VISIBLE(0),
        CAMERA_DISPLAY_MODE_PICTURE(1),
        CAMERA_DISPLAY_MODE_INFRARED(2),
        CAMERA_DISPLAY_MODE_OVERLAP(3),
        CAMERA_DISPLAY_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_DISPLAY_MODE_VISIBLE_VALUE = 0;
        public static final int CAMERA_DISPLAY_MODE_PICTURE_VALUE = 1;
        public static final int CAMERA_DISPLAY_MODE_INFRARED_VALUE = 2;
        public static final int CAMERA_DISPLAY_MODE_OVERLAP_VALUE = 3;
        public static final int CAMERA_DISPLAY_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_DISPLAY_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_DISPLAY_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_DISPLAY_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_DISPLAY_MODE_TYPE m1174findValueByNumber(int i) {
                return CAMERA_DISPLAY_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_DISPLAY_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_DISPLAY_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_DISPLAY_MODE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_DISPLAY_MODE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_DISPLAY_MODE_VISIBLE;
                case 1:
                    return CAMERA_DISPLAY_MODE_PICTURE;
                case 2:
                    return CAMERA_DISPLAY_MODE_INFRARED;
                case 3:
                    return CAMERA_DISPLAY_MODE_OVERLAP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_DISPLAY_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(13);
        }

        public static CAMERA_DISPLAY_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_DISPLAY_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_ENCRYPT_TYPE.class */
    public enum CAMERA_ENCRYPT_TYPE implements ProtocolMessageEnum {
        ENCRYPT_TYPE_CLOSE(0),
        ENCRYPT_TYPE_OPEN(1),
        ENCRYPT_TYPE_ALL(2),
        UNRECOGNIZED(-1);

        public static final int ENCRYPT_TYPE_CLOSE_VALUE = 0;
        public static final int ENCRYPT_TYPE_OPEN_VALUE = 1;
        public static final int ENCRYPT_TYPE_ALL_VALUE = 2;
        private static final Internal.EnumLiteMap<CAMERA_ENCRYPT_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_ENCRYPT_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_ENCRYPT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_ENCRYPT_TYPE m1176findValueByNumber(int i) {
                return CAMERA_ENCRYPT_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_ENCRYPT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_ENCRYPT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_ENCRYPT_TYPE forNumber(int i) {
            if (i == 0) {
                return ENCRYPT_TYPE_CLOSE;
            }
            if (i == 1) {
                return ENCRYPT_TYPE_OPEN;
            }
            if (i != 2) {
                return null;
            }
            return ENCRYPT_TYPE_ALL;
        }

        public static Internal.EnumLiteMap<CAMERA_ENCRYPT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(37);
        }

        public static CAMERA_ENCRYPT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_ENCRYPT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_EXPOSURE_MODE_TYPE.class */
    public enum CAMERA_EXPOSURE_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_EXPOSURE_AUTO(0),
        CAMERA_EXPOSURE_MANUAL(1),
        CAMERA_EXPOSURE_SHUTTER_PRIORITY(2),
        CAMERA_EXPOSURE_APERTURE_PRIORITY(3),
        CAMERA_EXPOSURE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_EXPOSURE_AUTO_VALUE = 0;
        public static final int CAMERA_EXPOSURE_MANUAL_VALUE = 1;
        public static final int CAMERA_EXPOSURE_SHUTTER_PRIORITY_VALUE = 2;
        public static final int CAMERA_EXPOSURE_APERTURE_PRIORITY_VALUE = 3;
        public static final int CAMERA_EXPOSURE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_EXPOSURE_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_EXPOSURE_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_EXPOSURE_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_EXPOSURE_MODE_TYPE m1178findValueByNumber(int i) {
                return CAMERA_EXPOSURE_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_EXPOSURE_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_EXPOSURE_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_EXPOSURE_MODE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_EXPOSURE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_EXPOSURE_AUTO;
                case 1:
                    return CAMERA_EXPOSURE_MANUAL;
                case 2:
                    return CAMERA_EXPOSURE_SHUTTER_PRIORITY;
                case 3:
                    return CAMERA_EXPOSURE_APERTURE_PRIORITY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_EXPOSURE_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(12);
        }

        public static CAMERA_EXPOSURE_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_EXPOSURE_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IMAGE_STYLE_TYPE.class */
    public enum CAMERA_IMAGE_STYLE_TYPE implements ProtocolMessageEnum {
        CAMERA_IMAGE_STYLE_STANDARD(0),
        CAMERA_IMAGE_STYLE_CUSTOM(1),
        CAMERA_IMAGE_STYLE_LANDSCAPE(2),
        CAMERA_IMAGE_STYLE_SOFT(3),
        CAMERA_IMAGE_STYLE_FAIR(4),
        CAMERA_IMAGE_STYLE_CONTRAST(5),
        CAMERA_IMAGE_STYLE_JAPAN(6),
        CAMERA_IMAGE_STYLE_MOISTURE(7),
        CAMERA_IMAGE_STYLE_FRESH(8),
        CAMERA_IMAGE_STYLE_GOLDVIBES(9),
        CAMERA_IMAGE_STYLE_GOLDVIBES03(10),
        CAMERA_IMAGE_STYLE_GOLDVIBES04(11),
        CAMERA_IMAGE_STYLE_GOLDVIBES05(12),
        CAMERA_IMAGE_STYLE_BW(13),
        CAMERA_IMAGE_STYLE_NOSTALGIC(14),
        CAMERA_IMAGE_STYLE_NATUREJ(15),
        CAMERA_IMAGE_STYLE_HKMOVIE01(16),
        CAMERA_IMAGE_STYLE_ANTIAUITY01(17),
        CAMERA_IMAGE_STYLE_BRIGHT(18),
        CAMERA_IMAGE_STYLE_CLASSICLUT(19),
        CAMERA_IMAGE_STYLE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IMAGE_STYLE_STANDARD_VALUE = 0;
        public static final int CAMERA_IMAGE_STYLE_CUSTOM_VALUE = 1;
        public static final int CAMERA_IMAGE_STYLE_LANDSCAPE_VALUE = 2;
        public static final int CAMERA_IMAGE_STYLE_SOFT_VALUE = 3;
        public static final int CAMERA_IMAGE_STYLE_FAIR_VALUE = 4;
        public static final int CAMERA_IMAGE_STYLE_CONTRAST_VALUE = 5;
        public static final int CAMERA_IMAGE_STYLE_JAPAN_VALUE = 6;
        public static final int CAMERA_IMAGE_STYLE_MOISTURE_VALUE = 7;
        public static final int CAMERA_IMAGE_STYLE_FRESH_VALUE = 8;
        public static final int CAMERA_IMAGE_STYLE_GOLDVIBES_VALUE = 9;
        public static final int CAMERA_IMAGE_STYLE_GOLDVIBES03_VALUE = 10;
        public static final int CAMERA_IMAGE_STYLE_GOLDVIBES04_VALUE = 11;
        public static final int CAMERA_IMAGE_STYLE_GOLDVIBES05_VALUE = 12;
        public static final int CAMERA_IMAGE_STYLE_BW_VALUE = 13;
        public static final int CAMERA_IMAGE_STYLE_NOSTALGIC_VALUE = 14;
        public static final int CAMERA_IMAGE_STYLE_NATUREJ_VALUE = 15;
        public static final int CAMERA_IMAGE_STYLE_HKMOVIE01_VALUE = 16;
        public static final int CAMERA_IMAGE_STYLE_ANTIAUITY01_VALUE = 17;
        public static final int CAMERA_IMAGE_STYLE_BRIGHT_VALUE = 18;
        public static final int CAMERA_IMAGE_STYLE_CLASSICLUT_VALUE = 19;
        public static final int CAMERA_IMAGE_STYLE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IMAGE_STYLE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IMAGE_STYLE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IMAGE_STYLE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IMAGE_STYLE_TYPE m1180findValueByNumber(int i) {
                return CAMERA_IMAGE_STYLE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IMAGE_STYLE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IMAGE_STYLE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IMAGE_STYLE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_IMAGE_STYLE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_IMAGE_STYLE_STANDARD;
                case 1:
                    return CAMERA_IMAGE_STYLE_CUSTOM;
                case 2:
                    return CAMERA_IMAGE_STYLE_LANDSCAPE;
                case 3:
                    return CAMERA_IMAGE_STYLE_SOFT;
                case 4:
                    return CAMERA_IMAGE_STYLE_FAIR;
                case 5:
                    return CAMERA_IMAGE_STYLE_CONTRAST;
                case 6:
                    return CAMERA_IMAGE_STYLE_JAPAN;
                case 7:
                    return CAMERA_IMAGE_STYLE_MOISTURE;
                case 8:
                    return CAMERA_IMAGE_STYLE_FRESH;
                case 9:
                    return CAMERA_IMAGE_STYLE_GOLDVIBES;
                case 10:
                    return CAMERA_IMAGE_STYLE_GOLDVIBES03;
                case 11:
                    return CAMERA_IMAGE_STYLE_GOLDVIBES04;
                case 12:
                    return CAMERA_IMAGE_STYLE_GOLDVIBES05;
                case 13:
                    return CAMERA_IMAGE_STYLE_BW;
                case 14:
                    return CAMERA_IMAGE_STYLE_NOSTALGIC;
                case 15:
                    return CAMERA_IMAGE_STYLE_NATUREJ;
                case 16:
                    return CAMERA_IMAGE_STYLE_HKMOVIE01;
                case 17:
                    return CAMERA_IMAGE_STYLE_ANTIAUITY01;
                case 18:
                    return CAMERA_IMAGE_STYLE_BRIGHT;
                case 19:
                    return CAMERA_IMAGE_STYLE_CLASSICLUT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_IMAGE_STYLE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(17);
        }

        public static CAMERA_IMAGE_STYLE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IMAGE_STYLE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IR_COLOR_TYPE.class */
    public enum CAMERA_IR_COLOR_TYPE implements ProtocolMessageEnum {
        CAMERA_IR_COLOR_WHITEHOT(0),
        CAMERA_IR_COLOR_BLACKHOT(1),
        CAMERA_IR_COLOR_RAINBOW(2),
        CAMERA_IR_COLOR_RAINHC(3),
        CAMERA_IR_COLOR_IRONBOW(4),
        CAMERA_IR_COLOR_LAVA(6),
        CAMERA_IR_COLOR_ARCTIC(7),
        CAMERA_IR_COLOR_GLOWBOW(8),
        CAMERA_IR_COLOR_GRADEDFIRE(9),
        CAMERA_IR_COLOR_HOTTEST(10),
        CAMERA_IR_COLOR_DOUBLERAINBOW(11),
        CAMERA_IR_COLOR_COLORWHEEl(12),
        CAMERA_IR_COLOR_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IR_COLOR_WHITEHOT_VALUE = 0;
        public static final int CAMERA_IR_COLOR_BLACKHOT_VALUE = 1;
        public static final int CAMERA_IR_COLOR_RAINBOW_VALUE = 2;
        public static final int CAMERA_IR_COLOR_RAINHC_VALUE = 3;
        public static final int CAMERA_IR_COLOR_IRONBOW_VALUE = 4;
        public static final int CAMERA_IR_COLOR_LAVA_VALUE = 6;
        public static final int CAMERA_IR_COLOR_ARCTIC_VALUE = 7;
        public static final int CAMERA_IR_COLOR_GLOWBOW_VALUE = 8;
        public static final int CAMERA_IR_COLOR_GRADEDFIRE_VALUE = 9;
        public static final int CAMERA_IR_COLOR_HOTTEST_VALUE = 10;
        public static final int CAMERA_IR_COLOR_DOUBLERAINBOW_VALUE = 11;
        public static final int CAMERA_IR_COLOR_COLORWHEEl_VALUE = 12;
        public static final int CAMERA_IR_COLOR_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IR_COLOR_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IR_COLOR_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IR_COLOR_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IR_COLOR_TYPE m1182findValueByNumber(int i) {
                return CAMERA_IR_COLOR_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IR_COLOR_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IR_COLOR_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IR_COLOR_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_IR_COLOR_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_IR_COLOR_WHITEHOT;
                case 1:
                    return CAMERA_IR_COLOR_BLACKHOT;
                case 2:
                    return CAMERA_IR_COLOR_RAINBOW;
                case 3:
                    return CAMERA_IR_COLOR_RAINHC;
                case 4:
                    return CAMERA_IR_COLOR_IRONBOW;
                default:
                    switch (i) {
                        case 6:
                            return CAMERA_IR_COLOR_LAVA;
                        case 7:
                            return CAMERA_IR_COLOR_ARCTIC;
                        case 8:
                            return CAMERA_IR_COLOR_GLOWBOW;
                        case 9:
                            return CAMERA_IR_COLOR_GRADEDFIRE;
                        case 10:
                            return CAMERA_IR_COLOR_HOTTEST;
                        case 11:
                            return CAMERA_IR_COLOR_DOUBLERAINBOW;
                        case 12:
                            return CAMERA_IR_COLOR_COLORWHEEl;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<CAMERA_IR_COLOR_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(25);
        }

        public static CAMERA_IR_COLOR_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IR_COLOR_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IR_GAIN_TYPE.class */
    public enum CAMERA_IR_GAIN_TYPE implements ProtocolMessageEnum {
        CAMERA_IR_GAIN_HIGH(0),
        CAMERA_IR_GAIN_LOW(1),
        CAMERA_IR_GAIN_AUTO(2),
        CAMERA_IR_GAIN_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IR_GAIN_HIGH_VALUE = 0;
        public static final int CAMERA_IR_GAIN_LOW_VALUE = 1;
        public static final int CAMERA_IR_GAIN_AUTO_VALUE = 2;
        public static final int CAMERA_IR_GAIN_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IR_GAIN_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IR_GAIN_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IR_GAIN_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IR_GAIN_TYPE m1184findValueByNumber(int i) {
                return CAMERA_IR_GAIN_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IR_GAIN_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IR_GAIN_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IR_GAIN_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_IR_GAIN_HIGH;
            }
            if (i == 1) {
                return CAMERA_IR_GAIN_LOW;
            }
            if (i == 2) {
                return CAMERA_IR_GAIN_AUTO;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_IR_GAIN_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_IR_GAIN_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(27);
        }

        public static CAMERA_IR_GAIN_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IR_GAIN_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IR_IMAGE_MODE_TYPE.class */
    public enum CAMERA_IR_IMAGE_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_IR_IMAGE_MODE_MANUAL(0),
        CAMERA_IR_IMAGE_MODE_AUTO1(1),
        CAMERA_IR_IMAGE_MODE_AUTO2(2),
        CAMERA_IR_IMAGE_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IR_IMAGE_MODE_MANUAL_VALUE = 0;
        public static final int CAMERA_IR_IMAGE_MODE_AUTO1_VALUE = 1;
        public static final int CAMERA_IR_IMAGE_MODE_AUTO2_VALUE = 2;
        public static final int CAMERA_IR_IMAGE_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IR_IMAGE_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IR_IMAGE_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IR_IMAGE_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IR_IMAGE_MODE_TYPE m1186findValueByNumber(int i) {
                return CAMERA_IR_IMAGE_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IR_IMAGE_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IR_IMAGE_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IR_IMAGE_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_IR_IMAGE_MODE_MANUAL;
            }
            if (i == 1) {
                return CAMERA_IR_IMAGE_MODE_AUTO1;
            }
            if (i == 2) {
                return CAMERA_IR_IMAGE_MODE_AUTO2;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_IR_IMAGE_MODE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_IR_IMAGE_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(26);
        }

        public static CAMERA_IR_IMAGE_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IR_IMAGE_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IR_ISO_THERM_TYPE.class */
    public enum CAMERA_IR_ISO_THERM_TYPE implements ProtocolMessageEnum {
        CAMERA_IR_ISO_THERM_CLOSE(0),
        CAMERA_IR_ISO_THERM_PEOPLE(1),
        CAMERA_IR_ISO_THERM_FIRE(2),
        CAMERA_IR_ISO_THERM_CUSTOMIZE(3),
        CAMERA_IR_ISO_THERM_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IR_ISO_THERM_CLOSE_VALUE = 0;
        public static final int CAMERA_IR_ISO_THERM_PEOPLE_VALUE = 1;
        public static final int CAMERA_IR_ISO_THERM_FIRE_VALUE = 2;
        public static final int CAMERA_IR_ISO_THERM_CUSTOMIZE_VALUE = 3;
        public static final int CAMERA_IR_ISO_THERM_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IR_ISO_THERM_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IR_ISO_THERM_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IR_ISO_THERM_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IR_ISO_THERM_TYPE m1188findValueByNumber(int i) {
                return CAMERA_IR_ISO_THERM_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IR_ISO_THERM_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IR_ISO_THERM_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IR_ISO_THERM_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_IR_ISO_THERM_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_IR_ISO_THERM_CLOSE;
                case 1:
                    return CAMERA_IR_ISO_THERM_PEOPLE;
                case 2:
                    return CAMERA_IR_ISO_THERM_FIRE;
                case 3:
                    return CAMERA_IR_ISO_THERM_CUSTOMIZE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_IR_ISO_THERM_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(28);
        }

        public static CAMERA_IR_ISO_THERM_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IR_ISO_THERM_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_IR_TEMP_MODE_TYPE.class */
    public enum CAMERA_IR_TEMP_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_IR_TEMP_MODE_NONE(0),
        CAMERA_IR_TEMP_MODE_CENTER(1),
        CAMERA_IR_TEMP_MODE_HOT(2),
        CAMERA_IR_TEMP_MODE_COLD(3),
        CAMERA_IR_TEMP_MODE_TOUCH(4),
        CAMERA_IR_TEMP_MODE_REGION(5),
        CAMERA_IR_TEMP_MODE_TRACK(7),
        CAMERA_IR_TEMP_MODE_USER1(8),
        CAMERA_IR_TEMP_MODE_USER2(9),
        CAMERA_IR_TEMP_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_IR_TEMP_MODE_NONE_VALUE = 0;
        public static final int CAMERA_IR_TEMP_MODE_CENTER_VALUE = 1;
        public static final int CAMERA_IR_TEMP_MODE_HOT_VALUE = 2;
        public static final int CAMERA_IR_TEMP_MODE_COLD_VALUE = 3;
        public static final int CAMERA_IR_TEMP_MODE_TOUCH_VALUE = 4;
        public static final int CAMERA_IR_TEMP_MODE_REGION_VALUE = 5;
        public static final int CAMERA_IR_TEMP_MODE_TRACK_VALUE = 7;
        public static final int CAMERA_IR_TEMP_MODE_USER1_VALUE = 8;
        public static final int CAMERA_IR_TEMP_MODE_USER2_VALUE = 9;
        public static final int CAMERA_IR_TEMP_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_IR_TEMP_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_IR_TEMP_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_IR_TEMP_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_IR_TEMP_MODE_TYPE m1190findValueByNumber(int i) {
                return CAMERA_IR_TEMP_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_IR_TEMP_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_IR_TEMP_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_IR_TEMP_MODE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_IR_TEMP_MODE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_IR_TEMP_MODE_NONE;
                case 1:
                    return CAMERA_IR_TEMP_MODE_CENTER;
                case 2:
                    return CAMERA_IR_TEMP_MODE_HOT;
                case 3:
                    return CAMERA_IR_TEMP_MODE_COLD;
                case 4:
                    return CAMERA_IR_TEMP_MODE_TOUCH;
                case 5:
                    return CAMERA_IR_TEMP_MODE_REGION;
                default:
                    switch (i) {
                        case 7:
                            return CAMERA_IR_TEMP_MODE_TRACK;
                        case 8:
                            return CAMERA_IR_TEMP_MODE_USER1;
                        case 9:
                            return CAMERA_IR_TEMP_MODE_USER2;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<CAMERA_IR_TEMP_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(29);
        }

        public static CAMERA_IR_TEMP_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_IR_TEMP_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_ISO_MODE_TYPE.class */
    public enum CAMERA_ISO_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_ISO_MODE_AUTO(0),
        CAMERA_ISO_MODE_MANUAL(1),
        UNRECOGNIZED(-1);

        public static final int CAMERA_ISO_MODE_AUTO_VALUE = 0;
        public static final int CAMERA_ISO_MODE_MANUAL_VALUE = 1;
        private static final Internal.EnumLiteMap<CAMERA_ISO_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_ISO_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_ISO_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_ISO_MODE_TYPE m1192findValueByNumber(int i) {
                return CAMERA_ISO_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_ISO_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_ISO_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_ISO_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_ISO_MODE_AUTO;
            }
            if (i != 1) {
                return null;
            }
            return CAMERA_ISO_MODE_MANUAL;
        }

        public static Internal.EnumLiteMap<CAMERA_ISO_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(23);
        }

        public static CAMERA_ISO_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_ISO_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_MOTION_DEALY_SHOOT_STAUE.class */
    public enum CAMERA_MOTION_DEALY_SHOOT_STAUE implements ProtocolMessageEnum {
        CAMERA_MOTION_DEALY_SHOOT_STOP(0),
        CAMERA_MOTION_DEALY_SHOOT_PAUSE(1),
        CAMERA_MOTION_DEALY_SHOOT_TAKING(2),
        CAMERA_MOTION_DEALY_SHOOT_JOINING(3),
        CAMERA_MOTION_DEALY_SHOOT_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_MOTION_DEALY_SHOOT_STOP_VALUE = 0;
        public static final int CAMERA_MOTION_DEALY_SHOOT_PAUSE_VALUE = 1;
        public static final int CAMERA_MOTION_DEALY_SHOOT_TAKING_VALUE = 2;
        public static final int CAMERA_MOTION_DEALY_SHOOT_JOINING_VALUE = 3;
        public static final int CAMERA_MOTION_DEALY_SHOOT_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_MOTION_DEALY_SHOOT_STAUE> internalValueMap = new Internal.EnumLiteMap<CAMERA_MOTION_DEALY_SHOOT_STAUE>() { // from class: autel.protocol.CameraDefine.CAMERA_MOTION_DEALY_SHOOT_STAUE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_MOTION_DEALY_SHOOT_STAUE m1194findValueByNumber(int i) {
                return CAMERA_MOTION_DEALY_SHOOT_STAUE.forNumber(i);
            }
        };
        private static final CAMERA_MOTION_DEALY_SHOOT_STAUE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_MOTION_DEALY_SHOOT_STAUE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_MOTION_DEALY_SHOOT_STAUE forNumber(int i) {
            if (i == 255) {
                return CAMERA_MOTION_DEALY_SHOOT_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_MOTION_DEALY_SHOOT_STOP;
                case 1:
                    return CAMERA_MOTION_DEALY_SHOOT_PAUSE;
                case 2:
                    return CAMERA_MOTION_DEALY_SHOOT_TAKING;
                case 3:
                    return CAMERA_MOTION_DEALY_SHOOT_JOINING;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_MOTION_DEALY_SHOOT_STAUE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(36);
        }

        public static CAMERA_MOTION_DEALY_SHOOT_STAUE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_MOTION_DEALY_SHOOT_STAUE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_PANORA_SHOOT_STAUE.class */
    public enum CAMERA_PANORA_SHOOT_STAUE implements ProtocolMessageEnum {
        CAMERA_PANORA_SHOOT__STOP(0),
        CAMERA_PANORA_SHOOTING(1),
        CAMERA_PANORA_SHOOT__JOINING(2),
        CAMERA_PANORA_SHOOT_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_PANORA_SHOOT__STOP_VALUE = 0;
        public static final int CAMERA_PANORA_SHOOTING_VALUE = 1;
        public static final int CAMERA_PANORA_SHOOT__JOINING_VALUE = 2;
        public static final int CAMERA_PANORA_SHOOT_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_PANORA_SHOOT_STAUE> internalValueMap = new Internal.EnumLiteMap<CAMERA_PANORA_SHOOT_STAUE>() { // from class: autel.protocol.CameraDefine.CAMERA_PANORA_SHOOT_STAUE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_PANORA_SHOOT_STAUE m1196findValueByNumber(int i) {
                return CAMERA_PANORA_SHOOT_STAUE.forNumber(i);
            }
        };
        private static final CAMERA_PANORA_SHOOT_STAUE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_PANORA_SHOOT_STAUE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_PANORA_SHOOT_STAUE forNumber(int i) {
            if (i == 0) {
                return CAMERA_PANORA_SHOOT__STOP;
            }
            if (i == 1) {
                return CAMERA_PANORA_SHOOTING;
            }
            if (i == 2) {
                return CAMERA_PANORA_SHOOT__JOINING;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_PANORA_SHOOT_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_PANORA_SHOOT_STAUE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(33);
        }

        public static CAMERA_PANORA_SHOOT_STAUE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_PANORA_SHOOT_STAUE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_PANORA_TYPE.class */
    public enum CAMERA_PANORA_TYPE implements ProtocolMessageEnum {
        CAMERA_PANORA_TYPE_HORIZONTAL(0),
        CAMERA_PANORA_TYPE_VERTICAL(1),
        CAMERA_PANORA_STAUE_WIDEANGLE(2),
        CAMERA_PANORA_STAUE_SPHERICAL(3),
        CAMERA_PANORA_TYPE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_PANORA_TYPE_HORIZONTAL_VALUE = 0;
        public static final int CAMERA_PANORA_TYPE_VERTICAL_VALUE = 1;
        public static final int CAMERA_PANORA_STAUE_WIDEANGLE_VALUE = 2;
        public static final int CAMERA_PANORA_STAUE_SPHERICAL_VALUE = 3;
        public static final int CAMERA_PANORA_TYPE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_PANORA_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_PANORA_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_PANORA_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_PANORA_TYPE m1198findValueByNumber(int i) {
                return CAMERA_PANORA_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_PANORA_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_PANORA_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_PANORA_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_PANORA_TYPE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_PANORA_TYPE_HORIZONTAL;
                case 1:
                    return CAMERA_PANORA_TYPE_VERTICAL;
                case 2:
                    return CAMERA_PANORA_STAUE_WIDEANGLE;
                case 3:
                    return CAMERA_PANORA_STAUE_SPHERICAL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_PANORA_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(34);
        }

        public static CAMERA_PANORA_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_PANORA_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_PATTERN_MODE_TYPE.class */
    public enum CAMERA_PATTERN_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_PATTERN_MODE_MANUAL(0),
        CAMERA_PATTERN_MODE_MISSION_FLY(1),
        CAMERA_PATTERN_MODE_TRACK(2),
        CAMERA_PATTERN_MODE_DELAY_SHOOT(3),
        CAMERA_PATTERN_MODE_VISION_ORBIT(4),
        CAMERA_PATTERN_MODE_PANORAMIC(6),
        CAMERA_PATTERN_MODE_MISSION_RECORD(7),
        CAMERA_PATTERN_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_PATTERN_MODE_MANUAL_VALUE = 0;
        public static final int CAMERA_PATTERN_MODE_MISSION_FLY_VALUE = 1;
        public static final int CAMERA_PATTERN_MODE_TRACK_VALUE = 2;
        public static final int CAMERA_PATTERN_MODE_DELAY_SHOOT_VALUE = 3;
        public static final int CAMERA_PATTERN_MODE_VISION_ORBIT_VALUE = 4;
        public static final int CAMERA_PATTERN_MODE_PANORAMIC_VALUE = 6;
        public static final int CAMERA_PATTERN_MODE_MISSION_RECORD_VALUE = 7;
        public static final int CAMERA_PATTERN_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_PATTERN_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_PATTERN_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_PATTERN_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_PATTERN_MODE_TYPE m1200findValueByNumber(int i) {
                return CAMERA_PATTERN_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_PATTERN_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_PATTERN_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_PATTERN_MODE_TYPE forNumber(int i) {
            if (i == 6) {
                return CAMERA_PATTERN_MODE_PANORAMIC;
            }
            if (i == 7) {
                return CAMERA_PATTERN_MODE_MISSION_RECORD;
            }
            if (i == 255) {
                return CAMERA_PATTERN_MODE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_PATTERN_MODE_MANUAL;
                case 1:
                    return CAMERA_PATTERN_MODE_MISSION_FLY;
                case 2:
                    return CAMERA_PATTERN_MODE_TRACK;
                case 3:
                    return CAMERA_PATTERN_MODE_DELAY_SHOOT;
                case 4:
                    return CAMERA_PATTERN_MODE_VISION_ORBIT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_PATTERN_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(4);
        }

        public static CAMERA_PATTERN_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_PATTERN_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_PHOTO_FILE_FORMAT_TYPE.class */
    public enum CAMERA_PHOTO_FILE_FORMAT_TYPE implements ProtocolMessageEnum {
        CAMERA_PHOTO_FILE_FORMAT_JPG(0),
        CAMERA_PHOTO_FILE_FORMAT_DNG(1),
        CAMERA_PHOTO_FILE_FORMAT_JPGDNG(2),
        CAMERA_PHOTO_FILE_FORMAT_RJPEG(3),
        CAMERA_PHOTO_FILE_FORMAT_RJPEGTIFF(4),
        CAMERA_PHOTO_FILE_FORMAT_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_PHOTO_FILE_FORMAT_JPG_VALUE = 0;
        public static final int CAMERA_PHOTO_FILE_FORMAT_DNG_VALUE = 1;
        public static final int CAMERA_PHOTO_FILE_FORMAT_JPGDNG_VALUE = 2;
        public static final int CAMERA_PHOTO_FILE_FORMAT_RJPEG_VALUE = 3;
        public static final int CAMERA_PHOTO_FILE_FORMAT_RJPEGTIFF_VALUE = 4;
        public static final int CAMERA_PHOTO_FILE_FORMAT_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_PHOTO_FILE_FORMAT_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_PHOTO_FILE_FORMAT_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_PHOTO_FILE_FORMAT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_PHOTO_FILE_FORMAT_TYPE m1202findValueByNumber(int i) {
                return CAMERA_PHOTO_FILE_FORMAT_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_PHOTO_FILE_FORMAT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_PHOTO_FILE_FORMAT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_PHOTO_FILE_FORMAT_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_PHOTO_FILE_FORMAT_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_PHOTO_FILE_FORMAT_JPG;
                case 1:
                    return CAMERA_PHOTO_FILE_FORMAT_DNG;
                case 2:
                    return CAMERA_PHOTO_FILE_FORMAT_JPGDNG;
                case 3:
                    return CAMERA_PHOTO_FILE_FORMAT_RJPEG;
                case 4:
                    return CAMERA_PHOTO_FILE_FORMAT_RJPEGTIFF;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_PHOTO_FILE_FORMAT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(15);
        }

        public static CAMERA_PHOTO_FILE_FORMAT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_PHOTO_FILE_FORMAT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_PREVIEW_RESOLUTION_TYPE.class */
    public enum CAMERA_PREVIEW_RESOLUTION_TYPE implements ProtocolMessageEnum {
        CAMERA_PREVIEW_RESOLUTION_480(0),
        CAMERA_PREVIEW_RESOLUTION_720(1),
        CAMERA_PREVIEW_RESOLUTION_1080(2),
        UNRECOGNIZED(-1);

        public static final int CAMERA_PREVIEW_RESOLUTION_480_VALUE = 0;
        public static final int CAMERA_PREVIEW_RESOLUTION_720_VALUE = 1;
        public static final int CAMERA_PREVIEW_RESOLUTION_1080_VALUE = 2;
        private static final Internal.EnumLiteMap<CAMERA_PREVIEW_RESOLUTION_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_PREVIEW_RESOLUTION_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_PREVIEW_RESOLUTION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_PREVIEW_RESOLUTION_TYPE m1204findValueByNumber(int i) {
                return CAMERA_PREVIEW_RESOLUTION_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_PREVIEW_RESOLUTION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_PREVIEW_RESOLUTION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_PREVIEW_RESOLUTION_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_PREVIEW_RESOLUTION_480;
            }
            if (i == 1) {
                return CAMERA_PREVIEW_RESOLUTION_720;
            }
            if (i != 2) {
                return null;
            }
            return CAMERA_PREVIEW_RESOLUTION_1080;
        }

        public static Internal.EnumLiteMap<CAMERA_PREVIEW_RESOLUTION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(38);
        }

        public static CAMERA_PREVIEW_RESOLUTION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_PREVIEW_RESOLUTION_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_RECORD_MODE_TYPE.class */
    public enum CAMERA_RECORD_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_RECORD_MODE_STANDARD(0),
        CAMERA_RECORD_MODE_SLOW_MOTION(1),
        CAMERA_RECORD_MODE_ULTRA_PIXEL(2),
        CAMERA_RECORD_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_RECORD_MODE_STANDARD_VALUE = 0;
        public static final int CAMERA_RECORD_MODE_SLOW_MOTION_VALUE = 1;
        public static final int CAMERA_RECORD_MODE_ULTRA_PIXEL_VALUE = 2;
        public static final int CAMERA_RECORD_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_RECORD_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_RECORD_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_RECORD_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_RECORD_MODE_TYPE m1206findValueByNumber(int i) {
                return CAMERA_RECORD_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_RECORD_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_RECORD_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_RECORD_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_RECORD_MODE_STANDARD;
            }
            if (i == 1) {
                return CAMERA_RECORD_MODE_SLOW_MOTION;
            }
            if (i == 2) {
                return CAMERA_RECORD_MODE_ULTRA_PIXEL;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_RECORD_MODE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_RECORD_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(3);
        }

        public static CAMERA_RECORD_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_RECORD_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_RECORD_VIDEO_FILE_STATUS.class */
    public enum CAMERA_RECORD_VIDEO_FILE_STATUS implements ProtocolMessageEnum {
        CAMERA_RECORD_VIDEO_FILE_SUCCESS(0),
        CAMERA_RECORD_VIDEO_FILE_WRITEERROR(1),
        CAMERA_RECORD_VIDEO_FILE_BUFFERFULL(2),
        CAMERA_RECORD_VIDEO_FILE_NOSPACE(3),
        CAMERA_RECORD_VIDEO_FILE_NOTSUPPORT(4),
        CAMERA_RECORD_VIDEO_FILE_SDREMOVE(5),
        CAMERA_RECORD_VIDEO_FILE_SPLIT(6),
        CAMERA_RECORD_VIDEO_FILE_FAILED(7),
        CAMERA_RECORD_VIDEO_FILE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_RECORD_VIDEO_FILE_SUCCESS_VALUE = 0;
        public static final int CAMERA_RECORD_VIDEO_FILE_WRITEERROR_VALUE = 1;
        public static final int CAMERA_RECORD_VIDEO_FILE_BUFFERFULL_VALUE = 2;
        public static final int CAMERA_RECORD_VIDEO_FILE_NOSPACE_VALUE = 3;
        public static final int CAMERA_RECORD_VIDEO_FILE_NOTSUPPORT_VALUE = 4;
        public static final int CAMERA_RECORD_VIDEO_FILE_SDREMOVE_VALUE = 5;
        public static final int CAMERA_RECORD_VIDEO_FILE_SPLIT_VALUE = 6;
        public static final int CAMERA_RECORD_VIDEO_FILE_FAILED_VALUE = 7;
        public static final int CAMERA_RECORD_VIDEO_FILE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_FILE_STATUS> internalValueMap = new Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_FILE_STATUS>() { // from class: autel.protocol.CameraDefine.CAMERA_RECORD_VIDEO_FILE_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_RECORD_VIDEO_FILE_STATUS m1208findValueByNumber(int i) {
                return CAMERA_RECORD_VIDEO_FILE_STATUS.forNumber(i);
            }
        };
        private static final CAMERA_RECORD_VIDEO_FILE_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_RECORD_VIDEO_FILE_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_RECORD_VIDEO_FILE_STATUS forNumber(int i) {
            if (i == 255) {
                return CAMERA_RECORD_VIDEO_FILE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_RECORD_VIDEO_FILE_SUCCESS;
                case 1:
                    return CAMERA_RECORD_VIDEO_FILE_WRITEERROR;
                case 2:
                    return CAMERA_RECORD_VIDEO_FILE_BUFFERFULL;
                case 3:
                    return CAMERA_RECORD_VIDEO_FILE_NOSPACE;
                case 4:
                    return CAMERA_RECORD_VIDEO_FILE_NOTSUPPORT;
                case 5:
                    return CAMERA_RECORD_VIDEO_FILE_SDREMOVE;
                case 6:
                    return CAMERA_RECORD_VIDEO_FILE_SPLIT;
                case 7:
                    return CAMERA_RECORD_VIDEO_FILE_FAILED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_FILE_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(32);
        }

        public static CAMERA_RECORD_VIDEO_FILE_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_RECORD_VIDEO_FILE_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_RECORD_VIDEO_STATUS.class */
    public enum CAMERA_RECORD_VIDEO_STATUS implements ProtocolMessageEnum {
        CAMERA_RECORD_VIDEO_START(0),
        CAMERA_RECORD_VIDEO_RECORDDING(1),
        CAMERA_RECORD_VIDEO_END(2),
        CAMERA_RECORD_VIDEO_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_RECORD_VIDEO_START_VALUE = 0;
        public static final int CAMERA_RECORD_VIDEO_RECORDDING_VALUE = 1;
        public static final int CAMERA_RECORD_VIDEO_END_VALUE = 2;
        public static final int CAMERA_RECORD_VIDEO_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_STATUS> internalValueMap = new Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_STATUS>() { // from class: autel.protocol.CameraDefine.CAMERA_RECORD_VIDEO_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_RECORD_VIDEO_STATUS m1210findValueByNumber(int i) {
                return CAMERA_RECORD_VIDEO_STATUS.forNumber(i);
            }
        };
        private static final CAMERA_RECORD_VIDEO_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_RECORD_VIDEO_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_RECORD_VIDEO_STATUS forNumber(int i) {
            if (i == 0) {
                return CAMERA_RECORD_VIDEO_START;
            }
            if (i == 1) {
                return CAMERA_RECORD_VIDEO_RECORDDING;
            }
            if (i == 2) {
                return CAMERA_RECORD_VIDEO_END;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_RECORD_VIDEO_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_RECORD_VIDEO_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(31);
        }

        public static CAMERA_RECORD_VIDEO_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_RECORD_VIDEO_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_SHUTTER_MODE_TYPE.class */
    public enum CAMERA_SHUTTER_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_SHUTTER_MODE_AUTO(0),
        CAMERA_SHUTTER_MODE_MANUAL(1),
        CAMERA_SHUTTER_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_SHUTTER_MODE_AUTO_VALUE = 0;
        public static final int CAMERA_SHUTTER_MODE_MANUAL_VALUE = 1;
        public static final int CAMERA_SHUTTER_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_SHUTTER_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_SHUTTER_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_SHUTTER_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_SHUTTER_MODE_TYPE m1212findValueByNumber(int i) {
                return CAMERA_SHUTTER_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_SHUTTER_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_SHUTTER_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_SHUTTER_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_SHUTTER_MODE_AUTO;
            }
            if (i == 1) {
                return CAMERA_SHUTTER_MODE_MANUAL;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_SHUTTER_MODE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_SHUTTER_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(20);
        }

        public static CAMERA_SHUTTER_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_SHUTTER_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_STORAGE_FORMAT_TYPE.class */
    public enum CAMERA_STORAGE_FORMAT_TYPE implements ProtocolMessageEnum {
        CAMERA_STORAGE_FORMAT_SDFAT(0),
        CAMERA_STORAGE_FORMAT_EMMCFAT(1),
        CAMERA_STORAGE_FORMAT_SDEXTFAT(2),
        UNRECOGNIZED(-1);

        public static final int CAMERA_STORAGE_FORMAT_SDFAT_VALUE = 0;
        public static final int CAMERA_STORAGE_FORMAT_EMMCFAT_VALUE = 1;
        public static final int CAMERA_STORAGE_FORMAT_SDEXTFAT_VALUE = 2;
        private static final Internal.EnumLiteMap<CAMERA_STORAGE_FORMAT_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_STORAGE_FORMAT_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_STORAGE_FORMAT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_STORAGE_FORMAT_TYPE m1214findValueByNumber(int i) {
                return CAMERA_STORAGE_FORMAT_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_STORAGE_FORMAT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_STORAGE_FORMAT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_STORAGE_FORMAT_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_STORAGE_FORMAT_SDFAT;
            }
            if (i == 1) {
                return CAMERA_STORAGE_FORMAT_EMMCFAT;
            }
            if (i != 2) {
                return null;
            }
            return CAMERA_STORAGE_FORMAT_SDEXTFAT;
        }

        public static Internal.EnumLiteMap<CAMERA_STORAGE_FORMAT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(24);
        }

        public static CAMERA_STORAGE_FORMAT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_STORAGE_FORMAT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_STORAGE_STATUS_TYPE.class */
    public enum CAMERA_STORAGE_STATUS_TYPE implements ProtocolMessageEnum {
        STORAGE_STATUS_TYPE_READY(0),
        STORAGE_STATUS_TYPE_ERROR(1),
        STORAGE_STATUS_TYPE_LOWSPEED(2),
        STORAGE_STATUS_TYPE_PROTECTED(3),
        STORAGE_STATUS_TYPE_FULL(4),
        STORAGE_STATUS_TYPE_NOCARD(5),
        STORAGE_STATUS_TYPE_UNKNOWNFILESYSTEM(6),
        STORAGE_STATUS_TYPE_LOOPRECORDLACKOFSPACE(7),
        STORAGE_STATUS_TYPE_FOMATTing(8),
        STORAGE_STATUS_TYPE_FOMATFAIL(9),
        STORAGE_STATUS_TYPE_FOMATSUCESS(10),
        UNRECOGNIZED(-1);

        public static final int STORAGE_STATUS_TYPE_READY_VALUE = 0;
        public static final int STORAGE_STATUS_TYPE_ERROR_VALUE = 1;
        public static final int STORAGE_STATUS_TYPE_LOWSPEED_VALUE = 2;
        public static final int STORAGE_STATUS_TYPE_PROTECTED_VALUE = 3;
        public static final int STORAGE_STATUS_TYPE_FULL_VALUE = 4;
        public static final int STORAGE_STATUS_TYPE_NOCARD_VALUE = 5;
        public static final int STORAGE_STATUS_TYPE_UNKNOWNFILESYSTEM_VALUE = 6;
        public static final int STORAGE_STATUS_TYPE_LOOPRECORDLACKOFSPACE_VALUE = 7;
        public static final int STORAGE_STATUS_TYPE_FOMATTing_VALUE = 8;
        public static final int STORAGE_STATUS_TYPE_FOMATFAIL_VALUE = 9;
        public static final int STORAGE_STATUS_TYPE_FOMATSUCESS_VALUE = 10;
        private static final Internal.EnumLiteMap<CAMERA_STORAGE_STATUS_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_STORAGE_STATUS_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_STORAGE_STATUS_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_STORAGE_STATUS_TYPE m1216findValueByNumber(int i) {
                return CAMERA_STORAGE_STATUS_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_STORAGE_STATUS_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_STORAGE_STATUS_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_STORAGE_STATUS_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return STORAGE_STATUS_TYPE_READY;
                case 1:
                    return STORAGE_STATUS_TYPE_ERROR;
                case 2:
                    return STORAGE_STATUS_TYPE_LOWSPEED;
                case 3:
                    return STORAGE_STATUS_TYPE_PROTECTED;
                case 4:
                    return STORAGE_STATUS_TYPE_FULL;
                case 5:
                    return STORAGE_STATUS_TYPE_NOCARD;
                case 6:
                    return STORAGE_STATUS_TYPE_UNKNOWNFILESYSTEM;
                case 7:
                    return STORAGE_STATUS_TYPE_LOOPRECORDLACKOFSPACE;
                case 8:
                    return STORAGE_STATUS_TYPE_FOMATTing;
                case 9:
                    return STORAGE_STATUS_TYPE_FOMATFAIL;
                case 10:
                    return STORAGE_STATUS_TYPE_FOMATSUCESS;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_STORAGE_STATUS_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(6);
        }

        public static CAMERA_STORAGE_STATUS_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_STORAGE_STATUS_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_STORAGE_TYPE.class */
    public enum CAMERA_STORAGE_TYPE implements ProtocolMessageEnum {
        STORAGE_TYPE_SD(0),
        STORAGE_TYPE_EMMC(1),
        STORAGE_TYPE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int STORAGE_TYPE_SD_VALUE = 0;
        public static final int STORAGE_TYPE_EMMC_VALUE = 1;
        public static final int STORAGE_TYPE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_STORAGE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_STORAGE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_STORAGE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_STORAGE_TYPE m1218findValueByNumber(int i) {
                return CAMERA_STORAGE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_STORAGE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_STORAGE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_STORAGE_TYPE forNumber(int i) {
            if (i == 0) {
                return STORAGE_TYPE_SD;
            }
            if (i == 1) {
                return STORAGE_TYPE_EMMC;
            }
            if (i != 255) {
                return null;
            }
            return STORAGE_TYPE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_STORAGE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(5);
        }

        public static CAMERA_STORAGE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_STORAGE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_SYSTEM_STATUS.class */
    public enum CAMERA_SYSTEM_STATUS implements ProtocolMessageEnum {
        CAMERA_SYSTEM_STATUS_IDLE(0),
        CAMERA_SYSTEM_STATUS_RECORDING(1),
        CAMERA_SYSTEM_STATUS_TAKINGPHOTO(2),
        CAMERA_SYSTEM_STATUS_UNREADY(3),
        CAMERA_SYSTEM_STATUS_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_SYSTEM_STATUS_IDLE_VALUE = 0;
        public static final int CAMERA_SYSTEM_STATUS_RECORDING_VALUE = 1;
        public static final int CAMERA_SYSTEM_STATUS_TAKINGPHOTO_VALUE = 2;
        public static final int CAMERA_SYSTEM_STATUS_UNREADY_VALUE = 3;
        public static final int CAMERA_SYSTEM_STATUS_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_SYSTEM_STATUS> internalValueMap = new Internal.EnumLiteMap<CAMERA_SYSTEM_STATUS>() { // from class: autel.protocol.CameraDefine.CAMERA_SYSTEM_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_SYSTEM_STATUS m1220findValueByNumber(int i) {
                return CAMERA_SYSTEM_STATUS.forNumber(i);
            }
        };
        private static final CAMERA_SYSTEM_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_SYSTEM_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_SYSTEM_STATUS forNumber(int i) {
            if (i == 255) {
                return CAMERA_SYSTEM_STATUS_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_SYSTEM_STATUS_IDLE;
                case 1:
                    return CAMERA_SYSTEM_STATUS_RECORDING;
                case 2:
                    return CAMERA_SYSTEM_STATUS_TAKINGPHOTO;
                case 3:
                    return CAMERA_SYSTEM_STATUS_UNREADY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_SYSTEM_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(1);
        }

        public static CAMERA_SYSTEM_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_SYSTEM_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_TAKE_PHOTO_MODE_TYPE.class */
    public enum CAMERA_TAKE_PHOTO_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_TAKE_PHOTO_MODE_SINGLE(0),
        CAMERA_TAKE_PHOTO_MODE_BUST(1),
        CAMERA_TAKE_PHOTO_MODE_INTERVAL(2),
        CAMERA_TAKE_PHOTO_MODE_AEB(3),
        CAMERA_TAKE_PHOTO_MODE_HYPERSEN(4),
        CAMERA_TAKE_PHOTO_MODE_PANORAMA(5),
        CAMERA_TAKE_PHOTO_MODE_MATRIX(6),
        CAMERA_TAKE_PHOTO_MODE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_TAKE_PHOTO_MODE_SINGLE_VALUE = 0;
        public static final int CAMERA_TAKE_PHOTO_MODE_BUST_VALUE = 1;
        public static final int CAMERA_TAKE_PHOTO_MODE_INTERVAL_VALUE = 2;
        public static final int CAMERA_TAKE_PHOTO_MODE_AEB_VALUE = 3;
        public static final int CAMERA_TAKE_PHOTO_MODE_HYPERSEN_VALUE = 4;
        public static final int CAMERA_TAKE_PHOTO_MODE_PANORAMA_VALUE = 5;
        public static final int CAMERA_TAKE_PHOTO_MODE_MATRIX_VALUE = 6;
        public static final int CAMERA_TAKE_PHOTO_MODE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_TAKE_PHOTO_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_TAKE_PHOTO_MODE_TYPE m1222findValueByNumber(int i) {
                return CAMERA_TAKE_PHOTO_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_TAKE_PHOTO_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_TAKE_PHOTO_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_TAKE_PHOTO_MODE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_TAKE_PHOTO_MODE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_TAKE_PHOTO_MODE_SINGLE;
                case 1:
                    return CAMERA_TAKE_PHOTO_MODE_BUST;
                case 2:
                    return CAMERA_TAKE_PHOTO_MODE_INTERVAL;
                case 3:
                    return CAMERA_TAKE_PHOTO_MODE_AEB;
                case 4:
                    return CAMERA_TAKE_PHOTO_MODE_HYPERSEN;
                case 5:
                    return CAMERA_TAKE_PHOTO_MODE_PANORAMA;
                case 6:
                    return CAMERA_TAKE_PHOTO_MODE_MATRIX;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(2);
        }

        public static CAMERA_TAKE_PHOTO_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_TAKE_PHOTO_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_TAKE_PHOTO_STATUS.class */
    public enum CAMERA_TAKE_PHOTO_STATUS implements ProtocolMessageEnum {
        CAMERA_TAKE_PHOTO_START(0),
        CAMERA_TAKE_PHOTO_END(1),
        CAMERA_TAKE_PHOTO_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_TAKE_PHOTO_START_VALUE = 0;
        public static final int CAMERA_TAKE_PHOTO_END_VALUE = 1;
        public static final int CAMERA_TAKE_PHOTO_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_STATUS> internalValueMap = new Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_STATUS>() { // from class: autel.protocol.CameraDefine.CAMERA_TAKE_PHOTO_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_TAKE_PHOTO_STATUS m1224findValueByNumber(int i) {
                return CAMERA_TAKE_PHOTO_STATUS.forNumber(i);
            }
        };
        private static final CAMERA_TAKE_PHOTO_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_TAKE_PHOTO_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_TAKE_PHOTO_STATUS forNumber(int i) {
            if (i == 0) {
                return CAMERA_TAKE_PHOTO_START;
            }
            if (i == 1) {
                return CAMERA_TAKE_PHOTO_END;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_TAKE_PHOTO_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_TAKE_PHOTO_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(30);
        }

        public static CAMERA_TAKE_PHOTO_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_TAKE_PHOTO_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_ANTIFLICKER_TYPE.class */
    public enum CAMERA_VIDEO_ANTIFLICKER_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_ANTIFLICKER_AUTO(0),
        CAMERA_VIDEO_ANTIFLICKER_50HZ(1),
        CAMERA_VIDEO_ANTIFLICKER_60HZ(2),
        CAMERA_VIDEO_ANTIFLICKER_CLOSE(3),
        CAMERA_VIDEO_ANTIFLICKER_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_ANTIFLICKER_AUTO_VALUE = 0;
        public static final int CAMERA_VIDEO_ANTIFLICKER_50HZ_VALUE = 1;
        public static final int CAMERA_VIDEO_ANTIFLICKER_60HZ_VALUE = 2;
        public static final int CAMERA_VIDEO_ANTIFLICKER_CLOSE_VALUE = 3;
        public static final int CAMERA_VIDEO_ANTIFLICKER_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_ANTIFLICKER_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_ANTIFLICKER_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_ANTIFLICKER_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_ANTIFLICKER_TYPE m1226findValueByNumber(int i) {
                return CAMERA_VIDEO_ANTIFLICKER_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_ANTIFLICKER_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_ANTIFLICKER_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_ANTIFLICKER_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_VIDEO_ANTIFLICKER_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_VIDEO_ANTIFLICKER_AUTO;
                case 1:
                    return CAMERA_VIDEO_ANTIFLICKER_50HZ;
                case 2:
                    return CAMERA_VIDEO_ANTIFLICKER_60HZ;
                case 3:
                    return CAMERA_VIDEO_ANTIFLICKER_CLOSE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_ANTIFLICKER_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(10);
        }

        public static CAMERA_VIDEO_ANTIFLICKER_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_ANTIFLICKER_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_BITRATE_TYPE.class */
    public enum CAMERA_VIDEO_BITRATE_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_BITRATE_VBR(0),
        CAMERA_VIDEO_BITRATE_CBR(1),
        CAMERA_VIDEO_BITRATE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_BITRATE_VBR_VALUE = 0;
        public static final int CAMERA_VIDEO_BITRATE_CBR_VALUE = 1;
        public static final int CAMERA_VIDEO_BITRATE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_BITRATE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_BITRATE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_BITRATE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_BITRATE_TYPE m1228findValueByNumber(int i) {
                return CAMERA_VIDEO_BITRATE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_BITRATE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_BITRATE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_BITRATE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_VIDEO_BITRATE_VBR;
            }
            if (i == 1) {
                return CAMERA_VIDEO_BITRATE_CBR;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_VIDEO_BITRATE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_BITRATE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(9);
        }

        public static CAMERA_VIDEO_BITRATE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_BITRATE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE.class */
    public enum CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_COMPRESSION_PROFILE_LINE(0),
        CAMERA_VIDEO_COMPRESSION_PROFILE_MAIN(1),
        CAMERA_VIDEO_COMPRESSION_PROFILE_HIGH(3),
        CAMERA_VIDEO_COMPRESSION_PROFILE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_COMPRESSION_PROFILE_LINE_VALUE = 0;
        public static final int CAMERA_VIDEO_COMPRESSION_PROFILE_MAIN_VALUE = 1;
        public static final int CAMERA_VIDEO_COMPRESSION_PROFILE_HIGH_VALUE = 3;
        public static final int CAMERA_VIDEO_COMPRESSION_PROFILE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE m1230findValueByNumber(int i) {
                return CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_VIDEO_COMPRESSION_PROFILE_LINE;
            }
            if (i == 1) {
                return CAMERA_VIDEO_COMPRESSION_PROFILE_MAIN;
            }
            if (i == 3) {
                return CAMERA_VIDEO_COMPRESSION_PROFILE_HIGH;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_VIDEO_COMPRESSION_PROFILE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(8);
        }

        public static CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_COMPRESSION_PROFILE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE.class */
    public enum CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_COMPRESSION_STANDARD_H264(0),
        CAMERA_VIDEO_COMPRESSION_STANDARD_H265(1),
        CAMERA_VIDEO_COMPRESSION_STANDARD_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_COMPRESSION_STANDARD_H264_VALUE = 0;
        public static final int CAMERA_VIDEO_COMPRESSION_STANDARD_H265_VALUE = 1;
        public static final int CAMERA_VIDEO_COMPRESSION_STANDARD_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE m1232findValueByNumber(int i) {
                return CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_VIDEO_COMPRESSION_STANDARD_H264;
            }
            if (i == 1) {
                return CAMERA_VIDEO_COMPRESSION_STANDARD_H265;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_VIDEO_COMPRESSION_STANDARD_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(7);
        }

        public static CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_COMPRESSION_STANDARD_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_FILE_FORMAT_TYPE.class */
    public enum CAMERA_VIDEO_FILE_FORMAT_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_FILE_FORMAT_MOV(0),
        CAMERA_VIDEO_FILE_FORMAT_MP4(1),
        CAMERA_VIDEO_FILE_FORMAT_TIFF(2),
        CAMERA_VIDEO_FILE_FORMAT_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_FILE_FORMAT_MOV_VALUE = 0;
        public static final int CAMERA_VIDEO_FILE_FORMAT_MP4_VALUE = 1;
        public static final int CAMERA_VIDEO_FILE_FORMAT_TIFF_VALUE = 2;
        public static final int CAMERA_VIDEO_FILE_FORMAT_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_FILE_FORMAT_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_FILE_FORMAT_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_FILE_FORMAT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_FILE_FORMAT_TYPE m1234findValueByNumber(int i) {
                return CAMERA_VIDEO_FILE_FORMAT_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_FILE_FORMAT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_FILE_FORMAT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_FILE_FORMAT_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_VIDEO_FILE_FORMAT_MOV;
            }
            if (i == 1) {
                return CAMERA_VIDEO_FILE_FORMAT_MP4;
            }
            if (i == 2) {
                return CAMERA_VIDEO_FILE_FORMAT_TIFF;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_VIDEO_FILE_FORMAT_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_FILE_FORMAT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(16);
        }

        public static CAMERA_VIDEO_FILE_FORMAT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_FILE_FORMAT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_VIDEO_STANDARD_TYPE.class */
    public enum CAMERA_VIDEO_STANDARD_TYPE implements ProtocolMessageEnum {
        CAMERA_VIDEO_STANDARD_PAL(0),
        CAMERA_VIDEO_STANDARD_NTSC(1),
        CAMERA_VIDEO_STANDARD_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_VIDEO_STANDARD_PAL_VALUE = 0;
        public static final int CAMERA_VIDEO_STANDARD_NTSC_VALUE = 1;
        public static final int CAMERA_VIDEO_STANDARD_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_VIDEO_STANDARD_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_VIDEO_STANDARD_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_VIDEO_STANDARD_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_VIDEO_STANDARD_TYPE m1236findValueByNumber(int i) {
                return CAMERA_VIDEO_STANDARD_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_VIDEO_STANDARD_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_VIDEO_STANDARD_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_VIDEO_STANDARD_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_VIDEO_STANDARD_PAL;
            }
            if (i == 1) {
                return CAMERA_VIDEO_STANDARD_NTSC;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_VIDEO_STANDARD_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_VIDEO_STANDARD_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(11);
        }

        public static CAMERA_VIDEO_STANDARD_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_VIDEO_STANDARD_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_WHITE_BALANCE_TYPE.class */
    public enum CAMERA_WHITE_BALANCE_TYPE implements ProtocolMessageEnum {
        CAMERA_WHITE_BALANCE_AUTO(0),
        CAMERA_WHITE_BALANCE_SUNNY(1),
        CAMERA_WHITE_BALANCE_CLOUDY(2),
        CAMERA_WHITE_BALANCE_INCANDESCENT(3),
        CAMERA_WHITE_BALANCE_FLUORESCENT(4),
        CAMERA_WHITE_BALANCE_CUSTOM(5),
        CAMERA_WHITE_BALANCE_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_WHITE_BALANCE_AUTO_VALUE = 0;
        public static final int CAMERA_WHITE_BALANCE_SUNNY_VALUE = 1;
        public static final int CAMERA_WHITE_BALANCE_CLOUDY_VALUE = 2;
        public static final int CAMERA_WHITE_BALANCE_INCANDESCENT_VALUE = 3;
        public static final int CAMERA_WHITE_BALANCE_FLUORESCENT_VALUE = 4;
        public static final int CAMERA_WHITE_BALANCE_CUSTOM_VALUE = 5;
        public static final int CAMERA_WHITE_BALANCE_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_WHITE_BALANCE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_WHITE_BALANCE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_WHITE_BALANCE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_WHITE_BALANCE_TYPE m1238findValueByNumber(int i) {
                return CAMERA_WHITE_BALANCE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_WHITE_BALANCE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_WHITE_BALANCE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_WHITE_BALANCE_TYPE forNumber(int i) {
            if (i == 255) {
                return CAMERA_WHITE_BALANCE_UNKNOWN;
            }
            switch (i) {
                case 0:
                    return CAMERA_WHITE_BALANCE_AUTO;
                case 1:
                    return CAMERA_WHITE_BALANCE_SUNNY;
                case 2:
                    return CAMERA_WHITE_BALANCE_CLOUDY;
                case 3:
                    return CAMERA_WHITE_BALANCE_INCANDESCENT;
                case 4:
                    return CAMERA_WHITE_BALANCE_FLUORESCENT;
                case 5:
                    return CAMERA_WHITE_BALANCE_CUSTOM;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CAMERA_WHITE_BALANCE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(18);
        }

        public static CAMERA_WHITE_BALANCE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_WHITE_BALANCE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$CAMERA_WORK_MODE_TYPE.class */
    public enum CAMERA_WORK_MODE_TYPE implements ProtocolMessageEnum {
        CAMERA_WORK_MODE_RECORD(0),
        CAMERA_WORK_MODE_PHOTO(1),
        CAMERA_WORK_UNKNOWN(255),
        UNRECOGNIZED(-1);

        public static final int CAMERA_WORK_MODE_RECORD_VALUE = 0;
        public static final int CAMERA_WORK_MODE_PHOTO_VALUE = 1;
        public static final int CAMERA_WORK_UNKNOWN_VALUE = 255;
        private static final Internal.EnumLiteMap<CAMERA_WORK_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<CAMERA_WORK_MODE_TYPE>() { // from class: autel.protocol.CameraDefine.CAMERA_WORK_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CAMERA_WORK_MODE_TYPE m1240findValueByNumber(int i) {
                return CAMERA_WORK_MODE_TYPE.forNumber(i);
            }
        };
        private static final CAMERA_WORK_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CAMERA_WORK_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CAMERA_WORK_MODE_TYPE forNumber(int i) {
            if (i == 0) {
                return CAMERA_WORK_MODE_RECORD;
            }
            if (i == 1) {
                return CAMERA_WORK_MODE_PHOTO;
            }
            if (i != 255) {
                return null;
            }
            return CAMERA_WORK_UNKNOWN;
        }

        public static Internal.EnumLiteMap<CAMERA_WORK_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(0);
        }

        public static CAMERA_WORK_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CAMERA_WORK_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CameraDefine$GIMBALE_ROTATE_DIRECTION_TYPE.class */
    public enum GIMBALE_ROTATE_DIRECTION_TYPE implements ProtocolMessageEnum {
        GIMBALE_ROTATE_DIRECTION_CLOCKWISE(0),
        GIMBALE_ROTATE_DIRECTION_COUNTER_CLOCKWISE(1),
        UNRECOGNIZED(-1);

        public static final int GIMBALE_ROTATE_DIRECTION_CLOCKWISE_VALUE = 0;
        public static final int GIMBALE_ROTATE_DIRECTION_COUNTER_CLOCKWISE_VALUE = 1;
        private static final Internal.EnumLiteMap<GIMBALE_ROTATE_DIRECTION_TYPE> internalValueMap = new Internal.EnumLiteMap<GIMBALE_ROTATE_DIRECTION_TYPE>() { // from class: autel.protocol.CameraDefine.GIMBALE_ROTATE_DIRECTION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GIMBALE_ROTATE_DIRECTION_TYPE m1242findValueByNumber(int i) {
                return GIMBALE_ROTATE_DIRECTION_TYPE.forNumber(i);
            }
        };
        private static final GIMBALE_ROTATE_DIRECTION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static GIMBALE_ROTATE_DIRECTION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static GIMBALE_ROTATE_DIRECTION_TYPE forNumber(int i) {
            if (i == 0) {
                return GIMBALE_ROTATE_DIRECTION_CLOCKWISE;
            }
            if (i != 1) {
                return null;
            }
            return GIMBALE_ROTATE_DIRECTION_COUNTER_CLOCKWISE;
        }

        public static Internal.EnumLiteMap<GIMBALE_ROTATE_DIRECTION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) s.a(14);
        }

        public static GIMBALE_ROTATE_DIRECTION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        GIMBALE_ROTATE_DIRECTION_TYPE(int i) {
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

    private CameraDefine() {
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
