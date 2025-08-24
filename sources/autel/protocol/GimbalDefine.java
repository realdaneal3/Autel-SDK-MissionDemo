package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalDefine.class */
public final class GimbalDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0012GimbalDefine.proto\u0012\u000eautel.protocol*¤\u0001\n\u0010GIMBAL_WORK_MODE\u0012\u001b\n\u0017GIMBAL_WORK_MODE_UNKNOW\u0010��\u0012\u001d\n\u0019GIMBAL_WORK_MODE_ATTITUDE\u0010\u0001\u0012\u001b\n\u0017GIMBAL_WORK_MODE_FOLLOW\u0010\u0002\u0012\u0018\n\u0014GIMBAL_WORK_MODE_FPV\u0010\u0003\u0012\u001d\n\u0019GIMBAL_WORK_MODE_PANORAMA\u0010\u0004*v\n\u0013GIMBAL_MOTOR_STATUS\u0012\u001c\n\u0018GIMBAL_MOTOR_STATUS_NONE\u0010��\u0012\"\n\u001eGIMBAL_MOTOR_STATUS_PROTECTION\u0010\u0001\u0012\u001d\n\u0019GIMBAL_MOTOR_STATUS_CLOSE\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalDefine$GIMBAL_MOTOR_STATUS.class */
    public enum GIMBAL_MOTOR_STATUS implements ProtocolMessageEnum {
        GIMBAL_MOTOR_STATUS_NONE(0),
        GIMBAL_MOTOR_STATUS_PROTECTION(1),
        GIMBAL_MOTOR_STATUS_CLOSE(2),
        UNRECOGNIZED(-1);

        public static final int GIMBAL_MOTOR_STATUS_NONE_VALUE = 0;
        public static final int GIMBAL_MOTOR_STATUS_PROTECTION_VALUE = 1;
        public static final int GIMBAL_MOTOR_STATUS_CLOSE_VALUE = 2;
        private static final Internal.EnumLiteMap<GIMBAL_MOTOR_STATUS> internalValueMap = new Internal.EnumLiteMap<GIMBAL_MOTOR_STATUS>() { // from class: autel.protocol.GimbalDefine.GIMBAL_MOTOR_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GIMBAL_MOTOR_STATUS m6069findValueByNumber(int i) {
                return GIMBAL_MOTOR_STATUS.forNumber(i);
            }
        };
        private static final GIMBAL_MOTOR_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static GIMBAL_MOTOR_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static GIMBAL_MOTOR_STATUS forNumber(int i) {
            if (i == 0) {
                return GIMBAL_MOTOR_STATUS_NONE;
            }
            if (i == 1) {
                return GIMBAL_MOTOR_STATUS_PROTECTION;
            }
            if (i != 2) {
                return null;
            }
            return GIMBAL_MOTOR_STATUS_CLOSE;
        }

        public static Internal.EnumLiteMap<GIMBAL_MOTOR_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) GimbalDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static GIMBAL_MOTOR_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        GIMBAL_MOTOR_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalDefine$GIMBAL_WORK_MODE.class */
    public enum GIMBAL_WORK_MODE implements ProtocolMessageEnum {
        GIMBAL_WORK_MODE_UNKNOW(0),
        GIMBAL_WORK_MODE_ATTITUDE(1),
        GIMBAL_WORK_MODE_FOLLOW(2),
        GIMBAL_WORK_MODE_FPV(3),
        GIMBAL_WORK_MODE_PANORAMA(4),
        UNRECOGNIZED(-1);

        public static final int GIMBAL_WORK_MODE_UNKNOW_VALUE = 0;
        public static final int GIMBAL_WORK_MODE_ATTITUDE_VALUE = 1;
        public static final int GIMBAL_WORK_MODE_FOLLOW_VALUE = 2;
        public static final int GIMBAL_WORK_MODE_FPV_VALUE = 3;
        public static final int GIMBAL_WORK_MODE_PANORAMA_VALUE = 4;
        private static final Internal.EnumLiteMap<GIMBAL_WORK_MODE> internalValueMap = new Internal.EnumLiteMap<GIMBAL_WORK_MODE>() { // from class: autel.protocol.GimbalDefine.GIMBAL_WORK_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GIMBAL_WORK_MODE m6071findValueByNumber(int i) {
                return GIMBAL_WORK_MODE.forNumber(i);
            }
        };
        private static final GIMBAL_WORK_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static GIMBAL_WORK_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static GIMBAL_WORK_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return GIMBAL_WORK_MODE_UNKNOW;
                case 1:
                    return GIMBAL_WORK_MODE_ATTITUDE;
                case 2:
                    return GIMBAL_WORK_MODE_FOLLOW;
                case 3:
                    return GIMBAL_WORK_MODE_FPV;
                case 4:
                    return GIMBAL_WORK_MODE_PANORAMA;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<GIMBAL_WORK_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) GimbalDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static GIMBAL_WORK_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        GIMBAL_WORK_MODE(int i) {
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

    private GimbalDefine() {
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
