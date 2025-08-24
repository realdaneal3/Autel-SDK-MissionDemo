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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage.class */
public final class SystemManagerMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemDebug_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemDebug_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemStatusDataReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemStatusDataReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemStatusDataAtom_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemStatusDataAtom_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemManageWorkStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemManageWorkStatus_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001aSystemManagerMessage.proto\u0012\u000eautel.protocol\"g\n\u000bSystemDebug\u0012\u000f\n\u0007command\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tparameter\u0018\u0002 \u0001(\t\u0012\u0010\n\bplatform\u0018\u0003 \u0001(\u0005\u0012\u0010\n\bfullpath\u0018\u0004 \u0001(\t\u0012\u0010\n\bresponse\u0018\u0005 \u0001(\u0005\"\\\n\u0016SystemStatusDataReport\u0012B\n\u0014systemStatusDataAtom\u0018\u0001 \u0003(\u000b2$.autel.protocol.SystemStatusDataAtom\"]\n\u0014SystemStatusDataAtom\u0012\u0010\n\bplatform\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tcore_type\u0018\u0002 \u0001(\u0005\u0012\u0012\n\ncore_index\u0018\u0003 \u0001(\u0005\u0012\f\n\u0004data\u0018\u0004 \u0003(\u0002\"D\n\u0016SystemManageWorkStatus\u0012\u0010\n\bplatform\u0018\u0001 \u0001(\u0005\u0012\u0018\n\u0010system_work_mode\u0018\u0002 \u0001(\u0005*l\n\u0015SYSTEM_DEBUG_PLATFORM\u0012\u001b\n\u0017DEBUG_PLATEFORM_UNKNOWM\u0010��\u0012\u001a\n\u0016DEBUG_PLATEFORM_LC1881\u0010\u0001\u0012\u001a\n\u0016DEBUG_PLATEFORM_SM8475\u0010\u0002*\\\n\u0010SYSTEM_DEBUG_CMD\u0012\u0015\n\u0011DEBUG_CMD_UNKNOWM\u0010��\u0012\u0013\n\u000fDEBUG_CMD_TRACE\u0010\u0001\u0012\u001c\n\u0018DEBUG_CMD_PROCESS_STATUS\u0010\u0002*a\n\u0010SYSTEM_CORE_TYPE\u0012\u0014\n\u0010STATUS_OF_UNKNOW\u0010��\u0012\u0011\n\rSTATUS_OF_CPU\u0010\u0001\u0012\u0011\n\rSTATUS_OF_GPU\u0010\u0002\u0012\u0011\n\rSTATUS_OF_NPU\u0010\u0003*»\u0001\n\u0011SYSTEM_CORE_INDEX\u0012\u0013\n\u000fINDEX_OF_CORE_0\u0010��\u0012\u0013\n\u000fINDEX_OF_CORE_1\u0010\u0001\u0012\u0013\n\u000fINDEX_OF_CORE_2\u0010\u0002\u0012\u0013\n\u000fINDEX_OF_CORE_3\u0010\u0003\u0012\u0013\n\u000fINDEX_OF_CORE_4\u0010\u0004\u0012\u0013\n\u000fINDEX_OF_CORE_5\u0010\u0005\u0012\u0013\n\u000fINDEX_OF_CORE_6\u0010\u0006\u0012\u0013\n\u000fINDEX_OF_CORE_7\u0010\u0007*¡\u0001\n\u0012SYSTEM_WORK_STATUS\u0012\u001e\n\u001aSYSTEM_WORK_STATUS_UNKNOWN\u0010��\u0012\u001b\n\u0017SYSTEM_WORK_STATUS_IDLE\u0010\u0001\u0012%\n!SYSTEM_WORK_STATUS_DEBUG_TRACEING\u0010\u0002\u0012'\n#SYSTEM_WORK_STATUS_DEBUG_TRACE_DONE\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SYSTEM_CORE_INDEX.class */
    public enum SYSTEM_CORE_INDEX implements ProtocolMessageEnum {
        INDEX_OF_CORE_0(0),
        INDEX_OF_CORE_1(1),
        INDEX_OF_CORE_2(2),
        INDEX_OF_CORE_3(3),
        INDEX_OF_CORE_4(4),
        INDEX_OF_CORE_5(5),
        INDEX_OF_CORE_6(6),
        INDEX_OF_CORE_7(7),
        UNRECOGNIZED(-1);

        public static final int INDEX_OF_CORE_0_VALUE = 0;
        public static final int INDEX_OF_CORE_1_VALUE = 1;
        public static final int INDEX_OF_CORE_2_VALUE = 2;
        public static final int INDEX_OF_CORE_3_VALUE = 3;
        public static final int INDEX_OF_CORE_4_VALUE = 4;
        public static final int INDEX_OF_CORE_5_VALUE = 5;
        public static final int INDEX_OF_CORE_6_VALUE = 6;
        public static final int INDEX_OF_CORE_7_VALUE = 7;
        private static final Internal.EnumLiteMap<SYSTEM_CORE_INDEX> internalValueMap = new Internal.EnumLiteMap<SYSTEM_CORE_INDEX>() { // from class: autel.protocol.SystemManagerMessage.SYSTEM_CORE_INDEX.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SYSTEM_CORE_INDEX m9515findValueByNumber(int i) {
                return SYSTEM_CORE_INDEX.forNumber(i);
            }
        };
        private static final SYSTEM_CORE_INDEX[] VALUES = values();
        private final int value;

        @Deprecated
        public static SYSTEM_CORE_INDEX valueOf(int i) {
            return forNumber(i);
        }

        public static SYSTEM_CORE_INDEX forNumber(int i) {
            switch (i) {
                case 0:
                    return INDEX_OF_CORE_0;
                case 1:
                    return INDEX_OF_CORE_1;
                case 2:
                    return INDEX_OF_CORE_2;
                case 3:
                    return INDEX_OF_CORE_3;
                case 4:
                    return INDEX_OF_CORE_4;
                case 5:
                    return INDEX_OF_CORE_5;
                case 6:
                    return INDEX_OF_CORE_6;
                case 7:
                    return INDEX_OF_CORE_7;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SYSTEM_CORE_INDEX> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) SystemManagerMessage.getDescriptor().getEnumTypes().get(3);
        }

        public static SYSTEM_CORE_INDEX valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SYSTEM_CORE_INDEX(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SYSTEM_CORE_TYPE.class */
    public enum SYSTEM_CORE_TYPE implements ProtocolMessageEnum {
        STATUS_OF_UNKNOW(0),
        STATUS_OF_CPU(1),
        STATUS_OF_GPU(2),
        STATUS_OF_NPU(3),
        UNRECOGNIZED(-1);

        public static final int STATUS_OF_UNKNOW_VALUE = 0;
        public static final int STATUS_OF_CPU_VALUE = 1;
        public static final int STATUS_OF_GPU_VALUE = 2;
        public static final int STATUS_OF_NPU_VALUE = 3;
        private static final Internal.EnumLiteMap<SYSTEM_CORE_TYPE> internalValueMap = new Internal.EnumLiteMap<SYSTEM_CORE_TYPE>() { // from class: autel.protocol.SystemManagerMessage.SYSTEM_CORE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SYSTEM_CORE_TYPE m9517findValueByNumber(int i) {
                return SYSTEM_CORE_TYPE.forNumber(i);
            }
        };
        private static final SYSTEM_CORE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static SYSTEM_CORE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static SYSTEM_CORE_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return STATUS_OF_UNKNOW;
                case 1:
                    return STATUS_OF_CPU;
                case 2:
                    return STATUS_OF_GPU;
                case 3:
                    return STATUS_OF_NPU;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SYSTEM_CORE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) SystemManagerMessage.getDescriptor().getEnumTypes().get(2);
        }

        public static SYSTEM_CORE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SYSTEM_CORE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SYSTEM_DEBUG_CMD.class */
    public enum SYSTEM_DEBUG_CMD implements ProtocolMessageEnum {
        DEBUG_CMD_UNKNOWM(0),
        DEBUG_CMD_TRACE(1),
        DEBUG_CMD_PROCESS_STATUS(2),
        UNRECOGNIZED(-1);

        public static final int DEBUG_CMD_UNKNOWM_VALUE = 0;
        public static final int DEBUG_CMD_TRACE_VALUE = 1;
        public static final int DEBUG_CMD_PROCESS_STATUS_VALUE = 2;
        private static final Internal.EnumLiteMap<SYSTEM_DEBUG_CMD> internalValueMap = new Internal.EnumLiteMap<SYSTEM_DEBUG_CMD>() { // from class: autel.protocol.SystemManagerMessage.SYSTEM_DEBUG_CMD.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SYSTEM_DEBUG_CMD m9519findValueByNumber(int i) {
                return SYSTEM_DEBUG_CMD.forNumber(i);
            }
        };
        private static final SYSTEM_DEBUG_CMD[] VALUES = values();
        private final int value;

        @Deprecated
        public static SYSTEM_DEBUG_CMD valueOf(int i) {
            return forNumber(i);
        }

        public static SYSTEM_DEBUG_CMD forNumber(int i) {
            if (i == 0) {
                return DEBUG_CMD_UNKNOWM;
            }
            if (i == 1) {
                return DEBUG_CMD_TRACE;
            }
            if (i != 2) {
                return null;
            }
            return DEBUG_CMD_PROCESS_STATUS;
        }

        public static Internal.EnumLiteMap<SYSTEM_DEBUG_CMD> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) SystemManagerMessage.getDescriptor().getEnumTypes().get(1);
        }

        public static SYSTEM_DEBUG_CMD valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SYSTEM_DEBUG_CMD(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SYSTEM_DEBUG_PLATFORM.class */
    public enum SYSTEM_DEBUG_PLATFORM implements ProtocolMessageEnum {
        DEBUG_PLATEFORM_UNKNOWM(0),
        DEBUG_PLATEFORM_LC1881(1),
        DEBUG_PLATEFORM_SM8475(2),
        UNRECOGNIZED(-1);

        public static final int DEBUG_PLATEFORM_UNKNOWM_VALUE = 0;
        public static final int DEBUG_PLATEFORM_LC1881_VALUE = 1;
        public static final int DEBUG_PLATEFORM_SM8475_VALUE = 2;
        private static final Internal.EnumLiteMap<SYSTEM_DEBUG_PLATFORM> internalValueMap = new Internal.EnumLiteMap<SYSTEM_DEBUG_PLATFORM>() { // from class: autel.protocol.SystemManagerMessage.SYSTEM_DEBUG_PLATFORM.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SYSTEM_DEBUG_PLATFORM m9521findValueByNumber(int i) {
                return SYSTEM_DEBUG_PLATFORM.forNumber(i);
            }
        };
        private static final SYSTEM_DEBUG_PLATFORM[] VALUES = values();
        private final int value;

        @Deprecated
        public static SYSTEM_DEBUG_PLATFORM valueOf(int i) {
            return forNumber(i);
        }

        public static SYSTEM_DEBUG_PLATFORM forNumber(int i) {
            if (i == 0) {
                return DEBUG_PLATEFORM_UNKNOWM;
            }
            if (i == 1) {
                return DEBUG_PLATEFORM_LC1881;
            }
            if (i != 2) {
                return null;
            }
            return DEBUG_PLATEFORM_SM8475;
        }

        public static Internal.EnumLiteMap<SYSTEM_DEBUG_PLATFORM> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) SystemManagerMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static SYSTEM_DEBUG_PLATFORM valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SYSTEM_DEBUG_PLATFORM(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SYSTEM_WORK_STATUS.class */
    public enum SYSTEM_WORK_STATUS implements ProtocolMessageEnum {
        SYSTEM_WORK_STATUS_UNKNOWN(0),
        SYSTEM_WORK_STATUS_IDLE(1),
        SYSTEM_WORK_STATUS_DEBUG_TRACEING(2),
        SYSTEM_WORK_STATUS_DEBUG_TRACE_DONE(3),
        UNRECOGNIZED(-1);

        public static final int SYSTEM_WORK_STATUS_UNKNOWN_VALUE = 0;
        public static final int SYSTEM_WORK_STATUS_IDLE_VALUE = 1;
        public static final int SYSTEM_WORK_STATUS_DEBUG_TRACEING_VALUE = 2;
        public static final int SYSTEM_WORK_STATUS_DEBUG_TRACE_DONE_VALUE = 3;
        private static final Internal.EnumLiteMap<SYSTEM_WORK_STATUS> internalValueMap = new Internal.EnumLiteMap<SYSTEM_WORK_STATUS>() { // from class: autel.protocol.SystemManagerMessage.SYSTEM_WORK_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SYSTEM_WORK_STATUS m9523findValueByNumber(int i) {
                return SYSTEM_WORK_STATUS.forNumber(i);
            }
        };
        private static final SYSTEM_WORK_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static SYSTEM_WORK_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static SYSTEM_WORK_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return SYSTEM_WORK_STATUS_UNKNOWN;
                case 1:
                    return SYSTEM_WORK_STATUS_IDLE;
                case 2:
                    return SYSTEM_WORK_STATUS_DEBUG_TRACEING;
                case 3:
                    return SYSTEM_WORK_STATUS_DEBUG_TRACE_DONE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SYSTEM_WORK_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) SystemManagerMessage.getDescriptor().getEnumTypes().get(4);
        }

        public static SYSTEM_WORK_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        SYSTEM_WORK_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemDebug.class */
    public static final class SystemDebug extends GeneratedMessageV3 implements SystemDebugOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMMAND_FIELD_NUMBER = 1;
        public static final int PARAMETER_FIELD_NUMBER = 2;
        public static final int PLATFORM_FIELD_NUMBER = 3;
        public static final int FULLPATH_FIELD_NUMBER = 4;
        public static final int RESPONSE_FIELD_NUMBER = 5;
        private static final SystemDebug DEFAULT_INSTANCE = new SystemDebug();
        private static final Parser<SystemDebug> PARSER = new AbstractParser<SystemDebug>() { // from class: autel.protocol.SystemManagerMessage.SystemDebug.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemDebug m9532parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemDebug(codedInputStream, extensionRegistryLite);
            }
        };
        private int command_;
        private volatile Object parameter_;
        private int platform_;
        private volatile Object fullpath_;
        private int response_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemDebug$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemDebugOrBuilder {
            private int command_;
            private Object parameter_;
            private int platform_;
            private Object fullpath_;
            private int response_;

            public static final Descriptors.Descriptor getDescriptor() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemDebug_descriptor;
            }

            private Builder() {
                this.parameter_ = "";
                this.fullpath_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.parameter_ = "";
                this.fullpath_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemDebug_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemDebug.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9565clear() {
                super.clear();
                this.command_ = 0;
                this.parameter_ = "";
                this.platform_ = 0;
                this.fullpath_ = "";
                this.response_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemDebug_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemDebug m9567getDefaultInstanceForType() {
                return SystemDebug.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemDebug m9564build() throws UninitializedMessageException {
                SystemDebug systemDebugM9563buildPartial = m9563buildPartial();
                if (systemDebugM9563buildPartial.isInitialized()) {
                    return systemDebugM9563buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemDebugM9563buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemDebug m9563buildPartial() {
                SystemDebug systemDebug = new SystemDebug(this);
                systemDebug.command_ = this.command_;
                systemDebug.parameter_ = this.parameter_;
                systemDebug.platform_ = this.platform_;
                systemDebug.fullpath_ = this.fullpath_;
                systemDebug.response_ = this.response_;
                onBuilt();
                return systemDebug;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9570clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9554setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9553clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9552clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9551setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9550addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9559mergeFrom(Message message) {
                if (message instanceof SystemDebug) {
                    return mergeFrom((SystemDebug) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemDebug systemDebug) {
                if (systemDebug == SystemDebug.getDefaultInstance()) {
                    return this;
                }
                if (systemDebug.getCommand() != 0) {
                    setCommand(systemDebug.getCommand());
                }
                if (!systemDebug.getParameter().isEmpty()) {
                    this.parameter_ = systemDebug.parameter_;
                    onChanged();
                }
                if (systemDebug.getPlatform() != 0) {
                    setPlatform(systemDebug.getPlatform());
                }
                if (!systemDebug.getFullpath().isEmpty()) {
                    this.fullpath_ = systemDebug.fullpath_;
                    onChanged();
                }
                if (systemDebug.getResponse() != 0) {
                    setResponse(systemDebug.getResponse());
                }
                m9548mergeUnknownFields(((GeneratedMessageV3) systemDebug).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9568mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemDebug systemDebug = null;
                try {
                    try {
                        systemDebug = (SystemDebug) SystemDebug.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemDebug.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemDebug) null);
                    }
                }
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public int getCommand() {
                return this.command_;
            }

            public Builder setCommand(int i) {
                this.command_ = i;
                onChanged();
                return this;
            }

            public Builder clearCommand() {
                this.command_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public String getParameter() {
                Object obj = this.parameter_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.parameter_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public ByteString getParameterBytes() {
                Object obj = this.parameter_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.parameter_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setParameter(String str) {
                str.getClass();
                this.parameter_ = str;
                onChanged();
                return this;
            }

            public Builder clearParameter() {
                this.parameter_ = SystemDebug.getDefaultInstance().getParameter();
                onChanged();
                return this;
            }

            public Builder setParameterBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.parameter_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public int getPlatform() {
                return this.platform_;
            }

            public Builder setPlatform(int i) {
                this.platform_ = i;
                onChanged();
                return this;
            }

            public Builder clearPlatform() {
                this.platform_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public String getFullpath() {
                Object obj = this.fullpath_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.fullpath_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public ByteString getFullpathBytes() {
                Object obj = this.fullpath_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.fullpath_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFullpath(String str) {
                str.getClass();
                this.fullpath_ = str;
                onChanged();
                return this;
            }

            public Builder clearFullpath() {
                this.fullpath_ = SystemDebug.getDefaultInstance().getFullpath();
                onChanged();
                return this;
            }

            public Builder setFullpathBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.fullpath_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
            public int getResponse() {
                return this.response_;
            }

            public Builder setResponse(int i) {
                this.response_ = i;
                onChanged();
                return this;
            }

            public Builder clearResponse() {
                this.response_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9549setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9548mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemDebug(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemDebug() {
            this.memoizedIsInitialized = (byte) -1;
            this.parameter_ = "";
            this.fullpath_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private SystemDebug(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.command_ = codedInputStream.readInt32();
                            } else if (tag == 18) {
                                this.parameter_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 24) {
                                this.platform_ = codedInputStream.readInt32();
                            } else if (tag == 34) {
                                this.fullpath_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 40) {
                                this.response_ = codedInputStream.readInt32();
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
            return SystemManagerMessage.internal_static_autel_protocol_SystemDebug_descriptor;
        }

        public static SystemDebug parseFrom(ByteBuffer byteBuffer) {
            return (SystemDebug) PARSER.parseFrom(byteBuffer);
        }

        public static SystemDebug parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemDebug) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemDebug parseFrom(ByteString byteString) {
            return (SystemDebug) PARSER.parseFrom(byteString);
        }

        public static SystemDebug parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemDebug) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemDebug parseFrom(byte[] bArr) {
            return (SystemDebug) PARSER.parseFrom(bArr);
        }

        public static SystemDebug parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemDebug) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemDebug parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemDebug parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemDebug parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemDebug parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemDebug parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemDebug parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9528toBuilder();
        }

        public static Builder newBuilder(SystemDebug systemDebug) {
            return DEFAULT_INSTANCE.m9528toBuilder().mergeFrom(systemDebug);
        }

        public static SystemDebug getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemDebug> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemDebug();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemDebug_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemDebug.class, Builder.class);
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public int getCommand() {
            return this.command_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public String getParameter() {
            Object obj = this.parameter_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.parameter_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public ByteString getParameterBytes() {
            Object obj = this.parameter_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.parameter_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public int getPlatform() {
            return this.platform_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public String getFullpath() {
            Object obj = this.fullpath_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fullpath_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public ByteString getFullpathBytes() {
            Object obj = this.fullpath_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.fullpath_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemDebugOrBuilder
        public int getResponse() {
            return this.response_;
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
            int i = this.command_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.parameter_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.parameter_);
            }
            int i2 = this.platform_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.fullpath_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.fullpath_);
            }
            int i3 = this.response_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(5, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.command_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.parameter_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.parameter_);
            }
            int i3 = this.platform_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i3) + iComputeInt32Size;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.fullpath_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.fullpath_);
            }
            int i4 = this.response_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i4) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemDebug)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemDebug systemDebug = (SystemDebug) obj;
            return getCommand() == systemDebug.getCommand() && getParameter().equals(systemDebug.getParameter()) && getPlatform() == systemDebug.getPlatform() && getFullpath().equals(systemDebug.getFullpath()) && getResponse() == systemDebug.getResponse() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemDebug).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getResponse() + ((((getFullpath().hashCode() + ((((getPlatform() + ((((getParameter().hashCode() + ((((getCommand() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9529newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9528toBuilder() {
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
        public Builder m9525newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemDebug> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemDebug m9531getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemDebugOrBuilder.class */
    public interface SystemDebugOrBuilder extends MessageOrBuilder {
        int getCommand();

        String getParameter();

        ByteString getParameterBytes();

        int getPlatform();

        String getFullpath();

        ByteString getFullpathBytes();

        int getResponse();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemManageWorkStatus.class */
    public static final class SystemManageWorkStatus extends GeneratedMessageV3 implements SystemManageWorkStatusOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PLATFORM_FIELD_NUMBER = 1;
        public static final int SYSTEM_WORK_MODE_FIELD_NUMBER = 2;
        private static final SystemManageWorkStatus DEFAULT_INSTANCE = new SystemManageWorkStatus();
        private static final Parser<SystemManageWorkStatus> PARSER = new AbstractParser<SystemManageWorkStatus>() { // from class: autel.protocol.SystemManagerMessage.SystemManageWorkStatus.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemManageWorkStatus m9579parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemManageWorkStatus(codedInputStream, extensionRegistryLite);
            }
        };
        private int platform_;
        private int systemWorkMode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemManageWorkStatus$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemManageWorkStatusOrBuilder {
            private int platform_;
            private int systemWorkMode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemManageWorkStatus_descriptor;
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
                return SystemManagerMessage.internal_static_autel_protocol_SystemManageWorkStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemManageWorkStatus.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9612clear() {
                super.clear();
                this.platform_ = 0;
                this.systemWorkMode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemManageWorkStatus_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemManageWorkStatus m9614getDefaultInstanceForType() {
                return SystemManageWorkStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemManageWorkStatus m9611build() throws UninitializedMessageException {
                SystemManageWorkStatus systemManageWorkStatusM9610buildPartial = m9610buildPartial();
                if (systemManageWorkStatusM9610buildPartial.isInitialized()) {
                    return systemManageWorkStatusM9610buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemManageWorkStatusM9610buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemManageWorkStatus m9610buildPartial() {
                SystemManageWorkStatus systemManageWorkStatus = new SystemManageWorkStatus(this);
                systemManageWorkStatus.platform_ = this.platform_;
                systemManageWorkStatus.systemWorkMode_ = this.systemWorkMode_;
                onBuilt();
                return systemManageWorkStatus;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9617clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9601setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9600clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9599clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9598setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9597addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9606mergeFrom(Message message) {
                if (message instanceof SystemManageWorkStatus) {
                    return mergeFrom((SystemManageWorkStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemManageWorkStatus systemManageWorkStatus) {
                if (systemManageWorkStatus == SystemManageWorkStatus.getDefaultInstance()) {
                    return this;
                }
                if (systemManageWorkStatus.getPlatform() != 0) {
                    setPlatform(systemManageWorkStatus.getPlatform());
                }
                if (systemManageWorkStatus.getSystemWorkMode() != 0) {
                    setSystemWorkMode(systemManageWorkStatus.getSystemWorkMode());
                }
                m9595mergeUnknownFields(((GeneratedMessageV3) systemManageWorkStatus).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9615mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemManageWorkStatus systemManageWorkStatus = null;
                try {
                    try {
                        systemManageWorkStatus = (SystemManageWorkStatus) SystemManageWorkStatus.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemManageWorkStatus.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemManageWorkStatus) null);
                    }
                }
            }

            @Override // autel.protocol.SystemManagerMessage.SystemManageWorkStatusOrBuilder
            public int getPlatform() {
                return this.platform_;
            }

            public Builder setPlatform(int i) {
                this.platform_ = i;
                onChanged();
                return this;
            }

            public Builder clearPlatform() {
                this.platform_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemManageWorkStatusOrBuilder
            public int getSystemWorkMode() {
                return this.systemWorkMode_;
            }

            public Builder setSystemWorkMode(int i) {
                this.systemWorkMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearSystemWorkMode() {
                this.systemWorkMode_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9596setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9595mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemManageWorkStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemManageWorkStatus() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private SystemManageWorkStatus(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.platform_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.systemWorkMode_ = codedInputStream.readInt32();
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
            return SystemManagerMessage.internal_static_autel_protocol_SystemManageWorkStatus_descriptor;
        }

        public static SystemManageWorkStatus parseFrom(ByteBuffer byteBuffer) {
            return (SystemManageWorkStatus) PARSER.parseFrom(byteBuffer);
        }

        public static SystemManageWorkStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemManageWorkStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemManageWorkStatus parseFrom(ByteString byteString) {
            return (SystemManageWorkStatus) PARSER.parseFrom(byteString);
        }

        public static SystemManageWorkStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemManageWorkStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemManageWorkStatus parseFrom(byte[] bArr) {
            return (SystemManageWorkStatus) PARSER.parseFrom(bArr);
        }

        public static SystemManageWorkStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemManageWorkStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemManageWorkStatus parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemManageWorkStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemManageWorkStatus parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemManageWorkStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemManageWorkStatus parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemManageWorkStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9575toBuilder();
        }

        public static Builder newBuilder(SystemManageWorkStatus systemManageWorkStatus) {
            return DEFAULT_INSTANCE.m9575toBuilder().mergeFrom(systemManageWorkStatus);
        }

        public static SystemManageWorkStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemManageWorkStatus> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemManageWorkStatus();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemManageWorkStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemManageWorkStatus.class, Builder.class);
        }

        @Override // autel.protocol.SystemManagerMessage.SystemManageWorkStatusOrBuilder
        public int getPlatform() {
            return this.platform_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemManageWorkStatusOrBuilder
        public int getSystemWorkMode() {
            return this.systemWorkMode_;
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
            int i = this.platform_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.systemWorkMode_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.platform_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.systemWorkMode_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemManageWorkStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemManageWorkStatus systemManageWorkStatus = (SystemManageWorkStatus) obj;
            return getPlatform() == systemManageWorkStatus.getPlatform() && getSystemWorkMode() == systemManageWorkStatus.getSystemWorkMode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemManageWorkStatus).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getSystemWorkMode() + ((((getPlatform() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9576newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9575toBuilder() {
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
        public Builder m9572newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemManageWorkStatus> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemManageWorkStatus m9578getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemManageWorkStatusOrBuilder.class */
    public interface SystemManageWorkStatusOrBuilder extends MessageOrBuilder {
        int getPlatform();

        int getSystemWorkMode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataAtom.class */
    public static final class SystemStatusDataAtom extends GeneratedMessageV3 implements SystemStatusDataAtomOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PLATFORM_FIELD_NUMBER = 1;
        public static final int CORE_TYPE_FIELD_NUMBER = 2;
        public static final int CORE_INDEX_FIELD_NUMBER = 3;
        public static final int DATA_FIELD_NUMBER = 4;
        private static final SystemStatusDataAtom DEFAULT_INSTANCE = new SystemStatusDataAtom();
        private static final Parser<SystemStatusDataAtom> PARSER = new AbstractParser<SystemStatusDataAtom>() { // from class: autel.protocol.SystemManagerMessage.SystemStatusDataAtom.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemStatusDataAtom m9626parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemStatusDataAtom(codedInputStream, extensionRegistryLite);
            }
        };
        private int platform_;
        private int coreType_;
        private int coreIndex_;
        private Internal.FloatList data_;
        private int dataMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataAtom$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemStatusDataAtomOrBuilder {
            private int bitField0_;
            private int platform_;
            private int coreType_;
            private int coreIndex_;
            private Internal.FloatList data_;

            public static final Descriptors.Descriptor getDescriptor() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataAtom_descriptor;
            }

            private Builder() {
                this.data_ = GeneratedMessageV3.emptyFloatList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.data_ = GeneratedMessageV3.emptyFloatList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureDataIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.data_ = GeneratedMessageV3.mutableCopy(this.data_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataAtom_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemStatusDataAtom.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9659clear() {
                super.clear();
                this.platform_ = 0;
                this.coreType_ = 0;
                this.coreIndex_ = 0;
                this.data_ = GeneratedMessageV3.emptyFloatList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataAtom_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataAtom m9661getDefaultInstanceForType() {
                return SystemStatusDataAtom.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataAtom m9658build() throws UninitializedMessageException {
                SystemStatusDataAtom systemStatusDataAtomM9657buildPartial = m9657buildPartial();
                if (systemStatusDataAtomM9657buildPartial.isInitialized()) {
                    return systemStatusDataAtomM9657buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemStatusDataAtomM9657buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataAtom m9657buildPartial() {
                SystemStatusDataAtom systemStatusDataAtom = new SystemStatusDataAtom(this);
                int i = this.bitField0_;
                systemStatusDataAtom.platform_ = this.platform_;
                systemStatusDataAtom.coreType_ = this.coreType_;
                systemStatusDataAtom.coreIndex_ = this.coreIndex_;
                if ((i & 1) != 0) {
                    this.data_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                systemStatusDataAtom.data_ = this.data_;
                onBuilt();
                return systemStatusDataAtom;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9664clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9648setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9647clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9646clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9645setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9644addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9653mergeFrom(Message message) {
                if (message instanceof SystemStatusDataAtom) {
                    return mergeFrom((SystemStatusDataAtom) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemStatusDataAtom systemStatusDataAtom) {
                if (systemStatusDataAtom == SystemStatusDataAtom.getDefaultInstance()) {
                    return this;
                }
                if (systemStatusDataAtom.getPlatform() != 0) {
                    setPlatform(systemStatusDataAtom.getPlatform());
                }
                if (systemStatusDataAtom.getCoreType() != 0) {
                    setCoreType(systemStatusDataAtom.getCoreType());
                }
                if (systemStatusDataAtom.getCoreIndex() != 0) {
                    setCoreIndex(systemStatusDataAtom.getCoreIndex());
                }
                if (!systemStatusDataAtom.data_.isEmpty()) {
                    if (this.data_.isEmpty()) {
                        this.data_ = systemStatusDataAtom.data_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDataIsMutable();
                        this.data_.addAll(systemStatusDataAtom.data_);
                    }
                    onChanged();
                }
                m9642mergeUnknownFields(((GeneratedMessageV3) systemStatusDataAtom).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9662mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemStatusDataAtom systemStatusDataAtom = null;
                try {
                    try {
                        systemStatusDataAtom = (SystemStatusDataAtom) SystemStatusDataAtom.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemStatusDataAtom.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemStatusDataAtom) null);
                    }
                }
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public int getPlatform() {
                return this.platform_;
            }

            public Builder setPlatform(int i) {
                this.platform_ = i;
                onChanged();
                return this;
            }

            public Builder clearPlatform() {
                this.platform_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public int getCoreType() {
                return this.coreType_;
            }

            public Builder setCoreType(int i) {
                this.coreType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCoreType() {
                this.coreType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public int getCoreIndex() {
                return this.coreIndex_;
            }

            public Builder setCoreIndex(int i) {
                this.coreIndex_ = i;
                onChanged();
                return this;
            }

            public Builder clearCoreIndex() {
                this.coreIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public List<Float> getDataList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.data_) : this.data_;
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public int getDataCount() {
                return this.data_.size();
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
            public float getData(int i) {
                return this.data_.getFloat(i);
            }

            public Builder setData(int i, float f) {
                ensureDataIsMutable();
                this.data_.setFloat(i, f);
                onChanged();
                return this;
            }

            public Builder addData(float f) {
                ensureDataIsMutable();
                this.data_.addFloat(f);
                onChanged();
                return this;
            }

            public Builder addAllData(Iterable<? extends Float> iterable) {
                ensureDataIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.data_);
                onChanged();
                return this;
            }

            public Builder clearData() {
                this.data_ = GeneratedMessageV3.emptyFloatList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9643setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9642mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemStatusDataAtom(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.dataMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemStatusDataAtom() {
            this.dataMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.data_ = GeneratedMessageV3.emptyFloatList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private SystemStatusDataAtom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                InvalidProtocolBufferException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.platform_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.coreType_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.coreIndex_ = codedInputStream.readInt32();
                            } else if (tag == 34) {
                                boolean z3 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z3 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z4 = z;
                                    this.data_ = GeneratedMessageV3.newFloatList();
                                    z = z4 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.data_.addFloat(codedInputStream.readFloat());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag == 37) {
                                if (!(z & true)) {
                                    boolean z5 = z;
                                    this.data_ = GeneratedMessageV3.newFloatList();
                                    z = z5 | true;
                                }
                                this.data_.addFloat(codedInputStream.readFloat());
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw tag.setUnfinishedMessage(e);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.data_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.data_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataAtom_descriptor;
        }

        public static SystemStatusDataAtom parseFrom(ByteBuffer byteBuffer) {
            return (SystemStatusDataAtom) PARSER.parseFrom(byteBuffer);
        }

        public static SystemStatusDataAtom parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataAtom) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemStatusDataAtom parseFrom(ByteString byteString) {
            return (SystemStatusDataAtom) PARSER.parseFrom(byteString);
        }

        public static SystemStatusDataAtom parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataAtom) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemStatusDataAtom parseFrom(byte[] bArr) {
            return (SystemStatusDataAtom) PARSER.parseFrom(bArr);
        }

        public static SystemStatusDataAtom parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataAtom) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemStatusDataAtom parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemStatusDataAtom parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemStatusDataAtom parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemStatusDataAtom parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemStatusDataAtom parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemStatusDataAtom parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9622toBuilder();
        }

        public static Builder newBuilder(SystemStatusDataAtom systemStatusDataAtom) {
            return DEFAULT_INSTANCE.m9622toBuilder().mergeFrom(systemStatusDataAtom);
        }

        public static SystemStatusDataAtom getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemStatusDataAtom> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemStatusDataAtom();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataAtom_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemStatusDataAtom.class, Builder.class);
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public int getPlatform() {
            return this.platform_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public int getCoreType() {
            return this.coreType_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public int getCoreIndex() {
            return this.coreIndex_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public List<Float> getDataList() {
            return this.data_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public int getDataCount() {
            return this.data_.size();
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataAtomOrBuilder
        public float getData(int i) {
            return this.data_.getFloat(i);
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
            getSerializedSize();
            int i = this.platform_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.coreType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.coreIndex_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            if (getDataList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(34);
                codedOutputStream.writeUInt32NoTag(this.dataMemoizedSerializedSize);
            }
            for (int i4 = 0; i4 < this.data_.size(); i4++) {
                codedOutputStream.writeFloatNoTag(this.data_.getFloat(i4));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.platform_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.coreType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.coreIndex_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int size = getDataList().size() * 4;
            int iComputeInt32SizeNoTag = iComputeInt32Size + size;
            if (!getDataList().isEmpty()) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(size) + iComputeInt32SizeNoTag + 1;
            }
            this.dataMemoizedSerializedSize = size;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemStatusDataAtom)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemStatusDataAtom systemStatusDataAtom = (SystemStatusDataAtom) obj;
            return getPlatform() == systemStatusDataAtom.getPlatform() && getCoreType() == systemStatusDataAtom.getCoreType() && getCoreIndex() == systemStatusDataAtom.getCoreIndex() && getDataList().equals(systemStatusDataAtom.getDataList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemStatusDataAtom).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int coreIndex = getCoreIndex() + ((((getCoreType() + ((((getPlatform() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
            if (getDataCount() > 0) {
                coreIndex = getDataList().hashCode() + b.a(coreIndex, 37, 4, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (coreIndex * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9623newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9622toBuilder() {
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
        public Builder m9619newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemStatusDataAtom> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemStatusDataAtom m9625getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataAtomOrBuilder.class */
    public interface SystemStatusDataAtomOrBuilder extends MessageOrBuilder {
        int getPlatform();

        int getCoreType();

        int getCoreIndex();

        List<Float> getDataList();

        int getDataCount();

        float getData(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataReport.class */
    public static final class SystemStatusDataReport extends GeneratedMessageV3 implements SystemStatusDataReportOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SYSTEMSTATUSDATAATOM_FIELD_NUMBER = 1;
        private static final SystemStatusDataReport DEFAULT_INSTANCE = new SystemStatusDataReport();
        private static final Parser<SystemStatusDataReport> PARSER = new AbstractParser<SystemStatusDataReport>() { // from class: autel.protocol.SystemManagerMessage.SystemStatusDataReport.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemStatusDataReport m9673parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemStatusDataReport(codedInputStream, extensionRegistryLite);
            }
        };
        private List<SystemStatusDataAtom> systemStatusDataAtom_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataReport$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemStatusDataReportOrBuilder {
            private int bitField0_;
            private List<SystemStatusDataAtom> systemStatusDataAtom_;
            private RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> systemStatusDataAtomBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataReport_descriptor;
            }

            private Builder() {
                this.systemStatusDataAtom_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.systemStatusDataAtom_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getSystemStatusDataAtomFieldBuilder();
                }
            }

            private void ensureSystemStatusDataAtomIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.systemStatusDataAtom_ = new ArrayList(this.systemStatusDataAtom_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> getSystemStatusDataAtomFieldBuilder() {
                if (this.systemStatusDataAtomBuilder_ == null) {
                    this.systemStatusDataAtomBuilder_ = new RepeatedFieldBuilderV3<>(this.systemStatusDataAtom_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.systemStatusDataAtom_ = null;
                }
                return this.systemStatusDataAtomBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataReport_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemStatusDataReport.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9706clear() {
                super.clear();
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.systemStatusDataAtom_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataReport_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataReport m9708getDefaultInstanceForType() {
                return SystemStatusDataReport.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataReport m9705build() throws UninitializedMessageException {
                SystemStatusDataReport systemStatusDataReportM9704buildPartial = m9704buildPartial();
                if (systemStatusDataReportM9704buildPartial.isInitialized()) {
                    return systemStatusDataReportM9704buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemStatusDataReportM9704buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemStatusDataReport m9704buildPartial() {
                SystemStatusDataReport systemStatusDataReport = new SystemStatusDataReport(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.systemStatusDataAtom_ = Collections.unmodifiableList(this.systemStatusDataAtom_);
                        this.bitField0_ &= -2;
                    }
                    systemStatusDataReport.systemStatusDataAtom_ = this.systemStatusDataAtom_;
                } else {
                    systemStatusDataReport.systemStatusDataAtom_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return systemStatusDataReport;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9711clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9695setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9694clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9693clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9692setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9691addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9700mergeFrom(Message message) {
                if (message instanceof SystemStatusDataReport) {
                    return mergeFrom((SystemStatusDataReport) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemStatusDataReport systemStatusDataReport) {
                if (systemStatusDataReport == SystemStatusDataReport.getDefaultInstance()) {
                    return this;
                }
                if (this.systemStatusDataAtomBuilder_ == null) {
                    if (!systemStatusDataReport.systemStatusDataAtom_.isEmpty()) {
                        if (this.systemStatusDataAtom_.isEmpty()) {
                            this.systemStatusDataAtom_ = systemStatusDataReport.systemStatusDataAtom_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureSystemStatusDataAtomIsMutable();
                            this.systemStatusDataAtom_.addAll(systemStatusDataReport.systemStatusDataAtom_);
                        }
                        onChanged();
                    }
                } else if (!systemStatusDataReport.systemStatusDataAtom_.isEmpty()) {
                    if (this.systemStatusDataAtomBuilder_.isEmpty()) {
                        this.systemStatusDataAtomBuilder_.dispose();
                        this.systemStatusDataAtomBuilder_ = null;
                        this.systemStatusDataAtom_ = systemStatusDataReport.systemStatusDataAtom_;
                        this.bitField0_ &= -2;
                        this.systemStatusDataAtomBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getSystemStatusDataAtomFieldBuilder() : null;
                    } else {
                        this.systemStatusDataAtomBuilder_.addAllMessages(systemStatusDataReport.systemStatusDataAtom_);
                    }
                }
                m9689mergeUnknownFields(((GeneratedMessageV3) systemStatusDataReport).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9709mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemStatusDataReport systemStatusDataReport = null;
                try {
                    try {
                        systemStatusDataReport = (SystemStatusDataReport) SystemStatusDataReport.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemStatusDataReport.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemStatusDataReport) null);
                    }
                }
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
            public List<SystemStatusDataAtom> getSystemStatusDataAtomList() {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.systemStatusDataAtom_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
            public int getSystemStatusDataAtomCount() {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                return repeatedFieldBuilderV3 == null ? this.systemStatusDataAtom_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
            public SystemStatusDataAtom getSystemStatusDataAtom(int i) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                return repeatedFieldBuilderV3 == null ? this.systemStatusDataAtom_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setSystemStatusDataAtom(int i, SystemStatusDataAtom systemStatusDataAtom) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    systemStatusDataAtom.getClass();
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.set(i, systemStatusDataAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, systemStatusDataAtom);
                }
                return this;
            }

            public Builder setSystemStatusDataAtom(int i, SystemStatusDataAtom.Builder builder) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.set(i, builder.m9658build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m9658build());
                }
                return this;
            }

            public Builder addSystemStatusDataAtom(SystemStatusDataAtom systemStatusDataAtom) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    systemStatusDataAtom.getClass();
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.add(systemStatusDataAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(systemStatusDataAtom);
                }
                return this;
            }

            public Builder addSystemStatusDataAtom(int i, SystemStatusDataAtom systemStatusDataAtom) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    systemStatusDataAtom.getClass();
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.add(i, systemStatusDataAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, systemStatusDataAtom);
                }
                return this;
            }

            public Builder addSystemStatusDataAtom(SystemStatusDataAtom.Builder builder) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.add(builder.m9658build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m9658build());
                }
                return this;
            }

            public Builder addSystemStatusDataAtom(int i, SystemStatusDataAtom.Builder builder) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.add(i, builder.m9658build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m9658build());
                }
                return this;
            }

            public Builder addAllSystemStatusDataAtom(Iterable<? extends SystemStatusDataAtom> iterable) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSystemStatusDataAtomIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.systemStatusDataAtom_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearSystemStatusDataAtom() {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.systemStatusDataAtom_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeSystemStatusDataAtom(int i) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSystemStatusDataAtomIsMutable();
                    this.systemStatusDataAtom_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public SystemStatusDataAtom.Builder getSystemStatusDataAtomBuilder(int i) {
                return getSystemStatusDataAtomFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
            public SystemStatusDataAtomOrBuilder getSystemStatusDataAtomOrBuilder(int i) {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                return repeatedFieldBuilderV3 == null ? this.systemStatusDataAtom_.get(i) : (SystemStatusDataAtomOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
            public List<? extends SystemStatusDataAtomOrBuilder> getSystemStatusDataAtomOrBuilderList() {
                RepeatedFieldBuilderV3<SystemStatusDataAtom, SystemStatusDataAtom.Builder, SystemStatusDataAtomOrBuilder> repeatedFieldBuilderV3 = this.systemStatusDataAtomBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.systemStatusDataAtom_);
            }

            public SystemStatusDataAtom.Builder addSystemStatusDataAtomBuilder() {
                return getSystemStatusDataAtomFieldBuilder().addBuilder(SystemStatusDataAtom.getDefaultInstance());
            }

            public SystemStatusDataAtom.Builder addSystemStatusDataAtomBuilder(int i) {
                return getSystemStatusDataAtomFieldBuilder().addBuilder(i, SystemStatusDataAtom.getDefaultInstance());
            }

            public List<SystemStatusDataAtom.Builder> getSystemStatusDataAtomBuilderList() {
                return getSystemStatusDataAtomFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9690setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9689mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemStatusDataReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemStatusDataReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.systemStatusDataAtom_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private SystemStatusDataReport(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.systemStatusDataAtom_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.systemStatusDataAtom_.add((SystemStatusDataAtom) codedInputStream.readMessage(SystemStatusDataAtom.parser(), extensionRegistryLite));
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
                        this.systemStatusDataAtom_ = Collections.unmodifiableList(this.systemStatusDataAtom_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.systemStatusDataAtom_ = Collections.unmodifiableList(this.systemStatusDataAtom_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataReport_descriptor;
        }

        public static SystemStatusDataReport parseFrom(ByteBuffer byteBuffer) {
            return (SystemStatusDataReport) PARSER.parseFrom(byteBuffer);
        }

        public static SystemStatusDataReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataReport) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemStatusDataReport parseFrom(ByteString byteString) {
            return (SystemStatusDataReport) PARSER.parseFrom(byteString);
        }

        public static SystemStatusDataReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataReport) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemStatusDataReport parseFrom(byte[] bArr) {
            return (SystemStatusDataReport) PARSER.parseFrom(bArr);
        }

        public static SystemStatusDataReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemStatusDataReport) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemStatusDataReport parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemStatusDataReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemStatusDataReport parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemStatusDataReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemStatusDataReport parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemStatusDataReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9669toBuilder();
        }

        public static Builder newBuilder(SystemStatusDataReport systemStatusDataReport) {
            return DEFAULT_INSTANCE.m9669toBuilder().mergeFrom(systemStatusDataReport);
        }

        public static SystemStatusDataReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemStatusDataReport> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemStatusDataReport();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemManagerMessage.internal_static_autel_protocol_SystemStatusDataReport_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemStatusDataReport.class, Builder.class);
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
        public List<SystemStatusDataAtom> getSystemStatusDataAtomList() {
            return this.systemStatusDataAtom_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
        public List<? extends SystemStatusDataAtomOrBuilder> getSystemStatusDataAtomOrBuilderList() {
            return this.systemStatusDataAtom_;
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
        public int getSystemStatusDataAtomCount() {
            return this.systemStatusDataAtom_.size();
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
        public SystemStatusDataAtom getSystemStatusDataAtom(int i) {
            return this.systemStatusDataAtom_.get(i);
        }

        @Override // autel.protocol.SystemManagerMessage.SystemStatusDataReportOrBuilder
        public SystemStatusDataAtomOrBuilder getSystemStatusDataAtomOrBuilder(int i) {
            return this.systemStatusDataAtom_.get(i);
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
            for (int i = 0; i < this.systemStatusDataAtom_.size(); i++) {
                codedOutputStream.writeMessage(1, this.systemStatusDataAtom_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.systemStatusDataAtom_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.systemStatusDataAtom_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemStatusDataReport)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemStatusDataReport systemStatusDataReport = (SystemStatusDataReport) obj;
            return getSystemStatusDataAtomList().equals(systemStatusDataReport.getSystemStatusDataAtomList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemStatusDataReport).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getSystemStatusDataAtomCount() > 0) {
                iHashCode = getSystemStatusDataAtomList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9670newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9669toBuilder() {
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
        public Builder m9666newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemStatusDataReport> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemStatusDataReport m9672getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/SystemManagerMessage$SystemStatusDataReportOrBuilder.class */
    public interface SystemStatusDataReportOrBuilder extends MessageOrBuilder {
        List<SystemStatusDataAtom> getSystemStatusDataAtomList();

        SystemStatusDataAtom getSystemStatusDataAtom(int i);

        int getSystemStatusDataAtomCount();

        List<? extends SystemStatusDataAtomOrBuilder> getSystemStatusDataAtomOrBuilderList();

        SystemStatusDataAtomOrBuilder getSystemStatusDataAtomOrBuilder(int i);
    }

    private SystemManagerMessage() {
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
        internal_static_autel_protocol_SystemDebug_descriptor = descriptor2;
        internal_static_autel_protocol_SystemDebug_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Command", "Parameter", "Platform", "Fullpath", "Response"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_SystemStatusDataReport_descriptor = descriptor3;
        internal_static_autel_protocol_SystemStatusDataReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"SystemStatusDataAtom"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_SystemStatusDataAtom_descriptor = descriptor4;
        internal_static_autel_protocol_SystemStatusDataAtom_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Platform", "CoreType", "CoreIndex", "Data"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_SystemManageWorkStatus_descriptor = descriptor5;
        internal_static_autel_protocol_SystemManageWorkStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Platform", "SystemWorkMode"});
    }
}
