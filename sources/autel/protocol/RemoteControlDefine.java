package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlDefine.class */
public final class RemoteControlDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019RemoteControlDefine.proto\u0012\u000eautel.protocol*Ã\u0002\n\u000eRC_BUTTON_TYPE\u0012\u0019\n\u0015RC_BUTTON_TYPE_UNKNOW\u0010��\u0012\u0019\n\u0015RC_BUTTON_TYPE_GOHOME\u0010\u0001\u0012\u0018\n\u0014RC_BUTTON_TYPE_HOVER\u0010\u0002\u0012\u001f\n\u001bRC_BUTTON_TYPE_PHOTO_RECORD\u0010\u0003\u0012\u0018\n\u0014RC_BUTTON_TYPE_PHOTO\u0010\u0004\u0012\u0019\n\u0015RC_BUTTON_TYPE_RECORD\u0010\u0005\u0012\u001e\n\u001aRC_BUTTON_TYPE_LEFT_CUSTOM\u0010\u0006\u0012\u001f\n\u001bRC_BUTTON_TYPE_RIGHT_CUSTOM\u0010\u0007\u0012\u001a\n\u0016RC_BUTTON_TYPE_ZOOM_IN\u0010\b\u0012\u001b\n\u0017RC_BUTTON_TYPE_ZOOM_OUT\u0010\t\u0012\u0011\n\rRC_LEFT_WHEEL\u0010\n*¤\u0001\n\u000fRC_BUTTON_STATE\u0012\u001a\n\u0016RC_BUTTON_STATE_UNKNOW\u0010��\u0012\u0018\n\u0014RC_BUTTON_STATE_ROLL\u0010\u0001\u0012\u0019\n\u0015RC_BUTTON_STATE_CLICK\u0010\u0002\u0012\u001e\n\u001aRC_BUTTON_STATE_LONG_PRESS\u0010\u0003\u0012 \n\u001cRC_BUTTON_STATE_DOUBLE_CLICK\u0010\u0004*t\n\u000eRC_FLIGHT_MODE\u0012\u0019\n\u0015RC_FLIGHT_MODE_UNKNOW\u0010��\u0012\u0016\n\u0012RC_FLIGHT_MODE_IOC\u0010\u0001\u0012\u0016\n\u0012RC_FLIGHT_MODE_GPS\u0010\u0002\u0012\u0017\n\u0013RC_FLIGHT_MODE_ATTI\u0010\u0003*~\n\u0014RC_CALIBRATION_STATE\u0012\u001f\n\u001bRC_CALIBRATION_STATE_UNKNOW\u0010��\u0012\u001f\n\u001bRC_CALIBRATION_STATE_NORMAL\u0010\u0001\u0012$\n RC_CALIBRATION_STATE_CALIBRATING\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlDefine$RC_BUTTON_STATE.class */
    public enum RC_BUTTON_STATE implements ProtocolMessageEnum {
        RC_BUTTON_STATE_UNKNOW(0),
        RC_BUTTON_STATE_ROLL(1),
        RC_BUTTON_STATE_CLICK(2),
        RC_BUTTON_STATE_LONG_PRESS(3),
        RC_BUTTON_STATE_DOUBLE_CLICK(4),
        UNRECOGNIZED(-1);

        public static final int RC_BUTTON_STATE_UNKNOW_VALUE = 0;
        public static final int RC_BUTTON_STATE_ROLL_VALUE = 1;
        public static final int RC_BUTTON_STATE_CLICK_VALUE = 2;
        public static final int RC_BUTTON_STATE_LONG_PRESS_VALUE = 3;
        public static final int RC_BUTTON_STATE_DOUBLE_CLICK_VALUE = 4;
        private static final Internal.EnumLiteMap<RC_BUTTON_STATE> internalValueMap = new Internal.EnumLiteMap<RC_BUTTON_STATE>() { // from class: autel.protocol.RemoteControlDefine.RC_BUTTON_STATE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RC_BUTTON_STATE m8892findValueByNumber(int i) {
                return RC_BUTTON_STATE.forNumber(i);
            }
        };
        private static final RC_BUTTON_STATE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RC_BUTTON_STATE valueOf(int i) {
            return forNumber(i);
        }

        public static RC_BUTTON_STATE forNumber(int i) {
            switch (i) {
                case 0:
                    return RC_BUTTON_STATE_UNKNOW;
                case 1:
                    return RC_BUTTON_STATE_ROLL;
                case 2:
                    return RC_BUTTON_STATE_CLICK;
                case 3:
                    return RC_BUTTON_STATE_LONG_PRESS;
                case 4:
                    return RC_BUTTON_STATE_DOUBLE_CLICK;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RC_BUTTON_STATE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) RemoteControlDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static RC_BUTTON_STATE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RC_BUTTON_STATE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlDefine$RC_BUTTON_TYPE.class */
    public enum RC_BUTTON_TYPE implements ProtocolMessageEnum {
        RC_BUTTON_TYPE_UNKNOW(0),
        RC_BUTTON_TYPE_GOHOME(1),
        RC_BUTTON_TYPE_HOVER(2),
        RC_BUTTON_TYPE_PHOTO_RECORD(3),
        RC_BUTTON_TYPE_PHOTO(4),
        RC_BUTTON_TYPE_RECORD(5),
        RC_BUTTON_TYPE_LEFT_CUSTOM(6),
        RC_BUTTON_TYPE_RIGHT_CUSTOM(7),
        RC_BUTTON_TYPE_ZOOM_IN(8),
        RC_BUTTON_TYPE_ZOOM_OUT(9),
        RC_LEFT_WHEEL(10),
        UNRECOGNIZED(-1);

        public static final int RC_BUTTON_TYPE_UNKNOW_VALUE = 0;
        public static final int RC_BUTTON_TYPE_GOHOME_VALUE = 1;
        public static final int RC_BUTTON_TYPE_HOVER_VALUE = 2;
        public static final int RC_BUTTON_TYPE_PHOTO_RECORD_VALUE = 3;
        public static final int RC_BUTTON_TYPE_PHOTO_VALUE = 4;
        public static final int RC_BUTTON_TYPE_RECORD_VALUE = 5;
        public static final int RC_BUTTON_TYPE_LEFT_CUSTOM_VALUE = 6;
        public static final int RC_BUTTON_TYPE_RIGHT_CUSTOM_VALUE = 7;
        public static final int RC_BUTTON_TYPE_ZOOM_IN_VALUE = 8;
        public static final int RC_BUTTON_TYPE_ZOOM_OUT_VALUE = 9;
        public static final int RC_LEFT_WHEEL_VALUE = 10;
        private static final Internal.EnumLiteMap<RC_BUTTON_TYPE> internalValueMap = new Internal.EnumLiteMap<RC_BUTTON_TYPE>() { // from class: autel.protocol.RemoteControlDefine.RC_BUTTON_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RC_BUTTON_TYPE m8894findValueByNumber(int i) {
                return RC_BUTTON_TYPE.forNumber(i);
            }
        };
        private static final RC_BUTTON_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RC_BUTTON_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RC_BUTTON_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return RC_BUTTON_TYPE_UNKNOW;
                case 1:
                    return RC_BUTTON_TYPE_GOHOME;
                case 2:
                    return RC_BUTTON_TYPE_HOVER;
                case 3:
                    return RC_BUTTON_TYPE_PHOTO_RECORD;
                case 4:
                    return RC_BUTTON_TYPE_PHOTO;
                case 5:
                    return RC_BUTTON_TYPE_RECORD;
                case 6:
                    return RC_BUTTON_TYPE_LEFT_CUSTOM;
                case 7:
                    return RC_BUTTON_TYPE_RIGHT_CUSTOM;
                case 8:
                    return RC_BUTTON_TYPE_ZOOM_IN;
                case 9:
                    return RC_BUTTON_TYPE_ZOOM_OUT;
                case 10:
                    return RC_LEFT_WHEEL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RC_BUTTON_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) RemoteControlDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static RC_BUTTON_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RC_BUTTON_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlDefine$RC_CALIBRATION_STATE.class */
    public enum RC_CALIBRATION_STATE implements ProtocolMessageEnum {
        RC_CALIBRATION_STATE_UNKNOW(0),
        RC_CALIBRATION_STATE_NORMAL(1),
        RC_CALIBRATION_STATE_CALIBRATING(2),
        UNRECOGNIZED(-1);

        public static final int RC_CALIBRATION_STATE_UNKNOW_VALUE = 0;
        public static final int RC_CALIBRATION_STATE_NORMAL_VALUE = 1;
        public static final int RC_CALIBRATION_STATE_CALIBRATING_VALUE = 2;
        private static final Internal.EnumLiteMap<RC_CALIBRATION_STATE> internalValueMap = new Internal.EnumLiteMap<RC_CALIBRATION_STATE>() { // from class: autel.protocol.RemoteControlDefine.RC_CALIBRATION_STATE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RC_CALIBRATION_STATE m8896findValueByNumber(int i) {
                return RC_CALIBRATION_STATE.forNumber(i);
            }
        };
        private static final RC_CALIBRATION_STATE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RC_CALIBRATION_STATE valueOf(int i) {
            return forNumber(i);
        }

        public static RC_CALIBRATION_STATE forNumber(int i) {
            if (i == 0) {
                return RC_CALIBRATION_STATE_UNKNOW;
            }
            if (i == 1) {
                return RC_CALIBRATION_STATE_NORMAL;
            }
            if (i != 2) {
                return null;
            }
            return RC_CALIBRATION_STATE_CALIBRATING;
        }

        public static Internal.EnumLiteMap<RC_CALIBRATION_STATE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) RemoteControlDefine.getDescriptor().getEnumTypes().get(3);
        }

        public static RC_CALIBRATION_STATE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RC_CALIBRATION_STATE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlDefine$RC_FLIGHT_MODE.class */
    public enum RC_FLIGHT_MODE implements ProtocolMessageEnum {
        RC_FLIGHT_MODE_UNKNOW(0),
        RC_FLIGHT_MODE_IOC(1),
        RC_FLIGHT_MODE_GPS(2),
        RC_FLIGHT_MODE_ATTI(3),
        UNRECOGNIZED(-1);

        public static final int RC_FLIGHT_MODE_UNKNOW_VALUE = 0;
        public static final int RC_FLIGHT_MODE_IOC_VALUE = 1;
        public static final int RC_FLIGHT_MODE_GPS_VALUE = 2;
        public static final int RC_FLIGHT_MODE_ATTI_VALUE = 3;
        private static final Internal.EnumLiteMap<RC_FLIGHT_MODE> internalValueMap = new Internal.EnumLiteMap<RC_FLIGHT_MODE>() { // from class: autel.protocol.RemoteControlDefine.RC_FLIGHT_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RC_FLIGHT_MODE m8898findValueByNumber(int i) {
                return RC_FLIGHT_MODE.forNumber(i);
            }
        };
        private static final RC_FLIGHT_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RC_FLIGHT_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static RC_FLIGHT_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return RC_FLIGHT_MODE_UNKNOW;
                case 1:
                    return RC_FLIGHT_MODE_IOC;
                case 2:
                    return RC_FLIGHT_MODE_GPS;
                case 3:
                    return RC_FLIGHT_MODE_ATTI;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RC_FLIGHT_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) RemoteControlDefine.getDescriptor().getEnumTypes().get(2);
        }

        public static RC_FLIGHT_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RC_FLIGHT_MODE(int i) {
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

    private RemoteControlDefine() {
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
