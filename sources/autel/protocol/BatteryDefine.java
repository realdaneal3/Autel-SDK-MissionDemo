package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryDefine.class */
public final class BatteryDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013BatteryDefine.proto\u0012\u000eautel.protocol*\u008f\u0002\n\u001bBATTERY_TEMPERATURE_WARNING\u0012&\n\"BATTERY_TEMPERATURE_WARNING_NORMAL\u0010��\u0012$\n BATTERY_TEMPERATURE_WARNING_HIGH\u0010\u0001\u0012*\n&BATTERY_TEMPERATURE_WARNING_OVERHEATED\u0010\u0002\u0012#\n\u001fBATTERY_TEMPERATURE_WARNING_LOW\u0010\u0003\u0012*\n&BATTERY_TEMPERATURE_WARNING_SERIOUSLOW\u0010\u0004\u0012%\n BATTERY_TEMPERATURE_WARNING_NONE\u0010ÿ\u0001*\u009a\u0001\n\u0015BATTERY_POWER_WARNING\u0012\u001e\n\u001aBATTERY_POWER_WARNING_NONE\u0010��\u0012\u001d\n\u0019BATTERY_POWER_WARNING_LOW\u0010\u0001\u0012!\n\u001dBATTERY_POWER_WARNING_SERIOUS\u0010\u0002\u0012\u001f\n\u001bBATTERY_POWER_WARNING_SMART\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryDefine$BATTERY_POWER_WARNING.class */
    public enum BATTERY_POWER_WARNING implements ProtocolMessageEnum {
        BATTERY_POWER_WARNING_NONE(0),
        BATTERY_POWER_WARNING_LOW(1),
        BATTERY_POWER_WARNING_SERIOUS(2),
        BATTERY_POWER_WARNING_SMART(3),
        UNRECOGNIZED(-1);

        public static final int BATTERY_POWER_WARNING_NONE_VALUE = 0;
        public static final int BATTERY_POWER_WARNING_LOW_VALUE = 1;
        public static final int BATTERY_POWER_WARNING_SERIOUS_VALUE = 2;
        public static final int BATTERY_POWER_WARNING_SMART_VALUE = 3;
        private static final Internal.EnumLiteMap<BATTERY_POWER_WARNING> internalValueMap = new Internal.EnumLiteMap<BATTERY_POWER_WARNING>() { // from class: autel.protocol.BatteryDefine.BATTERY_POWER_WARNING.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public BATTERY_POWER_WARNING m916findValueByNumber(int i) {
                return BATTERY_POWER_WARNING.forNumber(i);
            }
        };
        private static final BATTERY_POWER_WARNING[] VALUES = values();
        private final int value;

        @Deprecated
        public static BATTERY_POWER_WARNING valueOf(int i) {
            return forNumber(i);
        }

        public static BATTERY_POWER_WARNING forNumber(int i) {
            switch (i) {
                case 0:
                    return BATTERY_POWER_WARNING_NONE;
                case 1:
                    return BATTERY_POWER_WARNING_LOW;
                case 2:
                    return BATTERY_POWER_WARNING_SERIOUS;
                case 3:
                    return BATTERY_POWER_WARNING_SMART;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<BATTERY_POWER_WARNING> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) BatteryDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static BATTERY_POWER_WARNING valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        BATTERY_POWER_WARNING(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryDefine$BATTERY_TEMPERATURE_WARNING.class */
    public enum BATTERY_TEMPERATURE_WARNING implements ProtocolMessageEnum {
        BATTERY_TEMPERATURE_WARNING_NORMAL(0),
        BATTERY_TEMPERATURE_WARNING_HIGH(1),
        BATTERY_TEMPERATURE_WARNING_OVERHEATED(2),
        BATTERY_TEMPERATURE_WARNING_LOW(3),
        BATTERY_TEMPERATURE_WARNING_SERIOUSLOW(4),
        BATTERY_TEMPERATURE_WARNING_NONE(255),
        UNRECOGNIZED(-1);

        public static final int BATTERY_TEMPERATURE_WARNING_NORMAL_VALUE = 0;
        public static final int BATTERY_TEMPERATURE_WARNING_HIGH_VALUE = 1;
        public static final int BATTERY_TEMPERATURE_WARNING_OVERHEATED_VALUE = 2;
        public static final int BATTERY_TEMPERATURE_WARNING_LOW_VALUE = 3;
        public static final int BATTERY_TEMPERATURE_WARNING_SERIOUSLOW_VALUE = 4;
        public static final int BATTERY_TEMPERATURE_WARNING_NONE_VALUE = 255;
        private static final Internal.EnumLiteMap<BATTERY_TEMPERATURE_WARNING> internalValueMap = new Internal.EnumLiteMap<BATTERY_TEMPERATURE_WARNING>() { // from class: autel.protocol.BatteryDefine.BATTERY_TEMPERATURE_WARNING.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public BATTERY_TEMPERATURE_WARNING m918findValueByNumber(int i) {
                return BATTERY_TEMPERATURE_WARNING.forNumber(i);
            }
        };
        private static final BATTERY_TEMPERATURE_WARNING[] VALUES = values();
        private final int value;

        @Deprecated
        public static BATTERY_TEMPERATURE_WARNING valueOf(int i) {
            return forNumber(i);
        }

        public static BATTERY_TEMPERATURE_WARNING forNumber(int i) {
            if (i == 255) {
                return BATTERY_TEMPERATURE_WARNING_NONE;
            }
            switch (i) {
                case 0:
                    return BATTERY_TEMPERATURE_WARNING_NORMAL;
                case 1:
                    return BATTERY_TEMPERATURE_WARNING_HIGH;
                case 2:
                    return BATTERY_TEMPERATURE_WARNING_OVERHEATED;
                case 3:
                    return BATTERY_TEMPERATURE_WARNING_LOW;
                case 4:
                    return BATTERY_TEMPERATURE_WARNING_SERIOUSLOW;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<BATTERY_TEMPERATURE_WARNING> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) BatteryDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static BATTERY_TEMPERATURE_WARNING valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        BATTERY_TEMPERATURE_WARNING(int i) {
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

    private BatteryDefine() {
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
