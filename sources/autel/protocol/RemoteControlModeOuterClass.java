package autel.protocol;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass.class */
public final class RemoteControlModeOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_RemoteControlMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RemoteControlMode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_NestRCJoystick_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_NestRCJoystick_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0017RemoteControlMode.proto\u0012\u000eautel.protocol\"R\n\u0011RemoteControlMode\u0012\u0013\n\u000bmessageType\u0018\u0001 \u0001(\r\u0012\u0014\n\fparamsLength\u0018\u0002 \u0001(\r\u0012\u0012\n\nactionType\u0018\u0003 \u0001(\r\"\"\n\u000eNestRCJoystick\u0012\u0010\n\bjoystick\u0018\u0001 \u0001(\fb\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$NestRCJoystick.class */
    public static final class NestRCJoystick extends GeneratedMessageV3 implements NestRCJoystickOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int JOYSTICK_FIELD_NUMBER = 1;
        private static final NestRCJoystick DEFAULT_INSTANCE = new NestRCJoystick();
        private static final Parser<NestRCJoystick> PARSER = new AbstractParser<NestRCJoystick>() { // from class: autel.protocol.RemoteControlModeOuterClass.NestRCJoystick.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NestRCJoystick m9144parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new NestRCJoystick(codedInputStream, extensionRegistryLite);
            }
        };
        private ByteString joystick_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$NestRCJoystick$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NestRCJoystickOrBuilder {
            private ByteString joystick_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlModeOuterClass.internal_static_autel_protocol_NestRCJoystick_descriptor;
            }

            private Builder() {
                this.joystick_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.joystick_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return RemoteControlModeOuterClass.internal_static_autel_protocol_NestRCJoystick_fieldAccessorTable.ensureFieldAccessorsInitialized(NestRCJoystick.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9177clear() {
                super.clear();
                this.joystick_ = ByteString.EMPTY;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlModeOuterClass.internal_static_autel_protocol_NestRCJoystick_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRCJoystick m9179getDefaultInstanceForType() {
                return NestRCJoystick.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRCJoystick m9176build() throws UninitializedMessageException {
                NestRCJoystick nestRCJoystickM9175buildPartial = m9175buildPartial();
                if (nestRCJoystickM9175buildPartial.isInitialized()) {
                    return nestRCJoystickM9175buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(nestRCJoystickM9175buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRCJoystick m9175buildPartial() {
                NestRCJoystick nestRCJoystick = new NestRCJoystick(this);
                nestRCJoystick.joystick_ = this.joystick_;
                onBuilt();
                return nestRCJoystick;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9182clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9166setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9165clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9164clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9163setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9162addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9171mergeFrom(Message message) {
                if (message instanceof NestRCJoystick) {
                    return mergeFrom((NestRCJoystick) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NestRCJoystick nestRCJoystick) {
                if (nestRCJoystick == NestRCJoystick.getDefaultInstance()) {
                    return this;
                }
                if (nestRCJoystick.getJoystick() != ByteString.EMPTY) {
                    setJoystick(nestRCJoystick.getJoystick());
                }
                m9160mergeUnknownFields(((GeneratedMessageV3) nestRCJoystick).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9180mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                NestRCJoystick nestRCJoystick = null;
                try {
                    try {
                        nestRCJoystick = (NestRCJoystick) NestRCJoystick.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw nestRCJoystick.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((NestRCJoystick) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlModeOuterClass.NestRCJoystickOrBuilder
            public ByteString getJoystick() {
                return this.joystick_;
            }

            public Builder setJoystick(ByteString byteString) {
                byteString.getClass();
                this.joystick_ = byteString;
                onChanged();
                return this;
            }

            public Builder clearJoystick() {
                this.joystick_ = NestRCJoystick.getDefaultInstance().getJoystick();
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9161setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9160mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private NestRCJoystick(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private NestRCJoystick() {
            this.memoizedIsInitialized = (byte) -1;
            this.joystick_ = ByteString.EMPTY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private NestRCJoystick(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.joystick_ = codedInputStream.readBytes();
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
            return RemoteControlModeOuterClass.internal_static_autel_protocol_NestRCJoystick_descriptor;
        }

        public static NestRCJoystick parseFrom(ByteBuffer byteBuffer) {
            return (NestRCJoystick) PARSER.parseFrom(byteBuffer);
        }

        public static NestRCJoystick parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRCJoystick) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NestRCJoystick parseFrom(ByteString byteString) {
            return (NestRCJoystick) PARSER.parseFrom(byteString);
        }

        public static NestRCJoystick parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRCJoystick) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NestRCJoystick parseFrom(byte[] bArr) {
            return (NestRCJoystick) PARSER.parseFrom(bArr);
        }

        public static NestRCJoystick parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRCJoystick) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NestRCJoystick parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NestRCJoystick parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NestRCJoystick parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NestRCJoystick parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NestRCJoystick parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NestRCJoystick parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9140toBuilder();
        }

        public static Builder newBuilder(NestRCJoystick nestRCJoystick) {
            return DEFAULT_INSTANCE.m9140toBuilder().mergeFrom(nestRCJoystick);
        }

        public static NestRCJoystick getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NestRCJoystick> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NestRCJoystick();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlModeOuterClass.internal_static_autel_protocol_NestRCJoystick_fieldAccessorTable.ensureFieldAccessorsInitialized(NestRCJoystick.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlModeOuterClass.NestRCJoystickOrBuilder
        public ByteString getJoystick() {
            return this.joystick_;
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
            if (!this.joystick_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.joystick_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            if (!this.joystick_.isEmpty()) {
                iComputeBytesSize = CodedOutputStream.computeBytesSize(1, this.joystick_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBytesSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NestRCJoystick)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NestRCJoystick nestRCJoystick = (NestRCJoystick) obj;
            return getJoystick().equals(nestRCJoystick.getJoystick()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) nestRCJoystick).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getJoystick().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9141newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9140toBuilder() {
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
        public Builder m9137newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<NestRCJoystick> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NestRCJoystick m9143getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$NestRCJoystickOrBuilder.class */
    public interface NestRCJoystickOrBuilder extends MessageOrBuilder {
        ByteString getJoystick();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$RemoteControlMode.class */
    public static final class RemoteControlMode extends GeneratedMessageV3 implements RemoteControlModeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MESSAGETYPE_FIELD_NUMBER = 1;
        public static final int PARAMSLENGTH_FIELD_NUMBER = 2;
        public static final int ACTIONTYPE_FIELD_NUMBER = 3;
        private static final RemoteControlMode DEFAULT_INSTANCE = new RemoteControlMode();
        private static final Parser<RemoteControlMode> PARSER = new AbstractParser<RemoteControlMode>() { // from class: autel.protocol.RemoteControlModeOuterClass.RemoteControlMode.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RemoteControlMode m9191parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RemoteControlMode(codedInputStream, extensionRegistryLite);
            }
        };
        private int messageType_;
        private int paramsLength_;
        private int actionType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$RemoteControlMode$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RemoteControlModeOrBuilder {
            private int messageType_;
            private int paramsLength_;
            private int actionType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlModeOuterClass.internal_static_autel_protocol_RemoteControlMode_descriptor;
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
                return RemoteControlModeOuterClass.internal_static_autel_protocol_RemoteControlMode_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControlMode.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9224clear() {
                super.clear();
                this.messageType_ = 0;
                this.paramsLength_ = 0;
                this.actionType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlModeOuterClass.internal_static_autel_protocol_RemoteControlMode_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControlMode m9226getDefaultInstanceForType() {
                return RemoteControlMode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControlMode m9223build() throws UninitializedMessageException {
                RemoteControlMode remoteControlModeM9222buildPartial = m9222buildPartial();
                if (remoteControlModeM9222buildPartial.isInitialized()) {
                    return remoteControlModeM9222buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(remoteControlModeM9222buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoteControlMode m9222buildPartial() {
                RemoteControlMode remoteControlMode = new RemoteControlMode(this);
                remoteControlMode.messageType_ = this.messageType_;
                remoteControlMode.paramsLength_ = this.paramsLength_;
                remoteControlMode.actionType_ = this.actionType_;
                onBuilt();
                return remoteControlMode;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9229clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9213setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9212clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9211clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9210setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9209addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9218mergeFrom(Message message) {
                if (message instanceof RemoteControlMode) {
                    return mergeFrom((RemoteControlMode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RemoteControlMode remoteControlMode) {
                if (remoteControlMode == RemoteControlMode.getDefaultInstance()) {
                    return this;
                }
                if (remoteControlMode.getMessageType() != 0) {
                    setMessageType(remoteControlMode.getMessageType());
                }
                if (remoteControlMode.getParamsLength() != 0) {
                    setParamsLength(remoteControlMode.getParamsLength());
                }
                if (remoteControlMode.getActionType() != 0) {
                    setActionType(remoteControlMode.getActionType());
                }
                m9207mergeUnknownFields(((GeneratedMessageV3) remoteControlMode).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9227mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RemoteControlMode remoteControlMode = null;
                try {
                    try {
                        remoteControlMode = (RemoteControlMode) RemoteControlMode.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw remoteControlMode.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RemoteControlMode) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
            public int getMessageType() {
                return this.messageType_;
            }

            public Builder setMessageType(int i) {
                this.messageType_ = i;
                onChanged();
                return this;
            }

            public Builder clearMessageType() {
                this.messageType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
            public int getParamsLength() {
                return this.paramsLength_;
            }

            public Builder setParamsLength(int i) {
                this.paramsLength_ = i;
                onChanged();
                return this;
            }

            public Builder clearParamsLength() {
                this.paramsLength_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
            public int getActionType() {
                return this.actionType_;
            }

            public Builder setActionType(int i) {
                this.actionType_ = i;
                onChanged();
                return this;
            }

            public Builder clearActionType() {
                this.actionType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9208setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9207mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RemoteControlMode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RemoteControlMode() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RemoteControlMode(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.messageType_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.paramsLength_ = codedInputStream.readUInt32();
                                } else if (tag == 24) {
                                    this.actionType_ = codedInputStream.readUInt32();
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
            return RemoteControlModeOuterClass.internal_static_autel_protocol_RemoteControlMode_descriptor;
        }

        public static RemoteControlMode parseFrom(ByteBuffer byteBuffer) {
            return (RemoteControlMode) PARSER.parseFrom(byteBuffer);
        }

        public static RemoteControlMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControlMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RemoteControlMode parseFrom(ByteString byteString) {
            return (RemoteControlMode) PARSER.parseFrom(byteString);
        }

        public static RemoteControlMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControlMode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RemoteControlMode parseFrom(byte[] bArr) {
            return (RemoteControlMode) PARSER.parseFrom(bArr);
        }

        public static RemoteControlMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RemoteControlMode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RemoteControlMode parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RemoteControlMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControlMode parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RemoteControlMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RemoteControlMode parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RemoteControlMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9187toBuilder();
        }

        public static Builder newBuilder(RemoteControlMode remoteControlMode) {
            return DEFAULT_INSTANCE.m9187toBuilder().mergeFrom(remoteControlMode);
        }

        public static RemoteControlMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RemoteControlMode> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RemoteControlMode();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlModeOuterClass.internal_static_autel_protocol_RemoteControlMode_fieldAccessorTable.ensureFieldAccessorsInitialized(RemoteControlMode.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
        public int getMessageType() {
            return this.messageType_;
        }

        @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
        public int getParamsLength() {
            return this.paramsLength_;
        }

        @Override // autel.protocol.RemoteControlModeOuterClass.RemoteControlModeOrBuilder
        public int getActionType() {
            return this.actionType_;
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
            int i = this.messageType_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.paramsLength_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.actionType_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.messageType_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.paramsLength_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.actionType_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RemoteControlMode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RemoteControlMode remoteControlMode = (RemoteControlMode) obj;
            return getMessageType() == remoteControlMode.getMessageType() && getParamsLength() == remoteControlMode.getParamsLength() && getActionType() == remoteControlMode.getActionType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) remoteControlMode).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getActionType() + ((((getParamsLength() + ((((getMessageType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9188newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9187toBuilder() {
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
        public Builder m9184newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RemoteControlMode> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RemoteControlMode m9190getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlModeOuterClass$RemoteControlModeOrBuilder.class */
    public interface RemoteControlModeOrBuilder extends MessageOrBuilder {
        int getMessageType();

        int getParamsLength();

        int getActionType();
    }

    private RemoteControlModeOuterClass() {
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
        internal_static_autel_protocol_RemoteControlMode_descriptor = descriptor2;
        internal_static_autel_protocol_RemoteControlMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"MessageType", "ParamsLength", "ActionType"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_NestRCJoystick_descriptor = descriptor3;
        internal_static_autel_protocol_NestRCJoystick_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Joystick"});
    }
}
