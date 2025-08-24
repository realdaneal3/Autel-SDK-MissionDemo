package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionDefine.class */
public final class VisionDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0012VisionDefine.proto\u0012\u000eautel.protocol*¼\u0003\n\u0018LANDING_PROTECTION_EVENT\u0012\"\n\u001eLANDING_PROTECTION_EVENT_START\u0010��\u0012(\n$LANDING_PROTECTION_EVENT_UNSAFE_STOP\u0010\u0001\u0012)\n%LANDING_PROTECTION_EVENT_UNSAFE_FORCE\u0010\u0002\u0012,\n(LANDING_PROTECTION_EVENT_UNKNOW_OBSTACLE\u0010\u0003\u0012+\n'LANDING_PROTECTION_EVENT_ADJUST_LANDING\u0010\u0004\u0012(\n$LANDING_PROTECTION_EVENT_CLOSE_EARTH\u0010\u0005\u0012)\n%LANDING_PROTECTION_EVENT_SAFE_LANDING\u0010\u0006\u0012+\n'LANDING_PROTECTION_EVENT_CANCEL_LANDING\u0010\u0007\u0012&\n\"LANDING_PROTECTION_EVENT_NO_UPDATE\u0010\b\u0012\"\n\u001dLANDING_PROTECTION_EVENT_NONE\u0010ÿ\u0001*\u0082\u0002\n\u0016VISION_SENSOR_POSITION\u0012 \n\u001cVISION_SENSOR_POSITION_FRONT\u0010��\u0012\u001f\n\u001bVISION_SENSOR_POSITION_REAR\u0010\u0001\u0012!\n\u001dVISION_SENSOR_POSITION_BOTTOM\u0010\u0002\u0012 \n\u001cVISION_SENSOR_POSITION_RIGHT\u0010\u0003\u0012\u001f\n\u001bVISION_SENSOR_POSITION_LEFT\u0010\u0004\u0012\u001e\n\u001aVISION_SENSOR_POSITION_TOP\u0010\u0005\u0012\u001f\n\u001aVISION_SENSOR_POSITION_ALL\u0010ÿ\u0001*Ò\u0001\n\u0018VISION_BOTTOM_LED_STATUS\u0012\"\n\u001eVISION_BOTTOM_LED_STATUS_CLOSE\u0010��\u0012!\n\u001dVISION_BOTTOM_LED_STATUS_OPEN\u0010\u0001\u0012!\n\u001dVISION_BOTTOM_LED_STATUS_AUTO\u0010\u0002\u0012%\n!VISION_BOTTOM_LED_STATUS_TWINKLE1\u0010\u0003\u0012%\n!VISION_BOTTOM_LED_STATUS_TWINKLE2\u0010\u0004b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionDefine$LANDING_PROTECTION_EVENT.class */
    public enum LANDING_PROTECTION_EVENT implements ProtocolMessageEnum {
        LANDING_PROTECTION_EVENT_START(0),
        LANDING_PROTECTION_EVENT_UNSAFE_STOP(1),
        LANDING_PROTECTION_EVENT_UNSAFE_FORCE(2),
        LANDING_PROTECTION_EVENT_UNKNOW_OBSTACLE(3),
        LANDING_PROTECTION_EVENT_ADJUST_LANDING(4),
        LANDING_PROTECTION_EVENT_CLOSE_EARTH(5),
        LANDING_PROTECTION_EVENT_SAFE_LANDING(6),
        LANDING_PROTECTION_EVENT_CANCEL_LANDING(7),
        LANDING_PROTECTION_EVENT_NO_UPDATE(8),
        LANDING_PROTECTION_EVENT_NONE(255),
        UNRECOGNIZED(-1);

        public static final int LANDING_PROTECTION_EVENT_START_VALUE = 0;
        public static final int LANDING_PROTECTION_EVENT_UNSAFE_STOP_VALUE = 1;
        public static final int LANDING_PROTECTION_EVENT_UNSAFE_FORCE_VALUE = 2;
        public static final int LANDING_PROTECTION_EVENT_UNKNOW_OBSTACLE_VALUE = 3;
        public static final int LANDING_PROTECTION_EVENT_ADJUST_LANDING_VALUE = 4;
        public static final int LANDING_PROTECTION_EVENT_CLOSE_EARTH_VALUE = 5;
        public static final int LANDING_PROTECTION_EVENT_SAFE_LANDING_VALUE = 6;
        public static final int LANDING_PROTECTION_EVENT_CANCEL_LANDING_VALUE = 7;
        public static final int LANDING_PROTECTION_EVENT_NO_UPDATE_VALUE = 8;
        public static final int LANDING_PROTECTION_EVENT_NONE_VALUE = 255;
        private static final Internal.EnumLiteMap<LANDING_PROTECTION_EVENT> internalValueMap = new Internal.EnumLiteMap<LANDING_PROTECTION_EVENT>() { // from class: autel.protocol.VisionDefine.LANDING_PROTECTION_EVENT.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public LANDING_PROTECTION_EVENT m10820findValueByNumber(int i) {
                return LANDING_PROTECTION_EVENT.forNumber(i);
            }
        };
        private static final LANDING_PROTECTION_EVENT[] VALUES = values();
        private final int value;

        @Deprecated
        public static LANDING_PROTECTION_EVENT valueOf(int i) {
            return forNumber(i);
        }

        public static LANDING_PROTECTION_EVENT forNumber(int i) {
            if (i == 255) {
                return LANDING_PROTECTION_EVENT_NONE;
            }
            switch (i) {
                case 0:
                    return LANDING_PROTECTION_EVENT_START;
                case 1:
                    return LANDING_PROTECTION_EVENT_UNSAFE_STOP;
                case 2:
                    return LANDING_PROTECTION_EVENT_UNSAFE_FORCE;
                case 3:
                    return LANDING_PROTECTION_EVENT_UNKNOW_OBSTACLE;
                case 4:
                    return LANDING_PROTECTION_EVENT_ADJUST_LANDING;
                case 5:
                    return LANDING_PROTECTION_EVENT_CLOSE_EARTH;
                case 6:
                    return LANDING_PROTECTION_EVENT_SAFE_LANDING;
                case 7:
                    return LANDING_PROTECTION_EVENT_CANCEL_LANDING;
                case 8:
                    return LANDING_PROTECTION_EVENT_NO_UPDATE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<LANDING_PROTECTION_EVENT> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VisionDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static LANDING_PROTECTION_EVENT valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LANDING_PROTECTION_EVENT(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionDefine$VISION_BOTTOM_LED_STATUS.class */
    public enum VISION_BOTTOM_LED_STATUS implements ProtocolMessageEnum {
        VISION_BOTTOM_LED_STATUS_CLOSE(0),
        VISION_BOTTOM_LED_STATUS_OPEN(1),
        VISION_BOTTOM_LED_STATUS_AUTO(2),
        VISION_BOTTOM_LED_STATUS_TWINKLE1(3),
        VISION_BOTTOM_LED_STATUS_TWINKLE2(4),
        UNRECOGNIZED(-1);

        public static final int VISION_BOTTOM_LED_STATUS_CLOSE_VALUE = 0;
        public static final int VISION_BOTTOM_LED_STATUS_OPEN_VALUE = 1;
        public static final int VISION_BOTTOM_LED_STATUS_AUTO_VALUE = 2;
        public static final int VISION_BOTTOM_LED_STATUS_TWINKLE1_VALUE = 3;
        public static final int VISION_BOTTOM_LED_STATUS_TWINKLE2_VALUE = 4;
        private static final Internal.EnumLiteMap<VISION_BOTTOM_LED_STATUS> internalValueMap = new Internal.EnumLiteMap<VISION_BOTTOM_LED_STATUS>() { // from class: autel.protocol.VisionDefine.VISION_BOTTOM_LED_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public VISION_BOTTOM_LED_STATUS m10822findValueByNumber(int i) {
                return VISION_BOTTOM_LED_STATUS.forNumber(i);
            }
        };
        private static final VISION_BOTTOM_LED_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static VISION_BOTTOM_LED_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static VISION_BOTTOM_LED_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return VISION_BOTTOM_LED_STATUS_CLOSE;
                case 1:
                    return VISION_BOTTOM_LED_STATUS_OPEN;
                case 2:
                    return VISION_BOTTOM_LED_STATUS_AUTO;
                case 3:
                    return VISION_BOTTOM_LED_STATUS_TWINKLE1;
                case 4:
                    return VISION_BOTTOM_LED_STATUS_TWINKLE2;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<VISION_BOTTOM_LED_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VisionDefine.getDescriptor().getEnumTypes().get(2);
        }

        public static VISION_BOTTOM_LED_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        VISION_BOTTOM_LED_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionDefine$VISION_SENSOR_POSITION.class */
    public enum VISION_SENSOR_POSITION implements ProtocolMessageEnum {
        VISION_SENSOR_POSITION_FRONT(0),
        VISION_SENSOR_POSITION_REAR(1),
        VISION_SENSOR_POSITION_BOTTOM(2),
        VISION_SENSOR_POSITION_RIGHT(3),
        VISION_SENSOR_POSITION_LEFT(4),
        VISION_SENSOR_POSITION_TOP(5),
        VISION_SENSOR_POSITION_ALL(255),
        UNRECOGNIZED(-1);

        public static final int VISION_SENSOR_POSITION_FRONT_VALUE = 0;
        public static final int VISION_SENSOR_POSITION_REAR_VALUE = 1;
        public static final int VISION_SENSOR_POSITION_BOTTOM_VALUE = 2;
        public static final int VISION_SENSOR_POSITION_RIGHT_VALUE = 3;
        public static final int VISION_SENSOR_POSITION_LEFT_VALUE = 4;
        public static final int VISION_SENSOR_POSITION_TOP_VALUE = 5;
        public static final int VISION_SENSOR_POSITION_ALL_VALUE = 255;
        private static final Internal.EnumLiteMap<VISION_SENSOR_POSITION> internalValueMap = new Internal.EnumLiteMap<VISION_SENSOR_POSITION>() { // from class: autel.protocol.VisionDefine.VISION_SENSOR_POSITION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public VISION_SENSOR_POSITION m10824findValueByNumber(int i) {
                return VISION_SENSOR_POSITION.forNumber(i);
            }
        };
        private static final VISION_SENSOR_POSITION[] VALUES = values();
        private final int value;

        @Deprecated
        public static VISION_SENSOR_POSITION valueOf(int i) {
            return forNumber(i);
        }

        public static VISION_SENSOR_POSITION forNumber(int i) {
            if (i == 255) {
                return VISION_SENSOR_POSITION_ALL;
            }
            switch (i) {
                case 0:
                    return VISION_SENSOR_POSITION_FRONT;
                case 1:
                    return VISION_SENSOR_POSITION_REAR;
                case 2:
                    return VISION_SENSOR_POSITION_BOTTOM;
                case 3:
                    return VISION_SENSOR_POSITION_RIGHT;
                case 4:
                    return VISION_SENSOR_POSITION_LEFT;
                case 5:
                    return VISION_SENSOR_POSITION_TOP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<VISION_SENSOR_POSITION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) VisionDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static VISION_SENSOR_POSITION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        VISION_SENSOR_POSITION(int i) {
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

    private VisionDefine() {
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
