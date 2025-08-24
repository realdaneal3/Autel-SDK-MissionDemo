package autel.protocol;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage.class */
public final class UpgradeMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeQuery_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeQuery_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeEnter_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeEnter_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeTransfer_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeTransfer_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeCheck_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeCheck_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeExecuteReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeExecuteReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeExecuteRsp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeExecuteRsp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeProgress_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeProgress_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeModuleOnlineReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeModuleOnlineReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeModuleOnlineRsp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeModuleOnlineRsp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeModuleStartReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeModuleStartReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeModuleStartRsp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeModuleStartRsp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeNodeIndicateReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeNodeIndicateReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeModuleState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeModuleState_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeBroadcastMessage_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeBroadcastMessage_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeConditionalInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeConditionalInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_UpgradeState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_UpgradeState_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014UpgradeMessage.proto\u0012\u000eautel.protocol\"\"\n\fUpgradeQuery\u0012\u0012\n\nclientType\u0018\u0001 \u0001(\u0005\"\"\n\fUpgradeEnter\u0012\u0012\n\nclientType\u0018\u0001 \u0001(\u0005\"#\n\u000fUpgradeTransfer\u0012\u0010\n\bprogress\u0018\u0001 \u0001(\u0005\"-\n\fUpgradeCheck\u0012\u000b\n\u0003MD5\u0018\u0001 \u0001(\t\u0012\u0010\n\bfilename\u0018\u0002 \u0001(\t\"4\n\u0011UpgradeExecuteReq\u0012\r\n\u0005force\u0018\u0001 \u0001(\b\u0012\u0010\n\bfilename\u0018\u0002 \u0001(\t\"%\n\u0011UpgradeExecuteRsp\u0012\u0010\n\bduration\u0018\u0001 \u0001(\u0005\"#\n\u000fUpgradeProgress\u0012\u0010\n\bprogress\u0018\u0001 \u0001(\u0005\"A\n\rUpgradeResult\u0012\u000e\n\u0006result\u0018\u0001 \u0001(\u0005\u0012\u000f\n\u0007errCode\u0018\u0002 \u0001(\u0005\u0012\u000f\n\u0007errDesc\u0018\u0003 \u0001(\t\"'\n\u0016UpgradeModuleOnlineReq\u0012\r\n\u0005model\u0018\u0001 \u0001(\t\"i\n\u0016UpgradeModuleOnlineRsp\u0012\r\n\u0005model\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006online\u0018\u0002 \u0001(\b\u0012\u000f\n\u0007bootVer\u0018\u0003 \u0001(\t\u0012\u000e\n\u0006appVer\u0018\u0004 \u0001(\t\u0012\u000f\n\u0007hardVer\u0018\u0005 \u0001(\t\"V\n\u0015UpgradeModuleStartReq\u0012\r\n\u0005model\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007version\u0018\u0002 \u0001(\t\u0012\u000b\n\u0003MD5\u0018\u0003 \u0001(\t\u0012\u0010\n\bfilename\u0018\u0004 \u0001(\t\")\n\u0015UpgradeModuleStartRsp\u0012\u0010\n\bduration\u0018\u0001 \u0001(\u0005\"*\n\u0016UpgradeNodeIndicateReq\u0012\u0010\n\bindicate\u0018\u0001 \u0001(\u0005\"g\n\u0012UpgradeModuleState\u0012\r\n\u0005model\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006result\u0018\u0002 \u0001(\u0005\u0012\u000f\n\u0007errCode\u0018\u0003 \u0001(\u0005\u0012\u0010\n\bprogress\u0018\u0004 \u0001(\u0005\u0012\u000f\n\u0007errDesc\u0018\u0005 \u0001(\t\"c\n\u0017UpgradeBroadcastMessage\u0012\u0015\n\rcomponentType\u0018\u0001 \u0001(\u0005\u0012\u0013\n\u000bcomponentID\u0018\u0002 \u0001(\u0005\u0012\f\n\u0004type\u0018\u0003 \u0001(\u0005\u0012\u000e\n\u0006result\u0018\u0004 \u0001(\u0005\"m\n\u001dUpgradeConditionalInformation\u0012\u001d\n\u0015batteryRemainingPower\u0018\u0001 \u0001(\u0005\u0012\u0012\n\nflightMode\u0018\u0002 \u0001(\u0005\u0012\u0019\n\u0011batteryNotInPlace\u0018\u0003 \u0001(\u0005\";\n\fUpgradeState\u0012+\n\u0005state\u0018\u0001 \u0001(\u000e2\u001c.autel.protocol.STATE_TYPE_E*9\n\rCLIENT_TYPE_E\u0012\u0013\n\u000fCLIENT_TYPE_GND\u0010��\u0012\u0013\n\u000fCLIENT_TYPE_SKY\u0010\u0001*d\n\rRESULT_TYPE_E\u0012\u0014\n\u0010UPGRADE_COMPLETE\u0010��\u0012\u0013\n\u000fUPGRADE_SUCCESS\u0010\u0001\u0012\u0013\n\u000fUPGRADE_FAILURE\u0010\u0002\u0012\u0013\n\u000fUPGRADE_UNKNOWN\u0010\u0003*\u0094\u0001\n\fSTATE_TYPE_E\u0012\u0016\n\u0012UPGRADE_STATE_IDEL\u0010��\u0012\u001a\n\u0016UPGRADE_STATE_TRANSFER\u0010\u0001\u0012\u001b\n\u0017UPGRADE_STATE_EXECUTING\u0010\u0002\u0012\u0019\n\u0015UPGRADE_STATE_SUCCESS\u0010\u0003\u0012\u0018\n\u0014UPGRADE_STATE_FAILED\u0010\u0004*Ò\u0001\n\u0018UPGRADE_INDICATOR_TYPE_E\u0012\u001a\n\u0016UPGRADE_INDICATOR_EXIT\u0010��\u0012\u001b\n\u0017UPGRADE_INDICATOR_ENTER\u0010\u0001\u0012\u001d\n\u0019UPGRADE_INDICATOR_SUCCESS\u0010\u0002\u0012\u001d\n\u0019UPGRADE_INDICATOR_FAILURE\u0010\u0003\u0012 \n\u001cUPGRADE_INDICATOR_INPROGRESS\u0010\u0004\u0012\u001d\n\u0019UPGRADE_INDICATOR_UNKNOWN\u0010\u0005*ÿ\u0002\n\fERROR_TYPE_E\u0012\u0014\n\u0010UPGRADE_ERR_NONE\u0010��\u0012\u0013\n\u000fUPGRADE_ERR_FLY\u0010\u0001\u0012\u0014\n\u0010UPGRADE_ERR_BUSY\u0010\u0002\u0012\u0013\n\u000fUPGRADE_ERR_MD5\u0010\u0003\u0012\u0015\n\u0011UPGRADE_ERR_EXIST\u0010\u0004\u0012\u0015\n\u0011UPGRADE_ERR_LOBAT\u0010\u0005\u0012\u0015\n\u0011UPGRADE_ERR_MODEL\u0010\u0006\u0012\u0015\n\u0011UPGRADE_ERR_SPACE\u0010\u0007\u0012\u0014\n\u0010UPGRADE_ERR_HEAD\u0010\b\u0012\u0014\n\u0010UPGRADE_ERR_SIGN\u0010\t\u0012\u0014\n\u0010UPGRADE_ERR_SIZE\u0010\n\u0012\u0017\n\u0013UPGRADE_ERR_PACKAGE\u0010\u000b\u0012\u0017\n\u0013UPGRADE_ERR_VERSION\u0010\f\u0012\u0018\n\u0014UPGRADE_ERR_LVERSION\u0010\r\u0012\u0016\n\u0012UPGRADE_ERR_REFUSE\u0010\u000e\u0012\u0017\n\u0013UPGRADE_ERR_SPECIAL\u0010\u000fb\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$CLIENT_TYPE_E.class */
    public enum CLIENT_TYPE_E implements ProtocolMessageEnum {
        CLIENT_TYPE_GND(0),
        CLIENT_TYPE_SKY(1),
        UNRECOGNIZED(-1);

        public static final int CLIENT_TYPE_GND_VALUE = 0;
        public static final int CLIENT_TYPE_SKY_VALUE = 1;
        private static final Internal.EnumLiteMap<CLIENT_TYPE_E> internalValueMap = new Internal.EnumLiteMap<CLIENT_TYPE_E>() { // from class: autel.protocol.UpgradeMessage.CLIENT_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CLIENT_TYPE_E m9907findValueByNumber(int i) {
                return CLIENT_TYPE_E.forNumber(i);
            }
        };
        private static final CLIENT_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static CLIENT_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static CLIENT_TYPE_E forNumber(int i) {
            if (i == 0) {
                return CLIENT_TYPE_GND;
            }
            if (i != 1) {
                return null;
            }
            return CLIENT_TYPE_SKY;
        }

        public static Internal.EnumLiteMap<CLIENT_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) UpgradeMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static CLIENT_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CLIENT_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$ERROR_TYPE_E.class */
    public enum ERROR_TYPE_E implements ProtocolMessageEnum {
        UPGRADE_ERR_NONE(0),
        UPGRADE_ERR_FLY(1),
        UPGRADE_ERR_BUSY(2),
        UPGRADE_ERR_MD5(3),
        UPGRADE_ERR_EXIST(4),
        UPGRADE_ERR_LOBAT(5),
        UPGRADE_ERR_MODEL(6),
        UPGRADE_ERR_SPACE(7),
        UPGRADE_ERR_HEAD(8),
        UPGRADE_ERR_SIGN(9),
        UPGRADE_ERR_SIZE(10),
        UPGRADE_ERR_PACKAGE(11),
        UPGRADE_ERR_VERSION(12),
        UPGRADE_ERR_LVERSION(13),
        UPGRADE_ERR_REFUSE(14),
        UPGRADE_ERR_SPECIAL(15),
        UNRECOGNIZED(-1);

        public static final int UPGRADE_ERR_NONE_VALUE = 0;
        public static final int UPGRADE_ERR_FLY_VALUE = 1;
        public static final int UPGRADE_ERR_BUSY_VALUE = 2;
        public static final int UPGRADE_ERR_MD5_VALUE = 3;
        public static final int UPGRADE_ERR_EXIST_VALUE = 4;
        public static final int UPGRADE_ERR_LOBAT_VALUE = 5;
        public static final int UPGRADE_ERR_MODEL_VALUE = 6;
        public static final int UPGRADE_ERR_SPACE_VALUE = 7;
        public static final int UPGRADE_ERR_HEAD_VALUE = 8;
        public static final int UPGRADE_ERR_SIGN_VALUE = 9;
        public static final int UPGRADE_ERR_SIZE_VALUE = 10;
        public static final int UPGRADE_ERR_PACKAGE_VALUE = 11;
        public static final int UPGRADE_ERR_VERSION_VALUE = 12;
        public static final int UPGRADE_ERR_LVERSION_VALUE = 13;
        public static final int UPGRADE_ERR_REFUSE_VALUE = 14;
        public static final int UPGRADE_ERR_SPECIAL_VALUE = 15;
        private static final Internal.EnumLiteMap<ERROR_TYPE_E> internalValueMap = new Internal.EnumLiteMap<ERROR_TYPE_E>() { // from class: autel.protocol.UpgradeMessage.ERROR_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ERROR_TYPE_E m9909findValueByNumber(int i) {
                return ERROR_TYPE_E.forNumber(i);
            }
        };
        private static final ERROR_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static ERROR_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static ERROR_TYPE_E forNumber(int i) {
            switch (i) {
                case 0:
                    return UPGRADE_ERR_NONE;
                case 1:
                    return UPGRADE_ERR_FLY;
                case 2:
                    return UPGRADE_ERR_BUSY;
                case 3:
                    return UPGRADE_ERR_MD5;
                case 4:
                    return UPGRADE_ERR_EXIST;
                case 5:
                    return UPGRADE_ERR_LOBAT;
                case 6:
                    return UPGRADE_ERR_MODEL;
                case 7:
                    return UPGRADE_ERR_SPACE;
                case 8:
                    return UPGRADE_ERR_HEAD;
                case 9:
                    return UPGRADE_ERR_SIGN;
                case 10:
                    return UPGRADE_ERR_SIZE;
                case 11:
                    return UPGRADE_ERR_PACKAGE;
                case 12:
                    return UPGRADE_ERR_VERSION;
                case 13:
                    return UPGRADE_ERR_LVERSION;
                case 14:
                    return UPGRADE_ERR_REFUSE;
                case 15:
                    return UPGRADE_ERR_SPECIAL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ERROR_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) UpgradeMessage.getDescriptor().getEnumTypes().get(4);
        }

        public static ERROR_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        ERROR_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$RESULT_TYPE_E.class */
    public enum RESULT_TYPE_E implements ProtocolMessageEnum {
        UPGRADE_COMPLETE(0),
        UPGRADE_SUCCESS(1),
        UPGRADE_FAILURE(2),
        UPGRADE_UNKNOWN(3),
        UNRECOGNIZED(-1);

        public static final int UPGRADE_COMPLETE_VALUE = 0;
        public static final int UPGRADE_SUCCESS_VALUE = 1;
        public static final int UPGRADE_FAILURE_VALUE = 2;
        public static final int UPGRADE_UNKNOWN_VALUE = 3;
        private static final Internal.EnumLiteMap<RESULT_TYPE_E> internalValueMap = new Internal.EnumLiteMap<RESULT_TYPE_E>() { // from class: autel.protocol.UpgradeMessage.RESULT_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RESULT_TYPE_E m9911findValueByNumber(int i) {
                return RESULT_TYPE_E.forNumber(i);
            }
        };
        private static final RESULT_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static RESULT_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static RESULT_TYPE_E forNumber(int i) {
            switch (i) {
                case 0:
                    return UPGRADE_COMPLETE;
                case 1:
                    return UPGRADE_SUCCESS;
                case 2:
                    return UPGRADE_FAILURE;
                case 3:
                    return UPGRADE_UNKNOWN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RESULT_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) UpgradeMessage.getDescriptor().getEnumTypes().get(1);
        }

        public static RESULT_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RESULT_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$STATE_TYPE_E.class */
    public enum STATE_TYPE_E implements ProtocolMessageEnum {
        UPGRADE_STATE_IDEL(0),
        UPGRADE_STATE_TRANSFER(1),
        UPGRADE_STATE_EXECUTING(2),
        UPGRADE_STATE_SUCCESS(3),
        UPGRADE_STATE_FAILED(4),
        UNRECOGNIZED(-1);

        public static final int UPGRADE_STATE_IDEL_VALUE = 0;
        public static final int UPGRADE_STATE_TRANSFER_VALUE = 1;
        public static final int UPGRADE_STATE_EXECUTING_VALUE = 2;
        public static final int UPGRADE_STATE_SUCCESS_VALUE = 3;
        public static final int UPGRADE_STATE_FAILED_VALUE = 4;
        private static final Internal.EnumLiteMap<STATE_TYPE_E> internalValueMap = new Internal.EnumLiteMap<STATE_TYPE_E>() { // from class: autel.protocol.UpgradeMessage.STATE_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public STATE_TYPE_E m9913findValueByNumber(int i) {
                return STATE_TYPE_E.forNumber(i);
            }
        };
        private static final STATE_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static STATE_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static STATE_TYPE_E forNumber(int i) {
            switch (i) {
                case 0:
                    return UPGRADE_STATE_IDEL;
                case 1:
                    return UPGRADE_STATE_TRANSFER;
                case 2:
                    return UPGRADE_STATE_EXECUTING;
                case 3:
                    return UPGRADE_STATE_SUCCESS;
                case 4:
                    return UPGRADE_STATE_FAILED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<STATE_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) UpgradeMessage.getDescriptor().getEnumTypes().get(2);
        }

        public static STATE_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        STATE_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UPGRADE_INDICATOR_TYPE_E.class */
    public enum UPGRADE_INDICATOR_TYPE_E implements ProtocolMessageEnum {
        UPGRADE_INDICATOR_EXIT(0),
        UPGRADE_INDICATOR_ENTER(1),
        UPGRADE_INDICATOR_SUCCESS(2),
        UPGRADE_INDICATOR_FAILURE(3),
        UPGRADE_INDICATOR_INPROGRESS(4),
        UPGRADE_INDICATOR_UNKNOWN(5),
        UNRECOGNIZED(-1);

        public static final int UPGRADE_INDICATOR_EXIT_VALUE = 0;
        public static final int UPGRADE_INDICATOR_ENTER_VALUE = 1;
        public static final int UPGRADE_INDICATOR_SUCCESS_VALUE = 2;
        public static final int UPGRADE_INDICATOR_FAILURE_VALUE = 3;
        public static final int UPGRADE_INDICATOR_INPROGRESS_VALUE = 4;
        public static final int UPGRADE_INDICATOR_UNKNOWN_VALUE = 5;
        private static final Internal.EnumLiteMap<UPGRADE_INDICATOR_TYPE_E> internalValueMap = new Internal.EnumLiteMap<UPGRADE_INDICATOR_TYPE_E>() { // from class: autel.protocol.UpgradeMessage.UPGRADE_INDICATOR_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public UPGRADE_INDICATOR_TYPE_E m9915findValueByNumber(int i) {
                return UPGRADE_INDICATOR_TYPE_E.forNumber(i);
            }
        };
        private static final UPGRADE_INDICATOR_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static UPGRADE_INDICATOR_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static UPGRADE_INDICATOR_TYPE_E forNumber(int i) {
            switch (i) {
                case 0:
                    return UPGRADE_INDICATOR_EXIT;
                case 1:
                    return UPGRADE_INDICATOR_ENTER;
                case 2:
                    return UPGRADE_INDICATOR_SUCCESS;
                case 3:
                    return UPGRADE_INDICATOR_FAILURE;
                case 4:
                    return UPGRADE_INDICATOR_INPROGRESS;
                case 5:
                    return UPGRADE_INDICATOR_UNKNOWN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<UPGRADE_INDICATOR_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) UpgradeMessage.getDescriptor().getEnumTypes().get(3);
        }

        public static UPGRADE_INDICATOR_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        UPGRADE_INDICATOR_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeBroadcastMessage.class */
    public static final class UpgradeBroadcastMessage extends GeneratedMessageV3 implements UpgradeBroadcastMessageOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMPONENTTYPE_FIELD_NUMBER = 1;
        public static final int COMPONENTID_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 3;
        public static final int RESULT_FIELD_NUMBER = 4;
        private static final UpgradeBroadcastMessage DEFAULT_INSTANCE = new UpgradeBroadcastMessage();
        private static final Parser<UpgradeBroadcastMessage> PARSER = new AbstractParser<UpgradeBroadcastMessage>() { // from class: autel.protocol.UpgradeMessage.UpgradeBroadcastMessage.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeBroadcastMessage m9924parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeBroadcastMessage(codedInputStream, extensionRegistryLite);
            }
        };
        private int componentType_;
        private int componentID_;
        private int type_;
        private int result_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeBroadcastMessage$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeBroadcastMessageOrBuilder {
            private int componentType_;
            private int componentID_;
            private int type_;
            private int result_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeBroadcastMessage_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeBroadcastMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeBroadcastMessage.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9957clear() {
                super.clear();
                this.componentType_ = 0;
                this.componentID_ = 0;
                this.type_ = 0;
                this.result_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeBroadcastMessage_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeBroadcastMessage m9959getDefaultInstanceForType() {
                return UpgradeBroadcastMessage.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeBroadcastMessage m9956build() throws UninitializedMessageException {
                UpgradeBroadcastMessage upgradeBroadcastMessageM9955buildPartial = m9955buildPartial();
                if (upgradeBroadcastMessageM9955buildPartial.isInitialized()) {
                    return upgradeBroadcastMessageM9955buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeBroadcastMessageM9955buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeBroadcastMessage m9955buildPartial() {
                UpgradeBroadcastMessage upgradeBroadcastMessage = new UpgradeBroadcastMessage(this);
                upgradeBroadcastMessage.componentType_ = this.componentType_;
                upgradeBroadcastMessage.componentID_ = this.componentID_;
                upgradeBroadcastMessage.type_ = this.type_;
                upgradeBroadcastMessage.result_ = this.result_;
                onBuilt();
                return upgradeBroadcastMessage;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9962clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9946setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9945clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9944clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9943setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9942addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9951mergeFrom(Message message) {
                if (message instanceof UpgradeBroadcastMessage) {
                    return mergeFrom((UpgradeBroadcastMessage) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeBroadcastMessage upgradeBroadcastMessage) {
                if (upgradeBroadcastMessage == UpgradeBroadcastMessage.getDefaultInstance()) {
                    return this;
                }
                if (upgradeBroadcastMessage.getComponentType() != 0) {
                    setComponentType(upgradeBroadcastMessage.getComponentType());
                }
                if (upgradeBroadcastMessage.getComponentID() != 0) {
                    setComponentID(upgradeBroadcastMessage.getComponentID());
                }
                if (upgradeBroadcastMessage.getType() != 0) {
                    setType(upgradeBroadcastMessage.getType());
                }
                if (upgradeBroadcastMessage.getResult() != 0) {
                    setResult(upgradeBroadcastMessage.getResult());
                }
                m9940mergeUnknownFields(((GeneratedMessageV3) upgradeBroadcastMessage).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9960mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeBroadcastMessage upgradeBroadcastMessage = null;
                try {
                    try {
                        upgradeBroadcastMessage = (UpgradeBroadcastMessage) UpgradeBroadcastMessage.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeBroadcastMessage.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeBroadcastMessage) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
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

            @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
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

            @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
            public int getType() {
                return this.type_;
            }

            public Builder setType(int i) {
                this.type_ = i;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
            public int getResult() {
                return this.result_;
            }

            public Builder setResult(int i) {
                this.result_ = i;
                onChanged();
                return this;
            }

            public Builder clearResult() {
                this.result_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9941setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9940mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeBroadcastMessage(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeBroadcastMessage() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeBroadcastMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.componentType_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.componentID_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.type_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.result_ = codedInputStream.readInt32();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeBroadcastMessage_descriptor;
        }

        public static UpgradeBroadcastMessage parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeBroadcastMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeBroadcastMessage parseFrom(ByteString byteString) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(byteString);
        }

        public static UpgradeBroadcastMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeBroadcastMessage parseFrom(byte[] bArr) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(bArr);
        }

        public static UpgradeBroadcastMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeBroadcastMessage) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeBroadcastMessage parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeBroadcastMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeBroadcastMessage parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeBroadcastMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeBroadcastMessage parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeBroadcastMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9920toBuilder();
        }

        public static Builder newBuilder(UpgradeBroadcastMessage upgradeBroadcastMessage) {
            return DEFAULT_INSTANCE.m9920toBuilder().mergeFrom(upgradeBroadcastMessage);
        }

        public static UpgradeBroadcastMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeBroadcastMessage> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeBroadcastMessage();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeBroadcastMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeBroadcastMessage.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
        public int getComponentType() {
            return this.componentType_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
        public int getComponentID() {
            return this.componentID_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeBroadcastMessageOrBuilder
        public int getResult() {
            return this.result_;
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
            int i = this.componentType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.componentID_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.type_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.result_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.componentType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.componentID_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.type_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.result_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeBroadcastMessage)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeBroadcastMessage upgradeBroadcastMessage = (UpgradeBroadcastMessage) obj;
            return getComponentType() == upgradeBroadcastMessage.getComponentType() && getComponentID() == upgradeBroadcastMessage.getComponentID() && getType() == upgradeBroadcastMessage.getType() && getResult() == upgradeBroadcastMessage.getResult() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeBroadcastMessage).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getResult() + ((((getType() + ((((getComponentID() + ((((getComponentType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9921newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9920toBuilder() {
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
        public Builder m9917newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeBroadcastMessage> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeBroadcastMessage m9923getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeBroadcastMessageOrBuilder.class */
    public interface UpgradeBroadcastMessageOrBuilder extends MessageOrBuilder {
        int getComponentType();

        int getComponentID();

        int getType();

        int getResult();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeCheck.class */
    public static final class UpgradeCheck extends GeneratedMessageV3 implements UpgradeCheckOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MD5_FIELD_NUMBER = 1;
        public static final int FILENAME_FIELD_NUMBER = 2;
        private static final UpgradeCheck DEFAULT_INSTANCE = new UpgradeCheck();
        private static final Parser<UpgradeCheck> PARSER = new AbstractParser<UpgradeCheck>() { // from class: autel.protocol.UpgradeMessage.UpgradeCheck.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeCheck m9971parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeCheck(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object mD5_;
        private volatile Object filename_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeCheck$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeCheckOrBuilder {
            private Object mD5_;
            private Object filename_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeCheck_descriptor;
            }

            private Builder() {
                this.mD5_ = "";
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.mD5_ = "";
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeCheck_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeCheck.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10004clear() {
                super.clear();
                this.mD5_ = "";
                this.filename_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeCheck_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeCheck m10006getDefaultInstanceForType() {
                return UpgradeCheck.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeCheck m10003build() throws UninitializedMessageException {
                UpgradeCheck upgradeCheckM10002buildPartial = m10002buildPartial();
                if (upgradeCheckM10002buildPartial.isInitialized()) {
                    return upgradeCheckM10002buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeCheckM10002buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeCheck m10002buildPartial() {
                UpgradeCheck upgradeCheck = new UpgradeCheck(this);
                upgradeCheck.mD5_ = this.mD5_;
                upgradeCheck.filename_ = this.filename_;
                onBuilt();
                return upgradeCheck;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10009clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9993setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9992clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9991clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9990setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9989addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9998mergeFrom(Message message) {
                if (message instanceof UpgradeCheck) {
                    return mergeFrom((UpgradeCheck) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeCheck upgradeCheck) {
                if (upgradeCheck == UpgradeCheck.getDefaultInstance()) {
                    return this;
                }
                if (!upgradeCheck.getMD5().isEmpty()) {
                    this.mD5_ = upgradeCheck.mD5_;
                    onChanged();
                }
                if (!upgradeCheck.getFilename().isEmpty()) {
                    this.filename_ = upgradeCheck.filename_;
                    onChanged();
                }
                m9987mergeUnknownFields(((GeneratedMessageV3) upgradeCheck).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10007mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeCheck upgradeCheck = null;
                try {
                    try {
                        upgradeCheck = (UpgradeCheck) UpgradeCheck.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeCheck.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeCheck) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
            public String getMD5() {
                Object obj = this.mD5_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.mD5_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
            public ByteString getMD5Bytes() {
                Object obj = this.mD5_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mD5_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setMD5(String str) {
                str.getClass();
                this.mD5_ = str;
                onChanged();
                return this;
            }

            public Builder clearMD5() {
                this.mD5_ = UpgradeCheck.getDefaultInstance().getMD5();
                onChanged();
                return this;
            }

            public Builder setMD5Bytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.mD5_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
            public String getFilename() {
                Object obj = this.filename_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.filename_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
            public ByteString getFilenameBytes() {
                Object obj = this.filename_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.filename_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFilename(String str) {
                str.getClass();
                this.filename_ = str;
                onChanged();
                return this;
            }

            public Builder clearFilename() {
                this.filename_ = UpgradeCheck.getDefaultInstance().getFilename();
                onChanged();
                return this;
            }

            public Builder setFilenameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.filename_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9988setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9987mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeCheck(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeCheck() {
            this.memoizedIsInitialized = (byte) -1;
            this.mD5_ = "";
            this.filename_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeCheck(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (tag == 10) {
                                    this.mD5_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 18) {
                                    this.filename_ = codedInputStream.readStringRequireUtf8();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeCheck_descriptor;
        }

        public static UpgradeCheck parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeCheck) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeCheck parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeCheck) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeCheck parseFrom(ByteString byteString) {
            return (UpgradeCheck) PARSER.parseFrom(byteString);
        }

        public static UpgradeCheck parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeCheck) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeCheck parseFrom(byte[] bArr) {
            return (UpgradeCheck) PARSER.parseFrom(bArr);
        }

        public static UpgradeCheck parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeCheck) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeCheck parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeCheck parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeCheck parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeCheck parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeCheck parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeCheck parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9967toBuilder();
        }

        public static Builder newBuilder(UpgradeCheck upgradeCheck) {
            return DEFAULT_INSTANCE.m9967toBuilder().mergeFrom(upgradeCheck);
        }

        public static UpgradeCheck getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeCheck> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeCheck();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeCheck_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeCheck.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
        public String getMD5() {
            Object obj = this.mD5_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mD5_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
        public ByteString getMD5Bytes() {
            Object obj = this.mD5_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.mD5_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
        public String getFilename() {
            Object obj = this.filename_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.filename_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeCheckOrBuilder
        public ByteString getFilenameBytes() {
            Object obj = this.filename_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.filename_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.mD5_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.mD5_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.filename_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.mD5_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.mD5_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.filename_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeCheck)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeCheck upgradeCheck = (UpgradeCheck) obj;
            return getMD5().equals(upgradeCheck.getMD5()) && getFilename().equals(upgradeCheck.getFilename()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeCheck).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFilename().hashCode() + ((((getMD5().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9968newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9967toBuilder() {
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
        public Builder m9964newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeCheck> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeCheck m9970getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeCheckOrBuilder.class */
    public interface UpgradeCheckOrBuilder extends MessageOrBuilder {
        String getMD5();

        ByteString getMD5Bytes();

        String getFilename();

        ByteString getFilenameBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeConditionalInformation.class */
    public static final class UpgradeConditionalInformation extends GeneratedMessageV3 implements UpgradeConditionalInformationOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int BATTERYREMAININGPOWER_FIELD_NUMBER = 1;
        public static final int FLIGHTMODE_FIELD_NUMBER = 2;
        public static final int BATTERYNOTINPLACE_FIELD_NUMBER = 3;
        private static final UpgradeConditionalInformation DEFAULT_INSTANCE = new UpgradeConditionalInformation();
        private static final Parser<UpgradeConditionalInformation> PARSER = new AbstractParser<UpgradeConditionalInformation>() { // from class: autel.protocol.UpgradeMessage.UpgradeConditionalInformation.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeConditionalInformation m10018parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeConditionalInformation(codedInputStream, extensionRegistryLite);
            }
        };
        private int batteryRemainingPower_;
        private int flightMode_;
        private int batteryNotInPlace_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeConditionalInformation$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeConditionalInformationOrBuilder {
            private int batteryRemainingPower_;
            private int flightMode_;
            private int batteryNotInPlace_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeConditionalInformation_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeConditionalInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeConditionalInformation.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10051clear() {
                super.clear();
                this.batteryRemainingPower_ = 0;
                this.flightMode_ = 0;
                this.batteryNotInPlace_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeConditionalInformation_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeConditionalInformation m10053getDefaultInstanceForType() {
                return UpgradeConditionalInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeConditionalInformation m10050build() throws UninitializedMessageException {
                UpgradeConditionalInformation upgradeConditionalInformationM10049buildPartial = m10049buildPartial();
                if (upgradeConditionalInformationM10049buildPartial.isInitialized()) {
                    return upgradeConditionalInformationM10049buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeConditionalInformationM10049buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeConditionalInformation m10049buildPartial() {
                UpgradeConditionalInformation upgradeConditionalInformation = new UpgradeConditionalInformation(this);
                upgradeConditionalInformation.batteryRemainingPower_ = this.batteryRemainingPower_;
                upgradeConditionalInformation.flightMode_ = this.flightMode_;
                upgradeConditionalInformation.batteryNotInPlace_ = this.batteryNotInPlace_;
                onBuilt();
                return upgradeConditionalInformation;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10056clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10040setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10039clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10038clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10037setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10036addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10045mergeFrom(Message message) {
                if (message instanceof UpgradeConditionalInformation) {
                    return mergeFrom((UpgradeConditionalInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeConditionalInformation upgradeConditionalInformation) {
                if (upgradeConditionalInformation == UpgradeConditionalInformation.getDefaultInstance()) {
                    return this;
                }
                if (upgradeConditionalInformation.getBatteryRemainingPower() != 0) {
                    setBatteryRemainingPower(upgradeConditionalInformation.getBatteryRemainingPower());
                }
                if (upgradeConditionalInformation.getFlightMode() != 0) {
                    setFlightMode(upgradeConditionalInformation.getFlightMode());
                }
                if (upgradeConditionalInformation.getBatteryNotInPlace() != 0) {
                    setBatteryNotInPlace(upgradeConditionalInformation.getBatteryNotInPlace());
                }
                m10034mergeUnknownFields(((GeneratedMessageV3) upgradeConditionalInformation).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10054mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeConditionalInformation upgradeConditionalInformation = null;
                try {
                    try {
                        upgradeConditionalInformation = (UpgradeConditionalInformation) UpgradeConditionalInformation.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeConditionalInformation.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeConditionalInformation) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
            public int getBatteryRemainingPower() {
                return this.batteryRemainingPower_;
            }

            public Builder setBatteryRemainingPower(int i) {
                this.batteryRemainingPower_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatteryRemainingPower() {
                this.batteryRemainingPower_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
            public int getFlightMode() {
                return this.flightMode_;
            }

            public Builder setFlightMode(int i) {
                this.flightMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearFlightMode() {
                this.flightMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
            public int getBatteryNotInPlace() {
                return this.batteryNotInPlace_;
            }

            public Builder setBatteryNotInPlace(int i) {
                this.batteryNotInPlace_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatteryNotInPlace() {
                this.batteryNotInPlace_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10035setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10034mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeConditionalInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeConditionalInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeConditionalInformation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.batteryRemainingPower_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.flightMode_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.batteryNotInPlace_ = codedInputStream.readInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeConditionalInformation_descriptor;
        }

        public static UpgradeConditionalInformation parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeConditionalInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeConditionalInformation parseFrom(ByteString byteString) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(byteString);
        }

        public static UpgradeConditionalInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeConditionalInformation parseFrom(byte[] bArr) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(bArr);
        }

        public static UpgradeConditionalInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeConditionalInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeConditionalInformation parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeConditionalInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeConditionalInformation parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeConditionalInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeConditionalInformation parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeConditionalInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10014toBuilder();
        }

        public static Builder newBuilder(UpgradeConditionalInformation upgradeConditionalInformation) {
            return DEFAULT_INSTANCE.m10014toBuilder().mergeFrom(upgradeConditionalInformation);
        }

        public static UpgradeConditionalInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeConditionalInformation> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeConditionalInformation();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeConditionalInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeConditionalInformation.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
        public int getBatteryRemainingPower() {
            return this.batteryRemainingPower_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
        public int getFlightMode() {
            return this.flightMode_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeConditionalInformationOrBuilder
        public int getBatteryNotInPlace() {
            return this.batteryNotInPlace_;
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
            int i = this.batteryRemainingPower_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.flightMode_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.batteryNotInPlace_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.batteryRemainingPower_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.flightMode_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.batteryNotInPlace_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeConditionalInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeConditionalInformation upgradeConditionalInformation = (UpgradeConditionalInformation) obj;
            return getBatteryRemainingPower() == upgradeConditionalInformation.getBatteryRemainingPower() && getFlightMode() == upgradeConditionalInformation.getFlightMode() && getBatteryNotInPlace() == upgradeConditionalInformation.getBatteryNotInPlace() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeConditionalInformation).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getBatteryNotInPlace() + ((((getFlightMode() + ((((getBatteryRemainingPower() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10015newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10014toBuilder() {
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
        public Builder m10011newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeConditionalInformation> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeConditionalInformation m10017getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeConditionalInformationOrBuilder.class */
    public interface UpgradeConditionalInformationOrBuilder extends MessageOrBuilder {
        int getBatteryRemainingPower();

        int getFlightMode();

        int getBatteryNotInPlace();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeEnter.class */
    public static final class UpgradeEnter extends GeneratedMessageV3 implements UpgradeEnterOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int CLIENTTYPE_FIELD_NUMBER = 1;
        private static final UpgradeEnter DEFAULT_INSTANCE = new UpgradeEnter();
        private static final Parser<UpgradeEnter> PARSER = new AbstractParser<UpgradeEnter>() { // from class: autel.protocol.UpgradeMessage.UpgradeEnter.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeEnter m10065parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeEnter(codedInputStream, extensionRegistryLite);
            }
        };
        private int clientType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeEnter$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeEnterOrBuilder {
            private int clientType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeEnter_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeEnter_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeEnter.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10098clear() {
                super.clear();
                this.clientType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeEnter_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeEnter m10100getDefaultInstanceForType() {
                return UpgradeEnter.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeEnter m10097build() throws UninitializedMessageException {
                UpgradeEnter upgradeEnterM10096buildPartial = m10096buildPartial();
                if (upgradeEnterM10096buildPartial.isInitialized()) {
                    return upgradeEnterM10096buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeEnterM10096buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeEnter m10096buildPartial() {
                UpgradeEnter upgradeEnter = new UpgradeEnter(this);
                upgradeEnter.clientType_ = this.clientType_;
                onBuilt();
                return upgradeEnter;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10103clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10087setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10086clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10085clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10084setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10083addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10092mergeFrom(Message message) {
                if (message instanceof UpgradeEnter) {
                    return mergeFrom((UpgradeEnter) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeEnter upgradeEnter) {
                if (upgradeEnter == UpgradeEnter.getDefaultInstance()) {
                    return this;
                }
                if (upgradeEnter.getClientType() != 0) {
                    setClientType(upgradeEnter.getClientType());
                }
                m10081mergeUnknownFields(((GeneratedMessageV3) upgradeEnter).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10101mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeEnter upgradeEnter = null;
                try {
                    try {
                        upgradeEnter = (UpgradeEnter) UpgradeEnter.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeEnter.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeEnter) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeEnterOrBuilder
            public int getClientType() {
                return this.clientType_;
            }

            public Builder setClientType(int i) {
                this.clientType_ = i;
                onChanged();
                return this;
            }

            public Builder clearClientType() {
                this.clientType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10082setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10081mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeEnter(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeEnter() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeEnter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.clientType_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeEnter_descriptor;
        }

        public static UpgradeEnter parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeEnter) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeEnter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeEnter) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeEnter parseFrom(ByteString byteString) {
            return (UpgradeEnter) PARSER.parseFrom(byteString);
        }

        public static UpgradeEnter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeEnter) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeEnter parseFrom(byte[] bArr) {
            return (UpgradeEnter) PARSER.parseFrom(bArr);
        }

        public static UpgradeEnter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeEnter) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeEnter parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeEnter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeEnter parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeEnter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeEnter parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeEnter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10061toBuilder();
        }

        public static Builder newBuilder(UpgradeEnter upgradeEnter) {
            return DEFAULT_INSTANCE.m10061toBuilder().mergeFrom(upgradeEnter);
        }

        public static UpgradeEnter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeEnter> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeEnter();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeEnter_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeEnter.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeEnterOrBuilder
        public int getClientType() {
            return this.clientType_;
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
            int i = this.clientType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.clientType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeEnter)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeEnter upgradeEnter = (UpgradeEnter) obj;
            return getClientType() == upgradeEnter.getClientType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeEnter).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getClientType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10062newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10061toBuilder() {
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
        public Builder m10058newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeEnter> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeEnter m10064getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeEnterOrBuilder.class */
    public interface UpgradeEnterOrBuilder extends MessageOrBuilder {
        int getClientType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteReq.class */
    public static final class UpgradeExecuteReq extends GeneratedMessageV3 implements UpgradeExecuteReqOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int FORCE_FIELD_NUMBER = 1;
        public static final int FILENAME_FIELD_NUMBER = 2;
        private static final UpgradeExecuteReq DEFAULT_INSTANCE = new UpgradeExecuteReq();
        private static final Parser<UpgradeExecuteReq> PARSER = new AbstractParser<UpgradeExecuteReq>() { // from class: autel.protocol.UpgradeMessage.UpgradeExecuteReq.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeExecuteReq m10112parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeExecuteReq(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean force_;
        private volatile Object filename_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteReq$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeExecuteReqOrBuilder {
            private boolean force_;
            private Object filename_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteReq_descriptor;
            }

            private Builder() {
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeExecuteReq.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10145clear() {
                super.clear();
                this.force_ = false;
                this.filename_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteReq_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteReq m10147getDefaultInstanceForType() {
                return UpgradeExecuteReq.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteReq m10144build() throws UninitializedMessageException {
                UpgradeExecuteReq upgradeExecuteReqM10143buildPartial = m10143buildPartial();
                if (upgradeExecuteReqM10143buildPartial.isInitialized()) {
                    return upgradeExecuteReqM10143buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeExecuteReqM10143buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteReq m10143buildPartial() {
                UpgradeExecuteReq upgradeExecuteReq = new UpgradeExecuteReq(this);
                upgradeExecuteReq.force_ = this.force_;
                upgradeExecuteReq.filename_ = this.filename_;
                onBuilt();
                return upgradeExecuteReq;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10150clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10134setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10133clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10132clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10131setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10130addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10139mergeFrom(Message message) {
                if (message instanceof UpgradeExecuteReq) {
                    return mergeFrom((UpgradeExecuteReq) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeExecuteReq upgradeExecuteReq) {
                if (upgradeExecuteReq == UpgradeExecuteReq.getDefaultInstance()) {
                    return this;
                }
                if (upgradeExecuteReq.getForce()) {
                    setForce(upgradeExecuteReq.getForce());
                }
                if (!upgradeExecuteReq.getFilename().isEmpty()) {
                    this.filename_ = upgradeExecuteReq.filename_;
                    onChanged();
                }
                m10128mergeUnknownFields(((GeneratedMessageV3) upgradeExecuteReq).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10148mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeExecuteReq upgradeExecuteReq = null;
                try {
                    try {
                        upgradeExecuteReq = (UpgradeExecuteReq) UpgradeExecuteReq.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeExecuteReq.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeExecuteReq) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
            public boolean getForce() {
                return this.force_;
            }

            public Builder setForce(boolean z) {
                this.force_ = z;
                onChanged();
                return this;
            }

            public Builder clearForce() {
                this.force_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
            public String getFilename() {
                Object obj = this.filename_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.filename_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
            public ByteString getFilenameBytes() {
                Object obj = this.filename_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.filename_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFilename(String str) {
                str.getClass();
                this.filename_ = str;
                onChanged();
                return this;
            }

            public Builder clearFilename() {
                this.filename_ = UpgradeExecuteReq.getDefaultInstance().getFilename();
                onChanged();
                return this;
            }

            public Builder setFilenameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.filename_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10129setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10128mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeExecuteReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeExecuteReq() {
            this.memoizedIsInitialized = (byte) -1;
            this.filename_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeExecuteReq(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.force_ = codedInputStream.readBool();
                                } else if (tag == 18) {
                                    this.filename_ = codedInputStream.readStringRequireUtf8();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteReq_descriptor;
        }

        public static UpgradeExecuteReq parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeExecuteReq) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeExecuteReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteReq) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeExecuteReq parseFrom(ByteString byteString) {
            return (UpgradeExecuteReq) PARSER.parseFrom(byteString);
        }

        public static UpgradeExecuteReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteReq) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeExecuteReq parseFrom(byte[] bArr) {
            return (UpgradeExecuteReq) PARSER.parseFrom(bArr);
        }

        public static UpgradeExecuteReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteReq) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeExecuteReq parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeExecuteReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeExecuteReq parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeExecuteReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeExecuteReq parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeExecuteReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10108toBuilder();
        }

        public static Builder newBuilder(UpgradeExecuteReq upgradeExecuteReq) {
            return DEFAULT_INSTANCE.m10108toBuilder().mergeFrom(upgradeExecuteReq);
        }

        public static UpgradeExecuteReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeExecuteReq> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeExecuteReq();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeExecuteReq.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
        public boolean getForce() {
            return this.force_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
        public String getFilename() {
            Object obj = this.filename_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.filename_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeExecuteReqOrBuilder
        public ByteString getFilenameBytes() {
            Object obj = this.filename_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.filename_ = byteStringCopyFromUtf8;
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
            boolean z = this.force_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.filename_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            boolean z = this.force_;
            if (z) {
                iComputeStringSize = CodedOutputStream.computeBoolSize(1, z) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.filename_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeExecuteReq)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeExecuteReq upgradeExecuteReq = (UpgradeExecuteReq) obj;
            return getForce() == upgradeExecuteReq.getForce() && getFilename().equals(upgradeExecuteReq.getFilename()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeExecuteReq).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFilename().hashCode() + ((((Internal.hashBoolean(getForce()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10109newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10108toBuilder() {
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
        public Builder m10105newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeExecuteReq> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeExecuteReq m10111getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteReqOrBuilder.class */
    public interface UpgradeExecuteReqOrBuilder extends MessageOrBuilder {
        boolean getForce();

        String getFilename();

        ByteString getFilenameBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteRsp.class */
    public static final class UpgradeExecuteRsp extends GeneratedMessageV3 implements UpgradeExecuteRspOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DURATION_FIELD_NUMBER = 1;
        private static final UpgradeExecuteRsp DEFAULT_INSTANCE = new UpgradeExecuteRsp();
        private static final Parser<UpgradeExecuteRsp> PARSER = new AbstractParser<UpgradeExecuteRsp>() { // from class: autel.protocol.UpgradeMessage.UpgradeExecuteRsp.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeExecuteRsp m10159parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeExecuteRsp(codedInputStream, extensionRegistryLite);
            }
        };
        private int duration_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteRsp$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeExecuteRspOrBuilder {
            private int duration_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteRsp_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeExecuteRsp.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10192clear() {
                super.clear();
                this.duration_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteRsp_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteRsp m10194getDefaultInstanceForType() {
                return UpgradeExecuteRsp.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteRsp m10191build() throws UninitializedMessageException {
                UpgradeExecuteRsp upgradeExecuteRspM10190buildPartial = m10190buildPartial();
                if (upgradeExecuteRspM10190buildPartial.isInitialized()) {
                    return upgradeExecuteRspM10190buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeExecuteRspM10190buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeExecuteRsp m10190buildPartial() {
                UpgradeExecuteRsp upgradeExecuteRsp = new UpgradeExecuteRsp(this);
                upgradeExecuteRsp.duration_ = this.duration_;
                onBuilt();
                return upgradeExecuteRsp;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10197clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10181setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10180clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10179clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10178setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10177addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10186mergeFrom(Message message) {
                if (message instanceof UpgradeExecuteRsp) {
                    return mergeFrom((UpgradeExecuteRsp) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeExecuteRsp upgradeExecuteRsp) {
                if (upgradeExecuteRsp == UpgradeExecuteRsp.getDefaultInstance()) {
                    return this;
                }
                if (upgradeExecuteRsp.getDuration() != 0) {
                    setDuration(upgradeExecuteRsp.getDuration());
                }
                m10175mergeUnknownFields(((GeneratedMessageV3) upgradeExecuteRsp).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10195mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeExecuteRsp upgradeExecuteRsp = null;
                try {
                    try {
                        upgradeExecuteRsp = (UpgradeExecuteRsp) UpgradeExecuteRsp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeExecuteRsp.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeExecuteRsp) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeExecuteRspOrBuilder
            public int getDuration() {
                return this.duration_;
            }

            public Builder setDuration(int i) {
                this.duration_ = i;
                onChanged();
                return this;
            }

            public Builder clearDuration() {
                this.duration_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10176setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10175mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeExecuteRsp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeExecuteRsp() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeExecuteRsp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.duration_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteRsp_descriptor;
        }

        public static UpgradeExecuteRsp parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeExecuteRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeExecuteRsp parseFrom(ByteString byteString) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(byteString);
        }

        public static UpgradeExecuteRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeExecuteRsp parseFrom(byte[] bArr) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(bArr);
        }

        public static UpgradeExecuteRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeExecuteRsp) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeExecuteRsp parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeExecuteRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeExecuteRsp parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeExecuteRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeExecuteRsp parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeExecuteRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10155toBuilder();
        }

        public static Builder newBuilder(UpgradeExecuteRsp upgradeExecuteRsp) {
            return DEFAULT_INSTANCE.m10155toBuilder().mergeFrom(upgradeExecuteRsp);
        }

        public static UpgradeExecuteRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeExecuteRsp> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeExecuteRsp();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeExecuteRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeExecuteRsp.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeExecuteRspOrBuilder
        public int getDuration() {
            return this.duration_;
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
            int i = this.duration_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.duration_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeExecuteRsp)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeExecuteRsp upgradeExecuteRsp = (UpgradeExecuteRsp) obj;
            return getDuration() == upgradeExecuteRsp.getDuration() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeExecuteRsp).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDuration() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10156newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10155toBuilder() {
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
        public Builder m10152newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeExecuteRsp> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeExecuteRsp m10158getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeExecuteRspOrBuilder.class */
    public interface UpgradeExecuteRspOrBuilder extends MessageOrBuilder {
        int getDuration();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineReq.class */
    public static final class UpgradeModuleOnlineReq extends GeneratedMessageV3 implements UpgradeModuleOnlineReqOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODEL_FIELD_NUMBER = 1;
        private static final UpgradeModuleOnlineReq DEFAULT_INSTANCE = new UpgradeModuleOnlineReq();
        private static final Parser<UpgradeModuleOnlineReq> PARSER = new AbstractParser<UpgradeModuleOnlineReq>() { // from class: autel.protocol.UpgradeMessage.UpgradeModuleOnlineReq.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineReq m10206parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeModuleOnlineReq(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object model_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineReq$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeModuleOnlineReqOrBuilder {
            private Object model_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineReq_descriptor;
            }

            private Builder() {
                this.model_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.model_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleOnlineReq.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10239clear() {
                super.clear();
                this.model_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineReq_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineReq m10241getDefaultInstanceForType() {
                return UpgradeModuleOnlineReq.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineReq m10238build() throws UninitializedMessageException {
                UpgradeModuleOnlineReq upgradeModuleOnlineReqM10237buildPartial = m10237buildPartial();
                if (upgradeModuleOnlineReqM10237buildPartial.isInitialized()) {
                    return upgradeModuleOnlineReqM10237buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeModuleOnlineReqM10237buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineReq m10237buildPartial() {
                UpgradeModuleOnlineReq upgradeModuleOnlineReq = new UpgradeModuleOnlineReq(this);
                upgradeModuleOnlineReq.model_ = this.model_;
                onBuilt();
                return upgradeModuleOnlineReq;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10244clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10228setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10227clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10226clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10225setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10224addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10233mergeFrom(Message message) {
                if (message instanceof UpgradeModuleOnlineReq) {
                    return mergeFrom((UpgradeModuleOnlineReq) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeModuleOnlineReq upgradeModuleOnlineReq) {
                if (upgradeModuleOnlineReq == UpgradeModuleOnlineReq.getDefaultInstance()) {
                    return this;
                }
                if (!upgradeModuleOnlineReq.getModel().isEmpty()) {
                    this.model_ = upgradeModuleOnlineReq.model_;
                    onChanged();
                }
                m10222mergeUnknownFields(((GeneratedMessageV3) upgradeModuleOnlineReq).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10242mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeModuleOnlineReq upgradeModuleOnlineReq = null;
                try {
                    try {
                        upgradeModuleOnlineReq = (UpgradeModuleOnlineReq) UpgradeModuleOnlineReq.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeModuleOnlineReq.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeModuleOnlineReq) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineReqOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.model_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineReqOrBuilder
            public ByteString getModelBytes() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                onChanged();
                return this;
            }

            public Builder clearModel() {
                this.model_ = UpgradeModuleOnlineReq.getDefaultInstance().getModel();
                onChanged();
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.model_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10223setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10222mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeModuleOnlineReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeModuleOnlineReq() {
            this.memoizedIsInitialized = (byte) -1;
            this.model_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeModuleOnlineReq(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (tag == 10) {
                                    this.model_ = codedInputStream.readStringRequireUtf8();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineReq_descriptor;
        }

        public static UpgradeModuleOnlineReq parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeModuleOnlineReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineReq parseFrom(ByteString byteString) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(byteString);
        }

        public static UpgradeModuleOnlineReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineReq parseFrom(byte[] bArr) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(bArr);
        }

        public static UpgradeModuleOnlineReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineReq) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineReq parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleOnlineReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineReq parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleOnlineReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineReq parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeModuleOnlineReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10202toBuilder();
        }

        public static Builder newBuilder(UpgradeModuleOnlineReq upgradeModuleOnlineReq) {
            return DEFAULT_INSTANCE.m10202toBuilder().mergeFrom(upgradeModuleOnlineReq);
        }

        public static UpgradeModuleOnlineReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeModuleOnlineReq> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeModuleOnlineReq();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleOnlineReq.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineReqOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineReqOrBuilder
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.model_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.model_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.model_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeModuleOnlineReq)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeModuleOnlineReq upgradeModuleOnlineReq = (UpgradeModuleOnlineReq) obj;
            return getModel().equals(upgradeModuleOnlineReq.getModel()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeModuleOnlineReq).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getModel().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10203newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10202toBuilder() {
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
        public Builder m10199newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeModuleOnlineReq> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeModuleOnlineReq m10205getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineReqOrBuilder.class */
    public interface UpgradeModuleOnlineReqOrBuilder extends MessageOrBuilder {
        String getModel();

        ByteString getModelBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineRsp.class */
    public static final class UpgradeModuleOnlineRsp extends GeneratedMessageV3 implements UpgradeModuleOnlineRspOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODEL_FIELD_NUMBER = 1;
        public static final int ONLINE_FIELD_NUMBER = 2;
        public static final int BOOTVER_FIELD_NUMBER = 3;
        public static final int APPVER_FIELD_NUMBER = 4;
        public static final int HARDVER_FIELD_NUMBER = 5;
        private static final UpgradeModuleOnlineRsp DEFAULT_INSTANCE = new UpgradeModuleOnlineRsp();
        private static final Parser<UpgradeModuleOnlineRsp> PARSER = new AbstractParser<UpgradeModuleOnlineRsp>() { // from class: autel.protocol.UpgradeMessage.UpgradeModuleOnlineRsp.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineRsp m10253parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeModuleOnlineRsp(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object model_;
        private boolean online_;
        private volatile Object bootVer_;
        private volatile Object appVer_;
        private volatile Object hardVer_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineRsp$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeModuleOnlineRspOrBuilder {
            private Object model_;
            private boolean online_;
            private Object bootVer_;
            private Object appVer_;
            private Object hardVer_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineRsp_descriptor;
            }

            private Builder() {
                this.model_ = "";
                this.bootVer_ = "";
                this.appVer_ = "";
                this.hardVer_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.model_ = "";
                this.bootVer_ = "";
                this.appVer_ = "";
                this.hardVer_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleOnlineRsp.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10286clear() {
                super.clear();
                this.model_ = "";
                this.online_ = false;
                this.bootVer_ = "";
                this.appVer_ = "";
                this.hardVer_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineRsp_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineRsp m10288getDefaultInstanceForType() {
                return UpgradeModuleOnlineRsp.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineRsp m10285build() throws UninitializedMessageException {
                UpgradeModuleOnlineRsp upgradeModuleOnlineRspM10284buildPartial = m10284buildPartial();
                if (upgradeModuleOnlineRspM10284buildPartial.isInitialized()) {
                    return upgradeModuleOnlineRspM10284buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeModuleOnlineRspM10284buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleOnlineRsp m10284buildPartial() {
                UpgradeModuleOnlineRsp upgradeModuleOnlineRsp = new UpgradeModuleOnlineRsp(this);
                upgradeModuleOnlineRsp.model_ = this.model_;
                upgradeModuleOnlineRsp.online_ = this.online_;
                upgradeModuleOnlineRsp.bootVer_ = this.bootVer_;
                upgradeModuleOnlineRsp.appVer_ = this.appVer_;
                upgradeModuleOnlineRsp.hardVer_ = this.hardVer_;
                onBuilt();
                return upgradeModuleOnlineRsp;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10291clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10275setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10274clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10273clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10272setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10271addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10280mergeFrom(Message message) {
                if (message instanceof UpgradeModuleOnlineRsp) {
                    return mergeFrom((UpgradeModuleOnlineRsp) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeModuleOnlineRsp upgradeModuleOnlineRsp) {
                if (upgradeModuleOnlineRsp == UpgradeModuleOnlineRsp.getDefaultInstance()) {
                    return this;
                }
                if (!upgradeModuleOnlineRsp.getModel().isEmpty()) {
                    this.model_ = upgradeModuleOnlineRsp.model_;
                    onChanged();
                }
                if (upgradeModuleOnlineRsp.getOnline()) {
                    setOnline(upgradeModuleOnlineRsp.getOnline());
                }
                if (!upgradeModuleOnlineRsp.getBootVer().isEmpty()) {
                    this.bootVer_ = upgradeModuleOnlineRsp.bootVer_;
                    onChanged();
                }
                if (!upgradeModuleOnlineRsp.getAppVer().isEmpty()) {
                    this.appVer_ = upgradeModuleOnlineRsp.appVer_;
                    onChanged();
                }
                if (!upgradeModuleOnlineRsp.getHardVer().isEmpty()) {
                    this.hardVer_ = upgradeModuleOnlineRsp.hardVer_;
                    onChanged();
                }
                m10269mergeUnknownFields(((GeneratedMessageV3) upgradeModuleOnlineRsp).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10289mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeModuleOnlineRsp upgradeModuleOnlineRsp = null;
                try {
                    try {
                        upgradeModuleOnlineRsp = (UpgradeModuleOnlineRsp) UpgradeModuleOnlineRsp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeModuleOnlineRsp.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeModuleOnlineRsp) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.model_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public ByteString getModelBytes() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                onChanged();
                return this;
            }

            public Builder clearModel() {
                this.model_ = UpgradeModuleOnlineRsp.getDefaultInstance().getModel();
                onChanged();
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.model_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public boolean getOnline() {
                return this.online_;
            }

            public Builder setOnline(boolean z) {
                this.online_ = z;
                onChanged();
                return this;
            }

            public Builder clearOnline() {
                this.online_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public String getBootVer() {
                Object obj = this.bootVer_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.bootVer_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public ByteString getBootVerBytes() {
                Object obj = this.bootVer_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.bootVer_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBootVer(String str) {
                str.getClass();
                this.bootVer_ = str;
                onChanged();
                return this;
            }

            public Builder clearBootVer() {
                this.bootVer_ = UpgradeModuleOnlineRsp.getDefaultInstance().getBootVer();
                onChanged();
                return this;
            }

            public Builder setBootVerBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.bootVer_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public String getAppVer() {
                Object obj = this.appVer_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.appVer_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public ByteString getAppVerBytes() {
                Object obj = this.appVer_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.appVer_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setAppVer(String str) {
                str.getClass();
                this.appVer_ = str;
                onChanged();
                return this;
            }

            public Builder clearAppVer() {
                this.appVer_ = UpgradeModuleOnlineRsp.getDefaultInstance().getAppVer();
                onChanged();
                return this;
            }

            public Builder setAppVerBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.appVer_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public String getHardVer() {
                Object obj = this.hardVer_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.hardVer_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
            public ByteString getHardVerBytes() {
                Object obj = this.hardVer_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.hardVer_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setHardVer(String str) {
                str.getClass();
                this.hardVer_ = str;
                onChanged();
                return this;
            }

            public Builder clearHardVer() {
                this.hardVer_ = UpgradeModuleOnlineRsp.getDefaultInstance().getHardVer();
                onChanged();
                return this;
            }

            public Builder setHardVerBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.hardVer_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10270setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10269mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeModuleOnlineRsp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeModuleOnlineRsp() {
            this.memoizedIsInitialized = (byte) -1;
            this.model_ = "";
            this.bootVer_ = "";
            this.appVer_ = "";
            this.hardVer_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeModuleOnlineRsp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            if (tag == 10) {
                                this.model_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 16) {
                                this.online_ = codedInputStream.readBool();
                            } else if (tag == 26) {
                                this.bootVer_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 34) {
                                this.appVer_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 42) {
                                this.hardVer_ = codedInputStream.readStringRequireUtf8();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineRsp_descriptor;
        }

        public static UpgradeModuleOnlineRsp parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeModuleOnlineRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineRsp parseFrom(ByteString byteString) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(byteString);
        }

        public static UpgradeModuleOnlineRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineRsp parseFrom(byte[] bArr) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(bArr);
        }

        public static UpgradeModuleOnlineRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleOnlineRsp) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineRsp parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleOnlineRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineRsp parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleOnlineRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleOnlineRsp parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeModuleOnlineRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10249toBuilder();
        }

        public static Builder newBuilder(UpgradeModuleOnlineRsp upgradeModuleOnlineRsp) {
            return DEFAULT_INSTANCE.m10249toBuilder().mergeFrom(upgradeModuleOnlineRsp);
        }

        public static UpgradeModuleOnlineRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeModuleOnlineRsp> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeModuleOnlineRsp();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleOnlineRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleOnlineRsp.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.model_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public boolean getOnline() {
            return this.online_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public String getBootVer() {
            Object obj = this.bootVer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bootVer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public ByteString getBootVerBytes() {
            Object obj = this.bootVer_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bootVer_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public String getAppVer() {
            Object obj = this.appVer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appVer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public ByteString getAppVerBytes() {
            Object obj = this.appVer_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appVer_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public String getHardVer() {
            Object obj = this.hardVer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.hardVer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleOnlineRspOrBuilder
        public ByteString getHardVerBytes() {
            Object obj = this.hardVer_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.hardVer_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.model_);
            }
            boolean z = this.online_;
            if (z) {
                codedOutputStream.writeBool(2, z);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bootVer_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.bootVer_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.appVer_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.appVer_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.hardVer_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.hardVer_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.model_) + 0;
            }
            boolean z = this.online_;
            if (z) {
                iComputeStringSize = CodedOutputStream.computeBoolSize(2, z) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bootVer_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.bootVer_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.appVer_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.appVer_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.hardVer_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.hardVer_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeModuleOnlineRsp)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeModuleOnlineRsp upgradeModuleOnlineRsp = (UpgradeModuleOnlineRsp) obj;
            return getModel().equals(upgradeModuleOnlineRsp.getModel()) && getOnline() == upgradeModuleOnlineRsp.getOnline() && getBootVer().equals(upgradeModuleOnlineRsp.getBootVer()) && getAppVer().equals(upgradeModuleOnlineRsp.getAppVer()) && getHardVer().equals(upgradeModuleOnlineRsp.getHardVer()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeModuleOnlineRsp).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getHardVer().hashCode() + ((((getAppVer().hashCode() + ((((getBootVer().hashCode() + ((((Internal.hashBoolean(getOnline()) + ((((getModel().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10250newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10249toBuilder() {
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
        public Builder m10246newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeModuleOnlineRsp> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeModuleOnlineRsp m10252getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleOnlineRspOrBuilder.class */
    public interface UpgradeModuleOnlineRspOrBuilder extends MessageOrBuilder {
        String getModel();

        ByteString getModelBytes();

        boolean getOnline();

        String getBootVer();

        ByteString getBootVerBytes();

        String getAppVer();

        ByteString getAppVerBytes();

        String getHardVer();

        ByteString getHardVerBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartReq.class */
    public static final class UpgradeModuleStartReq extends GeneratedMessageV3 implements UpgradeModuleStartReqOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODEL_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 2;
        public static final int MD5_FIELD_NUMBER = 3;
        public static final int FILENAME_FIELD_NUMBER = 4;
        private static final UpgradeModuleStartReq DEFAULT_INSTANCE = new UpgradeModuleStartReq();
        private static final Parser<UpgradeModuleStartReq> PARSER = new AbstractParser<UpgradeModuleStartReq>() { // from class: autel.protocol.UpgradeMessage.UpgradeModuleStartReq.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeModuleStartReq m10300parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeModuleStartReq(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object model_;
        private volatile Object version_;
        private volatile Object mD5_;
        private volatile Object filename_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartReq$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeModuleStartReqOrBuilder {
            private Object model_;
            private Object version_;
            private Object mD5_;
            private Object filename_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartReq_descriptor;
            }

            private Builder() {
                this.model_ = "";
                this.version_ = "";
                this.mD5_ = "";
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.model_ = "";
                this.version_ = "";
                this.mD5_ = "";
                this.filename_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleStartReq.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10333clear() {
                super.clear();
                this.model_ = "";
                this.version_ = "";
                this.mD5_ = "";
                this.filename_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartReq_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartReq m10335getDefaultInstanceForType() {
                return UpgradeModuleStartReq.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartReq m10332build() throws UninitializedMessageException {
                UpgradeModuleStartReq upgradeModuleStartReqM10331buildPartial = m10331buildPartial();
                if (upgradeModuleStartReqM10331buildPartial.isInitialized()) {
                    return upgradeModuleStartReqM10331buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeModuleStartReqM10331buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartReq m10331buildPartial() {
                UpgradeModuleStartReq upgradeModuleStartReq = new UpgradeModuleStartReq(this);
                upgradeModuleStartReq.model_ = this.model_;
                upgradeModuleStartReq.version_ = this.version_;
                upgradeModuleStartReq.mD5_ = this.mD5_;
                upgradeModuleStartReq.filename_ = this.filename_;
                onBuilt();
                return upgradeModuleStartReq;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10338clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10322setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10321clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10320clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10319setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10318addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10327mergeFrom(Message message) {
                if (message instanceof UpgradeModuleStartReq) {
                    return mergeFrom((UpgradeModuleStartReq) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeModuleStartReq upgradeModuleStartReq) {
                if (upgradeModuleStartReq == UpgradeModuleStartReq.getDefaultInstance()) {
                    return this;
                }
                if (!upgradeModuleStartReq.getModel().isEmpty()) {
                    this.model_ = upgradeModuleStartReq.model_;
                    onChanged();
                }
                if (!upgradeModuleStartReq.getVersion().isEmpty()) {
                    this.version_ = upgradeModuleStartReq.version_;
                    onChanged();
                }
                if (!upgradeModuleStartReq.getMD5().isEmpty()) {
                    this.mD5_ = upgradeModuleStartReq.mD5_;
                    onChanged();
                }
                if (!upgradeModuleStartReq.getFilename().isEmpty()) {
                    this.filename_ = upgradeModuleStartReq.filename_;
                    onChanged();
                }
                m10316mergeUnknownFields(((GeneratedMessageV3) upgradeModuleStartReq).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10336mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeModuleStartReq upgradeModuleStartReq = null;
                try {
                    try {
                        upgradeModuleStartReq = (UpgradeModuleStartReq) UpgradeModuleStartReq.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeModuleStartReq.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeModuleStartReq) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.model_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public ByteString getModelBytes() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                onChanged();
                return this;
            }

            public Builder clearModel() {
                this.model_ = UpgradeModuleStartReq.getDefaultInstance().getModel();
                onChanged();
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.model_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public String getVersion() {
                Object obj = this.version_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.version_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public ByteString getVersionBytes() {
                Object obj = this.version_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.version_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setVersion(String str) {
                str.getClass();
                this.version_ = str;
                onChanged();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = UpgradeModuleStartReq.getDefaultInstance().getVersion();
                onChanged();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.version_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public String getMD5() {
                Object obj = this.mD5_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.mD5_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public ByteString getMD5Bytes() {
                Object obj = this.mD5_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mD5_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setMD5(String str) {
                str.getClass();
                this.mD5_ = str;
                onChanged();
                return this;
            }

            public Builder clearMD5() {
                this.mD5_ = UpgradeModuleStartReq.getDefaultInstance().getMD5();
                onChanged();
                return this;
            }

            public Builder setMD5Bytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.mD5_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public String getFilename() {
                Object obj = this.filename_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.filename_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
            public ByteString getFilenameBytes() {
                Object obj = this.filename_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.filename_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFilename(String str) {
                str.getClass();
                this.filename_ = str;
                onChanged();
                return this;
            }

            public Builder clearFilename() {
                this.filename_ = UpgradeModuleStartReq.getDefaultInstance().getFilename();
                onChanged();
                return this;
            }

            public Builder setFilenameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.filename_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10317setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10316mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeModuleStartReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeModuleStartReq() {
            this.memoizedIsInitialized = (byte) -1;
            this.model_ = "";
            this.version_ = "";
            this.mD5_ = "";
            this.filename_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeModuleStartReq(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            if (tag == 10) {
                                this.model_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.version_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 26) {
                                this.mD5_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 34) {
                                this.filename_ = codedInputStream.readStringRequireUtf8();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartReq_descriptor;
        }

        public static UpgradeModuleStartReq parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeModuleStartReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeModuleStartReq parseFrom(ByteString byteString) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(byteString);
        }

        public static UpgradeModuleStartReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeModuleStartReq parseFrom(byte[] bArr) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(bArr);
        }

        public static UpgradeModuleStartReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartReq) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeModuleStartReq parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleStartReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleStartReq parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleStartReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleStartReq parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeModuleStartReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10296toBuilder();
        }

        public static Builder newBuilder(UpgradeModuleStartReq upgradeModuleStartReq) {
            return DEFAULT_INSTANCE.m10296toBuilder().mergeFrom(upgradeModuleStartReq);
        }

        public static UpgradeModuleStartReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeModuleStartReq> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeModuleStartReq();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleStartReq.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.model_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public String getVersion() {
            Object obj = this.version_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.version_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public ByteString getVersionBytes() {
            Object obj = this.version_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.version_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public String getMD5() {
            Object obj = this.mD5_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mD5_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public ByteString getMD5Bytes() {
            Object obj = this.mD5_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.mD5_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public String getFilename() {
            Object obj = this.filename_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.filename_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartReqOrBuilder
        public ByteString getFilenameBytes() {
            Object obj = this.filename_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.filename_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.model_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.version_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.version_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.mD5_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.mD5_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.filename_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.model_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.version_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.version_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.mD5_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.mD5_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.filename_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.filename_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeModuleStartReq)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeModuleStartReq upgradeModuleStartReq = (UpgradeModuleStartReq) obj;
            return getModel().equals(upgradeModuleStartReq.getModel()) && getVersion().equals(upgradeModuleStartReq.getVersion()) && getMD5().equals(upgradeModuleStartReq.getMD5()) && getFilename().equals(upgradeModuleStartReq.getFilename()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeModuleStartReq).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFilename().hashCode() + ((((getMD5().hashCode() + ((((getVersion().hashCode() + ((((getModel().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10297newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10296toBuilder() {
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
        public Builder m10293newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeModuleStartReq> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeModuleStartReq m10299getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartReqOrBuilder.class */
    public interface UpgradeModuleStartReqOrBuilder extends MessageOrBuilder {
        String getModel();

        ByteString getModelBytes();

        String getVersion();

        ByteString getVersionBytes();

        String getMD5();

        ByteString getMD5Bytes();

        String getFilename();

        ByteString getFilenameBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartRsp.class */
    public static final class UpgradeModuleStartRsp extends GeneratedMessageV3 implements UpgradeModuleStartRspOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DURATION_FIELD_NUMBER = 1;
        private static final UpgradeModuleStartRsp DEFAULT_INSTANCE = new UpgradeModuleStartRsp();
        private static final Parser<UpgradeModuleStartRsp> PARSER = new AbstractParser<UpgradeModuleStartRsp>() { // from class: autel.protocol.UpgradeMessage.UpgradeModuleStartRsp.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeModuleStartRsp m10347parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeModuleStartRsp(codedInputStream, extensionRegistryLite);
            }
        };
        private int duration_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartRsp$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeModuleStartRspOrBuilder {
            private int duration_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartRsp_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleStartRsp.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10380clear() {
                super.clear();
                this.duration_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartRsp_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartRsp m10382getDefaultInstanceForType() {
                return UpgradeModuleStartRsp.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartRsp m10379build() throws UninitializedMessageException {
                UpgradeModuleStartRsp upgradeModuleStartRspM10378buildPartial = m10378buildPartial();
                if (upgradeModuleStartRspM10378buildPartial.isInitialized()) {
                    return upgradeModuleStartRspM10378buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeModuleStartRspM10378buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleStartRsp m10378buildPartial() {
                UpgradeModuleStartRsp upgradeModuleStartRsp = new UpgradeModuleStartRsp(this);
                upgradeModuleStartRsp.duration_ = this.duration_;
                onBuilt();
                return upgradeModuleStartRsp;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10385clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10369setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10368clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10367clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10366setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10365addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10374mergeFrom(Message message) {
                if (message instanceof UpgradeModuleStartRsp) {
                    return mergeFrom((UpgradeModuleStartRsp) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeModuleStartRsp upgradeModuleStartRsp) {
                if (upgradeModuleStartRsp == UpgradeModuleStartRsp.getDefaultInstance()) {
                    return this;
                }
                if (upgradeModuleStartRsp.getDuration() != 0) {
                    setDuration(upgradeModuleStartRsp.getDuration());
                }
                m10363mergeUnknownFields(((GeneratedMessageV3) upgradeModuleStartRsp).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10383mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeModuleStartRsp upgradeModuleStartRsp = null;
                try {
                    try {
                        upgradeModuleStartRsp = (UpgradeModuleStartRsp) UpgradeModuleStartRsp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeModuleStartRsp.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeModuleStartRsp) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartRspOrBuilder
            public int getDuration() {
                return this.duration_;
            }

            public Builder setDuration(int i) {
                this.duration_ = i;
                onChanged();
                return this;
            }

            public Builder clearDuration() {
                this.duration_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10364setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10363mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeModuleStartRsp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeModuleStartRsp() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeModuleStartRsp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.duration_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartRsp_descriptor;
        }

        public static UpgradeModuleStartRsp parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeModuleStartRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeModuleStartRsp parseFrom(ByteString byteString) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(byteString);
        }

        public static UpgradeModuleStartRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeModuleStartRsp parseFrom(byte[] bArr) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(bArr);
        }

        public static UpgradeModuleStartRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleStartRsp) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeModuleStartRsp parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleStartRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleStartRsp parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleStartRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleStartRsp parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeModuleStartRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10343toBuilder();
        }

        public static Builder newBuilder(UpgradeModuleStartRsp upgradeModuleStartRsp) {
            return DEFAULT_INSTANCE.m10343toBuilder().mergeFrom(upgradeModuleStartRsp);
        }

        public static UpgradeModuleStartRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeModuleStartRsp> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeModuleStartRsp();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleStartRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleStartRsp.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStartRspOrBuilder
        public int getDuration() {
            return this.duration_;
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
            int i = this.duration_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.duration_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeModuleStartRsp)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeModuleStartRsp upgradeModuleStartRsp = (UpgradeModuleStartRsp) obj;
            return getDuration() == upgradeModuleStartRsp.getDuration() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeModuleStartRsp).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDuration() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10344newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10343toBuilder() {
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
        public Builder m10340newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeModuleStartRsp> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeModuleStartRsp m10346getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStartRspOrBuilder.class */
    public interface UpgradeModuleStartRspOrBuilder extends MessageOrBuilder {
        int getDuration();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleState.class */
    public static final class UpgradeModuleState extends GeneratedMessageV3 implements UpgradeModuleStateOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODEL_FIELD_NUMBER = 1;
        public static final int RESULT_FIELD_NUMBER = 2;
        public static final int ERRCODE_FIELD_NUMBER = 3;
        public static final int PROGRESS_FIELD_NUMBER = 4;
        public static final int ERRDESC_FIELD_NUMBER = 5;
        private static final UpgradeModuleState DEFAULT_INSTANCE = new UpgradeModuleState();
        private static final Parser<UpgradeModuleState> PARSER = new AbstractParser<UpgradeModuleState>() { // from class: autel.protocol.UpgradeMessage.UpgradeModuleState.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeModuleState m10394parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeModuleState(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object model_;
        private int result_;
        private int errCode_;
        private int progress_;
        private volatile Object errDesc_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleState$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeModuleStateOrBuilder {
            private Object model_;
            private int result_;
            private int errCode_;
            private int progress_;
            private Object errDesc_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleState_descriptor;
            }

            private Builder() {
                this.model_ = "";
                this.errDesc_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.model_ = "";
                this.errDesc_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleState_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleState.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10427clear() {
                super.clear();
                this.model_ = "";
                this.result_ = 0;
                this.errCode_ = 0;
                this.progress_ = 0;
                this.errDesc_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleState_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleState m10429getDefaultInstanceForType() {
                return UpgradeModuleState.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleState m10426build() throws UninitializedMessageException {
                UpgradeModuleState upgradeModuleStateM10425buildPartial = m10425buildPartial();
                if (upgradeModuleStateM10425buildPartial.isInitialized()) {
                    return upgradeModuleStateM10425buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeModuleStateM10425buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeModuleState m10425buildPartial() {
                UpgradeModuleState upgradeModuleState = new UpgradeModuleState(this);
                upgradeModuleState.model_ = this.model_;
                upgradeModuleState.result_ = this.result_;
                upgradeModuleState.errCode_ = this.errCode_;
                upgradeModuleState.progress_ = this.progress_;
                upgradeModuleState.errDesc_ = this.errDesc_;
                onBuilt();
                return upgradeModuleState;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10432clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10416setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10415clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10414clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10413setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10412addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10421mergeFrom(Message message) {
                if (message instanceof UpgradeModuleState) {
                    return mergeFrom((UpgradeModuleState) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeModuleState upgradeModuleState) {
                if (upgradeModuleState == UpgradeModuleState.getDefaultInstance()) {
                    return this;
                }
                if (!upgradeModuleState.getModel().isEmpty()) {
                    this.model_ = upgradeModuleState.model_;
                    onChanged();
                }
                if (upgradeModuleState.getResult() != 0) {
                    setResult(upgradeModuleState.getResult());
                }
                if (upgradeModuleState.getErrCode() != 0) {
                    setErrCode(upgradeModuleState.getErrCode());
                }
                if (upgradeModuleState.getProgress() != 0) {
                    setProgress(upgradeModuleState.getProgress());
                }
                if (!upgradeModuleState.getErrDesc().isEmpty()) {
                    this.errDesc_ = upgradeModuleState.errDesc_;
                    onChanged();
                }
                m10410mergeUnknownFields(((GeneratedMessageV3) upgradeModuleState).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10430mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeModuleState upgradeModuleState = null;
                try {
                    try {
                        upgradeModuleState = (UpgradeModuleState) UpgradeModuleState.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeModuleState.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeModuleState) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.model_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public ByteString getModelBytes() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                onChanged();
                return this;
            }

            public Builder clearModel() {
                this.model_ = UpgradeModuleState.getDefaultInstance().getModel();
                onChanged();
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.model_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public int getResult() {
                return this.result_;
            }

            public Builder setResult(int i) {
                this.result_ = i;
                onChanged();
                return this;
            }

            public Builder clearResult() {
                this.result_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public int getErrCode() {
                return this.errCode_;
            }

            public Builder setErrCode(int i) {
                this.errCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearErrCode() {
                this.errCode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public int getProgress() {
                return this.progress_;
            }

            public Builder setProgress(int i) {
                this.progress_ = i;
                onChanged();
                return this;
            }

            public Builder clearProgress() {
                this.progress_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public String getErrDesc() {
                Object obj = this.errDesc_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.errDesc_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
            public ByteString getErrDescBytes() {
                Object obj = this.errDesc_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.errDesc_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setErrDesc(String str) {
                str.getClass();
                this.errDesc_ = str;
                onChanged();
                return this;
            }

            public Builder clearErrDesc() {
                this.errDesc_ = UpgradeModuleState.getDefaultInstance().getErrDesc();
                onChanged();
                return this;
            }

            public Builder setErrDescBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.errDesc_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10411setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10410mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeModuleState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeModuleState() {
            this.memoizedIsInitialized = (byte) -1;
            this.model_ = "";
            this.errDesc_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeModuleState(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            if (tag == 10) {
                                this.model_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 16) {
                                this.result_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.errCode_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.progress_ = codedInputStream.readInt32();
                            } else if (tag == 42) {
                                this.errDesc_ = codedInputStream.readStringRequireUtf8();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleState_descriptor;
        }

        public static UpgradeModuleState parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeModuleState) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeModuleState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleState) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeModuleState parseFrom(ByteString byteString) {
            return (UpgradeModuleState) PARSER.parseFrom(byteString);
        }

        public static UpgradeModuleState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleState) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeModuleState parseFrom(byte[] bArr) {
            return (UpgradeModuleState) PARSER.parseFrom(bArr);
        }

        public static UpgradeModuleState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeModuleState) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeModuleState parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleState parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeModuleState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeModuleState parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeModuleState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10390toBuilder();
        }

        public static Builder newBuilder(UpgradeModuleState upgradeModuleState) {
            return DEFAULT_INSTANCE.m10390toBuilder().mergeFrom(upgradeModuleState);
        }

        public static UpgradeModuleState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeModuleState> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeModuleState();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeModuleState_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeModuleState.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.model_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public int getResult() {
            return this.result_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public int getErrCode() {
            return this.errCode_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public int getProgress() {
            return this.progress_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public String getErrDesc() {
            Object obj = this.errDesc_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.errDesc_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeModuleStateOrBuilder
        public ByteString getErrDescBytes() {
            Object obj = this.errDesc_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.errDesc_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.model_);
            }
            int i = this.result_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            int i2 = this.errCode_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            int i3 = this.progress_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(4, i3);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.errDesc_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.errDesc_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.model_) + 0;
            }
            int i2 = this.result_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(2, i2) + iComputeStringSize;
            }
            int i3 = this.errCode_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(3, i3) + iComputeStringSize;
            }
            int i4 = this.progress_;
            if (i4 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(4, i4) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.errDesc_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.errDesc_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeModuleState)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeModuleState upgradeModuleState = (UpgradeModuleState) obj;
            return getModel().equals(upgradeModuleState.getModel()) && getResult() == upgradeModuleState.getResult() && getErrCode() == upgradeModuleState.getErrCode() && getProgress() == upgradeModuleState.getProgress() && getErrDesc().equals(upgradeModuleState.getErrDesc()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeModuleState).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getErrDesc().hashCode() + ((((getProgress() + ((((getErrCode() + ((((getResult() + ((((getModel().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10391newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10390toBuilder() {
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
        public Builder m10387newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeModuleState> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeModuleState m10393getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeModuleStateOrBuilder.class */
    public interface UpgradeModuleStateOrBuilder extends MessageOrBuilder {
        String getModel();

        ByteString getModelBytes();

        int getResult();

        int getErrCode();

        int getProgress();

        String getErrDesc();

        ByteString getErrDescBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeNodeIndicateReq.class */
    public static final class UpgradeNodeIndicateReq extends GeneratedMessageV3 implements UpgradeNodeIndicateReqOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int INDICATE_FIELD_NUMBER = 1;
        private static final UpgradeNodeIndicateReq DEFAULT_INSTANCE = new UpgradeNodeIndicateReq();
        private static final Parser<UpgradeNodeIndicateReq> PARSER = new AbstractParser<UpgradeNodeIndicateReq>() { // from class: autel.protocol.UpgradeMessage.UpgradeNodeIndicateReq.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeNodeIndicateReq m10441parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeNodeIndicateReq(codedInputStream, extensionRegistryLite);
            }
        };
        private int indicate_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeNodeIndicateReq$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeNodeIndicateReqOrBuilder {
            private int indicate_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeNodeIndicateReq_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeNodeIndicateReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeNodeIndicateReq.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10474clear() {
                super.clear();
                this.indicate_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeNodeIndicateReq_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeNodeIndicateReq m10476getDefaultInstanceForType() {
                return UpgradeNodeIndicateReq.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeNodeIndicateReq m10473build() throws UninitializedMessageException {
                UpgradeNodeIndicateReq upgradeNodeIndicateReqM10472buildPartial = m10472buildPartial();
                if (upgradeNodeIndicateReqM10472buildPartial.isInitialized()) {
                    return upgradeNodeIndicateReqM10472buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeNodeIndicateReqM10472buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeNodeIndicateReq m10472buildPartial() {
                UpgradeNodeIndicateReq upgradeNodeIndicateReq = new UpgradeNodeIndicateReq(this);
                upgradeNodeIndicateReq.indicate_ = this.indicate_;
                onBuilt();
                return upgradeNodeIndicateReq;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10479clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10463setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10462clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10461clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10460setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10459addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10468mergeFrom(Message message) {
                if (message instanceof UpgradeNodeIndicateReq) {
                    return mergeFrom((UpgradeNodeIndicateReq) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeNodeIndicateReq upgradeNodeIndicateReq) {
                if (upgradeNodeIndicateReq == UpgradeNodeIndicateReq.getDefaultInstance()) {
                    return this;
                }
                if (upgradeNodeIndicateReq.getIndicate() != 0) {
                    setIndicate(upgradeNodeIndicateReq.getIndicate());
                }
                m10457mergeUnknownFields(((GeneratedMessageV3) upgradeNodeIndicateReq).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10477mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeNodeIndicateReq upgradeNodeIndicateReq = null;
                try {
                    try {
                        upgradeNodeIndicateReq = (UpgradeNodeIndicateReq) UpgradeNodeIndicateReq.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeNodeIndicateReq.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeNodeIndicateReq) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeNodeIndicateReqOrBuilder
            public int getIndicate() {
                return this.indicate_;
            }

            public Builder setIndicate(int i) {
                this.indicate_ = i;
                onChanged();
                return this;
            }

            public Builder clearIndicate() {
                this.indicate_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10458setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10457mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeNodeIndicateReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeNodeIndicateReq() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeNodeIndicateReq(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.indicate_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeNodeIndicateReq_descriptor;
        }

        public static UpgradeNodeIndicateReq parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeNodeIndicateReq parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeNodeIndicateReq parseFrom(ByteString byteString) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(byteString);
        }

        public static UpgradeNodeIndicateReq parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeNodeIndicateReq parseFrom(byte[] bArr) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(bArr);
        }

        public static UpgradeNodeIndicateReq parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeNodeIndicateReq) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeNodeIndicateReq parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeNodeIndicateReq parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeNodeIndicateReq parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeNodeIndicateReq parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeNodeIndicateReq parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeNodeIndicateReq parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10437toBuilder();
        }

        public static Builder newBuilder(UpgradeNodeIndicateReq upgradeNodeIndicateReq) {
            return DEFAULT_INSTANCE.m10437toBuilder().mergeFrom(upgradeNodeIndicateReq);
        }

        public static UpgradeNodeIndicateReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeNodeIndicateReq> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeNodeIndicateReq();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeNodeIndicateReq_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeNodeIndicateReq.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeNodeIndicateReqOrBuilder
        public int getIndicate() {
            return this.indicate_;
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
            int i = this.indicate_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.indicate_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeNodeIndicateReq)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeNodeIndicateReq upgradeNodeIndicateReq = (UpgradeNodeIndicateReq) obj;
            return getIndicate() == upgradeNodeIndicateReq.getIndicate() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeNodeIndicateReq).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getIndicate() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10438newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10437toBuilder() {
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
        public Builder m10434newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeNodeIndicateReq> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeNodeIndicateReq m10440getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeNodeIndicateReqOrBuilder.class */
    public interface UpgradeNodeIndicateReqOrBuilder extends MessageOrBuilder {
        int getIndicate();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeProgress.class */
    public static final class UpgradeProgress extends GeneratedMessageV3 implements UpgradeProgressOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PROGRESS_FIELD_NUMBER = 1;
        private static final UpgradeProgress DEFAULT_INSTANCE = new UpgradeProgress();
        private static final Parser<UpgradeProgress> PARSER = new AbstractParser<UpgradeProgress>() { // from class: autel.protocol.UpgradeMessage.UpgradeProgress.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeProgress m10488parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeProgress(codedInputStream, extensionRegistryLite);
            }
        };
        private int progress_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeProgress$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeProgressOrBuilder {
            private int progress_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeProgress_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeProgress_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeProgress.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10521clear() {
                super.clear();
                this.progress_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeProgress_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeProgress m10523getDefaultInstanceForType() {
                return UpgradeProgress.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeProgress m10520build() throws UninitializedMessageException {
                UpgradeProgress upgradeProgressM10519buildPartial = m10519buildPartial();
                if (upgradeProgressM10519buildPartial.isInitialized()) {
                    return upgradeProgressM10519buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeProgressM10519buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeProgress m10519buildPartial() {
                UpgradeProgress upgradeProgress = new UpgradeProgress(this);
                upgradeProgress.progress_ = this.progress_;
                onBuilt();
                return upgradeProgress;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10526clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10510setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10509clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10508clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10507setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10506addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10515mergeFrom(Message message) {
                if (message instanceof UpgradeProgress) {
                    return mergeFrom((UpgradeProgress) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeProgress upgradeProgress) {
                if (upgradeProgress == UpgradeProgress.getDefaultInstance()) {
                    return this;
                }
                if (upgradeProgress.getProgress() != 0) {
                    setProgress(upgradeProgress.getProgress());
                }
                m10504mergeUnknownFields(((GeneratedMessageV3) upgradeProgress).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10524mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeProgress upgradeProgress = null;
                try {
                    try {
                        upgradeProgress = (UpgradeProgress) UpgradeProgress.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeProgress.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeProgress) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeProgressOrBuilder
            public int getProgress() {
                return this.progress_;
            }

            public Builder setProgress(int i) {
                this.progress_ = i;
                onChanged();
                return this;
            }

            public Builder clearProgress() {
                this.progress_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10505setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10504mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeProgress(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeProgress() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeProgress(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.progress_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeProgress_descriptor;
        }

        public static UpgradeProgress parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeProgress) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeProgress parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeProgress) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeProgress parseFrom(ByteString byteString) {
            return (UpgradeProgress) PARSER.parseFrom(byteString);
        }

        public static UpgradeProgress parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeProgress) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeProgress parseFrom(byte[] bArr) {
            return (UpgradeProgress) PARSER.parseFrom(bArr);
        }

        public static UpgradeProgress parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeProgress) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeProgress parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeProgress parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeProgress parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeProgress parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeProgress parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeProgress parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10484toBuilder();
        }

        public static Builder newBuilder(UpgradeProgress upgradeProgress) {
            return DEFAULT_INSTANCE.m10484toBuilder().mergeFrom(upgradeProgress);
        }

        public static UpgradeProgress getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeProgress> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeProgress();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeProgress_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeProgress.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeProgressOrBuilder
        public int getProgress() {
            return this.progress_;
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
            int i = this.progress_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.progress_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeProgress)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeProgress upgradeProgress = (UpgradeProgress) obj;
            return getProgress() == upgradeProgress.getProgress() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeProgress).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getProgress() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10485newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10484toBuilder() {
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
        public Builder m10481newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeProgress> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeProgress m10487getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeProgressOrBuilder.class */
    public interface UpgradeProgressOrBuilder extends MessageOrBuilder {
        int getProgress();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeQuery.class */
    public static final class UpgradeQuery extends GeneratedMessageV3 implements UpgradeQueryOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int CLIENTTYPE_FIELD_NUMBER = 1;
        private static final UpgradeQuery DEFAULT_INSTANCE = new UpgradeQuery();
        private static final Parser<UpgradeQuery> PARSER = new AbstractParser<UpgradeQuery>() { // from class: autel.protocol.UpgradeMessage.UpgradeQuery.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeQuery m10535parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeQuery(codedInputStream, extensionRegistryLite);
            }
        };
        private int clientType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeQuery$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeQueryOrBuilder {
            private int clientType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeQuery_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeQuery_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeQuery.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10568clear() {
                super.clear();
                this.clientType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeQuery_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeQuery m10570getDefaultInstanceForType() {
                return UpgradeQuery.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeQuery m10567build() throws UninitializedMessageException {
                UpgradeQuery upgradeQueryM10566buildPartial = m10566buildPartial();
                if (upgradeQueryM10566buildPartial.isInitialized()) {
                    return upgradeQueryM10566buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeQueryM10566buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeQuery m10566buildPartial() {
                UpgradeQuery upgradeQuery = new UpgradeQuery(this);
                upgradeQuery.clientType_ = this.clientType_;
                onBuilt();
                return upgradeQuery;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10573clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10557setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10556clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10555clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10554setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10553addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10562mergeFrom(Message message) {
                if (message instanceof UpgradeQuery) {
                    return mergeFrom((UpgradeQuery) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeQuery upgradeQuery) {
                if (upgradeQuery == UpgradeQuery.getDefaultInstance()) {
                    return this;
                }
                if (upgradeQuery.getClientType() != 0) {
                    setClientType(upgradeQuery.getClientType());
                }
                m10551mergeUnknownFields(((GeneratedMessageV3) upgradeQuery).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10571mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeQuery upgradeQuery = null;
                try {
                    try {
                        upgradeQuery = (UpgradeQuery) UpgradeQuery.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeQuery.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeQuery) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeQueryOrBuilder
            public int getClientType() {
                return this.clientType_;
            }

            public Builder setClientType(int i) {
                this.clientType_ = i;
                onChanged();
                return this;
            }

            public Builder clearClientType() {
                this.clientType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10552setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10551mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeQuery(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeQuery() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeQuery(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.clientType_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeQuery_descriptor;
        }

        public static UpgradeQuery parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeQuery) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeQuery parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeQuery) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeQuery parseFrom(ByteString byteString) {
            return (UpgradeQuery) PARSER.parseFrom(byteString);
        }

        public static UpgradeQuery parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeQuery) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeQuery parseFrom(byte[] bArr) {
            return (UpgradeQuery) PARSER.parseFrom(bArr);
        }

        public static UpgradeQuery parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeQuery) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeQuery parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeQuery parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeQuery parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeQuery parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeQuery parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeQuery parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10531toBuilder();
        }

        public static Builder newBuilder(UpgradeQuery upgradeQuery) {
            return DEFAULT_INSTANCE.m10531toBuilder().mergeFrom(upgradeQuery);
        }

        public static UpgradeQuery getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeQuery> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeQuery();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeQuery_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeQuery.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeQueryOrBuilder
        public int getClientType() {
            return this.clientType_;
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
            int i = this.clientType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.clientType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeQuery)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeQuery upgradeQuery = (UpgradeQuery) obj;
            return getClientType() == upgradeQuery.getClientType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeQuery).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getClientType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10532newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10531toBuilder() {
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
        public Builder m10528newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeQuery> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeQuery m10534getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeQueryOrBuilder.class */
    public interface UpgradeQueryOrBuilder extends MessageOrBuilder {
        int getClientType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeResult.class */
    public static final class UpgradeResult extends GeneratedMessageV3 implements UpgradeResultOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESULT_FIELD_NUMBER = 1;
        public static final int ERRCODE_FIELD_NUMBER = 2;
        public static final int ERRDESC_FIELD_NUMBER = 3;
        private static final UpgradeResult DEFAULT_INSTANCE = new UpgradeResult();
        private static final Parser<UpgradeResult> PARSER = new AbstractParser<UpgradeResult>() { // from class: autel.protocol.UpgradeMessage.UpgradeResult.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeResult m10582parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeResult(codedInputStream, extensionRegistryLite);
            }
        };
        private int result_;
        private int errCode_;
        private volatile Object errDesc_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeResult$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeResultOrBuilder {
            private int result_;
            private int errCode_;
            private Object errDesc_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeResult_descriptor;
            }

            private Builder() {
                this.errDesc_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.errDesc_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeResult_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeResult.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10615clear() {
                super.clear();
                this.result_ = 0;
                this.errCode_ = 0;
                this.errDesc_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeResult_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeResult m10617getDefaultInstanceForType() {
                return UpgradeResult.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeResult m10614build() throws UninitializedMessageException {
                UpgradeResult upgradeResultM10613buildPartial = m10613buildPartial();
                if (upgradeResultM10613buildPartial.isInitialized()) {
                    return upgradeResultM10613buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeResultM10613buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeResult m10613buildPartial() {
                UpgradeResult upgradeResult = new UpgradeResult(this);
                upgradeResult.result_ = this.result_;
                upgradeResult.errCode_ = this.errCode_;
                upgradeResult.errDesc_ = this.errDesc_;
                onBuilt();
                return upgradeResult;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10620clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10604setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10603clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10602clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10601setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10600addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10609mergeFrom(Message message) {
                if (message instanceof UpgradeResult) {
                    return mergeFrom((UpgradeResult) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeResult upgradeResult) {
                if (upgradeResult == UpgradeResult.getDefaultInstance()) {
                    return this;
                }
                if (upgradeResult.getResult() != 0) {
                    setResult(upgradeResult.getResult());
                }
                if (upgradeResult.getErrCode() != 0) {
                    setErrCode(upgradeResult.getErrCode());
                }
                if (!upgradeResult.getErrDesc().isEmpty()) {
                    this.errDesc_ = upgradeResult.errDesc_;
                    onChanged();
                }
                m10598mergeUnknownFields(((GeneratedMessageV3) upgradeResult).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10618mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeResult upgradeResult = null;
                try {
                    try {
                        upgradeResult = (UpgradeResult) UpgradeResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeResult.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeResult) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
            public int getResult() {
                return this.result_;
            }

            public Builder setResult(int i) {
                this.result_ = i;
                onChanged();
                return this;
            }

            public Builder clearResult() {
                this.result_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
            public int getErrCode() {
                return this.errCode_;
            }

            public Builder setErrCode(int i) {
                this.errCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearErrCode() {
                this.errCode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
            public String getErrDesc() {
                Object obj = this.errDesc_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.errDesc_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
            public ByteString getErrDescBytes() {
                Object obj = this.errDesc_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.errDesc_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setErrDesc(String str) {
                str.getClass();
                this.errDesc_ = str;
                onChanged();
                return this;
            }

            public Builder clearErrDesc() {
                this.errDesc_ = UpgradeResult.getDefaultInstance().getErrDesc();
                onChanged();
                return this;
            }

            public Builder setErrDescBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.errDesc_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10599setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10598mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeResult(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeResult() {
            this.memoizedIsInitialized = (byte) -1;
            this.errDesc_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.result_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.errCode_ = codedInputStream.readInt32();
                                } else if (tag == 26) {
                                    this.errDesc_ = codedInputStream.readStringRequireUtf8();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeResult_descriptor;
        }

        public static UpgradeResult parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeResult) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeResult) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeResult parseFrom(ByteString byteString) {
            return (UpgradeResult) PARSER.parseFrom(byteString);
        }

        public static UpgradeResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeResult) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeResult parseFrom(byte[] bArr) {
            return (UpgradeResult) PARSER.parseFrom(bArr);
        }

        public static UpgradeResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeResult) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeResult parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeResult parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeResult parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10578toBuilder();
        }

        public static Builder newBuilder(UpgradeResult upgradeResult) {
            return DEFAULT_INSTANCE.m10578toBuilder().mergeFrom(upgradeResult);
        }

        public static UpgradeResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeResult> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeResult();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeResult_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeResult.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
        public int getResult() {
            return this.result_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
        public int getErrCode() {
            return this.errCode_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
        public String getErrDesc() {
            Object obj = this.errDesc_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.errDesc_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeResultOrBuilder
        public ByteString getErrDescBytes() {
            Object obj = this.errDesc_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.errDesc_ = byteStringCopyFromUtf8;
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
            int i = this.result_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.errCode_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.errDesc_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.errDesc_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.result_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.errCode_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.errDesc_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.errDesc_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeResult)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeResult upgradeResult = (UpgradeResult) obj;
            return getResult() == upgradeResult.getResult() && getErrCode() == upgradeResult.getErrCode() && getErrDesc().equals(upgradeResult.getErrDesc()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeResult).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getErrDesc().hashCode() + ((((getErrCode() + ((((getResult() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10579newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10578toBuilder() {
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
        public Builder m10575newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeResult> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeResult m10581getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeResultOrBuilder.class */
    public interface UpgradeResultOrBuilder extends MessageOrBuilder {
        int getResult();

        int getErrCode();

        String getErrDesc();

        ByteString getErrDescBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeState.class */
    public static final class UpgradeState extends GeneratedMessageV3 implements UpgradeStateOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int STATE_FIELD_NUMBER = 1;
        private static final UpgradeState DEFAULT_INSTANCE = new UpgradeState();
        private static final Parser<UpgradeState> PARSER = new AbstractParser<UpgradeState>() { // from class: autel.protocol.UpgradeMessage.UpgradeState.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeState m10629parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeState(codedInputStream, extensionRegistryLite);
            }
        };
        private int state_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeState$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeStateOrBuilder {
            private int state_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeState_descriptor;
            }

            private Builder() {
                this.state_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.state_ = 0;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeState_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeState.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10662clear() {
                super.clear();
                this.state_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeState_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeState m10664getDefaultInstanceForType() {
                return UpgradeState.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeState m10661build() throws UninitializedMessageException {
                UpgradeState upgradeStateM10660buildPartial = m10660buildPartial();
                if (upgradeStateM10660buildPartial.isInitialized()) {
                    return upgradeStateM10660buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeStateM10660buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeState m10660buildPartial() {
                UpgradeState upgradeState = new UpgradeState(this);
                upgradeState.state_ = this.state_;
                onBuilt();
                return upgradeState;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10667clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10651setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10650clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10649clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10648setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10647addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10656mergeFrom(Message message) {
                if (message instanceof UpgradeState) {
                    return mergeFrom((UpgradeState) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeState upgradeState) {
                if (upgradeState == UpgradeState.getDefaultInstance()) {
                    return this;
                }
                if (upgradeState.state_ != 0) {
                    setStateValue(upgradeState.getStateValue());
                }
                m10645mergeUnknownFields(((GeneratedMessageV3) upgradeState).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10665mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeState upgradeState = null;
                try {
                    try {
                        upgradeState = (UpgradeState) UpgradeState.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeState.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeState) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeStateOrBuilder
            public int getStateValue() {
                return this.state_;
            }

            public Builder setStateValue(int i) {
                this.state_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeStateOrBuilder
            public STATE_TYPE_E getState() {
                STATE_TYPE_E state_type_eValueOf = STATE_TYPE_E.valueOf(this.state_);
                STATE_TYPE_E state_type_e = state_type_eValueOf;
                if (state_type_eValueOf == null) {
                    state_type_e = STATE_TYPE_E.UNRECOGNIZED;
                }
                return state_type_e;
            }

            public Builder setState(STATE_TYPE_E state_type_e) {
                state_type_e.getClass();
                this.state_ = state_type_e.getNumber();
                onChanged();
                return this;
            }

            public Builder clearState() {
                this.state_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10646setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10645mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeState() {
            this.memoizedIsInitialized = (byte) -1;
            this.state_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeState(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.state_ = codedInputStream.readEnum();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeState_descriptor;
        }

        public static UpgradeState parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeState) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeState) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeState parseFrom(ByteString byteString) {
            return (UpgradeState) PARSER.parseFrom(byteString);
        }

        public static UpgradeState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeState) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeState parseFrom(byte[] bArr) {
            return (UpgradeState) PARSER.parseFrom(bArr);
        }

        public static UpgradeState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeState) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeState parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeState parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeState parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10625toBuilder();
        }

        public static Builder newBuilder(UpgradeState upgradeState) {
            return DEFAULT_INSTANCE.m10625toBuilder().mergeFrom(upgradeState);
        }

        public static UpgradeState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeState> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeState();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeState_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeState.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeStateOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeStateOrBuilder
        public STATE_TYPE_E getState() {
            STATE_TYPE_E state_type_eValueOf = STATE_TYPE_E.valueOf(this.state_);
            STATE_TYPE_E state_type_e = state_type_eValueOf;
            if (state_type_eValueOf == null) {
                state_type_e = STATE_TYPE_E.UNRECOGNIZED;
            }
            return state_type_e;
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
            if (this.state_ != STATE_TYPE_E.UPGRADE_STATE_IDEL.getNumber()) {
                codedOutputStream.writeEnum(1, this.state_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = 0;
            if (this.state_ != STATE_TYPE_E.UPGRADE_STATE_IDEL.getNumber()) {
                iComputeEnumSize = CodedOutputStream.computeEnumSize(1, this.state_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeEnumSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeState)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeState upgradeState = (UpgradeState) obj;
            return this.state_ == upgradeState.state_ && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeState).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((((((getDescriptor().hashCode() + 779) * 37) + 1) * 53) + this.state_) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10626newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10625toBuilder() {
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
        public Builder m10622newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeState> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeState m10628getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeStateOrBuilder.class */
    public interface UpgradeStateOrBuilder extends MessageOrBuilder {
        int getStateValue();

        STATE_TYPE_E getState();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeTransfer.class */
    public static final class UpgradeTransfer extends GeneratedMessageV3 implements UpgradeTransferOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PROGRESS_FIELD_NUMBER = 1;
        private static final UpgradeTransfer DEFAULT_INSTANCE = new UpgradeTransfer();
        private static final Parser<UpgradeTransfer> PARSER = new AbstractParser<UpgradeTransfer>() { // from class: autel.protocol.UpgradeMessage.UpgradeTransfer.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpgradeTransfer m10676parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new UpgradeTransfer(codedInputStream, extensionRegistryLite);
            }
        };
        private int progress_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeTransfer$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpgradeTransferOrBuilder {
            private int progress_;

            public static final Descriptors.Descriptor getDescriptor() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeTransfer_descriptor;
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

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeTransfer.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10709clear() {
                super.clear();
                this.progress_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return UpgradeMessage.internal_static_autel_protocol_UpgradeTransfer_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransfer m10711getDefaultInstanceForType() {
                return UpgradeTransfer.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransfer m10708build() throws UninitializedMessageException {
                UpgradeTransfer upgradeTransferM10707buildPartial = m10707buildPartial();
                if (upgradeTransferM10707buildPartial.isInitialized()) {
                    return upgradeTransferM10707buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(upgradeTransferM10707buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransfer m10707buildPartial() {
                UpgradeTransfer upgradeTransfer = new UpgradeTransfer(this);
                upgradeTransfer.progress_ = this.progress_;
                onBuilt();
                return upgradeTransfer;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10714clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10698setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10697clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10696clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10695setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10694addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10703mergeFrom(Message message) {
                if (message instanceof UpgradeTransfer) {
                    return mergeFrom((UpgradeTransfer) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpgradeTransfer upgradeTransfer) {
                if (upgradeTransfer == UpgradeTransfer.getDefaultInstance()) {
                    return this;
                }
                if (upgradeTransfer.getProgress() != 0) {
                    setProgress(upgradeTransfer.getProgress());
                }
                m10692mergeUnknownFields(((GeneratedMessageV3) upgradeTransfer).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10712mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                UpgradeTransfer upgradeTransfer = null;
                try {
                    try {
                        upgradeTransfer = (UpgradeTransfer) UpgradeTransfer.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw upgradeTransfer.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((UpgradeTransfer) null);
                    }
                }
            }

            @Override // autel.protocol.UpgradeMessage.UpgradeTransferOrBuilder
            public int getProgress() {
                return this.progress_;
            }

            public Builder setProgress(int i) {
                this.progress_ = i;
                onChanged();
                return this;
            }

            public Builder clearProgress() {
                this.progress_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10693setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10692mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private UpgradeTransfer(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpgradeTransfer() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private UpgradeTransfer(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.progress_ = codedInputStream.readInt32();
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
            return UpgradeMessage.internal_static_autel_protocol_UpgradeTransfer_descriptor;
        }

        public static UpgradeTransfer parseFrom(ByteBuffer byteBuffer) {
            return (UpgradeTransfer) PARSER.parseFrom(byteBuffer);
        }

        public static UpgradeTransfer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeTransfer) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpgradeTransfer parseFrom(ByteString byteString) {
            return (UpgradeTransfer) PARSER.parseFrom(byteString);
        }

        public static UpgradeTransfer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeTransfer) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpgradeTransfer parseFrom(byte[] bArr) {
            return (UpgradeTransfer) PARSER.parseFrom(bArr);
        }

        public static UpgradeTransfer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (UpgradeTransfer) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpgradeTransfer parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpgradeTransfer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeTransfer parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpgradeTransfer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpgradeTransfer parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpgradeTransfer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10672toBuilder();
        }

        public static Builder newBuilder(UpgradeTransfer upgradeTransfer) {
            return DEFAULT_INSTANCE.m10672toBuilder().mergeFrom(upgradeTransfer);
        }

        public static UpgradeTransfer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpgradeTransfer> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpgradeTransfer();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return UpgradeMessage.internal_static_autel_protocol_UpgradeTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(UpgradeTransfer.class, Builder.class);
        }

        @Override // autel.protocol.UpgradeMessage.UpgradeTransferOrBuilder
        public int getProgress() {
            return this.progress_;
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
            int i = this.progress_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.progress_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeTransfer)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpgradeTransfer upgradeTransfer = (UpgradeTransfer) obj;
            return getProgress() == upgradeTransfer.getProgress() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) upgradeTransfer).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getProgress() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10673newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10672toBuilder() {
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
        public Builder m10669newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<UpgradeTransfer> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public UpgradeTransfer m10675getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/UpgradeMessage$UpgradeTransferOrBuilder.class */
    public interface UpgradeTransferOrBuilder extends MessageOrBuilder {
        int getProgress();
    }

    private UpgradeMessage() {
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
        internal_static_autel_protocol_UpgradeQuery_descriptor = descriptor2;
        internal_static_autel_protocol_UpgradeQuery_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ClientType"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_UpgradeEnter_descriptor = descriptor3;
        internal_static_autel_protocol_UpgradeEnter_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"ClientType"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_UpgradeTransfer_descriptor = descriptor4;
        internal_static_autel_protocol_UpgradeTransfer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Progress"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_UpgradeCheck_descriptor = descriptor5;
        internal_static_autel_protocol_UpgradeCheck_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"MD5", "Filename"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_UpgradeExecuteReq_descriptor = descriptor6;
        internal_static_autel_protocol_UpgradeExecuteReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Force", "Filename"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_UpgradeExecuteRsp_descriptor = descriptor7;
        internal_static_autel_protocol_UpgradeExecuteRsp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Duration"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_UpgradeProgress_descriptor = descriptor8;
        internal_static_autel_protocol_UpgradeProgress_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Progress"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_autel_protocol_UpgradeResult_descriptor = descriptor9;
        internal_static_autel_protocol_UpgradeResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"Result", "ErrCode", "ErrDesc"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_autel_protocol_UpgradeModuleOnlineReq_descriptor = descriptor10;
        internal_static_autel_protocol_UpgradeModuleOnlineReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"Model"});
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(9);
        internal_static_autel_protocol_UpgradeModuleOnlineRsp_descriptor = descriptor11;
        internal_static_autel_protocol_UpgradeModuleOnlineRsp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"Model", "Online", "BootVer", "AppVer", "HardVer"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(10);
        internal_static_autel_protocol_UpgradeModuleStartReq_descriptor = descriptor12;
        internal_static_autel_protocol_UpgradeModuleStartReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"Model", "Version", "MD5", "Filename"});
        Descriptors.Descriptor descriptor13 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(11);
        internal_static_autel_protocol_UpgradeModuleStartRsp_descriptor = descriptor13;
        internal_static_autel_protocol_UpgradeModuleStartRsp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"Duration"});
        Descriptors.Descriptor descriptor14 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(12);
        internal_static_autel_protocol_UpgradeNodeIndicateReq_descriptor = descriptor14;
        internal_static_autel_protocol_UpgradeNodeIndicateReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"Indicate"});
        Descriptors.Descriptor descriptor15 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(13);
        internal_static_autel_protocol_UpgradeModuleState_descriptor = descriptor15;
        internal_static_autel_protocol_UpgradeModuleState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"Model", "Result", "ErrCode", "Progress", "ErrDesc"});
        Descriptors.Descriptor descriptor16 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(14);
        internal_static_autel_protocol_UpgradeBroadcastMessage_descriptor = descriptor16;
        internal_static_autel_protocol_UpgradeBroadcastMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[]{"ComponentType", "ComponentID", "Type", "Result"});
        Descriptors.Descriptor descriptor17 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(15);
        internal_static_autel_protocol_UpgradeConditionalInformation_descriptor = descriptor17;
        internal_static_autel_protocol_UpgradeConditionalInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor17, new String[]{"BatteryRemainingPower", "FlightMode", "BatteryNotInPlace"});
        Descriptors.Descriptor descriptor18 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(16);
        internal_static_autel_protocol_UpgradeState_descriptor = descriptor18;
        internal_static_autel_protocol_UpgradeState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor18, new String[]{"State"});
    }
}
