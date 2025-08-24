package autel.protocol;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkDefine.class */
public final class AirLinkDefine {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013AirLinkDefine.proto\u0012\u000eautel.protocol*¹\u0002\n\u001cAIRLINK_TRANS_BAND_MODE_TYPE\u0012#\n\u001fAIRLINK_TRANS_BAND_MODE_UNKNOWN\u0010��\u0012\u001f\n\u001bAIRLINK_TRANS_BAND_MODE_24G\u0010\u0001\u0012\u001f\n\u001bAIRLINK_TRANS_BAND_MODE_52G\u0010\u0002\u0012\"\n\u001eAIRLINK_TRANS_BAND_MODE_24_52G\u0010\u0003\u0012\u001f\n\u001bAIRLINK_TRANS_BAND_MODE_58G\u0010\u0004\u0012\"\n\u001eAIRLINK_TRANS_BAND_MODE_24_58G\u0010\u0005\u0012\"\n\u001eAIRLINK_TRANS_BAND_MODE_52_58G\u0010\u0006\u0012%\n!AIRLINK_TRANS_BAND_MODE_24_52_58G\u0010\u0007*Û\u0001\n\u001fAIRLINK_VIDEO_TRANSMISSION_MODE\u0012+\n'AIRLINK_VIDEO_TRANSMISSION_MODE_UNKNOWN\u0010��\u0012.\n*AIRLINK_VIDEO_TRANSMISSION_MODE_LOWLATENCY\u0010\u0001\u00120\n,AIRLINK_VIDEO_TRANSMISSION_MODE_HIGH_QUALITY\u0010\u0002\u0012)\n%AIRLINK_VIDEO_TRANSMISSION_MODE_SUPER\u0010\u0003*Ð\u0001\n\u0017AIRLINK_MATCHING_STATUS\u0012#\n\u001fAIRLINK_MATCHING_STATUS_UNKNOWN\u0010��\u0012#\n\u001fAIRLINK_MATCHING_STATUS_PAIRING\u0010\u0001\u0012#\n\u001fAIRLINK_MATCHING_STATUS_SUCCESS\u0010\u0002\u0012\"\n\u001eAIRLINK_MATCHING_STATUS_FAILED\u0010\u0003\u0012\"\n\u001eAIRLINK_MATCHING_STATUS_FINISH\u0010\u0004b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkDefine$AIRLINK_MATCHING_STATUS.class */
    public enum AIRLINK_MATCHING_STATUS implements ProtocolMessageEnum {
        AIRLINK_MATCHING_STATUS_UNKNOWN(0),
        AIRLINK_MATCHING_STATUS_PAIRING(1),
        AIRLINK_MATCHING_STATUS_SUCCESS(2),
        AIRLINK_MATCHING_STATUS_FAILED(3),
        AIRLINK_MATCHING_STATUS_FINISH(4),
        UNRECOGNIZED(-1);

