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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass.class */
public final class LampLanguageCommandOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_LampLanguageCommand_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_LampLanguageCommand_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019LampLanguageCommand.proto\u0012\u000eautel.protocol\"0\n\u0013LampLanguageCommand\u0012\f\n\u0004type\u0018\u0001 \u0001(\r\u0012\u000b\n\u0003cmd\u0018\u0002 \u0001(\r*{\n\u0012LAMP_LANGUAGE_TYPE\u0012\u001d\n\u0019TYPE_LAMP_LANGUAGE_UNKNOW\u0010��\u0012\u001e\n\u001aTYPE_GET_LOG_LAMP_LANGUAGE\u0010\u0001\u0012&\n\"TYPE_UPGRADE_SERVICE_LAMP_LANGUAGE\u0010\u0002*Z\n\u0013LAMPLNG_GET_LOG_CMD\u0012 \n\u001cLAMPLNG_GET_LOG_COMMAND_STOP\u0010��\u0012!\n\u001dLAMPLNG_GET_LOG_COMMAND_START\u0010\u0001*Ì\u0001\n\u001bLAMPLNG_UPGRADE_SERVICE_CMD\u0012)\n%LAMPLNG_UPGRADE_SERVICE_COMMAND_CLOSE\u0010��\u0012)\n%LAMPLNG_UPGRADE_SERVICE_COMMAND_START\u0010\u0001\u0012+\n'LAMPLNG_UPGRADE_SERVICE_COMMAND_SUCCESS\u0010\u0002\u0012*\n&LAMPLNG_UPGRADE_SERVICE_COMMAND_FAILED\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LAMPLNG_GET_LOG_CMD.class */
    public enum LAMPLNG_GET_LOG_CMD implements ProtocolMessageEnum {
        LAMPLNG_GET_LOG_COMMAND_STOP(0),
        LAMPLNG_GET_LOG_COMMAND_START(1),
        UNRECOGNIZED(-1);

        public static final int LAMPLNG_GET_LOG_COMMAND_STOP_VALUE = 0;
        public static final int LAMPLNG_GET_LOG_COMMAND_START_VALUE = 1;
        private static final Internal.EnumLiteMap<LAMPLNG_GET_LOG_CMD> internalValueMap = new Internal.EnumLiteMap<LAMPLNG_GET_LOG_CMD>() { // from class: autel.protocol.LampLanguageCommandOuterClass.LAMPLNG_GET_LOG_CMD.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public LAMPLNG_GET_LOG_CMD m6310findValueByNumber(int i) {
                return LAMPLNG_GET_LOG_CMD.forNumber(i);
            }
        };
        private static final LAMPLNG_GET_LOG_CMD[] VALUES = values();
        private final int value;

        @Deprecated
        public static LAMPLNG_GET_LOG_CMD valueOf(int i) {
            return forNumber(i);
        }

        public static LAMPLNG_GET_LOG_CMD forNumber(int i) {
            if (i == 0) {
                return LAMPLNG_GET_LOG_COMMAND_STOP;
            }
            if (i != 1) {
                return null;
            }
            return LAMPLNG_GET_LOG_COMMAND_START;
        }

        public static Internal.EnumLiteMap<LAMPLNG_GET_LOG_CMD> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) LampLanguageCommandOuterClass.getDescriptor().getEnumTypes().get(1);
        }

        public static LAMPLNG_GET_LOG_CMD valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LAMPLNG_GET_LOG_CMD(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LAMPLNG_UPGRADE_SERVICE_CMD.class */
    public enum LAMPLNG_UPGRADE_SERVICE_CMD implements ProtocolMessageEnum {
        LAMPLNG_UPGRADE_SERVICE_COMMAND_CLOSE(0),
        LAMPLNG_UPGRADE_SERVICE_COMMAND_START(1),
        LAMPLNG_UPGRADE_SERVICE_COMMAND_SUCCESS(2),
        LAMPLNG_UPGRADE_SERVICE_COMMAND_FAILED(3),
        UNRECOGNIZED(-1);

        public static final int LAMPLNG_UPGRADE_SERVICE_COMMAND_CLOSE_VALUE = 0;
        public static final int LAMPLNG_UPGRADE_SERVICE_COMMAND_START_VALUE = 1;
        public static final int LAMPLNG_UPGRADE_SERVICE_COMMAND_SUCCESS_VALUE = 2;
        public static final int LAMPLNG_UPGRADE_SERVICE_COMMAND_FAILED_VALUE = 3;
        private static final Internal.EnumLiteMap<LAMPLNG_UPGRADE_SERVICE_CMD> internalValueMap = new Internal.EnumLiteMap<LAMPLNG_UPGRADE_SERVICE_CMD>() { // from class: autel.protocol.LampLanguageCommandOuterClass.LAMPLNG_UPGRADE_SERVICE_CMD.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public LAMPLNG_UPGRADE_SERVICE_CMD m6312findValueByNumber(int i) {
                return LAMPLNG_UPGRADE_SERVICE_CMD.forNumber(i);
            }
        };
        private static final LAMPLNG_UPGRADE_SERVICE_CMD[] VALUES = values();
        private final int value;

        @Deprecated
        public static LAMPLNG_UPGRADE_SERVICE_CMD valueOf(int i) {
            return forNumber(i);
        }

        public static LAMPLNG_UPGRADE_SERVICE_CMD forNumber(int i) {
            switch (i) {
                case 0:
                    return LAMPLNG_UPGRADE_SERVICE_COMMAND_CLOSE;
                case 1:
                    return LAMPLNG_UPGRADE_SERVICE_COMMAND_START;
                case 2:
                    return LAMPLNG_UPGRADE_SERVICE_COMMAND_SUCCESS;
                case 3:
                    return LAMPLNG_UPGRADE_SERVICE_COMMAND_FAILED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<LAMPLNG_UPGRADE_SERVICE_CMD> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) LampLanguageCommandOuterClass.getDescriptor().getEnumTypes().get(2);
        }

        public static LAMPLNG_UPGRADE_SERVICE_CMD valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LAMPLNG_UPGRADE_SERVICE_CMD(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LAMP_LANGUAGE_TYPE.class */
    public enum LAMP_LANGUAGE_TYPE implements ProtocolMessageEnum {
        TYPE_LAMP_LANGUAGE_UNKNOW(0),
        TYPE_GET_LOG_LAMP_LANGUAGE(1),
        TYPE_UPGRADE_SERVICE_LAMP_LANGUAGE(2),
        UNRECOGNIZED(-1);

        public static final int TYPE_LAMP_LANGUAGE_UNKNOW_VALUE = 0;
        public static final int TYPE_GET_LOG_LAMP_LANGUAGE_VALUE = 1;
        public static final int TYPE_UPGRADE_SERVICE_LAMP_LANGUAGE_VALUE = 2;
        private static final Internal.EnumLiteMap<LAMP_LANGUAGE_TYPE> internalValueMap = new Internal.EnumLiteMap<LAMP_LANGUAGE_TYPE>() { // from class: autel.protocol.LampLanguageCommandOuterClass.LAMP_LANGUAGE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public LAMP_LANGUAGE_TYPE m6314findValueByNumber(int i) {
                return LAMP_LANGUAGE_TYPE.forNumber(i);
            }
        };
        private static final LAMP_LANGUAGE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static LAMP_LANGUAGE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static LAMP_LANGUAGE_TYPE forNumber(int i) {
            if (i == 0) {
                return TYPE_LAMP_LANGUAGE_UNKNOW;
            }
            if (i == 1) {
                return TYPE_GET_LOG_LAMP_LANGUAGE;
            }
            if (i != 2) {
                return null;
            }
            return TYPE_UPGRADE_SERVICE_LAMP_LANGUAGE;
        }

        public static Internal.EnumLiteMap<LAMP_LANGUAGE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) LampLanguageCommandOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static LAMP_LANGUAGE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        LAMP_LANGUAGE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LampLanguageCommand.class */
    public static final class LampLanguageCommand extends GeneratedMessageV3 implements LampLanguageCommandOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int CMD_FIELD_NUMBER = 2;
        private static final LampLanguageCommand DEFAULT_INSTANCE = new LampLanguageCommand();
        private static final Parser<LampLanguageCommand> PARSER = new AbstractParser<LampLanguageCommand>() { // from class: autel.protocol.LampLanguageCommandOuterClass.LampLanguageCommand.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public LampLanguageCommand m6323parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new LampLanguageCommand(codedInputStream, extensionRegistryLite);
            }
        };
        private int type_;
        private int cmd_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LampLanguageCommand$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements LampLanguageCommandOrBuilder {
            private int type_;
            private int cmd_;

            public static final Descriptors.Descriptor getDescriptor() {
                return LampLanguageCommandOuterClass.internal_static_autel_protocol_LampLanguageCommand_descriptor;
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
                return LampLanguageCommandOuterClass.internal_static_autel_protocol_LampLanguageCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(LampLanguageCommand.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6356clear() {
                super.clear();
                this.type_ = 0;
                this.cmd_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return LampLanguageCommandOuterClass.internal_static_autel_protocol_LampLanguageCommand_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LampLanguageCommand m6358getDefaultInstanceForType() {
                return LampLanguageCommand.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LampLanguageCommand m6355build() throws UninitializedMessageException {
                LampLanguageCommand lampLanguageCommandM6354buildPartial = m6354buildPartial();
                if (lampLanguageCommandM6354buildPartial.isInitialized()) {
                    return lampLanguageCommandM6354buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(lampLanguageCommandM6354buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LampLanguageCommand m6354buildPartial() {
                LampLanguageCommand lampLanguageCommand = new LampLanguageCommand(this);
                lampLanguageCommand.type_ = this.type_;
                lampLanguageCommand.cmd_ = this.cmd_;
                onBuilt();
                return lampLanguageCommand;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6361clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6345setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6344clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6343clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6342setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6341addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6350mergeFrom(Message message) {
                if (message instanceof LampLanguageCommand) {
                    return mergeFrom((LampLanguageCommand) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(LampLanguageCommand lampLanguageCommand) {
                if (lampLanguageCommand == LampLanguageCommand.getDefaultInstance()) {
                    return this;
                }
                if (lampLanguageCommand.getType() != 0) {
                    setType(lampLanguageCommand.getType());
                }
                if (lampLanguageCommand.getCmd() != 0) {
                    setCmd(lampLanguageCommand.getCmd());
                }
                m6339mergeUnknownFields(((GeneratedMessageV3) lampLanguageCommand).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6359mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                LampLanguageCommand lampLanguageCommand = null;
                try {
                    try {
                        lampLanguageCommand = (LampLanguageCommand) LampLanguageCommand.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw lampLanguageCommand.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((LampLanguageCommand) null);
                    }
                }
            }

            @Override // autel.protocol.LampLanguageCommandOuterClass.LampLanguageCommandOrBuilder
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

            @Override // autel.protocol.LampLanguageCommandOuterClass.LampLanguageCommandOrBuilder
            public int getCmd() {
                return this.cmd_;
            }

            public Builder setCmd(int i) {
                this.cmd_ = i;
                onChanged();
                return this;
            }

            public Builder clearCmd() {
                this.cmd_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6340setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6339mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private LampLanguageCommand(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private LampLanguageCommand() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private LampLanguageCommand(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.type_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.cmd_ = codedInputStream.readUInt32();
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
            return LampLanguageCommandOuterClass.internal_static_autel_protocol_LampLanguageCommand_descriptor;
        }

        public static LampLanguageCommand parseFrom(ByteBuffer byteBuffer) {
            return (LampLanguageCommand) PARSER.parseFrom(byteBuffer);
        }

        public static LampLanguageCommand parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (LampLanguageCommand) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static LampLanguageCommand parseFrom(ByteString byteString) {
            return (LampLanguageCommand) PARSER.parseFrom(byteString);
        }

        public static LampLanguageCommand parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (LampLanguageCommand) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static LampLanguageCommand parseFrom(byte[] bArr) {
            return (LampLanguageCommand) PARSER.parseFrom(bArr);
        }

        public static LampLanguageCommand parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (LampLanguageCommand) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static LampLanguageCommand parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static LampLanguageCommand parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LampLanguageCommand parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LampLanguageCommand parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LampLanguageCommand parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static LampLanguageCommand parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6319toBuilder();
        }

        public static Builder newBuilder(LampLanguageCommand lampLanguageCommand) {
            return DEFAULT_INSTANCE.m6319toBuilder().mergeFrom(lampLanguageCommand);
        }

        public static LampLanguageCommand getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<LampLanguageCommand> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new LampLanguageCommand();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return LampLanguageCommandOuterClass.internal_static_autel_protocol_LampLanguageCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(LampLanguageCommand.class, Builder.class);
        }

        @Override // autel.protocol.LampLanguageCommandOuterClass.LampLanguageCommandOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.LampLanguageCommandOuterClass.LampLanguageCommandOrBuilder
        public int getCmd() {
            return this.cmd_;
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
            int i = this.type_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.cmd_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.type_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.cmd_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LampLanguageCommand)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            LampLanguageCommand lampLanguageCommand = (LampLanguageCommand) obj;
            return getType() == lampLanguageCommand.getType() && getCmd() == lampLanguageCommand.getCmd() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) lampLanguageCommand).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCmd() + ((((getType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6320newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6319toBuilder() {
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
        public Builder m6316newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<LampLanguageCommand> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public LampLanguageCommand m6322getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/LampLanguageCommandOuterClass$LampLanguageCommandOrBuilder.class */
    public interface LampLanguageCommandOrBuilder extends MessageOrBuilder {
        int getType();

        int getCmd();
    }

    private LampLanguageCommandOuterClass() {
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
        internal_static_autel_protocol_LampLanguageCommand_descriptor = descriptor2;
        internal_static_autel_protocol_LampLanguageCommand_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Type", "Cmd"});
    }
}
