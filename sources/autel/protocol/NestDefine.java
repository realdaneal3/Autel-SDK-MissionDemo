package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine.class */
public final class NestDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0010NestDefine.proto\u0012\u000eautel.protocol*x\n\tNEST_TYPE\u0012\u0015\n\u0011NEST_TYPE_UNKNOWN\u0010��\u0012\u0012\n\u000eNEST_TYPE_AUTO\u0010\u0001\u0012\u0014\n\u0010NEST_TYPE_MANUAL\u0010\u0002\u0012\u0012\n\u000eNEST_TYPE_STOP\u0010\u0003\u0012\u0016\n\u0010NEST_TYPE_NORMAL\u0010ª«\u0001*\u0085\u0001\n\u000bNEST_ACTION\u0012\u0017\n\u0013NEST_ACTION_UNKNOWN\u0010��\u0012\u0014\n\u0010NEST_ACTION_OPEN\u0010\u0001\u0012\u0015\n\u0011NEST_ACTION_CLOSE\u0010\u0002\u0012\u0014\n\u0010NEST_ACTION_STOP\u0010\u0003\u0012\u001a\n\u0016NEST_ACTION_AUTO_CHECK\u0010\u0004*h\n\u000fNEST_ROD_ACTION\u0012\u001b\n\u0017NEST_ROD_ACTION_UNKNOWN\u0010��\u0012\u001b\n\u0017NEST_ROD_ACTION_RELEASE\u0010\u0001\u0012\u001b\n\u0017NEST_ROD_ACTION_TIGHTEN\u0010\u0002*d\n\u0010NEST_ZROD_ACTION\u0012\u001c\n\u0018NEST_ZROD_ACTION_UNKNOWN\u0010��\u0012\u0017\n\u0013NEST_ZROD_ACTION_UP\u0010\u0001\u0012\u0019\n\u0015NEST_ZROD_ACTION_DOWN\u0010\u0002*¸\u0002\n\u000fNEST_COMPONENTS\u0012\u001b\n\u0017NEST_COMPONENTS_UNKNOWN\u0010��\u0012\u0018\n\u0014NEST_COMPONENT_X_ROD\u0010\u0001\u0012\u0018\n\u0014NEST_COMPONENT_Y_ROD\u0010\u0002\u0012\u0018\n\u0014NEST_COMPONENT_CABIN\u0010\u0003\u0012-\n)NEST_COMPONENT_RIGHT_REAR_STEERING_ENGINE\u0010\u0004\u0012.\n*NEST_COMPONENT_RIGHT_FRONT_STEERING_ENGINE\u0010\u0005\u0012,\n(NEST_COMPONENT_LEFT_REAR_STEERING_ENGINE\u0010\u0006\u0012-\n)NEST_COMPONENT_LEFT_FRONT_STEERING_ENGINE\u0010\u0007*\u0095\u0001\n\u001aNEST_CALIBRATION_DIRECTION\u0012&\n\"NEST_CALIBRATION_DIRECTION_UNKNOWN\u0010��\u0012'\n#NEST_CALIBRATION_DIRECTION_POSITIVE\u0010\u0001\u0012&\n\"NEST_CALIBRATION_DIRECTION_REVERSE\u0010\u0002*k\n\u0011NEST_SCRAM_ACTION\u0012\u001d\n\u0019NEST_SCRAM_ACTION_UNKNOWN\u0010��\u0012\u001b\n\u0017NEST_SCRAM_ACTION_START\u0010\u0001\u0012\u001a\n\u0016NEST_SCRAM_ACTION_STOP\u0010\u0002*Ý\u0001\n\u001dNEST_AUTOMATIC_COMMAND_ACTION\u0012)\n%NEST_AUTOMATIC_COMMAND_ACTION_UNKNOWN\u0010��\u0012\u001a\n\u0016NEST_AUTO_COMMAND_STOP\u0010\u0003\u0012&\n\"NEST_AUTO_COMMAND_zSELF_INSPECTION\u0010\u0004\u0012%\n NEST_AUTO_COMMAND_ONE_KEY_FLIGHT\u0010\u0081`\u0012&\n!NEST_AUTO_COMMAND_ONE_KEY_LANDING\u0010\u0082`*z\n\u0013NEST_TO_ZERO_ACTION\u0012\u001f\n\u001bNEST_TO_ZERO_ACTION_UNKNOWN\u0010��\u0012\u0011\n\rCABIN_TO_ZERO\u0010\u0001\u0012\u0017\n\u0013POSTION_ROD_TO_ZERO\u0010\u0002\u0012\u0016\n\u0012CHARGE_ROD_TO_ZERO\u0010\u0003*\u009b\u0001\n\u0014SELF_INSPECTION_FLAG\u0012 \n\u001cSELF_INSPECTION_FLAG_UNKNOWN\u0010��\u0012\"\n\u001eSELF_INSPECTION_FLAG_NOT_START\u0010\u0001\u0012\u001c\n\u0018SELF_INSPECTION_FLAG_ING\u0010\u0002\u0012\u001f\n\u001bSELF_INSPECTION_FLAG_FINISH\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_ACTION.class */
    public enum NEST_ACTION implements ProtocolMessageEnum {
        NEST_ACTION_UNKNOWN(0),
        NEST_ACTION_OPEN(1),
        NEST_ACTION_CLOSE(2),
        NEST_ACTION_STOP(3),
        NEST_ACTION_AUTO_CHECK(4),
        UNRECOGNIZED(-1);

        public static final int NEST_ACTION_UNKNOWN_VALUE = 0;
        public static final int NEST_ACTION_OPEN_VALUE = 1;
        public static final int NEST_ACTION_CLOSE_VALUE = 2;
        public static final int NEST_ACTION_STOP_VALUE = 3;
        public static final int NEST_ACTION_AUTO_CHECK_VALUE = 4;
        private static final Internal.EnumLiteMap<NEST_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_ACTION>() { // from class: autel.protocol.NestDefine.NEST_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_ACTION m6893findValueByNumber(int i) {
                return NEST_ACTION.forNumber(i);
            }
        };
        private static final NEST_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_ACTION forNumber(int i) {
            switch (i) {
                case 0:
                    return NEST_ACTION_UNKNOWN;
                case 1:
                    return NEST_ACTION_OPEN;
                case 2:
                    return NEST_ACTION_CLOSE;
                case 3:
                    return NEST_ACTION_STOP;
                case 4:
                    return NEST_ACTION_AUTO_CHECK;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<NEST_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static NEST_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_AUTOMATIC_COMMAND_ACTION.class */
    public enum NEST_AUTOMATIC_COMMAND_ACTION implements ProtocolMessageEnum {
        NEST_AUTOMATIC_COMMAND_ACTION_UNKNOWN(0),
        NEST_AUTO_COMMAND_STOP(3),
        NEST_AUTO_COMMAND_zSELF_INSPECTION(4),
        NEST_AUTO_COMMAND_ONE_KEY_FLIGHT(NEST_AUTO_COMMAND_ONE_KEY_FLIGHT_VALUE),
        NEST_AUTO_COMMAND_ONE_KEY_LANDING(NEST_AUTO_COMMAND_ONE_KEY_LANDING_VALUE),
        UNRECOGNIZED(-1);

        public static final int NEST_AUTOMATIC_COMMAND_ACTION_UNKNOWN_VALUE = 0;
        public static final int NEST_AUTO_COMMAND_STOP_VALUE = 3;
        public static final int NEST_AUTO_COMMAND_zSELF_INSPECTION_VALUE = 4;
        public static final int NEST_AUTO_COMMAND_ONE_KEY_FLIGHT_VALUE = 12289;
        public static final int NEST_AUTO_COMMAND_ONE_KEY_LANDING_VALUE = 12290;
        private static final Internal.EnumLiteMap<NEST_AUTOMATIC_COMMAND_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_AUTOMATIC_COMMAND_ACTION>() { // from class: autel.protocol.NestDefine.NEST_AUTOMATIC_COMMAND_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_AUTOMATIC_COMMAND_ACTION m6895findValueByNumber(int i) {
                return NEST_AUTOMATIC_COMMAND_ACTION.forNumber(i);
            }
        };
        private static final NEST_AUTOMATIC_COMMAND_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_AUTOMATIC_COMMAND_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_AUTOMATIC_COMMAND_ACTION forNumber(int i) {
            if (i == 0) {
                return NEST_AUTOMATIC_COMMAND_ACTION_UNKNOWN;
            }
            if (i == 3) {
                return NEST_AUTO_COMMAND_STOP;
            }
            if (i == 4) {
                return NEST_AUTO_COMMAND_zSELF_INSPECTION;
            }
            if (i == 12289) {
                return NEST_AUTO_COMMAND_ONE_KEY_FLIGHT;
            }
            if (i != 12290) {
                return null;
            }
            return NEST_AUTO_COMMAND_ONE_KEY_LANDING;
        }

        public static Internal.EnumLiteMap<NEST_AUTOMATIC_COMMAND_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(7);
        }

        public static NEST_AUTOMATIC_COMMAND_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_AUTOMATIC_COMMAND_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_CALIBRATION_DIRECTION.class */
    public enum NEST_CALIBRATION_DIRECTION implements ProtocolMessageEnum {
        NEST_CALIBRATION_DIRECTION_UNKNOWN(0),
        NEST_CALIBRATION_DIRECTION_POSITIVE(1),
        NEST_CALIBRATION_DIRECTION_REVERSE(2),
        UNRECOGNIZED(-1);

        public static final int NEST_CALIBRATION_DIRECTION_UNKNOWN_VALUE = 0;
        public static final int NEST_CALIBRATION_DIRECTION_POSITIVE_VALUE = 1;
        public static final int NEST_CALIBRATION_DIRECTION_REVERSE_VALUE = 2;
        private static final Internal.EnumLiteMap<NEST_CALIBRATION_DIRECTION> internalValueMap = new Internal.EnumLiteMap<NEST_CALIBRATION_DIRECTION>() { // from class: autel.protocol.NestDefine.NEST_CALIBRATION_DIRECTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_CALIBRATION_DIRECTION m6897findValueByNumber(int i) {
                return NEST_CALIBRATION_DIRECTION.forNumber(i);
            }
        };
        private static final NEST_CALIBRATION_DIRECTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_CALIBRATION_DIRECTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_CALIBRATION_DIRECTION forNumber(int i) {
            if (i == 0) {
                return NEST_CALIBRATION_DIRECTION_UNKNOWN;
            }
            if (i == 1) {
                return NEST_CALIBRATION_DIRECTION_POSITIVE;
            }
            if (i != 2) {
                return null;
            }
            return NEST_CALIBRATION_DIRECTION_REVERSE;
        }

        public static Internal.EnumLiteMap<NEST_CALIBRATION_DIRECTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(5);
        }

        public static NEST_CALIBRATION_DIRECTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_CALIBRATION_DIRECTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_COMPONENTS.class */
    public enum NEST_COMPONENTS implements ProtocolMessageEnum {
        NEST_COMPONENTS_UNKNOWN(0),
        NEST_COMPONENT_X_ROD(1),
        NEST_COMPONENT_Y_ROD(2),
        NEST_COMPONENT_CABIN(3),
        NEST_COMPONENT_RIGHT_REAR_STEERING_ENGINE(4),
        NEST_COMPONENT_RIGHT_FRONT_STEERING_ENGINE(5),
        NEST_COMPONENT_LEFT_REAR_STEERING_ENGINE(6),
        NEST_COMPONENT_LEFT_FRONT_STEERING_ENGINE(7),
        UNRECOGNIZED(-1);

        public static final int NEST_COMPONENTS_UNKNOWN_VALUE = 0;
        public static final int NEST_COMPONENT_X_ROD_VALUE = 1;
        public static final int NEST_COMPONENT_Y_ROD_VALUE = 2;
        public static final int NEST_COMPONENT_CABIN_VALUE = 3;
        public static final int NEST_COMPONENT_RIGHT_REAR_STEERING_ENGINE_VALUE = 4;
        public static final int NEST_COMPONENT_RIGHT_FRONT_STEERING_ENGINE_VALUE = 5;
        public static final int NEST_COMPONENT_LEFT_REAR_STEERING_ENGINE_VALUE = 6;
        public static final int NEST_COMPONENT_LEFT_FRONT_STEERING_ENGINE_VALUE = 7;
        private static final Internal.EnumLiteMap<NEST_COMPONENTS> internalValueMap = new Internal.EnumLiteMap<NEST_COMPONENTS>() { // from class: autel.protocol.NestDefine.NEST_COMPONENTS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_COMPONENTS m6899findValueByNumber(int i) {
                return NEST_COMPONENTS.forNumber(i);
            }
        };
        private static final NEST_COMPONENTS[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_COMPONENTS valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_COMPONENTS forNumber(int i) {
            switch (i) {
                case 0:
                    return NEST_COMPONENTS_UNKNOWN;
                case 1:
                    return NEST_COMPONENT_X_ROD;
                case 2:
                    return NEST_COMPONENT_Y_ROD;
                case 3:
                    return NEST_COMPONENT_CABIN;
                case 4:
                    return NEST_COMPONENT_RIGHT_REAR_STEERING_ENGINE;
                case 5:
                    return NEST_COMPONENT_RIGHT_FRONT_STEERING_ENGINE;
                case 6:
                    return NEST_COMPONENT_LEFT_REAR_STEERING_ENGINE;
                case 7:
                    return NEST_COMPONENT_LEFT_FRONT_STEERING_ENGINE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<NEST_COMPONENTS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(4);
        }

        public static NEST_COMPONENTS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_COMPONENTS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_ROD_ACTION.class */
    public enum NEST_ROD_ACTION implements ProtocolMessageEnum {
        NEST_ROD_ACTION_UNKNOWN(0),
        NEST_ROD_ACTION_RELEASE(1),
        NEST_ROD_ACTION_TIGHTEN(2),
        UNRECOGNIZED(-1);

        public static final int NEST_ROD_ACTION_UNKNOWN_VALUE = 0;
        public static final int NEST_ROD_ACTION_RELEASE_VALUE = 1;
        public static final int NEST_ROD_ACTION_TIGHTEN_VALUE = 2;
        private static final Internal.EnumLiteMap<NEST_ROD_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_ROD_ACTION>() { // from class: autel.protocol.NestDefine.NEST_ROD_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_ROD_ACTION m6901findValueByNumber(int i) {
                return NEST_ROD_ACTION.forNumber(i);
            }
        };
        private static final NEST_ROD_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_ROD_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_ROD_ACTION forNumber(int i) {
            if (i == 0) {
                return NEST_ROD_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return NEST_ROD_ACTION_RELEASE;
            }
            if (i != 2) {
                return null;
            }
            return NEST_ROD_ACTION_TIGHTEN;
        }

        public static Internal.EnumLiteMap<NEST_ROD_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(2);
        }

        public static NEST_ROD_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_ROD_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_SCRAM_ACTION.class */
    public enum NEST_SCRAM_ACTION implements ProtocolMessageEnum {
        NEST_SCRAM_ACTION_UNKNOWN(0),
        NEST_SCRAM_ACTION_START(1),
        NEST_SCRAM_ACTION_STOP(2),
        UNRECOGNIZED(-1);

        public static final int NEST_SCRAM_ACTION_UNKNOWN_VALUE = 0;
        public static final int NEST_SCRAM_ACTION_START_VALUE = 1;
        public static final int NEST_SCRAM_ACTION_STOP_VALUE = 2;
        private static final Internal.EnumLiteMap<NEST_SCRAM_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_SCRAM_ACTION>() { // from class: autel.protocol.NestDefine.NEST_SCRAM_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_SCRAM_ACTION m6903findValueByNumber(int i) {
                return NEST_SCRAM_ACTION.forNumber(i);
            }
        };
        private static final NEST_SCRAM_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_SCRAM_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_SCRAM_ACTION forNumber(int i) {
            if (i == 0) {
                return NEST_SCRAM_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return NEST_SCRAM_ACTION_START;
            }
            if (i != 2) {
                return null;
            }
            return NEST_SCRAM_ACTION_STOP;
        }

        public static Internal.EnumLiteMap<NEST_SCRAM_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(6);
        }

        public static NEST_SCRAM_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_SCRAM_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_TO_ZERO_ACTION.class */
    public enum NEST_TO_ZERO_ACTION implements ProtocolMessageEnum {
        NEST_TO_ZERO_ACTION_UNKNOWN(0),
        CABIN_TO_ZERO(1),
        POSTION_ROD_TO_ZERO(2),
        CHARGE_ROD_TO_ZERO(3),
        UNRECOGNIZED(-1);

        public static final int NEST_TO_ZERO_ACTION_UNKNOWN_VALUE = 0;
        public static final int CABIN_TO_ZERO_VALUE = 1;
        public static final int POSTION_ROD_TO_ZERO_VALUE = 2;
        public static final int CHARGE_ROD_TO_ZERO_VALUE = 3;
        private static final Internal.EnumLiteMap<NEST_TO_ZERO_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_TO_ZERO_ACTION>() { // from class: autel.protocol.NestDefine.NEST_TO_ZERO_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_TO_ZERO_ACTION m6905findValueByNumber(int i) {
                return NEST_TO_ZERO_ACTION.forNumber(i);
            }
        };
        private static final NEST_TO_ZERO_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_TO_ZERO_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_TO_ZERO_ACTION forNumber(int i) {
            switch (i) {
                case 0:
                    return NEST_TO_ZERO_ACTION_UNKNOWN;
                case 1:
                    return CABIN_TO_ZERO;
                case 2:
                    return POSTION_ROD_TO_ZERO;
                case 3:
                    return CHARGE_ROD_TO_ZERO;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<NEST_TO_ZERO_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(8);
        }

        public static NEST_TO_ZERO_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_TO_ZERO_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_TYPE.class */
    public enum NEST_TYPE implements ProtocolMessageEnum {
        NEST_TYPE_UNKNOWN(0),
        NEST_TYPE_AUTO(1),
        NEST_TYPE_MANUAL(2),
        NEST_TYPE_STOP(3),
        NEST_TYPE_NORMAL(NEST_TYPE_NORMAL_VALUE),
        UNRECOGNIZED(-1);

        public static final int NEST_TYPE_UNKNOWN_VALUE = 0;
        public static final int NEST_TYPE_AUTO_VALUE = 1;
        public static final int NEST_TYPE_MANUAL_VALUE = 2;
        public static final int NEST_TYPE_STOP_VALUE = 3;
        public static final int NEST_TYPE_NORMAL_VALUE = 21930;
        private static final Internal.EnumLiteMap<NEST_TYPE> internalValueMap = new Internal.EnumLiteMap<NEST_TYPE>() { // from class: autel.protocol.NestDefine.NEST_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_TYPE m6907findValueByNumber(int i) {
                return NEST_TYPE.forNumber(i);
            }
        };
        private static final NEST_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_TYPE forNumber(int i) {
            if (i == 21930) {
                return NEST_TYPE_NORMAL;
            }
            switch (i) {
                case 0:
                    return NEST_TYPE_UNKNOWN;
                case 1:
                    return NEST_TYPE_AUTO;
                case 2:
                    return NEST_TYPE_MANUAL;
                case 3:
                    return NEST_TYPE_STOP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<NEST_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static NEST_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$NEST_ZROD_ACTION.class */
    public enum NEST_ZROD_ACTION implements ProtocolMessageEnum {
        NEST_ZROD_ACTION_UNKNOWN(0),
        NEST_ZROD_ACTION_UP(1),
        NEST_ZROD_ACTION_DOWN(2),
        UNRECOGNIZED(-1);

        public static final int NEST_ZROD_ACTION_UNKNOWN_VALUE = 0;
        public static final int NEST_ZROD_ACTION_UP_VALUE = 1;
        public static final int NEST_ZROD_ACTION_DOWN_VALUE = 2;
        private static final Internal.EnumLiteMap<NEST_ZROD_ACTION> internalValueMap = new Internal.EnumLiteMap<NEST_ZROD_ACTION>() { // from class: autel.protocol.NestDefine.NEST_ZROD_ACTION.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public NEST_ZROD_ACTION m6909findValueByNumber(int i) {
                return NEST_ZROD_ACTION.forNumber(i);
            }
        };
        private static final NEST_ZROD_ACTION[] VALUES = values();
        private final int value;

        @Deprecated
        public static NEST_ZROD_ACTION valueOf(int i) {
            return forNumber(i);
        }

        public static NEST_ZROD_ACTION forNumber(int i) {
            if (i == 0) {
                return NEST_ZROD_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return NEST_ZROD_ACTION_UP;
            }
            if (i != 2) {
                return null;
            }
            return NEST_ZROD_ACTION_DOWN;
        }

        public static Internal.EnumLiteMap<NEST_ZROD_ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(3);
        }

        public static NEST_ZROD_ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        NEST_ZROD_ACTION(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/NestDefine$SELF_INSPECTION_FLAG.class */
    public enum SELF_INSPECTION_FLAG implements ProtocolMessageEnum {
        SELF_INSPECTION_FLAG_UNKNOWN(0),
        SELF_INSPECTION_FLAG_NOT_START(1),
        SELF_INSPECTION_FLAG_ING(2),
        SELF_INSPECTION_FLAG_FINISH(3),
        UNRECOGNIZED(-1);

        public static final int SELF_INSPECTION_FLAG_UNKNOWN_VALUE = 0;
        public static final int SELF_INSPECTION_FLAG_NOT_START_VALUE = 1;
        public static final int SELF_INSPECTION_FLAG_ING_VALUE = 2;
        public static final int SELF_INSPECTION_FLAG_FINISH_VALUE = 3;
        private static final Internal.EnumLiteMap<SELF_INSPECTION_FLAG> internalValueMap = new Internal.EnumLiteMap<SELF_INSPECTION_FLAG>() { // from class: autel.protocol.NestDefine.SELF_INSPECTION_FLAG.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SELF_INSPECTION_FLAG m6911findValueByNumber(int i) {
                return SELF_INSPECTION_FLAG.forNumber(i);
            }
        };
        private static final SELF_INSPECTION_FLAG[] VALUES = values();
        private final int value;

        @Deprecated
        public static SELF_INSPECTION_FLAG valueOf(int i) {
            return forNumber(i);
        }

        public static SELF_INSPECTION_FLAG forNumber(int i) {
            switch (i) {
                case 0:
                    return SELF_INSPECTION_FLAG_UNKNOWN;
                case 1:
                    return SELF_INSPECTION_FLAG_NOT_START;
                case 2:
                    return SELF_INSPECTION_FLAG_ING;
                case 3:
                    return SELF_INSPECTION_FLAG_FINISH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SELF_INSPECTION_FLAG> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) NestDefine.getDescriptor().getEnumTypes().get(9);
        }

        public static SELF_INSPECTION_FLAG valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SELF_INSPECTION_FLAG(int i) {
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

    private NestDefine() {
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