        public static final int AIRLINK_MATCHING_STATUS_UNKNOWN_VALUE = 0;
        public static final int AIRLINK_MATCHING_STATUS_PAIRING_VALUE = 1;
        public static final int AIRLINK_MATCHING_STATUS_SUCCESS_VALUE = 2;
        public static final int AIRLINK_MATCHING_STATUS_FAILED_VALUE = 3;
        public static final int AIRLINK_MATCHING_STATUS_FINISH_VALUE = 4;
        private static final Internal.EnumLiteMap<AIRLINK_MATCHING_STATUS> internalValueMap = new Internal.EnumLiteMap<AIRLINK_MATCHING_STATUS>() { // from class: autel.protocol.AirLinkDefine.AIRLINK_MATCHING_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AIRLINK_MATCHING_STATUS m433findValueByNumber(int i) {
                return AIRLINK_MATCHING_STATUS.forNumber(i);
            }
        };
        private static final AIRLINK_MATCHING_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static AIRLINK_MATCHING_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static AIRLINK_MATCHING_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return AIRLINK_MATCHING_STATUS_UNKNOWN;
                case 1:
                    return AIRLINK_MATCHING_STATUS_PAIRING;
                case 2:
                    return AIRLINK_MATCHING_STATUS_SUCCESS;
                case 3:
                    return AIRLINK_MATCHING_STATUS_FAILED;
                case 4:
                    return AIRLINK_MATCHING_STATUS_FINISH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AIRLINK_MATCHING_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AirLinkDefine.getDescriptor().getEnumTypes().get(2);
        }

        public static AIRLINK_MATCHING_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        AIRLINK_MATCHING_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkDefine$AIRLINK_TRANS_BAND_MODE_TYPE.class */
    public enum AIRLINK_TRANS_BAND_MODE_TYPE implements ProtocolMessageEnum {
        AIRLINK_TRANS_BAND_MODE_UNKNOWN(0),
        AIRLINK_TRANS_BAND_MODE_24G(1),
        AIRLINK_TRANS_BAND_MODE_52G(2),
        AIRLINK_TRANS_BAND_MODE_24_52G(3),
        AIRLINK_TRANS_BAND_MODE_58G(4),
        AIRLINK_TRANS_BAND_MODE_24_58G(5),
        AIRLINK_TRANS_BAND_MODE_52_58G(6),
        AIRLINK_TRANS_BAND_MODE_24_52_58G(7),
        UNRECOGNIZED(-1);

        public static final int AIRLINK_TRANS_BAND_MODE_UNKNOWN_VALUE = 0;
        public static final int AIRLINK_TRANS_BAND_MODE_24G_VALUE = 1;
        public static final int AIRLINK_TRANS_BAND_MODE_52G_VALUE = 2;
        public static final int AIRLINK_TRANS_BAND_MODE_24_52G_VALUE = 3;
        public static final int AIRLINK_TRANS_BAND_MODE_58G_VALUE = 4;
        public static final int AIRLINK_TRANS_BAND_MODE_24_58G_VALUE = 5;
        public static final int AIRLINK_TRANS_BAND_MODE_52_58G_VALUE = 6;
        public static final int AIRLINK_TRANS_BAND_MODE_24_52_58G_VALUE = 7;
        private static final Internal.EnumLiteMap<AIRLINK_TRANS_BAND_MODE_TYPE> internalValueMap = new Internal.EnumLiteMap<AIRLINK_TRANS_BAND_MODE_TYPE>() { // from class: autel.protocol.AirLinkDefine.AIRLINK_TRANS_BAND_MODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AIRLINK_TRANS_BAND_MODE_TYPE m435findValueByNumber(int i) {
                return AIRLINK_TRANS_BAND_MODE_TYPE.forNumber(i);
            }
        };
        private static final AIRLINK_TRANS_BAND_MODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static AIRLINK_TRANS_BAND_MODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static AIRLINK_TRANS_BAND_MODE_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return AIRLINK_TRANS_BAND_MODE_UNKNOWN;
                case 1:
                    return AIRLINK_TRANS_BAND_MODE_24G;
                case 2:
                    return AIRLINK_TRANS_BAND_MODE_52G;
                case 3:
                    return AIRLINK_TRANS_BAND_MODE_24_52G;
                case 4:
                    return AIRLINK_TRANS_BAND_MODE_58G;
                case 5:
                    return AIRLINK_TRANS_BAND_MODE_24_58G;
                case 6:
                    return AIRLINK_TRANS_BAND_MODE_52_58G;
                case 7:
                    return AIRLINK_TRANS_BAND_MODE_24_52_58G;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AIRLINK_TRANS_BAND_MODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AirLinkDefine.getDescriptor().getEnumTypes().get(0);
        }

        public static AIRLINK_TRANS_BAND_MODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        AIRLINK_TRANS_BAND_MODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkDefine$AIRLINK_VIDEO_TRANSMISSION_MODE.class */
    public enum AIRLINK_VIDEO_TRANSMISSION_MODE implements ProtocolMessageEnum {
        AIRLINK_VIDEO_TRANSMISSION_MODE_UNKNOWN(0),
        AIRLINK_VIDEO_TRANSMISSION_MODE_LOWLATENCY(1),
        AIRLINK_VIDEO_TRANSMISSION_MODE_HIGH_QUALITY(2),
        AIRLINK_VIDEO_TRANSMISSION_MODE_SUPER(3),
        UNRECOGNIZED(-1);

        public static final int AIRLINK_VIDEO_TRANSMISSION_MODE_UNKNOWN_VALUE = 0;
        public static final int AIRLINK_VIDEO_TRANSMISSION_MODE_LOWLATENCY_VALUE = 1;
        public static final int AIRLINK_VIDEO_TRANSMISSION_MODE_HIGH_QUALITY_VALUE = 2;
        public static final int AIRLINK_VIDEO_TRANSMISSION_MODE_SUPER_VALUE = 3;
        private static final Internal.EnumLiteMap<AIRLINK_VIDEO_TRANSMISSION_MODE> internalValueMap = new Internal.EnumLiteMap<AIRLINK_VIDEO_TRANSMISSION_MODE>() { // from class: autel.protocol.AirLinkDefine.AIRLINK_VIDEO_TRANSMISSION_MODE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AIRLINK_VIDEO_TRANSMISSION_MODE m437findValueByNumber(int i) {
                return AIRLINK_VIDEO_TRANSMISSION_MODE.forNumber(i);
            }
        };
        private static final AIRLINK_VIDEO_TRANSMISSION_MODE[] VALUES = values();
        private final int value;

        @Deprecated
        public static AIRLINK_VIDEO_TRANSMISSION_MODE valueOf(int i) {
            return forNumber(i);
        }

        public static AIRLINK_VIDEO_TRANSMISSION_MODE forNumber(int i) {
            switch (i) {
                case 0:
                    return AIRLINK_VIDEO_TRANSMISSION_MODE_UNKNOWN;
                case 1:
                    return AIRLINK_VIDEO_TRANSMISSION_MODE_LOWLATENCY;
                case 2:
                    return AIRLINK_VIDEO_TRANSMISSION_MODE_HIGH_QUALITY;
                case 3:
                    return AIRLINK_VIDEO_TRANSMISSION_MODE_SUPER;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AIRLINK_VIDEO_TRANSMISSION_MODE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AirLinkDefine.getDescriptor().getEnumTypes().get(1);
        }

        public static AIRLINK_VIDEO_TRANSMISSION_MODE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        AIRLINK_VIDEO_TRANSMISSION_MODE(int i) {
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

    private AirLinkDefine() {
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
