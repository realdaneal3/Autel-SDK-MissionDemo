package autel.protocol;

import com.autel.base.proguard.b;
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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage.class */
public final class VersionMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneVersionItem_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneVersionItem_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneVersionInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneVersionInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014VersionMessage.proto\u0012\u000eautel.protocol\"â\u0001\n\u0010DroneVersionItem\u0012\u0013\n\u000bcomponentID\u0018\u0001 \u0001(\u0005\u0012\u0013\n\u000bcomponentSN\u0018\u0002 \u0001(\t\u0012\u0017\n\u000fhardwareVersion\u0018\u0003 \u0001(\t\u0012\u0017\n\u000fsoftwareVersion\u0018\u0004 \u0001(\t\u0012\u0016\n\u000ecomponentModel\u0018\u0005 \u0001(\u0005\u0012\u0019\n\u0011strComponentModel\u0018\u0006 \u0001(\t\u0012\r\n\u0005label\u0018\u0007 \u0001(\t\u0012\u0015\n\rcomponentType\u0018\b \u0001(\u0005\u0012\u0019\n\u0011bootloaderVersion\u0018\t \u0001(\t\"M\n\u0010DroneVersionInfo\u00129\n\u000fversionInfoList\u0018\u0001 \u0003(\u000b2 .autel.protocol.DroneVersionItem*\u0093\t\n\u0014DRONE_COMPONENT_TYPE\u0012\u0014\n\u0010COMPONENT_UNKNOW\u0010��\u0012\u001a\n\u0015COMPONENT_SYSTEM_PACK\u0010è\u0007\u0012\u0012\n\rCOMPONENT_MIF\u0010é\u0007\u0012\u0016\n\u0011COMPONENT_PLANNER\u0010ê\u0007\u0012\u0012\n\rCOMPONENT_SOA\u0010ë\u0007\u0012\u0018\n\u0013COMPONENT_AISERVICE\u0010ì\u0007\u0012\u001e\n\u0019COMPONENT_MISSION_MANAGER\u0010í\u0007\u0012\u001e\n\u0019COMPONENT_SERVICE_CONTROL\u0010î\u0007\u0012\u001a\n\u0015COMPONENT_FCS_GATEWAY\u0010ï\u0007\u0012 \n\u001bCOMPONENT_TARGET_ESTIMATION\u0010ð\u0007\u0012\u001c\n\u0017COMPONENT_TARGET_CAMERA\u0010ñ\u0007\u0012\u001b\n\u0016COMPONENT_TARGET_RADAR\u0010ò\u0007\u0012\u001d\n\u0018COMPONENT_TARGET_UPGRADE\u0010ó\u0007\u0012\u001e\n\u0019COMPONENT_TARGET_REMOTEID\u0010ô\u0007\u0012\u0019\n\u0014COMPONENT_TARGET_FCS\u0010õ\u0007\u0012\u001d\n\u0018COMPONENT_TARGET_BATTERY\u0010ö\u0007\u0012\u001c\n\u0017COMPONENT_TARGET_GIMBAL\u0010÷\u0007\u0012\u0019\n\u0014COMPONENT_TARGET_ESC\u0010ø\u0007\u0012\"\n\u001dCOMPONENT_TYPE_SYSTEM_MANAGER\u0010ù\u0007\u0012#\n\u001eCOMPONENT_TYPE_PLATFORM_VISION\u0010ú\u0007\u0012$\n\u001fCOMPONENT_TYPE_PLATFORM_SKYLINK\u0010û\u0007\u0012\u001e\n\u0019COMPONENT_TYPE_FILL_LIGHT\u0010ü\u0007\u0012 \n\u001bCOMPONENT_TYPE_AUTEL_VISION\u0010ý\u0007\u0012!\n\u001cCOMPONENT_TYPE_LOG_COLLECTOR\u0010þ\u0007\u0012\u001d\n\u0018COMPONENT_TYPE_MICRO_FTP\u0010ÿ\u0007\u0012!\n\u001cCOMPONENT_TYPE_ATSERVICE_AIR\u0010\u0080\b\u0012\u001f\n\u001aCOMPONENT_TYPE_NIGHT_LIGHT\u0010\u0081\b\u0012\u001d\n\u0018COMPONENT_TYPE_TIME_SYNC\u0010\u0082\b\u0012\u0017\n\u0012COMPONENT_TYPE_APP\u0010\u0083\b\u0012!\n\u001cCOMPONENT_TYPE_ALBUM_MANAGER\u0010\u0084\b\u0012\u001c\n\u0017COMPONENT_TYPE_ACCPROXY\u0010\u0085\b\u0012\u0011\n\fCOMPONENT_RC\u0010Ì\b\u0012\u0012\n\rCOMPONENT_MCU\u0010Í\b\u0012\u0017\n\u0012COMPONENT_TRANSMIT\u0010Î\b\u0012\u0014\n\u000fCOMPONENT_MOTOR\u0010Ï\b\u0012\u001b\n\u0016COMPONENT_ATSERVICE_RC\u0010Ð\b\u0012\"\n\u001dCOMPONENT_PROTOCOL_GATEWAY_RC\u0010Ñ\b\u0012 \n\u001bCOMPONENT_SYSTEM_MANAGER_RC\u0010Ò\b\u0012\u001b\n\u0016COMPONENT_SYSTEM_CHECK\u0010°\t*<\n\u0019DRONE_CAMERA_DEVICES_TYPE\u0012\u001f\n\u001bCAMERA_DEVICES_TYPE_UNKNOWN\u0010��*4\n\u0012DRONE_DEVICES_TYPE\u0012\u001e\n\u001aDRONE_DEVICES_TYPE_UNKNOWN\u0010��*ó\u0001\n\u000fRC_DEVICES_TYPE\u0012\u0011\n\rDEVICE_EVO_RC\u0010��\u0012\u0015\n\u0011DEVICE_EVO_RC_660\u0010\u0001\u0012\u0013\n\u000fDEVICE_EVO_LITE\u0010\u0002\u0012\u0013\n\u000fDEVICE_EVO_NANO\u0010\u0003\u0012\u0014\n\u0010DEVICE_LIVE_DECK\u0010\u0004\u0012\u0016\n\u0012DEVICE_EVO_ADVANCE\u0010\u0005\u0012\u0013\n\u000fDEVICE_EVO_NEST\u0010\u0006\u0012\u001a\n\u0016DEVICE_DRAGONFISH_NEST\u0010\u0007\u0012\u0012\n\u000eDEVICE_MODEL_X\u0010\b\u0012\u0019\n\u0014DEVICE_PROPERTY_BUTT\u0010ÿ\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DRONE_CAMERA_DEVICES_TYPE.class */
    public enum DRONE_CAMERA_DEVICES_TYPE implements ProtocolMessageEnum {
        CAMERA_DEVICES_TYPE_UNKNOWN(0),
        UNRECOGNIZED(-1);

        public static final int CAMERA_DEVICES_TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<DRONE_CAMERA_DEVICES_TYPE> internalValueMap = new Internal.EnumLiteMap<DRONE_CAMERA_DEVICES_TYPE>() { // from class: autel.protocol.VersionMessage.DRONE_CAMERA_DEVICES_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_CAMERA_DEVICES_TYPE m10717findValueByNumber(int i) {
                return DRONE_CAMERA_DEVICES_TYPE.forNumber(i);
            }
        };
        private static final DRONE_CAMERA_DEVICES_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_CAMERA_DEVICES_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_CAMERA_DEVICES_TYPE forNumber(int i) {
            if (i != 0) {
                return null;
            }
            return CAMERA_DEVICES_TYPE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<DRONE_CAMERA_DEVICES_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VersionMessage.getDescriptor().getEnumTypes().get(1);
        }

        public static DRONE_CAMERA_DEVICES_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_CAMERA_DEVICES_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DRONE_COMPONENT_TYPE.class */
    public enum DRONE_COMPONENT_TYPE implements ProtocolMessageEnum {
        COMPONENT_UNKNOW(0),
        COMPONENT_SYSTEM_PACK(1000),
        COMPONENT_MIF(1001),
        COMPONENT_PLANNER(1002),
        COMPONENT_SOA(1003),
        COMPONENT_AISERVICE(1004),
        COMPONENT_MISSION_MANAGER(1005),
        COMPONENT_SERVICE_CONTROL(1006),
        COMPONENT_FCS_GATEWAY(1007),
        COMPONENT_TARGET_ESTIMATION(1008),
        COMPONENT_TARGET_CAMERA(1009),
        COMPONENT_TARGET_RADAR(1010),
        COMPONENT_TARGET_UPGRADE(1011),
        COMPONENT_TARGET_REMOTEID(COMPONENT_TARGET_REMOTEID_VALUE),
        COMPONENT_TARGET_FCS(COMPONENT_TARGET_FCS_VALUE),
        COMPONENT_TARGET_BATTERY(COMPONENT_TARGET_BATTERY_VALUE),
        COMPONENT_TARGET_GIMBAL(1015),
        COMPONENT_TARGET_ESC(COMPONENT_TARGET_ESC_VALUE),
        COMPONENT_TYPE_SYSTEM_MANAGER(COMPONENT_TYPE_SYSTEM_MANAGER_VALUE),
        COMPONENT_TYPE_PLATFORM_VISION(COMPONENT_TYPE_PLATFORM_VISION_VALUE),
        COMPONENT_TYPE_PLATFORM_SKYLINK(COMPONENT_TYPE_PLATFORM_SKYLINK_VALUE),
        COMPONENT_TYPE_FILL_LIGHT(COMPONENT_TYPE_FILL_LIGHT_VALUE),
        COMPONENT_TYPE_AUTEL_VISION(1021),
        COMPONENT_TYPE_LOG_COLLECTOR(COMPONENT_TYPE_LOG_COLLECTOR_VALUE),
        COMPONENT_TYPE_MICRO_FTP(COMPONENT_TYPE_MICRO_FTP_VALUE),
        COMPONENT_TYPE_ATSERVICE_AIR(1024),
        COMPONENT_TYPE_NIGHT_LIGHT(COMPONENT_TYPE_NIGHT_LIGHT_VALUE),
        COMPONENT_TYPE_TIME_SYNC(COMPONENT_TYPE_TIME_SYNC_VALUE),
        COMPONENT_TYPE_APP(COMPONENT_TYPE_APP_VALUE),
        COMPONENT_TYPE_ALBUM_MANAGER(COMPONENT_TYPE_ALBUM_MANAGER_VALUE),
        COMPONENT_TYPE_ACCPROXY(COMPONENT_TYPE_ACCPROXY_VALUE),
        COMPONENT_RC(1100),
        COMPONENT_MCU(COMPONENT_MCU_VALUE),
        COMPONENT_TRANSMIT(COMPONENT_TRANSMIT_VALUE),
        COMPONENT_MOTOR(COMPONENT_MOTOR_VALUE),
        COMPONENT_ATSERVICE_RC(COMPONENT_ATSERVICE_RC_VALUE),
        COMPONENT_PROTOCOL_GATEWAY_RC(COMPONENT_PROTOCOL_GATEWAY_RC_VALUE),
        COMPONENT_SYSTEM_MANAGER_RC(COMPONENT_SYSTEM_MANAGER_RC_VALUE),
        COMPONENT_SYSTEM_CHECK(1200),
        UNRECOGNIZED(-1);

        public static final int COMPONENT_UNKNOW_VALUE = 0;
        public static final int COMPONENT_SYSTEM_PACK_VALUE = 1000;
        public static final int COMPONENT_MIF_VALUE = 1001;
        public static final int COMPONENT_PLANNER_VALUE = 1002;
        public static final int COMPONENT_SOA_VALUE = 1003;
        public static final int COMPONENT_AISERVICE_VALUE = 1004;
        public static final int COMPONENT_MISSION_MANAGER_VALUE = 1005;
        public static final int COMPONENT_SERVICE_CONTROL_VALUE = 1006;
        public static final int COMPONENT_FCS_GATEWAY_VALUE = 1007;
        public static final int COMPONENT_TARGET_ESTIMATION_VALUE = 1008;
        public static final int COMPONENT_TARGET_CAMERA_VALUE = 1009;
        public static final int COMPONENT_TARGET_RADAR_VALUE = 1010;
        public static final int COMPONENT_TARGET_UPGRADE_VALUE = 1011;
        public static final int COMPONENT_TARGET_REMOTEID_VALUE = 1012;
        public static final int COMPONENT_TARGET_FCS_VALUE = 1013;
        public static final int COMPONENT_TARGET_BATTERY_VALUE = 1014;
        public static final int COMPONENT_TARGET_GIMBAL_VALUE = 1015;
        public static final int COMPONENT_TARGET_ESC_VALUE = 1016;
        public static final int COMPONENT_TYPE_SYSTEM_MANAGER_VALUE = 1017;
        public static final int COMPONENT_TYPE_PLATFORM_VISION_VALUE = 1018;
        public static final int COMPONENT_TYPE_PLATFORM_SKYLINK_VALUE = 1019;
        public static final int COMPONENT_TYPE_FILL_LIGHT_VALUE = 1020;
        public static final int COMPONENT_TYPE_AUTEL_VISION_VALUE = 1021;
        public static final int COMPONENT_TYPE_LOG_COLLECTOR_VALUE = 1022;
        public static final int COMPONENT_TYPE_MICRO_FTP_VALUE = 1023;
        public static final int COMPONENT_TYPE_ATSERVICE_AIR_VALUE = 1024;
        public static final int COMPONENT_TYPE_NIGHT_LIGHT_VALUE = 1025;
        public static final int COMPONENT_TYPE_TIME_SYNC_VALUE = 1026;
        public static final int COMPONENT_TYPE_APP_VALUE = 1027;
        public static final int COMPONENT_TYPE_ALBUM_MANAGER_VALUE = 1028;
        public static final int COMPONENT_TYPE_ACCPROXY_VALUE = 1029;
        public static final int COMPONENT_RC_VALUE = 1100;
        public static final int COMPONENT_MCU_VALUE = 1101;
        public static final int COMPONENT_TRANSMIT_VALUE = 1102;
        public static final int COMPONENT_MOTOR_VALUE = 1103;
        public static final int COMPONENT_ATSERVICE_RC_VALUE = 1104;
        public static final int COMPONENT_PROTOCOL_GATEWAY_RC_VALUE = 1105;
        public static final int COMPONENT_SYSTEM_MANAGER_RC_VALUE = 1106;
        public static final int COMPONENT_SYSTEM_CHECK_VALUE = 1200;
        private static final Internal.EnumLiteMap<DRONE_COMPONENT_TYPE> internalValueMap = new Internal.EnumLiteMap<DRONE_COMPONENT_TYPE>() { // from class: autel.protocol.VersionMessage.DRONE_COMPONENT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_COMPONENT_TYPE m10719findValueByNumber(int i) {
                return DRONE_COMPONENT_TYPE.forNumber(i);
            }
        };
        private static final DRONE_COMPONENT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_COMPONENT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_COMPONENT_TYPE forNumber(int i) {
            if (i == 0) {
                return COMPONENT_UNKNOW;
            }
            if (i == 1200) {
                return COMPONENT_SYSTEM_CHECK;
            }
            switch (i) {
                case 1000:
                    return COMPONENT_SYSTEM_PACK;
                case 1001:
                    return COMPONENT_MIF;
                case 1002:
                    return COMPONENT_PLANNER;
                case 1003:
                    return COMPONENT_SOA;
                case 1004:
                    return COMPONENT_AISERVICE;
                case 1005:
                    return COMPONENT_MISSION_MANAGER;
                case 1006:
                    return COMPONENT_SERVICE_CONTROL;
                case 1007:
                    return COMPONENT_FCS_GATEWAY;
                case 1008:
                    return COMPONENT_TARGET_ESTIMATION;
                case 1009:
                    return COMPONENT_TARGET_CAMERA;
                case 1010:
                    return COMPONENT_TARGET_RADAR;
                case 1011:
                    return COMPONENT_TARGET_UPGRADE;
                case COMPONENT_TARGET_REMOTEID_VALUE:
                    return COMPONENT_TARGET_REMOTEID;
                case COMPONENT_TARGET_FCS_VALUE:
                    return COMPONENT_TARGET_FCS;
                case COMPONENT_TARGET_BATTERY_VALUE:
                    return COMPONENT_TARGET_BATTERY;
                case 1015:
                    return COMPONENT_TARGET_GIMBAL;
                case COMPONENT_TARGET_ESC_VALUE:
                    return COMPONENT_TARGET_ESC;
                case COMPONENT_TYPE_SYSTEM_MANAGER_VALUE:
                    return COMPONENT_TYPE_SYSTEM_MANAGER;
                case COMPONENT_TYPE_PLATFORM_VISION_VALUE:
                    return COMPONENT_TYPE_PLATFORM_VISION;
                case COMPONENT_TYPE_PLATFORM_SKYLINK_VALUE:
                    return COMPONENT_TYPE_PLATFORM_SKYLINK;
                case COMPONENT_TYPE_FILL_LIGHT_VALUE:
                    return COMPONENT_TYPE_FILL_LIGHT;
                case 1021:
                    return COMPONENT_TYPE_AUTEL_VISION;
                case COMPONENT_TYPE_LOG_COLLECTOR_VALUE:
                    return COMPONENT_TYPE_LOG_COLLECTOR;
                case COMPONENT_TYPE_MICRO_FTP_VALUE:
                    return COMPONENT_TYPE_MICRO_FTP;
                case 1024:
                    return COMPONENT_TYPE_ATSERVICE_AIR;
                case COMPONENT_TYPE_NIGHT_LIGHT_VALUE:
                    return COMPONENT_TYPE_NIGHT_LIGHT;
                case COMPONENT_TYPE_TIME_SYNC_VALUE:
                    return COMPONENT_TYPE_TIME_SYNC;
                case COMPONENT_TYPE_APP_VALUE:
                    return COMPONENT_TYPE_APP;
                case COMPONENT_TYPE_ALBUM_MANAGER_VALUE:
                    return COMPONENT_TYPE_ALBUM_MANAGER;
                case COMPONENT_TYPE_ACCPROXY_VALUE:
                    return COMPONENT_TYPE_ACCPROXY;
                default:
                    switch (i) {
                        case 1100:
                            return COMPONENT_RC;
                        case COMPONENT_MCU_VALUE:
                            return COMPONENT_MCU;
                        case COMPONENT_TRANSMIT_VALUE:
                            return COMPONENT_TRANSMIT;
                        case COMPONENT_MOTOR_VALUE:
                            return COMPONENT_MOTOR;
                        case COMPONENT_ATSERVICE_RC_VALUE:
                            return COMPONENT_ATSERVICE_RC;
                        case COMPONENT_PROTOCOL_GATEWAY_RC_VALUE:
                            return COMPONENT_PROTOCOL_GATEWAY_RC;
                        case COMPONENT_SYSTEM_MANAGER_RC_VALUE:
                            return COMPONENT_SYSTEM_MANAGER_RC;
                        default:
                            return null;
                    }
            }
        }

        public static Internal.EnumLiteMap<DRONE_COMPONENT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VersionMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static DRONE_COMPONENT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_COMPONENT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DRONE_DEVICES_TYPE.class */
    public enum DRONE_DEVICES_TYPE implements ProtocolMessageEnum {
        DRONE_DEVICES_TYPE_UNKNOWN(0),
        UNRECOGNIZED(-1);

        public static final int DRONE_DEVICES_TYPE_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<DRONE_DEVICES_TYPE> internalValueMap = new Internal.EnumLiteMap<DRONE_DEVICES_TYPE>() { // from class: autel.protocol.VersionMessage.DRONE_DEVICES_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_DEVICES_TYPE m10721findValueByNumber(int i) {
                return DRONE_DEVICES_TYPE.forNumber(i);
            }
        };
        private static final DRONE_DEVICES_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_DEVICES_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_DEVICES_TYPE forNumber(int i) {
            if (i != 0) {
                return null;
            }
            return DRONE_DEVICES_TYPE_UNKNOWN;
        }

        public static Internal.EnumLiteMap<DRONE_DEVICES_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VersionMessage.getDescriptor().getEnumTypes().get(2);
        }

        public static DRONE_DEVICES_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_DEVICES_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionInfo.class */
    public static final class DroneVersionInfo extends GeneratedMessageV3 implements DroneVersionInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VERSIONINFOLIST_FIELD_NUMBER = 1;
        private static final DroneVersionInfo DEFAULT_INSTANCE = new DroneVersionInfo();
        private static final Parser<DroneVersionInfo> PARSER = new AbstractParser<DroneVersionInfo>() { // from class: autel.protocol.VersionMessage.DroneVersionInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneVersionInfo m10730parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneVersionInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneVersionItem> versionInfoList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneVersionInfoOrBuilder {
            private int bitField0_;
            private List<DroneVersionItem> versionInfoList_;
            private RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> versionInfoListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionInfo_descriptor;
            }

            private Builder() {
                this.versionInfoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.versionInfoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getVersionInfoListFieldBuilder();
                }
            }

            private void ensureVersionInfoListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.versionInfoList_ = new ArrayList(this.versionInfoList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> getVersionInfoListFieldBuilder() {
                if (this.versionInfoListBuilder_ == null) {
                    this.versionInfoListBuilder_ = new RepeatedFieldBuilderV3<>(this.versionInfoList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.versionInfoList_ = null;
                }
                return this.versionInfoListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneVersionInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10763clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.versionInfoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionInfo m10765getDefaultInstanceForType() {
                return DroneVersionInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionInfo m10762build() throws UninitializedMessageException {
                DroneVersionInfo droneVersionInfoM10761buildPartial = m10761buildPartial();
                if (droneVersionInfoM10761buildPartial.isInitialized()) {
                    return droneVersionInfoM10761buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneVersionInfoM10761buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionInfo m10761buildPartial() {
                DroneVersionInfo droneVersionInfo = new DroneVersionInfo(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.versionInfoList_ = Collections.unmodifiableList(this.versionInfoList_);
                        this.bitField0_ &= -2;
                    }
                    droneVersionInfo.versionInfoList_ = this.versionInfoList_;
                } else {
                    droneVersionInfo.versionInfoList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return droneVersionInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10768clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10752setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10751clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10750clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10749setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10748addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10757mergeFrom(Message message) {
                if (message instanceof DroneVersionInfo) {
                    return mergeFrom((DroneVersionInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneVersionInfo droneVersionInfo) {
                if (droneVersionInfo == DroneVersionInfo.getDefaultInstance()) {
                    return this;
                }
                if (this.versionInfoListBuilder_ == null) {
                    if (!droneVersionInfo.versionInfoList_.isEmpty()) {
                        if (this.versionInfoList_.isEmpty()) {
                            this.versionInfoList_ = droneVersionInfo.versionInfoList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureVersionInfoListIsMutable();
                            this.versionInfoList_.addAll(droneVersionInfo.versionInfoList_);
                        }
                        onChanged();
                    }
                } else if (!droneVersionInfo.versionInfoList_.isEmpty()) {
                    if (this.versionInfoListBuilder_.isEmpty()) {
                        this.versionInfoListBuilder_.dispose();
                        this.versionInfoListBuilder_ = null;
                        this.versionInfoList_ = droneVersionInfo.versionInfoList_;
                        this.bitField0_ &= -2;
                        this.versionInfoListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getVersionInfoListFieldBuilder() : null;
                    } else {
                        this.versionInfoListBuilder_.addAllMessages(droneVersionInfo.versionInfoList_);
                    }
                }
                m10746mergeUnknownFields(((GeneratedMessageV3) droneVersionInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10766mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneVersionInfo droneVersionInfo = null;
                try {
                    try {
                        droneVersionInfo = (DroneVersionInfo) DroneVersionInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneVersionInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneVersionInfo) null);
                    }
                }
            }

            @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
            public List<DroneVersionItem> getVersionInfoListList() {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.versionInfoList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
            public int getVersionInfoListCount() {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.versionInfoList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
            public DroneVersionItem getVersionInfoList(int i) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.versionInfoList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setVersionInfoList(int i, DroneVersionItem droneVersionItem) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneVersionItem.getClass();
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.set(i, droneVersionItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneVersionItem);
                }
                return this;
            }

            public Builder setVersionInfoList(int i, DroneVersionItem.Builder builder) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.set(i, builder.m10809build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m10809build());
                }
                return this;
            }

            public Builder addVersionInfoList(DroneVersionItem droneVersionItem) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneVersionItem.getClass();
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.add(droneVersionItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneVersionItem);
                }
                return this;
            }

            public Builder addVersionInfoList(int i, DroneVersionItem droneVersionItem) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneVersionItem.getClass();
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.add(i, droneVersionItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneVersionItem);
                }
                return this;
            }

            public Builder addVersionInfoList(DroneVersionItem.Builder builder) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.add(builder.m10809build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m10809build());
                }
                return this;
            }

            public Builder addVersionInfoList(int i, DroneVersionItem.Builder builder) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.add(i, builder.m10809build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m10809build());
                }
                return this;
            }

            public Builder addAllVersionInfoList(Iterable<? extends DroneVersionItem> iterable) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureVersionInfoListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.versionInfoList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearVersionInfoList() {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.versionInfoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeVersionInfoList(int i) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureVersionInfoListIsMutable();
                    this.versionInfoList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneVersionItem.Builder getVersionInfoListBuilder(int i) {
                return getVersionInfoListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
            public DroneVersionItemOrBuilder getVersionInfoListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.versionInfoList_.get(i) : (DroneVersionItemOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
            public List<? extends DroneVersionItemOrBuilder> getVersionInfoListOrBuilderList() {
                RepeatedFieldBuilderV3<DroneVersionItem, DroneVersionItem.Builder, DroneVersionItemOrBuilder> repeatedFieldBuilderV3 = this.versionInfoListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.versionInfoList_);
            }

            public DroneVersionItem.Builder addVersionInfoListBuilder() {
                return getVersionInfoListFieldBuilder().addBuilder(DroneVersionItem.getDefaultInstance());
            }

            public DroneVersionItem.Builder addVersionInfoListBuilder(int i) {
                return getVersionInfoListFieldBuilder().addBuilder(i, DroneVersionItem.getDefaultInstance());
            }

            public List<DroneVersionItem.Builder> getVersionInfoListBuilderList() {
                return getVersionInfoListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10747setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10746mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneVersionInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneVersionInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.versionInfoList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneVersionInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.versionInfoList_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.versionInfoList_.add((DroneVersionItem) codedInputStream.readMessage(DroneVersionItem.parser(), extensionRegistryLite));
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
                        this.versionInfoList_ = Collections.unmodifiableList(this.versionInfoList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.versionInfoList_ = Collections.unmodifiableList(this.versionInfoList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return VersionMessage.internal_static_autel_protocol_DroneVersionInfo_descriptor;
        }

        public static DroneVersionInfo parseFrom(ByteBuffer byteBuffer) {
            return (DroneVersionInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DroneVersionInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneVersionInfo parseFrom(ByteString byteString) {
            return (DroneVersionInfo) PARSER.parseFrom(byteString);
        }

        public static DroneVersionInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneVersionInfo parseFrom(byte[] bArr) {
            return (DroneVersionInfo) PARSER.parseFrom(bArr);
        }

        public static DroneVersionInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneVersionInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneVersionInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneVersionInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneVersionInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneVersionInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneVersionInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10726toBuilder();
        }

        public static Builder newBuilder(DroneVersionInfo droneVersionInfo) {
            return DEFAULT_INSTANCE.m10726toBuilder().mergeFrom(droneVersionInfo);
        }

        public static DroneVersionInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneVersionInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneVersionInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionMessage.internal_static_autel_protocol_DroneVersionInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneVersionInfo.class, Builder.class);
        }

        @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
        public List<DroneVersionItem> getVersionInfoListList() {
            return this.versionInfoList_;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
        public List<? extends DroneVersionItemOrBuilder> getVersionInfoListOrBuilderList() {
            return this.versionInfoList_;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
        public int getVersionInfoListCount() {
            return this.versionInfoList_.size();
        }

        @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
        public DroneVersionItem getVersionInfoList(int i) {
            return this.versionInfoList_.get(i);
        }

        @Override // autel.protocol.VersionMessage.DroneVersionInfoOrBuilder
        public DroneVersionItemOrBuilder getVersionInfoListOrBuilder(int i) {
            return this.versionInfoList_.get(i);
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
            for (int i = 0; i < this.versionInfoList_.size(); i++) {
                codedOutputStream.writeMessage(1, this.versionInfoList_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.versionInfoList_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.versionInfoList_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneVersionInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneVersionInfo droneVersionInfo = (DroneVersionInfo) obj;
            return getVersionInfoListList().equals(droneVersionInfo.getVersionInfoListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneVersionInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getVersionInfoListCount() > 0) {
                iHashCode = getVersionInfoListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10727newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10726toBuilder() {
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
        public Builder m10723newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneVersionInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneVersionInfo m10729getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionInfoOrBuilder.class */
    public interface DroneVersionInfoOrBuilder extends MessageOrBuilder {
        List<DroneVersionItem> getVersionInfoListList();

        DroneVersionItem getVersionInfoList(int i);

        int getVersionInfoListCount();

        List<? extends DroneVersionItemOrBuilder> getVersionInfoListOrBuilderList();

        DroneVersionItemOrBuilder getVersionInfoListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionItem.class */
    public static final class DroneVersionItem extends GeneratedMessageV3 implements DroneVersionItemOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMPONENTID_FIELD_NUMBER = 1;
        public static final int COMPONENTSN_FIELD_NUMBER = 2;
        public static final int HARDWAREVERSION_FIELD_NUMBER = 3;
        public static final int SOFTWAREVERSION_FIELD_NUMBER = 4;
        public static final int COMPONENTMODEL_FIELD_NUMBER = 5;
        public static final int STRCOMPONENTMODEL_FIELD_NUMBER = 6;
        public static final int LABEL_FIELD_NUMBER = 7;
        public static final int COMPONENTTYPE_FIELD_NUMBER = 8;
        public static final int BOOTLOADERVERSION_FIELD_NUMBER = 9;
        private static final DroneVersionItem DEFAULT_INSTANCE = new DroneVersionItem();
        private static final Parser<DroneVersionItem> PARSER = new AbstractParser<DroneVersionItem>() { // from class: autel.protocol.VersionMessage.DroneVersionItem.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneVersionItem m10777parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneVersionItem(codedInputStream, extensionRegistryLite);
            }
        };
        private int componentID_;
        private volatile Object componentSN_;
        private volatile Object hardwareVersion_;
        private volatile Object softwareVersion_;
        private int componentModel_;
        private volatile Object strComponentModel_;
        private volatile Object label_;
        private int componentType_;
        private volatile Object bootloaderVersion_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionItem$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneVersionItemOrBuilder {
            private int componentID_;
            private Object componentSN_;
            private Object hardwareVersion_;
            private Object softwareVersion_;
            private int componentModel_;
            private Object strComponentModel_;
            private Object label_;
            private int componentType_;
            private Object bootloaderVersion_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionItem_descriptor;
            }

            private Builder() {
                this.componentSN_ = "";
                this.hardwareVersion_ = "";
                this.softwareVersion_ = "";
                this.strComponentModel_ = "";
                this.label_ = "";
                this.bootloaderVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.componentSN_ = "";
                this.hardwareVersion_ = "";
                this.softwareVersion_ = "";
                this.strComponentModel_ = "";
                this.label_ = "";
                this.bootloaderVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionItem_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneVersionItem.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10810clear() {
                super.clear();
                this.componentID_ = 0;
                this.componentSN_ = "";
                this.hardwareVersion_ = "";
                this.softwareVersion_ = "";
                this.componentModel_ = 0;
                this.strComponentModel_ = "";
                this.label_ = "";
                this.componentType_ = 0;
                this.bootloaderVersion_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VersionMessage.internal_static_autel_protocol_DroneVersionItem_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionItem m10812getDefaultInstanceForType() {
                return DroneVersionItem.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionItem m10809build() throws UninitializedMessageException {
                DroneVersionItem droneVersionItemM10808buildPartial = m10808buildPartial();
                if (droneVersionItemM10808buildPartial.isInitialized()) {
                    return droneVersionItemM10808buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneVersionItemM10808buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneVersionItem m10808buildPartial() {
                DroneVersionItem droneVersionItem = new DroneVersionItem(this);
                droneVersionItem.componentID_ = this.componentID_;
                droneVersionItem.componentSN_ = this.componentSN_;
                droneVersionItem.hardwareVersion_ = this.hardwareVersion_;
                droneVersionItem.softwareVersion_ = this.softwareVersion_;
                droneVersionItem.componentModel_ = this.componentModel_;
                droneVersionItem.strComponentModel_ = this.strComponentModel_;
                droneVersionItem.label_ = this.label_;
                droneVersionItem.componentType_ = this.componentType_;
                droneVersionItem.bootloaderVersion_ = this.bootloaderVersion_;
                onBuilt();
                return droneVersionItem;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10815clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10799setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10798clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10797clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10796setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10795addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10804mergeFrom(Message message) {
                if (message instanceof DroneVersionItem) {
                    return mergeFrom((DroneVersionItem) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneVersionItem droneVersionItem) {
                if (droneVersionItem == DroneVersionItem.getDefaultInstance()) {
                    return this;
                }
                if (droneVersionItem.getComponentID() != 0) {
                    setComponentID(droneVersionItem.getComponentID());
                }
                if (!droneVersionItem.getComponentSN().isEmpty()) {
                    this.componentSN_ = droneVersionItem.componentSN_;
                    onChanged();
                }
                if (!droneVersionItem.getHardwareVersion().isEmpty()) {
                    this.hardwareVersion_ = droneVersionItem.hardwareVersion_;
                    onChanged();
                }
                if (!droneVersionItem.getSoftwareVersion().isEmpty()) {
                    this.softwareVersion_ = droneVersionItem.softwareVersion_;
                    onChanged();
                }
                if (droneVersionItem.getComponentModel() != 0) {
                    setComponentModel(droneVersionItem.getComponentModel());
                }
                if (!droneVersionItem.getStrComponentModel().isEmpty()) {
                    this.strComponentModel_ = droneVersionItem.strComponentModel_;
                    onChanged();
                }
                if (!droneVersionItem.getLabel().isEmpty()) {
                    this.label_ = droneVersionItem.label_;
                    onChanged();
                }
                if (droneVersionItem.getComponentType() != 0) {
                    setComponentType(droneVersionItem.getComponentType());
                }
                if (!droneVersionItem.getBootloaderVersion().isEmpty()) {
                    this.bootloaderVersion_ = droneVersionItem.bootloaderVersion_;
                    onChanged();
                }
                m10793mergeUnknownFields(((GeneratedMessageV3) droneVersionItem).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10813mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneVersionItem droneVersionItem = null;
                try {
                    try {
                        droneVersionItem = (DroneVersionItem) DroneVersionItem.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneVersionItem.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneVersionItem) null);
                    }
                }
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public int getComponentID() {
                return this.componentID_;
            }

            public Builder setComponentID(int i) {
                this.componentID_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentID() {
                this.componentID_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getComponentSN() {
                Object obj = this.componentSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.componentSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getComponentSNBytes() {
                Object obj = this.componentSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.componentSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setComponentSN(String str) {
                str.getClass();
                this.componentSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearComponentSN() {
                this.componentSN_ = DroneVersionItem.getDefaultInstance().getComponentSN();
                onChanged();
                return this;
            }

            public Builder setComponentSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.componentSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getHardwareVersion() {
                Object obj = this.hardwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.hardwareVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getHardwareVersionBytes() {
                Object obj = this.hardwareVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.hardwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setHardwareVersion(String str) {
                str.getClass();
                this.hardwareVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearHardwareVersion() {
                this.hardwareVersion_ = DroneVersionItem.getDefaultInstance().getHardwareVersion();
                onChanged();
                return this;
            }

            public Builder setHardwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.hardwareVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getSoftwareVersion() {
                Object obj = this.softwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.softwareVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getSoftwareVersionBytes() {
                Object obj = this.softwareVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.softwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSoftwareVersion(String str) {
                str.getClass();
                this.softwareVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearSoftwareVersion() {
                this.softwareVersion_ = DroneVersionItem.getDefaultInstance().getSoftwareVersion();
                onChanged();
                return this;
            }

            public Builder setSoftwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.softwareVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public int getComponentModel() {
                return this.componentModel_;
            }

            public Builder setComponentModel(int i) {
                this.componentModel_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentModel() {
                this.componentModel_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getStrComponentModel() {
                Object obj = this.strComponentModel_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.strComponentModel_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getStrComponentModelBytes() {
                Object obj = this.strComponentModel_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.strComponentModel_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setStrComponentModel(String str) {
                str.getClass();
                this.strComponentModel_ = str;
                onChanged();
                return this;
            }

            public Builder clearStrComponentModel() {
                this.strComponentModel_ = DroneVersionItem.getDefaultInstance().getStrComponentModel();
                onChanged();
                return this;
            }

            public Builder setStrComponentModelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.strComponentModel_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getLabel() {
                Object obj = this.label_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.label_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getLabelBytes() {
                Object obj = this.label_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.label_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setLabel(String str) {
                str.getClass();
                this.label_ = str;
                onChanged();
                return this;
            }

            public Builder clearLabel() {
                this.label_ = DroneVersionItem.getDefaultInstance().getLabel();
                onChanged();
                return this;
            }

            public Builder setLabelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.label_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public int getComponentType() {
                return this.componentType_;
            }

            public Builder setComponentType(int i) {
                this.componentType_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentType() {
                this.componentType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public String getBootloaderVersion() {
                Object obj = this.bootloaderVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.bootloaderVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
            public ByteString getBootloaderVersionBytes() {
                Object obj = this.bootloaderVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.bootloaderVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBootloaderVersion(String str) {
                str.getClass();
                this.bootloaderVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearBootloaderVersion() {
                this.bootloaderVersion_ = DroneVersionItem.getDefaultInstance().getBootloaderVersion();
                onChanged();
                return this;
            }

            public Builder setBootloaderVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.bootloaderVersion_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10794setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10793mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneVersionItem(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneVersionItem() {
            this.memoizedIsInitialized = (byte) -1;
            this.componentSN_ = "";
            this.hardwareVersion_ = "";
            this.softwareVersion_ = "";
            this.strComponentModel_ = "";
            this.label_ = "";
            this.bootloaderVersion_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneVersionItem(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.componentID_ = codedInputStream.readInt32();
                                } else if (tag == 18) {
                                    this.componentSN_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 26) {
                                    this.hardwareVersion_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 34) {
                                    this.softwareVersion_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 40) {
                                    this.componentModel_ = codedInputStream.readInt32();
                                } else if (tag == 50) {
                                    this.strComponentModel_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 58) {
                                    this.label_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 64) {
                                    this.componentType_ = codedInputStream.readInt32();
                                } else if (tag == 74) {
                                    this.bootloaderVersion_ = codedInputStream.readStringRequireUtf8();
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
            return VersionMessage.internal_static_autel_protocol_DroneVersionItem_descriptor;
        }

        public static DroneVersionItem parseFrom(ByteBuffer byteBuffer) {
            return (DroneVersionItem) PARSER.parseFrom(byteBuffer);
        }

        public static DroneVersionItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionItem) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneVersionItem parseFrom(ByteString byteString) {
            return (DroneVersionItem) PARSER.parseFrom(byteString);
        }

        public static DroneVersionItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionItem) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneVersionItem parseFrom(byte[] bArr) {
            return (DroneVersionItem) PARSER.parseFrom(bArr);
        }

        public static DroneVersionItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneVersionItem) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneVersionItem parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneVersionItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneVersionItem parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneVersionItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneVersionItem parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneVersionItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10773toBuilder();
        }

        public static Builder newBuilder(DroneVersionItem droneVersionItem) {
            return DEFAULT_INSTANCE.m10773toBuilder().mergeFrom(droneVersionItem);
        }

        public static DroneVersionItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneVersionItem> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneVersionItem();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VersionMessage.internal_static_autel_protocol_DroneVersionItem_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneVersionItem.class, Builder.class);
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public int getComponentID() {
            return this.componentID_;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getComponentSN() {
            Object obj = this.componentSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.componentSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getComponentSNBytes() {
            Object obj = this.componentSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.componentSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getHardwareVersion() {
            Object obj = this.hardwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.hardwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getHardwareVersionBytes() {
            Object obj = this.hardwareVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.hardwareVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getSoftwareVersion() {
            Object obj = this.softwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.softwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getSoftwareVersionBytes() {
            Object obj = this.softwareVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.softwareVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public int getComponentModel() {
            return this.componentModel_;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getStrComponentModel() {
            Object obj = this.strComponentModel_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.strComponentModel_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getStrComponentModelBytes() {
            Object obj = this.strComponentModel_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.strComponentModel_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getLabel() {
            Object obj = this.label_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.label_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getLabelBytes() {
            Object obj = this.label_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.label_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public int getComponentType() {
            return this.componentType_;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public String getBootloaderVersion() {
            Object obj = this.bootloaderVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bootloaderVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.VersionMessage.DroneVersionItemOrBuilder
        public ByteString getBootloaderVersionBytes() {
            Object obj = this.bootloaderVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bootloaderVersion_ = byteStringCopyFromUtf8;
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
            int i = this.componentID_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.componentSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.componentSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.hardwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.hardwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.softwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.softwareVersion_);
            }
            int i2 = this.componentModel_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(5, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.strComponentModel_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.strComponentModel_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.label_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.label_);
            }
            int i3 = this.componentType_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(8, i3);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bootloaderVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 9, this.bootloaderVersion_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.componentID_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.componentSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.componentSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.hardwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.hardwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.softwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.softwareVersion_);
            }
            int i3 = this.componentModel_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(5, i3) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.strComponentModel_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.strComponentModel_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.label_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(7, this.label_);
            }
            int i4 = this.componentType_;
            if (i4 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(8, i4) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bootloaderVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(9, this.bootloaderVersion_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneVersionItem)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneVersionItem droneVersionItem = (DroneVersionItem) obj;
            return getComponentID() == droneVersionItem.getComponentID() && getComponentSN().equals(droneVersionItem.getComponentSN()) && getHardwareVersion().equals(droneVersionItem.getHardwareVersion()) && getSoftwareVersion().equals(droneVersionItem.getSoftwareVersion()) && getComponentModel() == droneVersionItem.getComponentModel() && getStrComponentModel().equals(droneVersionItem.getStrComponentModel()) && getLabel().equals(droneVersionItem.getLabel()) && getComponentType() == droneVersionItem.getComponentType() && getBootloaderVersion().equals(droneVersionItem.getBootloaderVersion()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneVersionItem).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getBootloaderVersion().hashCode() + ((((getComponentType() + ((((getLabel().hashCode() + ((((getStrComponentModel().hashCode() + ((((getComponentModel() + ((((getSoftwareVersion().hashCode() + ((((getHardwareVersion().hashCode() + ((((getComponentSN().hashCode() + ((((getComponentID() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10774newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10773toBuilder() {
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
        public Builder m10770newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneVersionItem> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneVersionItem m10776getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$DroneVersionItemOrBuilder.class */
    public interface DroneVersionItemOrBuilder extends MessageOrBuilder {
        int getComponentID();

        String getComponentSN();

        ByteString getComponentSNBytes();

        String getHardwareVersion();

        ByteString getHardwareVersionBytes();

        String getSoftwareVersion();

        ByteString getSoftwareVersionBytes();

        int getComponentModel();

        String getStrComponentModel();

        ByteString getStrComponentModelBytes();

        String getLabel();

        ByteString getLabelBytes();

        int getComponentType();

        String getBootloaderVersion();

        ByteString getBootloaderVersionBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VersionMessage$RC_DEVICES_TYPE.class */
    public enum RC_DEVICES_TYPE implements ProtocolMessageEnum {
        DEVICE_EVO_RC(0),
        DEVICE_EVO_RC_660(1),
        DEVICE_EVO_LITE(2),
        DEVICE_EVO_NANO(3),
        DEVICE_LIVE_DECK(4),
        DEVICE_EVO_ADVANCE(5),
        DEVICE_EVO_NEST(6),
        DEVICE_DRAGONFISH_NEST(7),
        DEVICE_MODEL_X(8),
        DEVICE_PROPERTY_BUTT(255),
        UNRECOGNIZED(-1);

        public static final int DEVICE_EVO_RC_VALUE = 0;
        public static final int DEVICE_EVO_RC_660_VALUE = 1;
        public static final int DEVICE_EVO_LITE_VALUE = 2;
        public static final int DEVICE_EVO_NANO_VALUE = 3;
        public static final int DEVICE_LIVE_DECK_VALUE = 4;
        public static final int DEVICE_EVO_ADVANCE_VALUE = 5;
        public static final int DEVICE_EVO_NEST_VALUE = 6;
        public static final int DEVICE_DRAGONFISH_NEST_VALUE = 7;
        public static final int DEVICE_MODEL_X_VALUE = 8;
        public static final int DEVICE_PROPERTY_BUTT_VALUE = 255;
        private static final Internal.EnumLiteMap<RC_DEVICES_TYPE> internalValueMap = new Internal.EnumLiteMap<RC_DEVICES_TYPE>() { // from class: autel.protocol.VersionMessage.RC_DEVICES_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RC_DEVICES_TYPE m10817findValueByNumber(int i) {
                return RC_DEVICES_TYPE.forNumber(i);
            }
        };
        private static final RC_DEVICES_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RC_DEVICES_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RC_DEVICES_TYPE forNumber(int i) {
            if (i == 255) {
                return DEVICE_PROPERTY_BUTT;
            }
            switch (i) {
                case 0:
                    return DEVICE_EVO_RC;
                case 1:
                    return DEVICE_EVO_RC_660;
                case 2:
                    return DEVICE_EVO_LITE;
                case 3:
                    return DEVICE_EVO_NANO;
                case 4:
                    return DEVICE_LIVE_DECK;
                case 5:
                    return DEVICE_EVO_ADVANCE;
                case 6:
                    return DEVICE_EVO_NEST;
                case 7:
                    return DEVICE_DRAGONFISH_NEST;
                case 8:
                    return DEVICE_MODEL_X;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RC_DEVICES_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VersionMessage.getDescriptor().getEnumTypes().get(3);
        }

        public static RC_DEVICES_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RC_DEVICES_TYPE(int i) {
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

    private VersionMessage() {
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
        internal_static_autel_protocol_DroneVersionItem_descriptor = descriptor2;
        internal_static_autel_protocol_DroneVersionItem_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ComponentID", "ComponentSN", "HardwareVersion", "SoftwareVersion", "ComponentModel", "StrComponentModel", "Label", "ComponentType", "BootloaderVersion"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_DroneVersionInfo_descriptor = descriptor3;
        internal_static_autel_protocol_DroneVersionInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"VersionInfoList"});
    }
}
